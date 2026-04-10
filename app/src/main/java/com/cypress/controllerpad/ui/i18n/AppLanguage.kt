package com.cypress.controllerpad.ui.i18n

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import com.cypress.controllerpad.domain.model.LanguageOption

val LocalAppLanguage = compositionLocalOf { LanguageOption.ENGLISH }

@Composable
fun ProvideAppLanguage(
    language: LanguageOption,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalAppLanguage provides language, content = content)
}

@Composable
@ReadOnlyComposable
fun tr(english: String, traditionalChinese: String): String {
    return when (LocalAppLanguage.current) {
        LanguageOption.TRADITIONAL_CHINESE -> zhTranslations[english] ?: traditionalChinese
        else -> english
    }
}

@Composable
@ReadOnlyComposable
fun localizeKnownText(text: String): String {
    return when (LocalAppLanguage.current) {
        LanguageOption.TRADITIONAL_CHINESE -> zhTranslations[text] ?: text
        else -> text
    }
}

private val zhTranslations = mapOf(
    "Core Controls" to "核心控制",
    "Climate, media, and entry" to "空調、媒體與門禁",
    "Room Devices" to "房間設備",
    "Camera, lighting, and shading" to "攝影機、燈光與窗簾",
    "Quick Access" to "快速控制",
    "Lighting and day-to-day controls" to "燈光與日常控制",
    "Climate" to "空調",
    "Media" to "媒體",
    "Volume" to "音量",
    "Scene" to "情境",
    "Door" to "門鎖",
    "PTZ Camera" to "雲台攝影機",
    "Dimmer" to "調光",
    "Curtain" to "窗簾",
    "Fan" to "風扇",
    "Ambient" to "環境燈",
    "Lights" to "燈光",
    "Display" to "顯示器",
    "Lock" to "上鎖",
    "Player" to "播放器",
    "Shades" to "百葉窗",
    "Open" to "開啟",
    "Pause" to "暫停",
    "Close" to "關閉",
    "Cool" to "冷房",
    "Heat" to "暖房",
    "Room Temp" to "室溫",
    "Auto" to "自動",
    "Connected" to "已連線",
    "Signal" to "訊號",
    "Status" to "狀態",
    "Ethernet" to "乙太網路",
    "Wi-Fi" to "Wi‑Fi",
    "Current IP" to "目前 IP",
    "Connection Status" to "連線狀態",
    "Network Type" to "網路類型",
    "Static" to "固定",
    "Enable Wi-Fi" to "啟用 Wi‑Fi",
    "Scanning..." to "掃描中...",
    "Scan" to "掃描",
    "Selected SSID" to "已選 SSID",
    "Not connected" to "未連線",
    "Date & Time" to "日期與時間",
    "Time Source" to "時間來源",
    "Auto Time (NTP)" to "自動校時 (NTP)",
    "24 Hour Format" to "24 小時制",
    "Manual Mode" to "手動設定",
    "Date" to "日期",
    "Time" to "時間",
    "Timezone" to "時區",
    "Password Required" to "需要密碼",
    "Enter local demo password to continue" to "請輸入本機示範密碼以繼續",
    "Access Control" to "存取控制",
    "Input" to "輸入",
    "Backspace" to "退格",
    "Settings" to "設定",
    "System configuration" to "系統設定",
    "Device Information" to "裝置資訊",
    "Administractor" to "管理者",
    "Maintenance enabled" to "已啟用維護保護",
    "Maintenance open" to "未鎖定維護",
    "Initial Setup" to "初始設定",
    "Configure the local demo environment" to "設定本機示範環境",
    "Language" to "語言",
    "Primary display language for the pad" to "設定面板主要顯示語言",
    "Network" to "網路",
    "Password" to "密碼",
    "Finish" to "完成",
    "The demo app is ready to launch" to "示範 App 已可開始使用",
    "Set a local password for Settings and wake, or skip this step" to "可設定本機密碼保護設定與喚醒，或略過此步驟",
    "Admin Password" to "管理員密碼",
    "Leave blank or use Skip if you do not want password protection." to "若不需要密碼保護，可留白或按略過。",
    "Configured items" to "已設定項目",
    "Enabled" to "已啟用",
    "Skipped" to "已略過",
    "Next" to "下一步",
    "Back" to "返回",
    "Skip" to "略過",
    "Cancel" to "取消",
    "Connect" to "連線",
    "Connect Wi-Fi" to "連線 Wi‑Fi",
    "This network does not require a password." to "此網路不需要密碼。",
    "Show password" to "顯示密碼",
    "Hide password" to "隱藏密碼",
    "Password Enable / Disable" to "啟用 / 停用密碼",
    "Incorrect password" to "密碼錯誤",
    "ENGLISH" to "English",
    "TRADITIONAL_CHINESE" to "繁體中文",
    "Protected" to "已保護",
    "Not Set" to "未設定",
    "Automatic" to "自動",
    "Language Summary" to "語言",
    "Time Summary" to "時間",
    "Network Summary" to "網路",
    "Password Summary" to "密碼",
    "Brightness" to "亮度",
    "Security" to "安全性",
    "Theme" to "主題",
    "System Behavior" to "系統行為",
    "System Control" to "系統控制",
    "Firmware" to "韌體",
    "Logging" to "記錄",
    "Confirm" to "確認",
    "Reboot" to "重新啟動",
    "Factory Reset" to "恢復原廠",
    "Export Logs" to "匯出記錄",
    "Local Update" to "本機更新",
    "OTA Update" to "OTA 更新",
    "Brightness: " to "亮度：",
    "Dark" to "深色",
    "Light" to "淺色",
    "Never" to "永不",
    "Clock" to "時鐘",
    "Branding" to "品牌畫面",
    "Custom Image" to "自訂圖片",
    "Apply Local Demo Time" to "套用本機示範時間"
)
