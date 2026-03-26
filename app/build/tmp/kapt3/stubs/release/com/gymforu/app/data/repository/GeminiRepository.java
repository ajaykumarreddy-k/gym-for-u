package com.gymforu.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/gymforu/app/data/repository/GeminiRepository;", "", "userPrefs", "Lcom/gymforu/app/data/local/UserPreferences;", "(Lcom/gymforu/app/data/local/UserPreferences;)V", "textPrompt", "", "visionPrompt", "analyzeFood", "Lcom/gymforu/app/ui/scanner/FoodResult;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lookupFoodByText", "query", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseJsonResponse", "jsonStr", "source", "Lcom/gymforu/app/ui/scanner/ScanSource;", "app_release"})
public final class GeminiRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.local.UserPreferences userPrefs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String visionPrompt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String textPrompt = null;
    
    @javax.inject.Inject()
    public GeminiRepository(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.local.UserPreferences userPrefs) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object analyzeFood(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.gymforu.app.ui.scanner.FoodResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object lookupFoodByText(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.gymforu.app.ui.scanner.FoodResult> $completion) {
        return null;
    }
    
    private final com.gymforu.app.ui.scanner.FoodResult parseJsonResponse(java.lang.String jsonStr, com.gymforu.app.ui.scanner.ScanSource source) {
        return null;
    }
}