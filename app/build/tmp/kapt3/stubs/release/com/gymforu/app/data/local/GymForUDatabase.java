package com.gymforu.app.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2 = {"Lcom/gymforu/app/data/local/GymForUDatabase;", "Landroidx/room/RoomDatabase;", "()V", "foodDao", "Lcom/gymforu/app/data/local/FoodDao;", "stepsDao", "Lcom/gymforu/app/data/local/StepsDao;", "app_release"})
@androidx.room.Database(entities = {com.gymforu.app.data.model.StepEntry.class, com.gymforu.app.data.model.FoodEntry.class}, version = 3, exportSchema = false)
public abstract class GymForUDatabase extends androidx.room.RoomDatabase {
    
    public GymForUDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.gymforu.app.data.local.StepsDao stepsDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.gymforu.app.data.local.FoodDao foodDao();
}