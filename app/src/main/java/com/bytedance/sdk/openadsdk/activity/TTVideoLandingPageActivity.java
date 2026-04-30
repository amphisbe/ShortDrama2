package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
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
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.component.utils.lK;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements com.bytedance.sdk.openadsdk.LQ.gq {
    protected String Czi;
    protected com.bytedance.sdk.openadsdk.core.Db.pFY.cHk Db;
    protected TextView ED;
    private int HMo;
    protected String HzY;
    protected FrameLayout Is;
    protected int LQ;
    protected int UF;
    protected TextView Wm;
    protected com.bytedance.sdk.openadsdk.multipro.pFY.gb Xia;
    protected ImageView ax;
    protected com.bytedance.sdk.openadsdk.core.widget.gb bwT;
    protected String cHk;
    protected RelativeLayout eo;
    protected com.bytedance.sdk.component.id.cHk gb;
    protected TextView gq;
    protected nU id;
    protected Rct iwK;
    protected com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk ixo;
    protected Context jK;
    protected cHk.gb jnv;
    protected bwT kf;
    protected pn lK;
    protected TextView lw;
    protected ImageView pFY;
    protected long pn;
    protected String pst;
    protected Button rpe;
    private ILoader td;
    private int xQf;
    protected int Rct = -1;
    protected int YM = 0;
    protected int ZMn = 0;
    protected int fw = 0;
    protected int BPf = 0;
    protected String CJb = "ダウンロード";
    protected boolean OR = false;
    protected boolean oD = false;
    protected boolean MW = true;
    protected boolean nU = false;
    protected String vA = null;
    protected AtomicBoolean Lb = new AtomicBoolean(true);
    protected JSONArray Dy = null;
    private final AtomicInteger Bn = new AtomicInteger(0);
    private final AtomicInteger ChH = new AtomicInteger(0);
    private final AtomicInteger cP = new AtomicInteger(0);
    int QLD = -1;
    protected com.bytedance.sdk.openadsdk.core.pFY.gb we = null;
    private final ax.pFY jtD = new ax.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.11
        @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.pFY
        public void gb(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.OR = z;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (!z) {
                Lb.gb((View) TTVideoLandingPageActivity.this.gb, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.Is.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                marginLayoutParams.width = tTVideoLandingPageActivity2.fw;
                marginLayoutParams.height = tTVideoLandingPageActivity2.BPf;
                marginLayoutParams.leftMargin = tTVideoLandingPageActivity2.ZMn;
                marginLayoutParams.topMargin = tTVideoLandingPageActivity2.YM;
                tTVideoLandingPageActivity2.Is.setLayoutParams(marginLayoutParams);
                return;
            }
            Lb.gb((View) TTVideoLandingPageActivity.this.gb, 8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.Is.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity3.ZMn = marginLayoutParams2.leftMargin;
            tTVideoLandingPageActivity3.YM = marginLayoutParams2.topMargin;
            tTVideoLandingPageActivity3.fw = marginLayoutParams2.width;
            tTVideoLandingPageActivity3.BPf = marginLayoutParams2.height;
            marginLayoutParams2.width = -1;
            marginLayoutParams2.height = -1;
            marginLayoutParams2.topMargin = 0;
            marginLayoutParams2.leftMargin = 0;
            tTVideoLandingPageActivity3.Is.setLayoutParams(marginLayoutParams2);
        }
    };
    private final lK.gb VsY = new lK.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2
        @Override // com.bytedance.sdk.component.utils.lK.gb
        public void gb(Context context, Intent intent, boolean z, final int i) {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.2.1
                @Override // java.lang.Runnable
                public void run() {
                    gb(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb(int i) {
            com.bytedance.sdk.component.id.cHk chk;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (tTVideoLandingPageActivity.UF == 0 && i != 0 && (chk = tTVideoLandingPageActivity.gb) != null && (str = tTVideoLandingPageActivity.vA) != null) {
                chk.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk2 = TTVideoLandingPageActivity.this.Db;
            if (chk2 != null && chk2.getNativeVideoController() != null) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.oD && tTVideoLandingPageActivity2.UF != i) {
                    tTVideoLandingPageActivity2.Db.getNativeVideoController().ax(i);
                }
            }
            TTVideoLandingPageActivity.this.UF = i;
        }
    };

    public static class gb extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap gb;
        private final WeakReference<com.bykv.vk.openvk.gb.gb.gb.gq.pFY> pFY;

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap bitmapGb = com.bytedance.sdk.component.adexpress.gq.gb.gb(ZMn.gb(), this.gb, 25);
                if (bitmapGb == null) {
                    return null;
                }
                return new BitmapDrawable(ZMn.gb().getResources(), bitmapGb);
            } catch (Throwable th) {
                CJb.ax("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private gb(Bitmap bitmap, com.bykv.vk.openvk.gb.gb.gb.gq.pFY pfy) {
            this.gb = bitmap;
            this.pFY = new WeakReference<>(pfy);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            WeakReference<com.bykv.vk.openvk.gb.gb.gb.gq.pFY> weakReference;
            if (drawable == null || (weakReference = this.pFY) == null || weakReference.get() == null) {
                return;
            }
            this.pFY.get().gb(drawable);
        }
    }

    public abstract boolean Czi();

    public abstract View ax();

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
        String strAqy;
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.pn.jK()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            getWindow().addFlags(16777216);
        } catch (Throwable unused) {
        }
        try {
            ZMn.pFY(this);
        } catch (Throwable unused2) {
        }
        this.UF = fw.ax(getApplicationContext());
        try {
            setContentView(ax());
            this.jK = this;
            Intent intent = getIntent();
            this.nU = intent.getBooleanExtra("video_is_auto_play", true);
            if (bundle != null && bundle.getLong("video_play_position") > 0) {
                this.pn = bundle.getLong("video_play_position", 0L);
            }
            String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_DATA);
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra2 != null) {
                    try {
                        this.kf = com.bytedance.sdk.openadsdk.core.pFY.gb(new JSONObject(stringExtra2));
                    } catch (Exception unused3) {
                    }
                }
                bwT bwt = this.kf;
                if (bwt != null) {
                    this.Rct = bwt.ZU();
                }
                this.cHk = intent.getStringExtra("adid");
                this.Czi = intent.getStringExtra("log_extra");
                strAqy = intent.getStringExtra("web_title");
                this.HzY = intent.getStringExtra("gecko_id");
                this.pst = intent.getStringExtra("event_tag");
                this.LQ = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
                this.vA = intent.getStringExtra("url");
            } else {
                bwT bwtGb = ixo.gb().gb(ixo.gb(intent));
                this.kf = bwtGb;
                if (bwtGb != null) {
                    this.Rct = bwtGb.ZU();
                    this.cHk = this.kf.yP();
                    this.Czi = this.kf.Ii();
                    strAqy = this.kf.Aqy();
                    this.HzY = this.kf.GUg();
                    this.vA = this.kf.Ofk();
                    this.LQ = this.kf.LQ();
                    this.pst = this.kf.id();
                } else {
                    strAqy = null;
                }
            }
            if (this.kf == null) {
                finish();
                return;
            }
            if (!TextUtils.isEmpty(this.HzY)) {
                this.td = com.bytedance.sdk.openadsdk.Czi.pFY.gb().pFY();
                int iGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.td, this.HzY);
                this.xQf = iGb;
                this.HMo = iGb > 0 ? 2 : 0;
            }
            if (stringExtra != null) {
                try {
                    this.Xia = com.bytedance.sdk.openadsdk.multipro.pFY.gb.gb(new JSONObject(stringExtra));
                } catch (Exception unused4) {
                }
                com.bytedance.sdk.openadsdk.multipro.pFY.gb gbVar = this.Xia;
                if (gbVar != null) {
                    this.pn = gbVar.Czi;
                }
            }
            if (bundle != null) {
                this.kf = ixo.gb().gb(bundle.getInt("meta_index", -1));
                long j = bundle.getLong("video_play_position");
                if (j > 0) {
                    this.pn = j;
                }
            }
            jK();
            Is();
            kf();
            gb(4);
            if (this.gb != null) {
                com.bytedance.sdk.openadsdk.core.widget.gb.ax.gb(this.jK).gb(true).pFY(false).gb(this.gb.getWebView());
                Rct rctPFY = new Rct(this.kf, this.gb.getWebView(), new Is() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.1
                    @Override // com.bytedance.sdk.openadsdk.gq.Is
                    public void gb(int i) {
                        ax.gb.gb(TTVideoLandingPageActivity.this.xQf, TTVideoLandingPageActivity.this.cP.get(), TTVideoLandingPageActivity.this.ChH.get(), TTVideoLandingPageActivity.this.Bn.get() - TTVideoLandingPageActivity.this.ChH.get(), TTVideoLandingPageActivity.this.kf, "landingpage_split_screen", i);
                    }
                }, this.HMo).pFY(true);
                this.iwK = rctPFY;
                this.jnv = rctPFY.gb;
                rctPFY.gb("landingpage_split_screen");
            }
            com.bytedance.sdk.component.id.cHk chk = this.gb;
            if (chk != null) {
                chk.setLandingPage(true);
                this.gb.setTag("landingpage_split_screen");
                this.gb.setMaterialMeta(this.kf.ZLy());
                this.gb.setWebViewClient(new com.bytedance.sdk.openadsdk.core.widget.gb.jK(this.jK, this.id, this.cHk, this.iwK, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.4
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
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$4;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                        return CreativeInfoManager.onWebViewResponse(h.u, webView, str, safedk_TTVideoLandingPageActivity$4_shouldInterceptRequest_70bacd8d18e5c7fb197b2b534026d60a(webView, str));
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView view, String url) {
                        boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                        return zShouldOverrideUrlLoading;
                    }

                    public WebResourceResponse safedk_TTVideoLandingPageActivity$4_shouldInterceptRequest_70bacd8d18e5c7fb197b2b534026d60a(WebView p0, String p1) {
                        try {
                            if (TextUtils.isEmpty(TTVideoLandingPageActivity.this.HzY)) {
                                return super.shouldInterceptRequest(p0, p1);
                            }
                            TTVideoLandingPageActivity.this.Bn.incrementAndGet();
                            WebResourceResponseModel webResourceResponseModelGb = com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(TTVideoLandingPageActivity.this.td, TTVideoLandingPageActivity.this.HzY, p1);
                            if (webResourceResponseModelGb != null && webResourceResponseModelGb.getWebResourceResponse() != null) {
                                TTVideoLandingPageActivity.this.ChH.incrementAndGet();
                                return webResourceResponseModelGb.getWebResourceResponse();
                            }
                            if (webResourceResponseModelGb != null && webResourceResponseModelGb.getMsg() == 2) {
                                TTVideoLandingPageActivity.this.cP.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(p0, p1);
                        } catch (Throwable th) {
                            CJb.gb("TTVideoLandingPage", "shouldInterceptRequest url error", th);
                            return super.shouldInterceptRequest(p0, p1);
                        }
                    }
                });
                com.bytedance.sdk.component.id.cHk chk2 = this.gb;
                chk2.setUserAgentString(BPf.gb(chk2.getWebView(), BuildConfig.VERSION_CODE));
            }
            com.bytedance.sdk.component.id.cHk chk3 = this.gb;
            if (chk3 != null) {
                chk3.setMixedContentMode(0);
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.kf, "landingpage_split_screen", this.HMo);
            eo.gb(this.gb, this.vA);
            this.gb.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.id, this.iwK) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.5
                @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                }
            });
            this.gb.setDownloadListener(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.6
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk4 = tTVideoLandingPageActivity.ixo;
                    if (chk4 != null) {
                        chk4.ax(tTVideoLandingPageActivity.kf);
                    }
                }
            });
            TextView textView = this.gq;
            if (textView != null) {
                if (TextUtils.isEmpty(strAqy)) {
                    strAqy = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_web_title_default");
                }
                textView.setText(strAqy);
            }
            Rct();
            cHk();
            pn();
            ax.gb.gb(SystemClock.elapsedRealtime() - jElapsedRealtime, this.kf, "landingpage_split_screen", this.td, this.HzY);
        } catch (Throwable unused5) {
            finish();
        }
    }

    private boolean BPf() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk == null || chk.getNativeVideoController() == null) {
            return true;
        }
        return this.Db.getNativeVideoController().Db();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean CJb() {
        return !TextUtils.isEmpty(this.vA) && this.vA.contains("__luban_sdk");
    }

    private void YM() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk;
        if (this.OR && (chk = this.Db) != null && chk.getNativeVideoController() != null) {
            this.Db.getNativeVideoController().jK(null, null);
            this.OR = false;
        } else if (!CJb() || this.Lb.getAndSet(true)) {
            super.onBackPressed();
        } else {
            eo();
            gb(0);
        }
    }

    private void ZMn() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk == null || chk.getNativeVideoController() == null || BPf()) {
            return;
        }
        this.Db.pn();
    }

    private void eo() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.id.gb("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private void fw() {
        if (this.Db == null || BPf()) {
            return;
        }
        this.Db.pn();
    }

    private void kf() {
        nU nUVar = new nU(this);
        this.id = nUVar;
        nUVar.pFY(this.gb).ax(this.cHk).gq(this.Czi).pFY(this.LQ).gb(this.kf).gb(this.kf.SJ()).gb(this.gb).pFY("landingpage_split_screen").jK(this.kf.YsS());
    }

    private void pn() {
        bwT bwt = this.kf;
        if (bwt == null || bwt.Kq() != 4) {
            return;
        }
        this.lK.setVisibility(0);
        Button button = (Button) findViewById(YM.JCb);
        this.rpe = button;
        if (button != null) {
            gb(gq());
            this.rpe.setOnClickListener(this.we);
            this.rpe.setOnTouchListener(this.we);
        }
    }

    public void Db() {
        try {
            lK.gb(this.VsY);
        } catch (Exception unused) {
        }
    }

    public void Is() {
        if (this.kf == null) {
            return;
        }
        this.ixo = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this, this.pst);
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(this, this.kf, this.pst, this.LQ);
        this.we = gbVar;
        gbVar.gb(false);
        this.we.ax(true);
        this.lw.setOnClickListener(this.we);
        this.lw.setOnTouchListener(this.we);
        this.we.gb(this.ixo);
    }

    public void LQ() {
        bwT bwt = this.kf;
        if (bwt == null || bwt.Kq() != 4) {
            return;
        }
        Lb.gb((View) this.eo, 0);
        String strAqy = !TextUtils.isEmpty(this.kf.Aqy()) ? this.kf.Aqy() : !TextUtils.isEmpty(this.kf.Iye()) ? this.kf.Iye() : !TextUtils.isEmpty(this.kf.Bt()) ? this.kf.Bt() : "";
        if (this.kf.SMs() != null && this.kf.SMs().gb() != null) {
            Lb.gb((View) this.bwT, 0);
            Lb.gb((View) this.ED, 4);
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.kf.SMs(), this.bwT, this.kf);
        } else if (!TextUtils.isEmpty(strAqy)) {
            Lb.gb((View) this.bwT, 4);
            Lb.gb((View) this.ED, 0);
            this.ED.setText(strAqy.substring(0, 1));
        }
        if (!TextUtils.isEmpty(this.kf.Joy())) {
            this.lw.setText(this.kf.Joy());
        }
        if (!TextUtils.isEmpty(strAqy)) {
            this.Wm.setText(strAqy);
        }
        Lb.gb((View) this.Wm, 0);
        Lb.gb((View) this.lw, 0);
    }

    public long Ofk() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk == null || chk.getNativeVideoController() == null) {
            return 0L;
        }
        return this.Db.getNativeVideoController().id();
    }

    public void Rct() {
        lK.gb(this.VsY, this.jK);
    }

    public void cHk() {
        if (Czi()) {
            try {
                com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = new com.bytedance.sdk.openadsdk.core.Db.pFY.cHk(this.jK, this.kf, true, null);
                this.Db = chk;
                if (chk.getNativeVideoController() != null) {
                    this.Db.getNativeVideoController().gb(false);
                }
                if (this.oD) {
                    this.Is.setVisibility(0);
                    this.Is.removeAllViews();
                    this.Is.addView(this.Db);
                    this.Db.pFY(true);
                } else {
                    if (!this.nU) {
                        this.pn = 0L;
                    }
                    if (this.Xia != null && this.Db.getNativeVideoController() != null) {
                        this.Db.getNativeVideoController().ax(this.Xia.Czi);
                        this.Db.getNativeVideoController().gq(this.Xia.jK);
                        this.Db.gb(ZMn.gq().pFY(String.valueOf(this.kf.ItR())), "landingPageInit");
                    }
                    if (this.Db.gb(this.pn, this.MW, this.oD)) {
                        this.Is.setVisibility(0);
                        this.Is.removeAllViews();
                        this.Is.addView(this.Db);
                    }
                    if (this.Db.getNativeVideoController() != null) {
                        this.Db.getNativeVideoController().gb(false);
                        this.Db.getNativeVideoController().gb(this.jtD);
                    }
                }
                String strGb = this.kf.lbW().get(0).gb();
                com.bytedance.sdk.openadsdk.id.gq.gb().gb(strGb).gb(this.kf.lbW().get(0).pFY()).pFY(this.kf.lbW().get(0).ax()).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).ax(2).gb(new com.bytedance.sdk.openadsdk.id.pFY(this.kf, strGb, new com.bytedance.sdk.component.jK.YM() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.10
                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(int i, String str, @Nullable Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.jK.YM
                    public void gb(com.bytedance.sdk.component.jK.Is is) {
                        try {
                            Object objPFY = is.pFY();
                            if (objPFY instanceof Bitmap) {
                                new gb((Bitmap) objPFY, TTVideoLandingPageActivity.this.Db.getNativeVideoController().Rct()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.Db.findViewById(520093726).setOnTouchListener(null);
                this.Db.findViewById(520093726).setOnClickListener(null);
            } catch (Exception e) {
                CJb.ax("TTVideoLandingPage", e.getMessage());
                if (this.Db == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.UF == 0) {
                try {
                    Toast.makeText(this, com.bytedance.sdk.component.utils.bwT.gb(this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public String gq() {
        bwT bwt = this.kf;
        if (bwt != null && !TextUtils.isEmpty(bwt.Joy())) {
            this.CJb = this.kf.Joy();
        }
        return this.CJb;
    }

    public int id() {
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk == null || chk.getNativeVideoController() == null) {
            return 0;
        }
        return this.Db.getNativeVideoController().LQ();
    }

    public void jK() {
        this.lK = (pn) findViewById(YM.VsY);
        this.gb = (com.bytedance.sdk.component.id.cHk) findViewById(YM.we);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.pFY = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$8;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTVideoLandingPageActivity$8_onClick_8becff8855aaffa33f686ea19bcfc1c9(view);
                }

                public void safedk_TTVideoLandingPageActivity$8_onClick_8becff8855aaffa33f686ea19bcfc1c9(View p0) {
                    JSONObject jSONObjectGb;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.gb != null) {
                        cHk.gb gbVar = tTVideoLandingPageActivity.jnv;
                        if (gbVar != null) {
                            gbVar.gb();
                        }
                        if (TTVideoLandingPageActivity.this.gb.id()) {
                            TTVideoLandingPageActivity.this.gb.LQ();
                            return;
                        }
                        if (TTVideoLandingPageActivity.this.CJb()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = TTVideoLandingPageActivity.this.Db;
                        if (chk == null || chk.getNativeVideoController() == null) {
                            jSONObjectGb = null;
                        } else {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                            jSONObjectGb = iwK.gb(tTVideoLandingPageActivity2.kf, tTVideoLandingPageActivity2.Db.getNativeVideoController().Czi(), TTVideoLandingPageActivity.this.Db.getNativeVideoController().Is());
                        }
                        JSONObject jSONObject = jSONObjectGb;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.gq.ax.gb(tTVideoLandingPageActivity3.kf, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.Ofk(), TTVideoLandingPageActivity.this.id(), jSONObject, (com.bytedance.sdk.openadsdk.gq.Czi) null);
                        TTVideoLandingPageActivity.this.finish();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk != null) {
            chk.setIsAutoPlay(this.nU);
        }
        ImageView imageView2 = (ImageView) findViewById(YM.iwK);
        this.ax = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageActivity$9;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTVideoLandingPageActivity$9_onClick_df389c5d78bce6f751d1ca8c5d18117f(view);
                }

                public void safedk_TTVideoLandingPageActivity$9_onClick_df389c5d78bce6f751d1ca8c5d18117f(View p0) {
                    JSONObject jSONObjectGb;
                    com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk2 = TTVideoLandingPageActivity.this.Db;
                    if (chk2 != null) {
                        if (chk2.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObjectGb = iwK.gb(tTVideoLandingPageActivity.kf, tTVideoLandingPageActivity.Db.getNativeVideoController().Czi(), TTVideoLandingPageActivity.this.Db.getNativeVideoController().Is());
                        } else {
                            jSONObjectGb = null;
                        }
                        JSONObject jSONObject = jSONObjectGb;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        com.bytedance.sdk.openadsdk.gq.ax.gb(tTVideoLandingPageActivity2.kf, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.Ofk(), TTVideoLandingPageActivity.this.id(), jSONObject, (com.bytedance.sdk.openadsdk.gq.Czi) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.gq = (TextView) findViewById(YM.eff);
        this.Is = (FrameLayout) findViewById(YM.Xia);
        this.eo = (RelativeLayout) findViewById(YM.Lb);
        this.ED = (TextView) findViewById(YM.HzY);
        this.Wm = (TextView) findViewById(YM.jnv);
        this.lw = (TextView) findViewById(YM.QLD);
        this.bwT = (com.bytedance.sdk.openadsdk.core.widget.gb) findViewById(YM.Dy);
        LQ();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int iGb = this.kf != null ? ixo.gb().gb(this.kf) : -1;
        this.QLD = iGb;
        bundle.putInt("meta_index", iGb);
        bundle.putLong("video_play_position", this.pn);
        bundle.putBoolean("is_complete", this.oD);
        long jCHk = this.pn;
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk != null && chk.getNativeVideoController() != null) {
            jCHk = this.Db.getNativeVideoController().cHk();
        }
        bundle.putLong("video_play_position", jCHk);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        YM();
    }

    private void gb(final String str) {
        Button button;
        if (TextUtils.isEmpty(str) || (button = this.rpe) == null) {
            return;
        }
        button.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                if (tTVideoLandingPageActivity.rpe == null || tTVideoLandingPageActivity.isFinishing()) {
                    return;
                }
                TTVideoLandingPageActivity.this.rpe.setText(str);
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        YM();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Db();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.kf.LQ(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.id.cHk chk = this.gb;
        if (chk != null) {
            Xia.gb(chk.getWebView());
        }
        this.gb = null;
        nU nUVar = this.id;
        if (nUVar != null) {
            nUVar.Rct();
        }
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk2 = this.Db;
        if (chk2 != null && chk2.getNativeVideoController() != null) {
            this.Db.getNativeVideoController().jK();
        }
        this.Db = null;
        this.kf = null;
        Rct rct = this.iwK;
        if (rct != null) {
            rct.gq(true);
        }
        if (!TextUtils.isEmpty(this.HzY)) {
            ax.gb.gb(this.ChH.get(), this.Bn.get(), this.kf);
        }
        com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.td);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        fw();
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk != null && chk.getNativeVideoController() != null) {
            gb(this.Db.getNativeVideoController());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.MW) {
            ZMn();
        }
        this.MW = false;
        nU nUVar = this.id;
        if (nUVar != null) {
            nUVar.Is();
        }
        Rct rct = this.iwK;
        if (rct != null) {
            rct.Czi();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.QLD >= 0) {
            ixo.gb().ax(this.QLD);
            this.QLD = -1;
        }
        com.bytedance.sdk.openadsdk.utils.gq.gb(this, this.kf);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        Rct rct = this.iwK;
        if (rct != null) {
            rct.Ofk();
        }
    }

    private void gb(com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar) {
        this.oD = this.oD || axVar.Db();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.oD));
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(axVar.cHk()));
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(axVar.id() + axVar.Czi()));
        com.bytedance.sdk.openadsdk.multipro.gq.gb.gb("sp_multi_native_video_data", "key_video_duration", Long.valueOf(axVar.id()));
    }

    private void gb(final int i) {
        if (this.ax == null || !CJb()) {
            return;
        }
        UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.3
            @Override // java.lang.Runnable
            public void run() {
                Lb.gb((View) TTVideoLandingPageActivity.this.ax, i);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.LQ.gq
    public void gb(boolean z, JSONArray jSONArray) {
        if (!z || jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        this.Dy = jSONArray;
    }
}
