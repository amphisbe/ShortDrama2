package com.bytedance.sdk.openadsdk.core.model;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class CJb implements Handler.Callback {
    private AtomicBoolean Ah;
    private TextView BPf;
    private com.bytedance.sdk.openadsdk.core.widget.ZMn CJb;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk Cp;
    final bwT Czi;
    com.bytedance.sdk.openadsdk.core.pFY.gb Db;
    private nU ED;
    private com.bytedance.sdk.openadsdk.common.gq HMo;
    private boolean HzY;
    ObjectAnimator Is;
    private ValueAnimator KiD;
    private pFY Kj;
    ValueAnimator LQ;
    private boolean Lb;
    private String MW;
    private long OR;
    FrameLayout Ofk;
    private String QLD;
    ax.gb Rct;
    private LinearLayout.LayoutParams TXb;
    private int UF;
    private com.bytedance.sdk.openadsdk.core.id.CJb VsY;
    private FrameLayout Wm;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk Xia;
    private View YM;
    private View ZMn;
    TextView ax;
    private com.bytedance.sdk.component.id.cHk bwT;
    RelativeLayout cHk;
    private int cP;
    private TextView eo;
    private TextView fw;
    ImageView gb;
    FrameLayout gq;
    ObjectAnimator id;
    private com.bytedance.sdk.openadsdk.gq.Rct iwK;
    private View ixo;
    View jK;
    private com.bytedance.sdk.openadsdk.core.widget.gb.jK jnv;
    private com.bytedance.sdk.openadsdk.core.jK.gq jtD;
    private Handler kf;
    private View lK;
    private com.bytedance.sdk.openadsdk.common.Rct lw;
    private final com.bytedance.sdk.openadsdk.core.Db.gq.pFY nU;
    private final Activity oD;
    FrameLayout pFY;
    com.bytedance.sdk.openadsdk.core.pFY.pFY pn;
    private ImageView rpe;
    private com.bytedance.sdk.openadsdk.core.widget.ZMn sF;
    private FrameLayout tR;
    private final View vA;
    private ILoader we;
    private int xQf;
    private final AtomicBoolean pst = new AtomicBoolean(false);
    private final AtomicBoolean Dy = new AtomicBoolean(false);
    private volatile int td = 0;
    private volatile int Bn = 0;
    private volatile int ChH = 0;
    private float sNp = -1.0f;
    private final AtomicBoolean FR = new AtomicBoolean(false);
    private long wQM = -1;
    private final AtomicBoolean WM = new AtomicBoolean(false);

    public static class pFY implements com.bytedance.sdk.openadsdk.gq.Is {
        private final String ax;
        private final int gb;
        private final WeakReference<CJb> gq;
        private final bwT pFY;

        @Override // com.bytedance.sdk.openadsdk.gq.Is
        public void gb(int i) {
            CJb cJb = this.gq.get();
            if (cJb != null) {
                ax.gb.gb(this.gb, cJb.ChH, cJb.Bn, cJb.td - cJb.Bn, this.pFY, this.ax, i);
            }
        }

        public pFY(int i, bwT bwt, String str, CJb cJb) {
            this.gb = i;
            this.pFY = bwt;
            this.ax = str;
            this.gq = new WeakReference<>(cJb);
        }
    }

    public static /* synthetic */ int Rct(CJb cJb) {
        int i = cJb.td;
        cJb.td = i + 1;
        return i;
    }

    public static /* synthetic */ int kf(CJb cJb) {
        int i = cJb.ChH;
        cJb.ChH = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pFY(int i) {
        return i == 1 || i == 2 || i == 4 || i == 5;
    }

    public static /* synthetic */ int pn(CJb cJb) {
        int i = cJb.Bn;
        cJb.Bn = i + 1;
        return i;
    }

    public static class gb implements com.bytedance.sdk.component.jK.Ofk {
        @Override // com.bytedance.sdk.component.jK.Ofk
        public Bitmap gb(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.gq.gb.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), bitmap, 25);
        }
    }

    public CJb(Activity activity, final bwT bwt, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, View view) {
        this.oD = activity;
        this.Czi = bwt;
        this.MW = str;
        this.nU = pfy;
        this.vA = view;
        this.UF = iwK.gb(str);
        if (bwt != null) {
            this.QLD = bwt.GUg();
        }
        if (!TextUtils.isEmpty(this.QLD)) {
            this.we = com.bytedance.sdk.openadsdk.Czi.pFY.gb().pFY();
            int iGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.we, this.QLD);
            this.cP = iGb;
            this.xQf = iGb > 0 ? 2 : 0;
        }
        boolean zGq = gq(bwt);
        boolean zJK = jK(bwt);
        boolean zPFY = pFY(bwt);
        if (zPFY) {
            this.MW = "landingpage_split_screen";
        } else if (zGq) {
            this.MW = "landingpage_direct";
        } else if (zJK) {
            this.MW = "aggregate_page";
        } else if (ax(bwt)) {
            this.MW = "landingpage_split_ceiling";
        }
        this.Db = new com.bytedance.sdk.openadsdk.core.pFY.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), bwt, this.MW, iwK.gb(str));
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        this.Db.gb(map);
        View viewFindViewById = activity.findViewById(R.id.content);
        this.Db.gb(viewFindViewById);
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy2 = new com.bytedance.sdk.openadsdk.core.pFY.pFY(activity, bwt, this.MW, iwK.gb(str), true) { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.1
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY
            public boolean gb(Rct rct, Map<String, Object> map2) {
                if (CJb.Ofk(bwt) && CJb.this.jnv != null) {
                    CJb.this.jnv.gb(rct);
                    CJb.this.jnv.gb(map2);
                    if (CJb.Czi(CJb.this.Czi) || CJb.this.HzY) {
                        return true;
                    }
                }
                return super.gb(rct, map2);
            }
        };
        this.pn = pfy2;
        pfy2.gb(map);
        this.pn.gb(viewFindViewById);
        this.Ofk = frameLayout;
        if (zPFY || zGq || zJK) {
            try {
                this.kf = new Handler(Looper.getMainLooper(), this);
            } catch (Exception unused) {
                return;
            }
        }
        if (!zGq && !zJK) {
            return;
        }
        Handler handler = this.kf;
        handler.sendMessage(handler.obtainMessage(100, 0, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean BPf() {
        return bwT.jK(this.Czi);
    }

    private void CJb() {
        com.bytedance.sdk.component.id.cHk chk = this.bwT;
        if (chk == null || chk.getWebView() == null) {
            return;
        }
        this.td = this.bwT.gb;
        this.Bn = this.bwT.pFY;
        this.ChH = this.bwT.ax;
        if (this.bwT.pFY()) {
            this.nU.YM();
            this.OR = System.currentTimeMillis();
        }
        if (this.bwT.gq()) {
            Db();
        }
        if (this.bwT.ax()) {
            Db();
            int iGb = iwK.gb(this.bwT.getWebView());
            pFY pfy = this.Kj;
            if (pfy != null) {
                pfy.gb(iGb != 1 ? 0 : 1);
            }
        }
    }

    public static boolean Czi(bwT bwt) {
        return (bwt == null || bwt.XuB() == 1 || !Ofk(bwt)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Db() {
        if (this.pst.get() || this.Dy.get()) {
            return;
        }
        this.pst.set(true);
        long jElapsedRealtime = this.wQM == -1 ? 0L : SystemClock.elapsedRealtime() - this.wQM;
        if (ax(this.Czi)) {
            com.bytedance.sdk.openadsdk.gq.ax.ax(this.Czi, this.MW, jElapsedRealtime);
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(this.Czi, this.MW, System.currentTimeMillis() - this.OR, true);
        pn();
    }

    private void Is() {
        CJb cJb;
        com.bytedance.sdk.component.id.cHk chk = this.bwT;
        if (chk == null || chk.getWebView() == null) {
            cJb = this;
        } else {
            com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb()).gb(false).pFY(false).gb(this.bwT.getWebView());
            com.bytedance.sdk.component.id.cHk chk2 = this.bwT;
            if (chk2 != null && chk2.getWebView() != null) {
                this.Kj = new pFY(this.cP, this.Czi, this.MW, this);
                if (this.bwT.l_() && (this.bwT.getWebViewClient() instanceof com.bytedance.sdk.openadsdk.core.widget.gb.jK)) {
                    com.bytedance.sdk.openadsdk.gq.Rct rctPFY = ((com.bytedance.sdk.openadsdk.core.widget.gb.jK) this.bwT.getWebViewClient()).pFY();
                    this.iwK = rctPFY;
                    if (rctPFY != null) {
                        rctPFY.gb(this.Kj);
                        this.iwK.pFY(true);
                    }
                } else {
                    this.iwK = new com.bytedance.sdk.openadsdk.gq.Rct(this.Czi, this.bwT.getWebView(), this.Kj, this.xQf).pFY(true);
                }
                this.iwK.gb(this.MW);
                com.bytedance.sdk.openadsdk.common.gq gqVarGb = iwK.gb(this.Czi, this.bwT, this.oD, this.MW);
                this.HMo = gqVarGb;
                if (gqVarGb != null) {
                    gqVarGb.gb(this.MW);
                }
                iwK.gb(this.Czi, this.bwT);
            }
            Rct();
            if (this.bwT.l_()) {
                CJb();
            }
            this.bwT.setLandingPage(true);
            this.bwT.setTag(this.MW);
            this.bwT.setMaterialMeta(this.Czi.ZLy());
            cJb = this;
            com.bytedance.sdk.openadsdk.core.widget.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.widget.gb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb(), this.ED, this.Czi.yP(), this.HMo, this.iwK, true) { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.12
                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(h.u, view, url);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$12;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
                    BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
                    safedk_CJb$12_onPageStarted_abb310f3f4293f86f3eb4f9653eeb341(webView, str, bitmap);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$12;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                    BrandSafetyUtils.onWebViewReceivedError(h.u, webView, i, str, str2);
                    safedk_CJb$12_onReceivedError_e9fcc8fcd89aed5d02b46ed57fa7690f(webView, i, str, str2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$12;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_CJb$12_shouldInterceptRequest_35c1b2169344d57eef603144f1a719b5(webView, str));
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$12;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                    boolean zSafedk_CJb$12_shouldOverrideUrlLoading_1441a5a8d13e3dd2ee1ed8f920624352 = safedk_CJb$12_shouldOverrideUrlLoading_1441a5a8d13e3dd2ee1ed8f920624352(webView, str);
                    BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str, zSafedk_CJb$12_shouldOverrideUrlLoading_1441a5a8d13e3dd2ee1ed8f920624352);
                    return zSafedk_CJb$12_shouldOverrideUrlLoading_1441a5a8d13e3dd2ee1ed8f920624352;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        CJb.this.kf();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                public WebResourceResponse safedk_CJb$12_shouldInterceptRequest_35c1b2169344d57eef603144f1a719b5(WebView p0, String p1) {
                    try {
                        if (TextUtils.isEmpty(CJb.this.QLD)) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                        CJb.Rct(CJb.this);
                        WebResourceResponseModel webResourceResponseModelGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(CJb.this.we, CJb.this.QLD, p1);
                        if (webResourceResponseModelGb != null && webResourceResponseModelGb.getWebResourceResponse() != null) {
                            CJb.pn(CJb.this);
                            return webResourceResponseModelGb.getWebResourceResponse();
                        }
                        if (webResourceResponseModelGb != null && webResourceResponseModelGb.getMsg() == 2) {
                            CJb.kf(CJb.this);
                        }
                        return super.shouldInterceptRequest(p0, p1);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.CJb.gb("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(p0, p1);
                    }
                }

                public boolean safedk_CJb$12_shouldOverrideUrlLoading_1441a5a8d13e3dd2ee1ed8f920624352(WebView p0, String p1) {
                    if (!CJb.ax(CJb.this.Czi) || iwK.gb(p0) != 1) {
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                    Intent intent = new Intent(CJb.this.oD, (Class<?>) TTCeilingLandingPageActivity.class);
                    CJb.this.Czi.jK(p1);
                    intent.putExtra("meta_index", com.bytedance.sdk.openadsdk.core.ixo.gb().gb(CJb.this.Czi));
                    com.bytedance.sdk.component.utils.pFY.gb(this.jK, intent, null);
                    return true;
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    CJb.this.Db();
                }

                public void safedk_CJb$12_onPageStarted_abb310f3f4293f86f3eb4f9653eeb341(WebView p0, String p1, Bitmap p2) {
                    super.onPageStarted(p0, p1, p2);
                    CJb.this.nU.YM();
                    CJb.this.OR = System.currentTimeMillis();
                    if (CJb.pFY(CJb.this.Czi) && CJb.this.kf != null && !bwT.jK(CJb.this.Czi)) {
                        CJb.this.kf.sendEmptyMessageDelayed(101, 2000L);
                    }
                }

                public void safedk_CJb$12_onReceivedError_e9fcc8fcd89aed5d02b46ed57fa7690f(WebView p0, int p1, String p2, String p3) {
                    boolean z;
                    boolean z2;
                    super.onReceivedError(p0, p1, p2, p3);
                    String strGq = com.bytedance.sdk.openadsdk.core.widget.gb.jK.gq(p3);
                    boolean z3 = false;
                    if (this.Czi != null) {
                        if (p0 != null && p3 != null && p3.equals(p0.getUrl())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.Czi.gb(p0, p1, p2, p3, com.bytedance.sdk.openadsdk.core.widget.gb.jK.gq(p3), z2);
                    }
                    if (strGq != null && strGq.startsWith("image")) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (strGq != null && strGq.startsWith(n.d)) {
                        z3 = true;
                    }
                    if (!z && !z3 && !CJb.this.pst.get()) {
                        CJb.this.kf();
                    }
                }
            };
            cJb.jnv = jKVar;
            cJb.bwT.setWebViewClient(jKVar);
            cJb.jnv.gb(cJb.Czi);
            cJb.jnv.gb(cJb.MW);
            cJb.jnv.gb(cJb.nU);
            cJb.bwT.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(cJb.ED, cJb.iwK, cJb.HMo) { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.13
                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (CJb.this.oD != null && !CJb.this.oD.isFinishing() && i == 100) {
                        CJb.this.Db();
                    }
                    if (CJb.this.lw != null) {
                        CJb.this.lw.gb(i);
                    }
                }
            });
            if (cJb.Xia == null) {
                cJb.Xia = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), cJb.MW);
            }
            cJb.bwT.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.14
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (CJb.this.Xia != null) {
                        CJb.this.Xia.ax(CJb.this.Czi);
                    }
                }
            });
            com.bytedance.sdk.component.id.cHk chk3 = cJb.bwT;
            chk3.setUserAgentString(com.bytedance.sdk.openadsdk.utils.BPf.gb(chk3.getWebView(), BuildConfig.VERSION_CODE));
            cJb.bwT.setMixedContentMode(0);
            cJb.bwT.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.15
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (CJb.this.iwK != null) {
                        CJb.this.iwK.pFY(i2);
                    }
                }
            });
            cJb.bwT.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.16
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$16;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                    return safedk_CJb$16_onTouch_6c352e1d1f6e932788781833616999c4(view, motionEvent);
                }

                public boolean safedk_CJb$16_onTouch_6c352e1d1f6e932788781833616999c4(View p0, MotionEvent p1) {
                    if (CJb.this.id()) {
                        int action = p1.getAction();
                        if (action == 0) {
                            CJb.this.sNp = p1.getY();
                        } else if (action == 1) {
                            if (Lb.gb(CJb.this.sNp, p1.getY(), CJb.this.oD)) {
                                CJb.this.gb(5);
                            }
                        } else if (action == 2) {
                            p1.setAction(3);
                        }
                    }
                    if ((!CJb.this.HzY || CJb.Ofk(CJb.this.Czi)) && !CJb.jK(CJb.this.Czi)) {
                        CJb.this.pn.onTouch(p0, p1);
                    }
                    if ((!CJb.this.HzY || CJb.Ofk(CJb.this.Czi)) && !CJb.jK(CJb.this.Czi) && p1.getAction() == 1 && CJb.this.pn.Czi()) {
                        View p02 = CJb.this.bwT.getWebView();
                        p02.performClick();
                        CJb.this.HzY = true;
                    }
                    if (CJb.this.iwK != null) {
                        CJb.this.iwK.gb(p1);
                    }
                    if (CJb.this.HMo == null) {
                        return false;
                    }
                    CJb.this.HMo.gb(p1);
                    return false;
                }
            });
            cJb.bwT.getWebView().setOnClickListener(cJb.pn);
            com.bytedance.sdk.openadsdk.gq.ax.gb(cJb.Czi, cJb.MW, cJb.xQf);
            if (!cJb.bwT.l_()) {
                com.bytedance.sdk.openadsdk.utils.eo.gb(cJb.bwT, cJb.Czi.zC());
            }
            cJb.Lb = true;
        }
        com.bytedance.sdk.component.id.cHk chk4 = cJb.bwT;
        if (chk4 == null || cJb.lw == null || chk4.ax()) {
            return;
        }
        cJb.lw.gb();
    }

    public static boolean LQ(bwT bwt) {
        return (bwt == null || !com.bytedance.sdk.openadsdk.core.ZMn.gq().BPf() || !bwt.bWe() || pFY(bwt) || gq(bwt) || jK(bwt)) ? false : true;
    }

    public static boolean Ofk(bwT bwt) {
        if (bwt != null) {
            return bwt.HMo() == 19 || bwt.HMo() == 20;
        }
        return false;
    }

    private void Rct() {
        nU nUVar = new nU(this.oD);
        this.ED = nUVar;
        nUVar.gb(this.nU);
        this.ED.pFY(this.bwT).gb(com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(this.Czi)).ax(this.Czi.yP()).gq(this.Czi.Ii()).gb(this.Czi).pFY(jK(this.Czi) ? this.UF : -1).gb(this.Czi.SJ()).pFY(this.MW).jK(this.Czi.YsS()).gb(this.bwT).gb(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.17
            @Override // com.bytedance.sdk.openadsdk.core.widget.jK
            public void gb() {
                if (CJb.jK(CJb.this.Czi) && (CJb.this.oD instanceof com.bytedance.sdk.openadsdk.core.Db.gq.pFY)) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gq.pFY) CJb.this.oD).e_();
                } else if (CJb.this.jnv != null) {
                    CJb.this.jnv.ax();
                }
            }
        });
    }

    private void YM() {
        if ((gq(this.Czi) || jK(this.Czi)) && (this.oD instanceof com.bytedance.sdk.openadsdk.core.Db.gq.pFY)) {
            this.nU.YM();
            this.nU.ZMn();
        }
    }

    private void ZMn() {
        com.bytedance.sdk.openadsdk.common.Is loadingStyle;
        com.bytedance.sdk.openadsdk.common.Rct rct = this.lw;
        if (rct != null && (loadingStyle = rct.getLoadingStyle()) != null) {
            this.sF = loadingStyle.pFY();
            this.Cp = loadingStyle.ax();
        }
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = this.jtD;
        if (gqVar != null) {
            gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_CJb$3_onClick_9f1e8c9ed298b3395c7566fb63166f2c(view);
                }

                public void safedk_CJb$3_onClick_9f1e8c9ed298b3395c7566fb63166f2c(View p0) {
                    View p02 = CJb.this.jtD;
                    if (p02.getTag() != null) {
                        View p03 = CJb.this.jtD;
                        if (p03.getTag().equals(1)) {
                            CJb.this.gb(3);
                            return;
                        }
                        View p04 = CJb.this.jtD;
                        if (p04.getTag().equals(2)) {
                            CJb.this.gb(4);
                        }
                    }
                }
            });
        }
    }

    public static boolean cHk(bwT bwt) {
        return gq(bwt) && !id(bwt);
    }

    private void fw() {
        if (gq()) {
            this.lK.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.rpe, "translationY", 16.0f, 0.0f).setDuration(500L);
            this.id = duration;
            duration.setRepeatMode(2);
            this.id.setRepeatCount(-1);
            this.id.start();
            this.lK.setClickable(true);
            this.lK.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.5
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$5;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                    return safedk_CJb$5_onTouch_a7730b0a00aad1efb3bb9a6f963606f5(view, motionEvent);
                }

                public boolean safedk_CJb$5_onTouch_a7730b0a00aad1efb3bb9a6f963606f5(View p0, MotionEvent p1) {
                    if (!CJb.this.HzY) {
                        CJb.this.pn.onTouch(p0, p1);
                    }
                    if (p1.getAction() != 3 && p1.getAction() != 1) {
                        return false;
                    }
                    CJb.this.LQ = ObjectAnimator.ofFloat(this, "timeSlide", 0.0f, 1.0f);
                    CJb.this.LQ.setDuration(200L);
                    CJb.this.LQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.5.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) CJb.this.Wm.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            CJb.this.gb((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            CJb.this.Wm.setLayoutParams(layoutParams);
                        }
                    });
                    if (CJb.this.pn.Czi()) {
                        View p02 = CJb.this.lK;
                        p02.performClick();
                        CJb.this.HzY = true;
                    }
                    CJb.this.LQ.start();
                    View p03 = CJb.this.lK;
                    p03.setVisibility(8);
                    return true;
                }
            });
            this.lK.setOnClickListener(this.pn);
        }
        if (!BPf()) {
            this.Ofk.setVisibility(8);
            this.pFY.setVisibility(0);
            this.gb.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.gb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$6;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_CJb$6_onClick_34bb75364886b6607c4bced15acffab3(view);
                }

                public void safedk_CJb$6_onClick_34bb75364886b6607c4bced15acffab3(View p0) {
                    CJb cJb = CJb.this;
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(cJb.Czi, cJb.MW);
                }
            });
            bwT bwt = this.Czi;
            if (bwt != null && bwt.lbW() != null && this.Czi.lbW().size() > 0 && this.Czi.lbW().get(0) != null && !TextUtils.isEmpty(this.Czi.lbW().get(0).gb())) {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.Czi.lbW().get(0), this.gb, this.Czi, new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.7
                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(com.bytedance.sdk.component.jK.Is is) {
                        if (CJb.this.kf != null) {
                            CJb.this.kf.removeMessages(101);
                        }
                    }

                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(int i, String str, @Nullable Throwable th) {
                        if (CJb.this.kf != null) {
                            CJb.this.kf.removeMessages(101);
                        }
                        CJb.this.LQ();
                    }
                });
            }
        }
        try {
            String strGb = this.Czi.lbW().get(0).gb();
            com.bytedance.sdk.openadsdk.id.gq.gb().gb(strGb).gb(this.Czi.lbW().get(0).pFY()).pFY(this.Czi.lbW().get(0).ax()).jK(Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb())).gq(Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb())).ax(1).gb(new gb()).gb(new com.bytedance.sdk.openadsdk.id.pFY(this.Czi, strGb, new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.8
                @Override // com.bytedance.sdk.component.jK.YM
                public void gb(int i, String str, @Nullable Throwable th) {
                }

                @Override // com.bytedance.sdk.component.jK.YM
                public void gb(com.bytedance.sdk.component.jK.Is is) {
                    Drawable bitmapDrawable;
                    try {
                        Object objPFY = is.pFY();
                        if (objPFY != null && is.ax() != null) {
                            if (objPFY instanceof Bitmap) {
                                bitmapDrawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources(), (Bitmap) objPFY);
                            } else if (objPFY instanceof Drawable) {
                                if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                                    ILil.IL1Iii(objPFY).start();
                                }
                                bitmapDrawable = (Drawable) objPFY;
                            } else {
                                bitmapDrawable = null;
                            }
                            if (!CJb.this.BPf()) {
                                CJb.this.pFY.setBackground(bitmapDrawable);
                                return;
                            }
                            CJb.this.gq.setBackground(bitmapDrawable);
                            View viewKf = CJb.this.nU.kf();
                            if (viewKf == null || !(viewKf.getParent() instanceof View)) {
                                return;
                            }
                            ((View) viewKf.getParent()).setBackground(bitmapDrawable);
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    public static boolean id(bwT bwt) {
        return bwt != null && bwt.HMo() == 19;
    }

    public static boolean jK(bwT bwt) {
        return bwt != null && bwt.HMo() == 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf() {
        LinearLayout.LayoutParams layoutParams;
        if (this.pst.get()) {
            return;
        }
        YM();
        this.Dy.set(true);
        this.nU.Is();
        com.bytedance.sdk.openadsdk.common.Rct rct = this.lw;
        if (rct != null) {
            rct.pFY();
        }
        if (jK(this.Czi)) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.Czi, this.MW, "show_agg_backup");
            View view = this.ZMn;
            if (view != null) {
                view.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.ZMn.getLayoutParams();
                layoutParams2.addRule(13);
                layoutParams2.addRule(10, 0);
                this.ZMn.setLayoutParams(layoutParams2);
                RelativeLayout relativeLayout = this.cHk;
                if (relativeLayout != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/model/CJb$2;->onClick(Landroid/view/View;)V");
                            CreativeInfoManager.onViewClicked(h.u, view2);
                            safedk_CJb$2_onClick_8747377fbb9a485f0550ef736baa550e(view2);
                        }

                        public void safedk_CJb$2_onClick_8747377fbb9a485f0550ef736baa550e(View p0) {
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        this.YM.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.YM.getLayoutParams();
        layoutParams3.addRule(13);
        layoutParams3.addRule(10, 0);
        this.YM.setLayoutParams(layoutParams3);
        if (this.Czi.SMs() != null && !TextUtils.isEmpty(this.Czi.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.Czi.SMs().gb(), this.Czi.SMs().pFY(), this.Czi.SMs().ax(), this.CJb, this.Czi);
        }
        this.fw.setText(this.Czi.Bt());
        this.BPf.setText(this.Czi.Iye());
        if (this.eo != null) {
            pFY();
            this.eo.setClickable(true);
            this.eo.setOnClickListener(this.Db);
            this.eo.setOnTouchListener(this.Db);
        }
        if (!ax(this.Czi) || (layoutParams = this.TXb) == null) {
            return;
        }
        if (layoutParams.weight < 30.0f) {
            ax(8);
        } else {
            ax(0);
        }
    }

    private void pn() {
        this.cHk.setVisibility(8);
        if (gq(this.Czi) || jK(this.Czi) || !gq() || ax(this.Czi)) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "timeVisible", 0.0f, 1.0f);
        this.Is = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(100L);
        this.Is.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.18
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) CJb.this.Wm.getLayoutParams();
                layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                CJb.this.gb((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                CJb.this.Wm.setLayoutParams(layoutParams);
            }
        });
        this.Is.start();
    }

    public void ax() {
        if (BPf()) {
            try {
                String strLQ = this.Czi.hZZ().LQ();
                com.bytedance.sdk.openadsdk.id.gq.gb().gb(strLQ).gb(this.Czi.hZZ().ax()).pFY(this.Czi.hZZ().pFY()).jK(Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb())).gq(Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb())).ax(2).gb(new gb()).gb(new com.bytedance.sdk.openadsdk.id.pFY(this.Czi, strLQ, new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.4
                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(com.bytedance.sdk.component.jK.Is is) {
                        try {
                            Object objPFY = is.pFY();
                            if (objPFY != null && is.ax() != null) {
                                BitmapDrawable bitmapDrawable = objPFY instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources(), (Bitmap) objPFY) : null;
                                View viewKf = CJb.this.nU.kf();
                                if (bitmapDrawable == null || viewKf == null || !(viewKf.getParent() instanceof View)) {
                                    return;
                                }
                                ((View) viewKf.getParent()).setBackground(bitmapDrawable);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.CJb.ax("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    public boolean gq() {
        return this.Czi.ZU() == 15 || this.Czi.ZU() == 16;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        bwT bwt;
        bwT bwt2;
        int i = message.what;
        if (i == 100) {
            int i2 = message.arg1;
            long jGq = (!gq(this.Czi) || (bwt2 = this.Czi) == null || bwt2.BPf() == null) ? (!jK(this.Czi) || (bwt = this.Czi) == null || bwt.BPf() == null) ? 20L : this.Czi.BPf().gq() : this.Czi.BPf().pFY();
            ax.gb gbVar = this.Rct;
            if (gbVar != null) {
                gbVar.gb(((long) i2) * 1000, jGq * 1000);
            }
            long j = i2;
            if (j >= jGq) {
                ax.gb gbVar2 = this.Rct;
                if (gbVar2 != null) {
                    gbVar2.gb(jGq * 1000, 100);
                }
            } else if (j < jGq && this.kf != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                messageObtain.arg1 = i2 + 1;
                this.kf.sendMessageDelayed(messageObtain, 1000L);
            }
        } else if (i == 101) {
            LQ();
        }
        return true;
    }

    public void cHk() {
        com.bytedance.sdk.component.id.cHk chk;
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.iwK;
        if (rct != null && (chk = this.bwT) != null) {
            rct.gb(chk);
        }
        Handler handler = this.kf;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        ValueAnimator valueAnimator = this.KiD;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.KiD.cancel();
        }
        ValueAnimator valueAnimator2 = this.LQ;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.LQ.cancel();
        }
        ObjectAnimator objectAnimator = this.Is;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.Is.cancel();
        }
        com.bytedance.sdk.openadsdk.common.Rct rct2 = this.lw;
        if (rct2 != null) {
            rct2.pFY();
        }
        ObjectAnimator objectAnimator2 = this.id;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        com.bytedance.sdk.component.id.cHk chk2 = this.bwT;
        if (chk2 != null) {
            Xia.gb(chk2.getWebView());
        }
        this.bwT = null;
        nU nUVar = this.ED;
        if (nUVar != null) {
            nUVar.Rct();
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct3 = this.iwK;
        if (rct3 != null) {
            rct3.gq(true);
        }
        if (!TextUtils.isEmpty(this.QLD) && this.Lb) {
            ax.gb.gb(this.Bn, this.td, this.Czi);
        }
        com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.we);
    }

    public boolean id() {
        AtomicBoolean atomicBoolean;
        return (!ax(this.Czi) || (atomicBoolean = this.Ah) == null || atomicBoolean.get()) ? false : true;
    }

    public void jK() {
        FrameLayout frameLayout = this.Wm;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.ixo;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public static boolean gq(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        if (id(bwt)) {
            return true;
        }
        return bwt.Kq() == 3 && bwt.HMo() == 5 && !ixo.pFY(bwt) && (bwt.wIH() == 0.0f || bwt.wIH() == 100.0f);
    }

    public void Czi() {
        nU nUVar = this.ED;
        if (nUVar != null) {
            nUVar.Is();
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.iwK;
        if (rct != null) {
            rct.Czi();
        }
    }

    public void LQ() {
        if ("landingpage_split_screen".equals(this.MW) && com.bytedance.sdk.openadsdk.eo.gb.gb("default_split_style", false) && this.WM.compareAndSet(false, true)) {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.10
                @Override // java.lang.Runnable
                public void run() {
                    CJb.this.KiD = ValueAnimator.ofFloat(1.0f, 0.0f);
                    CJb.this.KiD.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.10.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (CJb.this.ixo != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) CJb.this.ixo.getLayoutParams();
                                layoutParams.weight = fFloatValue;
                                CJb.this.ixo.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    CJb.this.KiD.setDuration(500L);
                    CJb.this.KiD.start();
                    if (CJb.this.lK != null) {
                        CJb.this.lK.setVisibility(8);
                    }
                }
            });
        }
    }

    public void Ofk() {
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.iwK;
        if (rct != null) {
            rct.Ofk();
        }
    }

    public void pFY() {
        bwT bwt = this.Czi;
        if (bwt == null || TextUtils.isEmpty(bwt.Joy())) {
            return;
        }
        this.eo.setText(this.Czi.Joy());
    }

    public static boolean pFY(bwT bwt) {
        return bwt != null && bwt.Kq() == 3 && bwt.HMo() == 6 && !ixo.pFY(bwt) && bwt.Rnz() == 1 && (bwt.wIH() == 0.0f || bwt.wIH() == 100.0f);
    }

    public void gb(ax.gb gbVar) {
        this.Rct = gbVar;
    }

    public void gb() {
        long jGb;
        View view;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.id.cHk chk = (com.bytedance.sdk.component.id.cHk) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.eo);
        this.bwT = chk;
        if (chk != null && !bwT.gb(this.Czi)) {
            if (!this.bwT.l_()) {
                this.bwT.jK();
            }
        } else {
            Lb.gb((View) this.bwT, 8);
        }
        this.Wm = (FrameLayout) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.CJb);
        this.lw = (com.bytedance.sdk.openadsdk.common.Rct) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.lw);
        this.lK = this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.ED);
        this.rpe = (ImageView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.bwT);
        this.ixo = this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.nU);
        this.pFY = (FrameLayout) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.fw);
        this.gb = (ImageView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.BPf);
        this.cHk = (RelativeLayout) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Wm);
        this.ax = (TextView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.gWb);
        this.gq = (FrameLayout) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.LQ);
        View viewFindViewById = this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.lK);
        this.YM = viewFindViewById;
        if (viewFindViewById == null) {
            this.YM = this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.UF);
        }
        this.ZMn = this.oD.findViewById(com.bytedance.sdk.openadsdk.utils.YM.rpe);
        this.fw = (TextView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.OR);
        this.BPf = (TextView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.pst);
        this.CJb = (com.bytedance.sdk.openadsdk.core.widget.ZMn) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.ixo);
        this.eo = (TextView) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.oD);
        if (this.ax != null && this.Czi.BPf() != null) {
            this.ax.setText(this.Czi.BPf().jK());
        }
        this.jK = this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.MW);
        this.jtD = (com.bytedance.sdk.openadsdk.core.jK.gq) this.vA.findViewById(com.bytedance.sdk.openadsdk.utils.YM.hgp);
        if ((gq(this.Czi) || pFY(this.Czi) || jK(this.Czi) || ax(this.Czi)) && this.Czi.BPf() != null) {
            View view2 = this.jK;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (jK(this.Czi)) {
                jGb = this.Czi.BPf().ax();
            } else {
                jGb = this.Czi.BPf().gb();
            }
            com.bytedance.sdk.openadsdk.core.pn.ax().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.11
                @Override // java.lang.Runnable
                public void run() {
                    if (CJb.this.pst.get()) {
                        return;
                    }
                    CJb cJb = CJb.this;
                    com.bytedance.sdk.openadsdk.gq.ax.gb(cJb.Czi, cJb.MW, System.currentTimeMillis() - CJb.this.OR, false);
                    CJb.this.kf();
                }
            }, jGb * 1000);
        }
        Is();
        if (pFY(this.Czi)) {
            fw();
            if (!gq()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.Wm.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.Wm.setLayoutParams(layoutParams);
            }
        }
        if ((gq(this.Czi) || jK(this.Czi)) && (view = this.ixo) != null) {
            view.setVisibility(8);
        }
        com.bytedance.sdk.openadsdk.common.Rct rct = this.lw;
        if (rct != null) {
            rct.gb(this.Czi);
        }
        if (ax(this.Czi)) {
            ZMn();
        }
        ax.gb.gb(SystemClock.elapsedRealtime() - jElapsedRealtime, this.Czi, this.MW, this.we, this.QLD);
    }

    public static boolean ax(bwT bwt) {
        return bwt != null && bwt.Kq() == 3 && bwt.jtD() == 38 && bwt.Rnz() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(int i) {
        Lb.gb((View) this.sF, i);
        Lb.gb((View) this.Cp, i);
        if (this.Dy.get()) {
            Lb.gb((View) this.fw, i);
            Lb.gb((View) this.BPf, i);
            Lb.gb((View) this.CJb, i);
            Lb.gb((View) this.eo, 0);
        }
    }

    public static boolean gb(bwT bwt) {
        if (bwt == null || id(bwt)) {
            return false;
        }
        return gq(bwt) || pFY(bwt) || jK(bwt);
    }

    public void gb(float f) {
        try {
            this.nU.pn();
        } catch (Throwable unused) {
        }
    }

    public void gb(@NonNull com.bytedance.sdk.openadsdk.core.id.CJb cJb, FrameLayout frameLayout) {
        this.VsY = cJb;
        this.tR = frameLayout;
    }

    public void gb(int i) {
        com.bytedance.sdk.openadsdk.core.id.CJb cJb = this.VsY;
        if (cJb != null) {
            cJb.jK(i);
        }
    }

    public void gb(final int i, com.bytedance.sdk.component.adexpress.pFY.pn pnVar) {
        float f;
        int iCHk;
        if ((i != 3 && !pFY(i)) || this.tR == null || pnVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = this.Ah;
        if (atomicBoolean != null) {
            if (i == 1) {
                return;
            }
            if (i == 5 && atomicBoolean.get()) {
                return;
            }
        }
        final LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ixo.getLayoutParams();
        this.TXb = (LinearLayout.LayoutParams) this.Wm.getLayoutParams();
        final float f2 = layoutParams.weight;
        BPf bPfEo = this.Czi.eo();
        if (pFY(i)) {
            if (bPfEo != null) {
                iCHk = bPfEo.jK();
                f = iCHk;
            } else {
                f = 30.0f;
            }
        } else if (bPfEo != null) {
            iCHk = bPfEo.cHk();
            f = iCHk;
        } else {
            f = 70.0f;
        }
        final float f3 = f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.tR.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
        final int i2 = layoutParams3.height;
        final int i3 = layoutParams3.width;
        final int i4 = layoutParams3.leftMargin;
        final int i5 = layoutParams3.topMargin;
        final int iPFY = Lb.pFY(this.oD, (float) pnVar.Czi());
        final int iPFY2 = Lb.pFY(this.oD, (float) pnVar.Ofk());
        final int iPFY3 = Lb.pFY(this.oD, (float) pnVar.jK());
        final int iPFY4 = Lb.pFY(this.oD, (float) pnVar.cHk());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LQ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.LQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.model.CJb.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                LinearLayout.LayoutParams layoutParams4 = layoutParams;
                float f4 = f2;
                layoutParams4.weight = f4 + ((f3 - f4) * fFloatValue);
                CJb.this.TXb.weight = 100.0f - layoutParams.weight;
                if (CJb.this.ixo != null) {
                    CJb.this.ixo.setLayoutParams(layoutParams);
                }
                if (CJb.this.Wm != null) {
                    CJb.this.Wm.setLayoutParams(CJb.this.TXb);
                }
                if (CJb.this.TXb.weight < 30.0f) {
                    CJb.this.ax(8);
                } else {
                    CJb.this.ax(0);
                }
                FrameLayout.LayoutParams layoutParams5 = layoutParams3;
                layoutParams5.width = i3 + ((int) ((iPFY - r2) * fFloatValue));
                layoutParams5.height = i2 + ((int) ((iPFY2 - r2) * fFloatValue));
                layoutParams5.leftMargin = i4 + ((int) ((iPFY3 - r2) * fFloatValue));
                layoutParams5.topMargin = i5 + ((int) ((iPFY4 - r2) * fFloatValue));
                if (CJb.this.tR != null) {
                    CJb.this.tR.setLayoutParams(layoutParams3);
                }
                CJb.this.gb(0.0f);
                if (fFloatValue == 1.0f) {
                    if (CJb.this.jtD != null) {
                        Lb.gb((View) CJb.this.jtD, 0);
                        if (CJb.this.pFY(i)) {
                            CJb.this.jtD.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(CJb.this.oD, "tt_ad_zoom_down"));
                            CJb.this.jtD.setTag(1);
                        } else {
                            CJb.this.jtD.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(CJb.this.oD, "tt_ad_zoom_up"));
                            CJb.this.jtD.setTag(2);
                        }
                    }
                    if (CJb.this.Ah == null) {
                        CJb.this.Ah = new AtomicBoolean();
                    }
                    CJb.this.Ah.set(CJb.this.pFY(i));
                }
            }
        });
        com.bytedance.sdk.openadsdk.gq.ax.gq(this.Czi, this.MW, i);
        this.LQ.start();
        if (this.FR.compareAndSet(false, true)) {
            this.wQM = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.gq.Rct rct = this.iwK;
        if (rct != null) {
            rct.gb(true, SystemClock.elapsedRealtime());
        }
        Lb.gb((View) this.jtD, 8);
    }
}
