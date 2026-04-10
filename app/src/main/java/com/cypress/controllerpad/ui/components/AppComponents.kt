package com.cypress.controllerpad.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WbSunny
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
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.domain.model.ControlButton
import com.cypress.controllerpad.domain.model.ControlTileStyle
import com.cypress.controllerpad.domain.model.ScenarioLayoutType
import com.cypress.controllerpad.ui.theme.AccentAmber
import com.cypress.controllerpad.ui.theme.AccentBlue
import com.cypress.controllerpad.ui.theme.AccentGreen
import com.cypress.controllerpad.ui.theme.AccentRed
import com.cypress.controllerpad.ui.i18n.localizeKnownText
import com.cypress.controllerpad.ui.i18n.tr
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
    val bgColor = if (button.isActive) accent.copy(alpha = 0.16f) else MidnightPanel
    val strokeColor = if (button.isActive) accent.copy(alpha = 0.8f) else MidnightStroke
    val tileShape = RoundedCornerShape(tileCornerRadius(button.size))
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
            .clip(tileShape)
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
            .border(1.dp, strokeColor, tileShape),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        shape = tileShape
    ) {
        ScenarioTileContent(button = button, accent = accent, onAction = onClick)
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
    val horizontalGap = 14.dp
    val verticalGap = 14.dp

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val cellWidth = (maxWidth - horizontalGap * (columns - 1)) / columns
        val cellHeight = (maxHeight - verticalGap * (rows - 1)) / rows
        val placements = remember(buttons, columns, rows) {
            buildScenarioPlacements(buttons, columns, rows)
        }

        Box(modifier = Modifier.fillMaxSize()) {
            placements.forEach { placement ->
                val tileWidth = cellWidth * placement.button.size.columnSpan + horizontalGap * (placement.button.size.columnSpan - 1)
                val tileHeight = cellHeight * placement.button.size.rowSpan + verticalGap * (placement.button.size.rowSpan - 1)

                ScenarioControlTile(
                    button = placement.button,
                    modifier = Modifier
                        .offset(
                            x = (cellWidth + horizontalGap) * placement.column,
                            y = (cellHeight + verticalGap) * placement.row
                        )
                        .width(tileWidth)
                        .height(tileHeight),
                    onClick = { onButtonClick(placement.button) }
                )
            }
        }
    }
}

private data class ScenarioPlacement(
    val button: ControlButton,
    val row: Int,
    val column: Int
)

private fun buildScenarioPlacements(
    buttons: List<ControlButton>,
    columns: Int,
    rows: Int
): List<ScenarioPlacement> {
    val occupied = Array(rows) { BooleanArray(columns) }
    val placements = mutableListOf<ScenarioPlacement>()

    buttons.forEach { button ->
        val rowSpan = button.size.rowSpan.coerceAtMost(rows)
        val columnSpan = button.size.columnSpan.coerceAtMost(columns)
        var placed = false

        for (row in 0 until rows) {
            for (column in 0 until columns) {
                if (canPlaceTile(occupied, row, column, rowSpan, columnSpan)) {
                    for (y in row until row + rowSpan) {
                        for (x in column until column + columnSpan) {
                            occupied[y][x] = true
                        }
                    }
                    placements += ScenarioPlacement(button = button, row = row, column = column)
                    placed = true
                    break
                }
            }
            if (placed) break
        }
    }

    return placements
}

private fun canPlaceTile(
    occupied: Array<BooleanArray>,
    row: Int,
    column: Int,
    rowSpan: Int,
    columnSpan: Int
): Boolean {
    val rowLimit = occupied.size
    val columnLimit = occupied.firstOrNull()?.size ?: 0
    if (row + rowSpan > rowLimit || column + columnSpan > columnLimit) return false

    for (y in row until row + rowSpan) {
        for (x in column until column + columnSpan) {
            if (occupied[y][x]) return false
        }
    }
    return true
}

private fun tileCornerRadius(size: ButtonSize): Dp = when (size) {
    ButtonSize.ONE_BY_ONE -> 26.dp
    ButtonSize.ONE_BY_TWO,
    ButtonSize.TWO_BY_ONE -> 28.dp
    ButtonSize.TWO_BY_TWO -> 30.dp
}

