package com.buta.butaocr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.buta.butaocr.ui.theme.ButaOCRTheme

class MainActivity : ComponentActivity() {

    private var engine: MiniOcrEngine? = null
    private var server: LocalOcrServer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        engine = MiniOcrEngine(this)

        setContent {
            ButaOCRTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(
                        onInitClick = {
                            engine?.init() ?: "engine is null"
                        },
                        onStartServerClick = {
                            try {
                                if (server == null) {
                                    server = LocalOcrServer(engine!!, 17171)
                                    server!!.start()
                                    "本地服务已启动: http://127.0.0.1:17171\nPOST /ocr\nGET /ping"
                                } else {
                                    "服务已经在运行"
                                }
                            } catch (e: Exception) {
                                "服务启动失败: ${e.javaClass.simpleName}: ${e.message}"
                            }
                        }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            server?.stop()
        } catch (_: Exception) {
        }
        engine?.release()
    }
}

@Composable
fun MainScreen(
    onInitClick: () -> String,
    onStartServerClick: () -> String
) {
    var resultText by remember { mutableStateOf("先初始化模型，再启动本地服务") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = {
            resultText = onInitClick()
        }) {
            Text("初始化 OCR 模型")
        }

        Button(onClick = {
            resultText = onStartServerClick()
        }) {
            Text("启动本地服务")
        }

        Text(text = resultText)
    }
}