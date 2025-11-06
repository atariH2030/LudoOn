// Caminho: LudoOn/app/src/main/java/br/com/hiratinha/ludoon/ui/components/LudoOnBottomBar.kt

package br.com.hiratinha.ludoon.ui.components // <-- ADICIONADO

import androidx.compose.foundation.clickable // <-- ADICIONADO
import androidx.compose.foundation.layout.Box // <-- ADICIONADO
import androidx.compose.foundation.layout.Row // <-- ADICIONADO
import androidx.compose.foundation.layout.fillMaxWidth // <-- ADICIONADO
import androidx.compose.foundation.layout.height // <-- ADICIONADO
import androidx.compose.foundation.layout.padding // <-- ADICIONADO
import androidx.compose.foundation.layout.size // <-- ADICIONADO
import androidx.compose.material.icons.Icons // <-- ADICIONADO
import androidx.compose.material.icons.automirrored.outlined.Send // <-- ADICIONADO
import androidx.compose.material.icons.filled.Home // <-- ADICIONADO
import androidx.compose.material.icons.outlined.Home // <-- ADICIONADO
import androidx.compose.material.icons.outlined.Person // <-- ADICIONADO
import androidx.compose.material.icons.outlined.Search // <-- ADICIONADO
import androidx.compose.material.icons.outlined.VideoLibrary // <-- ADICIONADO
import androidx.compose.material3.BottomAppBar // <-- ADICIONADO
import androidx.compose.material3.Icon // <-- ADICIONADO
import androidx.compose.material3.MaterialTheme // <-- ADICIONADO
import androidx.compose.material3.Scaffold // <-- ADICIONADO
import androidx.compose.material3.Text // <-- ADICIONADO
import androidx.compose.runtime.Composable // <-- ADICIONADO
import androidx.compose.runtime.getValue // <-- ADICIONADO
import androidx.compose.runtime.mutableIntStateOf // <-- ADICIONADO
import androidx.compose.runtime.remember // <-- ADICIONADO
import androidx.compose.runtime.setValue // <-- ADICIONADO
import androidx.compose.ui.Alignment // <-- ADICIONADO
import androidx.compose.ui.Modifier // <-- ADICIONADO
import androidx.compose.ui.graphics.Color // <-- ADICIONADO
import androidx.compose.ui.graphics.vector.ImageVector // <-- ADICIONADO
import androidx.compose.ui.tooling.preview.Preview // <-- ADICIONADO
import androidx.compose.ui.unit.dp // <-- ADICIONADO
import br.com.hiratinha.ludoon.ui.theme.iconBottomBar // <-- ADICIONADO

// Modelo dos itens da BottomBar
data class BottomBarItem(
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector? = null,
)

@Composable
fun LudoOnBottomBar() {
    var selectedIndex by remember { mutableIntStateOf(0) }

    val items = listOf(
        BottomBarItem("Home", Icons.Outlined.Home, Icons.Filled.Home),
        BottomBarItem("Reels", Icons.Outlined.VideoLibrary),
        BottomBarItem("Shop", Icons.AutoMirrored.Outlined.Send),
        BottomBarItem("Search", Icons.Outlined.Search),
        BottomBarItem("Profile", Icons.Outlined.Person)
    )

    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { selectedIndex = index },
                    contentAlignment = Alignment.Center
                ) {
                    BottomIcon(
                        icon = if (selectedIndex == index && item.selectedIcon != null)
                            item.selectedIcon
                        else
                            item.icon,
                        contentDesc = item.label,
                        isSelected = selectedIndex == index
                    )
                }
            }
        }
    }
}

@Composable
fun BottomIcon(
    icon: ImageVector,
    contentDesc: String,
    isSelected: Boolean
) {
    Icon(
        imageVector = icon,
        contentDescription = contentDesc,
        tint = if (isSelected) Color.Black else Color.Gray,
        modifier = Modifier.size(iconBottomBar)
    )
}

@Preview(showBackground = true)
@Composable
fun LudoOnBottomBarPreview() {
    Scaffold(
        bottomBar = { LudoOnBottomBar() }
    ) { innerPadding ->
        Text(
            text = "Conteúdo do feed aqui",
            modifier = Modifier.padding(innerPadding)
        )
    }
}