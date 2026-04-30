package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import com.inmobi.media.C2450v6;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2450v6 {
    public final GestureDetectorOnGestureListenerC2185ec a;
    public final int b;
    public InterfaceC2513z5 c;

    public static final void b(C2450v6 this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        M6.a(this$0.a.getLandingPageHandler(), "open", str, str2, null, false, 24);
    }

    public static final void c(C2450v6 this$0, String str, String str2) {
        R6 r6;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            S6 s6 = this$0.a.getLandingPageHandler().f;
            if (s6 != null) {
                String strA = J6.a(str2);
                M6 landingPageHandler = this$0.a.getLandingPageHandler();
                int i = landingPageHandler.h + 1;
                landingPageHandler.h = i;
                r6 = new R6(s6, strA, i, 8);
            } else {
                r6 = null;
            }
            if (r6 != null) {
                r6.g = "IN_NATIVE";
            }
            this$0.a.getLandingPageHandler().d("openEmbedded", str, str2, r6);
        } catch (Exception e) {
            this$0.a.a(str, "Unexpected error", "openEmbedded");
            AbstractC2228h7.a((byte) 1, "InMobi", "Failed to open URL; SDK encountered unexpected error");
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling openEmbedded() request from creative; ")));
            }
        }
    }

    public final GestureDetectorOnGestureListenerC2185ec a() {
        if (Intrinsics.areEqual(this.a.getRoute().b, "default")) {
            return this.a;
        }
        tf webViewFactory = this.a.getWebViewFactory();
        webViewFactory.getClass();
        Intrinsics.checkNotNullParameter("default", "id");
        return (GestureDetectorOnGestureListenerC2185ec) webViewFactory.b.get("default");
    }

    @JavascriptInterface
    public final void customExpand(@Nullable String str, @Nullable String str2, int i, float f, boolean z, boolean z2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/v6;->customExpand(Ljava/lang/String;Ljava/lang/String;IFZZ)V");
        safedk_v6_customExpand_4bac303d25786b9c3606f2b63fed8d7b(str, str2, i, f, z, z2);
        BrandSafetyUtils.onMraidExpand(com.safedk.android.utils.h.i, str, str2, this.a, "imraid.customExpand");
    }

    @JavascriptInterface
    public final void logTelemetryEvent(@Nullable String str, @Nullable String eventType, @Nullable String str2) {
        if (eventType == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).b(str3, "eventType is null");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).a(str4, "logTelemetryEvent is called: ".concat(eventType));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        gestureDetectorOnGestureListenerC2185ec.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2329nc c2329nc = gestureDetectorOnGestureListenerC2185ec.W;
        if (c2329nc != null) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (c2329nc.g.get()) {
                return;
            }
            if (c2329nc.f.decrementAndGet() <= 0) {
                c2329nc.g.set(true);
                Map mapA = c2329nc.a();
                long j = c2329nc.c;
                ScheduledExecutorService scheduledExecutorService = Ie.a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
                Pd pd = Pd.a;
                Pd.b("TemplateEventDropped", mapA, Td.a);
                return;
            }
            if (str2 != null) {
                try {
                } catch (JSONException e) {
                    Pd pd2 = Pd.a;
                    e.toString();
                }
                if (new JSONObject(str2).length() == 0) {
                    str2 = null;
                }
            }
            String str5 = c2329nc.a.k;
            if (str5 == null) {
                str5 = "";
            }
            Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("trigger", str5), TuplesKt.to("plType", String.valueOf(c2329nc.a.a.m())), TuplesKt.to("markupType", c2329nc.a.b), TuplesKt.to("networkType", L3.q()));
            if (str2 != null) {
                mapMutableMapOf.put("payload", str2);
            }
            if (c2329nc.a.c.length() > 0) {
                mapMutableMapOf.put("metadataBlob", c2329nc.a.c);
            }
            Pd.b(eventType, mapMutableMapOf, Td.b);
        }
    }

    @JavascriptInterface
    public final void open(@Nullable String str, @Nullable String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/v6;->open(Ljava/lang/String;Ljava/lang/String;)V");
        safedk_v6_open_3385d6366de2c1ef490b773732d8515b(str, str2);
        BrandSafetyUtils.onMraidOpen(com.safedk.android.utils.h.i, str, str2, this.a, "mraid.open");
    }

    @JavascriptInterface
    public final void openEmbedded(@Nullable String str, @Nullable String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/v6;->openEmbedded(Ljava/lang/String;Ljava/lang/String;)V");
        safedk_v6_openEmbedded_70fc6c64c24c5a05cc4e815fc2cbd395(str, str2);
        BrandSafetyUtils.onMraidOpen(com.safedk.android.utils.h.i, str, str2, this.a, "imraid.openEmbedded");
    }

    @JavascriptInterface
    public final void openExternal(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/v6;->openExternal(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        safedk_v6_openExternal_cb25db6c1d7ada22dcd8f3e54d2bd34d(str, str2, str3);
        BrandSafetyUtils.onMraidOpen(com.safedk.android.utils.h.i, str, str2, this.a, "imraid.openExternal");
    }

    @JavascriptInterface
    public final void openWithoutTracker(@Nullable String str, @Nullable String str2) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/v6;->openWithoutTracker(Ljava/lang/String;Ljava/lang/String;)V");
        safedk_v6_openWithoutTracker_31682e58bf030e996719125206c4a540(str, str2);
        BrandSafetyUtils.onMraidOpen(com.safedk.android.utils.h.i, str, str2, this.a, "imraid.openWithoutTracker");
    }

    public C2450v6(int i, GestureDetectorOnGestureListenerC2185ec mRenderView) {
        Intrinsics.checkNotNullParameter(mRenderView, "mRenderView");
        this.a = mRenderView;
        this.b = i;
    }

    public static final void b(C2450v6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.r();
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str, rf.a(e, H6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting current position; ")));
            }
        }
    }

    public static final void d(C2450v6 this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        M6.a(this$0.a.getLandingPageHandler(), "openWithoutTracker", str, str2, null, true, 8);
    }

    public static final void e(C2450v6 this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this$0.a;
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            gestureDetectorOnGestureListenerC2185ec.b(str, str2.subSequence(i, length + 1).toString());
        } catch (Exception e) {
            this$0.a.a(str, "Unexpected error", "playVideo");
            AbstractC2228h7.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling playVideo() request from creative; ")));
            }
        }
    }

    public static final void f(C2450v6 this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.getSiblingWebviewManager().b(this$0.a.getRoute().b, str, str2);
        } catch (Exception e) {
            this$0.a.a("sendMessage", AbstractC2361pc.a(str, 310));
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling sendMessage() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void asyncPing(@Nullable String str, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "asyncPing called: ", url));
        }
        if (!URLUtil.isValidUrl(url)) {
            this.a.a(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            N9 n9 = new N9(url, this.c);
            n9.x = false;
            n9.t = false;
            n9.u = false;
            n9.a(new C2445v1(new C2461w1(n9, new C2402s6(this))));
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "asyncPing");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered internal error in handling asyncPing() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void cancelSaveContent(@Nullable String str, @NotNull String mediaId) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "cancelSaveContent called. mediaId:", mediaId));
        }
    }

    @JavascriptInterface
    public final void close(@Nullable final String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "close called");
        }
        final GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).a(str3, "webview not present cannot be closed");
                return;
            }
            return;
        }
        if (!gestureDetectorOnGestureListenerC2185ecA.K0) {
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.L丨l丨ll丨L
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.a(gestureDetectorOnGestureListenerC2185ecA, this, str);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).b(str4, "close called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void closeAll(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "closeAll is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z53 != null) {
            String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z53).a(str4, Ob.a(gestureDetectorOnGestureListenerC2185ecA, str4, "TAG", "closeAll "));
        }
        InterfaceC2105a0 interfaceC2105a0 = gestureDetectorOnGestureListenerC2185ecA.j0;
        if (interfaceC2105a0 != null) {
            interfaceC2105a0.b();
        }
        Activity activity = (Activity) gestureDetectorOnGestureListenerC2185ecA.q.get();
        if (activity != null) {
            activity.finish();
        }
    }

    @JavascriptInterface
    public final void closeCustomExpand(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "closeCustomExpand called.");
        }
        if (this.b != 1) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                StringBuilder sbA = H6.a(str3, "access$getTAG$p(...)", "closeCustomExpand called in incorrect Ad type: ");
                sbA.append(this.b);
                ((A5) interfaceC2513z52).b(str3, sbA.toString());
                return;
            }
            return;
        }
        if (this.a != null) {
            new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.i丨l1Li
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.a(this.f16383ill);
                }
            });
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).b(str4, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void customExpandInNative(@Nullable String str, @NotNull String url, float f, boolean z) {
        R6 r6;
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "customExpandInNative called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "customExpandInNative called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b != 1) {
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str4 = AbstractC2466w6.a;
                StringBuilder sbA = H6.a(str4, "access$getTAG$p(...)", "customExpandInNative called in incorrect Ad type: ");
                sbA.append(this.b);
                ((A5) interfaceC2513z53).b(str4, sbA.toString());
                return;
            }
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            gestureDetectorOnGestureListenerC2185ec.a(str, "Invalid screenPercentage", "customExpandInNative");
            return;
        }
        S6 s6 = gestureDetectorOnGestureListenerC2185ec.getLandingPageHandler().f;
        if (s6 != null) {
            String strA = J6.a(url);
            M6 landingPageHandler = this.a.getLandingPageHandler();
            int i = landingPageHandler.h + 1;
            landingPageHandler.h = i;
            r6 = new R6(s6, strA, i, 8);
        } else {
            r6 = null;
        }
        R6 r62 = r6;
        if (r62 != null) {
            r62.g = "IN_NATIVE";
        }
        M6 landingPageHandler2 = this.a.getLandingPageHandler();
        F6 funnelState = F6.d;
        landingPageHandler2.getClass();
        Intrinsics.checkNotNullParameter(funnelState, "funnelState");
        J6.a(funnelState, r62, (Integer) 8010, (Function2) new L6(landingPageHandler2));
        int iA = this.a.getLandingPageHandler().a("customExpandInNative", str, url, r62, new C2239i2(f, z));
        InterfaceC2513z5 interfaceC2513z54 = this.c;
        if (interfaceC2513z54 != null) {
            String str5 = AbstractC2466w6.a;
            ((A5) interfaceC2513z54).a(str5, X8.a(str5, "access$getTAG$p(...)", "customExpandInNativeRequest: ", iA));
        }
        if (iA == 3) {
            Z3 z3 = Z3.a;
            a(str, url, 0, f, !z, r62);
        }
    }

    @JavascriptInterface
    public final void destroyWebView(@Nullable String str, @Nullable final String str2) throws JSONException {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "destroyWebView called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null && gestureDetectorOnGestureListenerC2185ecA.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "destroyWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC2185ec.a("destroyWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.L1丨ll
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.a(this.f16201ill, str2);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        Lazy lazy2 = AbstractC2361pc.a;
        JSONObject jSONObjectA2 = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", 302);
        gestureDetectorOnGestureListenerC2185ec2.a("destroyWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void disableBackButton(@Nullable String str, boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "disableBackButton called");
        }
        this.a.getWebViewFactory().a(new C2418t6(z));
    }

    @JavascriptInterface
    public final void disableCloseRegion(@Nullable final String str, final boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "disableCloseRegion called");
        }
        final GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.II1lI
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.a(gestureDetectorOnGestureListenerC2185ecA, z, this, str);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            return;
        }
        this.a.a(str, "Unexpected error", "disableCloseRegion");
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void fireAdFailed(@Nullable String str) {
        try {
            InterfaceC2513z5 interfaceC2513z5 = this.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).a(str2, "fireAdFailed called.");
            }
            this.a.j();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdFailed");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdFailed() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireAdReady(@Nullable String str) {
        try {
            InterfaceC2513z5 interfaceC2513z5 = this.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).a(str2, "fireAdReady called.");
            }
            this.a.k();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdReady");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdReady() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireComplete(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "fireComplete is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z53 != null) {
            String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z53).c(str4, Ob.a(gestureDetectorOnGestureListenerC2185ec, str4, "TAG", "completeFromInterActive "));
        }
        C2176e3 c2176e3 = gestureDetectorOnGestureListenerC2185ec.T0;
        if (c2176e3 != null && !c2176e3.g.get()) {
            c2176e3.d.i = 1;
            Intrinsics.checkNotNull(c2176e3.c);
        }
        InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z54 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z54).a(TAG, "completeFromInterActive");
        }
    }

    @JavascriptInterface
    public final void fireSkip(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5;
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).a(str2, "fireSkip is called");
        }
        if (this.a == null && (interfaceC2513z5 = this.c) != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).b(str3, "Found a null instance of render view!");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z53 != null) {
            String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z53).c(str4, Ob.a(gestureDetectorOnGestureListenerC2185ec, str4, "TAG", "skipFromInterActive "));
        }
        C2176e3 c2176e3 = gestureDetectorOnGestureListenerC2185ec.T0;
        if (c2176e3 != null && !c2176e3.g.get()) {
            c2176e3.d.h = 1;
            Intrinsics.checkNotNull(c2176e3.c);
        }
        InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z54 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z54).a(TAG, "skipFromInterActive");
        }
    }

    @JavascriptInterface
    @Nullable
    public final String getAdContext(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getAdContext is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            InterfaceC2105a0 adPodHandler = gestureDetectorOnGestureListenerC2185ecA.getAdPodHandler();
            if (adPodHandler != null) {
                return ((S0) adPodHandler).K();
            }
            return null;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
        }
        return null;
    }

    @JavascriptInterface
    public final void getBlob(@Nullable String str, @Nullable String str2) {
        InterfaceC2124b2 interfaceC2124b2;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "getBlob is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z53 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).a(TAG, "getBlob");
        }
        if (str == null || str2 == null || (interfaceC2124b2 = gestureDetectorOnGestureListenerC2185ec.f0) == null) {
            return;
        }
        ((S0) interfaceC2124b2).a(str, str2, gestureDetectorOnGestureListenerC2185ec, gestureDetectorOnGestureListenerC2185ec.getImpressionId());
    }

    @JavascriptInterface
    @NotNull
    public final String getCurrentPosition(@Nullable String str) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getCurrentPosition called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
        if (gestureDetectorOnGestureListenerC2185ec2 == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 == null) {
                return "";
            }
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
            return "";
        }
        synchronized (gestureDetectorOnGestureListenerC2185ec2.getCurrentPositionMonitor()) {
            this.a.C = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.丨LI丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.b(this.f16491ill);
                }
            });
            while (true) {
                gestureDetectorOnGestureListenerC2185ec = this.a;
                if (gestureDetectorOnGestureListenerC2185ec.C) {
                    try {
                        gestureDetectorOnGestureListenerC2185ec.getCurrentPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return gestureDetectorOnGestureListenerC2185ec.getCurrentPosition();
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getCurrentRenderingIndex is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            return gestureDetectorOnGestureListenerC2185ecA.getCurrentRenderingPodAdIndex();
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 == null) {
            return 0;
        }
        String str3 = AbstractC2466w6.a;
        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
        ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
        return 0;
    }

    @JavascriptInterface
    @NotNull
    public final String getDefaultPosition(@Nullable String str) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getDefaultPosition called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
        if (gestureDetectorOnGestureListenerC2185ec2 == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
            }
            String string = new JSONObject().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        synchronized (gestureDetectorOnGestureListenerC2185ec2.getDefaultPositionMonitor()) {
            this.a.B = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.IlliI丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.c(this.f16182ill);
                }
            });
            while (true) {
                gestureDetectorOnGestureListenerC2185ec = this.a;
                if (gestureDetectorOnGestureListenerC2185ec.B) {
                    try {
                        gestureDetectorOnGestureListenerC2185ec.getDefaultPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return gestureDetectorOnGestureListenerC2185ec.getDefaultPosition();
    }

    @JavascriptInterface
    public final int getDeviceVolume(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getDeviceVolume called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
            }
            return -1;
        }
        try {
            F7 mediaProcessor = gestureDetectorOnGestureListenerC2185ec.getMediaProcessor();
            if (mediaProcessor != null) {
                return mediaProcessor.a();
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getDeviceVolume");
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str4 = AbstractC2466w6.a;
                ((A5) interfaceC2513z53).b(str4, rf.a(e, H6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDeviceVolume() request from creative; ")));
            }
        }
        return -1;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getMaxDeviceVolume called");
        }
        try {
            return L3.a.m();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getMaxDeviceVolume");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 == null) {
                return 0;
            }
            String str3 = AbstractC2466w6.a;
            ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; ")));
            return 0;
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getMaxSize(@Nullable String str) {
        int i;
        int i2;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getMaxSize called");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Activity fullScreenActivity = this.a.getFullScreenActivity();
            if (fullScreenActivity == null) {
                Context containerContext = this.a.getContainerContext();
                if ((containerContext instanceof Activity ? (Activity) containerContext : null) == null) {
                    return getScreenSize(str);
                }
                Context containerContext2 = this.a.getContainerContext();
                Intrinsics.checkNotNull(containerContext2, "null cannot be cast to non-null type android.app.Activity");
                fullScreenActivity = (Activity) containerContext2;
            }
            FrameLayout frameLayout = (FrameLayout) fullScreenActivity.findViewById(R.id.content);
            int iB = B2.b(frameLayout.getWidth() / U3.b());
            int iB2 = B2.b(frameLayout.getHeight() / U3.b());
            if (this.a.getFullScreenActivity() != null && (iB == 0 || iB2 == 0)) {
                Intrinsics.checkNotNull(frameLayout);
                ViewTreeObserverOnGlobalLayoutListenerC2386r6 viewTreeObserverOnGlobalLayoutListenerC2386r6 = new ViewTreeObserverOnGlobalLayoutListenerC2386r6(frameLayout, this.c);
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC2386r6);
                Boolean bool = Boolean.FALSE;
                synchronized (bool) {
                    try {
                        bool.wait();
                    } catch (InterruptedException unused) {
                    }
                    i = viewTreeObserverOnGlobalLayoutListenerC2386r6.c;
                    i2 = viewTreeObserverOnGlobalLayoutListenerC2386r6.d;
                    Unit unit = Unit.INSTANCE;
                }
                iB2 = i2;
                iB = i;
            }
            try {
                jSONObject.put("width", iB);
                jSONObject.put("height", iB2);
            } catch (JSONException e) {
                InterfaceC2513z5 interfaceC2513z52 = this.c;
                if (interfaceC2513z52 != null) {
                    String str3 = AbstractC2466w6.a;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z52).a(str3, "Error while creating max size Json.", e);
                }
            }
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z53).a(str4, "getMaxSize called:" + jSONObject);
            }
        } catch (Exception e2) {
            this.a.a(str, "Unexpected error", "getMaxSize");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str5, rf.a(e2, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getMaxSize() request from creative; ")));
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientation(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getOrientation called");
        }
        byte bG = U3.g();
        return bG == 1 ? "0" : bG == 3 ? "90" : bG == 2 ? "180" : bG == 4 ? "270" : "-1";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlacementType(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getPlacementType called");
        }
        return 1 == this.b ? "interstitial" : "inline";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatform(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 == null) {
            return "android";
        }
        String str2 = AbstractC2466w6.a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((A5) interfaceC2513z5).a(str2, "getPlatform. Platform:android");
        return "android";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatformVersion(@Nullable String str) {
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "getPlatformVersion. Version:", strValueOf));
        }
        return strValueOf;
    }

    @JavascriptInterface
    @NotNull
    public final String getRenderableAdIndexes(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getRenderableAdIndexes is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
            }
            String string = new JSONArray().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        JSONArray renderableAdIndexes = gestureDetectorOnGestureListenerC2185ecA.getRenderableAdIndexes();
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "renderableAdIndexes called:" + renderableAdIndexes);
        }
        String string2 = renderableAdIndexes.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @JavascriptInterface
    @Nullable
    public final String getSafeArea(@Nullable String str) {
        JSONObject safeArea = this.a.getSafeArea();
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getSafeArea called:" + safeArea);
        }
        if (safeArea != null) {
            return safeArea.toString();
        }
        return null;
    }

    @JavascriptInterface
    @NotNull
    public final String getScreenSize(@Nullable String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", U3.h().a);
            jSONObject.put("height", U3.h().b);
            InterfaceC2513z5 interfaceC2513z5 = this.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).c(str2, "Message:Width x Height : " + U3.h().a + 'x' + U3.h().b);
            }
        } catch (JSONException unused) {
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getScreenSize");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error while getting screen dimensions; ")));
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            ((A5) interfaceC2513z53).a(str4, I6.a(str4, "access$getTAG$p(...)", "getScreenSize called:", string));
        }
        return string;
    }

    @JavascriptInterface
    @NotNull
    public final String getSdkVersion(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 == null) {
            return "10.8.7";
        }
        String str2 = AbstractC2466w6.a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((A5) interfaceC2513z5).a(str2, "getSdkVersion called. Version:10.8.7");
        return "10.8.7";
    }

    @JavascriptInterface
    public final long getShowTimeStamp(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "getShowTimeStamp is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 == null) {
                return 0L;
            }
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
            return 0L;
        }
        long showTimeStamp = gestureDetectorOnGestureListenerC2185ecA.getShowTimeStamp();
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "getShowTimeStamp is " + showTimeStamp);
        }
        return showTimeStamp;
    }

    @JavascriptInterface
    @NotNull
    public final String getState(@Nullable String str) {
        String viewState = this.a.getViewState();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = viewState.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).c(str2, I6.a(str2, "access$getTAG$p(...)", "getState called:", lowerCase));
        }
        return lowerCase;
    }

    @JavascriptInterface
    @NotNull
    public final String getVersion(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 == null) {
            return "2.0";
        }
        String str2 = AbstractC2466w6.a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        ((A5) interfaceC2513z5).a(str2, "getVersion called. Version:2.0");
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "impressionFired is called");
        }
        this.a.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void incentCompleted(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2450v6.incentCompleted(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "isBackButtonDisabled called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            gestureDetectorOnGestureListenerC2185ecA = this.a;
        }
        return gestureDetectorOnGestureListenerC2185ecA.H;
    }

    @JavascriptInterface
    @NotNull
    public final String isDeviceMuted(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "isDeviceMuted called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 == null) {
                return TJAdUnitConstants.String.FALSE;
            }
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
            return TJAdUnitConstants.String.FALSE;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "JavaScript called: isDeviceMuted()");
        }
        boolean z = false;
        try {
            F7 mediaProcessor = this.a.getMediaProcessor();
            Intrinsics.checkNotNull(mediaProcessor);
            InterfaceC2513z5 interfaceC2513z54 = mediaProcessor.b;
            if (interfaceC2513z54 != null) {
                ((A5) interfaceC2513z54).c("MraidMediaProcessor", "isVolumeMuted");
            }
            Context contextD = Uc.d();
            if (contextD != null) {
                Object systemService = contextD.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    if (2 != audioManager.getRingerMode()) {
                        z = true;
                    }
                }
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z55 = this.c;
            if (interfaceC2513z55 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z55).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if device is muted; ")));
            }
        }
        return String.valueOf(z);
    }

    @JavascriptInterface
    @NotNull
    public final String isHeadphonePlugged(@Nullable String str) {
        boolean zB;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "isHeadphonePlugged called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 == null) {
                return TJAdUnitConstants.String.FALSE;
            }
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
            return TJAdUnitConstants.String.FALSE;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "JavaScript called: isHeadphonePlugged()");
        }
        try {
            F7 mediaProcessor = this.a.getMediaProcessor();
            Intrinsics.checkNotNull(mediaProcessor);
            mediaProcessor.getClass();
            zB = F7.b();
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if headphones are plugged-in; ")));
            }
            zB = false;
        }
        return String.valueOf(zB);
    }

    @JavascriptInterface
    public final boolean isViewable(@Nullable String str) {
        String str2 = AbstractC2466w6.a;
        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec != null) {
            return gestureDetectorOnGestureListenerC2185ec.F == EnumC2171df.c;
        }
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).b(str2, "Found a null instance of render view!");
        }
        return false;
    }

    @JavascriptInterface
    public final void loadAd(@Nullable String str, int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, X8.a(str2, "access$getTAG$p(...)", "loadAd is called with index - ", i));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z53 != null) {
            String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z53).a(str4, Ob.a(gestureDetectorOnGestureListenerC2185ecA, str4, "TAG", "loadPodAd "));
        }
        if (gestureDetectorOnGestureListenerC2185ecA.F == EnumC2171df.c && gestureDetectorOnGestureListenerC2185ecA.j0 != null && !gestureDetectorOnGestureListenerC2185ecA.J.get()) {
            InterfaceC2105a0 interfaceC2105a0 = gestureDetectorOnGestureListenerC2185ecA.j0;
            if (interfaceC2105a0 != null) {
                interfaceC2105a0.a(i, gestureDetectorOnGestureListenerC2185ecA);
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z54 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z54).b(TAG, "Cannot load index pod ad as the current ad is not viewable");
        }
        gestureDetectorOnGestureListenerC2185ecA.a(false);
    }

    @JavascriptInterface
    public final void loadWebView(@Nullable String str, @Nullable final String str2, @Nullable final String str3) throws JSONException {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str4 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str4, I6.a(str4, "access$getTAG$p(...)", "loadWebView called with html: ", str3));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null && gestureDetectorOnGestureListenerC2185ecA.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str5 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str5, "loadWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC2185ec.a("loadWebView", jSONObjectA);
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA2 = a();
        if (gestureDetectorOnGestureListenerC2185ecA2 == null || gestureDetectorOnGestureListenerC2185ecA2.getPlacementType() != 1) {
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str6 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
                ((A5) interfaceC2513z53).b(str6, "sibling creation not allowed for inline placement type");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy2 = AbstractC2361pc.a;
            JSONObject jSONObjectA2 = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", 312);
            gestureDetectorOnGestureListenerC2185ec2.a("loadWebView", jSONObjectA2);
            return;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec3 = this.a;
            Lazy lazy3 = AbstractC2361pc.a;
            JSONObject jSONObjectA3 = AbstractC2118ad.a("", "targetViewId", "id", "");
            jSONObjectA3.put("errorCode", 302);
            gestureDetectorOnGestureListenerC2185ec3.a("loadWebView", jSONObjectA3);
            return;
        }
        if (str3 == null || str3.length() == 0) {
            this.a.a("loadWebView", AbstractC2361pc.a(str2, 301));
            return;
        }
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        Runnable runnable = new Runnable() { // from class: i丨l.丨丨l1i1L丨
            @Override // java.lang.Runnable
            public final void run() {
                C2450v6.a(this.f16542ill, str2, str3);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @JavascriptInterface
    public final void log(@Nullable String str, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).c(str2, I6.a(str2, "access$getTAG$p(...)", "Log called. Message:", message));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        gestureDetectorOnGestureListenerC2185ec.getClass();
        Gb gb = GestureDetectorOnGestureListenerC2185ec.Y0;
        gb.getClass();
        if (!((Boolean) GestureDetectorOnGestureListenerC2185ec.b1.getValue(gb, Gb.a[0])).booleanValue() || message == null) {
            return;
        }
        gestureDetectorOnGestureListenerC2185ec.getListener().a(message);
    }

    @JavascriptInterface
    public final void onAudioStateChanged(@Nullable String str, int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, X8.a(str2, "access$getTAG$p(...)", "onAudioStateChanged is called: ", i));
        }
        D1.b.getClass();
        D1 d1 = (D1) D1.c.get(i);
        if (d1 == null) {
            d1 = D1.d;
        }
        if (d1 != D1.d) {
            this.a.getListener().a(d1);
        }
    }

    @JavascriptInterface
    public final void onOrientationChange(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, ">>> onOrientationChange() >>> This API is deprecated!");
        }
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(@Nullable String str, boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "onAudioMuteInteraction is called: " + z);
        }
        this.a.getListener().a(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onUserInteraction(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C2450v6.onUserInteraction(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final void ping(@Nullable String str, @Nullable String str2, boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "ping called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = Intrinsics.compare((int) str2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC2513z5 interfaceC2513z53 = this.c;
                if (interfaceC2513z53 != null) {
                    String str5 = AbstractC2466w6.a;
                    Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z53).a(str5, "JavaScript called ping() URL: >>> " + str2 + " <<<");
                }
                try {
                    C2478x2.a.a(str2, z, this.c);
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "ping");
                    AbstractC2228h7.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC2513z5 interfaceC2513z54 = this.c;
                    if (interfaceC2513z54 != null) {
                        String str6 = AbstractC2466w6.a;
                        ((A5) interfaceC2513z54).b(str6, rf.a(e, H6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling ping() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(@Nullable String str, @Nullable String str2, boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "openInWebView called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = Intrinsics.compare((int) str2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                InterfaceC2513z5 interfaceC2513z53 = this.c;
                if (interfaceC2513z53 != null) {
                    String str5 = AbstractC2466w6.a;
                    Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z53).a(str5, "JavaScript called pingInWebView() URL: >>> " + str2 + " <<<");
                }
                try {
                    C2478x2.a.b(str2, z, this.c);
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "pingInWebView");
                    AbstractC2228h7.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    InterfaceC2513z5 interfaceC2513z54 = this.c;
                    if (interfaceC2513z54 != null) {
                        String str6 = AbstractC2466w6.a;
                        ((A5) interfaceC2513z54).b(str6, rf.a(e, H6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling pingInWebView() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "pingInWebView");
    }

    @JavascriptInterface
    public final void pingV2(@Nullable String str, @NotNull String pingJson) {
        Intrinsics.checkNotNullParameter(pingJson, "pingJson");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "pingV2 called with JSON: >>> " + pingJson + " <<<");
        }
        try {
            this.a.b(pingJson);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "ping");
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            gestureDetectorOnGestureListenerC2185ec.getClass();
            Intrinsics.checkNotNullParameter(e, "e");
            InterfaceC2513z5 interfaceC2513z52 = gestureDetectorOnGestureListenerC2185ec.i;
            if (interfaceC2513z52 != null) {
                String str3 = GestureDetectorOnGestureListenerC2185ec.a1;
                ((A5) interfaceC2513z52).a(str3, Ob.a(gestureDetectorOnGestureListenerC2185ec, str3, "TAG", "handlePingException "), e);
            }
            Ha ha = gestureDetectorOnGestureListenerC2185ec.m;
            EnumC2321n4[] enumC2321n4Arr = EnumC2321n4.a;
            ((Yb) ha).a("", -107, "Ping exception occurred", System.currentTimeMillis(), 0);
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            AbstractC2228h7.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str4 = AbstractC2466w6.a;
                ((A5) interfaceC2513z53).b(str4, rf.a(e, H6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling ping() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void playVideo(@Nullable final String str, @Nullable final String str2) {
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z5 = this.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && StringsKt.startsWith$default(str2, "http", false, 2, (Object) null) && (StringsKt.endsWith$default(str2, com.safedk.android.utils.n.d, false, 2, (Object) null) || StringsKt.endsWith$default(str2, "avi", false, 2, (Object) null) || StringsKt.endsWith$default(str2, "m4v", false, 2, (Object) null))) {
                InterfaceC2513z5 interfaceC2513z52 = this.c;
                if (interfaceC2513z52 != null) {
                    String str4 = AbstractC2466w6.a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z52).a(str4, "JavaScript called: playVideo (" + str2 + ')');
                }
                new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.il丨L
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2450v6.e(this.f16364ill, str, str2);
                    }
                });
                return;
            }
        }
        this.a.a(str, "Null or empty or invalid media playback URL supplied", "playVideo");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "registerBackButtonPressedEventListener called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
            if (interfaceC2513z53 != null) {
                String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z53).a(TAG, "registerBackButtonPressedEventListener " + gestureDetectorOnGestureListenerC2185ec);
            }
            gestureDetectorOnGestureListenerC2185ec.I = str;
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "registerBackButtonPressedEventListener");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str4 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str4, rf.a(e, H6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(@Nullable String jsCallbackNamespace) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "registerDeviceMuteEventListener called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                F7 mediaProcessor = gestureDetectorOnGestureListenerC2185ec.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.d == null) {
                        C2403s7 c2403s7 = new C2403s7(new C7(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.d = c2403s7;
                        c2403s7.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceMuteEventListener");
                InterfaceC2513z5 interfaceC2513z53 = this.c;
                if (interfaceC2513z53 != null) {
                    String str3 = AbstractC2466w6.a;
                    ((A5) interfaceC2513z53).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(@Nullable String jsCallbackNamespace) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "registerDeviceVolumeChangeEventListener called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                F7 mediaProcessor = gestureDetectorOnGestureListenerC2185ec.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    Context contextD = Uc.d();
                    if (contextD != null && mediaProcessor.e == null) {
                        C2403s7 c2403s7 = new C2403s7(new D7(mediaProcessor, jsCallbackNamespace, contextD, new Handler(Looper.getMainLooper())));
                        mediaProcessor.e = c2403s7;
                        c2403s7.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(jsCallbackNamespace, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                InterfaceC2513z5 interfaceC2513z53 = this.c;
                if (interfaceC2513z53 != null) {
                    String str3 = AbstractC2466w6.a;
                    ((A5) interfaceC2513z53).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(@Nullable String jsCallbackNamespace) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "registerHeadphonePluggedEventListener called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str2 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str2, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (jsCallbackNamespace != null) {
            try {
                F7 mediaProcessor = gestureDetectorOnGestureListenerC2185ec.getMediaProcessor();
                if (mediaProcessor != null) {
                    Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
                    if (mediaProcessor.f == null) {
                        C2403s7 c2403s7 = new C2403s7(new B7(mediaProcessor, jsCallbackNamespace));
                        mediaProcessor.f = c2403s7;
                        c2403s7.b();
                    }
                }
            } catch (Exception e) {
                this.a.a(jsCallbackNamespace, "Unexpected error", "registerHeadphonePluggedEventListener");
                InterfaceC2513z5 interfaceC2513z53 = this.c;
                if (interfaceC2513z53 != null) {
                    String str3 = AbstractC2466w6.a;
                    ((A5) interfaceC2513z53).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public void safedk_v6_customExpand_4bac303d25786b9c3606f2b63fed8d7b(String p0, String p1, int p2, float p3, boolean p4, boolean p5) {
        R6 r6;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "customExpand called");
        }
        boolean p42 = this.a.K0;
        if (p42) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String p12 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(p12, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(p12, "customExpand called on unloaded ad");
                return;
            }
            return;
        }
        if (this.b != 1) {
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String p13 = AbstractC2466w6.a;
                StringBuilder sbA = H6.a(p13, "access$getTAG$p(...)", "customExpand called in incorrect Ad type: ");
                sbA.append(this.b);
                ((A5) interfaceC2513z53).b(p13, sbA.toString());
                return;
            }
            return;
        }
        if (p1 != null) {
            int length = p1.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) p1.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (p1.subSequence(i, length + 1).toString().length() != 0) {
                if (p2 < 0 || p2 >= Z3.values().length) {
                    this.a.a(p0, "Invalid inputType", "customExpand");
                    return;
                }
                if (p3 < 0.0f || p3 > 1.0f) {
                    this.a.a(p0, "Invalid screenPercentage", "customExpand");
                    return;
                }
                S6 s6 = this.a.getLandingPageHandler().f;
                if (s6 != null) {
                    String strA = J6.a(p1);
                    M6 landingPageHandler = this.a.getLandingPageHandler();
                    int i2 = landingPageHandler.h + 1;
                    landingPageHandler.h = i2;
                    r6 = new R6(s6, strA, i2, 8);
                } else {
                    r6 = null;
                }
                R6 r62 = r6;
                if (r62 != null) {
                    r62.g = "IN_CUSTOM";
                }
                M6 landingPageHandler2 = this.a.getLandingPageHandler();
                F6 funnelState = F6.d;
                landingPageHandler2.getClass();
                Intrinsics.checkNotNullParameter(funnelState, "funnelState");
                J6.a(funnelState, r62, (Integer) 8008, (Function2) new L6(landingPageHandler2));
                a(p0, p1, p2, p3, p5, r62);
                return;
            }
        }
        this.a.a(p0, "Invalid " + p2, "customExpand");
    }

    @JavascriptInterface
    public void safedk_v6_openEmbedded_70fc6c64c24c5a05cc4e815fc2cbd395(final String p0, final String p1) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "openEmbedded called");
        }
        if (!this.a.a()) {
            this.a.a("openEmbedded");
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (!gestureDetectorOnGestureListenerC2185ec.K0) {
            gestureDetectorOnGestureListenerC2185ec.l();
            Md.a(new Runnable() { // from class: i丨l.ll丨1IL1丨
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.c(this.f16448ill, p0, p1);
                }
            });
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String p12 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(p12, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(p12, "openEmbedded called on unloaded ad");
        }
    }

    @JavascriptInterface
    public void safedk_v6_openExternal_cb25db6c1d7ada22dcd8f3e54d2bd34d(String p0, String url, String p2) {
        R6 r6;
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "open External");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String p1 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(p1, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(p1, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (!gestureDetectorOnGestureListenerC2185ec.a()) {
            this.a.a("openExternal");
            return;
        }
        this.a.l();
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z53).a(str2, I6.a(str2, "access$getTAG$p(...)", "openExternal called with url: ", url));
        }
        S6 s6 = this.a.getLandingPageHandler().f;
        if (s6 != null) {
            String strA = J6.a(url);
            M6 landingPageHandler = this.a.getLandingPageHandler();
            int i = landingPageHandler.h + 1;
            landingPageHandler.h = i;
            r6 = new R6(s6, strA, i, 8);
        } else {
            r6 = null;
        }
        if (r6 != null) {
            r6.g = "EX_NATIVE";
        }
        M6 landingPageHandler2 = this.a.getLandingPageHandler();
        F6 funnelState = F6.d;
        landingPageHandler2.getClass();
        Intrinsics.checkNotNullParameter(funnelState, "funnelState");
        J6.a(funnelState, r6, (Integer) null, new L6(landingPageHandler2));
        M6 landingPageHandler3 = this.a.getLandingPageHandler();
        landingPageHandler3.getClass();
        Intrinsics.checkNotNullParameter("openExternal", com.safedk.android.analytics.brandsafety.m.O);
        if (url != null) {
            landingPageHandler3.e(p0, url, p2, r6);
            return;
        }
        if (p2 != null) {
            landingPageHandler3.e(p0, p2, null, r6);
            return;
        }
        F6 funnelState2 = F6.e;
        Intrinsics.checkNotNullParameter(funnelState2, "funnelState");
        J6.a(funnelState2, r6, (Integer) 2, (Function2) new L6(landingPageHandler3));
        Ub ub = landingPageHandler3.d;
        if (ub != null) {
            Intrinsics.checkNotNullParameter("Empty url and fallback url", "message");
            ub.a.a(p0, "Empty url and fallback url", "openExternal");
        }
        InterfaceC2513z5 interfaceC2513z54 = landingPageHandler3.g;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z54).b("M6", "Empty deeplink and fallback urls");
        }
    }

    @JavascriptInterface
    public void safedk_v6_openWithoutTracker_31682e58bf030e996719125206c4a540(final String p0, final String p1) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "openWithoutTracker called");
        }
        if (!this.a.a()) {
            this.a.a("openWithoutTracker");
            return;
        }
        if (!this.a.K0) {
            Md.a(new Runnable() { // from class: i丨l.iLiIi
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.d(this.f16322ill, p0, p1);
                }
            });
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String p12 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(p12, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(p12, "openWithoutTracker called on unloaded ad");
        }
    }

    @JavascriptInterface
    public void safedk_v6_open_3385d6366de2c1ef490b773732d8515b(final String p0, final String p1) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "open called");
        }
        if (!this.a.a()) {
            this.a.a("open");
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (!gestureDetectorOnGestureListenerC2185ec.K0) {
            gestureDetectorOnGestureListenerC2185ec.l();
            Md.a(new Runnable() { // from class: i丨l.l丨l
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.b(this.f16453ill, p0, p1);
                }
            });
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String p12 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(p12, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(p12, "open called on unloaded ad");
        }
    }

    @JavascriptInterface
    public final void saveBlob(@Nullable String str, @Nullable String str2) {
        InterfaceC2124b2 interfaceC2124b2;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "saveBlob is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z53 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).a(TAG, "saveBlob");
        }
        if (str2 == null || (interfaceC2124b2 = gestureDetectorOnGestureListenerC2185ec.f0) == null) {
            return;
        }
        ((S0) interfaceC2124b2).a(str2, gestureDetectorOnGestureListenerC2185ec.getImpressionId());
    }

    @JavascriptInterface
    public final void saveContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            try {
                this.a.b(str, str2, str3);
                return;
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "saveContent");
                InterfaceC2513z5 interfaceC2513z5 = this.c;
                if (interfaceC2513z5 != null) {
                    String str4 = AbstractC2466w6.a;
                    ((A5) interfaceC2513z5).b(str4, rf.a(e, H6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling saveContent() request from creative; ")));
                    return;
                }
                return;
            }
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str5 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).a(str5, "saveContent called with invalid parameters");
        }
        JSONObject jSONObject = new JSONObject();
        if (str3 == null) {
            str3 = "";
        }
        try {
            jSONObject.put("url", str3);
            jSONObject.put("reason", 8);
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, "\"", "\\\"", false, 4, (Object) null);
        StringBuilder sb = new StringBuilder("sendSaveContentResult(\"saveContent_");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\", 'failed', \"");
        sb.append(strReplace$default);
        sb.append("\");");
        this.a.a(str, sb.toString());
    }

    @JavascriptInterface
    public final void sendMessage(@Nullable String str, @Nullable final String str2, @Nullable final String str3) throws JSONException {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str4 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str4, I6.a(str4, "access$getTAG$p(...)", "sendMessage called with message: ", str3));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null && gestureDetectorOnGestureListenerC2185ecA.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str5 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str5, "sendMessage called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC2185ec.a("sendMessage", jSONObjectA);
            return;
        }
        if (str2 == null || StringsKt.isBlank(str2)) {
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy2 = AbstractC2361pc.a;
            JSONObject jSONObjectA2 = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", 302);
            gestureDetectorOnGestureListenerC2185ec2.a("sendMessage", jSONObjectA2);
            return;
        }
        if (str3 == null || StringsKt.isBlank(str3)) {
            this.a.a("sendMessage", AbstractC2361pc.a(str2, 301));
            return;
        }
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        Runnable runnable = new Runnable() { // from class: i丨l.Ii11丨I1丨
            @Override // java.lang.Runnable
            public final void run() {
                C2450v6.f(this.f16161ill, str2, str3);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @JavascriptInterface
    public final void setAdContext(@Nullable String str, @NotNull String podAdContext) {
        Intrinsics.checkNotNullParameter(podAdContext, "podAdContext");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "setAdContext is called ", podAdContext));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            InterfaceC2105a0 adPodHandler = gestureDetectorOnGestureListenerC2185ecA.getAdPodHandler();
            if (adPodHandler != null) {
                ((S0) adPodHandler).d(podAdContext);
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
        }
    }

    @JavascriptInterface
    public final void setCloseEndCardTracker(@Nullable String str, @Nullable String str2) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "setCloseEndCardTracker is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            gestureDetectorOnGestureListenerC2185ec.setCloseEndCardTracker(str2);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getDownloadStatus");
            InterfaceC2513z5 interfaceC2513z53 = this.c;
            if (interfaceC2513z53 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z53).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDownloadStatus() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void setOrientationProperties(@Nullable String str, @NotNull final String orientationPropertiesString) {
        Intrinsics.checkNotNullParameter(orientationPropertiesString, "orientationPropertiesString");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "setOrientationProperties called: ", orientationPropertiesString));
        }
        ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
        Runnable runnable = new Runnable() { // from class: i丨l.ll11IIi
            @Override // java.lang.Runnable
            public final void run() {
                C2450v6.b(this.f16435ill, orientationPropertiesString);
            }
        };
        executorC2340o7.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executorC2340o7.a.post(runnable);
    }

    @JavascriptInterface
    public final void showAd(@Nullable String str, int i) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, X8.a(str2, "access$getTAG$p(...)", "showAd is called with index ", i));
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z53 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).a(TAG, "showPodAdAtIndex " + gestureDetectorOnGestureListenerC2185ecA + ' ' + i);
        }
        if (gestureDetectorOnGestureListenerC2185ecA.F == EnumC2171df.c && gestureDetectorOnGestureListenerC2185ecA.j0 != null && !gestureDetectorOnGestureListenerC2185ecA.J.get()) {
            InterfaceC2105a0 interfaceC2105a0 = gestureDetectorOnGestureListenerC2185ecA.j0;
            if (interfaceC2105a0 != null) {
                interfaceC2105a0.a(i, gestureDetectorOnGestureListenerC2185ecA, gestureDetectorOnGestureListenerC2185ecA.getFullScreenActivity());
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z54 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z54 != null) {
            String TAG2 = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            ((A5) interfaceC2513z54).b(TAG2, "Cannot show index pod ad as the current ad is not viewable");
        }
        gestureDetectorOnGestureListenerC2185ecA.b(false);
    }

    @JavascriptInterface
    public final void showAlert(@Nullable String str, @NotNull String alert) {
        Intrinsics.checkNotNullParameter(alert, "alert");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "showAlert: ", alert));
        }
    }

    @JavascriptInterface
    public final void showEndCard(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "showEndCard is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
        if (interfaceC2513z53 != null) {
            String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ((A5) interfaceC2513z53).a(TAG, "showEndCardFromInterActive");
        }
        InterfaceC2475x referenceContainer = gestureDetectorOnGestureListenerC2185ec.getReferenceContainer();
        if (referenceContainer instanceof T7) {
            ((T7) referenceContainer).o();
        }
    }

    @JavascriptInterface
    public final void showWebView(@Nullable String str, @Nullable final String str2) throws JSONException {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "showEndCard called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null && gestureDetectorOnGestureListenerC2185ecA.K0) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str4 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str4, "showWebView called on unloaded ad");
            }
            GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
            if (str2 == null) {
                str2 = "";
            }
            Lazy lazy = AbstractC2361pc.a;
            JSONObject jSONObjectA = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", 108);
            gestureDetectorOnGestureListenerC2185ec.a("showWebView", jSONObjectA);
            return;
        }
        if (str2 != null && str2.length() != 0) {
            ExecutorC2340o7 executorC2340o7 = (ExecutorC2340o7) AbstractC2512z4.d.getValue();
            Runnable runnable = new Runnable() { // from class: i丨l.丨L1I
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.c(this.f16486ill, str2);
                }
            };
            executorC2340o7.getClass();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            executorC2340o7.a.post(runnable);
            return;
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec2 = this.a;
        if (str2 == null) {
            str2 = "";
        }
        Lazy lazy2 = AbstractC2361pc.a;
        JSONObject jSONObjectA2 = AbstractC2118ad.a(str2, "targetViewId", "id", str2);
        jSONObjectA2.put("errorCode", 302);
        gestureDetectorOnGestureListenerC2185ec2.a("showWebView", jSONObjectA2);
    }

    @JavascriptInterface
    public final void storePicture(@Nullable String str, @Nullable String str2) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str3, "storePicture is deprecated and no-op. ");
        }
    }

    @JavascriptInterface
    public final void submitAdReport(@Nullable String str, @NotNull String adQualityUrl, @NotNull String enableUserAdReportScreenshot, @NotNull String templateInfo) {
        Intrinsics.checkNotNullParameter(adQualityUrl, "adQualityUrl");
        Intrinsics.checkNotNullParameter(enableUserAdReportScreenshot, "enableUserAdReportScreenshot");
        Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "submitAdReport called");
        }
        this.a.a(adQualityUrl, templateInfo, Intrinsics.areEqual(enableUserAdReportScreenshot, "1"));
    }

    @JavascriptInterface
    @NotNull
    public final String supports(@Nullable String str, @NotNull String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str2, I6.a(str2, "access$getTAG$p(...)", "Checking support for: ", feature));
        }
        String strValueOf = String.valueOf(this.a.f(feature));
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).c(str3, "Message:" + feature + " support: " + strValueOf);
        }
        return strValueOf;
    }

    @JavascriptInterface
    public final long timeSinceShow(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "timeSinceShow is called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of ad render view!");
            }
            return 0L;
        }
        InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ecA.i;
        if (interfaceC2513z53 != null) {
            String str4 = GestureDetectorOnGestureListenerC2185ec.a1;
            ((A5) interfaceC2513z53).c(str4, Ob.a(gestureDetectorOnGestureListenerC2185ecA, str4, "TAG", "timeSincePodShow "));
        }
        InterfaceC2105a0 interfaceC2105a0 = gestureDetectorOnGestureListenerC2185ecA.j0;
        if (interfaceC2105a0 != null) {
            return ((S0) interfaceC2105a0).A0();
        }
        return 0L;
    }

    @JavascriptInterface
    public final void unload(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "unload called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            gestureDetectorOnGestureListenerC2185ecA = this.a;
        }
        try {
            gestureDetectorOnGestureListenerC2185ecA.q();
        } catch (Exception e) {
            gestureDetectorOnGestureListenerC2185ecA.a(str, "Unexpected error", "unload");
            AbstractC2228h7.a((byte) 1, "InMobi", "Failed to unload ad; SDK encountered an unexpected error");
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z52).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered an expected error in handling the unload() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "unregisterBackButtonPressedEventListener called");
        }
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = this.a;
        if (gestureDetectorOnGestureListenerC2185ec == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            InterfaceC2513z5 interfaceC2513z53 = gestureDetectorOnGestureListenerC2185ec.i;
            if (interfaceC2513z53 != null) {
                String TAG = GestureDetectorOnGestureListenerC2185ec.a1;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                ((A5) interfaceC2513z53).a(TAG, "unregisterBackButtonPressedEventListener " + gestureDetectorOnGestureListenerC2185ec);
            }
            gestureDetectorOnGestureListenerC2185ec.I = null;
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str4 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str4, rf.a(e, H6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "unregisterDeviceMuteEventListener called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "Unregister device mute event listener ...");
        }
        try {
            F7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2403s7 c2403s7 = mediaProcessor.d;
                if (c2403s7 != null) {
                    c2403s7.a();
                }
                mediaProcessor.d = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "unregisterDeviceVolumeChangeEventListener called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "Unregister device volume change listener ...");
        }
        try {
            F7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2403s7 c2403s7 = mediaProcessor.e;
                if (c2403s7 != null) {
                    c2403s7.a();
                }
                mediaProcessor.e = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(@Nullable String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "unregisterHeadphonePluggedEventListener called");
        }
        if (this.a == null) {
            InterfaceC2513z5 interfaceC2513z52 = this.c;
            if (interfaceC2513z52 != null) {
                String str3 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        InterfaceC2513z5 interfaceC2513z53 = this.c;
        if (interfaceC2513z53 != null) {
            String str4 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
            ((A5) interfaceC2513z53).a(str4, "Unregister headphone plugged event listener ...");
        }
        try {
            F7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                C2403s7 c2403s7 = mediaProcessor.f;
                if (c2403s7 != null) {
                    c2403s7.a();
                }
                mediaProcessor.f = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
            InterfaceC2513z5 interfaceC2513z54 = this.c;
            if (interfaceC2513z54 != null) {
                String str5 = AbstractC2466w6.a;
                ((A5) interfaceC2513z54).b(str5, rf.a(e, H6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void useCustomClose(@Nullable final String str, final boolean z) {
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str2 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str2, "useCustomClose called:" + z);
        }
        final GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA != null) {
            new Handler(gestureDetectorOnGestureListenerC2185ecA.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.iL丨丨l11I
                @Override // java.lang.Runnable
                public final void run() {
                    C2450v6.b(gestureDetectorOnGestureListenerC2185ecA, z, this, str);
                }
            });
            return;
        }
        this.a.a(str, "Unexpected error", "useCustomClose");
        InterfaceC2513z5 interfaceC2513z52 = this.c;
        if (interfaceC2513z52 != null) {
            String str3 = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            ((A5) interfaceC2513z52).b(str3, "Found a null instance of render view!");
        }
    }

    @JavascriptInterface
    public final void zoom(@NotNull String jsCallbackNamespace, final int i) {
        Intrinsics.checkNotNullParameter(jsCallbackNamespace, "jsCallbackNamespace");
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str = AbstractC2466w6.a;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
            ((A5) interfaceC2513z5).a(str, "zoom is called " + jsCallbackNamespace + ' ' + i);
        }
        Md.a(new Runnable() { // from class: i丨l.l丨Ili1lL
            @Override // java.lang.Runnable
            public final void run() {
                C2450v6.a(this.f16450ill, i);
            }
        });
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientationProperties(@Nullable String str) {
        GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ecA = a();
        if (gestureDetectorOnGestureListenerC2185ecA == null) {
            gestureDetectorOnGestureListenerC2185ecA = this.a;
        }
        String str2 = gestureDetectorOnGestureListenerC2185ecA.getOrientationProperties().d;
        InterfaceC2513z5 interfaceC2513z5 = this.c;
        if (interfaceC2513z5 != null) {
            String str3 = AbstractC2466w6.a;
            ((A5) interfaceC2513z5).a(str3, I6.a(str3, "access$getTAG$p(...)", "getOrientationProperties called: ", str2));
        }
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public static final void b(C2450v6 this$0, String json) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(json, "$orientationPropertiesString");
        C2390ra op = this$0.a.getOrientationProperties();
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(op, "op");
        C2390ra c2390ra = new C2390ra();
        c2390ra.d = json;
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("forceOrientation", op.b);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
            c2390ra.b = strOptString;
            c2390ra.a = jSONObject.optBoolean("allowOrientationChange", op.a);
            String strOptString2 = jSONObject.optString("direction", op.c);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            Intrinsics.checkNotNullParameter(strOptString2, "<set-?>");
            c2390ra.c = strOptString2;
            if (!Intrinsics.areEqual(c2390ra.b, TJAdUnitConstants.String.PORTRAIT) && !Intrinsics.areEqual(c2390ra.b, TJAdUnitConstants.String.LANDSCAPE)) {
                Intrinsics.checkNotNullParameter("none", "<set-?>");
                c2390ra.b = "none";
            }
            if (!Intrinsics.areEqual(c2390ra.c, "left") && !Intrinsics.areEqual(c2390ra.c, "right")) {
                Intrinsics.checkNotNullParameter("right", "<set-?>");
                c2390ra.c = "right";
            }
        } catch (JSONException unused) {
            c2390ra = null;
        }
        if (c2390ra != null) {
            this$0.a.getWebViewFactory().a(new C2434u6(this$0, c2390ra));
        }
    }

    public final void a(final String str, final String str2, final int i, final float f, final boolean z, final R6 r6) {
        if (r6 != null) {
            r6.g = "IN_CUSTOM";
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new Runnable() { // from class: i丨l.丨1LiLi
            @Override // java.lang.Runnable
            public final void run() {
                C2450v6.a(this.f16468ill, r6, str2, i, str, f, z);
            }
        });
    }

    public static final void a(C2450v6 this$0, R6 r6, String expandInput, int i, String str, float f, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(expandInput, "$expandInput");
        try {
            if (this$0.a.getEmbeddedBrowserJsCallbacks() == null) {
                InterfaceC2513z5 interfaceC2513z5 = this$0.c;
                if (interfaceC2513z5 != null) {
                    String str4 = AbstractC2466w6.a;
                    Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p(...)");
                    ((A5) interfaceC2513z5).b(str4, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");
                }
                M6 landingPageHandler = this$0.a.getLandingPageHandler();
                F6 funnelState = F6.e;
                landingPageHandler.getClass();
                Intrinsics.checkNotNullParameter(funnelState, "funnelState");
                J6.a(funnelState, r6, (Integer) 8002, (Function2) new L6(landingPageHandler));
                return;
            }
            InterfaceC2513z5 interfaceC2513z52 = this$0.c;
            if (interfaceC2513z52 != null) {
                String str5 = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$p(...)");
                ((A5) interfaceC2513z52).a(str5, "Custom expand called. Url: " + expandInput);
            }
            Z3 z3 = Z3.values()[i];
            try {
                if (z3 == Z3.a) {
                    try {
                        int iA = this$0.a.getLandingPageHandler().a("customExpand", str, expandInput, r6, null);
                        InterfaceC2513z5 interfaceC2513z53 = this$0.c;
                        if (interfaceC2513z53 != null) {
                            String str6 = AbstractC2466w6.a;
                            Intrinsics.checkNotNullExpressionValue(str6, "access$getTAG$p(...)");
                            ((A5) interfaceC2513z53).a(str6, "processCustomExpandRequest: " + iA);
                        }
                        if (iA == 3) {
                            InterfaceC2109a4 embeddedBrowserJsCallbacks = this$0.a.getEmbeddedBrowserJsCallbacks();
                            if (embeddedBrowserJsCallbacks != null) {
                                str3 = expandInput;
                                ((C2226h5) embeddedBrowserJsCallbacks).a(str3, z3, f, z, this$0.a.getViewTouchTimestamp(), r6);
                            } else {
                                str3 = expandInput;
                            }
                            M6 landingPageHandler2 = this$0.a.getLandingPageHandler();
                            F6 funnelState2 = F6.f;
                            landingPageHandler2.getClass();
                            Intrinsics.checkNotNullParameter(funnelState2, "funnelState");
                            J6.a(funnelState2, r6, (Integer) null, new L6(landingPageHandler2));
                            Ub ub = this$0.a.getLandingPageHandler().d;
                            if (ub != null) {
                                GestureDetectorOnGestureListenerC2185ec.a(ub.a, "customExpand", str, str3);
                                return;
                            }
                            return;
                        }
                        InterfaceC2109a4 embeddedBrowserJsCallbacks2 = this$0.a.getEmbeddedBrowserJsCallbacks();
                        if (embeddedBrowserJsCallbacks2 != null) {
                            C2258j5.a(((C2226h5) embeddedBrowserJsCallbacks2).a);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        str2 = str;
                        this$0.a.a(str2, "Unexpected error", "customExpand");
                        M6 landingPageHandler3 = this$0.a.getLandingPageHandler();
                        F6 funnelState3 = F6.e;
                        landingPageHandler3.getClass();
                        Intrinsics.checkNotNullParameter(funnelState3, "funnelState");
                        J6.a(funnelState3, r6, (Integer) 9, (Function2) new L6(landingPageHandler3));
                        AbstractC2228h7.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
                        InterfaceC2513z5 interfaceC2513z54 = this$0.c;
                        if (interfaceC2513z54 != null) {
                            String str7 = AbstractC2466w6.a;
                            ((A5) interfaceC2513z54).b(str7, rf.a(e, H6.a(str7, "access$getTAG$p(...)", "SDK encountered unexpected error in handling customExpand() request; ")));
                            return;
                        }
                        return;
                    }
                }
                InterfaceC2109a4 embeddedBrowserJsCallbacks3 = this$0.a.getEmbeddedBrowserJsCallbacks();
                if (embeddedBrowserJsCallbacks3 != null) {
                    ((C2226h5) embeddedBrowserJsCallbacks3).a(expandInput, z3, f, z, this$0.a.getViewTouchTimestamp(), r6);
                }
                M6 landingPageHandler4 = this$0.a.getLandingPageHandler();
                F6 funnelState4 = F6.f;
                landingPageHandler4.getClass();
                Intrinsics.checkNotNullParameter(funnelState4, "funnelState");
                J6.a(funnelState4, r6, (Integer) null, new L6(landingPageHandler4));
                Ub ub2 = this$0.a.getLandingPageHandler().d;
                if (ub2 != null) {
                    GestureDetectorOnGestureListenerC2185ec.a(ub2.a, "customExpand", str, expandInput);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            str2 = str;
        }
    }

    public static final void c(C2450v6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.s();
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str, rf.a(e, H6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting default position; ")));
            }
        }
    }

    public static final void c(C2450v6 this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.getSiblingWebviewManager().b(this$0.a.getRoute().b, str);
        } catch (Exception e) {
            this$0.a.a("showWebView", AbstractC2361pc.a(str, 309));
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling showEndCard() request from creative; ")));
            }
        }
    }

    public static final void b(GestureDetectorOnGestureListenerC2185ec adRenderView, boolean z, C2450v6 this$0, String str) {
        Intrinsics.checkNotNullParameter(adRenderView, "$adRenderView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            adRenderView.e(z);
        } catch (Exception e) {
            this$0.a.a(str, "Unexpected error", "useCustomClose");
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered internal error in handling useCustomClose() request from creative; ")));
            }
        }
    }

    public static final void a(C2450v6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.a.getEmbeddedBrowserJsCallbacks() == null) {
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str = AbstractC2466w6.a;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                ((A5) interfaceC2513z5).b(str, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
                return;
            }
            return;
        }
        InterfaceC2109a4 embeddedBrowserJsCallbacks = this$0.a.getEmbeddedBrowserJsCallbacks();
        if (embeddedBrowserJsCallbacks != null) {
            C2258j5.a(((C2226h5) embeddedBrowserJsCallbacks).a);
        }
    }

    public static final void a(GestureDetectorOnGestureListenerC2185ec it, C2450v6 this$0, String str) {
        Intrinsics.checkNotNullParameter(it, "$it");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            it.i();
        } catch (Exception e) {
            this$0.a.a(str, "Unexpected error", "close");
            AbstractC2228h7.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered an expected error in handling the close() request from creative; ")));
            }
        }
    }

    public static final void a(GestureDetectorOnGestureListenerC2185ec adRenderView, boolean z, C2450v6 this$0, String str) {
        Intrinsics.checkNotNullParameter(adRenderView, "$adRenderView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            adRenderView.d(z);
        } catch (Exception e) {
            this$0.a.a(str, "Unexpected error", "disableCloseRegion");
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling disableCloseRegion() request from creative; ")));
            }
        }
    }

    public static final void a(C2450v6 this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a.setInitialScale(i);
    }

    public static final void a(C2450v6 this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.getSiblingWebviewManager().a(this$0.a.getRoute().b, str, str2);
        } catch (Exception e) {
            this$0.a.a("loadWebView", AbstractC2361pc.a(str, 308));
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str3 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str3, rf.a(e, H6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling loadWebView() request from creative; ")));
            }
        }
    }

    public static final void a(C2450v6 this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.a.getSiblingWebviewManager().a(this$0.a.getRoute().b, str);
        } catch (Exception e) {
            this$0.a.a("destroyWebView", AbstractC2361pc.a(str, 311));
            InterfaceC2513z5 interfaceC2513z5 = this$0.c;
            if (interfaceC2513z5 != null) {
                String str2 = AbstractC2466w6.a;
                ((A5) interfaceC2513z5).b(str2, rf.a(e, H6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling destroyWebView() request from creative; ")));
            }
        }
    }
}
