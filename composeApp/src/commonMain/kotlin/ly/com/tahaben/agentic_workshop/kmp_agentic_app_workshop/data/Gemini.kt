package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop.data

import dev.shreyaspatil.ai.client.generativeai.GenerativeModel
import dev.shreyaspatil.ai.client.generativeai.type.GenerateContentResponse
import kotlinx.coroutines.flow.Flow
import ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop.BuildKonfig


class Gemini {

    val apiKey = BuildKonfig.GEMINI_API_KEY

    val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = apiKey
    )

    suspend fun generateContent(prompt: String): Flow<GenerateContentResponse>{
        return generativeModel.generateContentStream(prompt)
    }

}