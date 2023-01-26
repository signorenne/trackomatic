package com.n7labs.trackomatic.domain.model.types

import android.os.Bundle
import androidx.navigation.NavType
import com.google.gson.Gson
import com.n7labs.trackomatic.domain.model.Session

class SessionType : NavType<Session>(isNullableAllowed = false) {
    @Suppress("DEPRECATION")
    override fun get(bundle: Bundle, key: String): Session? {
        return bundle.getParcelable(key)
    }
    override fun parseValue(value: String): Session {
        return Gson().fromJson(value, Session::class.java)
    }
    override fun put(bundle: Bundle, key: String, value: Session) {
        bundle.putParcelable(key, value)
    }
}