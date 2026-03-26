package com.gymforu.app.ui.steps;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0010J\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0010R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016\u00a8\u0006!"}, d2 = {"Lcom/gymforu/app/ui/steps/StepsViewModel;", "Landroidx/lifecycle/ViewModel;", "stepsRepo", "Lcom/gymforu/app/data/repository/StepsRepository;", "prefs", "Lcom/gymforu/app/data/local/UserPreferences;", "(Lcom/gymforu/app/data/repository/StepsRepository;Lcom/gymforu/app/data/local/UserPreferences;)V", "_logResult", "Landroidx/lifecycle/MutableLiveData;", "", "_todayEntry", "Lcom/gymforu/app/data/model/StepEntry;", "_weekData", "", "Lcom/gymforu/app/ui/steps/StepDayEntry;", "dailyGoal", "", "getDailyGoal", "()I", "logResult", "Landroidx/lifecycle/LiveData;", "getLogResult", "()Landroidx/lifecycle/LiveData;", "todayEntry", "getTodayEntry", "weekData", "getWeekData", "clearLogResult", "", "loadWeek", "offset", "logSteps", "steps", "app_release"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class StepsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.repository.StepsRepository stepsRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.local.UserPreferences prefs = null;
    private final int dailyGoal = 10000;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.gymforu.app.ui.steps.StepDayEntry>> _weekData = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.ui.steps.StepDayEntry>> weekData = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.gymforu.app.data.model.StepEntry> _todayEntry = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.gymforu.app.data.model.StepEntry> todayEntry = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _logResult = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.String> logResult = null;
    
    @javax.inject.Inject()
    public StepsViewModel(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.repository.StepsRepository stepsRepo, @org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.local.UserPreferences prefs) {
        super();
    }
    
    public final int getDailyGoal() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.gymforu.app.ui.steps.StepDayEntry>> getWeekData() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.gymforu.app.data.model.StepEntry> getTodayEntry() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.String> getLogResult() {
        return null;
    }
    
    public final void loadWeek(int offset) {
    }
    
    public final void logSteps(int steps) {
    }
    
    public final void clearLogResult() {
    }
}