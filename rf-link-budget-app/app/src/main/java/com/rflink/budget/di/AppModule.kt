package com.rflink.budget.di

import android.content.Context
import androidx.room.Room
import com.rflink.budget.data.local.database.AppDatabase
import com.rflink.budget.data.local.database.dao.DeviceDao
import com.rflink.budget.data.local.database.dao.ProjectDao
import com.rflink.budget.data.repository.DeviceRepositoryImpl
import com.rflink.budget.data.repository.ProjectRepositoryImpl
import com.rflink.budget.domain.repository.DeviceRepository
import com.rflink.budget.domain.repository.ProjectRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "rflink_budget_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideProjectDao(database: AppDatabase): ProjectDao {
        return database.projectDao()
    }

    @Provides
    @Singleton
    fun provideDeviceDao(database: AppDatabase): DeviceDao {
        return database.deviceDao()
    }

    @Provides
    @Singleton
    fun provideProjectRepository(projectDao: ProjectDao): ProjectRepository {
        return ProjectRepositoryImpl(projectDao)
    }

    @Provides
    @Singleton
    fun provideDeviceRepository(deviceDao: DeviceDao): DeviceRepository {
        return DeviceRepositoryImpl(deviceDao)
    }
}
