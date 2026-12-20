package io.github.sungyupjoo.adbtoggle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.sungyupjoo.adbtoggle.UsbDebuggingController.State
import io.github.sungyupjoo.adbtoggle.ui.theme.AdbToggleTheme

class MainActivity : ComponentActivity() {
    private val controller = UsbDebuggingController(this)
    private var state by mutableStateOf(State.UNKNOWN)

    override fun onResume() {
        super.onResume()
        refresh()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AdbToggleTheme {
                Surface(Modifier.fillMaxSize()) {
                    Column(
                        Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
                    ) {
                        Text("USB 디버깅", style = MaterialTheme.typography.headlineMedium)
                        when (state) {
                            State.NO_PERMISSION -> Text("Mac 터미널에서 최초 1회 실행하세요.\n\nadb shell pm grant $packageName android.permission.WRITE_SECURE_SETTINGS")
                            State.UNKNOWN -> Text("설정 확인 실패")
                            else -> Text("권한 설정 완료 · ${state.name}\n\n홈 화면을 길게 누르고 위젯에서 ADB Toggle을 찾아 추가하세요.")
                        }
                        OutlinedButton(onClick = ::refresh) { Text("다시 확인") }
                    }
                }
            }
        }
    }

    private fun refresh() {
        state = controller.read()
        UsbDebuggingWidget.update(this, state)
    }
}
