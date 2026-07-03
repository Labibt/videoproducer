package com.example.videoproducer.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.videoproducer.data.ApiClient
import com.example.videoproducer.data.AssetVideo
import com.example.videoproducer.data.AssetVideoRepository
import com.example.videoproducer.data.ProduceRequest
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AssetVideoRepository(application)

    var videos by mutableStateOf<List<AssetVideo>>(emptyList())
        private set

    var isLoadingVideos by mutableStateOf(true)
        private set

    var selectedFileNames by mutableStateOf<Set<String>>(emptySet())
        private set

    var prompt by mutableStateOf("")
        private set

    var isProducing by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    /** Set to a non-null URL when production succeeds; consumed by the UI to navigate. */
    var producedVideoUrl by mutableStateOf<String?>(null)
        private set

    val canProduce: Boolean
        get() = selectedFileNames.isNotEmpty() && prompt.isNotBlank() && !isProducing

    init {
        loadVideos()
    }

    fun loadVideos() {
        viewModelScope.launch {
            isLoadingVideos = true
            videos = repository.loadVideos()
            isLoadingVideos = false
        }
    }

    fun toggleSelection(fileName: String) {
        selectedFileNames = if (selectedFileNames.contains(fileName)) {
            selectedFileNames - fileName
        } else {
            selectedFileNames + fileName
        }
    }

    fun updatePrompt(value: String) {
        prompt = value
    }

    fun clearError() {
        errorMessage = null
    }

    fun produce() {
        if (!canProduce) return
        viewModelScope.launch {
            isProducing = true
            errorMessage = null
            try {
                val response = ApiClient.service.produce(
                    ProduceRequest(
                        videoFiles = selectedFileNames.toList(),
                        prompt = prompt.trim()
                    )
                )
                producedVideoUrl = response.videoUrl
            } catch (e: Exception) {
                errorMessage = "Production failed: ${e.localizedMessage ?: "Unknown error"}"
            } finally {
                isProducing = false
            }
        }
    }

    /** Call after the UI has navigated to the result screen. */
    fun onNavigationHandled() {
        producedVideoUrl = null
    }
}
