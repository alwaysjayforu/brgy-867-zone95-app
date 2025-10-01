package com.your.brgyapp.di

import com.google.firebase.firestore.FirebaseFirestore
import com.your.brgyapp.data.repository.AnnouncementRepository
import com.your.brgyapp.data.repository.OfficialRepository
import com.your.brgyapp.data.repository.ReportRepository
import com.your.brgyapp.data.repository.firebase.FirebaseAnnouncementRepository
import com.your.brgyapp.data.repository.firebase.FirebaseOfficialRepository
import com.your.brgyapp.data.repository.firebase.FirebaseReportRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindAnnouncementRepository(
        firebaseAnnouncementRepository: FirebaseAnnouncementRepository
    ): AnnouncementRepository

    @Binds
    @Singleton
    abstract fun bindReportRepository(
        firebaseReportRepository: FirebaseReportRepository
    ): ReportRepository

    @Binds
    @Singleton
    abstract fun bindOfficialRepository(
        firebaseOfficialRepository: FirebaseOfficialRepository
    ): OfficialRepository

    companion object {
        @Provides
        @Singleton
        fun provideFirebaseFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()
    }
}

