package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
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
    Column(
        modifier = Modifier.verticalScroll(scrollState)
    ) {
        Button(onClick = {
            scope.launch {
                geminiApi.generateContent("How fast is a cat?")
                    .collect { response ->
                        responseValue.value += response.text.toString()
                        println("response = ${response.text}")
                    }
            }

        }) {
            Text("Send prompt")
        }
        Text(responseValue.value, fontSize = 32.sp, lineHeight = 32.sp)
    }
}