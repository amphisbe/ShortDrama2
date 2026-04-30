package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.BPf;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.eo;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class TTCeilingLandingPageActivity extends TTBaseLandingPageActivity {
    private String Czi;
    private com.bytedance.sdk.component.id.cHk Is;
    private com.bytedance.sdk.openadsdk.common.gq LQ;
    private nU ax;
    private int cHk;
    gb gb;
    private String gq;
    private Rct id;
    private String jK;
    private bwT pFY;

    public interface gb {
        void gb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!pn.jK()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.cHk = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
        bwT bwtGb = ixo.gb().gb(ixo.gb(intent));
        this.pFY = bwtGb;
        if (bwtGb == null) {
            finish();
            return;
        }
        this.Czi = bwtGb.Ofk();
        this.gq = this.pFY.yP();
        this.jK = this.pFY.Ii();
        this.cHk = this.pFY.MIe().getDurationSlotType() != 7 ? 5 : 7;
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        gb(this, axVar);
        setContentView(axVar);
        ax();
    }

    private void ax() {
        nU nUVar = new nU(this);
        this.ax = nUVar;
        nUVar.pFY(this.Is).ax(this.gq).gq(this.jK).gb(this.pFY).pFY(this.cHk).gb(this.pFY.SJ()).jK(this.pFY.YsS()).gb(this.Is).pFY("landingpage_split_ceiling");
    }

    private void gb(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar;
        this.Is = new com.bytedance.sdk.component.id.cHk(context);
        frameLayout.addView(this.Is, new FrameLayout.LayoutParams(-1, -1));
        View viewPFY = com.bytedance.sdk.openadsdk.core.widget.cHk.pFY(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = Lb.pFY(context, 18.0f);
        layoutParams.rightMargin = Lb.pFY(context, 18.0f);
        frameLayout.addView(viewPFY, layoutParams);
        final int iCzi = this.pFY.eo().Czi();
        if (iCzi != 3) {
            gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Lb.pFY(context, 28.0f), Lb.pFY(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = Lb.pFY(context, 18.0f);
            layoutParams2.leftMargin = Lb.pFY(context, 18.0f);
            int iPFY = Lb.pFY(context, 5.0f);
            gqVar.setPadding(iPFY, iPFY, iPFY, iPFY);
            gqVar.setScaleType(ImageView.ScaleType.FIT_XY);
            gqVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
            gqVar.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(gqVar, layoutParams2);
        } else {
            gqVar = null;
        }
        eo.gb(this.Is, this.Czi);
        final WebView webView = this.Is.getWebView();
        viewPFY.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTCeilingLandingPageActivity$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_TTCeilingLandingPageActivity$1_onClick_6bdc0644827fbe565c5d910605de88d3(view);
            }

            public void safedk_TTCeilingLandingPageActivity$1_onClick_6bdc0644827fbe565c5d910605de88d3(View p0) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        Rct rct = new Rct(this.pFY, webView, true);
        this.id = rct;
        rct.gb("landingpage_split_ceiling");
        final cHk.gb gbVar = this.id.gb;
        if (gqVar != null) {
            gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTCeilingLandingPageActivity$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTCeilingLandingPageActivity$2_onClick_1a8fa94fcfa3a4d4a8ddb1293e2ccf48(view);
                }

                public void safedk_TTCeilingLandingPageActivity$2_onClick_1a8fa94fcfa3a4d4a8ddb1293e2ccf48(View p0) {
                    int i = iCzi;
                    if (i == 1) {
                        TTCeilingLandingPageActivity.this.finish();
                    } else if (i != 2) {
                        return;
                    }
                    WebView webView2 = webView;
                    if (webView2 == null || !webView2.canGoBack()) {
                        TTCeilingLandingPageActivity.this.finish();
                        return;
                    }
                    webView.goBack();
                    cHk.gb gbVar2 = gbVar;
                    if (gbVar2 != null) {
                        gbVar2.gb();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.common.gq gqVarGb = iwK.gb(this.pFY, this.Is, this, "landingpage_split_ceiling");
        this.LQ = gqVarGb;
        if (gqVarGb != null) {
            gqVarGb.gb("landingpage_split_ceiling");
            this.LQ.gb();
        }
        iwK.gb(this.pFY, this.Is, true);
        this.gb = new gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.gb
            public void gb() {
                if (TTCeilingLandingPageActivity.this.pFY.eo().Ofk() == BPf.pFY) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        com.bytedance.sdk.openadsdk.core.widget.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.widget.gb.jK(this, this.ax, this.gq, this.LQ, this.id, true, true, this.gb) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.4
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
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        };
        jKVar.gb(this.pFY);
        com.bytedance.sdk.openadsdk.core.widget.gb.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.widget.gb.gq(this.ax, this.id, this.LQ) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.gb.gq, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i) {
                super.onProgressChanged(webView2, i);
            }
        };
        com.bytedance.sdk.component.id.cHk chk = this.Is;
        if (chk != null) {
            chk.setWebViewClient(jKVar);
            this.Is.setWebChromeClient(gqVar2);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTCeilingLandingPageActivity$6;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                    return safedk_TTCeilingLandingPageActivity$6_onTouch_cf571c44cfb2e3ba3a2bb1ec5b82702b(view, motionEvent);
                }

                public boolean safedk_TTCeilingLandingPageActivity$6_onTouch_cf571c44cfb2e3ba3a2bb1ec5b82702b(View p0, MotionEvent p1) {
                    if (TTCeilingLandingPageActivity.this.id == null) {
                        return false;
                    }
                    TTCeilingLandingPageActivity.this.id.gb(p1);
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.7
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (TTCeilingLandingPageActivity.this.id != null) {
                        TTCeilingLandingPageActivity.this.id.pFY(i2);
                    }
                }
            });
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        Rct rct = this.id;
        if (rct != null) {
            rct.Ofk();
        }
    }
}
