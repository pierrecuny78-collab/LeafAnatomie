package com.leafvibe.leafanatomie
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
private data class Topic(val name:String,val desc:String)
private val topics=listOf(Topic("Squelette","Os, articulations, posture et protection des organes."),Topic("Muscles","Muscles squelettiques, lisses et cardiaque."),Topic("Cœur et circulation","Cœur, vaisseaux sanguins et circulation."),Topic("Respiration","Poumons, voies respiratoires et échanges gazeux."),Topic("Digestion","Organes digestifs, nutriments et absorption."),Topic("Système nerveux","Cerveau, moelle épinière et nerfs."),Topic("Organes des sens","Vue, audition, odorat, goût et toucher."),Topic("Peau","Épiderme, derme et fonctions protectrices."),Topic("Reins et urines","Filtration du sang et équilibre hydrique."),Topic("Système immunitaire","Défenses de l’organisme, globules blancs et mémoire immunitaire."),Topic("Système endocrinien","Glandes, hormones et régulation des grandes fonctions."),Topic("Système lymphatique","Lymphe, ganglions et circulation des cellules immunitaires."),Topic("Système reproducteur","Organes reproducteurs et fonctions biologiques."),Topic("Sang","Globules rouges, globules blancs, plaquettes et plasma."))
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{AnatomyHome()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun AnatomyHome(){var q by remember{mutableStateOf("")};var chosen by remember{mutableStateOf<Topic?>(null)};var tab by remember{mutableStateOf("Atlas")};val context=androidx.compose.ui.platform.LocalContext.current;val prefs=remember{context.getSharedPreferences("leaf_anatomie",0)};var fav by remember{mutableStateOf(prefs.getStringSet("favorites", emptySet())?.toSet()?: emptySet())};val list=topics.filter{it.name.contains(q,true)||it.desc.contains(q,true)}
MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF9B5546))){Scaffold(topBar={TopAppBar(title={Column { Text("LeafAnatomie"); Text("Atlas du corps humain", style=MaterialTheme.typography.labelSmall) }})}){p->LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
item{Text("Comprendre le corps humain",style=MaterialTheme.typography.headlineSmall);Text("Explore les grands systèmes, apprends les fonctions des organes et révise les notions essentielles.")}
item{Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){listOf("Atlas","Favoris","Quiz").forEach{FilterChip(selected=tab==it,onClick={tab=it},label={Text(it)})}}}
if(tab=="Quiz"){item{Text("Question de révision",style=MaterialTheme.typography.titleLarge);Text("Quel organe propulse le sang dans l'organisme ?");var answer by remember{mutableStateOf("")};listOf("Le foie","Le cœur","Les poumons").forEach{Row{RadioButton(selected=answer==it,onClick={answer=it});Text(it,Modifier.padding(top=12.dp))}};Text(if(answer=="Le cœur")"Exact ! Le cœur propulse le sang." else if(answer.isNotEmpty())"Pas tout à fait. Réessaie." else "Choisis une réponse.")}}
else{item{OutlinedTextField(q,{q=it},Modifier.fillMaxWidth(),label={Text("Rechercher un organe ou un système")},singleLine=true)}
val shown=if(tab=="Favoris")list.filter{fav.contains(it.name)}else list
items(shown){t->ElevatedCard(onClick={chosen=t},modifier=Modifier.fillMaxWidth()){Row(Modifier.padding(14.dp)){Column(Modifier.weight(1f)){Text(t.name,style=MaterialTheme.typography.titleMedium);Text(t.desc,style=MaterialTheme.typography.bodyMedium)};TextButton(onClick={fav=if(fav.contains(t.name))fav-t.name else fav+t.name;prefs.edit().putStringSet("favorites",fav).apply()}){Text(if(fav.contains(t.name))"★" else "☆")}}}}
}
chosen?.let{t->item{ElevatedCard{Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text(t.name,style=MaterialTheme.typography.titleLarge);Text(t.desc);Text("Fiche à compléter : schéma annoté, localisation, rôle, fonctionnement, vocabulaire, sources pédagogiques et quiz.");OutlinedButton(onClick={chosen=null}){Text("Retour à l'atlas")}}}}}
}}}}
