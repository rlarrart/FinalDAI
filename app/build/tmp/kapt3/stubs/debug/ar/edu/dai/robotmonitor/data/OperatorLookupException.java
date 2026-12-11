package ar.edu.dai.robotmonitor.data;

/**
 * Error de la consulta auxiliar. Conserva el origen intentado: no hay fallback que oculte la falla.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lar/edu/dai/robotmonitor/data/OperatorLookupException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "origin", "Lar/edu/dai/robotmonitor/data/OperatorOrigin;", "cause", "", "(Lar/edu/dai/robotmonitor/data/OperatorOrigin;Ljava/lang/Throwable;)V", "getOrigin", "()Lar/edu/dai/robotmonitor/data/OperatorOrigin;", "app_debug"})
public final class OperatorLookupException extends java.lang.Exception {
    @org.jetbrains.annotations.Nullable()
    private final ar.edu.dai.robotmonitor.data.OperatorOrigin origin = null;
    
    public OperatorLookupException(@org.jetbrains.annotations.Nullable()
    ar.edu.dai.robotmonitor.data.OperatorOrigin origin, @org.jetbrains.annotations.NotNull()
    java.lang.Throwable cause) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final ar.edu.dai.robotmonitor.data.OperatorOrigin getOrigin() {
        return null;
    }
}