package com.bytedance.sdk.openadsdk.core.id;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.id.ax;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK extends com.bytedance.sdk.component.id.cHk implements ax.InterfaceC0272ax {
    AtomicBoolean Czi;
    private List<String> Db;
    private String Is;
    private com.bytedance.sdk.openadsdk.core.model.bwT LQ;
    private bwT Ofk;
    private int Rct;
    private long YM;
    AtomicBoolean cHk;
    protected boolean gq;
    private ax id;
    protected boolean jK;
    private int kf;
    private pFY pn;

    public static class gb extends cHk.gb {
        public static final Set<String> gb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.id.jK.gb.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(BrandSafetyUtils.a);
                add(".webp");
            }
        };
        ax.InterfaceC0272ax pFY;

        private void gb(String str) {
            int iLastIndexOf;
            ax.InterfaceC0272ax interfaceC0272ax;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(mo.ono)) > 0) {
                if (!gb.contains(str.substring(iLastIndexOf).toLowerCase()) || (interfaceC0272ax = this.pFY) == null) {
                    return;
                }
                interfaceC0272ax.pFY(str);
            }
        }

        @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(h.u, view, url);
        }

        @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            BrandSafetyUtils.onWebViewPageStarted(h.u, view, url);
        }

        @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/jK$gb;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
            BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
            safedk_jK$gb_onReceivedError_aeb1d43431b9355b99fcec93dc7b30c0(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/jK$gb;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
            BrandSafetyUtils.onWebViewReceivedError(h.u, webView, webResourceRequest, webResourceError);
            safedk_jK$gb_onReceivedError_f2637a3f3cec1a078ec08e08442b3726(webView, webResourceRequest, webResourceError);
        }

        public void safedk_jK$gb_onReceivedError_aeb1d43431b9355b99fcec93dc7b30c0(WebView p0, int p1, String p2, String p3) {
            super.onReceivedError(p0, p1, p2, p3);
        }

        @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/jK$gb;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_jK$gb_shouldOverrideUrlLoading_11354c209bce0a693aee6824cd828f57 = safedk_jK$gb_shouldOverrideUrlLoading_11354c209bce0a693aee6824cd828f57(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str, zSafedk_jK$gb_shouldOverrideUrlLoading_11354c209bce0a693aee6824cd828f57);
            return zSafedk_jK$gb_shouldOverrideUrlLoading_11354c209bce0a693aee6824cd828f57;
        }

        public void safedk_jK$gb_onReceivedError_f2637a3f3cec1a078ec08e08442b3726(WebView p0, WebResourceRequest p1, WebResourceError p2) {
            super.onReceivedError(p0, p1, p2);
            if (p1 == null || p1.getUrl() == null) {
                return;
            }
            gb(p1.getUrl().toString());
        }

        public boolean safedk_jK$gb_shouldOverrideUrlLoading_11354c209bce0a693aee6824cd828f57(WebView p0, String p1) {
            this.pFY.gb(p1);
            return true;
        }

        public gb(ax.InterfaceC0272ax interfaceC0272ax) {
            this.pFY = interfaceC0272ax;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            ax.InterfaceC0272ax interfaceC0272ax = this.pFY;
            if (interfaceC0272ax != null) {
                interfaceC0272ax.gb();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    gb(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                gb(webResourceRequest.getUrl().toString());
            }
        }

        private void gb(String str, int i, String str2) {
            ax.InterfaceC0272ax interfaceC0272ax = this.pFY;
            if (interfaceC0272ax != null) {
                interfaceC0272ax.gb(106, i);
            }
        }
    }

    public interface pFY {
        View gb();

        void gb(int i, int i2);

        void gb(View view, int i);

        void k_();

        View pFY();
    }

    @Override // com.bytedance.sdk.component.id.cHk, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.id.cHk, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static class ax {
        protected int gb = 0;
        private com.bytedance.sdk.openadsdk.core.Rct.cHk pFY = com.bytedance.sdk.openadsdk.core.Rct.cHk.gb();

        public void gb(WebView webView) {
            if (webView != null && this.gb == 0) {
                if (this.pFY == null) {
                    this.pFY = com.bytedance.sdk.openadsdk.core.Rct.cHk.gb();
                }
                this.pFY.gb(webView);
                this.pFY.pFY();
                this.gb = 1;
            }
        }

        public void pFY() {
            gb();
        }

        public void gb(boolean z) {
            com.bytedance.sdk.openadsdk.core.Rct.cHk chk;
            if (this.gb == 1 && z && (chk = this.pFY) != null) {
                chk.ax();
                this.gb = 3;
            }
        }

        public void gb(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.Rct.cHk chk = this.pFY;
            if (chk != null) {
                chk.gb(view, friendlyObstructionPurpose);
            }
        }

        public void gb() {
            com.bytedance.sdk.openadsdk.core.Rct.cHk chk;
            int i = this.gb;
            if (i != 0 && i != 4 && (chk = this.pFY) != null) {
                chk.gq();
            }
            this.gb = 4;
            this.pFY = null;
        }
    }

    private void eo() {
        if (this.Db == null) {
            com.bytedance.sdk.openadsdk.gq.ax.pFY(this.LQ, this.Is, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.id.jK.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (jK.this.Db != null && jK.this.Czi.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = jK.this.Db.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.gq.ax.pFY(jK.this.LQ, jK.this.Is, "dsp_html_error_url", jSONObject);
                            jK.this.Db = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    public void BPf() {
        pFY pfy = this.pn;
        if (pfy != null) {
            pfy.k_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.YM);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.LQ, this.Is, "render_html_success", jSONObject);
    }

    public void CJb() {
        this.cHk.set(false);
        String strZAq = this.LQ.zAq();
        if (TextUtils.isEmpty(strZAq)) {
            return;
        }
        String strGb = com.bytedance.sdk.openadsdk.core.Rct.jK.gb(strZAq);
        String str = TextUtils.isEmpty(strGb) ? strZAq : strGb;
        this.Rct = 0;
        gb(null, str, "text/html", "UTF-8", null);
        this.YM = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.component.id.cHk
    public void YM() {
        this.id.pFY();
        super.YM();
    }

    @Override // com.bytedance.sdk.component.id.cHk, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.id.gb();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.kf / 100.0f);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.LQ, this.Is, "load_rate", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.ax.InterfaceC0272ax
    public void pFY(String str) {
        if (this.Db == null) {
            this.Db = new ArrayList();
        }
        this.Db.add(str);
    }

    public jK(Context context) {
        super(context);
        this.gq = false;
        this.jK = false;
        this.cHk = new AtomicBoolean(false);
        this.Czi = new AtomicBoolean(false);
        this.Rct = 0;
    }

    @Override // com.bytedance.sdk.component.id.cHk, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.gq) {
            this.id.gb(getWebView());
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.jK = z;
        this.id.gb(z);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, pFY pfy, String str) {
        this.pn = pfy;
        this.LQ = bwt;
        this.Is = str;
        this.id = new ax();
        this.Ofk = new bwT(getContext());
        setWebViewClient(new gb(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.id.jK.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                jK.this.kf = i;
                super.onProgressChanged(webView, i);
                if (i >= 100) {
                    jK.this.gb();
                }
            }
        });
        com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.id.jK.2
            @Override // java.lang.Runnable
            public void run() {
                WebView webView = jK.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.id.jK.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/id/jK$2$1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                            CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                            return safedk_jK$2$1_onTouch_80c84d8ab1923188061a4b283fafb881(view, motionEvent);
                        }

                        public boolean safedk_jK$2$1_onTouch_80c84d8ab1923188061a4b283fafb881(View p0, MotionEvent p1) {
                            jK.this.Ofk.onTouchEvent(p1);
                            return false;
                        }
                    });
                }
            }
        });
    }

    public void gb(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.id.gb(view, friendlyObstructionPurpose);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.ax.InterfaceC0272ax
    public void gb(String str) {
        String strPFY;
        boolean zGb;
        View view;
        if (TextUtils.isEmpty(str) || this.LQ == null || !this.Ofk.pFY()) {
            return;
        }
        int iGb = iwK.gb(this.Is);
        View view2 = null;
        if (com.bytedance.sdk.component.utils.fw.gb(str) || !(this.LQ.FB() == null || TextUtils.isEmpty(this.LQ.FB().gb()))) {
            strPFY = str;
        } else {
            com.bytedance.sdk.openadsdk.core.model.Db db = new com.bytedance.sdk.openadsdk.core.model.Db();
            db.gb(str);
            this.LQ.gb(db);
            strPFY = null;
        }
        this.LQ.ax(true);
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.LQ;
        if (bwt == null || bwt.FB() == null || TextUtils.isEmpty(this.LQ.FB().gb())) {
            zGb = false;
        } else {
            zGb = UF.gb(getContext(), this.LQ, iGb, this.Is, true, (Map<String, Object>) null);
            if (!zGb && !TextUtils.isEmpty(this.LQ.FB().pFY())) {
                strPFY = this.LQ.FB().pFY();
                com.bytedance.sdk.openadsdk.gq.ax.gb(this.LQ, this.Is, "open_fallback_url", (Map<String, Object>) null);
            }
        }
        String str2 = strPFY;
        if (!zGb) {
            if (TextUtils.isEmpty(str2)) {
                return;
            } else {
                UF.gb(getContext(), this.LQ, iGb, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.ax.gb) null, this.Is, true, str2);
            }
        }
        if (this.Ofk != null) {
            pFY pfy = this.pn;
            if (pfy != null) {
                View viewGb = pfy.gb();
                View viewPFY = this.pn.pFY();
                this.pn.gb(this, 2);
                view2 = viewPFY;
                view = viewGb;
            } else {
                view = null;
            }
            com.bytedance.sdk.openadsdk.core.model.Rct rctGb = this.Ofk.gb(getContext(), view2, view);
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            com.bytedance.sdk.openadsdk.gq.ax.gb("click", this.LQ, rctGb, this.Is, true, (Map<String, Object>) map, this.Ofk.pFY() ? 1 : 2);
        }
        bwT bwt2 = this.Ofk;
        if (bwt2 != null) {
            bwt2.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.ax.InterfaceC0272ax
    public void gb(int i, int i2) {
        pFY pfy = this.pn;
        if (pfy != null) {
            pfy.gb(i, i2);
        }
        this.Rct = i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i2);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.YM);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.LQ, this.Is, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.ax.InterfaceC0272ax
    public void gb() {
        if (this.cHk.compareAndSet(false, true)) {
            this.gq = true;
            this.id.gb(getWebView());
            this.id.gb(this.jK);
            BPf();
            eo();
        }
    }
}
