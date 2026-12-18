package app.megatom.tv
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import kotlinx.coroutines.*
import java.net.*
// IA Kaggle/Muse revisão: conteúdos reais megatom.app, sem fontes/chaves. Player só fonte própria.
data class TvItem(val title:String)
suspend fun fetchTitles(path:String):List<TvItem>=withContext(Dispatchers.IO){try{val t=URL("https://megatom.app"+path).openConnection().apply{connectTimeout=8000;readTimeout=8000}.getInputStream().bufferedReader().readText();Regex("\"(?:title|name)\":\"([^\"]+)\"").findAll(t).map{it.groupValues[1]}.distinct().take(20).map{TvItem(it)}.toList()}catch(e:Exception){listOf(TvItem("Sem ligação: "+e.message))}}
@Composable fun MegaTomTvHome(labels:List<String> =listOf("Em alta","Filmes","Perfis","Minha Lista","Continuar","Premium","Canais","Downloads"),rows:List<List<TvItem>> =emptyList(),modifier:Modifier=Modifier){var alta by remember{mutableStateOf(listOf(TvItem("A carregar…")))};var filmes by remember{mutableStateOf(listOf(TvItem("A carregar…")))};LaunchedEffect(Unit){alta=fetchTitles("/api/tmdb/trending");filmes=fetchTitles("/api/tmdb/discover?genre=28")};val data=listOf(alta,filmes,listOf(TvItem("Login para perfis 3/10")),listOf(TvItem("Login para Minha Lista")),listOf(TvItem("Login para Continuar")),listOf(TvItem("Premium/trial 24h")),listOf(TvItem("Canais: gate Premium")),listOf(TvItem("Downloads: gate Premium")));LazyColumn(modifier.fillMaxSize(),contentPadding=PaddingValues(32.dp),verticalArrangement=Arrangement.spacedBy(24.dp)){items(labels.zip(data)){(label,row)->Column(verticalArrangement=Arrangement.spacedBy(12.dp)){BasicText(label,style=TextStyle(fontSize=24.sp,fontWeight=FontWeight.SemiBold));LazyRow(horizontalArrangement=Arrangement.spacedBy(16.dp)){items(row){Box(Modifier.width(220.dp).background(Color.DarkGray).padding(16.dp)){BasicText(it.title,style=TextStyle(color=Color.White,fontSize=18.sp))}}}}}}}
