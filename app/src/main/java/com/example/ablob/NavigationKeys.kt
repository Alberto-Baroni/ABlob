package com.example.ablob

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object Splash : NavKey
@Serializable data object Login : NavKey
@Serializable data class Browser(val prefix: String = "", val connectionSession: String = "") : NavKey
@Serializable data object Settings : NavKey
@Serializable data class Viewer(val path: String, val name: String, val contentType: String) : NavKey

