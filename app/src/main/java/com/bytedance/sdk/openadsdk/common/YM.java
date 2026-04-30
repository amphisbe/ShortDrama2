package com.bytedance.sdk.openadsdk.common;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.gb.cHk;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class YM {
    private ImageView Czi;
    private cHk.gb Ofk;
    private final bwT ax;
    private ImageView cHk;
    private final LinearLayout gb;
    private final String gq;
    private final Context jK;
    private final com.bytedance.sdk.component.id.cHk pFY;

    private void ax() {
        this.cHk = (ImageView) this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.lm);
        this.Czi = (ImageView) this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.fOT);
        ImageView imageView = (ImageView) this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.yF);
        ImageView imageView2 = (ImageView) this.gb.findViewById(com.bytedance.sdk.openadsdk.utils.YM.gX);
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YM.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/YM$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_YM$1_onClick_e8170211ab2d8a80e64b0bbcced20e76(view);
            }

            public void safedk_YM$1_onClick_e8170211ab2d8a80e64b0bbcced20e76(View p0) {
                View p02 = YM.this.pFY;
                if (p02 == null || !YM.this.pFY.id()) {
                    return;
                }
                if (YM.this.Ofk != null) {
                    YM.this.Ofk.gb();
                }
                YM.this.gb("backward");
                YM.this.pFY.LQ();
            }
        });
        this.Czi.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YM.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/YM$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_YM$2_onClick_f03b5ea1d2731ab86f67ce92a0c17a83(view);
            }

            public void safedk_YM$2_onClick_f03b5ea1d2731ab86f67ce92a0c17a83(View p0) {
                View p02 = YM.this.pFY;
                if (p02 == null || !YM.this.pFY.Is()) {
                    return;
                }
                YM.this.gb("forward");
                YM.this.pFY.Rct();
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YM.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/YM$3;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_YM$3_onClick_32b2a3c2216ebfb75e576e489f46fa9d(view);
            }

            public void safedk_YM$3_onClick_32b2a3c2216ebfb75e576e489f46fa9d(View p0) {
                View p02 = YM.this.pFY;
                if (p02 != null) {
                    YM.this.pFY("refresh");
                    YM.this.pFY.Ofk();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YM.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/YM$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_YM$4_onClick_451afb2427d7f29d0b9d5e796e1e65f8(view);
            }

            public void safedk_YM$4_onClick_451afb2427d7f29d0b9d5e796e1e65f8(View p0) {
                View p02 = YM.this.pFY;
                if (p02 != null) {
                    YM.this.pFY("external_btn_click");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    String url = YM.this.pFY.getUrl();
                    if (TextUtils.isEmpty(url)) {
                        return;
                    }
                    intent.setData(Uri.parse(url));
                    com.bytedance.sdk.component.utils.pFY.gb(YM.this.jK, intent, null);
                }
            }
        });
        this.gb.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.YM.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/YM$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_YM$5_onClick_9b1bbc9cb61361796fc67e03b3b87072(view);
            }

            public void safedk_YM$5_onClick_9b1bbc9cb61361796fc67e03b3b87072(View p0) {
            }
        });
        this.cHk.setClickable(false);
        this.Czi.setClickable(false);
        ImageView imageView3 = this.cHk;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView3.setColorFilter(color, mode);
        this.Czi.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
    }

    public YM(Context context, LinearLayout linearLayout, com.bytedance.sdk.component.id.cHk chk, bwT bwt, String str) {
        this.jK = context;
        this.gb = linearLayout;
        this.pFY = chk;
        this.ax = bwt;
        this.gq = str;
        ax();
    }

    public void gb(WebView webView, cHk.gb gbVar) {
        this.Ofk = gbVar;
        try {
            if (this.cHk != null) {
                if (webView.canGoBack()) {
                    this.cHk.setClickable(true);
                    this.cHk.clearColorFilter();
                } else {
                    this.cHk.setClickable(false);
                    this.cHk.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.Czi != null) {
                if (webView.canGoForward()) {
                    this.Czi.setClickable(true);
                    this.Czi.clearColorFilter();
                } else {
                    this.Czi.setClickable(false);
                    this.Czi.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void pFY() {
        if (this.gb.getAlpha() == 1.0f) {
            ObjectAnimator.ofFloat(this.gb, "alpha", 1.0f, 0.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.pFY.getWebView() != null && (webBackForwardListCopyBackForwardList = this.pFY.getWebView().copyBackForwardList()) != null) {
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(webBackForwardListCopyBackForwardList.getCurrentIndex()).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.pFY.getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("first_page", Integer.valueOf(webBackForwardListCopyBackForwardList.getCurrentIndex() == 0 ? 1 : 0));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.ax, this.gq, str, jSONObject, (com.bytedance.sdk.openadsdk.gq.Czi) null, (com.bytedance.sdk.openadsdk.gq.pFY.gb) null);
    }

    public void gb() {
        if (this.gb.getAlpha() == 0.0f) {
            ObjectAnimator.ofFloat(this.gb, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str) {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.pFY.getWebView() != null && (webBackForwardListCopyBackForwardList = this.pFY.getWebView().copyBackForwardList()) != null) {
                int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
                String url = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex).getUrl();
                if (TextUtils.isEmpty(url)) {
                    url = this.pFY.getUrl();
                }
                String url2 = "";
                if (str.equals("backward")) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1).getUrl();
                }
                int i = 1;
                if (str.equals("forward")) {
                    url2 = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex + 1).getUrl();
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("url", url);
                jSONObject2.putOpt("next_url", url2);
                if (webBackForwardListCopyBackForwardList.getCurrentIndex() != 0) {
                    i = 0;
                }
                jSONObject2.putOpt("first_page", Integer.valueOf(i));
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.ax, this.gq, str, jSONObject, (com.bytedance.sdk.openadsdk.gq.Czi) null, (com.bytedance.sdk.openadsdk.gq.pFY.gb) null);
    }
}
