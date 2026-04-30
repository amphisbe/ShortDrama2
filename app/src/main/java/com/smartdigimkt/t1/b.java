package com.smartdigimkt.t1;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.smartdigimkt.expressad.splash.js.SplashJSBridgeImpl;
import com.smartdigimkt.expressad.splash.js.SplashJsUtils;
import com.smartdigimkt.expressad.splash.view.ATSplashView;
import com.smartdigimkt.expressad.splash.view.ATSplashWebview;
import com.smartdigimkt.expressad.widget.FeedBackButton;
import com.smartdigimkt.k7.f;
import com.smartdigimkt.n.h;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.v0.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    private com.smartdigimkt.x.d b;
    protected ATSplashView c;
    protected com.smartdigimkt.u1.d d;
    protected com.smartdigimkt.o.a e;
    private boolean f;
    private TextView g;
    private View h;
    protected String i;
    private String j;
    private String n;
    private String o;
    private String p;
    private String q;
    protected boolean r;
    private boolean s;
    protected Context u;
    private f w;
    protected String a = "SplashShowManager";
    protected int k = 5;
    private int l = 1;
    private String m = "";
    private boolean t = false;
    protected boolean v = true;
    private View.OnClickListener x = new a();
    private f.c y = new f.c(1);
    public Handler z = new HandlerC0883b(Looper.getMainLooper());
    Rect A = new Rect();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f) {
                b.this.a(1);
                b.this.e(-1);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.t1.b$b, reason: collision with other inner class name */
    public class HandlerC0883b extends Handler {
        public HandlerC0883b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            ATSplashView aTSplashView;
            super.handleMessage(message);
            int i = message.what;
            if (i != 1) {
                if (i == 2 && b.this.b != null && b.this.b.C2() && (aTSplashView = b.this.c) != null) {
                    aTSplashView.getSplashWebview();
                    return;
                }
                return;
            }
            if (b.this.t) {
                return;
            }
            b bVar = b.this;
            ATSplashView aTSplashView2 = bVar.c;
            if (aTSplashView2 != null && com.smartdigimkt.j7.c.a(aTSplashView2, bVar.y)) {
                b bVar2 = b.this;
                int i2 = bVar2.k;
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    bVar2.k = i3;
                    bVar2.e(i3);
                    b.this.z.removeMessages(1);
                    sendEmptyMessageDelayed(1, 1000L);
                    return;
                }
                if (bVar2.l != 1) {
                    b.this.j();
                    return;
                } else {
                    b.this.a(2);
                    return;
                }
            }
            b.this.z.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    }

    public class c implements View.OnAttachStateChangeListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                if (bVar.a((View) bVar.c)) {
                    b.this.i();
                }
            }
        }

        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            b.this.h();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            com.smartdigimkt.l7.b.a().b((Runnable) new a(), 30L);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            if (bVar.a((View) bVar.c)) {
                b.this.i();
            }
        }
    }

    public class e implements com.smartdigimkt.z.a {
        @Override // com.smartdigimkt.z.a
        public void a() {
            String string;
            b.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String str = b.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) b.this.c.getSplashWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        public e() {
        }

        @Override // com.smartdigimkt.z.a
        public void close() {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String str = b.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) b.this.c.getSplashWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.smartdigimkt.z.a
        public void a(String str) {
            String string;
            b.this.g();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String str2 = b.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) b.this.c.getSplashWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public class f implements com.smartdigimkt.u1.a {
        private f() {
        }

        @Override // com.smartdigimkt.u1.a
        public void a(int i) {
            String str = b.this.a;
            b bVar = b.this;
            bVar.k = i;
            bVar.z.removeMessages(1);
            b.this.z.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.smartdigimkt.u1.a
        public void readyStatus(Object obj, String str) {
        }

        public /* synthetic */ f(b bVar, a aVar) {
            this();
        }

        @Override // com.smartdigimkt.u1.a
        public void close() {
            b.this.a(1);
        }

        @Override // com.smartdigimkt.u1.a
        public void handlerH5Exception(Object obj, String str) {
            b.this.a(str);
        }

        @Override // com.smartdigimkt.u1.a
        public void install(com.smartdigimkt.x.d dVar) {
            b.this.b(dVar, false, "");
        }

        @Override // com.smartdigimkt.u1.a
        public void toggleCloseBtn(int i) {
            ATSplashView aTSplashView = b.this.c;
            if (aTSplashView != null) {
                aTSplashView.changeCloseBtnState(i);
            }
        }

        @Override // com.smartdigimkt.u1.a
        public void triggerCloseBtn(Object obj, String str) {
            b.this.a(1);
        }

        @Override // com.smartdigimkt.u1.a
        public void a(int i, int i2) {
            if (i == 1) {
                b.this.z.removeMessages(1);
            }
            if (i == 2) {
                b bVar = b.this;
                bVar.k = i2;
                bVar.z.removeMessages(1);
                b.this.z.sendEmptyMessageDelayed(1, 1000L);
            }
        }

        @Override // com.smartdigimkt.u1.a
        public void a(boolean z) {
            if (z) {
                b.this.z.removeMessages(1);
            }
        }

        @Override // com.smartdigimkt.u1.a
        public void a(boolean z, String str) {
            try {
                if (b.this.d != null) {
                    if (TextUtils.isEmpty(str)) {
                        b bVar = b.this;
                        bVar.d.onAdClicked(bVar.b);
                    } else {
                        com.smartdigimkt.x.d dVarB = com.smartdigimkt.x.d.b(com.smartdigimkt.x.d.b(b.this.b));
                        dVarB.H(str);
                        b.this.b(dVarB, true, str);
                    }
                }
            } catch (Exception e) {
                String str2 = b.this.a;
                e.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        if (this.b != null && !this.s) {
            this.s = true;
            if (this.d != null && this.c != null) {
                Context context = this.u;
                if (context != null && (context instanceof Activity) && ((Activity) context).isFinishing()) {
                    this.d.onShowFailed("Activity is finishing");
                    return;
                }
                this.d.onShowSuccessed();
            }
            if (!this.b.M2()) {
                ATSplashView aTSplashView = this.c;
                if (aTSplashView == null || aTSplashView.isDynamicView()) {
                    a(this.b);
                } else {
                    b(this.b);
                }
            }
        }
    }

    public void b(com.smartdigimkt.x.d dVar, boolean z, String str) {
    }

    private void e() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (contextK != null) {
            int iA = k.a(contextK, "sdm_splash_count_time_can_skip", "string");
            int iA2 = k.a(contextK, "sdm_splash_count_time_can_skip_not", "string");
            int iA3 = k.a(contextK, "sdm_splash_count_time_can_skip_s", "string");
            int iA4 = k.a(this.u.getApplicationContext(), "sdm_splash_count_time_can_skip_action", "string");
            this.n = contextK.getResources().getString(iA);
            String string = contextK.getResources().getString(iA2);
            this.p = string;
            this.m = string;
            this.o = contextK.getResources().getString(iA3);
            this.q = this.u.getResources().getString(iA4);
            this.g.setBackgroundResource(k.a(contextK, "sdm_splash_close_bg", k.d));
            this.g.setTextColor(contextK.getResources().getColor(k.a(contextK, "sdm_splash_count_time_skip_text_color", "color")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String str;
        if (this.k <= 0) {
            str = this.q;
        } else if (this.f) {
            str = this.n + this.k + this.o;
        } else {
            str = this.k + this.p;
        }
        this.g.setText(str);
    }

    public void c(int i) {
        this.k = i;
    }

    public void d(int i) {
        this.l = i;
    }

    public void f() {
        Handler handler;
        if (this.k > 0 && (handler = this.z) != null) {
            handler.removeMessages(1);
        }
        ATSplashView aTSplashView = this.c;
        if (aTSplashView != null) {
            aTSplashView.onPause();
            ATSplashWebview splashWebview = this.c.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestroyed()) {
                return;
            }
            SplashJsUtils.sendEventToH5(splashWebview, SplashJsUtils.d, "");
        }
    }

    public void g() {
        Handler handler;
        if (this.r || com.smartdigimkt.z.b.f) {
            return;
        }
        if (this.k > 0 && (handler = this.z) != null) {
            handler.removeMessages(1);
            this.z.sendEmptyMessageDelayed(1, 1000L);
        }
        ATSplashView aTSplashView = this.c;
        if (aTSplashView != null) {
            aTSplashView.onResume();
            ATSplashWebview splashWebview = this.c.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestroyed()) {
                return;
            }
            SplashJsUtils.sendEventToH5(splashWebview, SplashJsUtils.e, "");
        }
    }

    public void h() {
        Handler handler = this.z;
        if (handler != null) {
            handler.removeMessages(1);
            this.z.removeMessages(2);
        }
        if (this.d != null) {
            this.d = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        if (this.x != null) {
            this.x = null;
        }
        ATSplashView aTSplashView = this.c;
        if (aTSplashView != null) {
            aTSplashView.destroy();
        }
        com.smartdigimkt.z.b.b().d(this.i);
    }

    public b(Context context, String str, String str2) {
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.i = str2;
        this.j = str;
        this.u = context;
        int iA = k.a(context.getApplicationContext(), "sdm_splash_count_time_can_skip", "string");
        int iA2 = k.a(this.u.getApplicationContext(), "sdm_splash_count_time_can_skip_not", "string");
        int iA3 = k.a(this.u.getApplicationContext(), "sdm_splash_count_time_can_skip_s", "string");
        int iA4 = k.a(this.u.getApplicationContext(), "sdm_splash_count_time_can_skip_action", "string");
        this.n = this.u.getResources().getString(iA);
        this.p = this.u.getResources().getString(iA2);
        this.o = this.u.getResources().getString(iA3);
        this.q = this.u.getResources().getString(iA4);
        if (this.g == null) {
            TextView textView = new TextView(context);
            this.g = textView;
            textView.setGravity(1);
            this.g.setTextIsSelectable(false);
            this.g.setPadding(v.a(context, 5.0f), v.a(context, 5.0f), v.a(context, 5.0f), v.a(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
            this.g.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(v.a(context, 100.0f), v.a(context, 50.0f)) : layoutParams);
            e();
        }
    }

    public String c() {
        com.smartdigimkt.x.d dVar = this.b;
        if (dVar != null && dVar.N1() != null) {
            return this.b.N1();
        }
        return "";
    }

    public com.smartdigimkt.u1.a d() {
        return this.w;
    }

    public String b() {
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.x.d dVar = this.b;
        if (dVar != null) {
            arrayList.add(dVar);
        }
        return l.a(arrayList);
    }

    public void a(com.smartdigimkt.u1.d dVar) {
        this.d = dVar;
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

    public void a(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.x);
        }
        this.h = viewGroup;
    }

    private void b(com.smartdigimkt.x.d dVar) {
        if (dVar.I2()) {
            return;
        }
        a(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
        dVar.m(true);
        com.smartdigimkt.c0.f.a(this.i, dVar, "splash");
        b(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
        c(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
    }

    public void a(com.smartdigimkt.x.d dVar, ATSplashView aTSplashView) {
        a(this.f);
        this.b = dVar;
        this.c = aTSplashView;
        SplashJSBridgeImpl splashJSBridgeImpl = aTSplashView.getSplashJSBridgeImpl();
        if (splashJSBridgeImpl == null) {
            splashJSBridgeImpl = new SplashJSBridgeImpl(aTSplashView.getContext(), this.j, this.i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(dVar);
            splashJSBridgeImpl.setCampaignList(arrayList);
        }
        splashJSBridgeImpl.setCountdownS(this.k);
        splashJSBridgeImpl.setAllowSkip(this.f ? 1 : 0);
        if (this.w == null) {
            this.w = new f(this, null);
        }
        splashJSBridgeImpl.setSplashBridgeListener(this.w);
        aTSplashView.setSplashJSBridgeImpl(splashJSBridgeImpl);
        boolean zI2 = dVar.I2();
        View view = this.h;
        if (view == null) {
            if (zI2) {
                this.g.setVisibility(8);
            }
            j();
            b(this.g);
            aTSplashView.setCloseView(this.g);
        } else {
            if (zI2) {
                view.setVisibility(8);
            }
            b(this.h);
            aTSplashView.setCloseView(this.h);
        }
        aTSplashView.show();
        com.smartdigimkt.x.d dVar2 = this.b;
        if (dVar2 != null && dVar2.C2()) {
            aTSplashView.getSplashWebview();
        }
        aTSplashView.addOnAttachStateChangeListener(new c());
        com.smartdigimkt.l7.b.a().b((Runnable) new d(), 30L);
        this.z.removeMessages(1);
        this.z.sendEmptyMessageDelayed(1, 1000L);
        this.z.sendEmptyMessageDelayed(2, 1000L);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i) {
        ATSplashView aTSplashView = this.c;
        if (aTSplashView != null) {
            aTSplashView.updateCountdown(i);
            if (this.c.getSplashJSBridgeImpl() != null) {
                this.c.getSplashJSBridgeImpl().updateCountDown(i);
            }
        }
        if (i < 0) {
            this.k = i;
            return;
        }
        com.smartdigimkt.u1.d dVar = this.d;
        if (dVar != null) {
            dVar.onAdTick(i * 1000);
        }
        if (this.h == null) {
            j();
        }
    }

    public void b(int i) {
        a(i);
    }

    private void b(View view) {
        if (view != null) {
            view.setOnClickListener(this.x);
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
    public boolean a(View view) {
        return view != null && view.getVisibility() == 0 && view.getParent() != null && view.getWindowVisibility() == 0 && view.getGlobalVisibleRect(this.A) && ((long) this.A.height()) * ((long) this.A.width()) > 0;
    }

    private void a() {
        RelativeLayout.LayoutParams layoutParams;
        com.smartdigimkt.x.d dVar = this.b;
        if (dVar != null) {
            dVar.G(this.i);
            com.smartdigimkt.z.b.b().a(this.i, this.b);
        }
        if (com.smartdigimkt.z.b.b().a()) {
            ATSplashView aTSplashView = this.c;
            if (aTSplashView == null || !aTSplashView.isDynamicView()) {
                com.smartdigimkt.z.b.b().a(this.i, new e());
                FeedBackButton feedBackButtonA = com.smartdigimkt.z.b.b().a(this.i);
                if (feedBackButtonA != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonA.getLayoutParams();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.smartdigimkt.z.b.d, com.smartdigimkt.z.b.e);
                    }
                    layoutParams.topMargin = v.a(com.smartdigimkt.m6.b.p().k(), 10.0f);
                    layoutParams.leftMargin = v.a(com.smartdigimkt.m6.b.p().k(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonA.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonA);
                    }
                    ATSplashView aTSplashView2 = this.c;
                    if (aTSplashView2 != null) {
                        aTSplashView2.addView(feedBackButtonA, layoutParams);
                    }
                }
                this.b.G(this.i);
                com.smartdigimkt.z.b.b().a(this.i, this.b);
            }
        }
    }

    private void a(com.smartdigimkt.x.d dVar) {
        b(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
        a(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
        c(dVar, com.smartdigimkt.m6.b.p().k(), this.i);
        dVar.m(true);
        com.smartdigimkt.c0.f.a(this.i, dVar, "splash");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.smartdigimkt.u1.d dVar = this.d;
        if (dVar != null) {
            dVar.onShowFailed("web show failed:" + str);
        }
    }

    public void a(boolean z) {
        this.f = z;
        if (z) {
            this.m = this.n;
        } else {
            this.m = this.p;
        }
    }

    public void a(com.smartdigimkt.x.d dVar, boolean z, String str) {
        com.smartdigimkt.u1.d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.onAdClicked(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (this.t) {
            return;
        }
        if (i == 1 && this.k <= 0 && this.l != 1) {
            i = 11;
        }
        try {
            this.t = true;
            com.smartdigimkt.u1.d dVar = this.d;
            if (dVar != null) {
                dVar.onDismiss(i);
                this.d = null;
            }
            this.s = false;
            ATSplashView aTSplashView = this.c;
            if (aTSplashView != null) {
                aTSplashView.getSplashWebview();
            }
            Handler handler = this.z;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    private void a(com.smartdigimkt.x.d dVar, Context context, String str) {
        com.smartdigimkt.u.a.f().a(context);
        if (!TextUtils.isEmpty(dVar.P0())) {
            com.smartdigimkt.o.a.a(context, dVar, str, dVar.P0(), false, true, com.smartdigimkt.q.a.p);
        }
        if (TextUtils.isEmpty(str) || dVar.p1() == null || dVar.p1().l() == null) {
            return;
        }
        com.smartdigimkt.o.a.a(context, dVar, str, dVar.p1().l(), false, false);
    }
}