@Composable
private fun ScenarioTileContent(button: ControlButton, accent: Color, onAction: () -> Unit) {
    val padding = when (button.size) {
        ButtonSize.ONE_BY_ONE -> 16.dp
        ButtonSize.ONE_BY_TWO,
        ButtonSize.TWO_BY_ONE -> 18.dp
        ButtonSize.TWO_BY_TWO -> 20.dp
    }

    when (button.tileStyle) {
        ControlTileStyle.BASIC -> BasicScenarioTile(button = button, accent = accent, padding = padding)
        ControlTileStyle.MEDIA_CONTROL -> MediaScenarioTile(button = button, accent = accent, padding = padding, onAction = onAction)
        ControlTileStyle.SOUND_VOLUME -> VolumeScenarioTile(button = button, accent = accent, padding = padding)
        ControlTileStyle.LIGHT_SWITCH -> BinaryScenarioTile(button = button, accent = accent, padding = padding, onLabel = "ON", offLabel = "OFF", onAction = onAction)
        ControlTileStyle.CURTAIN_CONTROL -> TripleActionScenarioTile(
            button = button,
            accent = accent,
            padding = padding,
            actions = listOf("Open", "Pause", "Close"),
            onAction = onAction
        )
        ControlTileStyle.DOOR_CONTROL -> BinaryScenarioTile(button = button, accent = accent, padding = padding, onLabel = "Lock", offLabel = "Open", onAction = onAction)
        ControlTileStyle.FAN_CONTROL -> TripleActionScenarioTile(
            button = button,
            accent = accent,
            padding = padding,
            actions = listOf("1", "2", "3"),
            onAction = onAction
        )
        ControlTileStyle.LIGHT_DIMMER_VERTICAL -> VerticalDimmerScenarioTile(button = button, accent = accent, padding = padding, onAction = onAction)
        ControlTileStyle.LIGHT_DIMMER_HORIZONTAL -> HorizontalDimmerScenarioTile(button = button, accent = accent, padding = padding, onAction = onAction)
        ControlTileStyle.THERMOSTAT -> ThermostatScenarioTile(button = button, accent = accent, padding = padding, onAction = onAction)
        ControlTileStyle.PTZ_CAMERA -> PtzScenarioTile(button = button, accent = accent, padding = padding, onAction = onAction)
    }
}

@Composable
private fun BasicScenarioTile(button: ControlButton, accent: Color, padding: Dp) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth(0.62f)
                .aspectRatio(1f)
                .background(accent.copy(alpha = 0.14f), RoundedCornerShape(24.dp))
                .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                iconFromName(button.iconName),
                contentDescription = null,
                tint = accent,
                modifier = Modifier.fillMaxSize(0.48f)
            )
        }
        Text(
            text = localizeKnownText(button.label),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun MediaScenarioTile(button: ControlButton, accent: Color, padding: Dp, onAction: () -> Unit) {
    var progress by rememberSaveable(button.id) { mutableFloatStateOf(0.62f) }
    var selectedControl by rememberSaveable(button.id) { mutableStateOf("Play") }
    ScenarioTileScaffold(button, accent, padding, showToggle = false) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
            ) {
                SmallIconChip(Icons.Default.SkipPrevious, accent, selected = selectedControl == "Previous", onClick = {
                    selectedControl = "Previous"
                    onAction()
                })
                SmallIconChip(Icons.Default.PlayArrow, accent, selected = selectedControl == "Play", onClick = {
                    selectedControl = "Play"
                    onAction()
                })
                SmallIconChip(Icons.Default.SkipNext, accent, selected = selectedControl == "Next", onClick = {
                    selectedControl = "Next"
                    onAction()
                })
            }
            InteractiveSlider(
                progress = progress,
                accent = accent,
                onProgressChange = { progress = it }
            )
        }
    }
}

@Composable
private fun VolumeScenarioTile(button: ControlButton, accent: Color, padding: Dp) {
    var progress by rememberSaveable(button.id) { mutableFloatStateOf(0.68f) }
    ScenarioTileScaffold(button, accent, padding, showToggle = false) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text("${(progress * 100).roundToInt()}%", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
            InteractiveSlider(
                progress = progress,
                accent = accent,
                onProgressChange = { progress = it }
            )
        }
    }
}

