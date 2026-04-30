package com.smartdigimkt.t5;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.k7.f;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.CountDownView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.d;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class a {
    Context b;
    f c;
    com.smartdigimkt.v6.a d;
    c.a e;
    int g;
    ViewGroup h;
    d.a i;
    Handler j;
    protected Thread l;
    protected long m;
    protected long n;
    protected CountDownView o;
    private f.c p;
    private final String a = getClass().getSimpleName();
    protected boolean k = false;
    c.a f = new C0886a();

    /* JADX INFO: renamed from: com.smartdigimkt.t5.a$a, reason: collision with other inner class name */
    public class C0886a implements c.a {
        public C0886a() {
        }

        @Override // com.smartdigimkt.w5.c.a
        public void a(int i, int i2) {
            CountDownView countDownView = a.this.o;
            if (countDownView != null) {
                countDownView.setClickViewAlpha(1.0d);
            }
            if (a.this.c() != null && (a.this.c() instanceof com.smartdigimkt.l5.b)) {
                ((com.smartdigimkt.l5.b) a.this.c()).setClickViewAlpha(1.0d);
            }
            c.a aVar = a.this.e;
            if (aVar != null) {
                aVar.a(i, i2);
            }
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            a aVar = a.this;
            aVar.a(aVar.m);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                a aVar = a.this;
                if (!aVar.k) {
                    return;
                }
                if (aVar.h != null && (aVar.e().getParent() instanceof View) && a.this.p.a((View) a.this.e().getParent(), a.this.e(), 50, 0)) {
                    Handler handler = a.this.j;
                    if (handler != null) {
                        try {
                            handler.sendEmptyMessage(1);
                        } catch (Throwable unused) {
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    } else {
                        try {
                            Thread.sleep(10L);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    a aVar2 = a.this;
                    long j = aVar2.m;
                    if (j >= aVar2.n) {
                        aVar2.i();
                    } else {
                        aVar2.m = j + 200;
                    }
                } else {
                    try {
                        Thread.sleep(1000L);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            }
        }
    }

    public void b() {
    }

    public View c() {
        d.a aVar = this.i;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    public void f() {
    }

    public void i() {
        this.k = false;
        this.l = null;
    }

    public void a(ViewGroup viewGroup) {
        if (i.b(this.c, this.d)) {
            return;
        }
        a(false);
    }

    public void b(long j) {
        View viewC = c();
        if (j > 0) {
            j = Math.min(j, 30L);
        } else if (j < 0) {
            j = Math.max(j, -30L);
        }
        long j2 = j * 1000;
        if (viewC != null) {
            CountDownView countDownView = new CountDownView(this.b);
            this.o = countDownView;
            Context context = this.b;
            countDownView.setCountDownEndDrawable(com.smartdigimkt.j7.c.a(context, h.a(context, "myoffer_base_close_icon", k.d)));
            this.o.setDuration(Math.abs(j2));
            if (Math.abs(j2) > 0) {
                c(Math.abs(j2));
            } else {
                a(0L);
            }
            if (j2 >= 0) {
                this.o.setVisibility(0);
            } else {
                this.o.setVisibility(8);
            }
            a();
        }
    }

    public View d() {
        d.a aVar = this.i;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    public View e() {
        return this.h;
    }

    public a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, c.a aVar2, int i, ViewGroup viewGroup) {
        int iM1;
        this.b = context.getApplicationContext();
        this.c = fVar;
        this.d = aVar;
        this.e = aVar2;
        this.g = i;
        this.h = viewGroup;
        if (fVar != null && fVar.i() != null) {
            iM1 = fVar.i().M1();
        } else {
            iM1 = 1;
        }
        this.p = new f.c(iM1);
        this.j = new b(Looper.getMainLooper());
    }

    public void c(long j) {
        if (this.l != null) {
            return;
        }
        this.m = 0L;
        this.n = j;
        this.k = true;
        Thread thread = new Thread(new c());
        this.l = thread;
        thread.setName("sdm_type_endcard_improve_progress");
        this.l.start();
    }

    public void g() {
        i();
    }

    public void h() {
        if (c() != null) {
            com.smartdigimkt.j7.c.a(c());
        }
    }

    public void a(boolean z) {
        String strValueOf;
        int iU0;
        int iA = i.a(this.d, this.h.getContext());
        g gVar = this.d.t;
        int iV = gVar.V();
        if (iV != 3) {
            iU0 = 0;
            if (iV != 4) {
                strValueOf = iV != 5 ? "" : String.valueOf(gVar.Y0());
            } else {
                strValueOf = String.valueOf(gVar.G0());
            }
        } else {
            strValueOf = String.valueOf(gVar.P0());
            iU0 = gVar.U0();
        }
        com.smartdigimkt.i7.d.a(this.c, this.d, iA, z, gVar.V(), strValueOf, iU0, gVar.V());
    }

    public void a(d.a aVar) {
        this.i = aVar;
    }

    public void a(long j) {
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            countDownView.refresh(j);
            if (this.m >= this.n) {
                this.o.setVisibility(0);
            }
        }
    }

    public void a() {
        View viewC = c();
        if (viewC == null || this.o == null) {
            return;
        }
        ((ViewGroup) viewC.getParent()).addView(this.o, viewC.getLayoutParams());
        h();
    }
}
