package p139il1Li;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C3511lIII extends L11I {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Handler f16616L11;

    public C3511lIII() {
        super(0, 1);
        this.f16616L11 = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final void m11102IL(Runnable command, C3511lIII this$0) {
        Intrinsics.checkNotNullParameter(command, "$command");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            command.run();
        } catch (Throwable th) {
            this$0.ILil().invoke(th);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(final Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.f16616L11.post(new Runnable() { // from class: i丨l1Li.丨丨丨1丨
            @Override // java.lang.Runnable
            public final void run() {
                C3511lIII.m11102IL(command, this);
            }
        });
    }
}
