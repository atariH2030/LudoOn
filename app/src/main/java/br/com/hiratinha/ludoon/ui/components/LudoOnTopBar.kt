// Caminho: LudoOn/app/src/main/java/br/com/hiratinha/ludoon/ui/components/LudoOnTopBar.kt

package br.com.hiratinha.ludoon.ui.components // <-- ADICIONADO

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons // <-- ADICIONADO
import androidx.compose.material.icons.filled.Add // <-- ADICIONADO
import androidx.compose.material.icons.filled.FavoriteBorder // <-- ADICIONADO
import androidx.compose.material3.Icon // <-- ADICIONADO
import androidx.compose.material3.IconButton // <-- ADICIONADO
import androidx.compose.material3.MaterialTheme // <-- ADICIONADO
import androidx.compose.material3.TopAppBar // <-- ADICIONADO
import androidx.compose.material3.TopAppBarDefaults // <-- ADICIONADO
import androidx.compose.foundation.layout.size // <-- ADICIONADO
import br.com.hiratinha.ludoon.ui.theme.iconTopBar // <-- ADICIONADO

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LudoOnTopBar(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {},
    onLikeClick: () -> Unit = {},
    addIcon: ImageVector = Icons.Filled.Add,
    likeIcon: ImageVector = Icons.Filled.FavoriteBorder,
) {
    val colors = TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.background
    )

    TopAppBar(
        modifier = modifier,
        colors = colors,
        title = { AppLogo() }, // <-- AppLogo() também precisa estar no mesmo pacote ou ser importado
        actions = {
            IconButton(onClick = onAddClick) {
                Icon(
                    imageVector = addIcon,
                    contentDescription = "Add",
                    modifier = Modifier.size(iconTopBar)
                )
            }

            IconButton(onClick = onLikeClick) {
                Icon(
                    imageVector = likeIcon,
                    contentDescription = "Likes",
                    modifier = Modifier.size(iconTopBar)
                )
            }
        }
    )
}