"""
Minimal FastAPI test backend for the Video Producer Android app.

Run:
    pip install fastapi uvicorn
    uvicorn main:app --host 0.0.0.0 --port 8000

It accepts the produce request and returns a sample video URL so you can
exercise the full app flow end to end. Replace the produce logic with your
real generation pipeline.
"""
from fastapi import FastAPI
from fastapi.responses import RedirectResponse
from pydantic import BaseModel

app = FastAPI()


class ProduceRequest(BaseModel):
    videoFiles: list[str]
    prompt: str


class ProduceResponse(BaseModel):
    videoUrl: str


@app.post("/produce", response_model=ProduceResponse)
def produce(req: ProduceRequest):
    print("videoFiles:", req.videoFiles)
    print("prompt:", req.prompt)
    # TODO: run your real generation here and host the output.
    # For testing we return a public sample MP4.
    return ProduceResponse(
        videoUrl="https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
    )


# Example of how you might serve generated files from your server:
# from fastapi.staticfiles import StaticFiles
# app.mount("/videos", StaticFiles(directory="generated"), name="videos")
