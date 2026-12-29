package com.r15.gallery.data

import android.os.Environment
import java.io.File

/**
 * A missing file only means "deleted" while its volume is mounted. On an ejected,
 * busy or half-initialised SD card every path under it looks missing, so callers
 * must ask this before treating an unreadable file as gone.
 */
fun isPathOnMountedVolume(path: String): Boolean {
    if (path.isBlank()) return true
    val dir = File(path).parentFile ?: return true
    val state = runCatching { Environment.getExternalStorageState(dir) }.getOrNull() ?: return true
    // MEDIA_UNKNOWN is what the framework reports for paths that are not on a
    // storage volume at all (app-private dirs, /data), which are always readable here.
    if (state == Environment.MEDIA_UNKNOWN) return true
    return state == Environment.MEDIA_MOUNTED || state == Environment.MEDIA_MOUNTED_READ_ONLY
}
