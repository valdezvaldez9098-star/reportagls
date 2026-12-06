package com.gls.reportagls.util

import com.gls.reportagls.domain.LatLng
import com.gls.reportagls.domain.Report
import com.gls.reportagls.domain.ReportCategory

/**
 * Filtra reportes por categoría y radio, y los ordena por cercanía.
 * Se mantiene fuera de Compose para poder probarlo con JUnit.
 */
fun filterReports(
    reports: List<Report>,
    selectedCategories: Set<ReportCategory>,
    radiusMeters: Int,
    userLocation: LatLng
): List<Pair<Report, Double>> = reports
    .filter { it.category in selectedCategories }
    .map { report ->
        report to distanceMeters(userLocation, LatLng(report.latitude, report.longitude))
    }
    .filter { (_, distance) -> distance <= radiusMeters }
    .sortedBy { (_, distance) -> distance }
