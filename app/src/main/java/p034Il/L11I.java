package p034Il;

import android.content.Context;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.I11L;
import java.lang.ref.WeakReference;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p139il1Li.l;

/* JADX INFO: renamed from: I丨l.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static L11I f21959IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static WeakReference f21960ILil;

    public static Unit I1I(Context context, String str, String str2) {
        C3403lIII.IL1Iii iL1Iii = C3403lIII.f30629ILil;
        L1li1 l1li1M10900llL1ii = iL1Iii.IL1Iii(context).m10900llL1ii(str);
        if (l1li1M10900llL1ii == null) {
            l1li1M10900llL1ii = new L1li1();
            l1li1M10900llL1ii.I11li1(str);
        }
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        l1li1M10900llL1ii.I1I(System.currentTimeMillis());
        l1li1M10900llL1ii.Lil(str2);
        iL1Iii.IL1Iii(context).LlLI1(Collections.singleton(l1li1M10900llL1ii));
        return null;
    }

    public static L11I ILil(Context context) {
        if (f21959IL1Iii == null) {
            f21959IL1Iii = new L11I(context.getApplicationContext());
        }
        WeakReference weakReference = f21960ILil;
        if (weakReference == null || weakReference.get() == null || f21960ILil.isEnqueued()) {
            f21960ILil = new WeakReference(context);
        }
        return f21959IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1218IL(final String str, final String str2) {
        final Context context = (Context) f21960ILil.get();
        if (context == null) {
            return;
        }
        l.I1I(new Function0() { // from class: I丨l.I丨iL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return L11I.I1I(context, str2, str);
            }
        });
    }

    public L11I(Context context) {
        f21960ILil = new WeakReference(context);
    }
}
