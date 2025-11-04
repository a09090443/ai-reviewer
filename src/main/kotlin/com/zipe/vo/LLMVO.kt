package com.zipe.vo

/**
 * @author gary.tsai
 * @created 2025/10/22
 */
data class LLMVO(
    val model: String,
    val apiKey: String,
    val content: String,
    val languages: String,
    val framework: String,
    val note: String
)
