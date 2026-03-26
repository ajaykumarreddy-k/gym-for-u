package com.gymforu.app;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0010"}, d2 = {"Lcom/gymforu/app/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/gymforu/app/databinding/ActivityMainBinding;", "userPrefs", "Lcom/gymforu/app/data/local/UserPreferences;", "getUserPrefs", "()Lcom/gymforu/app/data/local/UserPreferences;", "setUserPrefs", "(Lcom/gymforu/app/data/local/UserPreferences;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "recreateWithTheme", "app_release"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.gymforu.app.databinding.ActivityMainBinding binding;
    @javax.inject.Inject()
    public com.gymforu.app.data.local.UserPreferences userPrefs;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.gymforu.app.data.local.UserPreferences getUserPrefs() {
        return null;
    }
    
    public final void setUserPrefs(@org.jetbrains.annotations.NotNull()
    com.gymforu.app.data.local.UserPreferences p0) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    public final void recreateWithTheme() {
    }
}