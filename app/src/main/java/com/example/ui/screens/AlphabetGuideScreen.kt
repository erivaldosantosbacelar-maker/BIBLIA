package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.example.data.model.AlphabetEntry
import com.example.data.model.Testament
import com.example.ui.components.testamentAccentColor
import com.example.ui.components.testamentContainerColor
import com.example.ui.components.testamentOnContainerColor
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphabetGuideScreen(
    initialTestament: Testament,
    hebrewAlphabet: List<AlphabetEntry>,
    greekAlphabet: List<AlphabetEntry>,
    onBack: () -> Unit
) {
    var selectedTab by remember(initialTestament) {
        mutableIntStateOf(if (initialTestament == Testament.NEW) 1 else 0)
    }

    val currentTestament = if (selectedTab == 0) Testament.OLD else Testament.NEW
    val entries = if (selectedTab == 0) hebrewAlphabet else greekAlphabet
    val accent = testamentAccentColor(currentTestament)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("alphabet_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "Guia de Alfabetos",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = "Transliteração e pronúncia em português",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PrimaryTabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.background,
                modifier = Modifier.widthIn(max = 680.dp)
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Hebraico (Alefbet)") },
                    modifier = Modifier.testTag("tab_hebrew")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Grego (Koinê)") },
                    modifier = Modifier.testTag("tab_greek")
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .windowInsetsPadding(WindowInsets.navigationBars),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "intro") {
                    Surface(
                        color = testamentContainerColor(currentTestament),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (selectedTab == 0) {
                                "O hebraico é lido da direita para a esquerda (←). As vogais tradicionais (niqqud) são pequenos pontos e traços colocados abaixo ou acima das consoantes."
                            } else {
                                "O grego koinê é lido da esquerda para a direita (→). As vogais longas 'η' e 'ω' são transliteradas como 'ē' e 'ō' para distinguir dos sons breves 'ε' e 'ο'."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 19.sp,
                            color = testamentOnContainerColor(currentTestament),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                items(items = entries, key = { "${currentTestament.shortLabel}_${it.name}" }) { entry ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = testamentContainerColor(currentTestament),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.size(60.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (entry.finalForm != null) {
                                            "${entry.symbol} ${entry.finalForm}"
                                        } else {
                                            entry.symbol
                                        },
                                        fontFamily = if (selectedTab == 0) {
                                            HebrewScriptFamily
                                        } else {
                                            GreekScriptFamily
                                        },
                                        fontSize = if (entry.symbol.length > 2) 17.sp else 26.sp,
                                        color = testamentOnContainerColor(currentTestament),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = entry.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        Text(
                                            text = entry.transliteration,
                                            fontFamily = GreekScriptFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = accent,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = entry.pronunciationPt,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    CompositionLocalProvider(
                                        LocalLayoutDirection provides if (selectedTab == 0) {
                                            LayoutDirection.Rtl
                                        } else {
                                            LayoutDirection.Ltr
                                        }
                                    ) {
                                        Text(
                                            text = entry.exampleOriginal,
                                            fontFamily = if (selectedTab == 0) {
                                                HebrewScriptFamily
                                            } else {
                                                GreekScriptFamily
                                            },
                                            fontSize = if (selectedTab == 0) 16.sp else 14.sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = "(${entry.exampleTranslit})",
                                        fontFamily = GreekScriptFamily,
                                        fontStyle = FontStyle.Italic,
                                        fontSize = 12.5.sp,
                                        color = accent
                                    )
                                    Text(
                                        text = "· ${entry.exampleMeaning}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
