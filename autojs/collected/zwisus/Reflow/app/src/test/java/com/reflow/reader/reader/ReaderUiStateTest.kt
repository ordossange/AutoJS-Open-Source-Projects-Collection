package com.reflow.reader.reader

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReaderUiStateTest {
    @Test
    fun progressCountsCompletedSegmentsAndIsFullOnlyWhenFinished() {
        val segments = listOf("第一段。", "第二段。")
        assertEquals(0f, ReaderUiState(ReaderPhase.PLAYING, segments, index = 0).progress, 0.001f)
        assertEquals(0.5f, ReaderUiState(ReaderPhase.PLAYING, segments, index = 1).progress, 0.001f)
        assertEquals(0.5f, ReaderUiState(ReaderPhase.PAUSED, segments, index = 1).progress, 0.001f)
        assertEquals(1f, ReaderUiState(ReaderPhase.FINISHED, segments, index = 1).progress, 0.001f)
        assertEquals(0f, ReaderUiState(ReaderPhase.IDLE).progress, 0.001f)
    }

    @Test
    fun activePhasesDriveForegroundServiceAndSessionAvailability() {
        val segments = listOf("一段")
        assertTrue(ReaderUiState(ReaderPhase.PLAYING, segments).isActive)
        assertTrue(ReaderUiState(ReaderPhase.PAUSED, segments).isActive)
        assertTrue(ReaderUiState(ReaderPhase.PREPARING).isActive)
        assertFalse(ReaderUiState(ReaderPhase.FINISHED, segments).isActive)
        assertTrue(ReaderUiState(ReaderPhase.FINISHED, segments).hasSession)
        assertFalse(ReaderUiState(ReaderPhase.IDLE).hasSession)
    }
}
