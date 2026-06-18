package com.parikshapro.library.di

import com.parikshapro.library.ui.nav.base.AppNavigator
import com.parikshapro.library.ui.nav.dashboard.impl.OwnerDashboardAppNavigator
import com.parikshapro.library.ui.nav.dashboard.impl.StudentDashboardAppNavigator
import com.parikshapro.library.ui.nav.app.impl.RootAppNavigator
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Singleton

/**
 *Created by Niraj on 3-01-2025
 */

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    companion object {
        const val NAVIGATOR_ROOT = "navigator.root"
        const val NAVIGATOR_OWNER_DASHBOARD = "navigator.dashboard"
        const val NAVIGATOR_STUDENT_DASHBOARD = "navigator.student.dashboard"
    }


    @Named(NAVIGATOR_ROOT)
    @Singleton
    @Binds
    abstract fun bindAppNavigator(appNavigatorImpl: RootAppNavigator): AppNavigator

    @Named(NAVIGATOR_OWNER_DASHBOARD)
    @Singleton
    @Binds
    abstract fun bindAppNavigatorDashboard(appNavigatorImpl: OwnerDashboardAppNavigator): AppNavigator

    @Named(NAVIGATOR_STUDENT_DASHBOARD)
    @Singleton
    @Binds
    abstract fun bindAppNavigatorStudentDashboard(appNavigatorImpl: StudentDashboardAppNavigator): AppNavigator


}