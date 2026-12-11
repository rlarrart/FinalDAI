package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u000fj\u0002`\u0010H\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lar/edu/dai/robotmonitor/data/DefaultRobotRepository;", "Lar/edu/dai/robotmonitor/data/RobotRepository;", "api", "Lar/edu/dai/robotmonitor/remote/RobotApi;", "database", "Lar/edu/dai/robotmonitor/local/RobotDatabase;", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "clock", "Lkotlin/Function0;", "", "(Lar/edu/dai/robotmonitor/remote/RobotApi;Lar/edu/dai/robotmonitor/local/RobotDatabase;Lar/edu/dai/robotmonitor/local/RobotDao;Lkotlin/jvm/functions/Function0;)V", "describeFetchError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "observeFleet", "Lkotlinx/coroutines/flow/Flow;", "Lar/edu/dai/robotmonitor/domain/FleetSnapshot;", "refresh", "Lar/edu/dai/robotmonitor/data/RefreshResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestOperation", "Lar/edu/dai/robotmonitor/data/OperationResult;", "robotId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DefaultRobotRepository implements ar.edu.dai.robotmonitor.data.RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.RobotApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function0<java.lang.Long> clock = null;
    
    public DefaultRobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.RobotApi api, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDatabase database, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDao dao, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<java.lang.Long> clock) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<ar.edu.dai.robotmonitor.domain.FleetSnapshot> observeFleet() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object refresh(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.RefreshResult> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object requestOperation(@org.jetbrains.annotations.NotNull()
    java.lang.String robotId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.data.OperationResult> $completion) {
        return null;
    }
    
    private final java.lang.String describeFetchError(java.lang.Exception e) {
        return null;
    }
}