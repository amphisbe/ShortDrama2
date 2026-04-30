package com.bytedance.sdk.component.id;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.DownloadListener;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.bytedance.sdk.component.id.gb;
import com.bytedance.sdk.component.utils.Wm;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import com.vungle.ads.internal.model.AdPayload;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class cHk extends FrameLayout {
    private static ax Lb;
    private com.bytedance.sdk.component.id.gq BPf;
    private boolean CJb;
    private boolean Czi;
    private boolean Db;
    private long Dy;
    private boolean ED;
    private long HzY;
    private long Is;
    private long LQ;
    private AttributeSet MW;
    private int OR;
    private float Ofk;
    private long Rct;
    private AtomicBoolean UF;
    private boolean Wm;
    private AtomicBoolean Xia;
    private gb.InterfaceC0223gb YM;
    private com.bytedance.sdk.component.id.gb ZMn;
    public int ax;
    private boolean bwT;
    private JSONObject cHk;
    private boolean eo;
    private List<String> fw;
    public int gb;
    private com.bytedance.sdk.component.id.pFY.gb gq;
    private float id;
    private gq iwK;
    private float ixo;
    private String jK;
    private View kf;
    private float lK;
    private WebViewClient lw;
    private Context nU;
    private Wm oD;
    public int pFY;
    private volatile WebView pn;
    private pFY pst;
    private float rpe;
    private AtomicBoolean vA;

    public interface ax {
        WebView createWebView(Context context, AttributeSet attributeSet, int i);
    }

    public static class gb extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(h.u, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(h.u, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
            return zShouldOverrideUrlLoading;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(final WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (webView == null) {
                return true;
            }
            webView.post(new Runnable() { // from class: com.bytedance.sdk.component.id.cHk.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ViewGroup viewGroup = (ViewGroup) webView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(webView);
                        }
                        webView.destroy();
                    } catch (Exception unused) {
                    }
                }
            });
            return true;
        }
    }

    public interface gq {
    }

    public interface pFY {
    }

    public cHk(Context context) {
        this(gb(context), false);
    }

    private static void ax(Context context) {
    }

    private static Context gb(Context context) {
        return context;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/id/cHk;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        DetectTouchUtils.viewOnTouch(h.u, this, motionEvent);
        return safedk_cHk_dispatchTouchEvent_0bca73c91436d3e436104f72b08ce4a2(motionEvent);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public boolean pFY() {
        return this.eo;
    }

    public void setJavaScriptEnabled(boolean z) {
        try {
            this.pn.getSettings().setJavaScriptEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public cHk(Context context, boolean z) {
        super(gb(context));
        this.Ofk = 0.0f;
        this.id = 0.0f;
        this.LQ = 0L;
        this.Is = 0L;
        this.Rct = 0L;
        this.Db = false;
        this.lK = 20.0f;
        this.ixo = 50.0f;
        this.vA = new AtomicBoolean();
        this.UF = new AtomicBoolean();
        this.Xia = new AtomicBoolean();
        this.nU = context;
        if (z) {
            return;
        }
        try {
            this.pn = gb((AttributeSet) null, 0);
            cHk();
        } catch (Throwable unused) {
        }
        pFY(gb(context));
    }

    private void BPf() {
        if (this.pn == null) {
            return;
        }
        try {
            this.pn.removeJavascriptInterface("searchBoxJavaBridge_");
            this.pn.removeJavascriptInterface("accessibility");
            this.pn.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    private void CJb() {
        try {
            WebSettings settings = this.pn.getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    private void eo() {
        if (this.oD == null) {
            this.Xia.set(false);
            this.oD = new Wm(getContext());
        }
        new Object() { // from class: com.bytedance.sdk.component.id.cHk.1
        };
        this.Xia.set(true);
    }

    private void pFY(Context context) {
        ax(context);
        CJb();
        BPf();
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            WebView.setDataDirectorySuffix(str);
        }
    }

    private void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (!TextUtils.isEmpty(str) && (settings = this.pn.getSettings()) != null) {
                if (Uri.parse(str).getScheme().equalsIgnoreCase("file")) {
                    settings.setJavaScriptEnabled(false);
                } else {
                    settings.setJavaScriptEnabled(true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void setWebViewProvider(ax axVar) {
        Lb = axVar;
    }

    public void Czi() {
        try {
            this.pn.stopLoading();
        } catch (Throwable unused) {
        }
    }

    public void Db() {
        if (this.pn != null) {
            this.pn.onResume();
        }
    }

    public boolean Is() {
        if (this.pn == null) {
            return false;
        }
        try {
            return this.pn.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void LQ() {
        try {
            this.pn.goBack();
        } catch (Throwable unused) {
        }
    }

    public void Ofk() {
        try {
            this.pn.reload();
        } catch (Throwable unused) {
        }
    }

    public void Rct() {
        try {
            this.pn.goForward();
        } catch (Throwable unused) {
        }
    }

    public void YM() {
        if (this.pn == null) {
            return;
        }
        try {
            this.pn.destroy();
        } catch (Throwable unused) {
        }
    }

    public void ZMn() {
        try {
            this.pn.clearView();
        } catch (Throwable unused) {
        }
    }

    public boolean ax() {
        return this.ED;
    }

    public void b_(String str) {
        try {
            this.pn.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    public void cHk() {
        if (this.pn != null) {
            removeAllViews();
            setBackground(null);
            try {
                this.pn.setId(520093704);
            } catch (Throwable unused) {
            }
            addView(this.pn, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.pn == null) {
            return;
        }
        try {
            this.pn.computeScroll();
        } catch (Throwable unused) {
        }
    }

    public void fw() {
        try {
            this.pn.pauseTimers();
        } catch (Throwable unused) {
        }
    }

    public void gb(boolean z, int i, int i2, List<Integer> list, int i3, List<String> list2) {
        if (z && this.pn != null && (this.pn instanceof jK)) {
            this.ZMn = new com.bytedance.sdk.component.id.gb(this.nU, i, i2, list, i3);
            this.fw = list2;
            if (!TextUtils.isEmpty(this.jK)) {
                this.ZMn.gb(this.jK);
            }
            ((jK) this.pn).setTouchListenerProxy(this.ZMn);
            this.YM = this.ZMn.gb();
        }
    }

    public View getArbitrageLoadingView() {
        return this.kf;
    }

    public int getContentHeight() {
        if (this.pn == null) {
            return 0;
        }
        try {
            return this.pn.getContentHeight();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public long getLandingPageClickBegin() {
        return this.Dy;
    }

    public long getLandingPageClickEnd() {
        return this.HzY;
    }

    public com.bytedance.sdk.component.id.pFY.gb getMaterialMeta() {
        return this.gq;
    }

    public String getOriginalUrl() {
        String url;
        if (this.pn == null) {
            return null;
        }
        try {
            String originalUrl = this.pn.getOriginalUrl();
            if (originalUrl != null && originalUrl.startsWith(n.b) && (url = this.pn.getUrl()) != null) {
                if (url.startsWith(AdPayload.FILE_SCHEME)) {
                    return url;
                }
            }
            return originalUrl;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int getProgress() {
        if (this.pn == null) {
            return 0;
        }
        try {
            return this.pn.getProgress();
        } catch (Throwable unused) {
            return 100;
        }
    }

    @Override // android.view.View
    public String getTag() {
        return this.jK;
    }

    public String getUrl() {
        if (this.pn == null) {
            return null;
        }
        try {
            return this.pn.getUrl();
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getUserAgentString() {
        if (this.pn == null) {
            return "";
        }
        try {
            return this.pn.getSettings().getUserAgentString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public WebView getWebView() {
        return this.pn;
    }

    public WebViewClient getWebViewClient() {
        return this.lw;
    }

    public boolean gq() {
        return this.bwT;
    }

    public boolean id() {
        if (this.pn == null) {
            return false;
        }
        try {
            return this.pn.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void jK() {
        try {
            this.pn = gb(this.MW, 0);
            cHk();
            pFY(gb(this.nU));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void kf() {
        if (this.pn == null) {
            return;
        }
        try {
            this.pn.onPause();
        } catch (Throwable unused) {
        }
    }

    public boolean l_() {
        return this.CJb;
    }

    public void pn() {
        try {
            this.pn.clearHistory();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        try {
            this.pn.removeAllViews();
        } catch (Throwable unused) {
        }
    }

    public void setAllowFileAccess(boolean z) {
        try {
            this.pn.getSettings().setAllowFileAccess(z);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        try {
            this.pn.setBackgroundColor(i);
        } catch (Throwable unused) {
        }
    }

    public void setBuiltInZoomControls(boolean z) {
        try {
            this.pn.getSettings().setBuiltInZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setCacheMode(int i) {
        try {
            this.pn.getSettings().setCacheMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setCalculationMethod(int i) {
        this.OR = i;
    }

    public void setDatabaseEnabled(boolean z) {
        try {
            this.pn.getSettings().setDatabaseEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDeepShakeValue(float f) {
        this.rpe = f;
    }

    public void setDefaultFontSize(int i) {
        try {
            this.pn.getSettings().setDefaultFontSize(i);
        } catch (Throwable unused) {
        }
    }

    public void setDefaultTextEncodingName(String str) {
        try {
            this.pn.getSettings().setDefaultTextEncodingName(str);
        } catch (Throwable unused) {
        }
    }

    public void setDisplayZoomControls(boolean z) {
        try {
            this.pn.getSettings().setDisplayZoomControls(z);
        } catch (Throwable unused) {
        }
    }

    public void setDomStorageEnabled(boolean z) {
        try {
            this.pn.getSettings().setDomStorageEnabled(z);
        } catch (Throwable unused) {
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            this.pn.setDownloadListener(downloadListener);
        } catch (Throwable unused) {
        }
    }

    public void setIsPreventTouchEvent(boolean z) {
        this.Db = z;
    }

    public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
        try {
            this.pn.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
        } catch (Throwable unused) {
        }
    }

    public void setLandingPage(boolean z) {
        this.Czi = z;
    }

    public void setLandingPageClickBegin(long j) {
        this.Dy = j;
    }

    public void setLandingPageClickEnd(long j) {
        this.HzY = j;
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
        try {
            this.pn.setLayerType(i, paint);
        } catch (Throwable unused) {
        }
    }

    public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
        try {
            this.pn.getSettings().setLayoutAlgorithm(layoutAlgorithm);
        } catch (Throwable unused) {
        }
    }

    public void setLoadWithOverviewMode(boolean z) {
        try {
            this.pn.getSettings().setLoadWithOverviewMode(z);
        } catch (Throwable unused) {
        }
    }

    public void setLpPreRender(boolean z) {
        this.CJb = z;
    }

    public void setMaterialMeta(com.bytedance.sdk.component.id.pFY.gb gbVar) {
        this.gq = gbVar;
    }

    public void setMixedContentMode(int i) {
        try {
            this.pn.getSettings().setMixedContentMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setNetworkAvailable(boolean z) {
        try {
            this.pn.setNetworkAvailable(z);
        } catch (Throwable unused) {
        }
    }

    public void setOnShakeListener(pFY pfy) {
        this.pst = pfy;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        try {
            this.pn.setOverScrollMode(i);
            super.setOverScrollMode(i);
        } catch (Throwable unused) {
        }
    }

    public void setPreError(boolean z) {
        this.Wm = z;
    }

    public void setPreFinish(boolean z) {
        this.ED = z;
    }

    public void setPreProgressHundred(boolean z) {
        this.bwT = z;
    }

    public void setPreStart(boolean z) {
        this.eo = z;
    }

    public void setRecycler(boolean z) {
        if (this.pn == null || !(this.pn instanceof jK)) {
            return;
        }
        ((jK) this.pn).setRecycler(z);
    }

    public void setShakeValue(float f) {
        this.lK = f;
    }

    public void setSupportZoom(boolean z) {
        try {
            this.pn.getSettings().setSupportZoom(z);
        } catch (Throwable unused) {
        }
    }

    public void setTag(String str) {
        this.jK = str;
        com.bytedance.sdk.component.id.gb gbVar = this.ZMn;
        if (gbVar != null) {
            gbVar.gb(str);
        }
        com.bytedance.sdk.component.id.gq gqVar = this.BPf;
        if (gqVar != null) {
            gqVar.gb(str);
        }
    }

    public void setTouchStateListener(gq gqVar) {
        this.iwK = gqVar;
    }

    public void setUseWideViewPort(boolean z) {
        try {
            this.pn.getSettings().setUseWideViewPort(z);
        } catch (Throwable unused) {
        }
    }

    public void setUserAgentString(String str) {
        try {
            this.pn.getSettings().setUserAgentString(str);
        } catch (Throwable unused) {
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            this.pn.setWebChromeClient(webChromeClient);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            if (webViewClient instanceof gq) {
                setTouchStateListener((gq) webViewClient);
            } else {
                setTouchStateListener(null);
            }
            if (webViewClient == 0) {
                webViewClient = new gb();
            }
            this.lw = webViewClient;
            this.pn.setWebViewClient(new Czi(this.YM, webViewClient, this.fw));
        } catch (Throwable unused) {
        }
    }

    public void setWriggleValue(float f) {
        this.ixo = f;
    }

    private static boolean ax(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ScrollingView");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.core.view.ScrollingView");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public void a_(String str) {
        try {
            setJavaScriptEnabled(str);
            PangleNetworkBridge.webviewLoadUrl(this.pn, str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.vA.set(true);
        if (this.UF.get() && !this.Xia.get()) {
            eo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.vA.set(false);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent viewParentGb;
        try {
            gb(motionEvent);
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            if ((motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 0) && this.Db && (viewParentGb = gb(this)) != null) {
                viewParentGb.requestDisallowInterceptTouchEvent(true);
            }
            return zOnInterceptTouchEvent;
        } catch (Throwable unused) {
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    public boolean safedk_cHk_dispatchTouchEvent_0bca73c91436d3e436104f72b08ce4a2(MotionEvent p0) {
        return super.dispatchTouchEvent(p0);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        try {
            super.setAlpha(f);
            this.pn.setAlpha(f);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        try {
            super.setVisibility(i);
            this.pn.setVisibility(i);
        } catch (Throwable unused) {
        }
    }

    private static boolean pFY(View view) {
        try {
            Class<?> clsLoadClass = view.getClass().getClassLoader().loadClass("android.support.v4.view.ViewPager");
            if (clsLoadClass != null) {
                if (clsLoadClass.isInstance(view)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> clsLoadClass2 = view.getClass().getClassLoader().loadClass("androidx.viewpager.widget.ViewPager");
            if (clsLoadClass2 != null) {
                return clsLoadClass2.isInstance(view);
            }
            return false;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public void gb(int i, long j) {
        if (this.pn == null || !(this.pn instanceof jK)) {
            return;
        }
        this.BPf = new com.bytedance.sdk.component.id.gq(this.nU, this.ZMn, i, j, this);
        if (!TextUtils.isEmpty(this.jK)) {
            this.BPf.gb(this.jK);
        }
        ((jK) this.pn).setTouchListenerProxy(this.BPf);
    }

    public void gb(boolean z, View view) {
        if (z) {
            this.kf = view;
            view.setVisibility(8);
            View view2 = this.kf;
            if (view2 == null || view2.getParent() != null) {
                return;
            }
            addView(this.kf, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private WebView gb(AttributeSet attributeSet, int i) {
        ax axVar = Lb;
        if (axVar != null) {
            return axVar.createWebView(getContext(), attributeSet, i);
        }
        if (attributeSet == null) {
            return new WebView(gb(this.nU));
        }
        return new WebView(gb(this.nU), attributeSet);
    }

    public void gb(String str, Map<String, String> map) {
        try {
            setJavaScriptEnabled(str);
            PangleNetworkBridge.webviewLoadUrl(this.pn, str, map);
        } catch (Throwable unused) {
        }
    }

    public void gb(String str, String str2, String str3, String str4, String str5) {
        try {
            setJavaScriptEnabled(str);
            PangleNetworkBridge.webviewLoadDataWithBaseURL(this.pn, str, str2, str3, str4, str5);
        } catch (Throwable unused) {
        }
    }

    public void gb(boolean z) {
        try {
            this.pn.clearCache(z);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewParent gb(View view) {
        ViewParent parent = view.getParent();
        if ((parent instanceof AbsListView) || (parent instanceof ScrollView) || (parent instanceof HorizontalScrollView) || !(parent instanceof View)) {
            return parent;
        }
        View view2 = (View) parent;
        return (pFY(view2) || ax(view2)) ? parent : gb(view2);
    }

    public void gb(Object obj, String str) {
        try {
            PangleNetworkBridge.webviewAddJavascriptInterface(this.pn, obj, str);
        } catch (Throwable unused) {
        }
    }

    private void gb(MotionEvent motionEvent) {
        if (!this.Czi || this.gq == null) {
            return;
        }
        if ((this.jK == null && this.cHk == null) || motionEvent == null) {
            return;
        }
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.Ofk = motionEvent.getRawX();
                this.id = motionEvent.getRawY();
                this.LQ = System.currentTimeMillis();
                this.cHk = new JSONObject();
                if (this.pn != null) {
                    this.Dy = this.LQ;
                    return;
                }
                return;
            }
            if (action == 1 || action == 3) {
                this.cHk.put("start_x", String.valueOf(this.Ofk));
                this.cHk.put("start_y", String.valueOf(this.id));
                this.cHk.put("offset_x", String.valueOf(motionEvent.getRawX() - this.Ofk));
                this.cHk.put("offset_y", String.valueOf(motionEvent.getRawY() - this.id));
                this.cHk.put("url", String.valueOf(getUrl()));
                this.cHk.put(ViewHierarchyConstants.TAG_KEY, "");
                this.Is = System.currentTimeMillis();
                if (this.pn != null) {
                    this.HzY = this.Is;
                }
                this.cHk.put("down_time", this.LQ);
                this.cHk.put("up_time", this.Is);
                if (com.bytedance.sdk.component.id.gb.gb.gb().pFY() != null) {
                    long j = this.Rct;
                    long j2 = this.LQ;
                    if (j != j2) {
                        this.Rct = j2;
                        com.bytedance.sdk.component.id.gb.gb.gb().pFY().gb(this.gq, this.jK, "in_web_click", this.cHk, this.Is - this.LQ);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
