package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.ZMn;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private WebView ax;
    private String gb = null;
    private ZMn pFY;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strGq;
        String str;
        String str2;
        bwT bwt;
        String stringExtra;
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.ZMn.pFY(getApplicationContext());
        if (!pn.jK()) {
            finish();
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            stringExtra = getIntent().getStringExtra("_extra_meta");
            String stringExtra2 = getIntent().getStringExtra("_extra_glo_d");
            String stringExtra3 = getIntent().getStringExtra("_privacy_url");
            strGq = getIntent().getStringExtra("_privacy_title");
            str = stringExtra3;
            str2 = stringExtra2;
            bwt = null;
        } else {
            bwT bwtGb = ixo.gb().gb(ixo.gb(getIntent()));
            if (bwtGb == null) {
                finish();
                return;
            }
            String strBwT = bwtGb.bwT();
            String strAx = bwtGb.wIL().ax();
            strGq = bwtGb.wIL().gq();
            str = strAx;
            str2 = strBwT;
            bwt = bwtGb;
            stringExtra = null;
        }
        if (TextUtils.isEmpty(str)) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(this);
        if (Build.VERSION.SDK_INT >= 35) {
            jKVar.setFitsSystemWindows(true);
        }
        jKVar.setBackgroundColor(-1);
        jKVar.setId(520093726);
        jKVar.setOrientation(1);
        jKVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(jKVar);
            int iPFY = Lb.pFY(this, 5.0f);
            int iPFY2 = Lb.pFY(this, 8.0f);
            int iPFY3 = Lb.pFY(this, 10.0f);
            int iPFY4 = Lb.pFY(this, 12.0f);
            int iPFY5 = Lb.pFY(this, 14.0f);
            int iPFY6 = Lb.pFY(this, 20.0f);
            int iPFY7 = Lb.pFY(this, 24.0f);
            int iPFY8 = Lb.pFY(this, 40.0f);
            int iPFY9 = Lb.pFY(this, 44.0f);
            String str3 = str2;
            int iPFY10 = Lb.pFY(this, 191.0f);
            String str4 = str;
            com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(this);
            final String str5 = stringExtra;
            czi.setGravity(15);
            final bwT bwt2 = bwt;
            czi.setLayoutParams(new LinearLayout.LayoutParams(-1, iPFY9));
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
            gqVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY8, iPFY9);
            layoutParams.setMarginStart(iPFY2);
            gqVar.setLayoutParams(layoutParams);
            gqVar.setClickable(true);
            gqVar.setFocusable(true);
            gqVar.setPadding(iPFY5, iPFY4, iPFY5, iPFY4);
            gqVar.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this, "tt_ad_arrow_backward"));
            final com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
            String str6 = strGq;
            gqVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iPFY8, iPFY9);
            layoutParams2.addRule(17, 520093720);
            gqVar2.setLayoutParams(layoutParams2);
            gqVar2.setClickable(true);
            gqVar2.setFocusable(true);
            gqVar2.setPadding(iPFY4, iPFY5, iPFY4, iPFY5);
            gqVar2.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this, "tt_ad_xmark"));
            com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this);
            ofk.setId(YM.eff);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iPFY10, iPFY7);
            layoutParams3.setMarginStart(iPFY);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            ofk.setLayoutParams(layoutParams3);
            ofk.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            ofk.setGravity(17);
            ofk.setSingleLine(true);
            ofk.setTextColor(Color.parseColor("#222222"));
            ofk.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar3 = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
            gqVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iPFY8, iPFY9);
            layoutParams4.addRule(16, 520093742);
            gqVar3.setLayoutParams(layoutParams4);
            gqVar3.setPadding(iPFY3, iPFY4, iPFY3, iPFY4);
            gqVar3.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.jK.gq gqVar4 = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
            gqVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iPFY8, iPFY9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iPFY2);
            gqVar4.setLayoutParams(layoutParams5);
            gqVar4.setPadding(iPFY4, iPFY6, iPFY4, iPFY6);
            gqVar4.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.jK.cHk chk = new com.bytedance.sdk.openadsdk.core.jK.cHk(this, null, R.style.Widget.ProgressBar.Horizontal);
            chk.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, Lb.pFY(this, 2.0f));
            layoutParams6.addRule(12);
            chk.setLayoutParams(layoutParams6);
            chk.setProgress(1);
            chk.setProgressDrawable(Is.gb(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, Lb.pFY(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            czi.addView(gqVar);
            czi.addView(gqVar2);
            czi.addView(ofk);
            czi.addView(gqVar3);
            czi.addView(gqVar4);
            czi.addView(chk);
            czi.addView(view);
            jKVar.addView(czi);
            try {
                WebView webView = new WebView(getApplicationContext());
                this.ax = webView;
                webView.setBackgroundColor(-1);
                jKVar.addView(this.ax, new ViewGroup.LayoutParams(-1, -1));
                gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$1;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_TTWebsiteActivity$1_onClick_d8cd77bea57b26aad36834f5e0ba44d8(view2);
                    }

                    public void safedk_TTWebsiteActivity$1_onClick_d8cd77bea57b26aad36834f5e0ba44d8(View p0) {
                        if (TTWebsiteActivity.this.ax.canGoBack()) {
                            TTWebsiteActivity.this.ax.goBack();
                        } else {
                            TTWebsiteActivity.this.finish();
                        }
                    }
                });
                gqVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$2;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_TTWebsiteActivity$2_onClick_f5f79c59603abad0c3d6c7c1a7e7d495(view2);
                    }

                    public void safedk_TTWebsiteActivity$2_onClick_f5f79c59603abad0c3d6c7c1a7e7d495(View p0) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                gqVar2.setVisibility(4);
                gqVar2.setClickable(false);
                if (!TextUtils.isEmpty(str6)) {
                    ofk.setText(str6);
                }
                gqVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$3;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_TTWebsiteActivity$3_onClick_3f967ff73fae907dadffa55f4069e51e(view2);
                    }

                    public void safedk_TTWebsiteActivity$3_onClick_3f967ff73fae907dadffa55f4069e51e(View p0) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.ax.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.pFY.gb(TTWebsiteActivity.this, intent, null);
                    }
                });
                gqVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$4;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_TTWebsiteActivity$4_onClick_d1bd09a9df9df7b640401a2216204c5c(view2);
                    }

                    public void safedk_TTWebsiteActivity$4_onClick_d1bd09a9df9df7b640401a2216204c5c(View p0) {
                        if (TTWebsiteActivity.this.pFY == null) {
                            TTWebsiteActivity.this.pFY = new ZMn(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.pFY.gb(str5, bwt2);
                            TTWebsiteActivity.this.pFY.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.pFY.show();
                    }
                });
                this.gb = str4;
                if (!TextUtils.isEmpty(str3)) {
                    String strEncode = URLEncoder.encode(str3);
                    if (this.gb.contains("?")) {
                        this.gb += "&gdid_encrypted=" + strEncode;
                    } else {
                        this.gb += "?gdid_encrypted=" + strEncode;
                    }
                }
                if (this.gb == null) {
                    finish();
                    return;
                }
                WebSettings settings = this.ax.getSettings();
                settings.setMixedContentMode(0);
                try {
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(true);
                    settings.setSavePassword(false);
                    settings.setAllowFileAccess(false);
                } catch (Throwable unused) {
                }
                HashMap map = new HashMap();
                map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
                try {
                    this.ax.loadUrl(this.gb, map);
                } catch (Throwable unused2) {
                    this.ax.loadUrl(this.gb);
                }
                this.ax.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.5
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i) {
                        super.onProgressChanged(webView2, i);
                        if (chk != null && !TTWebsiteActivity.this.isFinishing()) {
                            if (i == 100) {
                                chk.setVisibility(8);
                                if (webView2.canGoBack()) {
                                    gqVar2.setVisibility(0);
                                    gqVar2.setClickable(true);
                                    return;
                                } else {
                                    gqVar2.setVisibility(4);
                                    gqVar2.setClickable(false);
                                    return;
                                }
                            }
                            chk.setVisibility(0);
                            chk.setProgress(i);
                        }
                    }
                });
                this.ax.setWebViewClient(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.6
                    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onLoadResource(WebView view2, String url) {
                        super.onLoadResource(view2, url);
                        CreativeInfoManager.onResourceLoaded(h.u, view2, url);
                    }

                    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onPageStarted(WebView view2, String url, Bitmap favicon) {
                        super.onPageStarted(view2, url, favicon);
                        BrandSafetyUtils.onWebViewPageStarted(h.u, view2, url);
                    }

                    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i, String str7, String str8) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$6;->onReceivedError(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V");
                        BrandSafetyUtils.onWebViewReceivedError(h.u, webView2, i, str7, str8);
                        safedk_TTWebsiteActivity$6_onReceivedError_be7cef542c428a3115a14acbd2276592(webView2, i, str7, str8);
                    }

                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 23)
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$6;->onReceivedError(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V");
                        BrandSafetyUtils.onWebViewReceivedError(h.u, webView2, webResourceRequest, webResourceError);
                        safedk_TTWebsiteActivity$6_onReceivedError_ff42c1e7d1ef8c5a9394fa663a0c2f85(webView2, webResourceRequest, webResourceError);
                    }

                    @RequiresApi(api = 23)
                    public void safedk_TTWebsiteActivity$6_onReceivedError_ff42c1e7d1ef8c5a9394fa663a0c2f85(WebView p0, WebResourceRequest p1, WebResourceError p2) {
                        super.onReceivedError(p0, p1, p2);
                        p2.getErrorCode();
                    }

                    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view2, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view2, webResourceRequest, super.shouldInterceptRequest(view2, webResourceRequest));
                    }

                    @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str7) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTWebsiteActivity$6;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                        boolean zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708 = safedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708(webView2, str7);
                        BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView2, str7, zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708);
                        return zSafedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708;
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str7) {
                        super.onPageFinished(webView2, str7);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    public void safedk_TTWebsiteActivity$6_onReceivedError_be7cef542c428a3115a14acbd2276592(WebView p0, int p1, String p2, String p3) {
                        super.onReceivedError(p0, p1, p2, p3);
                    }

                    public boolean safedk_TTWebsiteActivity$6_shouldOverrideUrlLoading_e7cd308ba5f0964178c563e426555708(WebView p0, String p1) {
                        try {
                            Uri uri = Uri.parse(p1);
                            if (!fw.gb(p1)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.pFY.gb(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable unused3) {
                                    return true;
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                });
                com.bytedance.sdk.openadsdk.core.widget.gb.ax.pFY(this.ax);
            } catch (Exception e) {
                CJb.gb("TTAD.TTWebsiteActivity", "onCreate: ", e);
                finish();
            }
        } catch (Throwable unused3) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        Xia.gb(this.ax);
        super.onDestroy();
    }

    public static void gb(Context context, bwT bwt, String str) {
        if (context == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, str, "open_policy");
        if (TextUtils.isEmpty(bwt.wIL().ax())) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            intent.putExtra("_extra_meta", bwt.Cl().toString());
            intent.putExtra("_extra_glo_d", bwt.bwT());
            intent.putExtra("_privacy_url", bwt.wIL().ax());
            intent.putExtra("_privacy_title", bwt.wIL().gq());
        } else {
            intent.putExtra("meta_index", ixo.gb().gb(bwt));
        }
        com.bytedance.sdk.component.utils.pFY.gb(context, intent, null);
    }
}
