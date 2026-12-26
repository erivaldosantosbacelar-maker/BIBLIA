package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.corpus.CulturalContextData
import com.example.data.corpus.CulturalSphere
import com.example.data.corpus.CulturalTopic
import com.example.data.model.BibleCatalog
import com.example.data.model.Testament
import com.example.ui.components.PhoneticGuideText
import com.example.ui.components.testamentAccentColor
import com.example.ui.components.testamentContainerColor
import com.example.ui.components.testamentOnContainerColor
import com.example.ui.theme.EditorialSerifFamily
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CulturalContextScreen(
    initialTestament: Testament,
    onOpenPassage: (String) -> Unit,
    onAskAiAboutTopic: (String) -> Unit,
    onBack: () -> Unit
) {
    var selectedTab by remember(initialTestament) {
        mutableIntStateOf(if (initialTestament == Testament.NEW) 1 else 0)
    }
    var selectedOtCategory by remember { mutableStateOf("Todas") }
    var selectedNtSphere by remember { mutableStateOf<CulturalSphere?>(null) }
    var expandedTopicIds by remember {
        mutableStateOf(setOf("ot_berit", "nt_jewish_synagogue"))
    }

    val currentTestament = if (selectedTab == 0) Testament.OLD else Testament.NEW
    val accent = testamentAccentColor(currentTestament)

    val displayedTopics = remember(selectedTab, selectedOtCategory, selectedNtSphere) {
        if (selectedTab == 0) {
            if (selectedOtCategory == "Todas") {
                CulturalContextData.oldTestamentTopics
            } else {
                CulturalContextData.oldTestamentTopics.filter { it.category == selectedOtCategory }
            }
        } else {
            val sphere = selectedNtSphere
            if (sphere == null) {
                CulturalContextData.newTestamentTopics
            } else {
                CulturalContextData.newTestamentTopics.filter { it.sphere == sphere }
            }
        }
    }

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
                        modifier = Modifier.testTag("cultural_back_button")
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
                            text = "Contexto Cultural e Costumes",
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (selectedTab == 0) {
                                "AT · Cultura Judaica Completa"
                            } else {
                                "NT · Judaica, Grega e Romana"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .windowInsetsPadding(WindowInsets.navigationBars),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                PrimaryTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.background
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = {
                            Text(
                                text = "AT · Cultura Judaica",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        modifier = Modifier.testTag("cultural_tab_ot")
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = {
                            Text(
                                text = "NT · Jud., Grega e Rom.",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        modifier = Modifier.testTag("cultural_tab_nt")
                    )
                }

                // Filter chip row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (selectedTab == 0) {
                        CulturalContextData.otCategories.forEach { cat ->
                            FilterChip(
                                selected = selectedOtCategory == cat,
                                onClick = { selectedOtCategory = cat },
                                label = { Text(cat, style = MaterialTheme.typography.labelMedium) },
                                modifier = Modifier.testTag("cultural_ot_filter_${cat.lowercase().replace(' ', '_')}")
                            )
                        }
                    } else {
                        FilterChip(
                            selected = selectedNtSphere == null,
                            onClick = { selectedNtSphere = null },
                            label = { Text("Todas (3 culturas)", style = MaterialTheme.typography.labelMedium) },
                            modifier = Modifier.testTag("cultural_nt_filter_all")
                        )
                        listOf(
                            CulturalSphere.JEWISH_NT,
                            CulturalSphere.GREEK_NT,
                            CulturalSphere.ROMAN_NT
                        ).forEach { sphere ->
                            FilterChip(
                                selected = selectedNtSphere == sphere,
                                onClick = { selectedNtSphere = sphere },
                                label = { Text(sphere.label, style = MaterialTheme.typography.labelMedium) },
                                modifier = Modifier.testTag("cultural_nt_filter_${sphere.name.lowercase()}")
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item(key = "intro_$selectedTab") {
                        CulturalIntroBanner(testament = currentTestament)
                    }

                    itemsIndexed(
                        items = displayedTopics,
                        key = { _, topic -> topic.id }
                    ) { _, topic ->
                        val isExpanded = topic.id in expandedTopicIds
                        CulturalTopicCard(
                            topic = topic,
                            expanded = isExpanded,
                            onToggleExpand = {
                                expandedTopicIds = if (isExpanded) {
                                    expandedTopicIds - topic.id
                                } else {
                                    expandedTopicIds + topic.id
                                }
                            },
                            onOpenReference = { bookOrder, chapter ->
                                onOpenPassage(BibleCatalog.chapterId(bookOrder, chapter))
                            },
                            onAskAi = {
                                val sphereDesc = if (topic.testament == Testament.OLD) {
                                    "cultura e costumes judaicos do Antigo Testamento"
                                } else {
                                    "contexto cultural do Novo Testamento (${topic.sphere.label}) em diálogo com o mundo judaico, grego e romano"
                                }
                                onAskAiAboutTopic(
                                    "Aprofunde o tema \"${topic.title}\" (${topic.originalTerm}) dentro do $sphereDesc, explicando exemplos práticos nas Escrituras e como esse costume ilumina a leitura bíblica hoje."
                                )
                            }
                        )
                    }

                    item(key = "bottom_pad") {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun CulturalIntroBanner(testament: Testament) {
    val container = testamentContainerColor(testament)
    val onContainer = testamentOnContainerColor(testament)
    val accent = testamentAccentColor(testament)

    Surface(
        color = container.copy(alpha = 0.72f),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(0.75.dp, accent.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.AccountBalance,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (testament == Testament.OLD) {
                        "Costumes e Cultura Judaica Completa (AT)"
                    } else {
                        "Os Três Mundos do Novo Testamento"
                    },
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = onContainer
                )
                Text(
                    text = if (testament == Testament.OLD) {
                        "Compreenda a aliança (berit), o Tabernáculo, as 7 Festas do Senhor, o Shabat, a vida familiar, as leis de pureza, a justiça à porta da cidade e a cosmovisão hebraica que moldam Gênesis a Malaquias."
                    } else {
                        "O Novo Testamento nasce na encruzilhada de três culturas: a fé e os costumes judaicos do Segundo Templo, a língua e a filosofia grega helenística, e o direito, o exército e a sociedade do Império Romano."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    lineHeight = 19.sp,
                    color = onContainer.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CulturalTopicCard(
    topic: CulturalTopic,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onOpenReference: (Int, Int) -> Unit,
    onAskAi: () -> Unit
) {
    val sphereAccent = sphereAccentColor(topic.sphere, topic.testament)

    Surface(
        onClick = onToggleExpand,
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = if (expanded) 1.dp else 0.75.dp,
            color = if (expanded) sphereAccent.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cultural_topic_${topic.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        color = sphereAccent.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (topic.testament == Testament.OLD) topic.category else topic.sphere.label,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = sphereAccent,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = topic.eraLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Icon(
                    imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Recolher" else "Expandir",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = topic.title,
                fontFamily = EditorialSerifFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 19.sp,
                lineHeight = 25.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Original term + PT-BR phonetic guide
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = topic.originalTerm,
                    fontFamily = if (topic.testament == Testament.OLD) HebrewScriptFamily else GreekScriptFamily,
                    fontSize = if (topic.testament == Testament.OLD) 18.sp else 14.5.sp,
                    color = sphereAccent
                )
            }
            PhoneticGuideText(
                phoneticText = topic.pronunciationPt,
                accentColor = sphereAccent,
                fontSize = 13.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = topic.summary,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 21.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(modifier = Modifier.padding(top = 12.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = topic.details,
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 22.5.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Text(
                                text = "COSTUMES E PRÁTICAS DA ÉPOCA",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.7.sp
                                ),
                                color = sphereAccent
                            )
                            topic.customsHighlights.forEach { bullet ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 7.dp)
                                            .size(5.dp)
                                            .clip(CircleShape)
                                            .background(sphereAccent)
                                    )
                                    Text(
                                        text = bullet,
                                        style = MaterialTheme.typography.bodySmall,
                                        lineHeight = 19.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "PASSAGENS-CHAVE PARA LER",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.7.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        topic.references.forEach { ref ->
                            AssistChip(
                                onClick = { onOpenReference(ref.bookOrder, ref.chapter) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Outlined.MenuBook,
                                        contentDescription = null,
                                        tint = sphereAccent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = { Text(ref.label) },
                                modifier = Modifier.testTag("cultural_ref_${topic.id}_${ref.bookOrder}_${ref.chapter}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    FilledTonalButton(
                        onClick = onAskAi,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("cultural_ask_ai_${topic.id}"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Aprofundar este costume com IA")
                    }
                }
            }
        }
    }
}

@Composable
private fun sphereAccentColor(sphere: CulturalSphere, testament: Testament): Color = when (sphere) {
    CulturalSphere.JEWISH_OT -> testamentAccentColor(Testament.OLD)
    CulturalSphere.JEWISH_NT -> testamentAccentColor(Testament.OLD)
    CulturalSphere.GREEK_NT -> testamentAccentColor(Testament.NEW)
    CulturalSphere.ROMAN_NT -> MaterialTheme.colorScheme.tertiary
}
