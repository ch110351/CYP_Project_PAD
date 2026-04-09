package com.cypress.controllerpad.ui.screens.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cypress.controllerpad.state.HomeViewModel
import com.cypress.controllerpad.ui.components.HomeTopBar
import com.cypress.controllerpad.ui.components.PageIndicator
import com.cypress.controllerpad.ui.components.ScenarioGridLayout
import com.cypress.controllerpad.ui.theme.MidnightPanel
import com.cypress.controllerpad.ui.theme.MidnightBackground
import com.cypress.controllerpad.ui.theme.MidnightStroke
import com.cypress.controllerpad.util.currentTimeLabel
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onOpenSettings: () -> Unit,
    onOpenStandby: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val pagerState = rememberPagerState(
        initialPage = uiState.selectedPageIndex,
        pageCount = { uiState.pages.size.coerceAtLeast(1) }
    )

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        if (pagerState.currentPage != uiState.selectedPageIndex) {
            viewModel.selectPage(pagerState.currentPage)
        }
    }

    LaunchedEffect(uiState.selectedPageIndex) {
        if (uiState.pages.isNotEmpty() && pagerState.currentPage != uiState.selectedPageIndex) {
            pagerState.animateScrollToPage(uiState.selectedPageIndex)
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBackground)
    ) {
        val topBarHeight = maxHeight * 0.1f

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(topBarHeight)
            ) {
                HomeTopBar(
                    currentTime = currentTimeLabel(uiState.appSettings.use24HourTime),
                    onOpenSettings = onOpenSettings
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp, vertical = 20.dp)
            ) {
                if (uiState.pages.isNotEmpty()) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 2.dp),
                        pageSpacing = 10.dp,
                        beyondBoundsPageCount = 1
                    ) { pageIndex ->
                        val page = uiState.pages[pageIndex]
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(1.dp, MidnightStroke, RoundedCornerShape(28.dp))
                                .background(MidnightPanel, RoundedCornerShape(28.dp))
                                .padding(horizontal = 24.dp, vertical = 20.dp)
                        ) {
                            Column(modifier = Modifier.fillMaxSize()) {
                                Text(
                                    text = page.title,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (page.subtitle.isNotBlank()) {
                                    Text(
                                        text = page.subtitle,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.height(18.dp))
                                ScenarioGridLayout(
                                    layoutType = page.layoutType,
                                    buttons = page.buttons,
                                    modifier = Modifier.fillMaxSize(),
                                    onButtonClick = { viewModel.triggerButton(it.id) }
                                )
                            }
                        }
                    }
                }

                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 4.dp, bottom = 4.dp)
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PageIndicator(
                    currentIndex = uiState.selectedPageIndex,
                    totalCount = uiState.pages.size.coerceAtLeast(1),
                    onSelect = viewModel::selectPage
                )
                Spacer(Modifier)
            }
        }
    }
}
