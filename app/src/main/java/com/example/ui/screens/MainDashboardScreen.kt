package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.BiologyTab
import com.example.ui.BiologyViewModel
import com.example.ui.components.*
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainDashboardScreen(
    viewModel: BiologyViewModel,
    modifier: Modifier = Modifier
) {
    val selectedChapterId by viewModel.selectedChapterId.collectAsStateWithLifecycle()
    val activeTab by viewModel.activeTab.collectAsStateWithLifecycle()
    val selectedTopicId by viewModel.selectedTopicId.collectAsStateWithLifecycle()
    val isTopicBookmarked by viewModel.isCurrentTopicBookmarked.collectAsStateWithLifecycle(initialValue = false)
    val selectedHotspotId by viewModel.selectedHotspotId.collectAsStateWithLifecycle()

    // Interactive games state
    val fatherAllele by viewModel.fatherAllele.collectAsStateWithLifecycle()
    val motherAllele by viewModel.motherAllele.collectAsStateWithLifecycle()
    val dnaMatched by viewModel.dnaMatchedSequence.collectAsStateWithLifecycle()
    val dnaActiveIdx by viewModel.dnaActiveIndex.collectAsStateWithLifecycle()
    val dnaGameComplete by viewModel.dnaGameComplete.collectAsStateWithLifecycle()
    val pcrStep by viewModel.pcrStep.collectAsStateWithLifecycle()

    // Quiz states
    val currentQuestionIdx by viewModel.currentQuestionIndex.collectAsStateWithLifecycle()
    val quizSelectedOption by viewModel.quizSelectedOption.collectAsStateWithLifecycle()
    val isAnswerSubmitted by viewModel.isAnswerSubmitted.collectAsStateWithLifecycle()
    val quizScoreCount by viewModel.quizScoreCount.collectAsStateWithLifecycle()
    val isQuizFinished by viewModel.isQuizFinished.collectAsStateWithLifecycle()

    // Room Database scores & bookmarks list
    val historyScores by viewModel.quizScores.collectAsStateWithLifecycle()
    val bookmarksList by viewModel.bookmarks.collectAsStateWithLifecycle()

    val activeChapter = BiologyCurriculum.getChapterById(selectedChapterId) ?: BiologyCurriculum.chapters.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(NaturalPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "🌱",
                                fontSize = 20.sp
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                "BioSphere",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = NaturalText,
                                lineHeight = 20.sp
                            )
                            Text(
                                "Class 12 • Biology",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = NaturalMuted
                            )
                        }
                    }
                },
                actions = {
                    // Quick badge indicator counters showing quiz achievements completed out of 5 chapters
                    val completedQuizCount = historyScores.filter { it.score >= (it.totalQuestions * 0.6) }.size
                    BadgeGroup(
                        icon = Icons.Default.Star,
                        label = "$completedQuizCount / 5 Badges",
                        color = NaturalBronze
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    scrolledContainerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // STEP 1: CHAPTERS CAROUSEL SHELF SELECTOR
            ChaptersSelectorCarousel(
                selectedChapterId = selectedChapterId,
                onChapterSelected = { id -> viewModel.selectChapter(id) }
            )

            // Dynamic short chapter card banner to orient the student
            ChapterDetailsCard(activeChapter = activeChapter)

            // STEP 2: MODE SELECTOR TABS (Notes / Interactive Diagrams / Quizzes)
            TabSelector(
                activeTab = activeTab,
                onTabSelected = { tab -> viewModel.selectTab(tab) }
            )

            // STEP 3: MAIN PANEL SWAP LAYER
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (activeTab) {
                    BiologyTab.NOTES -> {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Box(modifier = Modifier.weight(1f)) {
                                HandwrittenNotesViewer(
                                    chapterId = selectedChapterId,
                                    topicId = selectedTopicId,
                                    isBookmarked = isTopicBookmarked,
                                    onTopicSelected = { tid -> viewModel.selectTopic(tid) },
                                    onBookmarkToggled = { tid, cid, tt ->
                                        viewModel.toggleBookmark(tid, cid, tt)
                                    }
                                )
                            }

                            // Bookmarks footer bar if there are any references
                            if (bookmarksList.isNotEmpty()) {
                                BookmarksShelf(
                                    bookmarksList = bookmarksList,
                                    onJumpToBookmark = { cid, tid ->
                                        viewModel.selectChapter(cid)
                                        viewModel.selectTab(BiologyTab.NOTES)
                                        viewModel.selectTopic(tid)
                                    }
                                )
                            }
                        }
                    }
                    BiologyTab.DIAGRAMS -> {
                        InteractiveDiagramSelector(
                            chapterId = selectedChapterId,
                            selectedHotspotId = selectedHotspotId,
                            onHotspotSelected = { hid -> viewModel.selectHotspot(hid) },
                            fatherAllele = fatherAllele,
                            motherAllele = motherAllele,
                            onFatherAlleleChange = { val1 -> viewModel.setFatherAllele(val1) },
                            onMotherAlleleChange = { val2 -> viewModel.setMotherAllele(val2) },
                            dnaMatched = dnaMatched,
                            dnaActiveIdx = dnaActiveIdx,
                            dnaGameComplete = dnaGameComplete,
                            onSubmitDnaMatch = { baseStr -> viewModel.submitDnaMatch(baseStr) },
                            onResetDnaGame = { viewModel.resetDnaGame() },
                            pcrStep = pcrStep,
                            onNextPcrStep = { viewModel.nextPcrStep() },
                            onResetPcrGame = { viewModel.resetPcrGame() }
                        )
                    }
                    BiologyTab.QUIZ -> {
                        QuizPanel(
                            chapterId = selectedChapterId,
                            currentQuestionIdx = currentQuestionIdx,
                            selectedOption = quizSelectedOption,
                            isAnswerSubmitted = isAnswerSubmitted,
                            scoreCount = quizScoreCount,
                            isFinished = isQuizFinished,
                            historyScores = historyScores,
                            onSelectOption = { optIdx -> viewModel.selectQuizOption(optIdx) },
                            onSubmitAnswer = { actIdx -> viewModel.submitQuizAnswer(actIdx) },
                            onNextQuestion = { totCount -> viewModel.nextQuizQuestion(totCount) },
                            onResetQuiz = { viewModel.resetQuiz() }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BadgeGroup(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f)),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(0.5.dp, color.copy(alpha = 0.5f)),
        modifier = Modifier.padding(end = 12.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun ChaptersSelectorCarousel(
    selectedChapterId: String,
    onChapterSelected: (String) -> Unit
) {
    Column {
        Text(
            text = "📚 SELECT CHAPTER SYLLABUS",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 4.dp)
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(BiologyCurriculum.chapters) { item ->
                val isSelected = item.id == selectedChapterId
                val containerColor = if (isSelected) NaturalPrimary else NaturalSoftBg
                val borderColor = if (isSelected) NaturalPrimary else NaturalBorder

                Card(
                    modifier = Modifier
                        .width(180.dp)
                        .clickable { onChapterSelected(item.id) }
                        .testTag("chapter_btn_${item.id}"),
                    colors = CardDefaults.cardColors(containerColor = containerColor),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(if (isSelected) 1.5.dp else 0.5.dp, borderColor)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Badge(
                                    containerColor = if (isSelected) Color.White.copy(alpha = 0.2f) else Color(0xFFE7EFDE),
                                    contentColor = if (isSelected) Color.White else NaturalOnContainer
                                ) {
                                    Text(
                                        text = item.category,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                    )
                                }

                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.title,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else NaturalText,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                lineHeight = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChapterDetailsCard(activeChapter: Chapter) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = NaturalContainer),
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(0.5.dp, NaturalBorder)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(100.dp))
                    .background(NaturalPrimary)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "Resume Learning",
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    letterSpacing = 0.5.sp
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = activeChapter.title,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = NaturalOnContainer,
                lineHeight = 22.sp
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = activeChapter.summary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = NaturalPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            // Dynamic Progress track matching 65% from the custom CSS/HTML design template
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.5f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(0.65f)
                            .clip(CircleShape)
                            .background(NaturalPrimary)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "65%",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = NaturalOnContainer
                )
            }
        }
    }
}

@Composable
fun TabSelector(
    activeTab: BiologyTab,
    onTabSelected: (BiologyTab) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(NaturalSoftBg)
            .border(0.5.dp, NaturalBorder, RoundedCornerShape(24.dp))
            .padding(4.dp)
    ) {
        val tabsList = listOf(
            Triple(BiologyTab.NOTES, "📔 Note Paper", "btn_tab_notes"),
            Triple(BiologyTab.DIAGRAMS, "🔬 Workshops", "btn_tab_diags"),
            Triple(BiologyTab.QUIZ, "🧠 Brain Quiz", "btn_tab_quiz")
        )

        tabsList.forEach { (tab, label, tag) ->
            val isActive = activeTab == tab
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        if (isActive) NaturalPrimary
                        else Color.Transparent
                    )
                    .clickable { onTabSelected(tab) }
                    .padding(vertical = 10.dp)
                    .testTag(tag),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isActive) Color.White
                    else NaturalMuted
                )
            }
        }
    }
}

@Composable
fun BookmarksShelf(
    bookmarksList: List<Bookmark>,
    onJumpToBookmark: (String, String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .border(width = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = "⭐ YOUR BOOKMARKED LECTURES",
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            modifier = Modifier.padding(start = 16.dp, bottom = 4.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(bookmarksList) { bookmark ->
                Card(
                    modifier = Modifier
                        .clickable { onJumpToBookmark(bookmark.chapterId, bookmark.topicId) }
                        .testTag("bookmark_chip_${bookmark.topicId}"),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7)),
                    border = BorderStroke(0.5.dp, Color(0xFFFFF59D)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = BioGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = bookmark.topicTitle,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037)
                        )
                    }
                }
            }
        }
    }
}
