package com.smartdigimkt.expressad.atsignalcommon.commonwebview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.expressad.atsignalcommon.commonwebview.ToolBar;
import com.smartdigimkt.expressad.foundation.webview.ProgressBar;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;
import com.smartdigimkt.v0.u;
import com.smartdigimkt.v0.v;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class CommonWebView extends LinearLayout {
    private static final String A0 = "CommonWebView";
    public static int DEFAULT_JUMP_TIMEOUT = 10000;
    private ProgressBar e0;
    private int f0;
    private int g0;
    protected ToolBar h0;
    protected ToolBar i0;
    protected ProgressBar j0;
    private RelativeLayout k0;
    private View.OnClickListener l0;
    private com.smartdigimkt.i.b m0;
    private com.smartdigimkt.i.a n0;
    protected BaseWebView o0;
    private View.OnClickListener p0;
    private View.OnClickListener q0;
    private View.OnClickListener r0;
    private View.OnClickListener s0;
    private Handler t0;
    private int u0;
    private WebViewClient v0;
    private String w0;
    private i x0;
    private boolean y0;
    private final Runnable z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int unused = CommonWebView.this.u0;
            if (CommonWebView.this.x0 != null) {
                CommonWebView.this.y0 = false;
                CommonWebView.this.x0.a(CommonWebView.this.w0);
            }
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            CommonWebView.this.j0.setVisible(true);
            CommonWebView.this.j0.setProgressState(5);
        }
    }

    public class c extends WebChromeClient {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CommonWebView.this.j0.setVisible(false);
            }
        }

        public c() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i == 100) {
                CommonWebView.this.j0.setProgressState(7);
                new Handler().postDelayed(new a(), 200L);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebView baseWebView = CommonWebView.this.o0;
            if (baseWebView != null) {
                baseWebView.stopLoading();
                String str = (String) view.getTag();
                if (TextUtils.equals(str, "backward")) {
                    CommonWebView.this.i0.getItem("forward").setEnabled(true);
                    if (CommonWebView.this.o0.canGoBack()) {
                        CommonWebView.this.o0.goBack();
                    }
                    CommonWebView.this.i0.getItem("backward").setEnabled(CommonWebView.this.o0.canGoBack());
                    if (CommonWebView.this.p0 != null) {
                        CommonWebView.this.p0.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "forward")) {
                    CommonWebView.this.i0.getItem("backward").setEnabled(true);
                    if (CommonWebView.this.o0.canGoForward()) {
                        CommonWebView.this.o0.goForward();
                    }
                    CommonWebView.this.i0.getItem("forward").setEnabled(CommonWebView.this.o0.canGoForward());
                    if (CommonWebView.this.q0 != null) {
                        CommonWebView.this.q0.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "refresh")) {
                    CommonWebView.this.i0.getItem("backward").setEnabled(CommonWebView.this.o0.canGoBack());
                    CommonWebView.this.i0.getItem("forward").setEnabled(CommonWebView.this.o0.canGoForward());
                    CommonWebView.this.o0.reload();
                    if (CommonWebView.this.r0 != null) {
                        CommonWebView.this.r0.onClick(view);
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "exits")) {
                    if (CommonWebView.this.l0 != null) {
                        CommonWebView.this.l0.onClick(view);
                    }
                } else if (TextUtils.equals(str, "open_by_browser")) {
                    if (CommonWebView.this.s0 != null) {
                        CommonWebView.this.s0.onClick(view);
                    }
                    com.smartdigimkt.q3.d.b(CommonWebView.this.getContext(), CommonWebView.this.o0.getUrl());
                }
            }
        }
    }

    public class e extends WebViewClient {
        public e() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            CommonWebView.this.i0.getItem("backward").setEnabled(true);
            CommonWebView.this.i0.getItem("forward").setEnabled(false);
            return false;
        }
    }

    public class f extends WebViewClient {
        public f() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!u.a.b(str) || !com.smartdigimkt.q3.d.a(webView.getContext(), str, (com.smartdigimkt.w6.f) null).b) {
                return CommonWebView.this.a(webView, str);
            }
            return true;
        }
    }

    public class g extends WebViewClient {
        public g() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            CommonWebView.this.y0 = false;
            CommonWebView.this.a();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            CommonWebView.this.w0 = str;
            if (CommonWebView.this.y0) {
                return;
            }
            CommonWebView.this.y0 = true;
            CommonWebView.this.c();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            CommonWebView.this.y0 = false;
            CommonWebView.this.a();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            CommonWebView.this.w0 = str;
            if (CommonWebView.this.y0) {
                CommonWebView.this.a();
            }
            CommonWebView.this.y0 = true;
            CommonWebView.this.c();
            return false;
        }
    }

    public interface h {
        void a();
    }

    public interface i {
        void a(String str);
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.z0 = new a();
        init();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public void init() {
        setOrientation(1);
        setGravity(17);
        this.k0 = new RelativeLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        addView(this.k0, layoutParams);
        this.f0 = v.a(getContext(), 40.0f);
        this.g0 = v.a(getContext(), 40.0f);
        this.m0 = new com.smartdigimkt.i.b();
        this.n0 = new com.smartdigimkt.i.a();
        initWebview();
    }

    public void setToolBarTitle(String str, int i2) {
        this.h0.setTitle(str, i2);
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> arrayList, boolean z) {
        a(arrayList, z);
    }

    private void b() {
        if (this.i0 != null) {
            return;
        }
        this.i0 = new ToolBar(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, this.g0);
        layoutParams.bottomMargin = 0;
        this.i0.setLayoutParams(layoutParams);
        this.i0.setBackgroundColor(-1);
        this.i0.setOnItemClickListener(new d());
        addWebViewClient(new e());
        addView(this.i0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.t0.postDelayed(this.z0, this.u0);
    }

    public void addWebChromeClient(WebChromeClient webChromeClient) {
        this.n0.a(webChromeClient);
    }

    public void addWebViewClient(WebViewClient webViewClient) {
        this.m0.a(webViewClient);
    }

    public View findToolBarButton(String str) {
        ToolBar toolBar;
        ToolBar toolBar2 = this.h0;
        View item = toolBar2 != null ? toolBar2.getItem(str) : null;
        return (item != null || (toolBar = this.i0) == null) ? item : toolBar.getItem(str);
    }

    public String getUrl() {
        BaseWebView baseWebView = this.o0;
        return baseWebView == null ? "" : baseWebView.getUrl();
    }

    public WebView getWebView() {
        return this.o0;
    }

    public void hideCustomizedToolBar() {
        ToolBar toolBar = this.h0;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideDefaultToolBar() {
        ToolBar toolBar = this.i0;
        if (toolBar != null) {
            toolBar.setVisibility(8);
        }
    }

    public void hideToolBarTitle() {
        this.h0.hideTitle();
    }

    public void initWebview() {
        try {
            if (this.o0 == null) {
                this.o0 = new BaseWebView(getContext());
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            this.o0.setLayoutParams(layoutParams);
            BaseWebView baseWebView = this.o0;
            com.smartdigimkt.u4.b bVar = baseWebView.mWebViewClient;
            baseWebView.setWebViewClient(this.m0);
            this.o0.setWebChromeClient(this.n0);
            addWebViewClient(bVar);
        } catch (Throwable unused) {
        }
        this.k0.addView(this.o0);
    }

    public void loadUrl(String str) {
        this.o0.loadUrl(str);
        if (this.v0 != null) {
            c();
        }
    }

    public void onBackwardClicked(View.OnClickListener onClickListener) {
        this.p0 = onClickListener;
    }

    public void onForwardClicked(View.OnClickListener onClickListener) {
        this.q0 = onClickListener;
    }

    public void onOpenByBrowserClicked(View.OnClickListener onClickListener) {
        this.s0 = onClickListener;
    }

    public void onRefreshClicked(View.OnClickListener onClickListener) {
        this.r0 = onClickListener;
    }

    public void removeWebChromeClient(WebChromeClient webChromeClient) {
        this.n0.b(webChromeClient);
    }

    public void removeWebViewClient(WebViewClient webViewClient) {
        this.m0.b(webViewClient);
    }

    public void setCustomizedToolBarFloating() {
        ((ViewGroup) this.h0.getParent()).removeView(this.h0);
        this.k0.addView(this.h0);
    }

    public void setCustomizedToolBarUnfloating() {
        ((ViewGroup) this.h0.getParent()).removeView(this.h0);
        addView(this.h0, 0);
    }

    public void setExitsClickListener(View.OnClickListener onClickListener) {
        this.l0 = onClickListener;
    }

    public void setPageLoadTimtout(int i2) {
        this.u0 = i2;
        if (this.t0 == null) {
            this.t0 = new Handler(Looper.getMainLooper());
        }
        if (this.v0 == null) {
            g gVar = new g();
            this.v0 = gVar;
            addWebViewClient(gVar);
        }
    }

    public void setPageLoadTimtoutListener(i iVar) {
        this.x0 = iVar;
    }

    public void setToolBarTitle(String str) {
        this.h0.setTitle(str);
    }

    public void showCustomizedToolBar() {
        ToolBar toolBar = this.h0;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showDefaultToolBar() {
        ToolBar toolBar = this.i0;
        if (toolBar != null) {
            toolBar.setVisibility(0);
        }
    }

    public void showToolBarTitle() {
        this.h0.showTitle();
    }

    public void useCustomizedToolBar(ArrayList<ToolBar.b> arrayList) {
        a(arrayList, false);
    }

    public void useDeeplink() {
        addWebViewClient(new f());
    }

    public void useProgressBar() {
        ProgressBar progressBar = new ProgressBar(getContext());
        this.j0 = progressBar;
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        addWebViewClient(new b());
        addWebChromeClient(new c());
        addView(this.j0);
        this.j0.initResource(true);
    }

    public void hideToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(8);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        addWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        addWebViewClient(webViewClient);
    }

    public void showToolBarButton(String str) {
        View viewFindToolBarButton = findToolBarButton(str);
        if (viewFindToolBarButton != null) {
            viewFindToolBarButton.setVisibility(0);
        }
    }

    public void useDefaultToolBar() {
        b();
    }

    public CommonWebView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z0 = new a();
        init();
    }

    private void a(ArrayList<ToolBar.b> arrayList, boolean z) {
        if (this.h0 != null) {
            return;
        }
        ToolBar.a aVar = new ToolBar.a();
        aVar.a(40);
        aVar.c(80);
        ToolBar toolBar = new ToolBar(getContext(), aVar, arrayList);
        this.h0 = toolBar;
        toolBar.setBackgroundColor(Color.argb(153, 255, 255, 255));
        if (z) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f0);
            layoutParams.addRule(10);
            this.h0.setLayoutParams(layoutParams);
            this.k0.addView(this.h0);
            return;
        }
        this.h0.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f0));
        addView(this.h0, 0);
    }

    public CommonWebView(Context context) {
        super(context);
        this.z0 = new a();
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.webkit.WebView r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "https"
            java.lang.String r2 = "http"
            r3 = 0
            boolean r4 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L9f
            if (r4 == 0) goto Le
            return r3
        Le:
            android.net.Uri r4 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r5 = r4.getScheme()     // Catch: java.lang.Throwable -> L9f
            boolean r5 = r5.equals(r2)     // Catch: java.lang.Throwable -> L9f
            if (r5 != 0) goto Lc2
            java.lang.String r5 = r4.getScheme()     // Catch: java.lang.Throwable -> L9f
            boolean r5 = r5.equals(r1)     // Catch: java.lang.Throwable -> L9f
            if (r5 == 0) goto L28
            goto Lc2
        L28:
            java.lang.String r4 = r4.getScheme()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r5 = "intent"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L9f
            r5 = 1
            if (r4 == 0) goto La1
            android.content.Intent r4 = android.content.Intent.parseUri(r10, r5)     // Catch: java.lang.Throwable -> L9f
            java.lang.String r6 = r4.getPackage()     // Catch: java.lang.Throwable -> L6a
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L6a
            if (r7 != 0) goto L6e
            android.content.Context r7 = r8.getContext()     // Catch: java.lang.Throwable -> L6a
            android.content.pm.PackageManager r7 = r7.getPackageManager()     // Catch: java.lang.Throwable -> L6a
            android.content.Intent r6 = r7.getLaunchIntentForPackage(r6)     // Catch: java.lang.Throwable -> L6a
            if (r6 == 0) goto L6e
            java.lang.String r6 = "android.intent.category.BROWSABLE"
            r4.addCategory(r6)     // Catch: java.lang.Throwable -> L6a
            r6 = 0
            r4.setComponent(r6)     // Catch: java.lang.Throwable -> L6a
            r4.setSelector(r6)     // Catch: java.lang.Throwable -> L6a
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            r4.setFlags(r6)     // Catch: java.lang.Throwable -> L6a
            android.content.Context r6 = r8.getContext()     // Catch: java.lang.Throwable -> L6a
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(r6, r4)     // Catch: java.lang.Throwable -> L6a
            return r5
        L6a:
            r6 = move-exception
            r6.getMessage()     // Catch: java.lang.Throwable -> L9f
        L6e:
            java.lang.String r6 = "browser_fallback_url"
            java.lang.String r4 = r4.getStringExtra(r6)     // Catch: java.lang.Throwable -> L95
            boolean r6 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L95
            if (r6 != 0) goto La1
            android.net.Uri r6 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> L95
            java.lang.String r7 = r6.getScheme()     // Catch: java.lang.Throwable -> L95
            boolean r7 = r7.equals(r2)     // Catch: java.lang.Throwable -> L95
            if (r7 != 0) goto L97
            java.lang.String r6 = r6.getScheme()     // Catch: java.lang.Throwable -> L95
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L93
            goto L97
        L93:
            r10 = r4
            goto La1
        L95:
            r9 = move-exception
            goto L9b
        L97:
            r9.loadUrl(r4)     // Catch: java.lang.Throwable -> L95
            return r3
        L9b:
            r9.getMessage()     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r9 = move-exception
            goto Lc3
        La1:
            android.content.Context r9 = r8.getContext()     // Catch: java.lang.Throwable -> L9f
            boolean r9 = com.smartdigimkt.q3.d.a(r9, r10, r0, r0, r3)     // Catch: java.lang.Throwable -> L9f
            if (r9 == 0) goto Lac
            return r5
        Lac:
            boolean r9 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Throwable -> L9f
            if (r9 != 0) goto Lc2
            boolean r9 = r10.startsWith(r2)     // Catch: java.lang.Throwable -> L9f
            if (r9 != 0) goto Lbe
            boolean r9 = r10.startsWith(r1)     // Catch: java.lang.Throwable -> L9f
            if (r9 == 0) goto Lbf
        Lbe:
            r3 = r5
        Lbf:
            r9 = r3 ^ 1
            return r9
        Lc2:
            return r3
        Lc3:
            r9.getMessage()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.expressad.atsignalcommon.commonwebview.CommonWebView.a(android.webkit.WebView, java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.t0.removeCallbacks(this.z0);
    }
}
