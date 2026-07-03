package com.example.videoproducer.data

/**
 * Request body sent to the backend. Serializes to:
 * {
 *   "videoFiles": ["video1.mp4", "video2.mp4"],
 *   "prompt": "User prompt"
 * }
 */
data class ProduceRequest(
    val videoFiles: List<String>,
    val prompt: String
)

/**
 * Response body returned by the backend. Expects:
 * {
 *   "videoUrl": "http://SERVER/videos/generated_video.mp4"
 * }
 */
data class ProduceResponse(
    val videoUrl: String
)
