package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import dev.shreyaspatil.ai.client.generativeai.GenerativeModel
import dev.shreyaspatil.ai.client.generativeai.type.*
import kotlinx.coroutines.flow.Flow
import tri.kug.gentechws.kmp_gentech_workshop.BuildKonfig


class GeminiApi {

    val functions = listOf(
        FunctionDeclaration(
            name = "setColor",
            description = "Change the color on the screen",
            parameters = listOf(Schema.long("colorLongValue", "Hex value of color")),
            requiredParameters = listOf("colorLongValue")
        )
    )

    val tools = listOf(
        Tool(functions)
    )

    val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = BuildKonfig.GEMINI_API_KEY,
        tools = tools,
        systemInstruction = content("user"){
            text("You are a color ai bot answer color questions only, provide a brief description about the color and use the function setColor to return a color to the user and pass the returned color as the parameter colorLongValue in compose format like this for example 0xff94ffde and provide a simple description of the color")
        }
    )

    fun generateContent(prompt: String): Flow<GenerateContentResponse> {
        return generativeModel.generateContentStream(prompt)
    }

    fun generateContentWithImage(prompt: String, image: ByteArray): Flow<GenerateContentResponse> {
        val content = content {
            image(image)
            text(prompt)
        }
        return generativeModel.generateContentStream(content)
    }

}