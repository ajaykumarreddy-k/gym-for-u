package com.gymforu.app.ui.scanner;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0017J\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013H\u0002J\u0016\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/gymforu/app/ui/scanner/ScannerViewModel;", "Landroidx/lifecycle/ViewModel;", "foodRepo", "Lcom/gymforu/app/data/repository/FoodRepository;", "geminiRepo", "Lcom/gymforu/app/data/repository/GeminiRepository;", "tfliteRepo", "Lcom/gymforu/app/data/repository/TFLiteRepository;", "(Lcom/gymforu/app/data/repository/FoodRepository;Lcom/gymforu/app/data/repository/GeminiRepository;Lcom/gymforu/app/data/repository/TFLiteRepository;)V", "_isLoading", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "_logEvent", "Lcom/gymforu/app/ui/scanner/LogEvent;", "isLoading", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "lastScanned", "", "logEvent", "getLogEvent", "analyzePhotoAndLog", "", "bitmap", "Landroid/graphics/Bitmap;", "autoLog", "food", "Lcom/gymforu/app/ui/scanner/FoodResult;", "(Lcom/gymforu/app/ui/scanner/FoodResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearEvent", "lookupAndAutoLog", "query", "displayName", "onBarcodeDetected", "rawValue", "format", "", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ScannerViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.FoodRepository foodRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.GeminiRepository geminiRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.TFLiteRepository tfliteRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.gymforu.app.ui.scanner.LogEvent> _logEvent = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.gymforu.app.ui.scanner.LogEvent> logEvent = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _isLoading = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastScanned = "";
    
    @javax.inject.Inject()
    public ScannerViewModel(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.FoodRepository foodRepo, @org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.GeminiRepository geminiRepo, @org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.TFLiteRepository tfliteRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.gymforu.app.ui.scanner.LogEvent> getLogEvent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Boolean> isLoading() {
        return null;
    }
    
    public final void onBarcodeDetected(@org.jetbrains.annotations.NotNull()
    java.lang.String rawValue, int format) {
    }
    
    public final void analyzePhotoAndLog(@org.jetbrains.annotations.NotNull()
    android.graphics.Bitmap bitmap) {
    }
    
    private final void lookupAndAutoLog(java.lang.String query, java.lang.String displayName) {
    }
    
    private final java.lang.Object autoLog(com.gymforu.app.ui.scanner.FoodResult food, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void clearEvent() {
    }
}