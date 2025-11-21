package com.example.foro.ui.nav

object Routes {
    const val HOME = "home"
    const val DISCOVER = "discover"
    const val PROFILE = "profile"
    const val CREATE = "create"
    const val POST_DETAIL = "post_detail/{postId}"

    const val LOGIN = "login"

    const val REGISTER = "register"
    fun postDetail(postId: Int) = "post_detail/$postId"
}