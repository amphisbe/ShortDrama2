package p139il1Li;

import androidx.core.content.res.ILil;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IIiI extends ScheduledThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f16550ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Function1 f16551;

    public /* synthetic */ IIiI(int i, boolean z, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, function1);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        ILil.IL1Iii(this);
    }

    public IIiI(int i, boolean z, Function1 function1) {
        super(i);
        this.f16550ill = z;
        this.f16551 = function1;
    }

    public final Function1 ILil() {
        return this.f16551;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        super.afterExecute(runnable, th);
        if (this.f16550ill) {
            if (th == null && (runnable instanceof Future)) {
                try {
                    if (((Future) runnable).isDone()) {
                        ((Future) runnable).get();
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (CancellationException e) {
                    th = e;
                } catch (ExecutionException e2) {
                    th = e2.getCause();
                }
            }
            if (th != null) {
                this.f16551.invoke(th);
            }
        }
    }
}
