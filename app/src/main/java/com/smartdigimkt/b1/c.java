package com.smartdigimkt.b1;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.expressad.atsignalcommon.bridge.CommonJSBridgeImpUtils;
import com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.smartdigimkt.expressad.mbbanner.view.ATBannerWebView;
import com.smartdigimkt.expressad.out.TemplateBannerView;
import com.smartdigimkt.expressad.widget.ATAdChoice;
import com.smartdigimkt.f1.q;
import com.smartdigimkt.v0.a0;
import com.smartdigimkt.v0.p;
import com.smartdigimkt.v0.u;
import com.smartdigimkt.v0.v;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class c {
    private static final String F = "BannerShowManager";
    private float A;
    com.smartdigimkt.f1.i D;
    private com.smartdigimkt.a1.c a;
    private boolean b;
    private com.smartdigimkt.x.d c;
    private final TemplateBannerView d;
    private ImageView e;
    private ATBannerWebView f;
    private ImageView g;
    private ImageView h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private final String p;
    private final String q;
    com.smartdigimkt.o.a r;
    private List<com.smartdigimkt.x.d> s;
    private int u;
    private com.smartdigimkt.y0.c w;
    private float z;
    private int t = 1;
    private final long v = 15000;
    private final Handler x = new d(Looper.getMainLooper());
    private final com.smartdigimkt.s0.a y = new e();
    private final View.OnClickListener B = new f();
    private com.smartdigimkt.a1.a C = new g();
    private com.smartdigimkt.k.b E = new b();

    public class a implements q.e {
        @Override // com.smartdigimkt.f1.q.c
        public void a(int i) {
        }

        @Override // com.smartdigimkt.f1.q.c
        public void b(com.smartdigimkt.f1.k kVar) {
        }

        @Override // com.smartdigimkt.f1.q.c
        public void c(com.smartdigimkt.f1.k kVar) {
        }

        @Override // com.smartdigimkt.f1.q.c
        public void d(com.smartdigimkt.f1.k kVar) {
        }

        public a() {
        }

        @Override // com.smartdigimkt.f1.q.c
        public void a(com.smartdigimkt.f1.k kVar) {
        }

        @Override // com.smartdigimkt.f1.q.c
        public boolean c() {
            return false;
        }

        @Override // com.smartdigimkt.f1.q.c
        public void onFinishRedirection(com.smartdigimkt.f1.k kVar, String str) {
            if (kVar == null) {
                return;
            }
            u.a(kVar, c.this.d);
        }

        @Override // com.smartdigimkt.f1.q.e
        public void onLeaveApp() {
            if (c.this.a != null) {
                c.this.a.onLeaveApp();
            }
        }

        @Override // com.smartdigimkt.f1.q.c
        public void onRedirectionFailed(com.smartdigimkt.f1.k kVar, String str) {
            if (kVar == null) {
                return;
            }
            u.a(kVar, c.this.d);
        }

        @Override // com.smartdigimkt.f1.q.c
        public void a(com.smartdigimkt.x.d dVar, String str) {
            u.b(dVar, c.this.d);
        }
    }

    public class b extends com.smartdigimkt.k.b {
        public b() {
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onPageFinished(WebView webView, String str) {
            c.this.k = true;
            com.smartdigimkt.y0.a.b(webView);
            c.this.m = true;
            if (c.this.c == null || c.this.c.I2()) {
                return;
            }
            c.this.l();
            c.this.a("", 1);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            c.this.a(str);
            c.this.a(str, 2);
        }

        @Override // com.smartdigimkt.k.b, com.smartdigimkt.u4.c
        public void onRenderProcessGone(WebView webView) {
            c.this.g();
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.b1.c$c, reason: collision with other inner class name */
    public class C0710c implements com.smartdigimkt.z.a {
        @Override // com.smartdigimkt.z.a
        public void a() {
            String string;
            c.this.d.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            com.smartdigimkt.n.h.a().a((WebView) c.this.f, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        public C0710c() {
        }

        @Override // com.smartdigimkt.z.a
        public void close() {
            String string;
            c.this.d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            com.smartdigimkt.n.h.a().a((WebView) c.this.f, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.smartdigimkt.z.a
        public void a(String str) {
            String string;
            c.this.d.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            com.smartdigimkt.n.h.a().a((WebView) c.this.f, BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
        }
    }

    public class e extends com.smartdigimkt.s0.a {
        @Override // com.smartdigimkt.s0.a
        public void a(boolean z) {
        }

        @Override // com.smartdigimkt.s0.a
        public void c() {
        }

        public e() {
        }

        @Override // com.smartdigimkt.s0.a
        public void f() {
            c.this.a(com.smartdigimkt.x0.a.n);
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (c.this.o) {
                c.this.b();
            }
        }
    }

    public class g implements com.smartdigimkt.a1.a {
        @Override // com.smartdigimkt.a1.a
        public void a(com.smartdigimkt.x.d dVar) {
            c.this.a(dVar, false, "");
        }

        @Override // com.smartdigimkt.a1.a
        public void readyStatus(int i) {
            if (i != 1) {
                c.this.g();
            } else {
                c.this.l();
                c.this.a("", 1);
            }
        }

        @Override // com.smartdigimkt.a1.a
        public void toggleCloseBtn(int i) {
            if (i == 2) {
                c.this.e();
            } else {
                c.this.j();
            }
        }

        public g() {
        }

        @Override // com.smartdigimkt.a1.a
        public void a(boolean z) {
            if (c.this.a != null) {
                c.this.n = z;
                if (z) {
                    c.this.a.showFullScreen();
                } else {
                    c.this.a.closeFullScreen();
                }
            }
        }

        @Override // com.smartdigimkt.a1.a
        public void close() {
            c.this.b();
        }

        @Override // com.smartdigimkt.a1.a
        public void triggerCloseBtn(String str) {
            c.this.b();
        }

        @Override // com.smartdigimkt.a1.a
        public void a(boolean z, String str) {
            try {
                if (c.this.a != null) {
                    if (TextUtils.isEmpty(str)) {
                        c.this.a.onClick(c.this.c);
                        c.this.a.onLeaveApp();
                    } else {
                        com.smartdigimkt.x.d dVarB = com.smartdigimkt.x.d.b(com.smartdigimkt.x.d.b(c.this.c));
                        dVarB.H(str);
                        c.this.a(dVarB, z, str);
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (c.this.f != null) {
                    String str = c.this.t == 2 ? TJAdUnitConstants.String.FALSE : "true";
                    c.this.f.evaluateJavascript("(function() {\n    var videos = document.getElementsByTagName('video');\n    for (var i = 0; i < videos.length; i++) {\n    videos[i].muted = " + str + ";\n    }\n    var audios = document.getElementsByTagName('audio');\n    for (var i = 0; i < audios.length; i++) {\n    audios[i].muted = " + str + ";\n    }\n    })()", null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class i implements View.OnTouchListener {
        public i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            c.this.z = motionEvent.getRawX();
            c.this.A = motionEvent.getRawY();
            float unused = c.this.z;
            float unused2 = c.this.A;
            return false;
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.a(com.smartdigimkt.c1.b.a(CommonJSBridgeImpUtils.buildClickJsonObject(c.this.z, c.this.A), c.this.c), false, "");
        }
    }

    public class k implements com.smartdigimkt.f0.c {
        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            if (c.this.e != null) {
                c.this.e.setImageBitmap(bitmap);
            }
            c.this.k = true;
            c.this.k();
            c.this.j();
            c.this.i();
            if (c.this.o) {
                return;
            }
            c.this.l();
        }

        public k() {
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            c.this.a(com.smartdigimkt.x0.a.j);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
    }

    private synchronized boolean d() {
        boolean zM2;
        zM2 = this.c.M2();
        if (!zM2) {
            this.c.m(true);
        }
        return zM2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        ImageView imageView;
        if (this.b && (imageView = this.g) != null && imageView.getVisibility() == 0) {
            this.g.setVisibility(8);
            this.g.setOnClickListener(null);
            if (this.d == null || this.g.getParent() == null) {
                return;
            }
            this.d.removeView(this.g);
        }
    }

    private void f() {
        if (this.b && this.g == null) {
            ImageView imageView = new ImageView(com.smartdigimkt.m6.b.p().k());
            this.g = imageView;
            imageView.setBackgroundResource(com.smartdigimkt.v0.k.a(com.smartdigimkt.m6.b.p().k(), "sdm_banner_close", com.smartdigimkt.v0.k.d));
            this.g.setVisibility(8);
            this.g.setContentDescription(TJAdUnitConstants.String.CLOSE_BUTTON);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.d == null) {
            a(com.smartdigimkt.x0.a.i);
            return;
        }
        ATBannerWebView aTBannerWebView = this.f;
        if (aTBannerWebView != null && aTBannerWebView.getParent() != null) {
            this.d.removeView(this.f);
        }
        if (this.e == null) {
            ImageView imageView = new ImageView(com.smartdigimkt.m6.b.p().k());
            this.e = imageView;
            imageView.setOnTouchListener(new i());
            this.e.setOnClickListener(new j());
        }
        String strK = this.c.k();
        if (TextUtils.isEmpty(strK)) {
            a(com.smartdigimkt.x0.a.h);
        } else {
            com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(strK, new k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.d == null) {
            return;
        }
        com.smartdigimkt.x.d dVar = this.c;
        if (dVar == null || dVar.E1() == 1) {
            ATAdChoice aTAdChoice = new ATAdChoice(com.smartdigimkt.m6.b.p().k());
            aTAdChoice.setCampaign(this.c);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v.a(com.smartdigimkt.m6.b.p().k(), 6.0f), v.a(com.smartdigimkt.m6.b.p().k(), 6.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            this.d.addView(aTAdChoice, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ImageView imageView;
        if (!this.b || (imageView = this.g) == null) {
            return;
        }
        if (imageView.getVisibility() != 0) {
            this.g.setVisibility(0);
            this.g.setOnClickListener(this.B);
        }
        if (this.g.getParent() != null || this.d == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(v.a(com.smartdigimkt.m6.b.p().k(), 12.0f), v.a(com.smartdigimkt.m6.b.p().k(), 12.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        this.d.addView(this.g, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.e != null) {
            ATBannerWebView aTBannerWebView = this.f;
            if (aTBannerWebView != null) {
                aTBannerWebView.setVisibility(8);
            }
            if (this.e.getVisibility() != 0) {
                this.e.setVisibility(0);
            }
            if (this.d != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(10);
                this.e.setScaleType(ImageView.ScaleType.FIT_XY);
                if (this.e.getParent() == null) {
                    this.d.addView(this.e, layoutParams);
                }
                a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        TemplateBannerView templateBannerView;
        if (this.k && !this.l && this.a != null) {
            this.l = true;
            this.x.removeCallbacks(this.y);
            com.smartdigimkt.x.d dVar = this.c;
            if (dVar != null && !dVar.F2()) {
                this.c.c(true);
                this.a.a(this.s);
            }
        }
        if (this.k && this.i && this.j && this.l && this.c != null && !d()) {
            boolean zA = a();
            if (!zA && (templateBannerView = this.d) != null) {
                templateBannerView.postDelayed(new l(), 1000L);
            }
            if (this.m && zA) {
                int[] iArr = new int[2];
                this.d.getLocationInWindow(iArr);
                com.smartdigimkt.y0.a.a(this.f, iArr[0], iArr[1]);
                com.smartdigimkt.y0.a.a(this.f, iArr[0], iArr[1], this.d.getWidth(), this.d.getHeight());
                this.m = false;
                if (!TextUtils.isEmpty(this.c.k())) {
                    com.smartdigimkt.f0.b.a(com.smartdigimkt.m6.b.p().k()).a(this.c.k());
                }
            }
            this.c.j();
            if (!zA) {
                this.c.m(false);
                return;
            }
            ImageView imageView = this.e;
            if (imageView == null || imageView.getVisibility() != 0) {
                List<com.smartdigimkt.x.d> list = this.s;
                if (list != null && list.size() > 0) {
                    boolean z = false;
                    int i2 = 0;
                    for (int i3 = 0; i3 < this.s.size(); i3++) {
                        if (!this.s.get(i3).I2() && (i3 == 0 || !this.s.get(i3).M2())) {
                            a(this.s.get(i3), com.smartdigimkt.m6.b.p().k(), this.p);
                            this.s.get(i3).m(true);
                            com.smartdigimkt.c0.f.a(this.p, this.s.get(i3), "banner");
                            i2 = i3;
                            z = true;
                        }
                    }
                    if (z) {
                        b(this.s.get(i2), com.smartdigimkt.m6.b.p().k(), this.p);
                        c(this.s.get(i2), com.smartdigimkt.m6.b.p().k(), this.p);
                    }
                }
            } else {
                com.smartdigimkt.x.d dVar2 = this.c;
                if (dVar2 != null) {
                    b(dVar2);
                    this.c.m(true);
                    com.smartdigimkt.c0.f.a(this.p, this.c, "banner");
                }
            }
            this.o = true;
            com.smartdigimkt.a1.c cVar = this.a;
            if (cVar != null) {
                cVar.a(this.c, false);
            }
            this.x.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private boolean m() {
        String strA = a(this.c);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        if (this.d == null) {
            a(com.smartdigimkt.x0.a.l, 2);
            a(com.smartdigimkt.x0.a.i);
            return true;
        }
        if (this.f == null) {
            try {
                ATBannerWebView aTBannerWebView = new ATBannerWebView(com.smartdigimkt.m6.b.p().k());
                this.f = aTBannerWebView;
                aTBannerWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                this.f.setWebViewClient(new com.smartdigimkt.e1.a(this.p, this.s, this.C));
            } catch (Throwable unused) {
                return false;
            }
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (this.f.getVisibility() != 0) {
            this.f.setVisibility(0);
        }
        if (this.f.getParent() == null) {
            this.d.addView(this.f);
            a(this.c.K2());
        }
        if (this.c.K2()) {
            i();
        }
        j();
        com.smartdigimkt.y0.c cVar = new com.smartdigimkt.y0.c(this.d.getContext(), this.q, this.p);
        this.w = cVar;
        cVar.setCampaignList(this.s);
        this.w.a(this.C);
        this.w.setDevCloseBtnStatus(this.u);
        this.f.setWebViewListener(this.E);
        this.f.setObject(this.w);
        if (strA.startsWith("file")) {
            this.f.loadUrl(strA);
        } else {
            this.f.loadDataWithBaseURL(this.c.d0(), strA, "text/html", com.smartdigimkt.b0.a.R1, null);
        }
        ATBannerWebView aTBannerWebView2 = this.f;
        if (aTBannerWebView2 == null) {
            return true;
        }
        aTBannerWebView2.postDelayed(new h(), 1000L);
        return true;
    }

    public void h() {
        if (this.a != null) {
            this.a = null;
        }
        ATBannerWebView aTBannerWebView = this.f;
        if (aTBannerWebView != null) {
            aTBannerWebView.setWebViewListener(null);
        }
        if (this.E != null) {
            this.E = null;
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        TemplateBannerView templateBannerView = this.d;
        if (templateBannerView != null) {
            templateBannerView.removeAllViews();
        }
        ATBannerWebView aTBannerWebView2 = this.f;
        if (aTBannerWebView2 != null) {
            aTBannerWebView2.release();
        }
        com.smartdigimkt.y0.c cVar = this.w;
        if (cVar != null) {
            cVar.release();
        }
        if (this.C != null) {
            this.C = null;
        }
        com.smartdigimkt.z.b.b().d(this.p);
    }

    public c(TemplateBannerView templateBannerView, com.smartdigimkt.a1.c cVar, String str, String str2, boolean z, com.smartdigimkt.n1.c cVar2) {
        this.b = z;
        this.d = templateBannerView;
        this.p = str2;
        this.q = str;
        this.a = new com.smartdigimkt.a1.e(cVar, cVar2);
    }

    public void c(boolean z) {
        this.b = z;
    }

    private void c(com.smartdigimkt.x.d dVar, Context context, String str) {
        if (dVar != null) {
            try {
                List<String> listH1 = dVar.H1();
                if (listH1 == null || listH1.size() <= 0) {
                    return;
                }
                Iterator<String> it = listH1.iterator();
                while (it.hasNext()) {
                    com.smartdigimkt.x.d dVar2 = dVar;
                    Context context2 = context;
                    String str2 = str;
                    com.smartdigimkt.o.a.a(context2, dVar2, str2, it.next(), false, true);
                    context = context2;
                    dVar = dVar2;
                    str = str2;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public void b(com.smartdigimkt.x.e eVar) {
        com.smartdigimkt.x.d dVarA = a(eVar);
        this.c = dVarA;
        if (dVarA == null) {
            a(com.smartdigimkt.x0.a.h);
            return;
        }
        this.x.removeCallbacks(this.y);
        f();
        this.k = false;
        this.l = false;
        this.o = false;
        if (TextUtils.isEmpty(this.c.c0())) {
            TextUtils.isEmpty(this.c.d0());
        }
        this.x.postDelayed(this.y, 15000L);
        if (m()) {
            return;
        }
        if (!TextUtils.isEmpty(this.c.c0()) || !TextUtils.isEmpty(this.c.d0())) {
            a(com.smartdigimkt.x0.a.m, 2);
        }
        g();
    }

    public void d(boolean z) {
        this.j = z;
        l();
    }

    public void a(com.smartdigimkt.f1.i iVar) {
        this.D = iVar;
    }

    public void a(boolean z, int i2) {
        this.u = i2;
        if (i2 != 0) {
            this.b = z;
            return;
        }
        com.smartdigimkt.n1.c cVarE = com.smartdigimkt.n1.b.b().e(com.smartdigimkt.u.a.f().a(), this.p);
        if (cVarE != null) {
            this.b = cVarE.f() == 1;
        }
    }

    public int c() {
        return this.t;
    }

    private com.smartdigimkt.x.d a(com.smartdigimkt.x.e eVar) {
        if (eVar == null) {
            return null;
        }
        ArrayList<com.smartdigimkt.x.d> arrayListF = eVar.f();
        this.s = arrayListF;
        if (arrayListF == null || arrayListF.size() <= 0) {
            return null;
        }
        return this.s.get(0);
    }

    private String a(com.smartdigimkt.x.d dVar) {
        if (dVar == null) {
            return "";
        }
        String strA = com.smartdigimkt.c3.j.b().a(dVar.d0());
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strC0 = dVar.c0();
        if (dVar.C2()) {
            try {
                File file = new File(strC0);
                if (!file.exists()) {
                    return "";
                }
                return p.e(file);
            } catch (Exception unused) {
                File file2 = new File(strC0);
                if (!file2.exists() || !file2.isFile() || !file2.canRead()) {
                    return strC0;
                }
                return "file:////" + strC0;
            }
        }
        File file3 = new File(strC0);
        if (!file3.exists() || !file3.isFile() || !file3.canRead()) {
            return strC0;
        }
        return "file:////" + strC0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        com.smartdigimkt.a1.c cVar = this.a;
        if (cVar != null) {
            cVar.onCloseBanner();
        }
    }

    public void b(boolean z) {
        this.i = z;
        l();
    }

    private void b(com.smartdigimkt.x.d dVar) {
        if (dVar != null) {
            a(dVar, com.smartdigimkt.m6.b.p().k(), this.p);
            b(dVar, com.smartdigimkt.m6.b.p().k(), this.p);
            c(dVar, com.smartdigimkt.m6.b.p().k(), this.p);
        }
    }

    private void b(com.smartdigimkt.x.d dVar, Context context, String str) {
        if (dVar != null) {
            try {
                if (TextUtils.isEmpty(dVar.y1())) {
                    return;
                }
                com.smartdigimkt.o.a.a(context, dVar, str, dVar.y1(), false, true, com.smartdigimkt.q.a.q);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.c == null || d()) {
            return;
        }
        this.x.removeCallbacks(this.y);
        com.smartdigimkt.a1.c cVar = this.a;
        if (cVar != null) {
            cVar.onShowFailed(str);
        }
    }

    private boolean a() {
        if (this.d == null) {
            return false;
        }
        com.smartdigimkt.x.d dVar = this.c;
        return (a0.a(this.d, dVar != null ? dVar.N0() : 0) || this.n) ? false : true;
    }

    private void a(com.smartdigimkt.x.d dVar, Context context, String str) {
        if (!TextUtils.isEmpty(dVar.P0())) {
            com.smartdigimkt.o.a.a(context, dVar, str, dVar.P0(), false, true, com.smartdigimkt.q.a.p);
        }
        if (TextUtils.isEmpty(str) || dVar.p1() == null || dVar.p1().l() == null) {
            return;
        }
        com.smartdigimkt.o.a.a(context, dVar, str, dVar.p1().l(), false, false);
    }

    public void a(com.smartdigimkt.x.d dVar, boolean z, String str) {
        if (this.o) {
            if (this.r == null) {
                this.r = new com.smartdigimkt.o.a(com.smartdigimkt.m6.b.p().k(), this.p);
            }
            this.r.a(new a());
            dVar.G(this.p);
            this.r.a(dVar);
            if (!this.c.N2()) {
                this.c.n(true);
            }
            com.smartdigimkt.a1.c cVar = this.a;
            if (cVar != null) {
                cVar.onClick(dVar);
            }
            if (z) {
                TextUtils.isEmpty(str);
            }
        }
    }

    public void a(int i2, int i3, int i4, int i5) {
        if (i2 == i4 && i3 == i5) {
            return;
        }
        com.smartdigimkt.y0.a.a((WebView) this.f, i2, i3);
    }

    private void a(boolean z) {
        if (this.d != null) {
            View viewA = com.smartdigimkt.z.b.b().a(this.p);
            if (com.smartdigimkt.z.b.b().a() && z && viewA != null) {
                ViewGroup viewGroup = (ViewGroup) viewA.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewA);
                }
                viewA.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewA.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new RelativeLayout.LayoutParams(com.smartdigimkt.z.b.d, com.smartdigimkt.z.b.e);
                }
                layoutParams.addRule(12);
                viewA.setLayoutParams(layoutParams);
                this.d.addView(viewA);
            }
            com.smartdigimkt.z.b.b().a(this.p, new C0710c());
            this.c.G(this.p);
            com.smartdigimkt.z.b.b().a(this.p, this.c);
        }
    }

    public void a(int i2) {
        this.t = i2;
    }
}
