package ar.edu.dai.robotmonitor.ui;

/**
 * Acciones que la UI comunica al ViewModel. La UI no ejecuta lógica de datos.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&\u00a8\u0006\r"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotActions;", "", "onFilterChange", "", "filter", "Lar/edu/dai/robotmonitor/domain/RobotFilter;", "onLookupOperator", "onRefresh", "onRequestOperation", "robotId", "", "onSearchChange", "text", "app_debug"})
public abstract interface RobotActions {
    
    public abstract void onRefresh();
    
    public abstract void onFilterChange(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.RobotFilter filter);
    
    public abstract void onSearchChange(@org.jetbrains.annotations.NotNull()
    java.lang.String text);
    
    public abstract void onRequestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId);
    
    public abstract void onLookupOperator();
}