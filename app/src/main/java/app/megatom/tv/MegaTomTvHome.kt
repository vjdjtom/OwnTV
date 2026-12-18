package app.megatom.tv

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Gerado pela IA MegaTom (Kaggle CPU) e revisto/validado. Sem fontes/chaves embutidas.
data class TvItem(val title: String)

@Composable
fun MegaTomTvHome(labels: List<String>, rows: List<List<TvItem>>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize(), contentPadding = PaddingValues(32.dp), verticalArrangement = Arrangement.spacedBy(28.dp)) {
        items(labels.zip(rows)) { (label, row) ->
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                BasicText(label, style = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.SemiBold))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(row) { item ->
                        Box(modifier = Modifier.width(220.dp).background(Color.DarkGray).padding(16.dp)) {
                            BasicText(item.title, style = TextStyle(color = Color.White, fontSize = 18.sp))
                        }
                    }
                }
            }
        }
    }
}
