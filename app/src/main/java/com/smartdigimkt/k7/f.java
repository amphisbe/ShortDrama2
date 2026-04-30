package com.smartdigimkt.k7;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class f {
    private static String l = "f";
    private int a;
    final int b;
    private final ArrayList<View> c;
    private long d;
    final ViewTreeObserver.OnPreDrawListener e;
    private final Map<View, b> f;
    private final c g;
    private e h;
    private final d i;
    private final Handler j;
    private boolean k;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            f.this.c();
            return true;
        }
    }

    public static class b {
        int a;
        int b;
        long c;
        View d;
        Integer e;
    }

    public static class c {
        private static String c = "f$c";
        private final Rect a;
        private int b;

        public c() {
            this.a = new Rect();
            this.b = 1;
        }

        public boolean a(long j, int i) {
            return SystemClock.uptimeMillis() - j >= ((long) i);
        }

        public boolean a(View view, View view2, int i, Integer num) {
            if (view2 != null && view != null) {
                try {
                    if (view.getParent() != null && view2.getWindowVisibility() == 0) {
                        if ((this.b == 1 && !view2.hasWindowFocus()) || !view2.getGlobalVisibleRect(this.a)) {
                            return false;
                        }
                        long jHeight = ((long) this.a.height()) * ((long) this.a.width());
                        long height = ((long) view2.getHeight()) * ((long) view2.getWidth());
                        if (height <= 0) {
                            return false;
                        }
                        if ((num == null || num.intValue() <= 0 || jHeight >= num.intValue()) && jHeight * 100 >= ((long) i) * height) {
                            return view2.isShown();
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                    th.printStackTrace();
                }
            }
            return false;
        }

        public c(int i) {
            this.a = new Rect();
            this.b = i;
        }

        public static int a(View view) {
            try {
                view.getGlobalVisibleRect(new Rect());
                return (int) ((((((long) r0.height()) * ((long) r0.width())) * 1.0d) / (((long) view.getHeight()) * ((long) view.getWidth()))) * 100.0d);
            } catch (Throwable unused) {
                return 100;
            }
        }
    }

    public class d implements Runnable {
        private final ArrayList<View> Y = new ArrayList<>();
        private final ArrayList<View> X = new ArrayList<>();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Map.Entry entry : f.this.f.entrySet()) {
                View view = (View) entry.getKey();
                int i = ((b) entry.getValue()).a;
                int i2 = ((b) entry.getValue()).b;
                Integer num = ((b) entry.getValue()).e;
                View view2 = ((b) entry.getValue()).d;
                if (f.this.g.a(view2, view, i, num)) {
                    this.X.add(view);
                    try {
                        view.getViewTreeObserver().removeOnPreDrawListener(f.this.e);
                    } catch (Throwable unused) {
                    }
                } else if (!f.this.g.a(view2, view, i2, null)) {
                    this.Y.add(view);
                }
            }
            if (f.this.h != null) {
                f.this.h.a(this.X, this.Y);
            }
            this.X.clear();
            this.Y.clear();
            f.this.k = false;
        }
    }

    public interface e {
        void a(List<View> list, List<View> list2);
    }

    public f(Context context, int i) {
        this(context, new WeakHashMap(10), new c(i), new Handler(Looper.getMainLooper()));
    }

    public void b() {
        a();
        this.h = null;
    }

    public void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.j.postDelayed(this.i, this.a);
    }

    private boolean a(Context context, View view) {
        View viewA = com.smartdigimkt.k7.e.a(context, view);
        return viewA != null && viewA.getViewTreeObserver().isAlive();
    }

    public f(Context context, int i, int i2) {
        this(context, new WeakHashMap(10), new c(i2), new Handler(Looper.getMainLooper()));
        this.a = i;
    }

    public void a(e eVar) {
        this.h = eVar;
    }

    public void a(View view, int i, Integer num) {
        a(view, view, i, num);
    }

    public f(Context context, Map<View, b> map, c cVar, Handler handler) {
        this.a = 100;
        this.b = 50;
        this.d = 0L;
        this.f = map;
        this.g = cVar;
        this.j = handler;
        this.i = new d();
        this.c = new ArrayList<>(50);
        this.e = new a();
    }

    public void a(View view, View view2, int i, Integer num) {
        a(view, view2, i, i, num);
    }

    public void a(View view, View view2, int i, int i2, Integer num) {
        try {
            if (a(view2.getContext(), view2)) {
                b bVar = this.f.get(view2);
                if (bVar == null) {
                    bVar = new b();
                    this.f.put(view2, bVar);
                    c();
                }
                int iMin = Math.min(i2, i);
                bVar.d = view;
                bVar.a = i;
                bVar.b = iMin;
                bVar.c = this.d;
                bVar.e = num;
                view2.getViewTreeObserver().addOnPreDrawListener(this.e);
                long j = this.d;
                long j2 = 1 + j;
                this.d = j2;
                if (j2 % 50 == 0) {
                    a(j - 49);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void a(long j) {
        for (Map.Entry<View, b> entry : this.f.entrySet()) {
            if (entry.getValue().c < j) {
                this.c.add(entry.getKey());
            }
        }
        Iterator<View> it = this.c.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        this.c.clear();
    }

    public void a(View view) {
        this.f.remove(view);
    }

    public void a() {
        this.f.clear();
        this.j.removeMessages(0);
        this.k = false;
    }
}
