package ar.edu.dai.robotmonitor.domain;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lar/edu/dai/robotmonitor/domain/OperationPolicy;", "", "()V", "MAX_TELEMETRY_AGE_MILLIS", "", "MIN_BATTERY", "", "validate", "", "Lar/edu/dai/robotmonitor/domain/OperationBlockReason;", "robot", "Lar/edu/dai/robotmonitor/domain/Robot;", "now", "requestInFlight", "", "app_debug"})
public final class OperationPolicy {
    public static final int MIN_BATTERY = 20;
    public static final long MAX_TELEMETRY_AGE_MILLIS = 30000L;
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.domain.OperationPolicy INSTANCE = null;
    
    private OperationPolicy() {
        super();
    }
    
    /**
     * Devuelve TODOS los motivos de bloqueo (lista vacía = se puede solicitar).
     * Las cuatro condiciones deben cumplirse simultáneamente.
     * [now] se toma en el momento de evaluar, nunca en el de renderizar.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<ar.edu.dai.robotmonitor.domain.OperationBlockReason> validate(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot, long now, boolean requestInFlight) {
        return null;
    }
}