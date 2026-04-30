package p034Il;

import io.adjoe.core.net.e0;
import io.adjoe.sdk.internal.iIi1;
import java.lang.Thread;
import kotlin.jvm.internal.Intrinsics;
import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class l1IIi1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f21966IL1Iii;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t, Throwable th) {
        String name;
        ThreadGroup threadGroup;
        Intrinsics.checkNotNullParameter("uncaught-exception", "category");
        iIi1 iii1 = new iIi1("uncaught-exception", null);
        StringBuilder sbIL1Iii = L111.IL1Iii("Uncaught exception in thread ");
        sbIL1Iii.append(t.getName());
        iIi1 iii1Ilil = iii1.ILil(sbIL1Iii.toString()).m10882IL("ThreadID", t.getId()).Ilil("ThreadName", t.getName());
        Intrinsics.checkNotNullParameter(t, "t");
        try {
            threadGroup = t.getThreadGroup();
        } catch (Exception unused) {
        }
        if (threadGroup != null) {
            name = threadGroup.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = "";
        }
        iIi1 iii1Ilil2 = iii1Ilil.Ilil("ThreadGroup", name).I1I("ThreadPriority", t.getPriority()).Ilil("ThreadState", t.getState().name());
        e0 e0Var = e0.a;
        iii1Ilil2.IL1Iii().m10884iILLL1(th).m10883IiL();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f21966IL1Iii;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t, th);
        }
    }

    public l1IIi1(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f21966IL1Iii = uncaughtExceptionHandler;
    }

    public static void IL1Iii() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (!(defaultUncaughtExceptionHandler instanceof l1IIi1)) {
            Thread.setDefaultUncaughtExceptionHandler(new l1IIi1(defaultUncaughtExceptionHandler));
        }
    }
}
