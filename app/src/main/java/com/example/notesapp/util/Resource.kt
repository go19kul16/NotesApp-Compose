package com.example.notesapp.util

/**
 * A generic sealed class to represent a resource's state (Loading, Success, Error).
 * This is very useful for showing different UI states.
 */
sealed class Resource<T>(val data: T? = null, val message: String? = null) {

    /**
     * Represents a successful state with data.
     */
    class Success<T>(data: T) : Resource<T>(data)

    /**
     * Represents an error state with an error message.
     */
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)

    /**
     * Represents a loading state, optionally with a previous data.
     */
    class Loading<T>(data: T? = null) : Resource<T>(data)
}