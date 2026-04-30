package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.utils.Logger;
import io.adjoe.core.net.k0;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p034Il.IIiI;
import p034Il.iIlL1;
import p139il1Li.L111;
import p139il1Li.lliiI1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC3404il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Timer f30655I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Handler f30656IL1Iii = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ThreadPoolExecutor f30657ILil;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$I1I */
    public interface I1I {
        void a(String str);

        void onSuccess(String str);
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$IL1Iii */
    public class IL1Iii implements ThreadFactory {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final AtomicInteger f15992ill = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbIL1Iii = L111.IL1Iii("adjoe-tll-");
            sbIL1Iii.append(this.f15992ill.getAndIncrement());
            return new Thread(runnable, sbIL1Iii.toString());
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$ILil */
    public class ILil extends ThreadPoolExecutor implements AutoCloseable {
        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() {
            androidx.core.content.res.ILil.IL1Iii(this);
        }

        public ILil(BlockingQueue blockingQueue, ThreadFactory threadFactory) {
            super(1, 1, 1000L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        }

        @Override // java.util.concurrent.AbstractExecutorService
        public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
            return new IL((lLi1LL) runnable);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$I丨L, reason: invalid class name */
    public static class IL extends FutureTask implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final lLi1LL f15993ill;

        public IL(lLi1LL lli1ll) {
            super(lli1ll, null);
            this.f15993ill = lli1ll;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            IL il2 = (IL) obj;
            if (il2 == null) {
                return -1;
            }
            return this.f15993ill.compareTo(il2.f15993ill);
        }

        @Override // java.util.concurrent.FutureTask
        public final String toString() {
            StringBuilder sbIL1Iii = L111.IL1Iii("FutureLoaderTask{loaderTask=");
            sbIL1Iii.append(this.f15993ill);
            sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
            return sbIL1Iii.toString();
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements Runnable, Comparable {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final String f15994I1L11L;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final String f15996ILLIi;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int f15998L11;

        /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
        public boolean f30659L1iI1;

        /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
        public final I1I f15999LIl;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final boolean f16000LlIl;

        /* JADX INFO: renamed from: i1, reason: collision with root package name */
        public final String f30661i1;

        /* JADX INFO: renamed from: iI, reason: collision with root package name */
        public final AtomicReference f30662iI;

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public final String f30663iIilII1;

        /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
        public final int f16005ili11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final long f16006ill;

        /* JADX INFO: renamed from: lL, reason: collision with root package name */
        public List f30664lL;

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public final String f16008li11;

        /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
        public long f16009i11i;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f16010;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final TimerTask f15995IIiI = new I1I(this, null);

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final long f16007lliiI1 = I11L.m10800IIi();

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final Object f30660LLL = new Object();

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final Object f16002iI1iI = new Object();

        /* JADX INFO: renamed from: I1, reason: collision with root package name */
        public final AtomicBoolean f30658I1 = new AtomicBoolean(false);

        /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
        public final AtomicReference f16001LlLiLL = new AtomicReference(null);

        /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
        public final AtomicInteger f15997I = new AtomicInteger(0);

        /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
        public final AtomicInteger f16004iiIIi11 = new AtomicInteger(0);

        /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
        public final AtomicReference f16003iILilI = new AtomicReference("");

        /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$l丨Li1LL$I1I */
        public class I1I extends TimerTask {

            /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$l丨Li1LL$I1I$IL1Iii */
            public class IL1Iii implements Runnable {
                public IL1Iii() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    I1I i1i = I1I.this;
                    i1i.getClass();
                    try {
                        if (lLi1LL.this.f30658I1.getAndSet(true)) {
                            iIlL1.m1227Ll1("TLL2", "Task was already finished.");
                            return;
                        }
                        iIlL1.I1I("TLL2", "Wait time over");
                        if (lLi1LL.this.f16005ili11 == 1) {
                            iIlL1.I1I("TLL2", "Starting default Play Store link");
                            lLi1LL.this.m10956llL1ii("timeout");
                        }
                        lLi1LL lli1ll = lLi1LL.this;
                        lli1ll.m10952IiL(lli1ll.Lil(), "timeout");
                    } catch (Exception e) {
                        iIlL1.m1230lLi1LL("Pokemon", e);
                    }
                }
            }

            public I1I() {
            }

            public /* synthetic */ I1I(lLi1LL lli1ll, IL1Iii iL1Iii) {
                this();
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                AbstractC3404il.f30656IL1Iii.post(new IL1Iii());
            }
        }

        /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$l丨Li1LL$IL1Iii */
        public class IL1Iii implements Runnable {
            public IL1Iii() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    lLi1LL.this.f30664lL = new ArrayList();
                    iIlL1.I1I("TLL2", "Start loading " + lLi1LL.this.f15994I1L11L + " (type = " + p139il1Li.ILL.I1I(lLi1LL.this.f16005ili11) + ")");
                    lLi1LL.this.m10951IL();
                    AbstractC3404il.f30655I1I.schedule(lLi1LL.this.f15995IIiI, lLi1LL.this.f16006ill);
                    lLi1LL lli1ll = lLi1LL.this;
                    DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                    lli1ll.f16009i11i = System.currentTimeMillis();
                    lLi1LL.this.iIlLiL();
                } catch (Exception e) {
                    iIlL1.m1230lLi1LL("Pokemon", e);
                }
            }
        }

        /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨il$l丨Li1LL$ILil */
        public class ILil extends TimerTask {
            public ILil() {
            }

            public /* synthetic */ ILil(lLi1LL lli1ll, IL1Iii iL1Iii) {
                this();
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    if (AbstractC3404il.f30657ILil.getQueue().isEmpty() && AbstractC3404il.f30657ILil.getActiveCount() <= 0) {
                        lLi1LL.this.m10957il();
                        lLi1LL.this.f30662iI.set(null);
                        synchronized (lLi1LL.this.f16002iI1iI) {
                            lLi1LL.this.f16002iI1iI.notifyAll();
                        }
                        return;
                    }
                    lLi1LL.this.f16001LlLiLL.set(null);
                    lLi1LL.this.f30662iI.set(null);
                    synchronized (lLi1LL.this.f16002iI1iI) {
                        lLi1LL.this.f16002iI1iI.notifyAll();
                    }
                } catch (Throwable th) {
                    synchronized (lLi1LL.this.f16002iI1iI) {
                        lLi1LL.this.f16002iI1iI.notifyAll();
                        throw th;
                    }
                }
            }
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static void m10939iILLL1(lLi1LL lli1ll, String str, WebView webView, String str2, Object[] objArr) {
            lli1ll.getClass();
            try {
                iIlL1.I1I("TLL2", str + ": " + str2 + " :: " + Arrays.toString(objArr));
                List list = lli1ll.f30664lL;
                StringBuilder sb = new StringBuilder();
                sb.append("[");
                DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                sb.append(I11L.m10822lIiI(System.currentTimeMillis()));
                sb.append(" -::- ");
                sb.append(str);
                sb.append(" -::- ");
                sb.append(webView);
                sb.append(" -::- ");
                sb.append(str2);
                sb.append(" -::- ");
                sb.append(Arrays.toString(objArr));
                sb.append("]");
                list.add(sb.toString());
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("Pokemon", e);
            }
        }

        public final void I11li1(String str) {
            this.f16003iILilI.set(str);
            if (!m10954L11I(str)) {
                if (str.startsWith("msew:/") || this.f16004iiIIi11.incrementAndGet() >= this.f15998L11) {
                    iIlLiL();
                    return;
                }
                iIlL1.I1I("TLL2", p139il1Li.I1I.IL1Iii("Redirect to ", str));
                this.f16004iiIIi11.incrementAndGet();
                m10953Ll1(str);
                return;
            }
            iIlL1.I1I("TLL2", p139il1Li.I1I.IL1Iii(str, " is Play Store URL"));
            String str2 = this.f15996ILLIi;
            if ((str2 != null && !str2.isEmpty() && str.contains(this.f15996ILLIi)) || (this.f15996ILLIi == null && this.f16005ili11 == 2)) {
                m10952IiL(str, "resolved");
            } else {
                if (this.f16005ili11 != 1) {
                    m10952IiL(str, "resolved_no_appid");
                    return;
                }
                m10956llL1ii("resolved_no_appid");
                iIlL1.I1I("TLL2", "Replacing URL with default");
                m10952IiL(Lil(), "resolved_no_appid");
            }
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public final boolean m10949ILl(String str, String str2) {
            FrameLayout frameLayout = (FrameLayout) this.f30662iI.get();
            if (frameLayout != null && frameLayout.getContext() != null) {
                Context context = frameLayout.getContext();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(603979776);
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    m10958lL("tracking_link_load", str2);
                    iIlL1.I1I("TLL2", p139il1Li.I1I.IL1Iii("Started PlayStore with ", str));
                    return true;
                }
                iIlL1.m1227Ll1("TLL2", p139il1Li.I1I.IL1Iii("No App Market installed, or market deeplink changed: ", str));
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final int compareTo(lLi1LL lli1ll) {
            if (lli1ll == null) {
                return -1;
            }
            if (p139il1Li.ILL.ILil(lli1ll.f16005ili11) > p139il1Li.ILL.ILil(this.f16005ili11)) {
                return 1;
            }
            return Long.valueOf(this.f16007lliiI1).compareTo(Long.valueOf(lli1ll.f16007lliiI1));
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m10951IL() {
            if (this.f16001LlLiLL.get() != null) {
                iIlL1.m1229iILLL1("TLL2", "createWebView called with existing WebView");
            }
            iIlL1.I1I("TLL2", "Creating WebView");
            Context context = ((FrameLayout) this.f30662iI.get()).getContext();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
            FrameLayout frameLayout = (FrameLayout) this.f30662iI.get();
            WebView webView = (WebView) frameLayout.findViewById(708878);
            if (webView == null) {
                iIlL1.I1I("TLL2", "No existing WebView found, creating it new");
                webView = new WebView(context.getApplicationContext());
                webView.setId(708878);
                frameLayout.addView(webView, layoutParams);
            }
            this.f16001LlLiLL.set(webView);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m10952IiL(java.lang.String r4, java.lang.String r5) {
            /*
                r3 = this;
                int r0 = r3.f16005ili11
                r1 = 2
                if (r0 != r1) goto Lb
                java.lang.String r4 = "tracking_link_autoclick_load"
                r3.m10958lL(r4, r5)
                goto L13
            Lb:
                r1 = 3
                if (r0 != r1) goto L15
                java.lang.String r4 = "tracking_link_view_load"
                r3.m10958lL(r4, r5)
            L13:
                r4 = 0
                goto L26
            L15:
                boolean r4 = r3.m10955lIlii(r4, r5)     // Catch: java.lang.Exception -> L1a
                goto L26
            L1a:
                r0 = move-exception
                java.lang.String r1 = "TLL2"
                java.lang.String r2 = "finishLoading: play store open failed with exception"
                p034Il.iIlL1.m1226IiL(r1, r2, r0)
                boolean r4 = r3.m10949ILl(r4, r5)
            L26:
                java.util.concurrent.atomic.AtomicBoolean r5 = r3.f30658I1
                r0 = 1
                boolean r5 = r5.getAndSet(r0)
                if (r5 == 0) goto L37
                java.lang.String r4 = "TLL2"
                java.lang.String r5 = "Task already timed out."
                p034Il.iIlL1.m1227Ll1(r4, r5)
                return
            L37:
                java.util.TimerTask r5 = r3.f15995IIiI
                r5.cancel()
                java.util.concurrent.atomic.AtomicReference r5 = r3.f16001LlLiLL
                java.lang.Object r5 = r5.get()
                android.webkit.WebView r5 = (android.webkit.WebView) r5
                android.webkit.WebViewClient r1 = new android.webkit.WebViewClient
                r1.<init>()
                r5.setWebViewClient(r1)
                r1 = 0
                r5.setWebChromeClient(r1)
                r5.stopLoading()
                r1 = 4
                r5.setVisibility(r1)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r1 = "Finished loading of "
                r5.append(r1)
                java.lang.String r1 = r3.f15994I1L11L
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                java.lang.String r1 = "TLL2"
                p034Il.iIlL1.I1I(r1, r5)
                java.lang.Object r5 = r3.f30660LLL
                monitor-enter(r5)
                java.lang.Object r1 = r3.f30660LLL     // Catch: java.lang.Throwable -> L8e
                r1.notifyAll()     // Catch: java.lang.Throwable -> L8e
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L8e
                int r5 = r3.f16005ili11
                if (r5 != r0) goto L8d
                io.adjoe.sdk.internal.丨il$I1I r5 = r3.f15999LIl
                if (r5 == 0) goto L8d
                if (r4 == 0) goto L88
                java.lang.String r4 = r3.f15996ILLIi
                r5.onSuccess(r4)
                goto L8d
            L88:
                java.lang.String r4 = r3.f15996ILLIi
                r5.a(r4)
            L8d:
                return
            L8e:
                r4 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L8e
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AbstractC3404il.lLi1LL.m10952IiL(java.lang.String, java.lang.String):void");
        }

        public final String Lil() {
            StringBuilder sbIL1Iii = L111.IL1Iii("market://details?id=");
            sbIL1Iii.append(this.f15996ILLIi);
            return sbIL1Iii.toString();
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m10953Ll1(String str) {
            WebView webView = (WebView) this.f16001LlLiLL.get();
            Context context = ((FrameLayout) this.f30662iI.get()).getContext();
            if (this.f16005ili11 == 2 && str.contains("https://prod.adjoe.zone")) {
                str = Uri.parse(str).buildUpon().appendQueryParameter("type", "1").toString();
            }
            if (str.contains("{gaid}")) {
                str = str.replace("{gaid}", (CharSequence) llI.f30634ILil.IL1Iii(context).m10913IL("c", String.class, null));
            }
            if (m10954L11I(this.f15994I1L11L)) {
                iIlL1.I1I("TLL2", "We got a market link.");
                I11li1(this.f15994I1L11L);
            } else {
                webView.setVisibility(0);
                webView.loadUrl(str);
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean m10954L11I(String str) {
            return str.startsWith("http://play.google.com") || str.startsWith("https://play.google.com") || str.startsWith("market://");
        }

        public final void iIlLiL() {
            if (this.f15997I.getAndIncrement() >= this.f16010) {
                if (this.f16005ili11 != 1) {
                    m10952IiL((String) this.f16003iILilI.get(), "too_many_retries");
                    return;
                } else {
                    m10956llL1ii("too_many_retries");
                    m10952IiL(Lil(), "too_many_retries");
                    return;
                }
            }
            StringBuilder sbIL1Iii = L111.IL1Iii("Retry ");
            sbIL1Iii.append(this.f15997I);
            iIlL1.I1I("TLL2", sbIL1Iii.toString());
            this.f16004iiIIi11.set(0);
            WebView webView = (WebView) this.f16001LlLiLL.get();
            String userAgentString = (String) llI.f30634ILil.IL1Iii(((FrameLayout) this.f30662iI.get()).getContext()).m10913IL("d", String.class, null);
            if (userAgentString == null || userAgentString.isEmpty()) {
                userAgentString = webView.getSettings().getUserAgentString();
            }
            StringBuilder sbIL1Iii2 = L111.IL1Iii("Preparing WebView, user agent is '");
            sbIL1Iii2.append(webView.getSettings().getUserAgentString());
            sbIL1Iii2.append("'");
            iIlL1.I1I("TLL2", sbIL1Iii2.toString());
            String strSubstring = userAgentString.substring(userAgentString.length() - 2);
            if (strSubstring.equals(" .") || strSubstring.equals(" ,") || strSubstring.equals(" :")) {
                userAgentString = userAgentString.substring(0, userAgentString.length() - 2);
            }
            int iIL1Iii = lliiI1.IL1Iii(this.f16005ili11);
            if (iIL1Iii == 0) {
                userAgentString = p139il1Li.I1I.IL1Iii(userAgentString, " .");
            } else if (iIL1Iii == 1) {
                userAgentString = p139il1Li.I1I.IL1Iii(userAgentString, " ,");
            } else if (iIL1Iii == 2) {
                userAgentString = p139il1Li.I1I.IL1Iii(userAgentString, " :");
            }
            iIlL1.I1I("TLL2", "Set user agent to '" + userAgentString + "'");
            webView.getSettings().setUserAgentString(userAgentString);
            webView.loadUrl("about:blank");
            webView.clearHistory();
            webView.clearFormData();
            webView.clearMatches();
            webView.clearSslPreferences();
            if (this.f30659L1iI1) {
                iIlL1.I1I("TLL2", "WebView is already prepared");
            } else {
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
                webView.getSettings().setLoadsImagesAutomatically(false);
                webView.getSettings().setCacheMode(2);
                webView.setWebChromeClient(new ILL(this));
                webView.setWebViewClient(new lIiI(this, webView));
                webView.setVisibility(4);
                this.f30659L1iI1 = true;
            }
            StringBuilder sbIL1Iii3 = L111.IL1Iii("Loading URL ");
            sbIL1Iii3.append(this.f15994I1L11L);
            iIlL1.I1I("TLL2", sbIL1Iii3.toString());
            m10953Ll1(this.f15994I1L11L);
        }

        /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
        public final boolean m10955lIlii(String str, String str2) {
            FrameLayout frameLayout = (FrameLayout) this.f30662iI.get();
            if (frameLayout != null && frameLayout.getContext() != null) {
                Context context = frameLayout.getContext();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(603979776);
                intent.setPackage("com.android.vending");
                if (intent.resolveActivity(context.getPackageManager()) != null) {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    m10958lL("tracking_link_load", str2);
                    iIlL1.I1I("TLL2", p139il1Li.I1I.IL1Iii("Started PlayStore with ", str));
                    return true;
                }
                iIlL1.m1229iILLL1("TLL2", p139il1Li.I1I.IL1Iii("Play Store not installed, or market deeplink changed: ", str));
                m10958lL("tracking_link_load_no_playstore", str2);
            }
            return false;
        }

        /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
        public final void m10956llL1ii(String str) {
            FrameLayout frameLayout = (FrameLayout) this.f30662iI.get();
            if (frameLayout == null || frameLayout.getContext() == null) {
                return;
            }
            try {
                C3402ILl.f30577IL1Iii.m10856IL().m10922Ll1(frameLayout.getContext(), this.f16008li11, this.f30663iIilII1, this.f15996ILLIi, this.f30661i1, str, (String) this.f16003iILilI.get(), this.f15994I1L11L);
            } catch (Exception e) {
                iIlL1.m1226IiL("TLL2", "Error while posting failed tracking link", e);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                synchronized (this.f30660LLL) {
                    try {
                        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                        long jCurrentTimeMillis = System.currentTimeMillis() + this.f16006ill;
                        AbstractC3404il.f30656IL1Iii.post(new IL1Iii());
                        while (System.currentTimeMillis() < jCurrentTimeMillis && !this.f30658I1.get()) {
                            this.f30660LLL.wait(this.f16006ill);
                        }
                        AbstractC3404il.f30656IL1Iii.postDelayed(new ILil(this, null), 1500L);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() + this.f16006ill;
                        while (System.currentTimeMillis() < jCurrentTimeMillis2 && this.f30662iI.get() != null) {
                            synchronized (this.f16002iI1iI) {
                                this.f16002iI1iI.wait(this.f16006ill);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("Pokemon", e);
            }
        }

        public final String toString() {
            StringBuilder sbIL1Iii = L111.IL1Iii("LoaderTask{waitTime=");
            sbIL1Iii.append(this.f16006ill);
            sbIL1Iii.append(", maxRetries=");
            sbIL1Iii.append(this.f16010);
            sbIL1Iii.append(", maxRedirects=");
            sbIL1Iii.append(this.f15998L11);
            sbIL1Iii.append(", redirectAutoClicksManually=");
            sbIL1Iii.append(this.f16000LlIl);
            sbIL1Iii.append(", waitingTask=");
            sbIL1Iii.append(this.f15995IIiI);
            sbIL1Iii.append(", scheduledAt=");
            sbIL1Iii.append(this.f16007lliiI1);
            sbIL1Iii.append(", lock=");
            sbIL1Iii.append(this.f30660LLL);
            sbIL1Iii.append(", container=");
            sbIL1Iii.append(this.f30662iI);
            sbIL1Iii.append(", webView=");
            sbIL1Iii.append(this.f16001LlLiLL);
            sbIL1Iii.append(", trackingLink='");
            sbIL1Iii.append(this.f15994I1L11L);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", appId='");
            sbIL1Iii.append(this.f15996ILLIi);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", targetingGroupUUID='");
            sbIL1Iii.append(this.f16008li11);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", clickUUID='");
            sbIL1Iii.append(this.f30663iIilII1);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", campaignUUID='");
            sbIL1Iii.append(this.f30661i1);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", type=");
            sbIL1Iii.append(p139il1Li.ILL.IL1Iii(this.f16005ili11));
            sbIL1Iii.append(", retries=");
            sbIL1Iii.append(this.f15997I);
            sbIL1Iii.append(", redirects=");
            sbIL1Iii.append(this.f16004iiIIi11);
            sbIL1Iii.append(", currentUrl='");
            sbIL1Iii.append(this.f16003iILilI);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", loadingStart=");
            sbIL1Iii.append(this.f16009i11i);
            sbIL1Iii.append(", webViewPrepared=");
            sbIL1Iii.append(this.f30659L1iI1);
            sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
            return sbIL1Iii.toString();
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m10957il() {
            iIlL1.I1I("TLL2", "Destroying WebView");
            if (this.f30662iI.get() != null) {
                ((FrameLayout) this.f30662iI.get()).removeAllViews();
            }
            WebView webView = (WebView) this.f16001LlLiLL.getAndSet(null);
            if (webView != null) {
                webView.setWebViewClient(new WebViewClient());
                webView.stopLoading();
                webView.onPause();
                webView.removeAllViews();
                webView.destroy();
            }
        }

        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public final void m10958lL(String str, String str2) {
            FrameLayout frameLayout = (FrameLayout) this.f30662iI.get();
            if (frameLayout == null || frameLayout.getContext() == null) {
                return;
            }
            try {
                Context context = frameLayout.getContext();
                HashMap map = new HashMap();
                map.put("tracking_link", this.f15994I1L11L);
                map.put(FileUploadManager.b, this.f16003iILilI.get());
                map.put("reason", str2);
                map.put("app_id", this.f15996ILLIi);
                map.put("click_uuid", this.f30663iIilII1);
                map.put("targeting_group_uuid", this.f16008li11);
                map.put("campaign_uuid", this.f30661i1);
                map.put("retries", Integer.valueOf(this.f15997I.get()));
                map.put("redirects", this.f16004iiIIi11);
                DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
                map.put("duration", Long.valueOf(System.currentTimeMillis() - this.f16009i11i));
                C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL(str, k0.c, new HashMap(), map, null));
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("TLL2", e);
            }
        }

        public lLi1LL(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, int i, I1I i1i) {
            this.f15994I1L11L = str;
            this.f16008li11 = str3;
            this.f30663iIilII1 = str4;
            this.f30661i1 = str5;
            this.f15996ILLIi = str2;
            this.f16005ili11 = i;
            this.f15999LIl = i1i;
            this.f30662iI = new AtomicReference(frameLayout);
            if (i != 2 && i != 3) {
                this.f16006ill = 8000L;
                this.f16010 = 3;
                this.f15998L11 = 20;
                this.f16000LlIl = true;
                return;
            }
            this.f16006ill = 2500L;
            this.f16010 = 1;
            this.f15998L11 = 20;
            this.f16000LlIl = false;
        }

        public static void Ilil(lLi1LL lli1ll, int i, String str) {
            lli1ll.getClass();
            iIlL1.m1227Ll1("TLL2", "Failed to load tracking link (code " + i + "): " + str);
            lli1ll.f16003iILilI.set(str);
            if (i == 181472784 || i == 181472785) {
                lli1ll.m10956llL1ii("crash_render_process_gone");
            }
            lli1ll.iIlLiL();
        }

        /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
        public static void m10945l(lLi1LL lli1ll) {
            lli1ll.m10957il();
            lli1ll.m10951IL();
            lli1ll.f30659L1iI1 = false;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f30657ILil = new ILil(new PriorityBlockingQueue(), new IL1Iii());
        StringBuilder sbIL1Iii = L111.IL1Iii("adjoe-waiter-");
        sbIL1Iii.append(Thread.currentThread().getName());
        f30655I1I = new Timer(sbIL1Iii.toString());
    }

    public static void ILil(String str, FrameLayout frameLayout, String str2, String str3, String str4, String str5, int i, I1I i1i) {
        if (!IIiI.ILil()) {
            iIlL1.m1227Ll1("TLL2", "Tracking Link Loader Started on non-main process.");
            i1i.a(str2);
        } else {
            f30657ILil.execute(new lLi1LL(str, frameLayout, str2, str3, str4, str5, i, i1i));
        }
    }
}
