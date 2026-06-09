package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*

@Composable
fun QuizPanel(
    chapterId: String,
    currentQuestionIdx: Int,
    selectedOption: Int?,
    isAnswerSubmitted: Boolean,
    scoreCount: Int,
    isFinished: Boolean,
    historyScores: List<QuizScore>,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: (Int) -> Unit,
    onNextQuestion: (Int) -> Unit,
    onResetQuiz: () -> Unit
) {
    val chapter = BiologyCurriculum.getChapterById(chapterId) ?: return
    val totalQuestions = chapter.quizQuestions.size
    val activeQuestion = chapter.quizQuestions.getOrNull(currentQuestionIdx)

    // Historical record of scores
    val bestScore = historyScores.find { it.chapterId == chapterId }

    if (isFinished || activeQuestion == null) {
        // Quiz completed results scoreboard with beautiful performance index!
        QuizResultsCard(
            chapterTitle = chapter.title,
            score = scoreCount,
            total = totalQuestions,
            highestRecord = bestScore,
            onRestart = onResetQuiz
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Live Stats Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "CHAPTER QUIZ",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Question ${currentQuestionIdx + 1} of $totalQuestions",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Score status pill
                Badge(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(
                        text = "Score: $scoreCount",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // Simple Linear Progress Bar
            val progressRatio = (currentQuestionIdx.toFloat() + 1f) / totalQuestions.toFloat()
            LinearProgressIndicator(
                progress = { progressRatio },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = BioGreenAccent,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            // Question Section
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Text(
                    text = activeQuestion.questionText,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Start
                )
            }

            // Options List
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                activeQuestion.options.forEachIndexed { optIndex, optionText ->
                    val isSelected = selectedOption == optIndex
                    val isCorrect = optIndex == activeQuestion.correctIndex

                    // Color highlights after submission
                    val optionBgColor = when {
                        isAnswerSubmitted && isCorrect -> BioGreenAccent.copy(alpha = 0.22f)
                        isAnswerSubmitted && isSelected && !isCorrect -> BioWarmRed.copy(alpha = 0.22f)
                        isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    val optionBorderColor = when {
                        isAnswerSubmitted && isCorrect -> BioGreenAccent
                        isAnswerSubmitted && isSelected && !isCorrect -> BioWarmRed
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isAnswerSubmitted) {
                                onSelectOption(optIndex)
                            }
                            .testTag("option_$optIndex"),
                        colors = CardDefaults.cardColors(containerColor = optionBgColor),
                        border = BorderStroke(1.dp, optionBorderColor),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Checkbox status indicators
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isAnswerSubmitted && isCorrect -> BioGreenAccent
                                            isAnswerSubmitted && isSelected && !isCorrect -> BioWarmRed
                                            isSelected -> MaterialTheme.colorScheme.primary
                                            else -> Color.Transparent
                                        }
                                    )
                                    .border(
                                        width = 1.5.dp,
                                        color = if (isSelected || (isAnswerSubmitted && isCorrect)) Color.Transparent else MaterialTheme.colorScheme.outline,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isAnswerSubmitted && isCorrect) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = "Correct",
                                        tint = Color.Black,
                                        modifier = Modifier.size(16.dp)
                                    )
                                } else if (isAnswerSubmitted && isSelected && !isCorrect) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Incorrect",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                } else if (isSelected) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .background(MaterialTheme.colorScheme.onPrimary, CircleShape)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(16.dp))

                            Text(
                                text = optionText,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Explanation & Submitter Action block
            AnimatedVisibility(
                visible = isAnswerSubmitted,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Lector Explanatory Note:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = activeQuestion.explanation,
                            fontSize = 11.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (!isAnswerSubmitted) {
                        onSubmitAnswer(activeQuestion.correctIndex)
                    } else {
                        onNextQuestion(totalQuestions)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("submit_next_button"),
                enabled = selectedOption != null,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (!isAnswerSubmitted) MaterialTheme.colorScheme.primary else BioGreenAccent,
                    contentColor = if (!isAnswerSubmitted) MaterialTheme.colorScheme.onPrimary else Color.Black
                )
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (!isAnswerSubmitted) Icons.Default.Check else Icons.Default.ArrowForward,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (!isAnswerSubmitted) "Submit Answer" else "Next Question",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}

// RESULTS REPORT CARD
@Composable
fun QuizResultsCard(
    chapterTitle: String,
    score: Int,
    total: Int,
    highestRecord: QuizScore?,
    onRestart: () -> Unit
) {
    val ratingRatio = score.toFloat() / total.toFloat()
    val ratingTitle = when {
        ratingRatio >= 1.0f -> "🏆 Centurion Academic!"
        ratingRatio >= 0.8f -> "🌟 Expert Biologist"
        ratingRatio >= 0.6f -> "👍 Good Knowledge Base"
        else -> "📖 Review Notes"
    }

    val ratingDesc = when {
        ratingRatio >= 1.0f -> "Flawless score! You have completely mastered this chapter's intricacies. Keep up the legendary focus!"
        ratingRatio >= 0.8f -> "Outstanding work. You understand the core physiology and genetic laws perfectly."
        ratingRatio >= 0.6f -> "Well done. Try revisiting some diagrams and bookmarking complex subtopics to aim for 100% next time."
        else -> "Don't fret! Biology has many terms. Read the hand-written notes again, tap the diagrams, and try this quiz once more."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Achievement badge graphic
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(
                    if (ratingRatio >= 0.6f) BioGreenAccent.copy(alpha = 0.2f)
                    else BioWarmRed.copy(alpha = 0.2f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (ratingRatio >= 0.6f) Icons.Default.Star else Icons.Default.Home,
                contentDescription = null,
                tint = if (ratingRatio >= 0.6f) BioGold else BioWarmRed,
                modifier = Modifier.size(56.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Quiz Completed!",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = chapterTitle,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Live scorecard circle
        Card(
            modifier = Modifier
                .width(200.dp)
                .padding(bottom = 20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("YOUR SCORE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(
                    text = "$score / $total",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Text(
            text = ratingTitle,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = if (ratingRatio >= 0.6f) PrimaryGreen else BioWarmRed
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = ratingDesc,
            fontSize = 12.sp,
            lineHeight = 18.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
        )

        // Historical statistics record
        if (highestRecord != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = null, tint = BioSteelBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Personal Best Score:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = "${highestRecord.score} / ${highestRecord.totalQuestions}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Action controllers
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = onRestart,
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("restart_quiz_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Try Again", fontSize = 14.sp)
            }
        }
    }
}
