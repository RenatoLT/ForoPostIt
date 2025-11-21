package com.example.foro.ui.screens.discover;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a^\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\rH\u0007\u001a6\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000eH\u0007\u00a8\u0006\u0015"}, d2 = {"DiscoverScreen", "", "homeViewModel", "Lcom/example/foro/viewmodel/HomeViewModel;", "isDarkMode", "", "onToggleDarkMode", "Lkotlin/Function0;", "onCreateClick", "navController", "Landroidx/navigation/NavHostController;", "onProfileClick", "onPostClick", "Lkotlin/Function1;", "", "PostCard", "post", "Lcom/example/foro/model/Post;", "voteCount", "onClick", "currentUserId", "app_debug"})
public final class DiscoverScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void DiscoverScreen(@org.jetbrains.annotations.NotNull()
    com.example.foro.viewmodel.HomeViewModel homeViewModel, boolean isDarkMode, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onToggleDarkMode, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onCreateClick, @org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onProfileClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onPostClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PostCard(@org.jetbrains.annotations.NotNull()
    com.example.foro.model.Post post, int voteCount, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    com.example.foro.viewmodel.HomeViewModel homeViewModel, int currentUserId) {
    }
}