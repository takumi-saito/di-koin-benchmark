package t.saito.koinsample

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject
import t.saito.koinsample.di.TestMin
import t.saito.koinsample.di.appModule
import t.saito.koinsample.ui.BenchmarkScreen

import koinsample.composeapp.generated.resources.Res
import koinsample.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(appModule)
    }) {
        MaterialTheme {
            AppNavigation()
        }
    }
}

@Composable
private fun AppNavigation() {
    var currentScreen by remember { mutableStateOf(Screen.Home) }

    when (currentScreen) {
        Screen.Home -> HomeScreen(
            onNavigateToBenchmark = { currentScreen = Screen.Benchmark }
        )
        Screen.Benchmark -> BenchmarkScreen()
    }
}

@Composable
private fun HomeScreen(onNavigateToBenchmark: () -> Unit) {
    val testMin: TestMin = koinInject()
    var showContent by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Koin Sample",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onNavigateToBenchmark,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("📊 ベンチマーク画面へ")
        }

        Button(onClick = { showContent = !showContent }) {
            Text("Koin DI 動作確認")
        }

        AnimatedVisibility(showContent) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(Res.drawable.compose_multiplatform), null)
                Text("Compose: $greeting")
                Text("Koin DI: ${testMin.message}")
                Text(testMin.execute())
            }
        }
    }
}

private enum class Screen {
    Home,
    Benchmark
}