package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.smartdigimkt.g5.i;
import com.smartdigimkt.k7.f;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import com.smartdigimkt.sdk.basead.ui.ClickToReLoadView;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MraidContainerView extends FrameLayout {
    public static final int ENDCARD_INIT = 1;
    public static final int LOAD_RETRY_CLICK = 3;
    public static final int PRE_LOAD = 5;
    public static final int VISIABLE_CLICK = 4;
    public static final int WINDOW_ATTACH_CHECK = 2;
    private static final String x0 = "MraidContainerView";
    protected f e0;
    protected g f0;
    protected com.smartdigimkt.v6.a g0;
    protected com.smartdigimkt.k5.d h0;
    protected com.smartdigimkt.l5.c i0;
    protected ClickToReLoadView j0;
    protected MraidWebView k0;
    protected e l0;
    private boolean m0;
    private boolean n0;
    private boolean o0;
    private boolean p0;
    private f.c q0;
    boolean r0;
    boolean s0;
    boolean t0;
    long u0;
    final long v0;
    boolean w0;

    public class a extends com.smartdigimkt.g5.e {
        @Override // com.smartdigimkt.s4.b
        public void close() {
        }

        public a() {
        }

        @Override // com.smartdigimkt.g5.e
        public void a() {
            e eVar = MraidContainerView.this.l0;
            if (eVar != null) {
                eVar.b();
            }
        }

        @Override // com.smartdigimkt.s4.b
        public void open(String str) {
            MraidContainerView mraidContainerView = MraidContainerView.this;
            if (mraidContainerView.l0 == null || !mraidContainerView.a(str)) {
                return;
            }
            MraidContainerView.this.l0.open(str);
            MraidContainerView.this.u0 = 0L;
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewTreeObserver X;

        public b(ViewTreeObserver viewTreeObserver) {
            this.X = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                MraidContainerView mraidContainerView = MraidContainerView.this;
                if (!mraidContainerView.w0) {
                    mraidContainerView.w0 = true;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mraidContainerView.k0.getLayoutParams();
                    layoutParams.width = h.a(com.smartdigimkt.m6.b.p().k(), MraidContainerView.this.e0.Q());
                    layoutParams.height = h.a(com.smartdigimkt.m6.b.p().k(), MraidContainerView.this.e0.J());
                    int width = (MraidContainerView.this.getWidth() - MraidContainerView.this.getPaddingLeft()) - MraidContainerView.this.getPaddingRight();
                    int height = (MraidContainerView.this.getHeight() - MraidContainerView.this.getPaddingBottom()) - MraidContainerView.this.getPaddingTop();
                    float fQ = MraidContainerView.this.e0.Q() / (MraidContainerView.this.e0.J() * 1.0f);
                    layoutParams.width = Math.min(width, layoutParams.width);
                    int iMin = Math.min(height, layoutParams.height);
                    layoutParams.height = iMin;
                    float f = layoutParams.width;
                    float f2 = iMin;
                    float f3 = f / (1.0f * f2);
                    if (f3 > fQ) {
                        layoutParams.width = (int) (f2 * fQ);
                    } else if (f3 < fQ) {
                        layoutParams.height = (int) (f / fQ);
                    }
                    layoutParams.gravity = 17;
                    MraidContainerView.this.k0.setLayoutParams(layoutParams);
                }
                this.X.removeGlobalOnLayoutListener(this);
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String X;
        final /* synthetic */ String Y;
        final /* synthetic */ int Z;

        public class a implements i.b {
            public a() {
            }

            @Override // com.smartdigimkt.g5.i.b
            public void a(com.smartdigimkt.v3.h hVar) {
                MraidContainerView.this.o0 = false;
                String unused = MraidContainerView.x0;
                hVar.c();
                MraidContainerView.this.g();
                MraidContainerView.this.f();
            }

            @Override // com.smartdigimkt.g5.i.b
            public void onPageFinished(WebView webView, String str) {
                String unused = MraidContainerView.x0;
                MraidContainerView.this.o0 = false;
                MraidContainerView.this.c();
                MraidContainerView.this.f();
            }
        }

        public c(String str, String str2, int i) {
            this.X = str;
            this.Y = str2;
            this.Z = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MraidContainerView.this.k0 = new MraidWebView(com.smartdigimkt.m6.b.p().k());
                MraidContainerView mraidContainerView = MraidContainerView.this;
                if (mraidContainerView.t0) {
                    mraidContainerView.d();
                }
                String str = this.X;
                String str2 = this.Y;
                MraidWebView mraidWebView = MraidContainerView.this.k0;
                a aVar = new a();
                MraidContainerView mraidContainerView2 = MraidContainerView.this;
                i.a(str, str2, mraidWebView, aVar, mraidContainerView2.e0, mraidContainerView2.g0, this.Z, mraidContainerView2.t0);
            } catch (Throwable th) {
                MraidContainerView.this.o0 = false;
                String unused = MraidContainerView.x0;
                th.getMessage();
                MraidContainerView.this.f();
                e eVar = MraidContainerView.this.l0;
                if (eVar != null) {
                    eVar.a(th.getMessage());
                }
            }
        }
    }

    public class d implements ClickToReLoadView.b {
        public d() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.ClickToReLoadView.b
        public void a() {
            MraidContainerView.this.loadMraidWebView(3);
        }
    }

    public interface e {
        void a();

        void a(String str);

        void b();

        void open(String str);
    }

    public MraidContainerView(@NonNull Context context) {
        super(context);
        this.v0 = 5000L;
    }

    private void b() {
        if (this.e0.Q() <= 0 || this.e0.J() <= 0) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new b(viewTreeObserver));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        MraidWebView mraidWebViewF = com.smartdigimkt.r3.d.f(com.smartdigimkt.r3.d.a(this.g0, this.e0));
        this.k0 = mraidWebViewF;
        if (mraidWebViewF != null) {
            e();
            this.p0 = true;
            if (this.n0) {
                this.k0.setNeedRegisterVolumeChangeReceiver(true);
            }
            this.k0.prepare(getContext(), new a());
            d();
            b();
            this.r0 = true;
            i();
            e eVar = this.l0;
            if (eVar != null) {
                eVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.k0.getParent() == null) {
            this.k0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            addView(this.k0);
        }
    }

    private void e() {
        ClickToReLoadView clickToReLoadView = this.j0;
        if (clickToReLoadView != null) {
            removeView(clickToReLoadView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.smartdigimkt.l5.c cVar = this.i0;
        if (cVar != null) {
            cVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.j0 == null) {
            ClickToReLoadView clickToReLoadView = new ClickToReLoadView(getContext());
            this.j0 = clickToReLoadView;
            clickToReLoadView.setListener(new d());
        }
        addView(this.j0, new FrameLayout.LayoutParams(-1, -1));
    }

    private void h() {
        com.smartdigimkt.l5.c cVar = this.i0;
        if (cVar != null) {
            cVar.c();
        }
    }

    private void i() {
        if (!this.s0 && this.m0 && this.r0) {
            this.s0 = true;
            com.smartdigimkt.k5.d dVar = this.h0;
            if (dVar == null || !dVar.b()) {
                return;
            }
            this.h0.a(201, this.k0);
        }
    }

    public void fireAudioVolumeChange(boolean z) {
        try {
            if (!this.p0 || this.k0 == null) {
                return;
            }
            if (z) {
                com.smartdigimkt.s4.a.a().a(this.k0, 0.0d);
            } else {
                com.smartdigimkt.s4.a.a().a(this.k0, 1.0d);
            }
        } catch (Exception unused) {
        }
    }

    public void fireMraidIsViewable(boolean z) {
        MraidWebView mraidWebView;
        try {
            if (!this.p0 || (mraidWebView = this.k0) == null) {
                return;
            }
            if (z) {
                com.smartdigimkt.g5.c.a(mraidWebView, true);
            } else {
                com.smartdigimkt.g5.c.a(mraidWebView, false);
            }
        } catch (Throwable unused) {
        }
    }

    public void init() {
        if (com.smartdigimkt.r3.d.b(this.g0, this.e0)) {
            c();
            return;
        }
        com.smartdigimkt.l5.c cVar = new com.smartdigimkt.l5.c(this);
        this.i0 = cVar;
        cVar.a(30);
    }

    public void release() {
        MraidWebView mraidWebView;
        try {
            if (this.p0 && (mraidWebView = this.k0) != null) {
                com.smartdigimkt.j7.c.a(mraidWebView);
                this.k0.release();
                com.smartdigimkt.d7.d.c().b(this.g0, this.e0);
            }
            com.smartdigimkt.j7.c.a(this);
        } catch (Throwable unused) {
        }
    }

    public void setNeedRegisterVolumeChangeReceiver(boolean z) {
        this.n0 = z;
    }

    public MraidContainerView(@NonNull Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, com.smartdigimkt.k5.d dVar, e eVar) {
        super(context);
        this.v0 = 5000L;
        this.e0 = fVar;
        this.f0 = aVar.t;
        this.g0 = aVar;
        this.h0 = dVar;
        this.l0 = eVar;
        setBackgroundDrawable(new com.smartdigimkt.s5.a());
        this.t0 = false;
        g gVar = this.f0;
        if (gVar != null) {
            this.t0 = gVar.y0() == 1;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.u0 = System.currentTimeMillis();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void loadMraidWebView(int i) {
        e();
        if (!this.o0 && !this.p0) {
            if (this.t0 && !this.m0) {
                return;
            }
            this.o0 = true;
            h();
            String strA = i.a(this.g0, this.e0);
            if (TextUtils.isEmpty(strA)) {
                this.o0 = false;
                f();
            } else {
                com.smartdigimkt.l7.b.a().e(new c(com.smartdigimkt.r3.d.a(this.g0, this.e0), strA, i));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m0 = true;
        i();
        a(2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m0 = false;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (this.m0) {
            a(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean a(java.lang.String r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L29
            long r2 = r8.u0     // Catch: java.lang.Throwable -> L29
            long r0 = r0 - r2
            r2 = 5000(0x1388, double:2.4703E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 <= 0) goto L3d
            com.smartdigimkt.w6.f r0 = r8.e0     // Catch: java.lang.Throwable -> L29
            com.smartdigimkt.w6.g r0 = r0.i()     // Catch: java.lang.Throwable -> L29
            boolean r0 = r0.R1()     // Catch: java.lang.Throwable -> L29
            r2 = r0 ^ 1
            if (r0 != 0) goto L3a
            com.smartdigimkt.k7.f$c r0 = r8.q0     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L2c
            com.smartdigimkt.k7.f$c r0 = new com.smartdigimkt.k7.f$c     // Catch: java.lang.Throwable -> L29
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L29
            r8.q0 = r0     // Catch: java.lang.Throwable -> L29
            goto L2c
        L29:
            r0 = move-exception
            r9 = r0
            goto L6e
        L2c:
            com.smartdigimkt.k7.f$c r0 = r8.q0     // Catch: java.lang.Throwable -> L29
            r3 = 20
            boolean r0 = com.smartdigimkt.j7.c.a(r8, r0, r3)     // Catch: java.lang.Throwable -> L29
            if (r0 != 0) goto L3a
            r1 = 0
            r0 = 2
            r7 = r0
            goto L3e
        L3a:
            r7 = r1
            r1 = r2
            goto L3e
        L3d:
            r7 = r1
        L3e:
            if (r1 != 0) goto L6c
            java.lang.String r0 = ""
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            com.smartdigimkt.w6.f r4 = r8.e0     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto L64
            boolean r5 = r4 instanceof com.smartdigimkt.w6.d     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L64
            com.smartdigimkt.w6.d r4 = (com.smartdigimkt.w6.d) r4     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r4.I0()     // Catch: java.lang.Throwable -> L29
            com.smartdigimkt.w6.f r2 = r8.e0     // Catch: java.lang.Throwable -> L29
            com.smartdigimkt.w6.d r2 = (com.smartdigimkt.w6.d) r2     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = r2.m()     // Catch: java.lang.Throwable -> L29
            com.smartdigimkt.w6.f r3 = r8.e0     // Catch: java.lang.Throwable -> L29
            com.smartdigimkt.w6.d r3 = (com.smartdigimkt.w6.d) r3     // Catch: java.lang.Throwable -> L29
            java.lang.String r3 = r3.L()     // Catch: java.lang.Throwable -> L29
        L64:
            r5 = r0
            r4 = r2
            com.smartdigimkt.v6.a r2 = r8.g0     // Catch: java.lang.Throwable -> L29
            r6 = r9
            com.smartdigimkt.i7.d.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L29
        L6c:
            monitor-exit(r8)
            return r1
        L6e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L29
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.basead.ui.MraidContainerView.a(java.lang.String):boolean");
    }

    private void a(int i) {
        if (com.smartdigimkt.r3.d.b(this.g0, this.e0)) {
            return;
        }
        loadMraidWebView(i);
    }
}
