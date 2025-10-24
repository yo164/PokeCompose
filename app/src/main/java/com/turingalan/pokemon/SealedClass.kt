package com.turingalan.pokemon

sealed class SealedClass (val route: String){


        object Home: SealedClass(route = "MainActivity.kt")
        object Detail: SealedClass(route = "CharacterRender.kt")

}