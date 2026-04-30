package liIi;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: liIi.LI丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LIl {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static WeakReference f17062IL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Executor f31232I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f31233IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public iIilII1 f31234ILil;

    public synchronized ili11 I1I() {
        return ili11.IL1Iii(this.f31234ILil.m13131lLi1LL());
    }

    public synchronized boolean IL1Iii(ili11 ili11Var) {
        return this.f31234ILil.ILil(ili11Var.Ilil());
    }

    public synchronized boolean Ilil(ili11 ili11Var) {
        return this.f31234ILil.m13130iILLL1(ili11Var.Ilil());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final synchronized void m13102IL() {
        this.f31234ILil = iIilII1.m13127IL(this.f31233IL1Iii, "topic_operation_queue", ",", this.f31232I1I);
    }

    public static synchronized LIl ILil(Context context, Executor executor) {
        LIl lIl;
        try {
            WeakReference weakReference = f17062IL;
            lIl = weakReference != null ? (LIl) weakReference.get() : null;
            if (lIl == null) {
                lIl = new LIl(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                lIl.m13102IL();
                f17062IL = new WeakReference(lIl);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lIl;
    }

    public LIl(SharedPreferences sharedPreferences, Executor executor) {
        this.f31232I1I = executor;
        this.f31233IL1Iii = sharedPreferences;
    }
}
