package com.example.videoproducer.data

import android.content.Context
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** A video bundled in the app's assets folder. */
data class AssetVideo(
    val fileName: String,
    val thumbnail: ImageBitmap?,
    val durationMs: Long
)

/** Reads videos from /assets and produces thumbnails. */
class AssetVideoRepository(private val context: Context) {

    /** Loads all .mp4 files from assets along with a thumbnail for each. */
    suspend fun loadVideos(): List<AssetVideo> = withContext(Dispatchers.IO) {
        val fileNames = context.assets.list("")
            ?.filter { it.endsWith(".mp4", ignoreCase = true) }
            ?.sorted()
            .orEmpty()

        fileNames.map { name ->
            val (thumb, duration) = extractThumbnailAndDuration(name)
            AssetVideo(fileName = name, thumbnail = thumb, durationMs = duration)
        }
    }

    private fun extractThumbnailAndDuration(fileName: String): Pair<ImageBitmap?, Long> {
        val retriever = MediaMetadataRetriever()
        return try {
            context.assets.openFd(fileName).use { afd ->
                retriever.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }
            val duration = retriever
                .extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
                ?.toLongOrNull() ?: 0L

            val frame: Bitmap? = retriever.getFrameAtTime(
                1_000_000L, // 1 second in
                MediaMetadataRetriever.OPTION_CLOSEST_SYNC
            )
            (frame?.asImageBitmap()) to duration
        } catch (e: Exception) {
            null to 0L
        } finally {
            try {
                retriever.release()
            } catch (_: Exception) {
            }
        }
    }

    companion object {
        /** ExoPlayer-compatible URI for an asset video. */
        fun assetUri(fileName: String): String = "asset:///$fileName"
    }
}
