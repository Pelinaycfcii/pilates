package com.pelinayceren.pilates.core.navigation

import com.pelinayceren.pilates.R


enum class PilatesRoutes(val title: String,val icon: Int){

    ONBOARDING("Onboarding", R.drawable.ic_home),
    HOME("Ana Ekran", R.drawable.ic_home),
    DISCOVER("Keşfet",R.drawable.ic_search),
    PROGRESS("Gelişim",R.drawable.ic_gelisim),
    PROFILE("Profil",R.drawable.ic_profil),
    DAILY_AFFIRMATIONS("Günlük Olumlamalar", R.drawable.ic_home),
    SIGN_IN("SignIn", R.drawable.ic_home),
    SIGN_UP("SignUp", R.drawable.ic_home),
}