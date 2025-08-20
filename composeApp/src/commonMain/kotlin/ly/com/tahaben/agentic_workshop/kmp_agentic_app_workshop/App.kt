package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shreyaspatil.ai.client.generativeai.type.FunctionCallPart
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        GeminiScreen()
    }
}




@Composable
fun GeminiScreen() {
    val geminiApi = remember { GeminiApi() }
    val scope = rememberCoroutineScope()
    val responseValue = remember { mutableStateOf("") }
    val scrollState = rememberScrollState()
    val textFieldValue = remember { mutableStateOf("") }
    val isLoading = remember { mutableStateOf(false) }
    val color = remember { mutableStateOf(Color(0xff9b25fe)) }
    Column(
        modifier = Modifier.verticalScroll(scrollState)
    ) {
        Box(
            Modifier
                .size(300.dp)
                .background(color.value)
                .clickable{
                    color.value = Color(0xff94ffde)
                }
        )
        TextField(
            value = textFieldValue.value,
            onValueChange = {
                println("onChange: $it")
                textFieldValue.value = it
            }
        )
        Button(onClick = {
            isLoading.value = true
            scope.launch {
                try {
                    geminiApi.generateContent(textFieldValue.value)
                        .collect { response ->
                            responseValue.value += response.text.toString()
                            val functionCall = response.candidates[0].content.parts.find { part -> part is FunctionCallPart } as? FunctionCallPart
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
                }catch (e: Exception){
                    e.printStackTrace()
                    responseValue.value = "Error: " + e.message
                    isLoading.value = false
                }
            }

        },
            enabled = !isLoading.value) {
            Text("Send prompt")
        }
        if (isLoading.value){
            LinearProgressIndicator()
        }
        Text(responseValue.value, fontSize = 32.sp, lineHeight = 32.sp)
    }
}