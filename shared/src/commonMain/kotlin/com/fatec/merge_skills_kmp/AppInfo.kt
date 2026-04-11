package com.fatec.merge_skills_kmp

import kotlinx.serialization.Serializable

@Serializable
data class AppInfo(
    val version: String,
    val kmp: Boolean
)