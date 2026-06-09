package com.example.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*

@Composable
fun HandwrittenNotesViewer(
    chapterId: String,
    topicId: String,
    isBookmarked: Boolean,
    onTopicSelected: (String) -> Unit,
    onBookmarkToggled: (String, String, String) -> Unit
) {
    val chapter = BiologyCurriculum.getChapterById(chapterId) ?: return
    val activeTopic = chapter.topics.find { it.id == topicId } ?: chapter.topics.first()

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        // Left Column: Interactive topics list
        Card(
            modifier = Modifier
                .width(130.dp)
                .fillMaxHeight()
                .padding(end = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = NaturalSoftBg
            ),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(0.5.dp, NaturalBorder)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(8.dp)
            ) {
                Text(
                    text = "🗒️ Topics",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                )

                chapter.topics.forEach { t ->
                    val isSel = t.id == topicId
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (isSel) MaterialTheme.colorScheme.primary
                                else Color.Transparent
                            )
                            .clickable { onTopicSelected(t.id) }
                            .padding(8.dp)
                            .testTag("notes_topic_${t.id}"),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = t.title,
                            fontSize = 11.sp,
                            fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSel) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Right Column: Gorgeous handwritten-style note paper
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            colors = CardDefaults.cardColors(containerColor = BioPaperBg),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawBehind {
                        // Drawing notebook paper lines
                        val contentHeight = size.height
                        val contentWidth = size.width

                        // 1. Vertical left margin line (Red/Pink notebook margin)
                        val marginX = 24.dp.toPx()
                        drawLine(
                            color = Color(0xFFFF8A80),
                            start = Offset(marginX, 0f),
                            end = Offset(marginX, contentHeight),
                            strokeWidth = 1.5.dp.toPx()
                        )

                        // 2. Horizontal faint blue faint lines
                        var currentY = 48.dp.toPx()
                        val lineSpacing = 28.dp.toPx()
                        while (currentY < contentHeight) {
                            drawLine(
                                color = Color(0xFFE0ECEF),
                                start = Offset(0f, currentY),
                                end = Offset(contentWidth, currentY),
                                strokeWidth = 0.8.dp.toPx()
                            )
                            currentY += lineSpacing
                        }
                    }
                    .verticalScroll(rememberScrollState())
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 32.dp, end = 16.dp, top = 16.dp, bottom = 16.dp)
                ) {
                    // Header Row with Title & Bookmark button
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "CLASS 12 BIOLOGY - NOTES",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF8D6E63), // Pencil graphite/brownish shade
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = activeTopic.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = BioDarkGreen,
                                fontFamily = FontFamily.Serif
                            )
                        }

                        IconButton(
                            onClick = {
                                onBookmarkToggled(
                                    activeTopic.id,
                                    chapterId,
                                    activeTopic.title
                                )
                            },
                            modifier = Modifier.testTag("btn_bookmark_topic")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Toggle Bookmark",
                                tint = if (isBookmarked) BioGold else Color.DarkGray
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        color = Color.LightGray.copy(alpha = 0.5f)
                    )

                    // Note content renderer - Parsed customly for handwritten markdown aesthetic
                    val paragraphs = activeTopic.contentMarkdown.split("\n\n")
                    paragraphs.forEach { para ->
                        val cleanPara = para.trim()
                        if (cleanPara.startsWith("##")) {
                            // Subheader
                            val headerText = cleanPara.removePrefix("##").trim()
                            Text(
                                text = "★ $headerText",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD84315), // Stylized pen color (fountain red/orange)
                                textDecoration = TextDecoration.Underline,
                                fontFamily = FontFamily.Serif,
                                modifier = Modifier.padding(top = 12.dp, bottom = 6.dp)
                            )
                        } else if (cleanPara.startsWith("*") || cleanPara.startsWith("-")) {
                            // Bullets
                            val lines = cleanPara.split("\n")
                            lines.forEach { line ->
                                val cleanLine = line.trim().removePrefix("*").removePrefix("-").trim()
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "☞",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF3E2723), // Ink color
                                        modifier = Modifier.padding(end = 6.dp, top = 2.dp)
                                    )
                                    Text(
                                        text = parseHighlighter(cleanLine),
                                        fontSize = 12.sp,
                                        lineHeight = 18.sp,
                                        color = Color(0xFF37474F), // Black/grey ink color
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        } else {
                            // Standard paragraph text
                            Text(
                                text = cleanPara,
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = Color(0xFF37474F), // Blue ink flavor
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Normal,
                                modifier = Modifier.padding(bottom = 10.dp)
                            )
                        }
                    }

                    // Special hand-written interactive badge hint if sketch is related
                    if (activeTopic.handDrawnSketchType != null) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFEFEBE9)),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.border(0.5.dp, Color.Gray, RoundedCornerShape(8.dp))
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    text = "💡 Study Sketch Tip:",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF3E2723)
                                )
                                Text(
                                    text = "This concept is paired with an interactive modeling workshop in the Diagrams tab. Open the \"Interactive diagrams\" section of this chapter to practice live!",
                                    fontSize = 9.sp,
                                    fontStyle = FontStyle.Italic,
                                    color = Color.DarkGray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Function to simulate a highlighted notebook look custom text
@Composable
fun parseHighlighter(text: String): String {
    // Return standard text (For simplicity we just render strings. Highlighting is simulated via stylized bold text)
    // We replace markdown bold asterisks ** with extra rich text if we want, or simple string formatting
    return text.replace("**", "")
}
