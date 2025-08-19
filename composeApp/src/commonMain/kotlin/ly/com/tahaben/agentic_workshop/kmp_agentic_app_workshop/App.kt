package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import kmp_agentic_app_workshop.composeapp.generated.resources.Res
import kmp_agentic_app_workshop.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.launch

@Composable
@Preview
fun App() {
    MaterialTheme {
        val x = remember { mutableStateOf(0) }
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("${x.value}", fontSize = 84.sp)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
            ) {
                Button(onClick = {
                    x.value = x.value + 1
                    println("x= ${x.value}")
                }) {
                    Text("+", fontSize = 64.sp)
                }
                Button(onClick = { x.value = x.value - 1  }) {
                    Text("-", fontSize = 64.sp)
                }
            }
        }
    }
}




@Composable
fun GeminiScreen() {
    val geminiApi = remember { GeminiApi() }
    val scope = rememberCoroutineScope()

    Button(onClick = {
        scope.launch {
            geminiApi.generateContent("How fast is a cat?")
                .collect { response ->
                    println("response = ${response.text}")
                }
        }

    }){
        Text("Send prompt")
    }
}