package com.example.project12rma.user

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

val Context.dataStore by preferencesDataStore(name = "user_store")

@Singleton
class UserRepo @Inject constructor(@ApplicationContext context: Context){
    private val dataStore = context.dataStore

    val userProfileFlow: Flow<UserProfile?> = dataStore.data.map { prefs ->
        val fullName = prefs[UserPreferences.FULL_NAME]
        val nickname = prefs[UserPreferences.NICKNAME]
        val email = prefs[UserPreferences.EMAIL]

        if(!fullName.isNullOrBlank() && !nickname.isNullOrBlank() && !email.isNullOrBlank()){
            UserProfile(fullName,nickname, email)
        }else null
    }

    suspend fun saveUserProfile(profile: UserProfile){
        dataStore.edit { prefs ->
            prefs[UserPreferences.FULL_NAME] = profile.fullName
            prefs[UserPreferences.NICKNAME] = profile.nickname
            prefs[UserPreferences.EMAIL] = profile.email
        }
    }
    suspend fun clearUserProfile() {
        dataStore.edit { prefs ->
            prefs.remove(UserPreferences.FULL_NAME)
            prefs.remove(UserPreferences.NICKNAME)
            prefs.remove(UserPreferences.EMAIL)
        }
    }
}
