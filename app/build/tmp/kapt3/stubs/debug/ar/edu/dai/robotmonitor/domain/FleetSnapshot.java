package ar.edu.dai.robotmonitor.domain;

/**
 * Última flota válida conocida. [lastSyncAt] es null si nunca hubo una consulta exitosa.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ*\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2 = {"Lar/edu/dai/robotmonitor/domain/FleetSnapshot;", "", "robots", "", "Lar/edu/dai/robotmonitor/domain/Robot;", "lastSyncAt", "", "(Ljava/util/List;Ljava/lang/Long;)V", "hasStoredFleet", "", "getHasStoredFleet", "()Z", "getLastSyncAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRobots", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Long;)Lar/edu/dai/robotmonitor/domain/FleetSnapshot;", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class FleetSnapshot {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<ar.edu.dai.robotmonitor.domain.Robot> robots = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastSyncAt = null;
    
    public FleetSnapshot(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.domain.Robot> robots, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSyncAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.domain.Robot> getRobots() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastSyncAt() {
        return null;
    }
    
    public final boolean getHasStoredFleet() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.domain.Robot> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.domain.FleetSnapshot copy(@org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.domain.Robot> robots, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSyncAt) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}