@Composable
private fun BinaryScenarioTile(
    button: ControlButton,
    accent: Color,
    padding: Dp,
    onLabel: String,
    offLabel: String,
    onAction: () -> Unit
) {
    var isOn by rememberSaveable(button.id) { mutableStateOf(button.isActive) }
    ScenarioTileScaffold(button, accent, padding, showToggle = false) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SmallTextChip(onLabel, accent, selected = isOn, onClick = {
                isOn = true
                onAction()
            })
            SmallTextChip(offLabel, accent, selected = !isOn, onClick = {
                isOn = false
                onAction()
            })
        }
    }
}

@Composable
private fun TripleActionScenarioTile(
    button: ControlButton,
    accent: Color,
    padding: Dp,
    actions: List<String>,
    onAction: () -> Unit
) {
    var selectedAction by rememberSaveable(button.id) { mutableStateOf(actions.getOrElse(1) { actions.firstOrNull().orEmpty() }) }
    ScenarioTileScaffold(button, accent, padding, showToggle = false) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            actions.forEach { label ->
                SmallTextChip(label, accent, selected = selectedAction == label, onClick = {
                    selectedAction = label
                    onAction()
                })
            }
        }
    }
}

@Composable
private fun VerticalDimmerScenarioTile(button: ControlButton, accent: Color, padding: Dp, onAction: () -> Unit) {
    var progress by rememberSaveable(button.id) { mutableFloatStateOf(0.74f) }
    var selectedMode by rememberSaveable(button.id) { mutableStateOf("Sun") }
    ScenarioTileScaffold(button, accent, padding, showToggle = true) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                InteractiveSlider(
                    progress = progress,
                    accent = accent,
                    vertical = true,
                    onProgressChange = { progress = it }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SmallIconChip(Icons.Default.WbSunny, accent, selected = selectedMode == "Sun", onClick = {
                    selectedMode = "Sun"
                    onAction()
                })
                SmallIconChip(Icons.Default.Tune, accent, selected = selectedMode == "Tune", onClick = {
                    selectedMode = "Tune"
                    onAction()
                })
            }
        }
    }
}

@Composable
private fun HorizontalDimmerScenarioTile(button: ControlButton, accent: Color, padding: Dp, onAction: () -> Unit) {
    var progress by rememberSaveable(button.id) { mutableFloatStateOf(0.56f) }
    var selectedMode by rememberSaveable(button.id) { mutableStateOf("Sun") }
    ScenarioTileScaffold(button, accent, padding, showToggle = true) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                SmallIconChip(Icons.Default.WbSunny, accent, selected = selectedMode == "Sun", onClick = {
                    selectedMode = "Sun"
                    onAction()
                })
                SmallIconChip(Icons.Default.Tune, accent, selected = selectedMode == "Tune", onClick = {
                    selectedMode = "Tune"
                    onAction()
                })
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                InteractiveSlider(
                    progress = progress,
                    accent = accent,
                    onProgressChange = { progress = it }
                )
            }
        }
    }
}

