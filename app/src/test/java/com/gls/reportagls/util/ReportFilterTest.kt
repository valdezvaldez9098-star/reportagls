package com.gls.reportagls.util

import com.gls.reportagls.domain.LatLng
import com.gls.reportagls.domain.Report
import com.gls.reportagls.domain.ReportCategory
import com.gls.reportagls.domain.ReportStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class ReportFilterTest {

    private val center = LatLng(25.6625, -108.6289)

    @Test
    fun excludes_categories_not_selected() {
        val bache = report("bache", ReportCategory.BACHE, center.latitude)
        val alumbrado = report("alumbrado", ReportCategory.ALUMBRADO, center.latitude)

        val result = filterReports(
            reports = listOf(bache, alumbrado),
            selectedCategories = setOf(ReportCategory.BACHE),
            radiusMeters = 2_000,
            userLocation = center
        )

        assertEquals(listOf("bache"), result.map { it.first.id })
    }

    @Test
    fun excludes_reports_outside_radius() {
        val near = report("near", ReportCategory.BACHE, center.latitude + 0.001)
        val far = report("far", ReportCategory.BACHE, center.latitude + 0.05)

        val result = filterReports(
            reports = listOf(far, near),
            selectedCategories = setOf(ReportCategory.BACHE),
            radiusMeters = 2_000,
            userLocation = center
        )

        assertEquals(listOf("near"), result.map { it.first.id })
    }

    @Test
    fun sorts_reports_from_closest_to_farthest() {
        val far = report("far", ReportCategory.BACHE, center.latitude + 0.01)
        val near = report("near", ReportCategory.BACHE, center.latitude + 0.001)

        val result = filterReports(
            reports = listOf(far, near),
            selectedCategories = setOf(ReportCategory.BACHE),
            radiusMeters = 2_000,
            userLocation = center
        )

        assertEquals(listOf("near", "far"), result.map { it.first.id })
    }

    private fun report(id: String, category: ReportCategory, latitude: Double) = Report(
        id = id,
        category = category,
        description = "Reporte de prueba",
        photoPath = null,
        latitude = latitude,
        longitude = center.longitude,
        address = "Gabriel Leyva Solano",
        status = ReportStatus.RECIBIDO,
        createdAt = 1_000L,
        detectedAt = 900L,
        authorId = "ciudadano",
        authorName = "Vecino"
    )
}
