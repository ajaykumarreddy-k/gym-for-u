package com.gymforu.app.ui.history;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/gymforu/app/ui/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "foodRepo", "Lcom/gymforu/app/data/repository/FoodRepository;", "(Lcom/gymforu/app/data/repository/FoodRepository;)V", "_date", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "daySummary", "Landroidx/lifecycle/LiveData;", "Lcom/gymforu/app/ui/history/DaySummary;", "getDaySummary", "()Landroidx/lifecycle/LiveData;", "entries", "", "Lcom/gymforu/app/data/model/FoodEntry;", "getEntries", "lastDeleted", "deleteEntry", "", "entry", "loadForDate", "date", "undoDelete", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.FoodRepository foodRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _date = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.data.model.FoodEntry>> entries = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.gymforu.app.ui.history.DaySummary> daySummary = null;
    @org.jetbrains.annotations.Nullable()
    private com.gymforu.app.data.model.FoodEntry lastDeleted;
    
    @javax.inject.Inject()
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.FoodRepository foodRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.data.model.FoodEntry>> getEntries() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.gymforu.app.ui.history.DaySummary> getDaySummary() {
        return null;
    }
    
    public final void loadForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
    }
    
    public final void deleteEntry(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.model.FoodEntry entry) {
    }
    
    public final void undoDelete() {
    }
}