package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import dev.shreyaspatil.ai.client.generativeai.GenerativeModel
import dev.shreyaspatil.ai.client.generativeai.type.GenerateContentResponse
import kotlinx.coroutines.flow.Flow
import tri.kug.gentechws.kmp_gentech_workshop.BuildKonfig


class GeminiApi {

    val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildKonfig.GEMINI_API_KEY
    )

    fun generateContent(prompt: String): Flow<GenerateContentResponse> {
        return generativeModel.generateContentStream(prompt)
    }


}