@Composable
private fun ThermostatScenarioTile(button: ControlButton, accent: Color, padding: Dp, onAction: () -> Unit) {
    var temperature by rememberSaveable(button.id) { mutableIntStateOf(23) }
    var selectedMode by rememberSaveable(button.id) { mutableStateOf("Cool") }
    ScenarioTileScaffold(button, accent, padding, showToggle = true) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LargeTextChip(
                    label = "+",
                    accent = accent,
                    selected = true,
                    modifier = Modifier.size(72.dp),
                    onClick = {
                        temperature = (temperature + 1).coerceAtMost(30)
                        onAction()
                    }
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$temperature C", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(localizeKnownText("Room Temp"), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                LargeTextChip(
                    label = "-",
                    accent = accent,
                    modifier = Modifier.size(72.dp),
                    onClick = {
                        temperature = (temperature - 1).coerceAtLeast(16)
                        onAction()
                    }
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                listOf(
                    listOf("Cool", "Heat"),
                    listOf("Fan", "Auto")
                ).forEach { labels ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
                    ) {
                        labels.forEach { label ->
                            LargeTextChip(
                                label = label,
                                accent = accent,
                                selected = selectedMode == label,
                                modifier = Modifier.weight(1f),
                                onClick = {
                                    selectedMode = label
                                    onAction()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PtzScenarioTile(button: ControlButton, accent: Color, padding: Dp, onAction: () -> Unit) {
    var selectedDirection by rememberSaveable(button.id) { mutableStateOf("Up") }
    var selectedZoom by rememberSaveable(button.id) { mutableStateOf("Zoom +") }
    ScenarioTileScaffold(button, accent, padding, showToggle = true) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                LargeIconChip(
                    icon = Icons.Default.KeyboardArrowUp,
                    accent = accent,
                    selected = selectedDirection == "Up",
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(y = 2.dp),
                    onClick = {
                        selectedDirection = "Up"
                        onAction()
                    }
                )
                LargeIconChip(
                    icon = Icons.Default.KeyboardArrowDown,
                    accent = accent,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .offset(y = (-2).dp),
                    selected = selectedDirection == "Down",
                    onClick = {
                        selectedDirection = "Down"
                        onAction()
                    }
                )
                LargeIconChip(
                    icon = Icons.Default.KeyboardArrowLeft,
                    accent = accent,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .offset(x = 8.dp),
                    selected = selectedDirection == "Left",
                    onClick = {
                        selectedDirection = "Left"
                        onAction()
                    }
                )
                LargeIconChip(
                    icon = Icons.Default.KeyboardArrowRight,
                    accent = accent,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .offset(x = (-8).dp),
                    selected = selectedDirection == "Right",
                    onClick = {
                        selectedDirection = "Right"
                        onAction()
                    }
                )
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(accent.copy(alpha = 0.16f), CircleShape)
                        .border(1.dp, accent.copy(alpha = 0.45f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.CameraAlt,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
            ) {
                LargeTextChip("Zoom +", accent, selected = selectedZoom == "Zoom +", modifier = Modifier.weight(1f), onClick = {
                    selectedZoom = "Zoom +"
                    onAction()
                })
                LargeTextChip("Zoom -", accent, selected = selectedZoom == "Zoom -", modifier = Modifier.weight(1f), onClick = {
                    selectedZoom = "Zoom -"
                    onAction()
                })
            }
        }
    }
}

@Composable
private fun ScenarioTileScaffold(
    button: ControlButton,
    accent: Color,
    padding: Dp,
    showToggle: Boolean,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(accent.copy(alpha = 0.14f), RoundedCornerShape(12.dp))
                    .border(1.dp, accent.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(iconFromName(button.iconName), contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.weight(1f))
            if (showToggle) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            if (button.isActive) accent.copy(alpha = 0.2f) else MidnightPanelRaised,
                            RoundedCornerShape(12.dp)
                        )
                        .border(1.dp, accent.copy(alpha = if (button.isActive) 0.55f else 0.2f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PowerSettingsNew, contentDescription = null, tint = if (button.isActive) accent else MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                }
            }
        }
        content()
    }
}

@Composable
private fun InteractiveSlider(
    progress: Float,
    accent: Color,
    vertical: Boolean = false,
    onProgressChange: (Float) -> Unit
) {
    val clamped = progress.coerceIn(0f, 1f)
    if (vertical) {
        Box(
            modifier = Modifier
                .width(34.dp)
                .fillMaxHeight(0.95f)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            val ratio = 1f - (offset.y / size.height.toFloat()).coerceIn(0f, 1f)
                            onProgressChange(ratio)
                        }
                    ) { change, _ ->
                        change.consume()
                        val ratio = 1f - (change.position.y / size.height.toFloat()).coerceIn(0f, 1f)
                        onProgressChange(ratio)
                    }
                }
                .background(MidnightPanelRaised, RoundedCornerShape(999.dp))
                .border(1.dp, MidnightStroke, RoundedCornerShape(999.dp))
                .padding(5.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(clamped)
                    .background(accent.copy(alpha = 0.92f), RoundedCornerShape(999.dp))
            )
        }
    } else {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(18.dp)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            val ratio = (offset.x / size.width.toFloat()).coerceIn(0f, 1f)
                            onProgressChange(ratio)
                        }
                    ) { change, _ ->
                        change.consume()
                        val ratio = (change.position.x / size.width.toFloat()).coerceIn(0f, 1f)
                        onProgressChange(ratio)
                    }
                }
                .background(MidnightPanelRaised, RoundedCornerShape(999.dp))
                .border(1.dp, MidnightStroke, RoundedCornerShape(999.dp))
                .padding(4.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped)
                    .fillMaxHeight()
                    .background(accent.copy(alpha = 0.92f), RoundedCornerShape(999.dp))
            )
        }
    }
}

