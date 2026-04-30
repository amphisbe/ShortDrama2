package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.Hashtable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class c2 {
    public final ReentrantLock a;
    public final Condition b;
    public final ExecutorService c;
    public volatile int d;
    public TJConnectListener e;
    public b2 f;
    public long g;
    public y1 h;
    public y1 i;
    public String j;
    public boolean k;

    public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        boolean zA;
        this.a.lock();
        this.k = false;
        try {
            if (this.e == null) {
                this.e = tJConnectListener;
            }
            y1 y1Var = new y1((t1) this, context, str, hashtable);
            int iA = y.a(this.d);
            if (iA == 0) {
                this.h = y1Var;
                p.b.addObserver(new w1((t1) this));
                Context context2 = y1Var.a;
                x1 x1Var = new x1((t1) this);
                u1 u1Var = ((t1) this).l;
                int i = u1Var.d;
                if (i > 5) {
                    zA = false;
                } else {
                    u1Var.d = i + 1;
                    zA = super/*com.tapjoy.internal.s1*/.a(context2, str, hashtable, x1Var);
                }
                if (!zA) {
                    return false;
                }
                a(2);
                return true;
            }
            if (iA == 1 || iA == 2) {
                this.i = y1Var;
                return true;
            }
            if (iA == 3) {
                this.i = y1Var;
                this.a.lock();
                try {
                    this.g = 1000L;
                    this.b.signal();
                    this.a.unlock();
                    return true;
                } finally {
                    this.a.unlock();
                }
            }
            if (iA == 4) {
                c();
                return true;
            }
            if (iA != 5) {
                a(1);
                return false;
            }
            String str2 = this.j;
            if (str2 == null || str2.isEmpty()) {
                c();
            } else {
                b(-1, this.j);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ void b() {
        TJConnectListener tJConnectListener = this.e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectSuccess();
            this.e = null;
        }
    }

    public final void c() {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.I1I
            @Override // java.lang.Runnable
            public final void run() {
                this.f15477ill.b();
            }
        });
    }

    public final void c(final int i, final String str) {
        if (this.d == 3 && this.k) {
            return;
        }
        this.k = true;
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                this.f15479ill.a(i, str);
            }
        });
    }

    public c2() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        this.b = reentrantLock.newCondition();
        this.c = Executors.newSingleThreadExecutor();
        this.d = 1;
        this.g = 1000L;
    }

    public final void b(final int i, final String str) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iL丨1.ILil
            @Override // java.lang.Runnable
            public final void run() {
                this.f15482ill.a(str, i);
            }
        });
    }

    public final void a(int i) {
        this.a.lock();
        try {
            this.d = i;
        } finally {
            this.a.unlock();
        }
    }

    public final y1 a() {
        this.a.lock();
        try {
            y1 y1Var = this.i;
            if (y1Var != null) {
                this.h = y1Var;
                this.i = null;
            }
            y1 y1Var2 = this.h;
            this.a.unlock();
            return y1Var2;
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    public final /* synthetic */ void a(int i, String str) {
        TJConnectListener tJConnectListener = this.e;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i, str);
        }
    }

    public final /* synthetic */ void a(String str, int i) {
        if (this.e != null && str != null && !str.isEmpty()) {
            this.e.onConnectSuccess();
            this.e.onConnectWarning(i, str);
        } else {
            TJConnectListener tJConnectListener = this.e;
            if (tJConnectListener != null) {
                tJConnectListener.onConnectSuccess();
            }
        }
    }

    public final void a(long j) {
        this.a.lock();
        try {
            a(4);
            if (this.b.await(j, TimeUnit.MILLISECONDS)) {
                this.g = 1000L;
            }
        } catch (InterruptedException e) {
            TapjoyLog.d(e.getMessage());
        } finally {
            a(3);
            this.a.unlock();
        }
    }
}
