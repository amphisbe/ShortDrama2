package io.adjoe.sdk.internal;

import android.net.Uri;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.common.internal.Objects;
import io.adjoe.sdk.internal.AbstractC3404il;
import kotlin.jvm.internal.Intrinsics;
import p034Il.iIlL1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lIiI extends WebViewClient {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ WebView f30626IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final /* synthetic */ AbstractC3404il.lLi1LL f30627ILil;

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30627ILil, "onReceivedError", webView, str2, new Object[]{str, Integer.valueOf(i)});
        try {
            Uri uri = Uri.parse(str2);
            String scheme = uri.getScheme();
            if (i == -10 && "market".equals(scheme)) {
                this.f30627ILil.I11li1(str2);
                return;
            }
            if (i == -10 && "intent".equals(scheme)) {
                for (String str3 : uri.getFragment().split(";")) {
                    if (str3.startsWith("S.browser_fallback_url=")) {
                        shouldOverrideUrlLoading(webView, str3.substring(23));
                        return;
                    }
                }
            } else if (i == -1 && Build.VERSION.SDK_INT >= 28 && "http".equals(scheme) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost())) {
                String string = uri.buildUpon().scheme("https").toString();
                iIlL1.I1I("TLL2", "Replaced http with https link due to cleartext traffic; now: " + string);
                shouldOverrideUrlLoading(webView, string);
                return;
            }
            AbstractC3404il.lLi1LL.Ilil(this.f30627ILil, i, str2);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30627ILil, "shouldOverrideUrlLoading", webView, str, new Object[0]);
        try {
            if (this.f30627ILil.f16005ili11 == 2 || this.f30627ILil.f16005ili11 == 3) {
                if (!this.f30627ILil.f16000LlIl) {
                    return false;
                }
            }
            Uri uri = Uri.parse(str);
            if (Build.VERSION.SDK_INT >= 28 && "http".equals(uri.getScheme()) && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(uri.getHost())) {
                str = uri.buildUpon().scheme("https").toString();
                iIlL1.I1I("TLL2", "Replaced http with https link due to cleartext traffic; now: " + str);
            }
            this.f30627ILil.I11li1(str);
            return true;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
            return true;
        }
    }

    public lIiI(AbstractC3404il.lLi1LL lli1ll, WebView webView) {
        this.f30627ILil = lli1ll;
        this.f30626IL1Iii = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC3404il.lLi1LL.m10939iILLL1(this.f30627ILil, "onRenderProcessGone", webView, webView.getUrl(), new Object[]{Boolean.valueOf(renderProcessGoneDetail.didCrash()), Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit())});
        try {
            Intrinsics.checkNotNullParameter("webview", "category");
            new iIi1("webview", null).ILil("WebView crash because render process is gone").I1I("RendererPriority", renderProcessGoneDetail.rendererPriorityAtExit()).m10885lLi1LL("DidCrash", renderProcessGoneDetail.didCrash()).m10885lLi1LL("WebViewIsNull", this.f30627ILil.f16001LlLiLL.get() == null).m10885lLi1LL("WebViewInstancesEqual", Objects.equal(this.f30626IL1Iii, webView)).Ilil("ChromeVersion", I11L.m10806LIll(webView.getContext())).Ilil("Component", "TLL").I1I("Type", p139il1Li.ILL.IL1Iii(this.f30627ILil.f16005ili11)).I1I("Retries", this.f30627ILil.f15997I.get()).Ilil("ActionLog", this.f30627ILil.f30664lL.toString()).I1I("Redirects", this.f30627ILil.f16004iiIIi11.get()).Ilil("Queue", AbstractC3404il.f30657ILil.getQueue().toString()).m10883IiL();
            AbstractC3404il.lLi1LL.Ilil(this.f30627ILil, renderProcessGoneDetail.didCrash() ? 181472784 : 181472785, webView.getUrl());
            AbstractC3404il.lLi1LL.m10945l(this.f30627ILil);
            return true;
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }
}
