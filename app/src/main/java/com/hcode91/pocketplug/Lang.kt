package com.hcode91.pocketplug

import android.content.Context
import java.util.Locale

/**
 * BananaOS-style language table. The program keeps its English strings. A line in
 * assets/lang/&lt;code&gt;.tsv is `part`, `context`, English, translation. What the screen
 * shows is looked up as the English the code built, including sentences with {name}
 * slots. A line with no translation stays English.
 *
 * The table is the same shape BananaOS writes (ui/assets/lang/zh-cn.tsv). Context is
 * unused here: PocketPlug has one UI, and the English line is the key.
 */
object Lang {
    const val PREF = "lang"

    private data class Piece(val text: String, val slot: Boolean, val token: String)
    private data class Pattern(val en: List<Piece>, val tr: List<Piece>, val literals: Int)

    private var app: Context? = null
    private var choice = "system"
    private var code = "en"
    private val exact = HashMap<String, String>()
    private val folded = HashMap<String, String>()
    private val patterns = ArrayList<Pattern>()
    private val memo = HashMap<String, String>()

    fun init(context: Context) {
        app = context.applicationContext
        reload()
    }

    /** "system", "zh-cn" or "en", as stored in settings. */
    fun choice(): String = choice

    fun active(): Boolean = code != "en"

    fun reload() {
        val ctx = app ?: return
        choice = ctx.getSharedPreferences("settings", Context.MODE_PRIVATE).getString(PREF, "system") ?: "system"
        val next = resolve(choice, Locale.getDefault())
        code = next
        exact.clear(); folded.clear(); patterns.clear(); memo.clear()
        if (next == "en") return
        val text = runCatching { ctx.assets.open("lang/$next.tsv").bufferedReader().readText() }.getOrNull() ?: return
        loadText(text)
    }

    /** Loads a table from its file contents. English mode loads nothing. */
    fun loadText(text: String) {
        exact.clear(); folded.clear(); patterns.clear(); memo.clear()
        for (raw in text.split('\n')) {
            val line = raw.trimEnd('\r')
            if (line.isEmpty() || line[0] == '#') continue
            val col = line.split('\t')
            if (col.size < 4) continue
            val en = unescape(col[2])
            val tr = unescape(col[3])
            if (en.isEmpty() || tr.isEmpty() || en == tr) continue
            if ('{' in en) {
                val ep = pieces(en)
                val tp = pieces(tr)
                if (ep.any { it.slot }) {
                    patterns.add(Pattern(ep, tp, ep.sumOf { if (it.slot) 0 else it.text.length }))
                    continue
                }
            }
            exact[en] = tr
            val key = en.lowercase(Locale.ROOT)
            // two lines that differ only by case must not share a folded translation
            folded[key] = if (key in folded && folded[key] != tr) "" else tr
        }
        patterns.sortByDescending { it.literals }
    }

    fun tr(s: String): String {
        if (s.isEmpty() || (code == "en" && exact.isEmpty())) return s
        memo[s]?.let { return it }
        val out = trWhole(s)
        if (memo.size < 4000) memo[s] = out
        return out
    }

    private fun trWhole(s: String): String {
        trOne(s).let { if (it != s) return it }
        if ('\n' !in s) return s
        val lines = s.split('\n')
        var changed = false
        val joined = lines.joinToString("\n") { line ->
            val t = trOne(line)
            if (t != line) changed = true
            t
        }
        return if (changed) joined else s
    }

    private fun trOne(s: String): String {
        if (s.isEmpty()) return s
        exact[s]?.let { return it }
        if (s.length <= 32 && s.none { it in 'a'..'z' } && s.any { it in 'A'..'Z' } && s != "START" && s != "SELECT") {
            val f = folded[s.lowercase(Locale.ROOT)]
            if (!f.isNullOrEmpty()) return f
        }
        yearCat(s)?.let { return it }
        if (s.length > 240) return s
        for (p in patterns) {
            val caps = ArrayList<String>()
            if (match(s, 0, p.en, 0, caps)) return fill(p, caps)
        }
        return s
    }

    /** "1983 · Handhelds" — the year stays, the category is a table line of its own. */
    private fun yearCat(s: String): String? {
        val dot = s.indexOf(" · ")
        if (dot != 4 || s.length < 8) return null
        if (!s[0].isDigit() || !s[1].isDigit() || !s[2].isDigit() || !s[3].isDigit()) return null
        val cat = exact[s.substring(dot + 3)] ?: return null
        return s.substring(0, dot) + " · " + cat
    }

    private fun fill(p: Pattern, caps: List<String>): String {
        val named = HashMap<String, String>()
        var c = 0
        for (piece in p.en) if (piece.slot) named[piece.token] = term(caps[c++])
        val out = StringBuilder()
        for (piece in p.tr) {
            if (!piece.slot) out.append(piece.text)
            else out.append(named[piece.token] ?: piece.token)
        }
        return out.toString()
    }

    /** A slot that is itself a short UI word ("on", "Handhelds", "Colour") uses that word's line. */
    private fun term(s: String): String {
        if (s.length > 40) return s
        exact[s]?.let { return it }
        return s
    }

    private fun match(text: String, at: Int, parts: List<Piece>, k: Int, caps: MutableList<String>): Boolean {
        if (k == parts.size) return at == text.length
        val p = parts[k]
        if (!p.slot) return text.startsWith(p.text, at) && match(text, at + p.text.length, parts, k + 1, caps)
        var end = at + 1
        while (end <= text.length) {
            val frag = text.substring(at, end)
            if (!slotOk(p.token, frag)) break
            caps.add(frag)
            if (match(text, end, parts, k + 1, caps)) return true
            caps.removeAt(caps.lastIndex)
            end++
        }
        return false
    }

    private fun slotOk(token: String, frag: String): Boolean = when (token) {
        "n", "m", "a", "b", "p" -> frag.all { it.isDigit() }
        "ver" -> frag.all { it.isDigit() || it == '.' }
        // OS / firmware labels ("V3.50 (1987)", "RISC OS 3.11", "v1.3")
        "next" -> frag.isNotEmpty() && !frag.contains(" (tap for ")
        else -> true
    }

    private fun pieces(s: String): List<Piece> {
        val out = ArrayList<Piece>()
        val lit = StringBuilder()
        fun flush() {
            if (lit.isNotEmpty()) { out.add(Piece(lit.toString(), false, "")); lit.clear() }
        }
        var i = 0
        while (i < s.length) {
            if (s[i] == '{') {
                val e = s.indexOf('}', i + 1)
                val token = if (e > i + 1) s.substring(i + 1, e) else ""
                val name = token.isNotEmpty() && token[0].isLetter() && token.all { it.isLetter() || it == '_' }
                if (name) {
                    flush()
                    out.add(Piece(token, true, token))
                    i = e + 1
                    continue
                }
            }
            lit.append(s[i])
            i++
        }
        flush()
        return out
    }

    private fun unescape(s: String) = s.replace("\\n", "\n").replace("\\t", "\t")

    private fun resolve(choice: String, locale: Locale): String = when (choice) {
        "en" -> "en"
        "zh-cn" -> "zh-cn"
        else -> if (locale.language == "zh") "zh-cn" else "en"
    }
}
