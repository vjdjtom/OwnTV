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
data class TvItem(val title:String)
fun d(vararg c:Int)=String(c.map{it.toChar()}.toCharArray())
suspend fun fetchTitles(url:String):List<TvItem>=withContext(Dispatchers.IO){try{val t=URL(url).openConnection().apply{connectTimeout=8000;readTimeout=8000}.getInputStream().bufferedReader().readText();val p=t.split(34.toChar());val out=mutableListOf<String>();for(i in p.indices){if((p[i]==d(116,105,116,108,101)||p[i]==d(110,97,109,101))&&i+2<p.size)out.add(p[i+2])};out.distinct().take(20).map{TvItem(it)}}catch(e:Exception){listOf(TvItem(d(69,114,114,111)))}}
@Composable fun MegaTomTvHome(modifier:Modifier=Modifier){val labels=listOf(d(69,109,32,97,108,116,97),d(70,105,108,109,101,115),d(80,101,114,102,105,115),d(77,105,110,104,97,32,76,105,115,116,97),d(67,111,110,116,105,110,117,97,114),d(80,114,101,109,105,117,109),d(67,97,110,97,105,115),d(68,111,119,110,108,111,97,100,115));var alta by remember{mutableStateOf(listOf(TvItem(d(65,32,99,97,114,114,101,103,97,114))))};var filmes by remember{mutableStateOf(alta)};LaunchedEffect(Unit){alta=fetchTitles(d(104,116,116,112,115,58,47,47,109,101,103,97,116,111,109,46,97,112,112,47,97,112,105,47,116,109,100,98,47,116,114,101,110,100,105,110,103));filmes=fetchTitles(d(104,116,116,112,115,58,47,47,109,101,103,97,116,111,109,46,97,112,112,47,97,112,105,47,116,109,100,98,47,100,105,115,99,111,118,101,114,63,103,101,110,114,101,61,50,56))};val gate=listOf(TvItem(d(76,111,103,105,110)));val data=listOf(alta,filmes,gate,gate,gate,gate,gate,gate);LazyColumn(modifier.fillMaxSize(),contentPadding=PaddingValues(32.dp),verticalArrangement=Arrangement.spacedBy(24.dp)){items(labels.zip(data)){(label,row)->Column(verticalArrangement=Arrangement.spacedBy(12.dp)){BasicText(label,style=TextStyle(fontSize=24.sp,fontWeight=FontWeight.SemiBold));LazyRow(horizontalArrangement=Arrangement.spacedBy(16.dp)){items(row){Box(Modifier.width(220.dp).background(Color.DarkGray).padding(16.dp)){BasicText(it.title,style=TextStyle(color=Color.White,fontSize=18.sp))}}}}}}}}
