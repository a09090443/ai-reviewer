package com.zipe.vo

import kotlinx.serialization.Serializable

/**
 * @author gary.tsai
 * @created 2025/10/23
 */
@Serializable
data class CodeReviewReport(
    var language: String,
    var framework: String,
    var overallSummary: String,
    var issues: List<Issue>,
    var generalSuggestions: String
)

@Serializable
data class Issue(
    var title: String,
    var requiresModification: Boolean,
    var description: String,
    var recommendation: String,
    var codeExample: String
)
