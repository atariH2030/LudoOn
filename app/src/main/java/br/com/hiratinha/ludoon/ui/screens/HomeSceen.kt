// Caminho: LudoOn/app/src/main/java/br/com/hiratinha/ludoon/ui/screens/HomeSceen.kt

package br.com.hiratinha.ludoon.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.material3.Scaffold // <-- ADICIONADO
import androidx.compose.material3.MaterialTheme // <-- ADICIONADO
import androidx.compose.material3.Text // <-- ADICIONADO
import androidx.compose.foundation.background // <-- ADICIONADO
import androidx.compose.foundation.layout.Box // <-- ADICIONADO
import androidx.compose.foundation.layout.fillMaxSize // <-- ADICIONADO
import androidx.compose.foundation.layout.padding // <-- ADICIONADO
import androidx.compose.ui.Modifier // <-- ADICIONADO
import androidx.compose.ui.Alignment // <-- ADICIONADO
import androidx.compose.ui.tooling.preview.Preview // <-- ADICIONADO
import br.com.hiratinha.ludoon.ui.components.LudoOnTopBar // <-- ADICIONADO
import br.com.hiratinha.ludoon.ui.components.LudoOnBottomBar // <-- ADICIONADO

@Composable
fun HomeScreen() {
    Scaffold(
        topBar = { LudoOnTopBar() },
        bottomBar = { LudoOnBottomBar() },
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Feeds aqui")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(modifier: Modifier = Modifier) {
    HomeScreen()
}