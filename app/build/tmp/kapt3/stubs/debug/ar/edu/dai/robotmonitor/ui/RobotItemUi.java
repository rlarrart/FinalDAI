package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u00c6\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2 = {"Lar/edu/dai/robotmonitor/ui/RobotItemUi;", "", "robot", "Lar/edu/dai/robotmonitor/domain/Robot;", "ageSeconds", "", "isCritical", "", "blockReasons", "", "Lar/edu/dai/robotmonitor/domain/OperationBlockReason;", "outcome", "Lar/edu/dai/robotmonitor/domain/OperationOutcome;", "(Lar/edu/dai/robotmonitor/domain/Robot;JZLjava/util/List;Lar/edu/dai/robotmonitor/domain/OperationOutcome;)V", "getAgeSeconds", "()J", "getBlockReasons", "()Ljava/util/List;", "canRequest", "getCanRequest", "()Z", "getOutcome", "()Lar/edu/dai/robotmonitor/domain/OperationOutcome;", "getRobot", "()Lar/edu/dai/robotmonitor/domain/Robot;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"})
public final class RobotItemUi {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.domain.Robot robot = null;
    private final long ageSeconds = 0L;
    private final boolean isCritical = false;
    
    /**
     * Vacío = se puede solicitar. Calculado con la misma política que valida el ViewModel.
     */
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<ar.edu.dai.robotmonitor.domain.OperationBlockReason> blockReasons = null;
    @org.jetbrains.annotations.Nullable()
    private final ar.edu.dai.robotmonitor.domain.OperationOutcome outcome = null;
    
    public RobotItemUi(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot, long ageSeconds, boolean isCritical, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends ar.edu.dai.robotmonitor.domain.OperationBlockReason> blockReasons, @org.jetbrains.annotations.Nullable()
    ar.edu.dai.robotmonitor.domain.OperationOutcome outcome) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.domain.Robot getRobot() {
        return null;
    }
    
    public final long getAgeSeconds() {
        return 0L;
    }
    
    public final boolean isCritical() {
        return false;
    }
    
    /**
     * Vacío = se puede solicitar. Calculado con la misma política que valida el ViewModel.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.domain.OperationBlockReason> getBlockReasons() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final ar.edu.dai.robotmonitor.domain.OperationOutcome getOutcome() {
        return null;
    }
    
    public final boolean getCanRequest() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.domain.Robot component1() {
        return null;
    }
    
    public final long component2() {
        return 0L;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.domain.OperationBlockReason> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final ar.edu.dai.robotmonitor.domain.OperationOutcome component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final ar.edu.dai.robotmonitor.ui.RobotItemUi copy(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot, long ageSeconds, boolean isCritical, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends ar.edu.dai.robotmonitor.domain.OperationBlockReason> blockReasons, @org.jetbrains.annotations.Nullable()
    ar.edu.dai.robotmonitor.domain.OperationOutcome outcome) {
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