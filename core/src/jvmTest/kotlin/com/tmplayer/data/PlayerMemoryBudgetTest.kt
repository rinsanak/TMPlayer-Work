package com.tmplayer.data

import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerMemoryBudgetTest {
    @Test fun `tight TVs leave room for TDLib and codec frames`() {
        val mb = 1024 * 1024
        assertEquals(16 * mb, MemoryBudget.playerBufferBytes(true, 160, true, true))
        assertEquals(16 * mb, MemoryBudget.playerBufferBytes(false, 192, true, true))
        assertEquals(24L * mb, MemoryBudget.playerBufferCeiling(16 * mb, 160L * mb))
        assertEquals(20 * mb, MemoryBudget.playerBufferBytes(false, 256, false, true))
        assertEquals(64 * mb, MemoryBudget.playerBufferBytes(false, 256, false, false))
        assertEquals(128 * mb, MemoryBudget.playerBufferBytes(false, 512, false, false))
        assertEquals(20 * mb, MemoryBudget.playerBufferBytes(false, 0, true, true))
    }
}
