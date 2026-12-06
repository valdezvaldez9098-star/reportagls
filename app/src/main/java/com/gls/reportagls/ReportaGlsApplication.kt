package com.gls.reportagls

import android.app.Application
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.gls.reportagls.data.SyncWorker
import com.gls.reportagls.di.AppModule
import java.util.concurrent.TimeUnit

/** Application de ReportaGLS: contenedor de dependencias y sincronización periódica. */
class ReportaGlsApplication : Application() {

    lateinit var appModule: AppModule
        private set

    override fun onCreate() {
        super.onCreate()
        appModule = AppModule(this)
        runCatching { schedulePeriodicSync() }
    }

    private fun schedulePeriodicSync() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .setRequiresBatteryNotLow(true)
            .build()

        val request = PeriodicWorkRequestBuilder<SyncWorker>(15, TimeUnit.MINUTES)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            PERIODIC_SYNC_WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }

    companion object {
        const val PERIODIC_SYNC_WORK_NAME = "reportagls-periodic-sync"
        const val ONE_TIME_SYNC_WORK_NAME = "reportagls-one-time-sync"
    }
}