@Composable
private fun SmallIconChip(
    icon: ImageVector,
    accent: Color,
    selected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .size(40.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(
                if (selected) accent.copy(alpha = 0.18f) else MidnightPanelRaised,
                RoundedCornerShape(14.dp)
            )
            .border(1.dp, if (selected) accent.copy(alpha = 0.55f) else MidnightStroke, RoundedCornerShape(14.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = if (selected) accent else MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun SmallTextChip(
    label: String,
    accent: Color,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .height(40.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(
                if (selected) accent.copy(alpha = 0.18f) else MidnightPanelRaised,
                RoundedCornerShape(14.dp)
            )
            .border(1.dp, if (selected) accent.copy(alpha = 0.55f) else MidnightStroke, RoundedCornerShape(14.dp))
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) accent else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun LargeIconChip(
    icon: ImageVector,
    accent: Color,
    selected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .size(68.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(
                if (selected) accent.copy(alpha = 0.18f) else MidnightPanelRaised,
                RoundedCornerShape(20.dp)
            )
            .border(1.dp, if (selected) accent.copy(alpha = 0.55f) else MidnightStroke, RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (selected) accent else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(34.dp)
        )
    }
}

@Composable
private fun LargeTextChip(
    label: String,
    accent: Color,
    selected: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .height(64.dp)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(
                if (selected) accent.copy(alpha = 0.18f) else MidnightPanelRaised,
                RoundedCornerShape(20.dp)
            )
            .border(1.dp, if (selected) accent.copy(alpha = 0.55f) else MidnightStroke, RoundedCornerShape(20.dp))
            .padding(horizontal = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) accent else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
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
                Text(localizeKnownText(button.label), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Text(
                    text = localizeKnownText(button.size.name),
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
                    localizeKnownText(title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    localizeKnownText(subtitle),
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
            Text(localizeKnownText(supporting), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                        Text(localizeKnownText(item))
                    }
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onBackspace) {
                Text(tr("Backspace", "退格"))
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
    secondaryActionLabel: String? = null,
    onSecondaryAction: (() -> Unit)? = null,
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                content()
            }
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) {
                OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                    Text(tr("Back", "返回"))
                }
            }
            if (secondaryActionLabel != null && onSecondaryAction != null) {
                OutlinedButton(onClick = onSecondaryAction, modifier = Modifier.weight(1f)) {
                    Text(localizeKnownText(secondaryActionLabel))
                }
            }
            OutlinedButton(onClick = onNext, modifier = Modifier.weight(1f)) {
                Text(localizeKnownText(nextLabel))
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
            Text(localizeKnownText(title), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            lines.forEach { line ->
                Text(localizeKnownText(line), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                        label = { Text(localizeKnownText(option)) },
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
    "PlayArrow" -> Icons.Default.PlayArrow
    "PowerSettingsNew" -> Icons.Default.PowerSettingsNew
    "Videocam" -> Icons.Default.Videocam
    "DesktopWindows" -> Icons.Default.DesktopWindows
    "VolumeUp" -> Icons.Default.VolumeUp
    "VolumeDown" -> Icons.Default.VolumeDown
    "VolumeOff" -> Icons.Default.VolumeOff
    "Lightbulb" -> Icons.Default.Lightbulb
    "Blinds" -> Icons.Default.Blinds
    "CameraAlt" -> Icons.Default.CameraAlt
    "AcUnit" -> Icons.Default.AcUnit
    "Slideshow" -> Icons.Default.Slideshow
    "Cast" -> Icons.Default.CastConnected
    "Media" -> Icons.Default.CastConnected
    "Door" -> Icons.Default.Lock
    "Fan" -> Icons.Default.AcUnit
    "Lock" -> Icons.Default.Lock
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
