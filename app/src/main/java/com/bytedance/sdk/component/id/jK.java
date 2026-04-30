package com.bytedance.sdk.component.id;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.id.cHk;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.safedk.android.utils.n;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK extends WebView {
    private boolean ax;
    private ax cHk;
    public long gb;
    private boolean gq;
    private boolean jK;
    private final HashSet<String> pFY;

    public jK(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.pFY = new HashSet<>();
        this.gb = System.currentTimeMillis();
        gb();
    }

    private void safedk_webview_jK_webviewAddJavascriptInterface_47e6e9afc78d975e01d6f821eca67d83(Object p1, String p2) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/id/jK;->safedk_webview_jK_webviewAddJavascriptInterface_47e6e9afc78d975e01d6f821eca67d83(Ljava/lang/Object;Ljava/lang/String;)V");
        Logger.d("SafeDKNetwork", "onAddedJavascriptInterface invoked, WebView address: ", this, ", SDK_PACKAGE_NAME: ", h.u, " object is: ", p1, " and name: ", p2);
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(h.u);
        if (adNetworkDiscoveryJ != null) {
            adNetworkDiscoveryJ.a((WebView) this, p1);
        } else {
            Logger.d("SafeDKNetwork", "onAddedJavascriptInterface invoked, discovery not found for sdk: ", h.u, ", add to pending list");
            d.b((WebView) this, p1);
        }
        super.addJavascriptInterface(p1, p2);
    }

    private void safedk_webview_jK_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(String p1, String p2, String p3, String p4, String p5) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/id/jK;->safedk_webview_jK_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().p()) {
            Logger.d("SafeDKNetwork", "webviewLoadDataWithBaseURL: ", p1, ", WebView address : ", toString(), ", isOnUiThread = ", Boolean.valueOf(n.c()), ", SDK_PACKAGE_NAME = ", h.u);
            CreativeInfoManager.a(p1, p2, this, h.u);
            SafeDKWebAppInterface.a(h.u, (WebView) this, p2, true);
        }
        AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(h.u);
        if (adNetworkDiscoveryJ != null) {
            p2 = adNetworkDiscoveryJ.a(this, p1, p2);
        }
        super.loadDataWithBaseURL(p1, p2, p3, p4, p5);
    }

    private void safedk_webview_jK_webviewLoadUrl_9734b466488e157cba9b069557de2b55(String p1, Map p2) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/id/jK;->safedk_webview_jK_webviewLoadUrl_9734b466488e157cba9b069557de2b55(Ljava/lang/String;Ljava/util/Map;)V");
        Logger.d("SafeDKNetwork", "webviewLoadUrl. url: ", p1, ", WebView address : ", toString(), "  SDK_PACKAGE_NAME = ", h.u);
        if (SafeDK.getInstance() != null && SafeDK.getInstance().p()) {
            if (TextUtils.isEmpty(p1) || p1.startsWith("javascript:")) {
                Logger.d("SafeDKNetwork", "webviewLoadUrl loadUrl url is null or a javascript command : ", p1);
            } else {
                NetworkBridge.logWebviewLoadURLRequest(h.u, this, p1);
                AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(h.u);
                if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.d().b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                    CreativeInfoManager.a(p1, (String) null, this, h.u);
                }
                SafeDKWebAppInterface.a(h.u, (WebView) this, p1, true);
            }
        }
        super.loadUrl(p1, p2);
    }

    private void safedk_webview_jK_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/id/jK;->safedk_webview_jK_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        Logger.d("SafeDKNetwork", "webviewLoadUrl2. url: ", p1, ", WebView address : ", toString(), ", SDK_PACKAGE_NAME = ", h.u);
        if (SafeDK.getInstance() != null && SafeDK.getInstance().p()) {
            if (TextUtils.isEmpty(p1) || p1.startsWith("javascript:")) {
                Logger.d("SafeDKNetwork", "webviewLoadUrl2 loadUrl url is null or a javascript command : ", p1);
            } else {
                NetworkBridge.logWebviewLoadURLRequest(h.u, this, p1);
                AdNetworkDiscovery adNetworkDiscoveryJ = CreativeInfoManager.j(h.u);
                if (adNetworkDiscoveryJ != null && adNetworkDiscoveryJ.d().b(AdNetworkConfiguration.USE_WEBVIEW_LOADURL_AS_RESOURCE_LOADED_INDICATION)) {
                    CreativeInfoManager.a(p1, (String) null, this, h.u);
                }
                SafeDKWebAppInterface.a(h.u, (WebView) this, p1, true);
            }
        }
        super.loadUrl(p1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.ax || this.jK) {
            return;
        }
        try {
            safedk_webview_jK_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    private void pFY() {
        if (this.ax) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it = this.pFY.iterator();
        while (it.hasNext()) {
            super.removeJavascriptInterface(it.next());
        }
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        if (this.ax || this.jK) {
            return;
        }
        super.clearCache(z);
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.ax && !this.jK) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.ax || this.jK) {
            return;
        }
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i) {
        if (this.ax || this.jK) {
            return;
        }
        super.goBackOrForward(i);
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.ax || this.jK) {
            return;
        }
        super.goForward();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.ax || this.jK) {
            return;
        }
        safedk_webview_jK_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.ax || this.jK) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.ax || this.jK) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.ax || this.jK) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.ax || this.jK) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.ax || this.jK) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.ax || this.jK) {
            return;
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (this.ax || this.jK) {
            return;
        }
        super.removeJavascriptInterface(str);
        this.pFY.remove(str);
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.ax || this.jK) {
            return;
        }
        super.resumeTimers();
    }

    public void setDestroyOnDetached(boolean z) {
        this.gq = z;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        ax axVar = this.cHk;
        if (axVar == null) {
            super.setOnTouchListener(onTouchListener);
        } else {
            axVar.gb(onTouchListener);
            super.setOnTouchListener(this.cHk);
        }
    }

    public void setRecycler(boolean z) {
        this.jK = z;
    }

    public void setTouchListenerProxy(ax axVar) {
        this.cHk = axVar;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.ax || this.jK) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception unused) {
        }
    }

    private void gb() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new cHk.gb());
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (!this.ax && !this.jK) {
            safedk_webview_jK_webviewAddJavascriptInterface_47e6e9afc78d975e01d6f821eca67d83(obj, str);
            this.pFY.add(str);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.ax) {
            return;
        }
        this.ax = true;
        pFY();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (this.ax || this.jK) {
            return;
        }
        try {
            safedk_webview_jK_webviewLoadUrl_9734b466488e157cba9b069557de2b55(str, map);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.gq) {
            destroy();
        }
    }

    public jK(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pFY = new HashSet<>();
        this.gb = System.currentTimeMillis();
        gb();
    }
}
