package com.cypress.controllerpad.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Blinds
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CastConnected
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.domain.model.ControlButton
import com.cypress.controllerpad.domain.model.ScenarioLayoutType
import com.cypress.controllerpad.ui.theme.AccentAmber
import com.cypress.controllerpad.ui.theme.AccentBlue
import com.cypress.controllerpad.ui.theme.AccentGreen
import com.cypress.controllerpad.ui.theme.AccentRed
import com.cypress.controllerpad.ui.theme.MidnightOverlay
import com.cypress.controllerpad.ui.theme.MidnightPanel
import com.cypress.controllerpad.ui.theme.MidnightPanelRaised
import com.cypress.controllerpad.ui.theme.MidnightStroke

@Composable
fun PanelTopBar(
    title: String,
    subtitle: String,
    trailing: @Composable RowScope.() -> Unit = {},
    onBack: (() -> Unit)? = null
) {
    Surface(
        color = MidnightOverlay,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        modifier = Modifier.border(1.dp, MidnightStroke.copy(alpha = 0.75f), RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(Modifier.width(8.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), content = trailing)
        }
    }
}

@Composable
fun HomeTopBar(
    currentTime: String,
    onOpenSettings: () -> Unit
) {
    Surface(
        color = MidnightOverlay,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        modifier = Modifier.border(1.dp, MidnightStroke.copy(alpha = 0.75f), RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .border(1.dp, AccentBlue.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                    .background(AccentBlue.copy(alpha = 0.1f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Text("CYP", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = AccentBlue)
            }
            Spacer(Modifier.weight(1f))
            Text(currentTime, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.width(16.dp))
            IconButton(
                onClick = onOpenSettings,
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(MidnightPanelRaised)
                    .border(1.dp, MidnightStroke, RoundedCornerShape(14.dp))
            ) {
                Icon(Icons.Default.Settings, contentDescription = "Settings")
            }
        }
    }
}

@Composable
fun BottomStatusBar(
    ipAddress: String,
    status: String,
    pageIndicator: @Composable () -> Unit
) {
    Surface(
        color = MidnightOverlay,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        modifier = Modifier.border(1.dp, MidnightStroke.copy(alpha = 0.75f), RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Wifi, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text(ipAddress, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(Modifier.weight(1f))
            pageIndicator()
            Spacer(Modifier.weight(1f))
            Text(status, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
fun ScenarioControlTile(
    button: ControlButton,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val accent = tileAccent(button.behavior)
    val bgColor = if (button.isActive) accent.copy(alpha = 0.14f) else MidnightPanel
    val strokeColor = if (button.isActive) accent.copy(alpha = 0.7f) else MidnightStroke
    val pressedScale by animateFloatAsState(
        targetValue = if (isPressed) 0.975f else 1f,
        animationSpec = tween(durationMillis = 110),
        label = "scenario_tile_scale"
    )
    val pressedAlpha by animateFloatAsState(
        targetValue = if (isPressed) 0.9f else 1f,
        animationSpec = tween(durationMillis = 110),
        label = "scenario_tile_alpha"
    )
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(26.dp))
            .graphicsLayer {
                scaleX = pressedScale
                scaleY = pressedScale
                alpha = pressedAlpha
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .border(1.dp, strokeColor, RoundedCornerShape(26.dp)),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(accent.copy(alpha = 0.14f), RoundedCornerShape(18.dp))
                    .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    iconFromName(button.iconName),
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(Modifier.height(14.dp))
            Text(
                text = button.label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ScenarioGridLayout(
    layoutType: ScenarioLayoutType,
    buttons: List<ControlButton>,
    modifier: Modifier = Modifier,
    onButtonClick: (ControlButton) -> Unit
) {
    val columns = when (layoutType) {
        ScenarioLayoutType.GRID_4X2 -> 4
        ScenarioLayoutType.GRID_3X2 -> 3
        ScenarioLayoutType.GRID_2X2,
        ScenarioLayoutType.GRID_2X1 -> 2
    }
    val rows = when (layoutType) {
        ScenarioLayoutType.GRID_4X2,
        ScenarioLayoutType.GRID_3X2,
        ScenarioLayoutType.GRID_2X2 -> 2
        ScenarioLayoutType.GRID_2X1 -> 1
    }
    val horizontalGap = 16.dp
    val verticalGap = 16.dp

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val tileWidth = fixedTileWidthForFourByTwo(maxWidth, horizontalGap)
        val tileHeight = 188.dp
        val rowsOfButtons = buttons.chunked(columns)
        val gridWidth = tileWidth * columns + horizontalGap * (columns - 1)
        val gridHeight = tileHeight * rows + verticalGap * (rows - 1)

        Column(
            modifier = Modifier
                .width(gridWidth)
                .height(gridHeight),
            verticalArrangement = Arrangement.spacedBy(verticalGap, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            repeat(rows) { rowIndex ->
                val rowButtons = rowsOfButtons.getOrNull(rowIndex).orEmpty()
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(horizontalGap, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    rowButtons.forEach { button ->
                        ScenarioControlTile(
                            button = button,
                            modifier = Modifier
                                .width(tileWidth)
                                .height(tileHeight),
                            onClick = { onButtonClick(button) }
                        )
                    }
                    repeat(columns - rowButtons.size) {
                        Spacer(
                            modifier = Modifier
                                .width(tileWidth)
                                .height(tileHeight)
                        )
                    }
                }
            }
        }
    }
}

private fun fixedTileWidthForFourByTwo(maxWidth: Dp, horizontalGap: Dp): Dp {
    val totalGap = horizontalGap * 3
    return (maxWidth - totalGap) / 4
}

@Composable
fun ControlTile(
    button: ControlButton,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    emphasized: Boolean = false,
    onClick: () -> Unit
) {
    val accent = tileAccent(button.behavior)
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .border(1.dp, if (selected || emphasized) accent.copy(alpha = 0.65f) else MidnightStroke, RoundedCornerShape(24.dp)),
        colors = CardDefaults.cardColors(containerColor = if (selected || emphasized) MidnightPanelRaised else MidnightPanel),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(accent.copy(alpha = 0.16f), RoundedCornerShape(16.dp))
                        .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(iconFromName(button.iconName), contentDescription = null, tint = accent)
                }
                Spacer(Modifier.weight(1f))
                AssistChip(onClick = onClick, label = { Text(buttonBehaviorLabel(button.behavior)) })
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(button.label, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text(
                    text = button.size.name,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (button.isActive) "Active" else "Ready", style = MaterialTheme.typography.labelLarge, color = accent)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun CompactControlTile(
    title: String,
    supporting: String,
    icon: ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .border(1.dp, MidnightStroke, RoundedCornerShape(22.dp)),
        colors = CardDefaults.cardColors(containerColor = MidnightPanelRaised),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(accent.copy(alpha = 0.06f))
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(accent.copy(alpha = 0.16f), RoundedCornerShape(16.dp))
                    .border(1.dp, accent.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent)
            }
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(supporting, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun SettingsMenuItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    selected: Boolean = false,
    onClick: () -> Unit
) {
    val accent = when (title) {
        "Network" -> AccentBlue
        "Date & Time" -> AccentGreen
        "Display" -> AccentAmber
        "Admin" -> AccentRed
        "Admin / System" -> AccentRed
        else -> MaterialTheme.colorScheme.primary
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .border(1.dp, if (selected) accent.copy(alpha = 0.7f) else MidnightStroke, RoundedCornerShape(22.dp)),
        colors = CardDefaults.cardColors(containerColor = if (selected) MidnightPanelRaised else MidnightPanel),
        shape = RoundedCornerShape(22.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(accent.copy(alpha = if (selected) 0.12f else 0.05f))
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(accent.copy(alpha = 0.16f), RoundedCornerShape(18.dp))
                    .border(1.dp, accent.copy(alpha = 0.5f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent)
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SectionHeader(title: String, supporting: String? = null) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        if (supporting != null) {
            Spacer(Modifier.height(4.dp))
            Text(supporting, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SectionPanel(
    title: String,
    supporting: String? = null,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MidnightStroke, RoundedCornerShape(28.dp)),
        colors = CardDefaults.cardColors(containerColor = MidnightPanel),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (title.isNotBlank() || !supporting.isNullOrBlank()) {
                SectionHeader(title, supporting)
            }
            content()
        }
    }
}

@Composable
fun StatPill(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.border(1.dp, MidnightStroke, RoundedCornerShape(18.dp)),
        colors = CardDefaults.cardColors(containerColor = MidnightPanelRaised),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, color = accent, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun HeroStatusCard(
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MidnightStroke, RoundedCornerShape(30.dp)),
        colors = CardDefaults.cardColors(containerColor = MidnightPanelRaised),
        shape = RoundedCornerShape(30.dp)
    ) {
        Column(
            modifier = Modifier
                .background(AccentBlue.copy(alpha = 0.05f))
                .padding(horizontal = 28.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(eyebrow, style = MaterialTheme.typography.labelLarge, color = AccentBlue)
            Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun PasswordKeypad(
    onDigit: (String) -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    onConfirm: () -> Unit
) {
    val digits = listOf("1", "2", "3", "4", "5", "6", "7", "8", "9", "C", "0", "OK")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        digits.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { item ->
                    OutlinedButton(
                        onClick = {
                            when (item) {
                                "C" -> onClear()
                                "OK" -> onConfirm()
                                else -> onDigit(item)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(68.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(item)
                    }
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onBackspace) {
                Text("Backspace")
            }
        }
    }
}

@Composable
fun AppDialog(
    title: String,
    body: String,
    confirmLabel: String = "OK",
    dismissLabel: String? = null,
    onConfirm: () -> Unit,
    onDismiss: (() -> Unit)? = null
) {
    AlertDialog(
        onDismissRequest = { onDismiss?.invoke() ?: onConfirm() },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(confirmLabel)
            }
        },
        dismissButton = dismissLabel?.let {
            {
                TextButton(onClick = { onDismiss?.invoke() }) {
                    Text(dismissLabel)
                }
            }
        },
        title = { Text(title) },
        text = { Text(body) }
    )
}

@Composable
fun PageIndicator(
    currentIndex: Int,
    totalCount: Int,
    onSelect: (Int) -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        repeat(totalCount) { index ->
            Box(
                modifier = Modifier
                    .size(if (index == currentIndex) 24.dp else 10.dp, 10.dp)
                    .background(
                        if (index == currentIndex) MaterialTheme.colorScheme.primary else MidnightStroke,
                        RoundedCornerShape(100.dp)
                    )
                    .clickable { onSelect(index) }
            )
        }
    }
}

@Composable
fun SetupStepScaffold(
    title: String,
    subtitle: String,
    stepIndex: Int,
    totalSteps: Int,
    onBack: (() -> Unit)?,
    onNext: () -> Unit,
    nextLabel: String = "Next",
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        SectionHeader(title, subtitle)
        Spacer(Modifier.height(18.dp))
        PageIndicator(currentIndex = stepIndex, totalCount = totalSteps, onSelect = {})
        Spacer(Modifier.height(20.dp))
        Card(
            modifier = Modifier.weight(1f),
            colors = CardDefaults.cardColors(containerColor = MidnightPanel),
            shape = RoundedCornerShape(24.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp)) {
                content()
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) {
                OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                    Text("Back")
                }
            }
            OutlinedButton(onClick = onNext, modifier = Modifier.weight(1f)) {
                Text(nextLabel)
            }
        }
    }
}

@Composable
fun InfoCard(title: String, lines: List<String>, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MidnightPanel),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            lines.forEach { line ->
                Text(line, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun SelectionChipRow(
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { option ->
                    FilterChip(
                        selected = option == selected,
                        onClick = { onSelected(option) },
                        label = { Text(option) },
                        leadingIcon = if (option == selected) {
                            { Icon(Icons.Default.Check, contentDescription = null) }
                        } else {
                            null
                        }
                    )
                }
            }
        }
    }
}

fun iconFromName(name: String): ImageVector = when (name) {
    "PlayArrow" -> Icons.Default.FlashOn
    "PowerSettingsNew" -> Icons.Default.PowerSettingsNew
    "Videocam" -> Icons.Default.Videocam
    "DesktopWindows" -> Icons.Default.DesktopWindows
    "VolumeUp" -> Icons.Default.VolumeUp
    "VolumeDown" -> Icons.Default.VolumeDown
    "VolumeOff" -> Icons.Default.VolumeOff
    "Lightbulb" -> Icons.Default.Lightbulb
    "Blinds" -> Icons.Default.Blinds
    "CameraAlt" -> Icons.Default.Videocam
    "AcUnit" -> Icons.Default.AcUnit
    "Slideshow" -> Icons.Default.Slideshow
    "Cast" -> Icons.Default.CastConnected
    "MicOff" -> Icons.Default.MicOff
    "Info" -> Icons.Default.Info
    else -> Icons.Default.Campaign
}

private fun tileAccent(behavior: ButtonBehavior): Color = when (behavior) {
    ButtonBehavior.NORMAL -> AccentBlue
    ButtonBehavior.REPEAT -> AccentAmber
    ButtonBehavior.TOGGLE -> AccentGreen
}

private fun buttonBehaviorLabel(behavior: ButtonBehavior): String = when (behavior) {
    ButtonBehavior.NORMAL -> "Normal"
    ButtonBehavior.REPEAT -> "Repeat"
    ButtonBehavior.TOGGLE -> "Toggle"
}
