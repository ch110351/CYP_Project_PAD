package com.cypress.controllerpad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cypress.controllerpad.data.repository.RepositoryProvider
import com.cypress.controllerpad.navigation.ControllerPadApp
import com.cypress.controllerpad.state.AppViewModel
import com.cypress.controllerpad.state.RepositoryViewModelFactory
import com.cypress.controllerpad.ui.i18n.ProvideAppLanguage
import com.cypress.controllerpad.ui.theme.ControllerPadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val factory = RepositoryViewModelFactory(RepositoryProvider.demoRepository)
            val appViewModel: AppViewModel = viewModel(factory = factory)
            val settings by appViewModel.settings.collectAsState()

            ControllerPadTheme(themeOption = settings.theme) {
                ProvideAppLanguage(language = settings.language) {
                    Surface(modifier = Modifier.fillMaxSize()) {
                        ControllerPadApp(modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}
