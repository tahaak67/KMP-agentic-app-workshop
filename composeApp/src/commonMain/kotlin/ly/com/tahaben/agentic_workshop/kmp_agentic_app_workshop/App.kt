package ly.com.tahaben.agentic_workshop.kmp_agentic_app_workshop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Attachment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.mohamedrejeb.calf.core.LocalPlatformContext
import com.mohamedrejeb.calf.io.readByteArray
import com.mohamedrejeb.calf.picker.FilePickerFileType
import com.mohamedrejeb.calf.picker.FilePickerSelectionMode
import com.mohamedrejeb.calf.picker.rememberFilePickerLauncher
import kotlinx.coroutines.launch
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        GeminiScreen()
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeminiScreen() {
    val viewModel = viewModel { MainViewModel() }
    val scrollState = rememberScrollState()
    val textFieldValue = remember { mutableStateOf("") }
    val isLoading = viewModel.isLoading
    val color = viewModel.color
    val responseValue = viewModel.responseValue
    val selectedImage = remember { mutableStateOf<ByteArray?>(null) }
    val scope = rememberCoroutineScope()
    val context = LocalPlatformContext.current

    val pickerLauncher = rememberFilePickerLauncher(
        type = FilePickerFileType.Image,
        selectionMode = FilePickerSelectionMode.Single,
        onResult = { files ->

            scope.launch {
                files.firstOrNull()?.let { file ->
                    selectedImage.value = file.readByteArray(context)
                }
            }

            /*scope.launch {
                files.firstOrNull()?.let { file ->
                    // Do something with the selected file
                    // You can get the ByteArray of the file
                    file.readByteArray(context)
                }
            }*/
        }
    )

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("KMP Agentic app workshop") }) },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            ColorBox(color = color.value)
            AsyncImage(
                modifier = Modifier.fillMaxWidth(),
                model = selectedImage.value,
                contentDescription = null
            )
            Text(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState),
                text = responseValue.value,
                fontSize = 32.sp,
                lineHeight = 32.sp
            )
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    value = textFieldValue.value,
                    onValueChange = {
                        println("onChange: $it")
                        textFieldValue.value = it
                    },
                    singleLine = false,
                    label = { Text("Prompt") },
                )
                IconButton(onClick = {
                    pickerLauncher.launch()
                }) {
                    Icon(
                        Icons.Rounded.Attachment,
                        contentDescription = "Attach image"
                    )
                }
            }
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    viewModel.sendPromptToAI(textFieldValue.value)
                },
                enabled = !isLoading.value
            ) {
                Text("Send prompt")
            }
            if (selectedImage.value != null) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        viewModel.sendPromptToAIWithImage(textFieldValue.value, selectedImage.value!!)
                    },
                    enabled = !isLoading.value
                ) {
                    Text("Send prompt and Image")
                }
            }
            if (isLoading.value) {
                LinearProgressIndicator()
            }
        }
    }
}

@Composable
fun ColorBox(
    color: Color,
) {
    Box(
        Modifier
            .height(150.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(topEnd = 25.dp, bottomStart = 25.dp))
            .background(color)
    )
}