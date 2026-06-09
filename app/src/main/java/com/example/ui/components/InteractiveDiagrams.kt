package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.theme.*

@Composable
fun InteractiveDiagramSelector(
    chapterId: String,
    selectedHotspotId: String?,
    onHotspotSelected: (String?) -> Unit,
    fatherAllele: String,
    motherAllele: String,
    onFatherAlleleChange: (String) -> Unit,
    onMotherAlleleChange: (String) -> Unit,
    dnaMatched: List<String?>,
    dnaActiveIdx: Int,
    dnaGameComplete: Boolean,
    onSubmitDnaMatch: (String) -> Unit,
    onResetDnaGame: () -> Unit,
    pcrStep: Int,
    onNextPcrStep: () -> Unit,
    onResetPcrGame: () -> Unit
) {
    val chapter = BiologyCurriculum.getChapterById(chapterId) ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = chapter.diagram.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = chapter.diagram.description,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Large diagram viewer with overlay hotspots or custom interactions
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    if (isSystemInDarkTheme()) BioDeepBackground else Color.White
                )
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            when (chapterId) {
                "chapter_1" -> FlowerDiagram(
                    selectedHotspotId = selectedHotspotId,
                    hotspots = chapter.diagram.hotspots,
                    onHotspotSelected = onHotspotSelected
                )
                "chapter_2" -> PunnettCrossSimulator(
                    father = fatherAllele,
                    mother = motherAllele,
                    onFatherUpdate = onFatherAlleleChange,
                    onMotherUpdate = onMotherAlleleChange
                )
                "chapter_3" -> DnaHelixMatcher(
                    matchedList = dnaMatched,
                    activeIdx = dnaActiveIdx,
                    complete = dnaGameComplete,
                    onSubmit = onSubmitDnaMatch,
                    onReset = onResetDnaGame
                )
                "chapter_4" -> PcrCycleSimulator(
                    pcrStep = pcrStep,
                    onNext = onNextPcrStep,
                    onReset = onResetPcrGame
                )
                "chapter_5" -> AntibodyDiagram(
                    selectedHotspotId = selectedHotspotId,
                    hotspots = chapter.diagram.hotspots,
                    onHotspotSelected = onHotspotSelected
                )
            }
        }

        // Selected Hotspot description card (for Flower & Antibody)
        if (chapterId == "chapter_1" || chapterId == "chapter_5") {
            val activeHotspot = chapter.diagram.hotspots.find { it.id == selectedHotspotId }
            AnimatedVisibility(
                visible = activeHotspot != null,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                if (activeHotspot != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary)
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = activeHotspot.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = activeHotspot.description,
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            }
                        }
                    }
                }
            }

            if (selectedHotspotId == null) {
                Text(
                    text = "👇 Tap any glowing hotspot to explore anatomical details!",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.8f),
                    modifier = Modifier.padding(top = 16.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

// 1. CARPEL / FLOWER FERTILIZATION DIAGRAM
@Composable
fun FlowerDiagram(
    selectedHotspotId: String?,
    hotspots: List<Hotspot>,
    onHotspotSelected: (String?) -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val wDp = maxWidth
        val hDp = maxHeight

        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw Petals outline in background
            drawCircle(
                color = Color(0xFFFFB2C1).copy(alpha = 0.15f),
                radius = width * 0.42f,
                center = Offset(width * 0.5f, height * 0.55f)
            )

            // 2. Draw Style and Ovary Carpel chamber
            val pistilColor = Color(0xFF81C784)
            val pistilBrush = Brush.verticalGradient(
                colors = listOf(pistilColor.copy(alpha = 0.6f), pistilColor)
            )

            // Left wall of style & ovary
            val pathLeft = androidx.compose.ui.graphics.Path().apply {
                moveTo(width * 0.43f, height * 0.15f)
                // Curve into style
                quadraticTo(width * 0.45f, height * 0.35f, width * 0.45f, height * 0.55f)
                // Bow out into swollen ovary
                cubicTo(width * 0.45f, height * 0.7f, width * 0.25f, height * 0.7f, width * 0.25f, height * 0.82f)
                // Bottom
                quadraticTo(width * 0.25f, height * 0.92f, width * 0.5f, height * 0.92f)
                // Symmetry mirror right side
                quadraticTo(width * 0.75f, height * 0.92f, width * 0.75f, height * 0.82f)
                cubicTo(width * 0.75f, height * 0.7f, width * 0.55f, height * 0.7f, width * 0.55f, height * 0.55f)
                quadraticTo(width * 0.55f, height * 0.35f, width * 0.57f, height * 0.15f)
                // Back to left stigma opening
                lineTo(width * 0.43f, height * 0.15f)
                close()
            }
            drawPath(path = pathLeft, brush = pistilBrush)

            // 3. Draw Stigma top cushion
            drawOval(
                brush = Brush.horizontalGradient(listOf(Color(0xFF4CAF50), Color(0xFF81C784))),
                topLeft = Offset(width * 0.42f, height * 0.13f),
                size = androidx.compose.ui.geometry.Size(width * 0.16f, height * 0.05f)
            )

            // 4. Draw Ovule inside the ovary chamber
            drawCircle(
                color = Color(0xFFC8E6C9),
                radius = width * 0.11f,
                center = Offset(width * 0.5f, height * 0.82f)
            )
            // Embryo sac
            drawCircle(
                color = Color(0xFFFFF9C4),
                radius = width * 0.06f,
                center = Offset(width * 0.5f, height * 0.82f)
            )

            // Synergids and eggs
            drawCircle(color = Color(0xFFE57373), radius = 6.dp.toPx(), center = Offset(width * 0.48f, height * 0.85f))
            drawCircle(color = Color(0xFFE57373), radius = 6.dp.toPx(), center = Offset(width * 0.52f, height * 0.85f))
            drawCircle(color = Color(0xFFF44336), radius = 7.dp.toPx(), center = Offset(width * 0.5f, height * 0.83f))

            // 5. Pollen grains landing and tube growth
            drawCircle(color = Color(0xFFFFEB3B), radius = 4.dp.toPx(), center = Offset(width * 0.45f, height * 0.14f))
            drawCircle(color = Color(0xFFFFEB3B), radius = 4.dp.toPx(), center = Offset(width * 0.53f, height * 0.14f))

            // Drawing emerging Pollen Tube
            val tubePath = androidx.compose.ui.graphics.Path().apply {
                moveTo(width * 0.45f, height * 0.14f)
                quadraticTo(width * 0.48f, height * 0.35f, width * 0.48f, height * 0.55f)
                cubicTo(width * 0.48f, height * 0.72f, width * 0.38f, height * 0.75f, width * 0.42f, height * 0.85f)
            }
            drawPath(
                path = tubePath,
                color = Color(0xFFFFD54F),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Overlay Interactive Hotspots
        hotspots.forEach { hotspot ->
            val posX = wDp * hotspot.relativeX
            val posY = hDp * hotspot.relativeY

            val isSelected = selectedHotspotId == hotspot.id

            Box(
                modifier = Modifier
                    .offset(x = posX - 18.dp, y = posY - 18.dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) BioGreenAccent else Color(0xFFFFEB3B).copy(
                            alpha = pulseAlpha
                        )
                    )
                    .border(
                        width = 2.dp,
                        color = if (isSelected) Color.White else Color(0xFFFFB300),
                        shape = CircleShape
                    )
                    .clickable {
                        if (isSelected) {
                            onHotspotSelected(null)
                        } else {
                            onHotspotSelected(hotspot.id)
                        }
                    }
                    .testTag("hotspot_${hotspot.id}"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = hotspot.title,
                    modifier = Modifier.size(18.dp),
                    tint = if (isSelected) Color.White else Color(0xFF7F5F00)
                )
            }
        }
    }
}

// 2. PUNNETT CROSS GENETICS SIMULATOR
@Composable
fun PunnettCrossSimulator(
    father: String,
    mother: String,
    onFatherUpdate: (String) -> Unit,
    onMotherUpdate: (String) -> Unit
) {
    // Simulator dashboard with TT / tt interactive cross results
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🔬 Genotypic Cross Simulator",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            // Father selection
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Father Gamete", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                Row {
                    FilterChip(
                        selected = father == "T",
                        onClick = { onFatherUpdate("T") },
                        label = { Text("T (Tall)") },
                        modifier = Modifier.testTag("father_T")
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    FilterChip(
                        selected = father == "t",
                        onClick = { onFatherUpdate("t") },
                        label = { Text("t (Dwarf)") },
                        modifier = Modifier.testTag("father_t")
                    )
                }
            }

            // Mother selection
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Mother Gamete", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                Row {
                    FilterChip(
                        selected = mother == "T",
                        onClick = { onMotherUpdate("T") },
                        label = { Text("T (Tall)") },
                        modifier = Modifier.testTag("mother_T")
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    FilterChip(
                        selected = mother == "t",
                        onClick = { onMotherUpdate("t") },
                        label = { Text("t (Dwarf)") },
                        modifier = Modifier.testTag("mother_t")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Live Punnett Square Matrix
        val offspringGenotype = "$father$mother"
        val isTall = offspringGenotype.contains("T")

        Row(
            modifier = Modifier
                .wrapContentSize()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left label Mother
            Text(
                text = "Mother\n($mother)",
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = BioSteelBlue,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(end = 12.dp)
            )

            Column {
                // Top label Father
                Text(
                    text = "Father ($father)",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = BioWarmRed,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .padding(bottom = 8.dp)
                )

                // The offspring card representation
                Card(
                    modifier = Modifier
                        .size(130.dp)
                        .border(
                            width = 2.dp,
                            color = if (isTall) BioGreenAccent else BioSteelBlue,
                            shape = RoundedCornerShape(16.dp)
                        ),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isTall) BioGreenAccent.copy(alpha = 0.15f)
                        else BioSteelBlue.copy(alpha = 0.15f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = offspringGenotype,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (isTall) MaterialTheme.colorScheme.primary else BioSteelBlue,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isTall) "Phenotype: TALL" else "Phenotype: DWARF",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isTall) PrimaryGreen else BioDeepBackground
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (offspringGenotype == "TT" || offspringGenotype == "tt") "Homozygous" else "Heterozygous",
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Ratio analysis widget
        Card(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "Monohybrid Cross Result Context:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Genotype: $offspringGenotype",
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Monospace
                    )
                    Text(
                        text = "Dominance Law: T masks t",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

// 3. DNA COMPLEMENT HELIX BASE PAIRING GAME
@Composable
fun DnaHelixMatcher(
    matchedList: List<String?>,
    activeIdx: Int,
    complete: Boolean,
    onSubmit: (String) -> Unit,
    onReset: () -> Unit
) {
    val template = listOf("A", "T", "G", "C", "T", "A", "G", "C")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "🧬 DNA Template Complement Matcher",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Match complementary base pairs: A-T (2 bonds), G-C (3 bonds).",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 8.dp),
                textAlign = TextAlign.Center
            )
        }

        // Render Helix Ladder
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            template.forEachIndexed { idx, leftBase ->
                val rightBase = matchedList[idx]
                val isActive = idx == activeIdx

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left Template Base
                    val leftColor = when (leftBase) {
                        "A" -> Color(0xffef5350)
                        "T" -> Color(0xffffee58)
                        "G" -> Color(0xff26a69a)
                        "C" -> Color(0xff42a5f5)
                        else -> Color.Gray
                    }

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(leftColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(leftBase, color = Color.Black, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }

                    // Hydrogen Bonds Connection Rung
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(if (leftBase == "A" || leftBase == "T") 4.dp else 6.dp)
                            .background(
                                if (rightBase != null) {
                                    Color.Green
                                } else if (isActive) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    Color.LightGray.copy(alpha = 0.3f)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // Hydrogen bonds line symbols
                        Text(
                            text = if (leftBase == "A" || leftBase == "T") "═" else "≡",
                            color = if (rightBase != null) Color.Green else Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Right Complement Match slot
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (rightBase != null) {
                                    when (rightBase) {
                                        "A" -> Color(0xffef5350)
                                        "T" -> Color(0xffffee58)
                                        "G" -> Color(0xff26a69a)
                                        "C" -> Color(0xff42a5f5)
                                        else -> Color.DarkGray
                                    }
                                } else if (isActive) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    Color.Gray.copy(alpha = 0.1f)
                                }
                            )
                            .border(
                                width = 1.dp,
                                color = if (isActive) MaterialTheme.colorScheme.primary else Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (rightBase != null) {
                            Text(rightBase, color = Color.Black, fontWeight = FontWeight.Black, fontSize = 16.sp)
                        } else if (isActive) {
                            val infiniteTransition = rememberInfiniteTransition("hintPulse")
                            val hintAlpha by infiniteTransition.animateFloat(
                                initialValue = 0.3f,
                                targetValue = 0.9f,
                                animationSpec = infiniteRepeatable(
                                    animation = tween(800, easing = LinearEasing),
                                    repeatMode = RepeatMode.Reverse
                                ),
                                label = "v"
                            )
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = "Active slot",
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = hintAlpha),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Interaction Controllers
        if (!complete) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Tap the matching complimentary Base:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val baseOptions = listOf("A", "T", "G", "C")
                    baseOptions.forEach { base ->
                        Button(
                            onClick = { onSubmit(base) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = when (base) {
                                    "A" -> Color(0xFFEF5350)
                                    "T" -> Color(0xFFFFEE58)
                                    "G" -> Color(0xFF26A69A)
                                    "C" -> Color(0xFF42A5F5)
                                    else -> MaterialTheme.colorScheme.secondary
                                },
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                                .testTag("btn_dna_$base")
                        ) {
                            Text(base, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                }
            }
        } else {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "🎉 Perfect Match!",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Complementary base pairing is 100% complete.",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                        )
                    }
                    Button(
                        onClick = onReset,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.onPrimaryContainer),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("btn_reset_dna")
                    ) {
                        Text("Verify Again", color = MaterialTheme.colorScheme.primaryContainer)
                    }
                }
            }
        }
    }
}

// 4. PCR THERMOCYCLER SCREEN SIMULATOR (BIOTECH)
@Composable
fun PcrCycleSimulator(
    pcrStep: Int,
    onNext: () -> Unit,
    onReset: () -> Unit
) {
    val stepTitle = when (pcrStep) {
        0 -> "Original DNA Segment Ready"
        1 -> "Step 1: Denaturation (at 94°C)"
        2 -> "Step 2: Annealing Primers (at 54°C)"
        3 -> "Step 3: Extension (at 72°C)"
        else -> "Ready"
    }

    val stepExplanation = when (pcrStep) {
        0 -> "We have a double-stranded DNA thread containing the target gene fragment ready to be multiplied."
        1 -> "Extreme localized heating splits the parent double strands by snapping weak hydrogen base bonds."
        2 -> "Synthetic primers attach (hybridize) cleanly to flanking sequences of both loose single-stranded DNA threads."
        3 -> "Thermostable Taq Polymerase uses dNTP blocks to extend both primed strands in a 5' to 3' direction."
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "🔥 PCR Thermal Cycling Walkthrough",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                listOf("Prepare", "94°C Cut", "54°C Bind", "72°C Ampli").forEachIndexed { index, name ->
                    val isActive = pcrStep == index
                    Badge(
                        containerColor = if (isActive) BioGreenAccent else Color.Gray.copy(alpha = 0.2f),
                        contentColor = if (isActive) Color.Black else MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    ) {
                        Text(name, fontSize = 9.sp, modifier = Modifier.padding(4.dp), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Animated viewport of DNA
        Box(
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(
                    if (pcrStep == 1) Color(0xFFFF5252).copy(alpha = 0.15f)
                    else if (pcrStep == 3) BioGreenAccent.copy(alpha = 0.08f)
                    else Color.Gray.copy(alpha = 0.05f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // Draw strands depending on the steps
                when (pcrStep) {
                    0 -> {
                        // Double joined strand in center of canvas
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.42f),
                            end = Offset(w * 0.85f, h * 0.42f),
                            strokeWidth = 4.dp.toPx()
                        )
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.58f),
                            end = Offset(w * 0.85f, h * 0.58f),
                            strokeWidth = 4.dp.toPx()
                        )

                        // Draw joining hydrogen rungs
                        for (i in 2..8) {
                            val ratio = i * 0.1f
                            drawLine(
                                color = Color.White.copy(alpha = 0.8f),
                                start = Offset(w * ratio, h * 0.42f),
                                end = Offset(w * ratio, h * 0.58f),
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                    }
                    1 -> {
                        // Hot separated strands floating apart (top & bottom)
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.25f),
                            end = Offset(w * 0.85f, h * 0.25f),
                            strokeWidth = 4.dp.toPx()
                        )
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.75f),
                            end = Offset(w * 0.85f, h * 0.75f),
                            strokeWidth = 4.dp.toPx()
                        )

                        // Little disconnected wavy hydrogen stubs
                        for (i in 2..8) {
                            val ratio = i * 0.1f
                            drawLine(
                                color = Color.Red.copy(alpha = 0.5f),
                                start = Offset(w * ratio, h * 0.25f),
                                end = Offset(w * ratio, h * 0.32f),
                                strokeWidth = 2.dp.toPx()
                            )
                            drawLine(
                                color = Color.Red.copy(alpha = 0.5f),
                                start = Offset(w * ratio, h * 0.75f),
                                end = Offset(w * ratio, h * 0.68f),
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                    }
                    2 -> {
                        // Separated strands + primers attached on flank ends
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.25f),
                            end = Offset(w * 0.85f, h * 0.25f),
                            strokeWidth = 4.dp.toPx()
                        )
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.75f),
                            end = Offset(w * 0.85f, h * 0.75f),
                            strokeWidth = 4.dp.toPx()
                        )

                        // Primers arrows starting to stick (Top is left primer, Bottom is right primer)
                        drawLine(
                            color = BioWarmRed,
                            start = Offset(w * 0.15f, h * 0.32f),
                            end = Offset(w * 0.35f, h * 0.32f),
                            strokeWidth = 5.dp.toPx()
                        )
                        drawCircle(color = BioWarmRed, radius = 5.dp.toPx(), center = Offset(w * 0.35f, h * 0.32f))

                        drawLine(
                            color = BioWarmRed,
                            start = Offset(w * 0.65f, h * 0.68f),
                            end = Offset(w * 0.85f, h * 0.68f),
                            strokeWidth = 5.dp.toPx()
                        )
                        drawCircle(color = BioWarmRed, radius = 5.dp.toPx(), center = Offset(w * 0.65f, h * 0.68f))

                    }
                    3 -> {
                        // Taq extended strands (Duplicated into 2 complete double helices!)
                        // Helix 1
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.20f),
                            end = Offset(w * 0.85f, h * 0.20f),
                            strokeWidth = 4.dp.toPx()
                        )
                        drawLine(
                            color = BioGreenAccent,
                            start = Offset(w * 0.15f, h * 0.32f),
                            end = Offset(w * 0.85f, h * 0.32f),
                            strokeWidth = 4.dp.toPx()
                        )
                        for (i in 2..8) {
                            val ratio = i * 0.1f
                            drawLine(
                                color = Color.White.copy(alpha = 0.7f),
                                start = Offset(w * ratio, h * 0.20f),
                                end = Offset(w * ratio, h * 0.32f),
                                strokeWidth = 2.dp.toPx()
                            )
                        }

                        // Helix 2
                        drawLine(
                            color = BioGreenAccent,
                            start = Offset(w * 0.15f, h * 0.68f),
                            end = Offset(w * 0.85f, h * 0.68f),
                            strokeWidth = 4.dp.toPx()
                        )
                        drawLine(
                            color = BioSteelBlue,
                            start = Offset(w * 0.15f, h * 0.80f),
                            end = Offset(w * 0.85f, h * 0.80f),
                            strokeWidth = 4.dp.toPx()
                        )
                        for (i in 2..8) {
                            val ratio = i * 0.1f
                            drawLine(
                                color = Color.White.copy(alpha = 0.7f),
                                start = Offset(w * ratio, h * 0.68f),
                                end = Offset(w * ratio, h * 0.80f),
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                    }
                }
            }
        }

        // Stepper description & controllers
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = stepTitle,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stepExplanation,
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(
                    onClick = onReset,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.outline),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("btn_reset_pcr")
                ) {
                    Text("Restart", color = Color.White)
                }

                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(containerColor = BioGreenAccent, contentColor = Color.Black),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("btn_next_pcr")
                ) {
                    Text(
                        text = if (pcrStep == 3) "Start Cycle Again" else "Heat/Cool Next Step",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// 5. ANTIBODY STRUCTURE DIAGRAM (HUMAN HEALTH)
@Composable
fun AntibodyDiagram(
    selectedHotspotId: String?,
    hotspots: List<Hotspot>,
    onHotspotSelected: (String?) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val wDp = maxWidth
        val hDp = maxHeight

        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Render a beautiful stylized Y-shape Antibody
            val heavyColor = PrimaryGreen
            val lightColor = BioSteelBlue
            val bridgeColor = BioGold

            // 1. Draw central core Heavy Chains (Two tall parallel curves bending outwards at the top)
            val pathLeftH = androidx.compose.ui.graphics.Path().apply {
                moveTo(w * 0.44f, h * 0.85f)
                lineTo(w * 0.44f, h * 0.50f)
                quadraticTo(w * 0.44f, h * 0.40f, w * 0.25f, h * 0.25f)
            }
            drawPath(path = pathLeftH, color = heavyColor, style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round))

            // Right Heavy Chain
            val pathRightH = androidx.compose.ui.graphics.Path().apply {
                moveTo(w * 0.56f, h * 0.85f)
                lineTo(w * 0.56f, h * 0.50f)
                quadraticTo(w * 0.56f, h * 0.40f, w * 0.75f, h * 0.25f)
            }
            drawPath(path = pathRightH, color = heavyColor, style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round))

            // 2. Draw outer Light Chains
            val pathLeftL = androidx.compose.ui.graphics.Path().apply {
                moveTo(w * 0.35f, h * 0.43f)
                lineTo(w * 0.20f, h * 0.31f)
            }
            drawPath(path = pathLeftL, color = lightColor, style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round))

            // Right Light Chain
            val pathRightL = androidx.compose.ui.graphics.Path().apply {
                moveTo(w * 0.65f, h * 0.43f)
                lineTo(w * 0.80f, h * 0.31f)
            }
            drawPath(path = pathRightL, color = lightColor, style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round))

            // 3. Draw inter-chain Disulfide links (S-S)
            drawLine(color = bridgeColor, start = Offset(w * 0.44f, h * 0.58f), end = Offset(w * 0.56f, h * 0.58f), strokeWidth = 3.dp.toPx())
            drawLine(color = bridgeColor, start = Offset(w * 0.44f, h * 0.66f), end = Offset(w * 0.56f, h * 0.66f), strokeWidth = 3.dp.toPx())

            // Link between heavy and light chains
            drawLine(color = bridgeColor, start = Offset(w * 0.33f, h * 0.37f), end = Offset(w * 0.38f, h * 0.40f), strokeWidth = 2.5.dp.toPx())
            drawLine(color = bridgeColor, start = Offset(w * 0.67f, h * 0.37f), end = Offset(w * 0.62f, h * 0.40f), strokeWidth = 2.5.dp.toPx())

            // 4. Highlight Antigen-Binding Sites on the tips
            drawCircle(color = BioWarmRed.copy(alpha = 0.3f), radius = 12.dp.toPx(), center = Offset(w * 0.225f, h * 0.28f))
            drawCircle(color = BioWarmRed.copy(alpha = 0.3f), radius = 12.dp.toPx(), center = Offset(w * 0.775f, h * 0.28f))
        }

        // Overlay Interactive Hotspots
        hotspots.forEach { hotspot ->
            val posX = wDp * hotspot.relativeX
            val posY = hDp * hotspot.relativeY

            val isSel = selectedHotspotId == hotspot.id

            Box(
                modifier = Modifier
                    .offset(x = posX - 16.dp, y = posY - 16.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (isSel) BioGreenAccent else Color.White.copy(alpha = 0.85f))
                    .border(
                        2.dp,
                        if (isSel) Color.White else MaterialTheme.colorScheme.primary,
                        CircleShape
                    )
                    .clickable {
                        if (isSel) onHotspotSelected(null) else onHotspotSelected(hotspot.id)
                    }
                    .testTag("hotspot_${hotspot.id}"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isSel) Icons.Default.Check else Icons.Default.Info,
                    contentDescription = hotspot.title,
                    tint = if (isSel) Color.Black else PrimaryGreen,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
