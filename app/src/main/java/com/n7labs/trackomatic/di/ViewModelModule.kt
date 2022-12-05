package com.n7labs.trackomatic.di

import com.n7labs.trackomatic.domain.usecase.*
import com.n7labs.trackomatic.domain.usecase.validatable.*
import com.n7labs.trackomatic.ui.screens.navigation.MyRouteNavigator
import com.n7labs.trackomatic.ui.screens.navigation.RouteNavigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
class ViewModelModule {
    @Provides
    @ViewModelScoped
    fun bindRouteNavigator(): RouteNavigator = MyRouteNavigator()
}