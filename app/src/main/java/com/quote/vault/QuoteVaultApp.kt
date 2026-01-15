package com.quote.vault

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.quote.vault.repository.AuthRepository
import com.quote.vault.ui.navigation.AppNavigation
import com.quote.vault.ui.navigation.AuthNavigation
import com.quote.vault.worker.QuoteWorker
import dagger.hilt.android.HiltAndroidApp
import io.github.jan.supabase.auth.status.SessionStatus
import java.util.concurrent.TimeUnit
import javax.inject.Inject

object NotificationConstants {
    const val CHANNEL_ID = "quote_of_the_day"
    const val WORK_NAME = "quote_of_the_day_worker"
}

@HiltAndroidApp
class QuoteVaultApp : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        scheduleDailyQuoteWorker()
    }

    private fun createNotificationChannel() {
        val name = "Quote of the Day"
        val descriptionText = "Daily quote notifications"
        val importance = NotificationManager.IMPORTANCE_DEFAULT
        val channel = NotificationChannel(NotificationConstants.CHANNEL_ID, name, importance).apply {
            description = descriptionText
        }
        val notificationManager: NotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.createNotificationChannel(channel)
    }

    private fun scheduleDailyQuoteWorker() {
        val workRequest = PeriodicWorkRequestBuilder<QuoteWorker>(24, TimeUnit.HOURS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            NotificationConstants.WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}

@Composable
fun QuoteVaultApp(authRepository: AuthRepository) {
    val sessionStatus by authRepository.sessionStatus.collectAsState(initial = SessionStatus.Initializing)

    when (sessionStatus) {
        is SessionStatus.Authenticated -> AppNavigation()
        is SessionStatus.NotAuthenticated, is SessionStatus.RefreshFailure -> AuthNavigation()
        is SessionStatus.Initializing -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    }
}
