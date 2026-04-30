package com.tapjoy.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class b2 implements Runnable {
    public boolean a;
    public String b;
    public Context c;
    public final a2 d = new a2(this);
    public final /* synthetic */ t1 e;

    public b2(t1 t1Var) {
        this.e = t1Var;
    }

    public final void a() {
        t1 t1Var = this.e;
        if (t1Var.f == this) {
            t1Var.f = null;
        }
        if (t1Var.d == 3) {
            this.e.a(1);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        this.e.a(3);
        this.c = this.e.a().a;
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (Build.VERSION.SDK_INT >= 33) {
            this.c.registerReceiver(this.d, intentFilter, 4);
        } else {
            this.c.registerReceiver(this.d, intentFilter);
        }
        while (true) {
            try {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                p.b.addObserver(new z1(this, countDownLatch));
                y1 y1VarA = this.e.a();
                t1 t1Var = this.e;
                Context context = y1VarA.a;
                String str = y1VarA.b;
                Hashtable hashtable = y1VarA.c;
                u1 u1Var = t1Var.l;
                int i = u1Var.d;
                if (i > 5) {
                    zA = false;
                } else {
                    u1Var.d = i + 1;
                    zA = super/*com.tapjoy.internal.s1*/.a(context, str, hashtable, null);
                }
                if (!zA) {
                    this.e.c(1, "Failed to connect");
                    return;
                }
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    TapjoyLog.d(e.getMessage());
                }
                if (this.a) {
                    this.e.a(5);
                    this.e.c();
                    return;
                }
                String str2 = this.b;
                if (str2 != null && !str2.isEmpty()) {
                    this.e.a(6);
                    this.e.b(-1, this.b);
                    return;
                }
                this.e.c(3, "Failed to connect");
                t1 t1Var2 = this.e;
                long j = t1Var2.g * 2;
                t1Var2.g = j;
                t1Var2.g = Math.max(j, 1000L);
                t1 t1Var3 = this.e;
                t1Var3.g = Math.min(t1Var3.g, com.thinkup.core.common.om.n.m);
                t1 t1Var4 = this.e;
                t1Var4.a(t1Var4.g);
            } finally {
                this.c.unregisterReceiver(this.d);
                a();
            }
        }
    }
}
