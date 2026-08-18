package network

import model.ChatRequest
import model.ChatResponse
import utils.Constants.END_POINT
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST(END_POINT)
    suspend fun getAIResponse(
        @Body request: ChatRequest
    ): ChatResponse

}