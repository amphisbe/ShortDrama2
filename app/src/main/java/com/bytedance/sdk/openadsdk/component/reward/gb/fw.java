package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.id.cHk;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class fw implements com.bytedance.sdk.openadsdk.Rct.Ofk {
    private final AtomicBoolean Czi = new AtomicBoolean(false);
    private int LQ;
    private volatile boolean Ofk;
    private com.bytedance.sdk.component.id.cHk ax;
    private com.bytedance.sdk.openadsdk.core.pFY.Czi cHk;
    private final Activity gb;
    private ImageView gq;
    private final com.bytedance.sdk.openadsdk.component.reward.gb.gb id;
    private boolean jK;
    private final bwT pFY;

    public static class gb implements com.bytedance.sdk.component.jK.YM {
        private final WeakReference<fw> ax;
        private final WeakReference<ImageView> gb;
        private final AtomicBoolean gq;
        private final String pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            fw fwVar;
            ImageView imageView = this.gb.get();
            if (imageView == null || (fwVar = this.ax.get()) == null || is == null) {
                return;
            }
            Object objPFY = is.pFY();
            if (objPFY == null) {
                fwVar.gb(-1, this.pFY);
                return;
            }
            if (objPFY instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objPFY);
            } else if (objPFY instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                    ILil.IL1Iii(objPFY).start();
                }
                imageView.setImageDrawable((Drawable) objPFY);
            }
            this.gq.set(true);
            fwVar.ax();
        }

        public gb(ImageView imageView, String str, fw fwVar, AtomicBoolean atomicBoolean) {
            this.gb = new WeakReference<>(imageView);
            this.pFY = str;
            this.ax = new WeakReference<>(fwVar);
            this.gq = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, @Nullable Throwable th) {
            fw fwVar;
            ImageView imageView = this.gb.get();
            if (imageView == null || (fwVar = this.ax.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            fwVar.gb(-2, this.pFY);
        }
    }

    private void gq() {
        this.ax.jK();
        gb(this.ax);
        this.ax.setDisplayZoomControls(false);
        this.ax.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.fw.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (i == 100) {
                    fw.this.ax();
                }
            }
        });
        this.ax.setWebViewClient(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.fw.4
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
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                BrandSafetyUtils.onWebViewReceivedError(h.u, view, errorCode, description, failingUrl);
            }

            @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders(h.u, view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
            }

            @Override // com.bytedance.sdk.component.id.cHk.gb, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/gb/fw$4;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                boolean zSafedk_fw$4_shouldOverrideUrlLoading_a2b72b8b257f167ad5ae8ef9d0378852 = safedk_fw$4_shouldOverrideUrlLoading_a2b72b8b257f167ad5ae8ef9d0378852(webView, str);
                BrandSafetyUtils.onShouldOverrideUrlLoading(h.u, webView, str, zSafedk_fw$4_shouldOverrideUrlLoading_a2b72b8b257f167ad5ae8ef9d0378852);
                return zSafedk_fw$4_shouldOverrideUrlLoading_a2b72b8b257f167ad5ae8ef9d0378852;
            }

            public boolean safedk_fw$4_shouldOverrideUrlLoading_a2b72b8b257f167ad5ae8ef9d0378852(WebView p0, String p1) {
                if (fw.this.gb(p1)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(p0, p1);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                fw.this.ax();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                String string;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (!webResourceRequest.isForMainFrame()) {
                    return;
                }
                int statusCode = webResourceResponse.getStatusCode();
                if (webResourceRequest.getUrl() != null) {
                    string = webResourceRequest.getUrl().toString();
                } else {
                    string = null;
                }
                fw.this.gb(statusCode, string);
            }
        });
    }

    public void pFY() {
        DeviceUtils.AudioInfoReceiver.pFY(this);
        com.bytedance.sdk.component.id.cHk chk = this.ax;
        if (chk != null) {
            Xia.gb(chk.getWebView());
        }
    }

    public fw(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.id = gbVar;
        this.pFY = gbVar.pFY;
        this.gb = gbVar.Lb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        gb(Integer.MAX_VALUE, (String) null);
    }

    public void gb() {
        DeviceUtils.AudioInfoReceiver.gb(this);
        this.LQ = DeviceUtils.Czi();
        if (this.pFY.tEL() != null) {
            this.cHk = new com.bytedance.sdk.openadsdk.core.pFY.Czi("VAST_END_CARD", this.pFY.tEL()) { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.fw.1
            };
            com.bytedance.sdk.openadsdk.core.Rct.ax axVarAx = this.pFY.tEL().ax();
            if (axVarAx != null) {
                String strJK = axVarAx.jK();
                if (!TextUtils.isEmpty(strJK)) {
                    this.jK = true;
                    this.gq = (ImageView) this.id.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.Ofk);
                    gb(axVarAx.pFY(), axVarAx.ax());
                    com.bytedance.sdk.openadsdk.id.gq.gb(strJK).gb(axVarAx.pFY()).pFY(axVarAx.ax()).jK(Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb())).gq(Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb())).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(this.pFY, strJK, new gb(this.gq, strJK, this, this.Czi)));
                    return;
                }
                com.bytedance.sdk.component.id.cHk chk = (com.bytedance.sdk.component.id.cHk) this.id.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.id);
                this.ax = chk;
                if (chk == null) {
                    return;
                }
                gq();
                String strGq = axVarAx.gq();
                if (strGq != null) {
                    this.jK = true;
                    if (strGq.startsWith("http")) {
                        this.ax.a_(strGq);
                        return;
                    }
                    String strGb = com.bytedance.sdk.openadsdk.core.Rct.jK.gb(strGq);
                    String str = TextUtils.isEmpty(strGb) ? strGq : strGb;
                    this.ax.setDefaultTextEncodingName("UTF -8");
                    this.ax.gb(null, str, "text/html", "UTF-8", null);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Rct.Ofk
    public void pFY(int i) {
        int i2 = this.LQ;
        if (i2 == 0 && i > 0) {
            this.pFY.tEL().gb().id(this.id.bwT.Rct());
        } else if (i2 > 0 && i == 0) {
            this.pFY.tEL().gb().Ofk(this.id.bwT.Rct());
        }
        this.LQ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final int i, final String str) {
        if (this.Ofk) {
            return;
        }
        this.Ofk = true;
        if (i == Integer.MAX_VALUE) {
            bwT bwt = this.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, bwt.gq(), "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.fw.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i);
                        jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.gq.ax.pFY(fw.this.pFY, fw.this.pFY.gq(), "load_vast_endcard_fail", jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    private void gb(com.bytedance.sdk.component.id.cHk chk) {
        chk.setVerticalScrollBarEnabled(false);
        chk.setHorizontalScrollBarEnabled(false);
        chk.setMixedContentMode(0);
        chk.setJavaScriptEnabled(true);
        chk.setJavaScriptCanOpenWindowsAutomatically(true);
        chk.setDomStorageEnabled(true);
        chk.setDatabaseEnabled(true);
        chk.setCacheMode(-1);
        chk.setAllowFileAccess(false);
        chk.setSupportZoom(true);
        chk.setBuiltInZoomControls(true);
        chk.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        chk.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(String str) {
        bwT bwt;
        if (str == null || (bwt = this.pFY) == null || bwt.tEL() == null || this.cHk == null) {
            return false;
        }
        this.pFY.tEL().cHk(str);
        this.cHk.onClick(this.ax);
        return true;
    }

    private void gb(int i, int i2) {
        if (i == 0 || i2 == 0 || this.gq == null) {
            return;
        }
        int iAx = Lb.ax((Context) this.gb);
        int iJK = Lb.jK(this.gb);
        if (i / i2 <= iAx / iJK) {
            iAx = (int) Math.ceil(r5 * r4);
        } else {
            iJK = (int) Math.ceil(r5 / r4);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.gq.getLayoutParams();
        layoutParams.width = iAx;
        layoutParams.height = iJK;
        layoutParams.gravity = 17;
        this.gq.setLayoutParams(layoutParams);
        this.gq.setOnClickListener(this.cHk);
        this.gq.setOnTouchListener(this.cHk);
    }

    public boolean gb(YM ym) {
        com.bytedance.sdk.openadsdk.core.Rct.ax axVarAx;
        if (!this.jK) {
            return false;
        }
        if (this.gq != null && this.Czi.get()) {
            this.gq.setVisibility(0);
        } else {
            com.bytedance.sdk.component.id.cHk chk = this.ax;
            if (chk != null) {
                chk.setVisibility(0);
                if (this.ax.getWebView() != null) {
                    this.ax.getWebView().setOnTouchListener(this.cHk);
                }
            }
        }
        bwT bwt = this.pFY;
        if (bwt == null || bwt.tEL() == null || (axVarAx = this.pFY.tEL().ax()) == null) {
            return true;
        }
        axVarAx.pFY(ym != null ? ym.Rct() : -1L);
        return true;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.pFY.jK jKVar) {
        com.bytedance.sdk.openadsdk.core.pFY.Czi czi = this.cHk;
        if (czi != null) {
            czi.gb(jKVar);
        }
    }
}
