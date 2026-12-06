package com.gls.reportagls.data

import com.gls.reportagls.domain.Report
import com.gls.reportagls.domain.ReportCategory
import com.gls.reportagls.domain.ReportStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SyncMergeTest {

    @Test
    fun remote_report_is_added_and_marked_as_synced() {
        val local = report(id = "local-1")
        val remote = report(id = "remote-1")

        val result = mergeReports(local = listOf(local), remote = listOf(remote))

        assertEquals(2, result.reports.size)
        assertEquals(1, result.pulled)
        assertTrue(result.reports.first { it.id == "remote-1" }.synced)
        assertTrue(result.pending.isEmpty())
    }

    @Test
    fun remote_status_update_wins_over_local_status() {
        val local = report(id = "same", status = ReportStatus.RECIBIDO, synced = true)
        val remote = report(id = "same", status = ReportStatus.EN_PROCESO, synced = true)

        val result = mergeReports(listOf(local), listOf(remote))

        val merged = result.reports.single()
        assertEquals(ReportStatus.EN_PROCESO, merged.status)
        assertTrue(merged.synced)
        assertTrue(result.pending.isEmpty())
    }

    @Test
    fun local_report_without_remote_copy_stays_pending() {
        val local = report(id = "local-only", synced = false)

        val result = mergeReports(listOf(local), emptyList())

        assertEquals(1, result.pending.size)
        assertEquals("local-only", result.pending.single().id)
        assertFalse(result.reports.single().synced)
    }

    private fun report(
        id: String,
        status: ReportStatus = ReportStatus.RECIBIDO,
        synced: Boolean = true
    ) = Report(
        id = id,
        category = ReportCategory.BACHE,
        description = "Reporte de prueba",
        photoPath = null,
        latitude = 25.6625,
        longitude = -108.6289,
        address = "Gabriel Leyva Solano",
        status = status,
        createdAt = 1_000L,
        detectedAt = 900L,
        authorId = "ciudadano",
        authorName = "Vecino",
        synced = synced
    )
}
