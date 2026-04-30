package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.Rct;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.YM;
import com.bytedance.sdk.openadsdk.common.kf;
import com.bytedance.sdk.openadsdk.common.pn;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements com.bytedance.sdk.openadsdk.LQ.gq {
    private long Ah;
    TTAdDislikeToast Bn;
    private boolean Cp;
    private LinearLayout FR;
    private View HMo;
    private com.bytedance.sdk.openadsdk.core.widget.gb.jK KiD;
    private PAGLogoView Kj;
    private YM TXb;
    private boolean VsY;
    private View jtD;
    private TextView sNp;
    private TextView tR;
    kf td;
    private com.bytedance.sdk.openadsdk.common.gq wQM;
    private Rct xQf;
    private boolean sF = false;
    final AtomicBoolean ChH = new AtomicBoolean(false);
    final AtomicBoolean cP = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        bwT bwt;
        com.bytedance.sdk.component.id.cHk chk;
        super.onCreate(bundle);
        if (!pn.jK() || (bwt = this.kf) == null || (chk = ((TTVideoLandingPageActivity) this).gb) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.gq gqVarGb = iwK.gb(bwt, chk, this.jK, this.pst);
        this.wQM = gqVarGb;
        if (gqVarGb != null) {
            gqVarGb.gb("landingpage_split_screen");
        }
        this.Cp = ZMn.gq().BPf();
        if (((TTVideoLandingPageActivity) this).gb.getWebView() != null) {
            ((TTVideoLandingPageActivity) this).gb.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.1
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    com.bytedance.sdk.openadsdk.gq.Rct rct = TTVideoLandingPageLink2Activity.this.iwK;
                    if (rct != null) {
                        rct.pFY(i2);
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.widget.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.widget.gb.jK(this.jK, this.id, this.cHk, this.wQM, this.iwK, true) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded(h.u, view, url);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$7;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V");
                BrandSafetyUtils.onWebViewPageStarted(h.u, webView, str);
                safedk_TTVideoLandingPageLink2Activity$7_onPageStarted_140514f9f2d1e7ada0c927690edcd0ba(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
                BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, view, url, zShouldOverrideUrlLoading);
                return zShouldOverrideUrlLoading;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.jK, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.HMo != null && !TTVideoLandingPageLink2Activity.this.VsY) {
                        TTVideoLandingPageLink2Activity.this.HMo.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.FR != null) {
                        TTVideoLandingPageLink2Activity.this.FR.setVisibility(0);
                    }
                    TTVideoLandingPageLink2Activity.this.sF = true;
                    TTVideoLandingPageLink2Activity.this.YM();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.gq.ax.gb(tTVideoLandingPageLink2Activity.kf, tTVideoLandingPageLink2Activity.pst, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Ah, true);
                } catch (Throwable unused) {
                }
            }

            public void safedk_TTVideoLandingPageLink2Activity$7_onPageStarted_140514f9f2d1e7ada0c927690edcd0ba(WebView p0, String p1, Bitmap p2) {
                super.onPageStarted(p0, p1, p2);
                TTVideoLandingPageLink2Activity.this.Ah = System.currentTimeMillis();
            }
        };
        this.KiD = jKVar;
        jKVar.gb(this.kf);
        ((TTVideoLandingPageActivity) this).gb.setWebViewClient(this.KiD);
        ((TTVideoLandingPageActivity) this).gb.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.id, this.iwK, this.wQM) { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageLink2Activity.this.Cp && TTVideoLandingPageLink2Activity.this.TXb != null && i == 100) {
                    TTVideoLandingPageLink2Activity.this.TXb.gb(webView, TTVideoLandingPageLink2Activity.this.jnv);
                }
                if (TTVideoLandingPageLink2Activity.this.xQf != null) {
                    TTVideoLandingPageLink2Activity.this.xQf.gb(i);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YM.gWb);
        if (textView != null && this.kf.BPf() != null) {
            textView.setText(this.kf.BPf().jK());
        }
        bwT bwt2 = this.kf;
        pn.ax().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTVideoLandingPageLink2Activity.this.VsY = true;
                    if (TTVideoLandingPageLink2Activity.this.xQf != null) {
                        TTVideoLandingPageLink2Activity.this.xQf.pFY();
                    }
                    TTVideoLandingPageLink2Activity.this.jtD.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.Kj != null) {
                        TTVideoLandingPageLink2Activity.this.Kj.setVisibility(0);
                    }
                    if (TTVideoLandingPageLink2Activity.this.sF) {
                        return;
                    }
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    com.bytedance.sdk.openadsdk.gq.ax.gb(tTVideoLandingPageLink2Activity.kf, tTVideoLandingPageLink2Activity.pst, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Ah, false);
                } catch (Exception unused) {
                }
            }
        }, (bwt2 == null || bwt2.BPf() == null) ? 10000L : this.kf.BPf().gb() * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YM() {
        Rct rct = this.xQf;
        if (rct != null) {
            rct.pFY();
        }
    }

    private void ZMn() {
        TTAdDislikeToast tTAdDislikeToast = this.Bn;
        if (tTAdDislikeToast == null) {
            return;
        }
        tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
    }

    private void fw() {
        try {
            if (this.td == null) {
                kf kfVar = new kf(this.jK, this.kf);
                this.td = kfVar;
                kfVar.setDislikeSource("landing_page");
                this.td.setCallback(new kf.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.6
                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(View view) {
                        TTVideoLandingPageLink2Activity.this.ChH.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void gb(FilterWord filterWord) {
                        if (TTVideoLandingPageLink2Activity.this.cP.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        TTVideoLandingPageLink2Activity.this.cP.set(true);
                        TTVideoLandingPageLink2Activity.this.BPf();
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                    public void pFY(View view) {
                        TTVideoLandingPageLink2Activity.this.ChH.set(false);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
            frameLayout.addView(this.td);
            if (this.Bn == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.jK);
                this.Bn = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf() {
        com.bytedance.sdk.openadsdk.gq.ax.gb(this.kf, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public boolean Czi() {
        int i = this.Rct;
        return i == 5 || i == 15 || i == 50;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void Is() {
        super.Is();
        bwT bwt = this.kf;
        if (bwt != null) {
            bwt.LQ(true);
        }
        TextView textView = this.sNp;
        if (textView != null) {
            textView.setText(gq());
            this.sNp.setClickable(true);
            this.sNp.setOnClickListener(this.we);
            this.sNp.setOnTouchListener(this.we);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public View ax() {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(this);
        if (Build.VERSION.SDK_INT >= 35) {
            jKVar.setFitsSystemWindows(true);
        }
        jKVar.setOrientation(1);
        jKVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        jKVar.addView(axVar, new LinearLayout.LayoutParams(-1, Lb.pFY(this, 220.0f)));
        View axVar2 = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        axVar2.setId(com.bytedance.sdk.openadsdk.utils.YM.Xia);
        axVar.addView(axVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(this);
        jKVar2.setOrientation(0);
        jKVar2.setPadding(0, Lb.pFY(this, 20.0f), 0, 0);
        axVar.addView(jKVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        jKVar2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.kf kfVar = new com.bytedance.sdk.openadsdk.core.widget.kf(this);
        kfVar.setId(520093713);
        kfVar.setGravity(17);
        kfVar.setText(com.bytedance.sdk.component.utils.bwT.gb(this, "tt_reward_feedback"));
        kfVar.setTextColor(-1);
        kfVar.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, Lb.pFY(this, 28.0f));
        int iPFY = Lb.pFY(this, 16.0f);
        layoutParams2.rightMargin = iPFY;
        layoutParams2.leftMargin = iPFY;
        jKVar2.addView(kfVar, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.pn pnVar = new com.bytedance.sdk.openadsdk.core.widget.pn(this);
        pnVar.setId(com.bytedance.sdk.openadsdk.utils.YM.iwK);
        pnVar.setPadding(Lb.pFY(this, 7.0f), Lb.pFY(this, 7.0f), Lb.pFY(this, 7.0f), Lb.pFY(this, 7.0f));
        pnVar.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Lb.pFY(this, 28.0f), Lb.pFY(this, 28.0f));
        layoutParams3.rightMargin = Lb.pFY(this, 12.0f);
        jKVar2.addView(pnVar, layoutParams3);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(this);
        czi.setVisibility(8);
        czi.setId(com.bytedance.sdk.openadsdk.utils.YM.Lb);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = Lb.pFY(this, 10.0f);
        jKVar.addView(czi, layoutParams4);
        com.bytedance.sdk.openadsdk.core.widget.gb gbVar = new com.bytedance.sdk.openadsdk.core.widget.gb(this);
        gbVar.setId(com.bytedance.sdk.openadsdk.utils.YM.Dy);
        gbVar.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        gbVar.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Lb.pFY(this, 44.0f), Lb.pFY(this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = Lb.pFY(this, 5.0f);
        czi.addView(gbVar, layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        int i = com.bytedance.sdk.openadsdk.utils.YM.HzY;
        ofk.setId(i);
        ofk.setBackground(Is.gb(this, "tt_circle_solid_mian"));
        ofk.setGravity(17);
        ofk.setTextColor(-1);
        ofk.setTextSize(2, 19.0f);
        ofk.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(Lb.pFY(this, 44.0f), Lb.pFY(this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = Lb.pFY(this, 5.0f);
        czi.addView(ofk, layoutParams6);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        ofk2.setId(com.bytedance.sdk.openadsdk.utils.YM.jnv);
        ofk2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk2.setEllipsize(truncateAt);
        ofk2.setTextColor(Color.parseColor("#e5000000"));
        ofk2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(15);
        layoutParams7.leftMargin = Lb.pFY(this, 5.0f);
        layoutParams7.rightMargin = Lb.pFY(this, 80.0f);
        layoutParams7.addRule(1, i);
        czi.addView(ofk2, layoutParams7);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        ofk3.setId(com.bytedance.sdk.openadsdk.utils.YM.QLD);
        ofk3.setClickable(true);
        ofk3.setMaxLines(1);
        ofk3.setEllipsize(truncateAt);
        ofk3.setFocusable(true);
        ofk3.setGravity(17);
        ofk3.setText(com.bytedance.sdk.component.utils.bwT.gb(this, "tt_video_mobile_go_detail"));
        ofk3.setTextColor(-1);
        ofk3.setTextSize(2, 14.0f);
        ofk3.setPadding(Lb.pFY(this, 2.0f), Lb.pFY(this, 2.0f), Lb.pFY(this, 2.0f), Lb.pFY(this, 2.0f));
        ofk3.setBackground(Is.gb(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(Lb.pFY(this, 90.0f), Lb.pFY(this, 36.0f));
        layoutParams8.addRule(11);
        layoutParams8.addRule(15);
        layoutParams8.rightMargin = Lb.pFY(this, 5.0f);
        czi.addView(ofk3, layoutParams8);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar3 = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        jKVar.addView(axVar3, new LinearLayout.LayoutParams(-1, -1));
        View chk = new com.bytedance.sdk.component.id.cHk(this);
        chk.setId(com.bytedance.sdk.openadsdk.utils.YM.we);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams9.topMargin = Lb.pFY(this, 2.0f);
        axVar3.addView(chk, layoutParams9);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi2 = new com.bytedance.sdk.openadsdk.core.jK.Czi(this);
        czi2.setId(com.bytedance.sdk.openadsdk.utils.YM.td);
        czi2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        axVar3.addView(czi2, new FrameLayout.LayoutParams(-1, -1));
        View rct = new Rct(this);
        rct.setId(com.bytedance.sdk.openadsdk.utils.YM.Bn);
        czi2.addView(rct, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(this);
        jKVar3.setId(com.bytedance.sdk.openadsdk.utils.YM.UF);
        jKVar3.setOrientation(1);
        jKVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams10.addRule(13);
        czi2.addView(jKVar3, layoutParams10);
        com.bytedance.sdk.openadsdk.core.widget.ZMn zMn = new com.bytedance.sdk.openadsdk.core.widget.ZMn(this);
        zMn.setId(com.bytedance.sdk.openadsdk.utils.YM.ChH);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(Lb.pFY(this, 80.0f), Lb.pFY(this, 80.0f));
        layoutParams11.gravity = 17;
        jKVar3.addView(zMn, layoutParams11);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        ofk4.setId(com.bytedance.sdk.openadsdk.utils.YM.cP);
        ofk4.setTextColor(Color.parseColor("#161823"));
        ofk4.setTextSize(0, Lb.pFY(this, 24.0f));
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        layoutParams12.topMargin = Lb.pFY(this, 12.0f);
        jKVar3.addView(ofk4, layoutParams12);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk5 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        ofk5.setId(com.bytedance.sdk.openadsdk.utils.YM.xQf);
        ofk5.setTextColor(Color.parseColor("#80161823"));
        ofk5.setTextSize(0, Lb.pFY(this, 16.0f));
        ofk5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams13.gravity = 17;
        int iPFY2 = Lb.pFY(this, 60.0f);
        layoutParams13.rightMargin = iPFY2;
        layoutParams13.leftMargin = iPFY2;
        layoutParams13.topMargin = Lb.pFY(this, 8.0f);
        jKVar3.addView(ofk5, layoutParams13);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk6 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
        ofk6.setId(com.bytedance.sdk.openadsdk.utils.YM.HMo);
        ofk6.setGravity(17);
        ofk6.setTextColor(-1);
        ofk6.setText(com.bytedance.sdk.component.utils.bwT.gb(this, "tt_video_mobile_go_detail"));
        ofk6.setBackground(Is.gb(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(Lb.pFY(this, 255.0f), Lb.pFY(this, 44.0f));
        layoutParams14.gravity = 17;
        layoutParams14.topMargin = Lb.pFY(this, 32.0f);
        jKVar3.addView(ofk6, layoutParams14);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.Kj = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.YM.jtD);
        this.Kj.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams(-2, Lb.pFY(this, 14.0f));
        layoutParams15.addRule(12);
        layoutParams15.leftMargin = Lb.pFY(this, 18.0f);
        layoutParams15.bottomMargin = Lb.pFY(this, 61.0f);
        czi2.addView(this.Kj, layoutParams15);
        View pnVar2 = new com.bytedance.sdk.openadsdk.common.pn(this, new pn.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.10
            @Override // com.bytedance.sdk.openadsdk.common.pn.gb
            public View gb(Context context) {
                return new com.bytedance.sdk.openadsdk.common.Czi(context);
            }
        });
        pnVar2.setId(com.bytedance.sdk.openadsdk.utils.YM.VsY);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, Lb.pFY(this, 48.0f));
        layoutParams16.gravity = 81;
        axVar3.addView(pnVar2, layoutParams16);
        View pnVar3 = new com.bytedance.sdk.openadsdk.common.pn(this, new pn.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.11
            @Override // com.bytedance.sdk.openadsdk.common.pn.gb
            public View gb(Context context) {
                return new com.bytedance.sdk.openadsdk.common.Ofk(context);
            }
        });
        pnVar3.setId(com.bytedance.sdk.openadsdk.utils.YM.tR);
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(-1, Lb.pFY(this, 44.0f));
        layoutParams17.gravity = 80;
        axVar3.addView(pnVar3, layoutParams17);
        return jKVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void cHk() {
        if (!Czi()) {
            try {
                ImageView imageView = new ImageView(this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.kf.lbW().get(0), imageView, this.kf);
                this.Is.setVisibility(0);
                this.Is.removeAllViews();
                this.Is.addView(imageView);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$5;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view);
                        safedk_TTVideoLandingPageLink2Activity$5_onClick_9fee6148bff7bd1fe5405435fc5d12f6(view);
                    }

                    public void safedk_TTVideoLandingPageLink2Activity$5_onClick_9fee6148bff7bd1fe5405435fc5d12f6(View p0) {
                        com.bytedance.sdk.openadsdk.gq.ax.pFY(TTVideoLandingPageLink2Activity.this.kf, "landingpage_split_screen");
                    }
                });
                return;
            } catch (Exception unused) {
                return;
            }
        }
        super.cHk();
        com.bytedance.sdk.openadsdk.core.Db.pFY.cHk chk = this.Db;
        if (chk != null) {
            if (chk.getNativeVideoController() != null) {
                this.Db.getNativeVideoController().gb(false);
                this.Db.getNativeVideoController().cHk(false);
                this.Is.setClickable(true);
                this.Is.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.3
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$3;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                        return safedk_TTVideoLandingPageLink2Activity$3_onTouch_fbfa42fcd09872eeca58acfca8fa69ec(view, motionEvent);
                    }

                    public boolean safedk_TTVideoLandingPageLink2Activity$3_onTouch_fbfa42fcd09872eeca58acfca8fa69ec(View p0, MotionEvent p1) {
                        if (p1.getAction() == 0) {
                            TTVideoLandingPageLink2Activity.this.kf();
                            return false;
                        }
                        return false;
                    }
                });
            }
            this.Db.getNativeVideoController().gb(new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.4
                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb() {
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void pFY(long j, int i) {
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb(long j, int i) {
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb(long j, long j2) {
                    if (TTVideoLandingPageLink2Activity.this.tR != null) {
                        int iMax = (int) Math.max(0L, (j2 - j) / 1000);
                        TTVideoLandingPageLink2Activity.this.tR.setText(String.valueOf(iMax));
                        if (iMax <= 0) {
                            TTVideoLandingPageLink2Activity.this.tR.setVisibility(8);
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    public void jK() {
        TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity;
        super.jK();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(com.bytedance.sdk.component.utils.bwT.gb(ZMn.gb(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$12;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTVideoLandingPageLink2Activity$12_onClick_894a37655b01d0c1a7c730b2114f467f(view);
                }

                public void safedk_TTVideoLandingPageLink2Activity$12_onClick_894a37655b01d0c1a7c730b2114f467f(View p0) {
                    TTVideoLandingPageLink2Activity.this.pn();
                }
            });
        }
        this.tR = (TextView) findViewById(520093714);
        this.xQf = (Rct) findViewById(com.bytedance.sdk.openadsdk.utils.YM.Bn);
        this.HMo = findViewById(com.bytedance.sdk.openadsdk.utils.YM.td);
        this.jtD = findViewById(com.bytedance.sdk.openadsdk.utils.YM.UF);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YM.cP);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YM.xQf);
        com.bytedance.sdk.openadsdk.core.widget.ZMn zMn = (com.bytedance.sdk.openadsdk.core.widget.ZMn) findViewById(com.bytedance.sdk.openadsdk.utils.YM.ChH);
        this.sNp = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YM.HMo);
        if (this.kf.SMs() != null && !TextUtils.isEmpty(this.kf.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.kf.SMs(), zMn, this.kf);
        }
        textView2.setText(this.kf.Bt());
        textView3.setText(this.kf.Iye());
        View viewFindViewById = findViewById(com.bytedance.sdk.openadsdk.utils.YM.jtD);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$13;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_TTVideoLandingPageLink2Activity$13_onClick_c48c78cdf038801b4a80a07480afd49e(view);
            }

            public void safedk_TTVideoLandingPageLink2Activity$13_onClick_c48c78cdf038801b4a80a07480afd49e(View p0) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity2 = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.gb(tTVideoLandingPageLink2Activity2.jK, tTVideoLandingPageLink2Activity2.kf, tTVideoLandingPageLink2Activity2.pst);
            }
        });
        if (viewFindViewById instanceof PAGLogoView) {
            ((PAGLogoView) viewFindViewById).initData(this.kf);
        }
        com.bytedance.sdk.component.id.cHk chk = ((TTVideoLandingPageActivity) this).gb;
        if (chk != null && chk.getWebView() != null) {
            iwK.gb(this.kf, ((TTVideoLandingPageActivity) this).gb);
        }
        boolean zBPf = ZMn.gq().BPf();
        this.Cp = zBPf;
        if (zBPf) {
            ((com.bytedance.sdk.openadsdk.common.pn) findViewById(com.bytedance.sdk.openadsdk.utils.YM.tR)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(com.bytedance.sdk.openadsdk.utils.YM.WM);
            this.FR = linearLayout;
            linearLayout.setVisibility(8);
            tTVideoLandingPageLink2Activity = this;
            tTVideoLandingPageLink2Activity.TXb = new YM(tTVideoLandingPageLink2Activity, this.FR, ((TTVideoLandingPageActivity) this).gb, this.kf, "landingpage_split_screen");
            if (((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).gb.getWebView() != null) {
                ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).gb.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.14
                    float gb = 0.0f;

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$14;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                        return safedk_TTVideoLandingPageLink2Activity$14_onTouch_a34d5a4f92d5a6c1e5ed04d7ec9967ed(view, motionEvent);
                    }

                    public boolean safedk_TTVideoLandingPageLink2Activity$14_onTouch_a34d5a4f92d5a6c1e5ed04d7ec9967ed(View p0, MotionEvent p1) {
                        if (p1.getAction() == 0) {
                            this.gb = p1.getY();
                        }
                        com.bytedance.sdk.openadsdk.gq.Rct rct = TTVideoLandingPageLink2Activity.this.iwK;
                        if (rct != null) {
                            rct.gb(p1);
                        }
                        if (TTVideoLandingPageLink2Activity.this.wQM != null) {
                            TTVideoLandingPageLink2Activity.this.wQM.gb(p1);
                        }
                        if (p1.getAction() == 2) {
                            float y = p1.getY();
                            float f = this.gb;
                            if (y - f > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.TXb != null) {
                                    TTVideoLandingPageLink2Activity.this.TXb.gb();
                                }
                                return false;
                            }
                            if (y - f < -8.0f && TTVideoLandingPageLink2Activity.this.TXb != null) {
                                TTVideoLandingPageLink2Activity.this.TXb.pFY();
                            }
                        }
                        return false;
                    }
                });
            }
        } else {
            tTVideoLandingPageLink2Activity = this;
            if (((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).gb.getWebView() != null) {
                ((TTVideoLandingPageActivity) tTVideoLandingPageLink2Activity).gb.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity.2
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTVideoLandingPageLink2Activity$2;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                        return safedk_TTVideoLandingPageLink2Activity$2_onTouch_e07c7ecb533d7d8a1fd10db6e64ff98c(view, motionEvent);
                    }

                    public boolean safedk_TTVideoLandingPageLink2Activity$2_onTouch_e07c7ecb533d7d8a1fd10db6e64ff98c(View p0, MotionEvent p1) {
                        com.bytedance.sdk.openadsdk.gq.Rct rct = TTVideoLandingPageLink2Activity.this.iwK;
                        if (rct != null) {
                            rct.gb(p1);
                        }
                        if (TTVideoLandingPageLink2Activity.this.wQM == null) {
                            return false;
                        }
                        TTVideoLandingPageLink2Activity.this.wQM.gb(p1);
                        return false;
                    }
                });
            }
        }
        Rct rct = tTVideoLandingPageLink2Activity.xQf;
        if (rct != null) {
            rct.gb(tTVideoLandingPageLink2Activity.kf);
        }
    }

    public void pn() {
        if (isFinishing()) {
            return;
        }
        if (this.cP.get()) {
            ZMn();
            return;
        }
        if (this.td == null) {
            fw();
        }
        kf kfVar = this.td;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void BPf() {
        TTAdDislikeToast tTAdDislikeToast;
        if (!isFinishing() && (tTAdDislikeToast = this.Bn) != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Rct rct = this.xQf;
        if (rct != null) {
            rct.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        YM();
        if (!this.VsY && this.iwK != null && ((TTVideoLandingPageActivity) this).gb != null && this.xQf.getVisibility() == 8) {
            this.iwK.gb(((TTVideoLandingPageActivity) this).gb);
        }
        super.onDestroy();
    }
}
