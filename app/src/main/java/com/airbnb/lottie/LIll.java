package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import iIi1.iILLL1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.airbnb.lottie.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LIll {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static Executor f24557Ilil = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Handler f24558I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f24559IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f24560ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile iILLl f3558IL;

    /* JADX INFO: renamed from: com.airbnb.lottie.LI丨丨l丨l$IL1Iii */
    public class IL1Iii extends FutureTask {
        public IL1Iii(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    LIll.this.m3639il((iILLl) get());
                } catch (InterruptedException | ExecutionException e) {
                    LIll.this.m3639il(new iILLl(e));
                }
            }
        }
    }

    public LIll(Callable callable) {
        this(callable, false);
    }

    public synchronized LIll I1I(llI lli2) {
        try {
            iILLl iilll = this.f3558IL;
            if (iilll != null && iilll.IL1Iii() != null) {
                lli2.onResult(iilll.IL1Iii());
            }
            this.f24560ILil.add(lli2);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized void Ilil(Throwable th) {
        ArrayList arrayList = new ArrayList(this.f24560ILil);
        if (arrayList.isEmpty()) {
            iILLL1.m10138IL("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((llI) it.next()).onResult(th);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized LIll m3634IL(llI lli2) {
        try {
            iILLl iilll = this.f3558IL;
            if (iilll != null && iilll.ILil() != null) {
                lli2.onResult(iilll.ILil());
            }
            this.f24559IL1Iii.add(lli2);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized LIll m3635IiL(llI lli2) {
        this.f24560ILil.remove(lli2);
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized LIll m3636L11I(llI lli2) {
        this.f24559IL1Iii.remove(lli2);
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final synchronized void m3637iILLL1(Object obj) {
        Iterator it = new ArrayList(this.f24559IL1Iii).iterator();
        while (it.hasNext()) {
            ((llI) it.next()).onResult(obj);
        }
    }

    public LIll(Callable callable, boolean z) {
        this.f24559IL1Iii = new LinkedHashSet(1);
        this.f24560ILil = new LinkedHashSet(1);
        this.f24558I1I = new Handler(Looper.getMainLooper());
        this.f3558IL = null;
        if (!z) {
            f24557Ilil.execute(new IL1Iii(callable));
            return;
        }
        try {
            m3639il((iILLl) callable.call());
        } catch (Throwable th) {
            m3639il(new iILLl(th));
        }
    }

    public static /* synthetic */ void IL1Iii(LIll lIll) {
        iILLl iilll = lIll.f3558IL;
        if (iilll == null) {
            return;
        }
        if (iilll.ILil() != null) {
            lIll.m3637iILLL1(iilll.ILil());
        } else {
            lIll.Ilil(iilll.IL1Iii());
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m3638lLi1LL() {
        this.f24558I1I.post(new Runnable() { // from class: com.airbnb.lottie.I丨Ii
            @Override // java.lang.Runnable
            public final void run() {
                LIll.IL1Iii(this.f3555ill);
            }
        });
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m3639il(iILLl iilll) {
        if (this.f3558IL != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f3558IL = iilll;
        m3638lLi1LL();
    }
}
