package com.smartdigimkt.sdk.basead.webtemplet;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.smartdigimkt.g6.i;
import com.smartdigimkt.g6.j;
import com.smartdigimkt.k6.b;
import com.smartdigimkt.sdk.basead.ui.web.BaseWebView;
import com.smartdigimkt.w5.g;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class WTWebView extends BaseWebView {
    private boolean A0;
    private long B0;
    private long C0;
    private long D0;
    private long E0;
    private com.smartdigimkt.g6.c F0;
    private final String g0;
    private long h0;
    private com.smartdigimkt.h7.b i0;
    private com.smartdigimkt.w6.f j0;
    private com.smartdigimkt.v6.a k0;
    private boolean l0;
    j m0;
    i n0;
    com.smartdigimkt.g6.c o0;
    private Object p0;
    private com.smartdigimkt.g6.f q0;
    private f r0;
    volatile boolean s0;
    volatile boolean t0;
    private Object u0;
    boolean v0;
    private final List<com.smartdigimkt.sdk.basead.webtemplet.a> w0;
    private volatile boolean x0;
    private String y0;
    private long z0;

    public class a implements com.smartdigimkt.g6.c {
        public a() {
        }

        @Override // com.smartdigimkt.g6.c
        public void a(WebView webView) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.a(webView);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public void loadingResourceStatus(WebView webView, int i) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.loadingResourceStatus(webView, i);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public void onPageFinished(WebView webView, String str) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onPageFinished(webView, str);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (WTWebView.this.B0 == 0) {
                WTWebView.this.B0 = System.currentTimeMillis();
            }
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onPageStarted(webView, str, bitmap);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public void onProgressChanged(WebView webView, int i) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onProgressChanged(webView, i);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onReceivedError(webView, i, str, str2);
            }
            WTWebView.this.a("", "onReceivedError:" + i + "," + str);
        }

        @Override // com.smartdigimkt.g6.c
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
            WTWebView.this.a("", "onReceivedSslError");
        }

        @Override // com.smartdigimkt.g6.c
        public void onRenderProcessGone(WebView webView) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.onRenderProcessGone(webView);
            }
            WTWebView.this.a("", "onRenderProcessGone");
        }

        @Override // com.smartdigimkt.g6.c
        public void readyState(WebView webView, int i) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                cVar.readyState(webView, i);
            }
        }

        @Override // com.smartdigimkt.g6.c
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            com.smartdigimkt.g6.c cVar = WTWebView.this.o0;
            if (cVar != null) {
                return cVar.shouldOverrideUrlLoading(webView, str);
            }
            return false;
        }
    }

    public class b implements com.smartdigimkt.h7.b {
        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return true;
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WTWebView.this.h5ShowException("{\"error_code\":-999,\"error_message\":\"render timeout\"}");
        }
    }

    public class c implements ViewTreeObserver.OnPreDrawListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            try {
                if (WTWebView.this.s0) {
                    return false;
                }
                WTWebView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                WTWebView.this.s0 = true;
                WTWebView.this.f();
                return false;
            } catch (Throwable th) {
                th.printStackTrace();
                return false;
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String X;

        public d(String str) {
            this.X = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.i7.d.b(WTWebView.this.j0, WTWebView.this.k0, this.X);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ Map Y;

        public e(int i, Map map) {
            this.X = i;
            this.Y = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:100:0x01ec A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:101:0x01ed  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.smartdigimkt.k6.c] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v1 */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v4 */
        /* JADX WARN: Type inference failed for: r3v8 */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 534
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.basead.webtemplet.WTWebView.e.run():void");
        }
    }

    public interface f {
        void a();
    }

    public WTWebView(Context context) {
        super(context);
        this.g0 = WTWebView.class.getSimpleName();
        this.h0 = 3000L;
        this.s0 = false;
        this.t0 = false;
        this.u0 = new Object();
        this.v0 = false;
        this.w0 = Collections.synchronizedList(new ArrayList());
        this.x0 = false;
        this.y0 = "";
        this.A0 = false;
        this.B0 = 0L;
        this.C0 = 0L;
        this.D0 = 0L;
        this.E0 = 0L;
        this.F0 = new a();
    }

    public void setWebViewTransparent() {
        setBackgroundColor(0);
        setBackgroundDrawable(null);
        setBackground(null);
    }

    private void d() {
        a(1, "");
        if (!this.j0.s0() || TextUtils.isEmpty(this.j0.n())) {
            return;
        }
        HashMap map = new HashMap();
        map.put(g.a.h, this.j0.n());
        notifyInnerAdEvent(121, map);
    }

    private void e() {
        Class cls = Boolean.TYPE;
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(false);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setTextZoom(100);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                settings.setSafeBrowsingEnabled(false);
            }
        } catch (Throwable unused) {
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            settings.setMixedContentMode(1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(com.smartdigimkt.n8.b.a("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused2) {
        }
        settings.setDatabaseEnabled(true);
        String path = getContext().getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", cls);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Throwable unused3) {
        }
        try {
            Method declaredMethod3 = WebSettings.class.getDeclaredMethod(com.smartdigimkt.n8.b.a("c2V0QWxsb3dVbml2ZXJzYWxBY2Nlc3NGcm9tRmlsZVVSTHM="), cls);
            declaredMethod3.setAccessible(true);
            declaredMethod3.invoke(settings, Boolean.TRUE);
        } catch (Throwable unused4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        f fVar;
        synchronized (this.u0) {
            try {
                if (this.s0 && this.t0 && (fVar = this.r0) != null) {
                    fVar.a();
                    this.r0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.web.BaseWebView
    public void b() {
        super.b();
        e();
        i iVar = new i(this);
        this.n0 = iVar;
        iVar.a(this);
        setWebChromeClient(this.n0);
        j jVar = new j();
        this.m0 = jVar;
        jVar.a(this);
        setWebViewClient(this.m0);
        this.q0 = new com.smartdigimkt.g6.f(this);
        setWebViewTransparent();
    }

    public Object getJsCommunicationObject() {
        return this.p0;
    }

    public Object getJsObject(String str) {
        com.smartdigimkt.g6.f fVar = this.q0;
        if (fVar == null) {
            return null;
        }
        return fVar.a(str);
    }

    public void h5ShowException(String str) {
        String strOptString;
        if (this.i0 != null) {
            com.smartdigimkt.h7.e.b().a(this.i0);
            this.i0 = null;
        }
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, 0);
            strOptString = jSONObject.optString(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, "");
        } catch (Throwable unused) {
            strOptString = "unknown";
        }
        a(iOptInt == -999 ? 3 : 2, iOptInt + "," + strOptString);
        com.smartdigimkt.g6.c cVar = this.o0;
        if (cVar != null) {
            cVar.onReceivedError(this, iOptInt, strOptString, getUrl());
        }
        a(iOptInt + "", strOptString);
    }

    public void initData(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, boolean z) {
        com.smartdigimkt.w6.g gVar;
        this.j0 = fVar;
        this.k0 = aVar;
        this.l0 = z;
        if (aVar == null || (gVar = aVar.t) == null) {
            return;
        }
        this.h0 = gVar.e0();
    }

    public boolean isPreload() {
        return this.l0;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (TextUtils.isEmpty(this.y0)) {
            this.y0 = str;
            this.z0 = System.currentTimeMillis();
            if (this.i0 == null) {
                this.i0 = new b();
                com.smartdigimkt.h7.e.b().a(this.i0, this.h0);
            }
        }
        super.loadUrl(str);
    }

    public void notifyInnerAdEvent(int i, Map<String, Object> map) {
        if (this.x0) {
            com.smartdigimkt.l7.b.a().b((Runnable) new e(i, map), 2);
            return;
        }
        synchronized (this.w0) {
            this.w0.add(new com.smartdigimkt.sdk.basead.webtemplet.a(i, map));
        }
    }

    public void prepare(f fVar) {
        this.r0 = fVar;
        getViewTreeObserver().addOnPreDrawListener(new c());
    }

    public void release() {
        try {
            if (this.i0 != null) {
                com.smartdigimkt.h7.e.b().a(this.i0);
                this.i0 = null;
            }
            setVisibility(8);
            setDownloadListener(null);
            this.p0 = null;
            if (this.F0 != null) {
                this.F0 = null;
            }
            if (this.o0 != null) {
                this.o0 = null;
            }
            destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void renderSuccess() {
        if (this.i0 != null) {
            com.smartdigimkt.h7.e.b().a(this.i0);
            this.i0 = null;
        }
        this.t0 = true;
        com.smartdigimkt.g6.c cVar = this.o0;
        if (cVar != null) {
            cVar.a(this);
        }
        f();
        d();
    }

    public void setJsCommunicationObject(Object obj) {
        this.p0 = obj;
    }

    public void setWebViewListener(com.smartdigimkt.g6.c cVar) {
        this.o0 = cVar;
        i iVar = this.n0;
        if (iVar != null) {
            iVar.a(this.F0);
        }
        j jVar = this.m0;
        if (jVar != null) {
            jVar.a(this.F0);
        }
    }

    public void jsCallInitSuccess() {
        this.C0 = System.currentTimeMillis();
    }

    public void offerDataInject() {
        this.D0 = System.currentTimeMillis();
        String string = "";
        try {
            if (getContext() == null) {
                com.smartdigimkt.m6.b.p().k();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("offer_data", new JSONObject(this.j0.U()));
            JSONObject jSONObject2 = new JSONObject();
            String strS = this.j0.s();
            if (!TextUtils.isEmpty(strS)) {
                if (this.j0.F() <= 0 && this.j0.D() <= 0) {
                    int[] iArrA = com.smartdigimkt.o8.b.a(com.smartdigimkt.m3.j.a().a(1, strS));
                    if (iArrA != null) {
                        jSONObject2.put("image_width", iArrA[0]);
                        jSONObject2.put("image_height", iArrA[1]);
                    }
                } else {
                    jSONObject2.put("image_width", this.j0.F());
                    jSONObject2.put("image_height", this.j0.D());
                }
            }
            if (!TextUtils.isEmpty(this.j0.k0()) && this.j0.l0() > 0 && this.j0.j0() > 0) {
                jSONObject2.put("video_width", this.j0.l0());
                jSONObject2.put("video_height", this.j0.j0());
            }
            jSONObject.put(b.c.g, jSONObject2);
            string = jSONObject.toString();
        } catch (Throwable unused) {
        }
        com.smartdigimkt.k6.c.a().a((WebView) this, b.C0789b.a, string);
        this.E0 = System.currentTimeMillis();
        this.x0 = true;
        synchronized (this.w0) {
            try {
                if (!this.w0.isEmpty()) {
                    for (com.smartdigimkt.sdk.basead.webtemplet.a aVar : this.w0) {
                        notifyInnerAdEvent(aVar.a, aVar.b);
                    }
                    this.w0.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.web.BaseWebView, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.v0) {
            this.v0 = true;
            notifyInnerAdEvent(301, null);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            try {
                HashMap map = new HashMap();
                map.put("wt_view_width", Integer.valueOf(i));
                map.put("wt_view_height", Integer.valueOf(i2));
                notifyInnerAdEvent(305, map);
            } catch (Throwable unused) {
            }
        }
    }

    public void sendEventDA(String str) {
        com.smartdigimkt.l7.b.a().g(new d(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        com.smartdigimkt.h6.a aVarA;
        Object obj = this.p0;
        if (obj == null || !(obj instanceof com.smartdigimkt.h6.e) || (aVarA = ((com.smartdigimkt.h6.e) obj).a()) == null) {
            return;
        }
        aVarA.a(str, str2);
    }

    private synchronized void a(int i, String str) {
        if (!this.A0 && !this.e0) {
            this.A0 = true;
            com.smartdigimkt.w6.f fVar = this.j0;
            com.smartdigimkt.v6.a aVar = this.k0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.z0;
            com.smartdigimkt.i7.d.a(fVar, aVar, i, jCurrentTimeMillis - j, str, this.B0, this.C0, this.D0, this.E0, j);
        }
    }

    private int b(Context context) {
        PackageInfo packageInfo;
        if (context == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                packageInfo = WebView.getCurrentWebViewPackage();
            } else {
                packageInfo = context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
            }
            if (packageInfo != null && !TextUtils.isEmpty(packageInfo.versionName)) {
                if (packageInfo.versionName.equals("77.0.3865.92")) {
                    return 5;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public WTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g0 = WTWebView.class.getSimpleName();
        this.h0 = 3000L;
        this.s0 = false;
        this.t0 = false;
        this.u0 = new Object();
        this.v0 = false;
        this.w0 = Collections.synchronizedList(new ArrayList());
        this.x0 = false;
        this.y0 = "";
        this.A0 = false;
        this.B0 = 0L;
        this.C0 = 0L;
        this.D0 = 0L;
        this.E0 = 0L;
        this.F0 = new a();
    }

    public WTWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g0 = WTWebView.class.getSimpleName();
        this.h0 = 3000L;
        this.s0 = false;
        this.t0 = false;
        this.u0 = new Object();
        this.v0 = false;
        this.w0 = Collections.synchronizedList(new ArrayList());
        this.x0 = false;
        this.y0 = "";
        this.A0 = false;
        this.B0 = 0L;
        this.C0 = 0L;
        this.D0 = 0L;
        this.E0 = 0L;
        this.F0 = new a();
    }
}
