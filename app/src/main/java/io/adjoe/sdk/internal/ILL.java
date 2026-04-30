package io.adjoe.sdk.internal;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.adjoe.sdk.internal.AbstractC3404il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ILL extends WebChromeClient {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ AbstractC3404il.lLi1LL f30572IL1Iii;

    public ILL(AbstractC3404il.lLi1LL lli1ll) {
        this.f30572IL1Iii = lli1ll;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30572IL1Iii, "onJsAlert", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30572IL1Iii, "onJsConfirm", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30572IL1Iii, "onJsPrompt", webView, str, new Object[]{str2, str3});
        jsPromptResult.cancel();
        return true;
    }
}
