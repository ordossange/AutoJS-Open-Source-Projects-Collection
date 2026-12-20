package com.reflow.reader.reader

enum class ReaderPhase {
    IDLE,
    PREPARING,
    PLAYING,
    PAUSED,
    FINISHED,
    ERROR,
}

data class ReaderUiState(
    val phase: ReaderPhase = ReaderPhase.IDLE,
    val segments: List<String> = emptyList(),
    val index: Int = 0,
    val errorMessage: String? = null,
    val speechRate: Float = 1.0f,
) {
    val total: Int get() = segments.size
    val currentSegment: String? get() = segments.getOrNull(index)
    val hasSession: Boolean get() = segments.isNotEmpty()
    val isActive: Boolean
        get() = phase == ReaderPhase.PREPARING ||
            phase == ReaderPhase.PLAYING ||
            phase == ReaderPhase.PAUSED

    val progress: Float
        get() = when (phase) {
            ReaderPhase.FINISHED -> 1f
            ReaderPhase.IDLE, ReaderPhase.ERROR -> 0f
            else -> if (segments.isEmpty()) 0f
            else (index.toFloat() / segments.size).coerceIn(0f, 1f)
        }
}
