package com.cypress.controllerpad.ui.screens.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.domain.model.ButtonBehavior
import com.cypress.controllerpad.domain.model.ButtonSize
import com.cypress.controllerpad.state.EditorViewModel
import com.cypress.controllerpad.ui.components.InfoCard
import com.cypress.controllerpad.ui.components.PanelTopBar
import com.cypress.controllerpad.ui.components.SectionHeader
import com.cypress.controllerpad.ui.components.SelectionChipRow

@Composable
fun ButtonEditorScreen(
    viewModel: EditorViewModel,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val selectedPage = uiState.pages.firstOrNull { it.id == uiState.selectedPageId }
    val selectedButton = selectedPage?.buttons?.firstOrNull { it.id == uiState.selectedButtonId }
    val draft = uiState.draft

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        PanelTopBar("Button Editor", "Wireframe-only scenario editor", onBack = onBack)
        Row(modifier = Modifier.weight(1f).padding(20.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            LazyColumn(modifier = Modifier.weight(0.9f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    SectionHeader("Scenario Pages")
                    Spacer(Modifier.height(10.dp))
                }
                items(uiState.pages, key = { it.id }) { page ->
                    Button(onClick = { viewModel.selectPage(page.id) }, modifier = Modifier.fillMaxWidth()) {
                        Text(page.title)
                    }
                }
                item {
                    Spacer(Modifier.height(16.dp))
                    SectionHeader("Buttons")
                    Spacer(Modifier.height(10.dp))
                }
                items(selectedPage?.buttons ?: emptyList(), key = { it.id }) { button ->
                    Button(onClick = { viewModel.selectButton(button.id) }, modifier = Modifier.fillMaxWidth()) {
                        Text(button.label)
                    }
                }
            }
            Column(modifier = Modifier.weight(1.2f)) {
                SectionHeader("Edit Button", selectedButton?.label ?: "Select a page and button")
                Spacer(Modifier.height(12.dp))
                if (draft != null) {
                    OutlinedTextField(
                        value = draft.label,
                        onValueChange = { viewModel.updateDraft { current -> current.copy(label = it) } },
                        label = { Text("Label") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = draft.iconName,
                        onValueChange = { viewModel.updateDraft { current -> current.copy(iconName = it) } },
                        label = { Text("Icon Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    SelectionChipRow(
                        options = ButtonSize.entries.map { it.name },
                        selected = draft.size.name,
                        onSelected = { viewModel.updateDraft { current -> current.copy(size = ButtonSize.valueOf(it)) } }
                    )
                    Spacer(Modifier.height(12.dp))
                    SelectionChipRow(
                        options = ButtonBehavior.entries.map { it.name },
                        selected = draft.behavior.name,
                        onSelected = { viewModel.updateDraft { current -> current.copy(behavior = ButtonBehavior.valueOf(it)) } }
                    )
                    Spacer(Modifier.height(12.dp))
                    SelectionChipRow(
                        options = listOf("Command", "Macro"),
                        selected = draft.actionMode,
                        onSelected = { value ->
                            viewModel.updateDraft { current ->
                                val targetId = if (value == "Macro") viewModel.macroOptions().firstOrNull()?.id.orEmpty()
                                else viewModel.commandOptions().firstOrNull()?.id.orEmpty()
                                current.copy(actionMode = value, targetId = targetId)
                            }
                        }
                    )
                    Spacer(Modifier.height(12.dp))
                    SelectionChipRow(
                        options = if (draft.actionMode == "Macro") viewModel.macroOptions().map { it.name } else viewModel.commandOptions().map { it.name },
                        selected = if (draft.actionMode == "Macro") {
                            viewModel.macroOptions().firstOrNull { it.id == draft.targetId }?.name ?: ""
                        } else {
                            viewModel.commandOptions().firstOrNull { it.id == draft.targetId }?.name ?: ""
                        },
                        onSelected = { name ->
                            viewModel.updateDraft { current ->
                                val newId = if (current.actionMode == "Macro") viewModel.macroOptions().first { it.name == name }.id
                                else viewModel.commandOptions().first { it.name == name }.id
                                current.copy(targetId = newId)
                            }
                        }
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = viewModel::saveDraft) {
                        Text("Apply Local Preview")
                    }
                    Spacer(Modifier.height(20.dp))
                    InfoCard(
                        title = "Preview",
                        lines = listOf(
                            "Label: ${draft.label}",
                            "Icon: ${draft.iconName}",
                            "Size: ${draft.size.name}",
                            "Behavior: ${draft.behavior.name}",
                            "Action: ${draft.actionMode}",
                            "Target Id: ${draft.targetId}"
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    Text("Choose a scenario page and button to start editing.")
                }
            }
        }
    }
}
