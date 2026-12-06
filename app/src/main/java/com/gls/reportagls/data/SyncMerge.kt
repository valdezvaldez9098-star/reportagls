package com.gls.reportagls.data

import com.gls.reportagls.domain.Report

/** Resultado puro de reconciliar los reportes locales con los remotos. */
data class MergeResult(
    val reports: List<Report>,
    val pulled: Int,
    val pending: List<Report>
)

/**
 * Reconcilia los reportes locales con los de la API sin depender de Android,
 * lo que permite probar la regla de negocio con JUnit.
 */
fun mergeReports(local: List<Report>, remote: List<Report>): MergeResult {
    val merged = local.associateBy { it.id }.toMutableMap()
    var pulled = 0

    remote.forEach { remoteReport ->
        val existing = merged[remoteReport.id]
        when {
            existing == null -> {
                merged[remoteReport.id] = remoteReport.copy(synced = true)
                pulled++
            }

            existing.status != remoteReport.status -> {
                merged[remoteReport.id] = existing.copy(
                    status = remoteReport.status,
                    synced = true
                )
            }
        }
    }

    val all = merged.values.toList()
    return MergeResult(
        reports = all,
        pulled = pulled,
        pending = all.filter { !it.synced }
    )
}
