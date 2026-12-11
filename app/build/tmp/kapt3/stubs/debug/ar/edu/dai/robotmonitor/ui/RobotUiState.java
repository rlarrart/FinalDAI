package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0014H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0007H\u00c6\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010-\u001a\u00020\u000bH\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u000eH\u00c6\u0003J\t\u00100\u001a\u00020\u000eH\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00c6\u0003J|\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u00c6\u0001\u00a2\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u00020\u000eH\u00d6\u0001J\t\u00107\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001eR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u0017\u00a8\u00068"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotUiState;", "", "fleetStatus", "Lar/edu/dai/robotmonitor/ui/FleetStatus;", "errorMessage", "", "isRefreshing", "", "lastSyncAt", "", "filter", "Lar/edu/dai/robotmonitor/domain/RobotFilter;", "search", "totalCount", "", "criticalCount", "items", "", "Lar/edu/dai/robotmonitor/ui/RobotItemUi;", "operator", "Lar/edu/dai/robotmonitor/ui/OperatorUiState;", "(Lar/edu/dai/robotmonitor/ui/FleetStatus;Ljava/lang/String;ZLjava/lang/Long;Lar/edu/dai/robotmonitor/domain/RobotFilter;Ljava/lang/String;IILjava/util/List;Lar/edu/dai/robotmonitor/ui/OperatorUiState;)V", "getCriticalCount", "()I", "getErrorMessage", "()Ljava/lang/String;", "getFilter", "()Lar/edu/dai/robotmonitor/domain/RobotFilter;", "getFleetStatus", "()Lar/edu/dai/robotmonitor/ui/FleetStatus;", "()Z", "getItems", "()Ljava/util/List;", "getLastSyncAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOperator", "()Lar/edu/dai/robotmonitor/ui/OperatorUiState;", "getSearch", "getTotalCount", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lar/edu/dai/robotmonitor/ui/FleetStatus;Ljava/lang/String;ZLjava/lang/Long;Lar/edu/dai/robotmonitor/domain/RobotFilter;Ljava/lang/String;IILjava/util/List;Lar/edu/dai/robotmonitor/ui/OperatorUiState;)Lar/edu/dai/robotmonitor/ui/RobotUiState;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class RobotUiState {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String errorMessage = null;
    private final boolean isRefreshing = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastSyncAt = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.RobotFilter filter = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String search = null;
    private final int totalCount = 0;
    private final int criticalCount = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.ui.OperatorUiState operator = null;
    
    public RobotUiState(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, boolean isRefreshing, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSyncAt, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.RobotFilter filter, @org.jetbrains.annotations.NotNull()
    java.lang.String search, int totalCount, int criticalCount, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperatorUiState operator) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus getFleetStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getErrorMessage() {
        return null;
    }
    
    public final boolean isRefreshing() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastSyncAt() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.domain.RobotFilter getFilter() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSearch() {
        return null;
    }
    
    public final int getTotalCount() {
        return 0;
    }
    
    public final int getCriticalCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> getItems() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.OperatorUiState getOperator() {
        return null;
    }
    
    public RobotUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.FleetStatus component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.OperatorUiState component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.domain.RobotFilter component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.RobotUiState copy(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.FleetStatus fleetStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, boolean isRefreshing, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSyncAt, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.RobotFilter filter, @org.jetbrains.annotations.NotNull()
    java.lang.String search, int totalCount, int criticalCount, @org.jetbrains.annotations.NotNull()
    java.util.List<ar.edu.dai.robotmonitor.ui.RobotItemUi> items, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperatorUiState operator) {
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