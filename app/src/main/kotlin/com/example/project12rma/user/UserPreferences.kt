package com.example.project12rma.user

import androidx.datastore.preferences.core.stringPreferencesKey

object UserPreferences{
    val FULL_NAME = stringPreferencesKey("full_name")
    val NICKNAME = stringPreferencesKey("nickname")
    val EMAIL = stringPreferencesKey("email")
}