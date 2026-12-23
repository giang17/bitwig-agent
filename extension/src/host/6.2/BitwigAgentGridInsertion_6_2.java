import com.bitwig.base.async.yef;
import com.bitwig.flt.document.core.master.DGJ;
import com.bitwig.flt.document.core.master.fMw;
import com.bitwig.flt.document.core.master.vFt;
import dev.bitwigagent.grid.GridInsertionBridge;

/** Loaded only by name after exact binary and live Class-identity checks. */
public final class BitwigAgentGridInsertion_6_2 extends Sui implements GridInsertionBridge {
    private final GridInsertionBridge.Callback callback;

    public BitwigAgentGridInsertion_6_2(GridInsertionBridge.Callback callback) {
        super(null); // Native rejection cleanup must precede outward request failure notification.
        this.callback = java.util.Objects.requireNonNull(callback);
    }
    // javac ignores Sui's obfuscated synthetic bridges; retain their exact native conversion targets.
    @Override
    public Object DkT(Object value, vFt context) {
        return super.EsT(value, context);
    }

    @Override
    public Object pjD(Object value, vFt context) {
        return super.gDu(value, context);
    }

    @Override
    public void load(Object project, String path) {
        ((DGJ) project).DkT(new String[] {path}, this);
    }

    @Override
    public void DkT(fMw converted, yef completion) {
        try {
            if (callback.delivered(converted, completion)) callback.returned();
        } catch (Throwable error) {
            callback.adapterFailure(error);
        }
        // Return normally so master.cen can perform its own context pop. Never pop it here.
    }

    @Override
    public void DkT(String message) {
        try {
            callback.earlyError(message);
        } catch (Throwable error) {
            callback.adapterFailure(error);
        }
    }
}
