package com.gymforu.app.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR)\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00140\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000e\u00a8\u0006\u001f"}, d2 = {"Lcom/gymforu/app/ui/dashboard/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/gymforu/app/data/repository/StepsRepository;", "foodRepo", "Lcom/gymforu/app/data/repository/FoodRepository;", "userPrefs", "Lcom/gymforu/app/data/local/UserPreferences;", "(Lcom/gymforu/app/data/repository/StepsRepository;Lcom/gymforu/app/data/repository/FoodRepository;Lcom/gymforu/app/data/local/UserPreferences;)V", "todayFood", "Landroidx/lifecycle/LiveData;", "", "Lcom/gymforu/app/data/model/FoodEntry;", "getTodayFood", "()Landroidx/lifecycle/LiveData;", "todayMacros", "Lkotlin/Triple;", "", "getTodayMacros", "todayProgress", "Lkotlin/Pair;", "getTodayProgress", "todaySteps", "Lcom/gymforu/app/data/model/StepEntry;", "getTodaySteps", "userStatsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/gymforu/app/ui/dashboard/UserStats;", "weeklyStats", "Lcom/gymforu/app/ui/dashboard/WeeklyStats;", "getWeeklyStats", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.StepsRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.FoodRepository foodRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.local.UserPreferences userPrefs = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.gymforu.app.data.model.StepEntry> todaySteps = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.data.model.FoodEntry>> todayFood = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer>> todayMacros = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.gymforu.app.ui.dashboard.UserStats> userStatsFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> todayProgress = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.gymforu.app.ui.dashboard.WeeklyStats> weeklyStats = null;
    
    @javax.inject.Inject()
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.StepsRepository repo, @org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.FoodRepository foodRepo, @org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.local.UserPreferences userPrefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.gymforu.app.data.model.StepEntry> getTodaySteps() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.data.model.FoodEntry>> getTodayFood() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer>> getTodayMacros() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getTodayProgress() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.gymforu.app.ui.dashboard.WeeklyStats> getWeeklyStats() {
        return null;
    }
}