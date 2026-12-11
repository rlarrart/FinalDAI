package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0003\u001a\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0003\u001a\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0003\u001a\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007\u001a\f\u0010\u001a\u001a\u00020\u001b*\u00020\u001cH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006\u001d"}, d2 = {"Critical", "Landroidx/compose/ui/graphics/Color;", "J", "Ok", "Warn", "FleetBanner", "", "state", "Lar/edu/dai/robotmonitor/ui/RobotUiState;", "OperatorCard", "Lar/edu/dai/robotmonitor/ui/OperatorUiState;", "onLookup", "Lkotlin/Function0;", "OutcomeText", "outcome", "Lar/edu/dai/robotmonitor/domain/OperationOutcome;", "RobotCard", "item", "Lar/edu/dai/robotmonitor/ui/RobotItemUi;", "onRequest", "RobotRoute", "viewModel", "Lar/edu/dai/robotmonitor/ui/RobotViewModel;", "RobotScreen", "actions", "Lar/edu/dai/robotmonitor/ui/RobotActions;", "message", "", "Lar/edu/dai/robotmonitor/domain/OperationBlockReason;", "app_debug"})
public final class RobotScreenKt {
    private static final long Critical = 0L;
    private static final long Ok = 0L;
    private static final long Warn = 0L;
    
    /**
     * Punto de entrada: obtiene el estado del ViewModel con conocimiento del ciclo de vida.
     */
    @androidx.compose.runtime.Composable()
    public static final void RobotRoute(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotViewModel viewModel) {
    }
    
    /**
     * Pantalla sin estado propio: recibe estado inmutable y emite acciones. No toca datos.
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void RobotScreen(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotUiState state, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotActions actions) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FleetBanner(ar.edu.dai.robotmonitor.ui.RobotUiState state) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void OperatorCard(ar.edu.dai.robotmonitor.ui.OperatorUiState state, kotlin.jvm.functions.Function0<kotlin.Unit> onLookup) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void RobotCard(ar.edu.dai.robotmonitor.ui.RobotItemUi item, kotlin.jvm.functions.Function0<kotlin.Unit> onRequest) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void OutcomeText(ar.edu.dai.robotmonitor.domain.OperationOutcome outcome) {
    }
    
    private static final java.lang.String message(ar.edu.dai.robotmonitor.domain.OperationBlockReason $this$message) {
        return null;
    }
}