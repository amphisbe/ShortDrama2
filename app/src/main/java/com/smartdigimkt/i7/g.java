package com.smartdigimkt.i7;

import android.content.Context;
import android.os.Handler;
import com.smartdigimkt.a7.e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class g<T extends com.smartdigimkt.a7.e> {
    protected Context d;
    final String a = getClass().getSimpleName();
    ArrayList<T> b = new ArrayList<>();
    private final AtomicBoolean f = new AtomicBoolean(false);
    Runnable g = new a();
    String c = com.smartdigimkt.m6.b.p().f();
    protected final Handler e = com.smartdigimkt.l7.b.a().a(9);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.f.set(false);
            g.this.a(true);
        }
    }

    public abstract void a(List<T> list);

    public g(Context context) {
        this.d = context.getApplicationContext();
    }

    public synchronized void a(T t, boolean z) {
        Handler handler;
        try {
            if (com.smartdigimkt.m6.b.p().E()) {
                boolean z2 = true;
                if (z) {
                    this.b.add(t);
                    a(true);
                } else {
                    com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                    if (!this.f.compareAndSet(false, true)) {
                        z2 = false;
                        this.b.add(t);
                        a(z2);
                    } else {
                        if (aVarB.D0() > 0 && (handler = this.e) != null) {
                            handler.removeCallbacks(this.g);
                            this.e.postDelayed(this.g, aVarB.D0());
                            z2 = false;
                        }
                        this.b.add(t);
                        a(z2);
                    }
                }
            } else {
                this.b.add(t);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z) {
        Handler handler;
        try {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.b);
                if (arrayList.size() > 0) {
                    a(arrayList);
                }
                this.b.clear();
            } else {
                com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                ArrayList arrayList2 = new ArrayList();
                if (this.b.size() >= aVarB.E0()) {
                    for (int iE0 = aVarB.E0() - 1; iE0 >= 0; iE0--) {
                        arrayList2.add(this.b.get(iE0));
                        this.b.remove(iE0);
                    }
                    if (arrayList2.size() > 0) {
                        a(arrayList2);
                    }
                }
            }
            if (this.b.isEmpty() && (handler = this.e) != null) {
                handler.removeCallbacks(this.g);
                this.f.set(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
