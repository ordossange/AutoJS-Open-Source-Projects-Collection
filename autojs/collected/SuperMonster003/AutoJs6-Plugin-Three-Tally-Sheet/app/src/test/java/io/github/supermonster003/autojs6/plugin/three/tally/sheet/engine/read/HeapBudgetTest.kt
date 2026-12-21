package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The free heap bound of full loads (roadmap D110, Q60).
 * zh-CN: 整载的空闲堆约束 (路线图 D110, Q60).
 */
class HeapBudgetTest {

    @After
    fun disable() {
        HeapBudget.enabled = false
    }

    @Test
    fun cellsFollowTheFreeHeap() {
        val mib = 1024L * 1024L
        assertEquals(144_284L, HeapBudget.cells(192 * mib, 20 * mib, 0.6))
        assertEquals(216_426L, HeapBudget.cells(192 * mib, 20 * mib, HeapBudget.LOAD_SHARE))
        assertEquals(619_079L, HeapBudget.cells(512 * mib, 20 * mib, HeapBudget.LOAD_SHARE))
        assertEquals(XlsxContract.MAX_CELLS_FULL_LOAD, HeapBudget.cells(4096 * mib, 20 * mib, HeapBudget.LOAD_SHARE))
        assertEquals(0L, HeapBudget.cells(192 * mib, 200 * mib, HeapBudget.LOAD_SHARE))
    }

    @Test
    fun boundOnlyAppliesWhenEnabled() {
        assertEquals(Long.MAX_VALUE, HeapBudget.bound(Long.MAX_VALUE))
        HeapBudget.enabled = true
        val bounded = HeapBudget.bound(Long.MAX_VALUE)
        assertTrue(bounded <= XlsxContract.MAX_CELLS_FULL_LOAD)
        assertEquals(20L, HeapBudget.bound(20L))
    }

}
