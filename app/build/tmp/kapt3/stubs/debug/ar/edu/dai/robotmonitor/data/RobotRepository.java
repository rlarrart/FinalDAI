package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2 = {"Lar/edu/dai/robotmonitor/data/RobotRepository;", "", "observeFleet", "Lkotlinx/coroutines/flow/Flow;", "Lar/edu/dai/robotmonitor/domain/FleetSnapshot;", "refresh", "Lar/edu/dai/robotmonitor/data/RefreshResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestOperation", "Lar/edu/dai/robotmonitor/data/OperationResult;", "robotId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface RobotRepository {
    
    /**
     * Fuente de verdad local y observable. Emite al cambiar la flota o la marca de sincronización.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<ar.edu.dai.robotmonitor.domain.FleetSnapshot> observeFleet();
    
    /**
     * Consulta la flota completa y reemplaza Room en una transacción. Nunca lanza (salvo cancelación).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object refresh(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.RefreshResult> $completion);
    
    /**
     * Un único intento. Nunca reintenta ni reenvía. Nunca lanza (salvo cancelación).
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperationResult> $completion);
}