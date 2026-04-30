package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lf {
    public final WeakHashMap a;
    public final ff b;
    public final Handler c;
    public final byte d;
    public final InterfaceC2513z5 e;
    public final int f;
    public final ArrayList g;
    public long h;
    public final AtomicBoolean i;
    public hf j;
    public final Lazy k;
    public final Lazy l;
    public boolean m;

    public final void a(View view, Object obj, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "add view to tracker - minPercent - " + i + "  " + this);
        }
        Cif cif = (Cif) this.a.get(view);
        if (cif == null) {
            cif = new Cif();
            this.a.put(view, cif);
            this.h++;
        }
        cif.a = i;
        long j = this.h;
        cif.b = j;
        cif.c = view;
        cif.d = obj;
        long j2 = this.f;
        if (j % j2 == 0) {
            long j3 = j - j2;
            for (Map.Entry entry : this.a.entrySet()) {
                View view2 = (View) entry.getKey();
                if (((Cif) entry.getValue()).b < j3) {
                    this.g.add(view2);
                }
            }
            for (View view3 : this.g) {
                Intrinsics.checkNotNull(view3);
                a(view3);
            }
            this.g.clear();
        }
        if (this.a.size() == 1) {
            f();
        }
    }

    public abstract int c();

    public abstract void d();

    public lf(ff visibilityChecker, byte b, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(visibilityChecker, "visibilityChecker");
        WeakHashMap weakHashMap = new WeakHashMap(10);
        Handler handler = new Handler(Looper.getMainLooper());
        this.a = weakHashMap;
        this.b = visibilityChecker;
        this.c = handler;
        this.d = b;
        this.e = interfaceC2513z5;
        this.f = 50;
        this.g = new ArrayList(50);
        this.i = new AtomicBoolean(true);
        this.k = LazyKt.lazy(new jf(this));
        this.l = LazyKt.lazy(new kf(this));
    }

    public void b() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "destroy " + this);
        }
        a();
        this.j = null;
        this.i.set(true);
    }

    public void e() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "pause " + this);
        }
        ((gf) this.k.getValue()).run();
        this.c.removeCallbacksAndMessages(null);
        this.m = false;
        this.i.set(true);
    }

    public void f() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "resume " + this);
        }
        this.i.set(false);
        g();
    }

    public final void g() {
        if (this.m || this.i.get()) {
            return;
        }
        this.m = true;
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.c.getValue()).schedule((Runnable) this.l.getValue(), c(), TimeUnit.MILLISECONDS);
    }

    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "removed view from tracker " + this);
        }
        if (((Cif) this.a.remove(view)) != null) {
            this.h--;
            if (this.a.isEmpty()) {
                e();
            }
        }
    }

    public final void a() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("VisibilityTracker", "clear " + this);
        }
        this.a.clear();
        this.c.removeMessages(0);
        this.m = false;
    }
}
