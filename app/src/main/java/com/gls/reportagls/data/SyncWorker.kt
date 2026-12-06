package com.gls.reportagls.data

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.gls.reportagls.ReportaGlsApplication

/** Tarea periódica que sincroniza reportes aunque la app no esté en primer plano. */
class SyncWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val app = applicationContext as? ReportaGlsApplication ?: return Result.failure()
        return if (app.appModule.syncManager.synchronize().success) {
            Result.success()
        } else {
            Result.retry()
        }
    }
}
