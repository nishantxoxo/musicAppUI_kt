package com.example.musicapp

import androidx.annotation.DrawableRes
import org.checkerframework.common.subtyping.qual.Bottom

sealed class Screen(val title: String, val route: String) {
    sealed class bottomScreen(val btitle: String, val broute: String, @DrawableRes val icon: Int) :
    Screen(btitle, broute){
        object Home : bottomScreen(
            "Home",
            "home",
            R.drawable.ic_account
        )
        object Library : bottomScreen(
            "Library",
            "library",
            R.drawable.ic_subscribe,
        )
        object browse : bottomScreen(
            "Browse",
            "browse",
            R.drawable.baseline_person_add_alt_1_24)

    }

    sealed class DrawerScreen(val dtitle: String, val droute: String, @DrawableRes val icon: Int) :
            Screen(dtitle, droute){
                object Account: DrawerScreen(
                    "Account",
                    "account",
                    R.drawable.ic_account
                )
        object Subscription: DrawerScreen(
            "Subscription",
            "subscribe",
            R.drawable.ic_subscribe,
        )

        object AddAccount: DrawerScreen(
            "Add Account",
            "add_acc",
            R.drawable.baseline_person_add_alt_1_24
        )
            }

}


val screensInBottom = listOf(
    Screen.bottomScreen.Home,
    Screen.bottomScreen.browse,
    Screen.bottomScreen.Library,


)

val screensInDrawer = listOf(
    Screen.DrawerScreen.Account,
    Screen.DrawerScreen.Subscription,
    Screen.DrawerScreen.AddAccount
)