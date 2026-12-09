package com.plugin.camera_native.native_camera_view

/**
 * Lets a frame through to the detector only when at least [minIntervalMs]
 * has passed since the last frame it let through. Not thread-safe; the
 * analyzer calls it from its single analysis thread.
 */
internal class DetectionGate(private val minIntervalMs: Long) {
    private var lastPassedMs: Long? = null

    /** True if a frame arriving at [nowMs] (a monotonic clock) should run. */
    fun tryPass(nowMs: Long): Boolean {
        val last = lastPassedMs
        if (last != null && nowMs - last < minIntervalMs) return false
        lastPassedMs = nowMs
        return true
    }
}
