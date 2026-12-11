package ar.edu.dai.robotmonitor.domain;

/**
 * Modelo de dominio puro (sin Android, Room ni Retrofit).
 * Las reglas de negocio viven acá para poder aplicarlas desde el ViewModel
 * y no depender del estado visual de un botón.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\b"}, d2 = {"Lar/edu/dai/robotmonitor/domain/RobotStatus;", "", "(Ljava/lang/String;I)V", "IDLE", "WORKING", "ERROR", "UNKNOWN", "Companion", "app_debug"})
public enum RobotStatus {
    /*public static final*/ IDLE /* = new IDLE() */,
    /*public static final*/ WORKING /* = new WORKING() */,
    /*public static final*/ ERROR /* = new ERROR() */,
    /*public static final*/ UNKNOWN /* = new UNKNOWN() */;
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.domain.RobotStatus.Companion Companion = null;
    
    RobotStatus() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<ar.edu.dai.robotmonitor.domain.RobotStatus> getEntries() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lar/edu/dai/robotmonitor/domain/RobotStatus$Companion;", "", "()V", "parse", "Lar/edu/dai/robotmonitor/domain/RobotStatus;", "raw", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final ar.edu.dai.robotmonitor.domain.RobotStatus parse(@org.jetbrains.annotations.NotNull()
        java.lang.String raw) {
            return null;
        }
    }
}