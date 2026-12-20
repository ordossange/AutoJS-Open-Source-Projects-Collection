package com.reflow.reader

import android.app.Application
import com.reflow.reader.reader.ReaderEngine

class ReflowApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ReaderEngine.initialize(this)
    }
}
