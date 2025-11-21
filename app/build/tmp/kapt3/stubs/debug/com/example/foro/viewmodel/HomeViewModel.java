package com.example.foro.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\r0\u00192\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00192\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\u0006\u0010\u0015\u001a\u00020\u0014J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\f2\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/example/foro/viewmodel/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "postRepository", "Lcom/example/foro/repository/PostRepository;", "commentRepository", "Lcom/example/foro/repository/CommentRepository;", "postVoteDao", "Lcom/example/foro/dao/PostVoteDao;", "userDao", "Lcom/example/foro/dao/UserDao;", "(Lcom/example/foro/repository/PostRepository;Lcom/example/foro/repository/CommentRepository;Lcom/example/foro/dao/PostVoteDao;Lcom/example/foro/dao/UserDao;)V", "posts", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/example/foro/model/Post;", "getPosts", "()Lkotlinx/coroutines/flow/StateFlow;", "addComment", "", "postId", "", "userId", "text", "", "getCommentsForPost", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/foro/model/Comment;", "getPostFlowById", "getUsername", "getVoteCount", "votePost", "voteType", "app_debug"})
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.foro.repository.PostRepository postRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.foro.repository.CommentRepository commentRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.foro.dao.PostVoteDao postVoteDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.foro.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.foro.model.Post>> posts = null;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.example.foro.repository.PostRepository postRepository, @org.jetbrains.annotations.NotNull()
    com.example.foro.repository.CommentRepository commentRepository, @org.jetbrains.annotations.NotNull()
    com.example.foro.dao.PostVoteDao postVoteDao, @org.jetbrains.annotations.NotNull()
    com.example.foro.dao.UserDao userDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.foro.model.Post>> getPosts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getUsername(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.foro.model.Post> getPostFlowById(int postId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.foro.model.Comment>> getCommentsForPost(int postId) {
        return null;
    }
    
    public final void addComment(int postId, int userId, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getVoteCount(int postId) {
        return null;
    }
    
    public final void votePost(int postId, int userId, int voteType) {
    }
}