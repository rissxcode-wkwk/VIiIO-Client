package com.project.lumina.client.util

import android.app.Activity
import android.content.Context

/**
 * SessionManager versi fork: verifikasi Linkvertise sudah dihapus.
 * Class ini dipertahankan sebagai stub supaya semua pemanggil lama
 * (MainActivity, LaunchActivity, RemoteLinkActivity, MinecraftCheckActivity)
 * tetap bisa dikompilasi tanpa perubahan besar.
 */
@Suppress("UNUSED_PARAMETER")
class SessionManager(private val context: Context) {

    /** Selalu valid, tidak ada lagi redirect ke browser. */
    fun checkSession(activity: Activity): Boolean = true

    /** Tidak dipakai lagi; selalu dianggap berhasil. */
    fun validateAndSaveSession(key: String, req: String): Boolean = true

    /** Tidak ada sesi yang perlu disimpan. */
    fun saveSession() {}

    /** Tidak ada kode request yang disimpan lagi. */
    fun getStoredReqCode(): String? = null

    /** Tidak ada sesi yang perlu dihapus. */
    fun clearSession() {}

    /** Tidak ada batas waktu sesi lagi. */
    fun getRemainingSessionTime(): Long = Long.MAX_VALUE
}
