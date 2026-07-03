package com.example.videoproducer.data

import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST(Constants.PRODUCE_PATH)
    suspend fun produce(@Body request: ProduceRequest): ProduceResponse
}
