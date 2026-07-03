# Video Producer (Android)

A clean, light-themed Android app that lets you pick source videos bundled in
the app, write a prompt, send both to a FastAPI backend, then play and download
the generated result video.

## Tech stack
- Kotlin
- Jetpack Compose (Material 3, light theme only)
- Media3 / ExoPlayer
- Retrofit + Gson + OkHttp
- Navigation Compose

## Project layout
```
app/src/main/
├── assets/                         # bundled source videos (.mp4)
├── java/com/example/videoproducer/
│   ├── MainActivity.kt
│   ├── VideoProducerApplication.kt
│   ├── AppNavigation.kt            # NavHost: main -> result
│   ├── data/
│   │   ├── Constants.kt            # BASE_URL lives here
│   │   ├── Models.kt               # ProduceRequest / ProduceResponse
│   │   ├── ApiService.kt           # Retrofit interface
│   │   ├── ApiClient.kt            # Retrofit/OkHttp setup
│   │   ├── AssetVideoRepository.kt # lists assets + thumbnails
│   │   └── VideoDownloader.kt      # DownloadManager
│   ├── viewmodel/MainViewModel.kt
│   └── ui/
│       ├── theme/                  # Color / Type / Theme
│       ├── components/             # gallery item + player
│       └── screens/                # MainScreen + ResultScreen
└── res/
```

## Getting started
1. Open the project folder in Android Studio (Giraffe or newer recommended).
2. Let Gradle sync (it uses Gradle 8.9 / AGP 8.7.3 / Kotlin 2.0.21).
3. Set the backend URL in `data/Constants.kt`:
   - Emulator -> host machine:   `http://10.0.2.2:8000/`
   - Physical device (same Wi-Fi): `http://<your-LAN-IP>:8000/`
4. Run the app on an emulator or device.

The app ships with five small sample videos in `assets/` so the gallery works
immediately. Replace them with your own `.mp4` files as needed.

## Backend contract
Request (`POST {BASE_URL}produce`):
```json
{ "videoFiles": ["video1.mp4", "video2.mp4"], "prompt": "User prompt" }
```
Response:
```json
{ "videoUrl": "http://SERVER/videos/generated_video.mp4" }
```

A minimal test backend is included at `backend_example/main.py`.

## Notes
- Cleartext HTTP is enabled (network security config) for plain `http://` video URLs.
- Downloads go to the public `Downloads/` folder via `DownloadManager`.
  On Android 9 and below the app requests `WRITE_EXTERNAL_STORAGE` at runtime;
  on Android 10+ no permission is needed.
