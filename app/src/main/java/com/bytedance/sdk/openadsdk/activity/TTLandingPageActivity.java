package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.LQ;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.kf;
import com.bytedance.sdk.openadsdk.common.pn;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;
import com.bytedance.sdk.openadsdk.gq.Is;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.utils.BPf;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.id;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    private bwT BPf;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk CJb;
    private ImageView Czi;
    private com.bytedance.sdk.openadsdk.core.jK.cHk Db;
    private pn Is;
    private Context LQ;
    private com.bytedance.sdk.openadsdk.utils.pn MW;
    private Button Rct;
    private com.bytedance.sdk.openadsdk.core.widget.gb.jK UF;
    private ILoader Wm;
    private boolean Xia;
    private nU YM;
    private int ZMn;
    TTAdDislikeToast ax;
    private String bwT;
    private com.bytedance.sdk.component.id.cHk cHk;
    private String eo;
    private String fw;
    Rct gb;
    private TextView id;
    private int ixo;
    private String kf;
    private cHk.gb nU;
    private boolean oD;
    kf pFY;
    private String pn;
    private com.bytedance.sdk.openadsdk.common.Rct pst;
    private int rpe;
    private com.bytedance.sdk.openadsdk.common.gq vA;
    private final AtomicBoolean ED = new AtomicBoolean(true);
    private final AtomicInteger lw = new AtomicInteger(0);
    private final AtomicInteger lK = new AtomicInteger(0);
    private final AtomicInteger OR = new AtomicInteger(0);
    final AtomicBoolean gq = new AtomicBoolean(false);
    final AtomicBoolean jK = new AtomicBoolean(false);
    private String iwK = "ダウンロード";

    public static class ax implements View.OnTouchListener {
        private final WeakReference<Rct> gb;
        private final WeakReference<com.bytedance.sdk.openadsdk.common.gq> pFY;

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$ax;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
            return safedk_TTLandingPageActivity$ax_onTouch_4d081e0609e8d019c96ab6d18bfdddb3(view, motionEvent);
        }

        public boolean safedk_TTLandingPageActivity$ax_onTouch_4d081e0609e8d019c96ab6d18bfdddb3(View p0, MotionEvent p1) {
            Rct rct = this.gb.get();
            if (rct != null) {
                rct.gb(p1);
            }
            com.bytedance.sdk.openadsdk.common.gq gqVar = this.pFY.get();
            if (gqVar == null) {
                return false;
            }
            gqVar.gb(p1);
            return false;
        }

        public ax(Rct rct, com.bytedance.sdk.openadsdk.common.gq gqVar) {
            this.gb = new WeakReference<>(rct);
            this.pFY = new WeakReference<>(gqVar);
        }
    }

    public static class gb implements Is {
        private final String ax;
        private final int gb;
        private final WeakReference<TTLandingPageActivity> gq;
        private final bwT pFY;

        @Override // com.bytedance.sdk.openadsdk.gq.Is
        public void gb(int i) {
            TTLandingPageActivity tTLandingPageActivity = this.gq.get();
            if (tTLandingPageActivity != null) {
                ax.gb.gb(this.gb, tTLandingPageActivity.lK.get(), tTLandingPageActivity.OR.get(), tTLandingPageActivity.lw.get() - tTLandingPageActivity.OR.get(), this.pFY, this.ax, i);
            }
        }

        public gb(int i, bwT bwt, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.gb = i;
            this.pFY = bwt;
            this.ax = str;
            this.gq = new WeakReference<>(tTLandingPageActivity);
        }
    }

    public static class pFY implements View.OnScrollChangeListener {
        private final WeakReference<Rct> gb;

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            Rct rct = this.gb.get();
            if (rct != null) {
                rct.pFY(i2);
            }
        }

        public pFY(Rct rct) {
            this.gb = new WeakReference<>(rct);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean gb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        gb(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.pn.jK()) {
            finish();
            return;
        }
        try {
            ZMn.pFY(this);
        } catch (Throwable unused) {
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intent intent = getIntent();
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            this.Xia = intent.getBooleanExtra("only_loading", false);
        } else {
            bwT bwtGb = ixo.gb().gb(ixo.gb(intent));
            this.BPf = bwtGb;
            if (bwtGb != null) {
                this.Xia = bwtGb.Is();
            }
        }
        try {
            setContentView(gq());
            this.eo = "";
            pFY(4);
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.BPf = com.bytedance.sdk.openadsdk.core.pFY.gb(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        CJb.gb("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.eo = intent.getStringExtra("url");
                this.fw = intent.getStringExtra("event_tag");
                this.ZMn = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
                this.pn = intent.getStringExtra("adid");
                this.kf = intent.getStringExtra("log_extra");
                this.bwT = intent.getStringExtra("gecko_id");
            } else {
                bwT bwt = this.BPf;
                if (bwt != null) {
                    this.pn = bwt.yP();
                    this.kf = this.BPf.Ii();
                    this.bwT = this.BPf.GUg();
                    this.eo = this.BPf.Ofk();
                    this.ZMn = this.BPf.LQ();
                    this.fw = this.BPf.id();
                }
            }
            if (this.BPf == null) {
                finish();
                return;
            }
            Czi();
            if (!TextUtils.isEmpty(this.bwT)) {
                this.Wm = com.bytedance.sdk.openadsdk.Czi.pFY.gb().pFY();
                int iGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.Wm, this.bwT);
                this.rpe = iGb;
                this.ixo = iGb > 0 ? 2 : 0;
            }
            this.LQ = this;
            if (this.cHk != null) {
                com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this).gb(false).pFY(false).gb(this.cHk.getWebView());
            }
            com.bytedance.sdk.component.id.cHk chk = this.cHk;
            if (chk != null && chk.getWebView() != null) {
                Rct rctPFY = new Rct(this.BPf, this.cHk.getWebView(), new gb(this.rpe, this.BPf, "landingpage", this), this.ixo).pFY(true);
                this.gb = rctPFY;
                this.nU = rctPFY.gb;
                this.vA = iwK.gb(this.BPf, this.cHk, this.LQ, this.fw);
            }
            Ofk();
            com.bytedance.sdk.component.id.cHk chk2 = this.cHk;
            if (chk2 != null) {
                chk2.setLandingPage(true);
                this.cHk.setTag("landingpage");
                this.cHk.setMaterialMeta(this.BPf.ZLy());
            }
            com.bytedance.sdk.openadsdk.core.widget.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.widget.gb.jK(this.LQ, this.YM, this.pn, this.vA, this.gb, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(h.u, view, url);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                    BrandSafetyUtils.onWebViewPageStarted(h.u, view, url);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                    super.onReceivedError(view, errorCode, description, failingUrl);
                    BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$1;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                    return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_TTLandingPageActivity$1_shouldInterceptRequest_a23ee0e4f1758c9414b15086c3f5754f(webView, str));
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                    BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                    return zShouldOverrideUrlLoading;
                }

                public WebResourceResponse safedk_TTLandingPageActivity$1_shouldInterceptRequest_a23ee0e4f1758c9414b15086c3f5754f(WebView p0, String p1) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.bwT)) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                        TTLandingPageActivity.this.lw.incrementAndGet();
                        WebResourceResponseModel webResourceResponseModelGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(TTLandingPageActivity.this.Wm, TTLandingPageActivity.this.bwT, p1);
                        if (webResourceResponseModelGb != null && webResourceResponseModelGb.getWebResourceResponse() != null) {
                            TTLandingPageActivity.this.OR.incrementAndGet();
                            return webResourceResponseModelGb.getWebResourceResponse();
                        }
                        if (webResourceResponseModelGb != null && webResourceResponseModelGb.getMsg() == 2) {
                            TTLandingPageActivity.this.lK.incrementAndGet();
                        }
                        return super.shouldInterceptRequest(p0, p1);
                    } catch (Throwable th) {
                        CJb.gb("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(p0, p1);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.Db != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.Db.setVisibility(8);
                        }
                    } catch (Throwable unused2) {
                    }
                    if (TTLandingPageActivity.this.pst != null) {
                        TTLandingPageActivity.this.pst.pFY();
                    }
                }
            };
            this.UF = jKVar;
            jKVar.gb(this.BPf);
            this.UF.gb("landingpage");
            com.bytedance.sdk.component.id.cHk chk3 = this.cHk;
            if (chk3 != null) {
                chk3.setWebViewClient(this.UF);
                com.bytedance.sdk.component.id.cHk chk4 = this.cHk;
                if (chk4 != null) {
                    chk4.setUserAgentString(BPf.gb(chk4.getWebView(), BuildConfig.VERSION_CODE));
                }
                com.bytedance.sdk.component.id.cHk chk5 = this.cHk;
                if (chk5 != null) {
                    chk5.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.BPf, "landingpage", this.ixo);
            com.bytedance.sdk.component.id.cHk chk6 = this.cHk;
            if (chk6 != null) {
                eo.gb(chk6, this.eo);
                this.cHk.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.YM, this.gb, this.vA) { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.5
                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        if (TTLandingPageActivity.this.pst != null) {
                            TTLandingPageActivity.this.pst.gb(i);
                        }
                        if (TTLandingPageActivity.this.Db != null && !TTLandingPageActivity.this.isFinishing()) {
                            if (i == 100 && TTLandingPageActivity.this.Db.isShown()) {
                                TTLandingPageActivity.this.Db.setVisibility(8);
                            } else {
                                TTLandingPageActivity.this.Db.setProgress(i);
                            }
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView, String str) {
                        super.onReceivedTitle(webView, str);
                        if (TTLandingPageActivity.this.id != null) {
                            TextView textView = TTLandingPageActivity.this.id;
                            if (TextUtils.isEmpty(str)) {
                                str = com.bytedance.sdk.component.utils.bwT.gb(TTLandingPageActivity.this, "tt_web_title_default");
                            }
                            textView.setText(str);
                        }
                    }
                });
                if (this.cHk.getWebView() != null) {
                    this.cHk.getWebView().setOnScrollChangeListener(new pFY(this.gb));
                    this.cHk.getWebView().setOnTouchListener(new ax(this.gb, this.vA));
                }
                this.cHk.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.6
                    @Override // android.webkit.DownloadListener
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.CJb != null) {
                            TTLandingPageActivity.this.CJb.ax(TTLandingPageActivity.this.BPf);
                        }
                    }
                });
            }
            jK();
            com.bytedance.sdk.openadsdk.utils.pn pnVarGb = com.bytedance.sdk.openadsdk.utils.id.gb(this, new id.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.7
                @Override // com.bytedance.sdk.openadsdk.utils.id.gb
                public void pFY() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.id.gb
                public View gb() {
                    return TTLandingPageActivity.this.Czi;
                }
            });
            this.MW = pnVarGb;
            pnVarGb.gb(0L);
            ax.gb.gb(SystemClock.elapsedRealtime() - jElapsedRealtime, this.BPf, "landingpage", this.Wm, this.bwT);
        } catch (Throwable unused2) {
            finish();
        }
    }

    private void Czi() {
        com.bytedance.sdk.component.id.cHk chk = (com.bytedance.sdk.component.id.cHk) findViewById(YM.we);
        this.cHk = chk;
        iwK.gb(this.BPf, chk);
        this.Is = (pn) findViewById(YM.VsY);
        pn pnVar = (pn) findViewById(YM.sNp);
        com.bytedance.sdk.openadsdk.common.Rct rct = (com.bytedance.sdk.openadsdk.common.Rct) findViewById(520093721);
        this.pst = rct;
        if (rct != null) {
            rct.gb(this.BPf);
            this.pst.gb();
        }
        if (pnVar != null) {
            pnVar.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$11;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTLandingPageActivity$11_onClick_ed27a989812dc5c9b827a0289fa9275b(view);
                }

                public void safedk_TTLandingPageActivity$11_onClick_ed27a989812dc5c9b827a0289fa9275b(View p0) {
                    View p02 = TTLandingPageActivity.this.cHk;
                    if (p02 != null) {
                        if (TTLandingPageActivity.this.nU != null) {
                            TTLandingPageActivity.this.nU.gb();
                        }
                        if (TTLandingPageActivity.this.cHk.id()) {
                            TTLandingPageActivity.this.cHk.LQ();
                        } else if (TTLandingPageActivity.this.LQ()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.Czi = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$12;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTLandingPageActivity$12_onClick_2130f5422e151e3d56ee44a8d5cb2e8f(view);
                }

                public void safedk_TTLandingPageActivity$12_onClick_2130f5422e151e3d56ee44a8d5cb2e8f(View p0) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.id = (TextView) findViewById(YM.eff);
        com.bytedance.sdk.openadsdk.core.jK.cHk chk2 = (com.bytedance.sdk.openadsdk.core.jK.cHk) findViewById(YM.Cp);
        this.Db = chk2;
        if (chk2 != null) {
            chk2.setVisibility(0);
        }
        View viewFindViewById = findViewById(YM.MIe);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTLandingPageActivity$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTLandingPageActivity$2_onClick_fc6749bd0e69043089d54377338bbf83(view);
                }

                public void safedk_TTLandingPageActivity$2_onClick_fc6749bd0e69043089d54377338bbf83(View p0) {
                    TTLandingPageActivity.this.ax();
                }
            });
        }
    }

    private void Db() {
        TTAdDislikeToast tTAdDislikeToast = this.ax;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void Is() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.YM.gb("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean LQ() {
        return !TextUtils.isEmpty(this.eo) && this.eo.contains("__luban_sdk");
    }

    private void Ofk() {
        nU nUVar = new nU(this);
        this.YM = nUVar;
        nUVar.pFY(this.cHk).ax(this.pn).gq(this.kf).gb(this.BPf).pFY(this.ZMn).gb(this.BPf.SJ()).jK(this.BPf.YsS()).gb(this.cHk).pFY("landingpage");
    }

    private void Rct() {
        try {
            if (this.pFY == null) {
                kf kfVar = new kf(this.LQ, this.BPf);
                this.pFY = kfVar;
                kfVar.setDislikeSource("landing_page");
                this.pFY.setCallback(new kf.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.4
                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(View view) {
                        TTLandingPageActivity.this.gq.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(FilterWord filterWord) {
                        if (TTLandingPageActivity.this.jK.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTLandingPageActivity.this.jK.set(true);
                        TTLandingPageActivity.this.pn();
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void pFY(View view) {
                        TTLandingPageActivity.this.gq.set(false);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.pFY);
            if (this.ax == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.LQ);
                this.ax = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    private String cHk() {
        bwT bwt = this.BPf;
        if (bwt != null && !TextUtils.isEmpty(bwt.Joy())) {
            this.iwK = this.BPf.Joy();
        }
        return this.iwK;
    }

    private View gq() {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        if (Build.VERSION.SDK_INT >= 35) {
            axVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(this);
        jKVar.setOrientation(1);
        axVar.addView(jKVar, new FrameLayout.LayoutParams(-1, -1));
        View pnVar = new pn(this, new pn.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.8
            @Override // com.bytedance.sdk.openadsdk.common.pn.gb
            public View gb(Context context) {
                return new LQ(context);
            }
        });
        pnVar.setId(YM.sNp);
        jKVar.addView(pnVar, new LinearLayout.LayoutParams(-1, Lb.pFY(this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.jK.ax axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        jKVar.addView(axVar2, layoutParams);
        com.bytedance.sdk.component.id.cHk chk = new com.bytedance.sdk.component.id.cHk(this);
        chk.setId(YM.we);
        axVar2.addView(chk, new FrameLayout.LayoutParams(-1, -1));
        pn pnVar2 = new pn(this, new pn.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.9
            @Override // com.bytedance.sdk.openadsdk.common.pn.gb
            public View gb(Context context) {
                return new com.bytedance.sdk.openadsdk.common.Czi(context);
            }
        });
        pnVar2.setId(YM.VsY);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        axVar2.addView(pnVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.cHk chk2 = new com.bytedance.sdk.openadsdk.core.jK.cHk(this, null, R.style.Widget.ProgressBar.Horizontal);
        chk2.setId(YM.Cp);
        chk2.setProgress(1);
        chk2.setVisibility(8);
        chk2.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, Lb.pFY(this, 3.0f));
        layoutParams3.gravity = 49;
        axVar2.addView(chk2, layoutParams3);
        com.bytedance.sdk.openadsdk.common.Rct rct = new com.bytedance.sdk.openadsdk.common.Rct(this);
        rct.setOnlyLoading(this.Xia);
        rct.setId(520093721);
        axVar.addView(rct, new FrameLayout.LayoutParams(-1, -1));
        return axVar;
    }

    private void id() {
        if (LQ() && !this.ED.getAndSet(true)) {
            Is();
            pFY(0);
        } else {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                CJb.ax("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        }
    }

    private void jK() {
        bwT bwt = this.BPf;
        if (bwt == null || bwt.Kq() != 4) {
            return;
        }
        pn pnVar = this.Is;
        if (pnVar != null) {
            pnVar.setVisibility(0);
        }
        Button button = (Button) findViewById(YM.JCb);
        this.Rct = button;
        if (button != null) {
            gb(cHk());
            if (this.CJb == null) {
                this.CJb = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this, TextUtils.isEmpty(this.fw) ? iwK.pFY(this.ZMn) : this.fw);
            }
            com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(this, this.BPf, this.fw, this.ZMn);
            gbVar.gb(false);
            this.Rct.setOnClickListener(gbVar);
            this.Rct.setOnTouchListener(gbVar);
            gbVar.ax(true);
            gbVar.gb(this.CJb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pn() {
        TTAdDislikeToast tTAdDislikeToast;
        if (isFinishing() || (tTAdDislikeToast = this.ax) == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
    }

    public void ax() {
        if (isFinishing()) {
            return;
        }
        if (this.jK.get()) {
            Db();
            return;
        }
        if (this.pFY == null) {
            Rct();
        }
        kf kfVar = this.pFY;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        id();
    }

    private void gb(int i) {
        int i2;
        if (i == 1 || (i2 = Build.VERSION.SDK_INT) == 26) {
            return;
        }
        if (i2 == 27) {
            try {
                setRequestedOrientation(i);
            } catch (Throwable unused) {
            }
        } else {
            setRequestedOrientation(i);
        }
    }

    private void pFY(final int i) {
        if (this.Czi == null || !LQ()) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                Lb.gb((View) TTLandingPageActivity.this.Czi, i);
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        id();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        jK();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.id.cHk chk;
        super.onDestroy();
        Rct rct = this.gb;
        if (rct != null && (chk = this.cHk) != null) {
            rct.gb(chk);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.id.cHk chk2 = this.cHk;
        if (chk2 != null) {
            Xia.gb(chk2.getWebView());
        }
        this.cHk = null;
        nU nUVar = this.YM;
        if (nUVar != null) {
            nUVar.Rct();
        }
        Rct rct2 = this.gb;
        if (rct2 != null) {
            rct2.gq(true);
        }
        if (!TextUtils.isEmpty(this.bwT)) {
            ax.gb.gb(this.OR.get(), this.lw.get(), this.BPf);
        }
        com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.Wm);
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.MW;
        if (pnVar != null) {
            pnVar.ax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.MW;
        if (pnVar != null) {
            pnVar.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        nU nUVar = this.YM;
        if (nUVar != null) {
            nUVar.Is();
        }
        Rct rct = this.gb;
        if (rct != null) {
            rct.Czi();
        }
        if (!this.oD) {
            this.oD = true;
            gb(4);
        }
        com.bytedance.sdk.openadsdk.utils.pn pnVar = this.MW;
        if (pnVar != null) {
            pnVar.gb();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.gq.gb(this, this.BPf);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        Rct rct = this.gb;
        if (rct != null) {
            rct.Ofk();
        }
    }

    private void gb(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.Rct) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity.10
            @Override // java.lang.Runnable
            public void run() {
                if (TTLandingPageActivity.this.Rct == null || TTLandingPageActivity.this.isFinishing()) {
                    return;
                }
                TTLandingPageActivity.this.Rct.setText(str);
            }
        });
    }
}
