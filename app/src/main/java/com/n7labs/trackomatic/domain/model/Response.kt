package com.n7labs.trackomatic.domain.model

/**
 * Used to provide a simple mechanism to store data provided
 * by API calls and coordinate the ui to display things the right way
 */

sealed class Response<out T> {

    // Waiting for api call to be completed
    object Loading: Response<Nothing>()

    // Store api success (signin completed...)
    data class Success<out T>(
        val data: T?
    ): Response<T>()

    // Store api failure (email already exists in firebase...)
    data class Failure(
        val e: Exception
    ): Response<Nothing>()

}