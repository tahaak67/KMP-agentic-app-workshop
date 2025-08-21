package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.shreyaspatil.ai.client.generativeai.type.FunctionCallPart
import kotlinx.coroutines.launch


class MainViewModel: ViewModel() {

    val isLoading =  mutableStateOf(false)
    val color = mutableStateOf(Color(0xff9b25fe))
    val geminiApi = GeminiApi()
    val responseValue =  mutableStateOf("")


    fun sendPromptToAI(prompt: String) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                geminiApi.generateContent(prompt)
                    .collect { response ->
                        responseValue.value += response.text.toString()
                        val functionCall =
                            response.candidates[0].content.parts.find { part -> part is FunctionCallPart } as? FunctionCallPart
                        if (functionCall?.name == "setColor") {
                            val colorLongValue = functionCall?.args?.get("colorLongValue")?.toLong()
                            println("colorLongValue: $colorLongValue")
                            if (colorLongValue != null) {
                                color.value = Color(colorLongValue)
                            }
                        }
                        println("response = ${response.text}")
                        isLoading.value = false
                    }
            } catch (e: Exception) {
                e.printStackTrace()
                responseValue.value = "Error: " + e.message
                isLoading.value = false
            }
        }
    }

    fun sendPromptToAIWithImage(prompt: String, image: ByteArray) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                geminiApi.generateContentWithImage(prompt, image)
                    .collect { response ->
                        responseValue.value += response.text.toString()
                        val functionCall =
                            response.candidates[0].content.parts.find { part -> part is FunctionCallPart } as? FunctionCallPart
                        if (functionCall?.name == "setColor") {
                            val colorLongValue = functionCall?.args?.get("colorLongValue")?.toLong()
                            println("colorLongValue: $colorLongValue")
                            if (colorLongValue != null) {
                                color.value = Color(colorLongValue)
                            }
                        }
                        println("response = ${response.text}")
                        isLoading.value = false
                    }
            } catch (e: Exception) {
                e.printStackTrace()
                responseValue.value = "Error: " + e.message
                isLoading.value = false
            }
        }
    }
}