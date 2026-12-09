package com.hcode91.pocketplug

import android.app.Application

/** Loads the language table before the first screen, then keeps new text in that language. */
class PocketApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Lang.init(this)
        ZhDress.install(this)
    }
}
