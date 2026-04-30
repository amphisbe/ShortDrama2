package com.smartdigimkt.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.c0.f;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import com.smartdigimkt.expressad.advanced.view.ATNativeAdvancedView;
import com.smartdigimkt.expressad.advanced.view.ATNativeAdvancedWebview;
import com.smartdigimkt.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.smartdigimkt.n.h;
import com.smartdigimkt.v0.a0;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.l;
import com.smartdigimkt.v0.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class a {
    protected com.smartdigimkt.x.d b;
    protected ATNativeAdvancedView c;
    protected com.smartdigimkt.f.d d;
    protected com.smartdigimkt.o.a e;
    private com.smartdigimkt.f.c f;
    private boolean g;
    private ImageView i;
    protected String j;
    private String k;
    private boolean l;
    private String a = "NativeAdvancedShowManager";
    private int h = -1;
    private View.OnClickListener m = new ViewOnClickListenerC0729a();
    public Handler n = new b(Looper.getMainLooper());
    private com.smartdigimkt.f.a o = new c();

    /* JADX INFO: renamed from: com.smartdigimkt.e.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0729a implements View.OnClickListener {
        public ViewOnClickListenerC0729a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.g) {
                a.this.a(1);
            }
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.smartdigimkt.x.d dVar;
            ATNativeAdvancedView aTNativeAdvancedView;
            super.handleMessage(message);
            if (message.what == 2 && (dVar = a.this.b) != null && dVar.C2() && (aTNativeAdvancedView = a.this.c) != null) {
                aTNativeAdvancedView.getAdvancedNativeWebview();
            }
        }
    }

    public class c implements com.smartdigimkt.f.a {
        @Override // com.smartdigimkt.f.a
        public void a(int i) {
            String unused = a.this.a;
        }

        @Override // com.smartdigimkt.f.a
        public void readyStatus(Object obj, String str) {
        }

        public c() {
        }

        @Override // com.smartdigimkt.f.a
        public void a(boolean z) {
            a aVar = a.this;
            if (aVar.d != null) {
                aVar.l = z;
                if (z) {
                    a.this.d.showFullScreen();
                } else {
                    a.this.d.closeFullScreen();
                }
            }
        }

        @Override // com.smartdigimkt.f.a
        public void close() {
            a.this.a(1);
        }

        @Override // com.smartdigimkt.f.a
        public void handlerH5Exception(Object obj, String str) {
            a.this.a(str);
        }

        @Override // com.smartdigimkt.f.a
        public void install(com.smartdigimkt.x.d dVar) {
            a.this.a(dVar, false, "");
        }

        @Override // com.smartdigimkt.f.a
        public void toggleCloseBtn(int i) {
            a.this.h = i;
            ATNativeAdvancedView aTNativeAdvancedView = a.this.c;
            if (aTNativeAdvancedView != null) {
                aTNativeAdvancedView.changeCloseBtnState(i);
            }
        }

        @Override // com.smartdigimkt.f.a
        public void triggerCloseBtn(Object obj, String str) {
            ATNativeAdvancedView aTNativeAdvancedView = a.this.c;
            if (aTNativeAdvancedView != null) {
                aTNativeAdvancedView.setVisibility(8);
            }
            a.this.a(1);
        }

        @Override // com.smartdigimkt.f.a
        public void a(boolean z, String str) {
            try {
                if (a.this.d != null) {
                    if (TextUtils.isEmpty(str)) {
                        a aVar = a.this;
                        aVar.d.onAdClicked(aVar.b);
                        a.this.d.onLeaveApp();
                    } else {
                        com.smartdigimkt.x.d dVarB = com.smartdigimkt.x.d.b(com.smartdigimkt.x.d.b(a.this.b));
                        dVarB.H(str);
                        a.this.a(dVarB, z, str);
                    }
                }
            } catch (Exception e) {
                String unused = a.this.a;
                e.getMessage();
            }
        }
    }

    public class d implements com.smartdigimkt.z.a {
        final /* synthetic */ ATNativeAdvancedView a;

        @Override // com.smartdigimkt.z.a
        public void a() {
            String string;
            a.this.e();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = a.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        public d(ATNativeAdvancedView aTNativeAdvancedView) {
            this.a = aTNativeAdvancedView;
        }

        @Override // com.smartdigimkt.z.a
        public void close() {
            String string;
            a.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = a.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }

        @Override // com.smartdigimkt.z.a
        public void a(String str) {
            String string;
            a.this.f();
            try {
                JSONObject jSONObject = new JSONObject();
                if (com.smartdigimkt.m6.b.p().k() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = a.this.a;
                th.getMessage();
                string = "";
            }
            h.a().a((WebView) this.a.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.g, Base64.encodeToString(string.getBytes(), 2));
        }
    }

    public class e implements Runnable {
        final /* synthetic */ com.smartdigimkt.x.d X;
        final /* synthetic */ ATNativeAdvancedView Y;

        public e(com.smartdigimkt.x.d dVar, ATNativeAdvancedView aTNativeAdvancedView) {
            this.X = dVar;
            this.Y = aTNativeAdvancedView;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.X, this.Y, false);
        }
    }

    public void a(com.smartdigimkt.x.d dVar, boolean z, String str) {
    }

    public String c() {
        com.smartdigimkt.x.d dVar = this.b;
        return (dVar == null || dVar.N1() == null) ? "" : this.b.N1();
    }

    private void h() {
        if (this.b.M2()) {
            return;
        }
        this.b.m(true);
        a(this.b);
        com.smartdigimkt.f.d dVar = this.d;
        if (dVar != null) {
            dVar.onShowSuccessed();
        }
    }

    public void e() {
        ATNativeAdvancedWebview advancedNativeWebview;
        ATNativeAdvancedView aTNativeAdvancedView = this.c;
        if (aTNativeAdvancedView == null || (advancedNativeWebview = aTNativeAdvancedView.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestroyed()) {
            return;
        }
        h.a().a((WebView) advancedNativeWebview, NativeAdvancedJsUtils.b, "");
    }

    public void f() {
        ATNativeAdvancedWebview advancedNativeWebview;
        if (this.c == null || com.smartdigimkt.z.b.f || (advancedNativeWebview = this.c.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestroyed()) {
            return;
        }
        NativeAdvancedJsUtils.sendEventToH5(advancedNativeWebview, NativeAdvancedJsUtils.c, "");
    }

    public void g() {
        if (this.d != null) {
            this.d = null;
        }
        if (this.o != null) {
            this.o = null;
        }
        if (this.m != null) {
            this.m = null;
        }
        ATNativeAdvancedView aTNativeAdvancedView = this.c;
        if (aTNativeAdvancedView != null) {
            aTNativeAdvancedView.destroy();
        }
        if (this.f != null) {
            this.f = null;
        }
        com.smartdigimkt.z.b.b().d(this.j);
    }

    public a(Context context, String str, String str2) {
        this.j = str2;
        this.k = str;
        if (this.i == null) {
            ImageView imageView = new ImageView(context);
            this.i = imageView;
            imageView.setPadding(v.a(context, 2.0f), v.a(context, 2.0f), v.a(context, 2.0f), v.a(context, 2.0f));
            d();
        }
    }

    private void d() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        this.i.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.i.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(v.a(contextK, 29.0f), v.a(contextK, 16.0f));
        }
        this.i.setLayoutParams(layoutParams);
        this.i.setImageResource(k.a(contextK, "sdm_native_advanced_close_icon", k.d));
    }

    public com.smartdigimkt.f.a b() {
        return this.o;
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

    public void a(com.smartdigimkt.f.c cVar) {
        this.f = cVar;
    }

    public void a(com.smartdigimkt.f.d dVar) {
        this.d = dVar;
    }

    public String a() {
        ArrayList arrayList = new ArrayList();
        com.smartdigimkt.x.d dVar = this.b;
        if (dVar != null) {
            arrayList.add(dVar);
        }
        return l.a(arrayList);
    }

    public void a(com.smartdigimkt.x.d dVar, ATNativeAdvancedView aTNativeAdvancedView, boolean z) {
        View viewA;
        RelativeLayout.LayoutParams layoutParams;
        if (aTNativeAdvancedView == null) {
            return;
        }
        com.smartdigimkt.z.b.b().a(this.j, new d(aTNativeAdvancedView));
        if (dVar.K2() && com.smartdigimkt.z.b.b().a() && (viewA = com.smartdigimkt.z.b.b().a(this.j)) != null) {
            try {
                layoutParams = (RelativeLayout.LayoutParams) viewA.getLayoutParams();
            } catch (Exception e2) {
                e2.printStackTrace();
                layoutParams = null;
            }
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(com.smartdigimkt.z.b.d, com.smartdigimkt.z.b.e);
            }
            layoutParams.addRule(12);
            ViewGroup viewGroup = (ViewGroup) viewA.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(viewA);
            }
            aTNativeAdvancedView.addView(viewA, layoutParams);
        }
        a(this.g);
        this.b = dVar;
        this.c = aTNativeAdvancedView;
        NativeAdvancedJSBridgeImpl advancedNativeJSBridgeImpl = aTNativeAdvancedView.getAdvancedNativeJSBridgeImpl();
        if (advancedNativeJSBridgeImpl == null) {
            advancedNativeJSBridgeImpl = new NativeAdvancedJSBridgeImpl(aTNativeAdvancedView.getContext(), this.k, this.j);
            List<com.smartdigimkt.x.d> arrayList = new ArrayList<>();
            arrayList.add(dVar);
            advancedNativeJSBridgeImpl.setCampaignList(arrayList);
        }
        advancedNativeJSBridgeImpl.setAllowSkip(this.g ? 1 : 0);
        advancedNativeJSBridgeImpl.setNativeAdvancedBridgeListener(this.o);
        aTNativeAdvancedView.setAdvancedNativeJSBridgeImpl(advancedNativeJSBridgeImpl);
        if (dVar.I2() || !this.g) {
            this.i.setVisibility(8);
        }
        a(this.i);
        aTNativeAdvancedView.setCloseView(this.i);
        if (aTNativeAdvancedView.getVisibility() != 0) {
            aTNativeAdvancedView.setVisibility(0);
        }
        boolean zA = a0.a(aTNativeAdvancedView.getAdvancedNativeWebview(), 0);
        com.smartdigimkt.f.c cVar = this.f;
        if (cVar == null || zA || cVar.d() == null || this.f.d().getAlpha() < 0.5f || this.f.d().getVisibility() != 0 || this.l) {
            if (z) {
                aTNativeAdvancedView.postDelayed(new e(dVar, aTNativeAdvancedView), 200L);
                return;
            }
            return;
        }
        aTNativeAdvancedView.show();
        com.smartdigimkt.u.a.f().a(aTNativeAdvancedView.getContext());
        dVar.G(this.j);
        com.smartdigimkt.z.b.b().a(this.j, dVar);
        com.smartdigimkt.x.d dVar2 = this.b;
        if (dVar2 != null && dVar2.C2()) {
            aTNativeAdvancedView.getAdvancedNativeWebview();
            try {
                com.smartdigimkt.c.a.b(dVar.N1());
            } catch (Throwable th) {
                th.getMessage();
                com.smartdigimkt.x.d dVar3 = this.b;
                if (dVar3 != null) {
                    dVar3.N1();
                    this.b.O1();
                    this.b.j();
                }
            }
        }
        h();
        int i = this.h;
        if (i != -1) {
            aTNativeAdvancedView.changeCloseBtnState(i);
        }
        com.smartdigimkt.c.a.b(dVar.N1());
        this.n.sendEmptyMessageDelayed(2, 1000L);
    }

    private void a(com.smartdigimkt.x.d dVar) {
        if (dVar.I2()) {
            return;
        }
        a(dVar, com.smartdigimkt.m6.b.p().k(), this.j);
        dVar.m(true);
        f.a(this.j, dVar, f.h);
        b(dVar, com.smartdigimkt.m6.b.p().k(), this.j);
        c(dVar, com.smartdigimkt.m6.b.p().k(), this.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.smartdigimkt.f.d dVar = this.d;
        if (dVar != null) {
            dVar.onShowFailed("web show failed:" + str);
        }
    }

    public void a(boolean z) {
        this.g = z;
    }

    private void a(View view) {
        if (view != null) {
            view.setOnClickListener(this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.smartdigimkt.f.d dVar = this.d;
        if (dVar != null) {
            dVar.onClose();
            this.d = null;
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
