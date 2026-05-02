package com.example.courseshub.presentation.navigation

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.courseshub.R
import com.example.courseshub.presentation.AccountFragment
import com.example.feature_courses.presentation.favorites.FavoritesFragment
import com.example.feature_courses.presentation.main.MainFragment
import com.example.feature_login.presentation.LoginFragment

class AppNavigator(
    private val fragmentManager: FragmentManager
) {

    fun openLogin() {
        replace(LoginFragment.newInstance())
    }

    fun openMain() {
        replace(MainFragment.newInstance())
    }

    fun openFavorites() {
        replace(FavoritesFragment.newInstance())
    }

    fun openAccount() {
        replace(AccountFragment.newInstance())
    }

    private fun replace(fragment: Fragment) {
        fragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}