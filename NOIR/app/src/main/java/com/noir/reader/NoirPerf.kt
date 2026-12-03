package com.noir.reader

import android.app.ActivityManager
import android.content.Context

/** Lite mode trims animation and memory use on budget phones. Auto picks it from RAM; Profile can force it. */
object NoirPerf {
    @Volatile var lite: Boolean = false

    fun detect(context: Context): Boolean {
        val mode = context.getSharedPreferences("noir_preferences", Context.MODE_PRIVATE).getString("perf_mode", "auto")
        if (mode == "lite") return true
        if (mode == "full") return false
        val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val info = ActivityManager.MemoryInfo().also { manager.getMemoryInfo(it) }
        return manager.isLowRamDevice || info.totalMem <= 4_400_000_000L || Runtime.getRuntime().maxMemory() <= 256L * 1024 * 1024
    }

    fun apply(context: Context) { lite = detect(context) }
}
