package com.hcode91.pocketplug

import android.app.Activity
import android.app.AlertDialog
import android.app.Application
import android.content.Context
import android.graphics.Typeface
import android.os.Bundle
import android.text.method.TransformationMethod
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

/**
 * Draws the translation without changing the English the code stored, and sets
 * BananaOS's Fusion Pixel 12px Simplified Chinese face on lines that contain
 * Chinese. The face is the same file BananaOS ships
 * (ui/assets/rnds/fonts/fusion-pixel-12px-proportional-zh_hans.ttf, OFL).
 * A line with no Chinese keeps the system face, so "⋮" and the trophy emoji
 * (neither is in the pixel face) stay visible.
 */
object ZhDress {
    private const val HINT_SRC = 0x70c7e701
    private const val WATCH = 0x70c7e702

    private var face: Typeface? = null
    private var faceTried = false

    private val tx = object : TransformationMethod {
        override fun getTransformation(source: CharSequence?, view: View?): CharSequence = Lang.tr(source?.toString() ?: "")
        override fun onFocusChanged(view: View?, sourceText: CharSequence?, focused: Boolean, direction: Int, previouslyFocusedRect: android.graphics.Rect?) {}
    }

    fun install(app: Application) {
        app.registerActivityLifecycleCallbacks(object : Application.ActivityLifecycleCallbacks {
            override fun onActivityCreated(a: Activity, s: Bundle?) {}
            override fun onActivityStarted(a: Activity) { watch(a.window?.decorView) }
            override fun onActivityResumed(a: Activity) { a.window?.decorView?.let { dress(it) } }
            override fun onActivityPaused(a: Activity) {}
            override fun onActivityStopped(a: Activity) {}
            override fun onActivitySaveInstanceState(a: Activity, out: Bundle) {}
            override fun onActivityDestroyed(a: Activity) {}
        })
    }

    /** Dialogs are their own windows, so the activity's tree never sees them. */
    fun watch(root: View?) {
        if (root == null || root.getTag(WATCH) == true) return
        root.setTag(WATCH, true)
        root.viewTreeObserver.addOnPreDrawListener {
            dress(root)
            true
        }
    }

    fun dress(root: View) {
        if (!faceTried) {
            faceTried = true
            face = runCatching {
                Typeface.createFromAsset(root.context.applicationContext.assets, "fonts/fusion-pixel-12px-proportional-zh_hans.ttf")
            }.getOrNull()
        }
        walk(root)
    }

    private fun walk(v: View) {
        if (v is TextView) style(v)
        if (v is ViewGroup) {
            for (i in 0 until v.childCount) walk(v.getChildAt(i))
        }
    }

    private fun style(v: TextView) {
        if (v is EditText) {
            val src = v.getTag(HINT_SRC) as? String ?: v.hint?.toString()?.also { v.setTag(HINT_SRC, it) }
            if (src != null) {
                val shown = Lang.tr(src)
                if (v.hint?.toString() != shown) v.hint = shown
            }
        } else if (v.transformationMethod !== tx) {
            v.transformationMethod = tx
        }
        val shown = if (v is EditText) (v.hint?.toString() ?: "") else Lang.tr(v.text?.toString() ?: "")
        val han = shown.any { Character.UnicodeScript.of(it.code) == Character.UnicodeScript.HAN }
        val pixel = face
        if (han && pixel != null) {
            if (v.typeface !== pixel) v.typeface = pixel
            // the face is a 12px grid (em square 1200). Snap so a pixel lands on a pixel.
            val snapped = (Math.round(v.textSize / 12f) * 12f).coerceAtLeast(12f)
            if (kotlin.math.abs(v.textSize - snapped) > 0.5f) v.setTextSize(TypedValue.COMPLEX_UNIT_PX, snapped)
            // touch the paint directly: TextView.setPaintFlags() asks for another layout
            v.paint.isAntiAlias = false
            v.paint.isSubpixelText = false
            v.paint.isLinearText = false
        }
    }
}

/** Alert dialogs live on a second window. Dress that window the same way as the activity. */
class ZhBuilder(context: Context) : AlertDialog.Builder(context) {
    override fun show(): AlertDialog {
        val dialog = super.show()
        ZhDress.watch(dialog.window?.decorView)
        dialog.window?.decorView?.let { ZhDress.dress(it) }
        return dialog
    }
}

object Zh {
    fun toast(context: Context, text: CharSequence, duration: Int): Toast =
        Toast.makeText(context, if (text is String) Lang.tr(text) else text, duration)
}
