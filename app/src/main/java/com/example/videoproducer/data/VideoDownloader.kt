package com.example.videoproducer.data

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.widget.Toast

/** Downloads the generated video to the public Downloads folder via DownloadManager. */
object VideoDownloader {

    fun download(context: Context, videoUrl: String): Long {
        val fileName = videoUrl.substringAfterLast('/')
            .substringBefore('?')
            .ifBlank { "generated_video.mp4" }
            .let { if (it.endsWith(".mp4", true)) it else "$it.mp4" }

        val request = DownloadManager.Request(Uri.parse(videoUrl))
            .setTitle(fileName)
            .setDescription("Downloading generated video")
            .setMimeType("video/mp4")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileName)
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(true)

        val manager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        val id = manager.enqueue(request)
        Toast.makeText(
            context,
            "Downloading to Downloads/$fileName",
            Toast.LENGTH_SHORT
        ).show()
        return id
    }
}
