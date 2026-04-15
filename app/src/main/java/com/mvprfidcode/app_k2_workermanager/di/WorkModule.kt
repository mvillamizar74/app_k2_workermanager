package com.mvprfidcode.app_k2_workermanager.di

import android.content.Context
import androidx.work.WorkManager
import com.mvprfidcode.app_k2_workermanager.data.repository.WorkRepositoryImpl
import com.mvprfidcode.app_k2_workermanager.domain.repository.WorkRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class WorkModule {

    @Binds
    @Singleton
    abstract fun bindWorkRepository(
        workRepositoryImpl: WorkRepositoryImpl
    ): WorkRepository

    companion object {
        @Provides
        @Singleton
        fun provideWorkManager(@ApplicationContext context: Context): WorkManager {
            return WorkManager.getInstance(context)
        }
    }
}
