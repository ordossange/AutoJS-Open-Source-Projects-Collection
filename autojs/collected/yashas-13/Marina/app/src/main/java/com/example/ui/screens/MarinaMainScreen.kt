package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MarinaViewModel
import com.example.ui.components.MarinaTopBar
import com.example.ui.theme.MarinaBorder
import com.example.ui.theme.MarinaPrimary
import com.example.ui.theme.MarinaSecondary
import com.example.ui.theme.MarinaSurface
import com.example.ui.theme.MarinaSurfaceCard
import com.example.ui.theme.MarinaTextMuted
import com.example.ui.theme.MarinaTextPrimary

enum class MarinaNavigationTab(val label: String, val icon: ImageVector) {
    AI_BRAIN("OS Brain", Icons.Default.Psychology),
    LIVE_DEVICE("Device", Icons.Default.PhoneAndroid),
    VOICE_COMMANDS("Voice AI", Icons.Default.Mic),
    CODE_STUDIO("Code", Icons.Default.Code),
    PROJECTS("Projects", Icons.Default.Folder),
    ACCESSIBILITY("Overlay", Icons.Default.Accessibility)
}

@Composable
fun MarinaMainScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val isAccessibilityConnected by viewModel.isAccessibilityConnected.collectAsStateWithLifecycle()
    val isOverlayActive by viewModel.isOverlayActive.collectAsStateWithLifecycle()
    val isVoiceListening by viewModel.isVoiceListening.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableStateOf(MarinaNavigationTab.AI_BRAIN) }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            MarinaTopBar(
                isAccessibilityEnabled = isAccessibilityConnected,
                isOverlayActive = isOverlayActive,
                isVoiceListening = isVoiceListening,
                onStatusClick = {
                    selectedTab = MarinaNavigationTab.ACCESSIBILITY
                },
                onVoiceClick = {
                    selectedTab = MarinaNavigationTab.VOICE_COMMANDS
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MarinaSurfaceCard,
                contentColor = MarinaTextPrimary,
                modifier = Modifier.border(width = 1.dp, color = MarinaBorder)
            ) {
                MarinaNavigationTab.values().forEach { tab ->
                    val isSelected = selectedTab == tab
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.label,
                                tint = if (isSelected) MarinaSecondary else MarinaTextMuted
                            )
                        },
                        label = {
                            Text(
                                text = tab.label,
                                fontSize = 9.sp,
                                maxLines = 1,
                                color = if (isSelected) MarinaTextPrimary else MarinaTextMuted
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MarinaPrimary.copy(alpha = 0.25f)
                        ),
                        modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                    )
                }
            }
        },
        containerColor = MarinaSurface
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                MarinaNavigationTab.AI_BRAIN -> MarinaAgentBrainScreen(viewModel = viewModel)
                MarinaNavigationTab.LIVE_DEVICE -> LiveDeviceControllerScreen(viewModel = viewModel)
                MarinaNavigationTab.VOICE_COMMANDS -> VoiceAutomationScreen(viewModel = viewModel)
                MarinaNavigationTab.CODE_STUDIO -> CodingSandboxScreen(viewModel = viewModel)
                MarinaNavigationTab.PROJECTS -> ProjectManagementScreen(viewModel = viewModel)
                MarinaNavigationTab.ACCESSIBILITY -> AccessibilityOverlayScreen(viewModel = viewModel)
            }
        }
    }
}
