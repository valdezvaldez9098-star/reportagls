package com.gls.reportagls.data.remote

import com.gls.reportagls.domain.Report
import com.gls.reportagls.domain.ReportCategory
import com.gls.reportagls.domain.ReportStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class ReportDtoTest {

    private val report = Report(
        id = "report-1",
        category = ReportCategory.BACHE,
        description = "Bache frente a la plaza",
        photoPath = null,
        latitude = 25.6625,
        longitude = -108.6289,
        address = "Bulevar principal",
        status = ReportStatus.EN_PROCESO,
        createdAt = 1_000L,
        detectedAt = 900L,
        authorId = "ciudadano",
        authorName = "Vecino",
        synced = false
    )

    @Test
    fun report_survives_dto_round_trip() {
        assertEquals(report, report.toDto().toDomain())
    }

    @Test
    fun unknown_enum_values_fall_back_to_safe_defaults() {
        val dto = report.toDto().copy(category = "DESCONOCIDA", status = "DESCONOCIDO")
        val domain = dto.toDomain()

        assertEquals(ReportCategory.OTRO, domain.category)
        assertEquals(ReportStatus.RECIBIDO, domain.status)
    }
}
