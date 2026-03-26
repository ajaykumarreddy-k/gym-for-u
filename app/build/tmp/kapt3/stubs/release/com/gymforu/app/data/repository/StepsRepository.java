package com.gymforu.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/gymforu/app/data/repository/StepsRepository;", "", "dao", "Lcom/gymforu/app/data/local/StepsDao;", "(Lcom/gymforu/app/data/local/StepsDao;)V", "getAllByDateDesc", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/gymforu/app/data/model/StepEntry;", "getForDate", "date", "", "getForDates", "dates", "upsert", "", "entry", "(Lcom/gymforu/app/data/model/StepEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class StepsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.gymforu.app.data.local.StepsDao dao = null;
    
    @javax.inject.Inject()
    public StepsRepository(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.local.StepsDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.gymforu.app.data.model.StepEntry> getForDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gymforu.app.data.model.StepEntry>> getForDates(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> dates) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.gymforu.app.data.model.StepEntry>> getAllByDateDesc() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object upsert(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.model.StepEntry entry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}