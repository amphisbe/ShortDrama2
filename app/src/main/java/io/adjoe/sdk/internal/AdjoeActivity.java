package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.ProxyConfig;
import androidx.webkit.internal.AssetHelper;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.n;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.y4.g;
import io.adjoe.core.net.k0;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.R$id;
import io.adjoe.sdk.R$layout;
import io.adjoe.sdk.internal.AbstractC3404il;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.sdk.internal.I11L;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p034Il.AbstractC0028;
import p034Il.AbstractC1215lL;
import p034Il.LI11;
import p034Il.Liil1L1l;
import p034Il.iIlL1;
import p034Il.iLiLI;
import p139il1Li.L111;
import p139il1Li.L11I;
import p139il1Li.ili11;
import p139il1Li.l;
import p139il1Li.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class AdjoeActivity extends FragmentActivity {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final ByteArrayInputStream f15885LIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final WebResourceResponse f15886LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final Map f30551iI;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public f f15887I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f15888IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public I1I f15889ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public PlaytimeParams f15890L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ProgressBar f30552LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f15891LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public llI f30553i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public FrameLayout f15892iI1iI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public I11li1 f15893ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public RelativeLayout f15895lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public WebView f15897;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Timer f15894ill = new Timer();

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f15896li11 = false;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f30554iIilII1 = false;

    public final class I1I extends BroadcastReceiver {

        public class IL1Iii implements Runnable {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ Context f15898L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ long f15900ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ long f15901;

            public IL1Iii(long j, long j2, Context context) {
                this.f15900ill = j;
                this.f15901 = j2;
                this.f15898L11 = context;
            }

            @Override // java.lang.Runnable
            public final void run() {
                AdjoeActivity.this.f30552LLL.setIndeterminate(false);
                AdjoeActivity.this.f30552LLL.setMax((int) this.f15900ill);
                AdjoeActivity.this.f30552LLL.setProgress((int) this.f15901);
                if (this.f15901 != this.f15900ill || ((Boolean) AdjoeActivity.this.f30553i1.m10913IL("ba", Boolean.class, Boolean.FALSE)).booleanValue()) {
                    return;
                }
                AdjoeActivity.this.getApplicationContext().unregisterReceiver(AdjoeActivity.this.f15889ILLIi);
                try {
                    AdjoeActivity.this.m10782IIi(this.f15898L11);
                } catch (Exception e) {
                    iIlL1.m1226IiL("AdjoeActivity", "Exception while loading web bundle", e);
                    iIlL1.ILil("Device error while loading offerwall");
                    AdjoeActivity.this.finish();
                }
            }
        }

        public I1I() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            AdjoeActivity.this.runOnUiThread(new IL1Iii(intent.getIntExtra("total", 0), intent.getIntExtra("progress", 0), context));
        }
    }

    public class IL1Iii extends WebViewClient {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Context f30556I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f30557IL1Iii = false;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f30558ILil = false;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public IL1Iii(Context context) {
            this.f30556I1I = context;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            if (this.f30558ILil) {
                return;
            }
            if (!this.f30557IL1Iii) {
                iIlL1.ILil("Catalog opened.");
                AdjoeActivity.I11li1(AdjoeActivity.this);
                if (Playtime.getCatalogListener() != null) {
                    AdjoeActivity.this.f15893ili11.ILil(this.f30556I1I, new p139il1Li.LL1IL("offerwall_show_successful", k0.b));
                    Playtime.getCatalogListener().onCatalogOpened("offerwall");
                }
                this.f30557IL1Iii = true;
            }
            FrameLayout frameLayout = AdjoeActivity.this.f15892iI1iI;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            WebView webView2 = AdjoeActivity.this.f15897;
            if (webView2 != null) {
                webView2.setVisibility(0);
            }
            RelativeLayout relativeLayout = AdjoeActivity.this.f15895lliiI1;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f30558ILil = false;
            AdjoeActivity.this.m10788L1l("window.isAdjoeReady = true;");
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            AdjoeActivity.this.llI();
            if (webResourceRequest.getUrl().toString().startsWith("https://prod.adjoe.zone") && webResourceResponse.getStatusCode() == 406) {
                iIlL1.I1I("AdjoeWebView", "Set user to fraud because request in WebView returned 406");
                AdjoeActivity.this.f30553i1.m10916lLi1LL("m", Integer.valueOf(ili11.ILil(2)));
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            StringBuilder sbIL1Iii = L111.IL1Iii("main WebView onRenderProcessGone; rendererPriority: ");
            sbIL1Iii.append(renderProcessGoneDetail.rendererPriorityAtExit());
            sbIL1Iii.append(", did crash: ");
            sbIL1Iii.append(renderProcessGoneDetail.didCrash());
            iIlL1.m1227Ll1("AdjoeActivity", sbIL1Iii.toString());
            if (renderProcessGoneDetail.didCrash()) {
                Intrinsics.checkNotNullParameter("webview", "category");
                new iIi1("webview", null).ILil("WebView crash because render process is gone").I1I("RendererPriority", renderProcessGoneDetail.rendererPriorityAtExit()).m10885lLi1LL("DidCrash", renderProcessGoneDetail.didCrash()).Ilil("SubId1", AdjoeActivity.this.f15890L11.uaNetwork).Ilil("SubId2", AdjoeActivity.this.f15890L11.uaChannel).Ilil("ua_network", AdjoeActivity.this.f15890L11.uaNetwork).Ilil("ua_channel", AdjoeActivity.this.f15890L11.uaChannel).Ilil("ua_subpublisher_encrypted", AdjoeActivity.this.f15890L11.uaSubPublisherEncrypted).Ilil("ua_subpublisher_cleartext", AdjoeActivity.this.f15890L11.uaSubPublisherCleartext).Ilil("placement", AdjoeActivity.this.f15890L11.placement).m10885lLi1LL("WebViewIsNull", AdjoeActivity.this.f15897 == null).Ilil("ChromeVersion", I11L.m10806LIll(AdjoeActivity.this)).m10883IiL();
            }
            ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            viewGroup.removeView(webView);
            webView.destroy();
            AdjoeActivity adjoeActivity = AdjoeActivity.this;
            adjoeActivity.f15897 = null;
            adjoeActivity.f15897 = new WebView(this.f30556I1I);
            AdjoeActivity.this.f15897.setLayoutParams(layoutParams);
            viewGroup.addView(AdjoeActivity.this.f15897, 0);
            viewGroup.requestLayout();
            AdjoeActivity.this.m10790ili11();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AdjoeActivity.this, new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            } catch (Exception unused) {
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceRequest.isForMainFrame()) {
                if (webResourceError.getErrorCode() == -8 || webResourceError.getErrorCode() == -6) {
                    AdjoeActivity.this.llI();
                    this.f30558ILil = true;
                    webView.loadDataWithBaseURL(null, AdjoeActivity.this.LL1IL(), "text/html", "UTF-8", null);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            if (AdjoeActivity.m10768ill(str)) {
                return AdjoeActivity.m10764ILl(webView.getContext(), str);
            }
            if (AdjoeActivity.this.f15896li11) {
                return AdjoeActivity.m10767LlLLL(str);
            }
            return null;
        }
    }

    public class ILil implements lL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30559IL1Iii;

        public ILil(Context context) {
            this.f30559IL1Iii = context;
        }

        public final /* synthetic */ void I1I(Context context) {
            AdjoeActivity.this.m10791l1IIi1(context);
        }

        public final void ILil() {
            iIlL1.m1228L11I("AdjoeActivity", "init in AdjoeActivity was successful");
            L11I l11iILil = p139il1Li.iIlLiL.f30838IL1Iii.ILil();
            final Context context = this.f30559IL1Iii;
            l11iILil.execute(new Runnable() { // from class: I丨l.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f864ill.I1I(context);
                }
            });
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static boolean m10768ill(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uri = new URI(str);
            if (uri.isAbsolute() && !uri.isOpaque() && uri.getScheme().equals("https") && uri.getHost() != null && uri.getHost().equals("adjoeofferwallbundle.androidplatform.net")) {
                return !uri.getPath().contains("..");
            }
            return false;
        } catch (Exception e) {
            iIlL1.m1226IiL("AdjoeActivity", "validateRequestURL: Could not validate webview URL", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Unit m10792lIlii(String[] strArr, int[] iArr) {
        p139il1Li.LL1IL ll1il;
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            int i2 = iArr[i];
            if ("android.permission.POST_NOTIFICATIONS".equals(str)) {
                if (i2 == 0) {
                    Intrinsics.checkNotNullParameter("notification_permission_accepted", "name");
                    ll1il = new p139il1Li.LL1IL("notification_permission_accepted", k0.a);
                } else {
                    Intrinsics.checkNotNullParameter("notification_permission_rejected", "name");
                    ll1il = new p139il1Li.LL1IL("notification_permission_rejected", k0.a);
                }
                this.f15893ili11.ILil(this, ll1il);
            }
        }
        return null;
    }

    static {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("".getBytes());
        f15885LIl = byteArrayInputStream;
        f30551iI = Collections.EMPTY_MAP;
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
        map.put("Access-Control-Allow-Headers", ProxyConfig.MATCH_ALL_SCHEMES);
        f15886LlLiLL = Lil(AssetHelper.DEFAULT_MIME_TYPE, 204, "No content", map, byteArrayInputStream);
    }

    public static void I11li1(AdjoeActivity adjoeActivity) {
        adjoeActivity.f30553i1.m10916lLi1LL("aho", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static WebResourceResponse m10764ILl(Context context, String str) {
        if (!m10768ill(str)) {
            return null;
        }
        try {
            String path = new URI(str).getPath();
            if (!path.startsWith("/")) {
                path = "/" + path;
            }
            File file = new File(I11L.lLi1LL.IL1Iii(context) + path);
            if (!file.exists()) {
                return Lil(AssetHelper.DEFAULT_MIME_TYPE, 404, "Not Found", f30551iI, f15885LIl);
            }
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(file.getName());
            if (file.toString().endsWith(".js")) {
                strGuessContentTypeFromName = "text/javascript";
            }
            return Lil(strGuessContentTypeFromName, 200, "OK", f30551iI, new FileInputStream(file));
        } catch (IOException e) {
            iIlL1.m1226IiL("AdjoeActivity", "handleBundleRequest: io exception.", e);
            return Lil(AssetHelper.DEFAULT_MIME_TYPE, 500, "Internal Error", f30551iI, f15885LIl);
        } catch (Exception e2) {
            iIlL1.m1226IiL("AdjoeActivity", "handleBundleRequest: exception.", e2);
            return null;
        }
    }

    public static WebResourceResponse Lil(String str, int i, String str2, Map map, InputStream inputStream) {
        return new WebResourceResponse(str, a.R1, i, str2, map, inputStream);
    }

    private void iIi1() {
        if (Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") == 0 || ((Boolean) this.f30553i1.m10913IL("config_DisableNotificationPermissionRequest", Boolean.class, Boolean.FALSE)).booleanValue()) {
            return;
        }
        Intrinsics.checkNotNullParameter("notification_permission_shown", "name");
        this.f15893ili11.ILil(this, new p139il1Li.LL1IL("notification_permission_shown", k0.a));
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 111);
    }

    public final void I11L(String str, String str2, String str3) {
        try {
            HashMap map = new HashMap();
            map.put("ViewAppId", str3);
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            Liil1L1l.IL1Iii(this, str, str2, I11L.m10822lIiI(System.currentTimeMillis()));
            this.f15893ili11.ILil(this, new p139il1Li.LL1IL("campaign_s2s_view", k0.a, new HashMap(), map, null));
        } catch (Exception e) {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            new iIi1("s2s_tracking", null).ILil("Error executing Tracking link from offerwall").Ilil("s2sViewUrl", str).Ilil("creativeSetUUID", str2).m10884iILLL1(e).m10883IiL();
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m10780IIiI() {
        if (this.f30554iIilII1 || Playtime.getCatalogListener() == null) {
            return;
        }
        this.f30554iIilII1 = true;
        Playtime.getCatalogListener().onCatalogClosed("offerwall");
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m10781ILLIi() {
        try {
            if (this.f15887I1L11L == null) {
                this.f15887I1L11L = new f();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addDataScheme("package");
            iIlL1.I1I("AdjoeActivity", "Register package install receiver");
            ContextCompat.registerReceiver(getApplicationContext(), this.f15887I1L11L, intentFilter, 2);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m10782IIi(final Context context) {
        iIlL1.ILil("Loading the offerwall.");
        m10785LIl();
        if (p139il1Li.IL1Iii.Ilil()) {
            p139il1Li.iIlLiL.f30838IL1Iii.IL1Iii().execute(new Runnable() { // from class: I丨l.l丨Li1LL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f891ill.m10784L111(context);
                }
            });
        } else {
            m10791l1IIi1(context);
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m10783L11() {
        try {
            String originalUrl = this.f15897.getOriginalUrl();
            if (originalUrl == null || originalUrl.isEmpty()) {
                return;
            }
            if (!originalUrl.startsWith(n.b)) {
                this.f15897.loadUrl(originalUrl);
            } else {
                m10785LIl();
                m10782IIi(getApplicationContext());
            }
        } catch (Throwable th) {
            iIlL1.m1230lLi1LL("Pokemon", th);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m10784L111(Context context) {
        try {
            C3402ILl c3402ILl = C3402ILl.f30577IL1Iii;
            c3402ILl.m10856IL().m10925iILLL1(context, c3402ILl.m10856IL().f30637IL1Iii, false, new ILil(context), false);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final void m10785LIl() {
        if (this.f15895lliiI1.getVisibility() != 0) {
            RelativeLayout relativeLayout = this.f15895lliiI1;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            this.f30552LLL.setIndeterminate(true);
            WebView webView = this.f15897;
            if (webView != null) {
                webView.setVisibility(4);
            }
            FrameLayout frameLayout = this.f15892iI1iI;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final boolean m10786LIll() {
        return ((Boolean) this.f30553i1.m10913IL("config_UseHostedBundle", Boolean.class, Boolean.FALSE)).booleanValue() && !((String) this.f30553i1.m10913IL("al", String.class, "")).isEmpty();
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m10787LlIl(Context context) {
        RelativeLayout relativeLayout = this.f15895lliiI1;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        WebView webView = this.f15897;
        if (webView != null) {
            webView.setVisibility(8);
        }
        IntentFilter intentFilter = new IntentFilter("io.adjoe.sdk.DOWNLOAD_PROGRESS");
        I1I i1i = new I1I();
        this.f15889ILLIi = i1i;
        ContextCompat.registerReceiver(context, i1i, intentFilter, 4);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m10788L1l(String str) {
        if (str == null || this.f15897 == null) {
            return;
        }
        this.f15897.evaluateJavascript("try {" + str + "} catch (err) {}", null);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m10789iI1iI() {
        runOnUiThread(new Runnable() { // from class: I丨l.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                this.f781ill.m10783L11();
            }
        });
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m10791l1IIi1(Context context) {
        if (m10786LIll() && !I11L.lL(context)) {
            llI();
            this.f15897.loadDataWithBaseURL(null, LL1IL(), "text/html", "UTF-8", null);
            return;
        }
        try {
            iIlL1.m1228L11I("AdjoeActivity", "loadUrl");
            if (((Boolean) this.f30553i1.m10913IL("ba", Boolean.class, Boolean.FALSE)).booleanValue()) {
                m10787LlIl(context);
            } else {
                this.f15897.loadUrl(m10793llL1ii(context));
            }
        } catch (PlaytimeException e) {
            iIlL1.m1226IiL("AdjoeActivity", "Exception while loading bundle", e);
        }
    }

    public final void llI() {
        if (this.f15895lliiI1.getVisibility() != 8) {
            RelativeLayout relativeLayout = this.f15895lliiI1;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f30552LLL.setIndeterminate(false);
            WebView webView = this.f15897;
            if (webView != null) {
                webView.setVisibility(0);
            }
            FrameLayout frameLayout = this.f15892iI1iI;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }
    }

    public final void llliI(String str, String str2, String str3, Exception exc) {
        try {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            new iIi1("s2s_tracking", null).ILil("Error executing Tracking link from offerwall").Ilil("s2sClickUrl", str).Ilil("creativeSetUUID", str2).m10884iILLL1(exc).m10883IiL();
            p034Il.llI.IL1Iii(this, "market://details?id=" + str3);
            runOnUiThread(new p034Il.LlLI1(this, str3));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("AdjoeActivity", e);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final String m10793llL1ii(Context context) throws PlaytimeException {
        String string;
        if (m10786LIll()) {
            return (String) this.f30553i1.m10913IL("al", String.class, "");
        }
        PlaytimeParams playtimeParams = this.f15890L11;
        int i = this.f15888IIiI;
        boolean z = this.f15891LlIl;
        try {
            string = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0)).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            string = "Adjoe";
        }
        String str = (String) this.f30553i1.m10913IL("c", String.class, null);
        String str2 = (String) this.f30553i1.m10913IL("h", String.class, null);
        String str3 = (String) this.f30553i1.m10913IL("bb", String.class, null);
        String str4 = (String) this.f30553i1.m10913IL("bc", String.class, null);
        if (str == null || str2 == null) {
            throw new PlaytimeException("Encountered device error while loading offerwall.");
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse("https://adjoeofferwallbundle.androidplatform.net/index.html").buildUpon().appendQueryParameter("adjoe-sdk-version", String.valueOf(Playtime.getVersion())).appendQueryParameter("adjoe-sdk-pre-release-version", String.valueOf(Playtime.getPreReleaseVersion())).appendQueryParameter("adjoe-sdk-version-name", Playtime.getVersionName()).appendQueryParameter("adjoe-android-api-level", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("adjoe-api-key", str2).appendQueryParameter("adjoe-device-id", str).appendQueryParameter("adjoe-device-id-hash", I11L.m10819ill(str)).appendQueryParameter("adjoe-base-url", "https://prod.adjoe.zone/v1").appendQueryParameter("adjoe-app-id", context.getPackageName()).appendQueryParameter("adjoe-app-name", string).appendQueryParameter("adjoe-app-version", String.valueOf(I11L.m10817iiIIi11(context))).appendQueryParameter("adjoe-build", "release").appendQueryParameter("adjoe-bundle-version", String.valueOf(((Integer) llI.f30634ILil.IL1Iii(context).m10913IL("n", Integer.class, 0)).intValue()));
        String str5 = playtimeParams.uaNetwork;
        if (str5 == null) {
            str5 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("adjoe-subid1", str5);
        String str6 = playtimeParams.uaChannel;
        if (str6 == null) {
            str6 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("adjoe-subid2", str6);
        String str7 = playtimeParams.uaNetwork;
        if (str7 == null) {
            str7 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("adjoe-ua-network", str7);
        String str8 = playtimeParams.uaChannel;
        if (str8 == null) {
            str8 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("adjoe-ua-channel", str8);
        String str9 = playtimeParams.uaSubPublisherCleartext;
        if (str9 == null) {
            str9 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("adjoe-ua-sub-publisher-cleartext", str9);
        String str10 = playtimeParams.uaSubPublisherEncrypted;
        if (str10 == null) {
            str10 = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("adjoe-ua-sub-publisher-encrypted", str10);
        String str11 = playtimeParams.placement;
        return builderAppendQueryParameter7.appendQueryParameter("adjoe-placement", str11 != null ? str11 : "").appendQueryParameter("adjoe-device-type", I11L.m10797ILLIi(context)).appendQueryParameter("adjoe-device-name", Build.DEVICE).appendQueryParameter("adjoe-test-group", String.valueOf(I11L.m10804L111(str))).appendQueryParameter("adjoe-suppress-campaign-cutoff", String.valueOf(z)).appendQueryParameter("adjoe-jump-location", String.valueOf(i)).appendQueryParameter("adjoe-user-uuid", (String) this.f30553i1.m10913IL("f", String.class, null)).appendQueryParameter("adjoe-user-lang", I11L.m10795I1L11L()).appendQueryParameter("adjoe-external-user-id", (String) this.f30553i1.m10913IL(g.p, String.class, null)).appendQueryParameter("adjoe-tos-accepted", String.valueOf(this.f30553i1.m10913IL("i", Boolean.class, Boolean.FALSE))).appendQueryParameter("adjoe-gender", str3).appendQueryParameter("adjoe-day-of-birth", str4).appendQueryParameter("adjoe-target-sdk-version", String.valueOf(I11L.L1iI1(context))).appendQueryParameter("adjoe-session-id", (String) this.f30553i1.m10913IL("aj", String.class, null)).appendQueryParameter("adjoe-sdk-wrapper", iLiLI.IL1Iii(context)).appendQueryParameter("adjoe-device-marketing-name", Build.BRAND + " " + Build.MODEL).toString();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Context applicationContext = getApplicationContext();
        super.onCreate(bundle);
        iIlL1.ILil("Launching AdjoeActivity for the offerwall.");
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            this.f15893ili11 = C3402ILl.Ilil();
            llI lliIL1Iii = llI.f30634ILil.IL1Iii(applicationContext);
            this.f30553i1 = lliIL1Iii;
            int iIL1Iii = ili11.IL1Iii(((Integer) lliIL1Iii.m10913IL("m", Integer.class, 0)).intValue());
            int iIntValue = ((Integer) this.f30553i1.m10913IL("config_ForceOrientation", Integer.class, 0)).intValue();
            this.f15896li11 = iIL1Iii == 2;
            if (iIntValue == 1) {
                setRequestedOrientation(1);
            } else if (iIntValue == 2) {
                setRequestedOrientation(0);
            }
            iIilII1();
            iIi1();
        } catch (Exception e) {
            iIlL1.m1226IiL("AdjoeActivity", "Exception while launching AdjoeActivity for the offerwall.", e);
            iIlL1.ILil("An error occurred while launching AdjoeActivity for the offerwall.");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, final String[] strArr, final int[] iArr) {
        if (i == 111) {
            l.I1I(new Function0() { // from class: I丨l.ILil
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f777ill.m10792lIlii(strArr, iArr);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m10794l(String str, String str2, String str3, String str4, String str5, int i, AbstractC3404il.I1I i1i) {
        AbstractC3404il.ILil(str, this.f15892iI1iI, str2, str3, str4, str5, i, i1i);
    }

    public static /* synthetic */ WindowInsetsCompat LlLI1(View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.f23568top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static WebResourceResponse m10767LlLLL(String str) {
        String host;
        String path;
        String scheme;
        if (AbstractC1215lL.I1I(str)) {
            return f15886LlLiLL;
        }
        try {
            Uri uri = Uri.parse(str);
            host = uri.getHost();
            path = uri.getPath();
            scheme = uri.getScheme();
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeActivity", "Exception in handling WebView Request.", e);
        }
        if (AbstractC1215lL.m1243IL(host, path, scheme)) {
            return f15886LlLiLL;
        }
        if (host.toLowerCase(Locale.ROOT).contains("adjoe.zone")) {
            if (("https://prod.adjoe.zone".equals(scheme + "://" + host) && path.startsWith("/v1/user/") && path.endsWith("event")) || path.startsWith("/legal/") || path.endsWith("/revoke-consent") || path.equals("/v1/support/sdk")) {
                return null;
            }
            return f15886LlLiLL;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String LL1IL() {
        /*
            r4 = this;
            android.content.res.AssetManager r0 = r4.getAssets()     // Catch: java.io.IOException -> L32
            java.lang.String r1 = "no_internet.html"
            java.io.InputStream r0 = r0.open(r1)     // Catch: java.io.IOException -> L32
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L35
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L35
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L35
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L35
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r2.<init>()     // Catch: java.lang.Throwable -> L23
        L19:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L25
            r2.append(r3)     // Catch: java.lang.Throwable -> L23
            goto L19
        L23:
            r2 = move-exception
            goto L37
        L25:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L23
            r1.close()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L34
            r0.close()     // Catch: java.io.IOException -> L32
            return r2
        L32:
            r0 = move-exception
            goto L4b
        L34:
            return r2
        L35:
            r1 = move-exception
            goto L40
        L37:
            r1.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch: java.lang.Throwable -> L35
        L3f:
            throw r2     // Catch: java.lang.Throwable -> L35
        L40:
            if (r0 == 0) goto L4a
            r0.close()     // Catch: java.lang.Throwable -> L46
            goto L4a
        L46:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.io.IOException -> L32
        L4a:
            throw r1     // Catch: java.io.IOException -> L32
        L4b:
            r0.printStackTrace()
            java.lang.String r0 = "AdjoeActivity"
            java.lang.String r1 = "Error loading no_internet.html"
            p034Il.iIlL1.m1228L11I(r0, r1)
            java.lang.String r0 = "<!DOCTYPE html><html><head><style>body { font-family: Arial, sans-serif; text-align: center; padding: 50px; }h1 { color: #333; }p { color: #666; }</style></head><body><h1>No Internet Connection</h1><p>Please check your network settings and try again.</p></body></html>"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AdjoeActivity.LL1IL():java.lang.String");
    }

    public final void iIilII1() {
        int color;
        PlaytimeParams playtimeParamsIL1Iii = AbstractC0028.IL1Iii(getApplicationContext());
        this.f15890L11 = playtimeParamsIL1Iii;
        if (playtimeParamsIL1Iii != null) {
            iIlL1.m1228L11I("AdjoeActivity", "adjoe params is not null");
        } else {
            iIlL1.m1228L11I("AdjoeActivity", "adjoe params is null");
        }
        this.f15891LlIl = getIntent().getBooleanExtra("suppress-campaign-cutoff", false);
        this.f15888IIiI = getIntent().getIntExtra("adjoe-location", 0);
        setContentView(R$layout.adjoe_sdk_activity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R$id.main), new OnApplyWindowInsetsListener() { // from class: I丨l.I1I
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AdjoeActivity.LlLI1(view, windowInsetsCompat);
            }
        });
        try {
            color = Color.parseColor(((String) this.f30553i1.m10913IL("config_bundle_highlight_color", String.class, "#DC9F08")).trim().toLowerCase(Locale.ROOT).replace("0x", "#"));
        } catch (Exception e) {
            iIlL1.m1231il("AdjoeActivity", p139il1Li.I1I.IL1Iii("couldn't parse bundle_highlight_color ", null), e);
            color = -16776961;
        }
        this.f15897 = (WebView) findViewById(R$id.webView);
        this.f15895lliiI1 = (RelativeLayout) findViewById(R$id.adjoe_webview_spinner_container);
        ProgressBar progressBar = (ProgressBar) findViewById(R$id.adjoe_webview_spinner);
        this.f30552LLL = progressBar;
        Drawable drawableMutate = progressBar.getIndeterminateDrawable().mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawableMutate.setColorFilter(color, mode);
        this.f30552LLL.getProgressDrawable().mutate().setColorFilter(color, mode);
        m10790ili11();
        this.f15892iI1iI = (FrameLayout) findViewById(R$id.playtime_webview_container);
        iIlL1.ILil("Launched AdjoeActivity for the offerwall.");
    }

    public final void iIlLiL(LI11 li11, String str) {
        try {
            p034Il.L11I.ILil(this).m1218IL(li11.IL1Iii(), str);
            String str2 = "campaign_s2s_click";
            if (!p034Il.llI.IL1Iii(this, li11.ILil())) {
                str2 = "campaign_s2s_click_no_playstore";
            }
            String str3 = str2;
            HashMap map = new HashMap();
            map.put("ClickAppId", str);
            this.f15893ili11.ILil(this, new p139il1Li.LL1IL(str3, k0.a, new HashMap(), map, null));
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("AdjoeActivity", e);
        }
        runOnUiThread(new p034Il.LlLI1(this, str));
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m10790ili11() {
        Context applicationContext = getApplicationContext();
        boolean zBooleanValue = ((Boolean) this.f30553i1.m10913IL("ba", Boolean.class, Boolean.FALSE)).booleanValue();
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this.f15897, true);
        this.f15897.getSettings().setAllowContentAccess(false);
        this.f15897.getSettings().setAllowFileAccess(false);
        this.f15897.getSettings().setJavaScriptEnabled(true);
        this.f15897.getSettings().setDomStorageEnabled(true);
        this.f15897.getSettings().setDatabaseEnabled(true);
        this.f15897.setWebViewClient(new IL1Iii(applicationContext));
        this.f15897.addJavascriptInterface(new IL(this, applicationContext), "Adjoe");
        if (zBooleanValue) {
            m10787LlIl(applicationContext);
        } else {
            try {
                m10782IIi(applicationContext);
            } catch (Exception e) {
                iIlL1.m1226IiL("AdjoeActivity", "Exception while loading bundle", e);
                iIlL1.ILil("Device error while loading offerwall");
                finish();
            }
        }
        String userAgentString = this.f15897.getSettings().getUserAgentString();
        this.f30553i1.m10916lLi1LL("d", userAgentString);
        if (this.f30553i1.m10913IL("AJDOE_BROWSER_USER_AGENT", String.class, null) == null) {
            this.f30553i1.m10916lLi1LL("AJDOE_BROWSER_USER_AGENT", userAgentString);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        try {
            if (this.f15887I1L11L != null) {
                iIlL1.I1I("AdjoeActivity", "Unregister package install receiver");
                getApplicationContext().unregisterReceiver(this.f15887I1L11L);
            }
            if (this.f15889ILLIi != null) {
                iIlL1.I1I("AdjoeActivity", "Unregister download progress receiver");
                getApplicationContext().unregisterReceiver(this.f15889ILLIi);
            }
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
        m10788L1l("document.onAndroidDestroy && document.onAndroidDestroy();");
        iIlL1.ILil("Offerwall closed.");
        if (!this.f30554iIilII1 && Playtime.getCatalogListener() != null) {
            this.f30554iIilII1 = true;
            Playtime.getCatalogListener().onCatalogClosed("offerwall");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        m10788L1l("document.onAndroidPause && document.onAndroidPause();");
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        m10788L1l("document.onAndroidRestart && document.onAndroidRestart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            m10781ILLIi();
            String stringExtra = getIntent().getStringExtra(ShareConstants.FEED_SOURCE_PARAM);
            if (stringExtra != null && stringExtra.equals("usage_screen")) {
                Intrinsics.checkNotNullParameter("usage_permission_activity_resumed", "name");
                this.f15893ili11.ILil(getApplicationContext(), new p139il1Li.LL1IL("usage_permission_activity_resumed", k0.a));
            }
            m10788L1l("document.onAndroidResume && document.onAndroidResume();");
            this.f15893ili11.ILil(getApplicationContext(), new p139il1Li.LL1IL("adjoe_activity_shown", k0.b));
        } catch (Exception e) {
            iIlL1.m1226IiL("AdjoeActivity", "Exception in onResume", e);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        m10788L1l("document.onAndroidStart && document.onAndroidStart();");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f15894ill.cancel();
        m10788L1l("document.onAndroidStop && document.onAndroidStop();");
    }
}
