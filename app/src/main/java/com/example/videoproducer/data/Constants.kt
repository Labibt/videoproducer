package com.example.videoproducer.data

object Constants {

    /**
     * Base URL of the FastAPI backend.
     *
     * IMPORTANT - set this to match your setup:
     *  - Android Emulator reaching a server on your host machine: "http://10.0.2.2:8000/"
     *  - Physical device on the same Wi-Fi:                        "http://<your-computer-LAN-IP>:8000/"
     *  - Deployed server:                                         "http://your.server.com/"
     *
     * Must end with a trailing slash.
     */
    const val BASE_URL = "http://10.24.86.164:8000/"

    /** POST endpoint that accepts the produce request and returns a video URL. */
    const val PRODUCE_PATH = "api/produce_v1"
}
