package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import android.webkit.URLUtil;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class M6 {
    public static final /* synthetic */ int i = 0;
    public final Context a;
    public final N6 b;
    public final InterfaceC2175e2 c;
    public final Ub d;
    public final X1 e;
    public final S6 f;
    public final InterfaceC2513z5 g;
    public int h;

    /* JADX WARN: Removed duplicated region for block: B:115:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f4  */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r14v4, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.inmobi.media.K6 a(com.inmobi.media.M6 r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.inmobi.media.R6 r20, boolean r21, int r22) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.M6.a(com.inmobi.media.M6, java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.R6, boolean, int):com.inmobi.media.K6");
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    public final K6 b(String str, String str2, String str3, R6 r6) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z5).c("M6", "In processInMobiNativeBrowserScheme");
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("url");
        if (queryParameter == null || queryParameter.length() == 0) {
            Ub ub = this.d;
            if (ub != null) {
                Intrinsics.checkNotNullParameter("Invalid URL", "message");
                ub.a.a(str2, "Invalid URL", str);
            }
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z52).c("M6", "InMobiNativeBrowserScheme url is Empty or null");
            }
            F6 f6 = F6.e;
            J6.a(f6, r6, (Integer) 8001, (Function2) G6.a(f6, "funnelState", this));
            return new K6(3, 8001);
        }
        if (r6 != null) {
            r6.g = "EX_NATIVE";
        }
        if (C3.a(str3, this.a, this.e, this.g)) {
            F6 f62 = F6.f;
            J6.a(f62, r6, (Integer) null, G6.a(f62, "funnelState", this));
            c(str, str2, str3);
            InterfaceC2513z5 interfaceC2513z53 = this.g;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z53).c("M6", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new K6(1);
        }
        int iA = C3.a(this.a, queryParameter, this.e, str, this.g);
        if (iA == 0 || iA == 1) {
            F6 f63 = F6.f;
            J6.a(f63, r6, (Integer) null, G6.a(f63, "funnelState", this));
            c(str, str2, str3);
            InterfaceC2513z5 interfaceC2513z54 = this.g;
            if (interfaceC2513z54 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z54).c("M6", "InmobiNativeBrowser scheme url handled successfully");
            }
            return new K6(1);
        }
        Ub ub2 = this.d;
        if (ub2 != null) {
            Intrinsics.checkNotNullParameter("Invalid URL", "message");
            ub2.a.a(str2, "Invalid URL", str);
        }
        InterfaceC2513z5 interfaceC2513z55 = this.g;
        if (interfaceC2513z55 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z55).c("M6", "InmobiNativeBrowser scheme url handling failed");
        }
        F6 f64 = F6.g;
        J6.a(f64, r6, Integer.valueOf(iA), G6.a(f64, "funnelState", this));
        return new K6(2, Integer.valueOf(iA));
    }

    public final int c(String str, String str2, String str3, R6 r6) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z5).a("M6", "In processInternalNativeRequest");
        }
        try {
            return d(str, str2, str3, r6);
        } catch (Exception e) {
            Ub ub = this.d;
            if (ub != null) {
                Intrinsics.checkNotNullParameter("Unexpected error", "message");
                ub.a.a(str2, "Unexpected error", "open");
            }
            AbstractC2228h7.a((byte) 1, "InMobi", "Failed to open URL SDK encountered unexpected error");
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 == null) {
                return 9;
            }
            ((A5) interfaceC2513z52).b("M6", rf.a(e, H6.a("M6", "TAG", "SDK encountered unexpected error in handling open() request from creative ")));
            return 9;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public M6(Context context, N6 landingPageState, InterfaceC2175e2 interfaceC2175e2, Ub ub, InterfaceC2503yb redirectionValidator, S6 s6, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingPageState, "landingPageState");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        this.a = context;
        this.b = landingPageState;
        this.c = interfaceC2175e2;
        this.d = ub;
        this.e = (X1) redirectionValidator;
        this.f = s6;
        this.g = interfaceC2513z5;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    public final int d(String api, String str, String str2, R6 r6) {
        Intrinsics.checkNotNullParameter(api, "api");
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("M6", I6.a("M6", "TAG", "processOpenCCTRequest - url - ", str2));
        }
        if (r6 != null) {
            r6.g = "IN_NATIVE";
        }
        if (str2 == null || (StringsKt.startsWith$default(str2, "http", false, 2, (Object) null) && !URLUtil.isValidUrl(str2))) {
            InterfaceC2513z5 interfaceC2513z52 = this.g;
            if (interfaceC2513z52 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z52).c("M6", api + " called with invalid url (" + str2 + ')');
            }
            Ub ub = this.d;
            if (ub != null) {
                Intrinsics.checkNotNullParameter("Invalid URL", "message");
                ub.a.a(str, "Invalid URL", api);
            }
            F6 f6 = F6.e;
            J6.a(f6, r6, (Integer) 3, (Function2) G6.a(f6, "funnelState", this));
            return 3;
        }
        String strA = AbstractC2479x3.a(this.a);
        try {
            try {
                boolean z = this.b.c;
                if (strA != null && z) {
                    new C2271k2(str2, null, this.a, this.c, this.e, r6, api).a();
                    InterfaceC2513z5 interfaceC2513z53 = this.g;
                    if (interfaceC2513z53 != null) {
                        Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                        ((A5) interfaceC2513z53).c("M6", "Default and Internal Native handled successfully");
                    }
                    return 0;
                }
                InterfaceC2513z5 interfaceC2513z54 = this.g;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                    ((A5) interfaceC2513z54).a("M6", "ChromeCustomTab fallback to Embedded");
                }
                if (r6 != null) {
                    r6.g = "IN_CUSTOM";
                }
                return a(str2, api, r6);
            } catch (Exception unused) {
                int iA = AbstractC2510z2.a(this.a, str2, (InterfaceC2503yb) this.e, api);
                if (iA != 0 && iA != 1) {
                    return iA;
                }
                c(api, str, str2);
                if (r6 != null) {
                    r6.g = "EX_NATIVE";
                }
                F6 funnelState = F6.f;
                Intrinsics.checkNotNullParameter(funnelState, "funnelState");
                J6.a(funnelState, r6, (Integer) null, new L6(this));
                return iA;
            }
        } catch (Exception e) {
            InterfaceC2513z5 interfaceC2513z55 = this.g;
            if (interfaceC2513z55 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z55).a("M6", "Exception occurred while opening External ", e);
            }
            return 9;
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    public final void e(String str, String str2, String str3, R6 r6) {
        String str4;
        String str5;
        String str6;
        R6 r62;
        M6 m6;
        String str7;
        String str8;
        String str9;
        R6 r63;
        M6 m62;
        try {
            try {
            } catch (ActivityNotFoundException e) {
                e = e;
                str7 = str;
                str8 = str2;
                str9 = str3;
                r63 = r6;
                m62 = this;
            } catch (URISyntaxException e2) {
                e = e2;
                str4 = str;
                str5 = str2;
                str6 = str3;
                r62 = r6;
                m6 = this;
            }
            try {
                AbstractC2510z2.a(this.a, str2, (InterfaceC2503yb) this.e, "openExternal");
                F6 f6 = F6.f;
                J6.a(f6, r6, (Integer) null, G6.a(f6, "funnelState", this));
                c("openExternal", str, str2);
            } catch (ActivityNotFoundException e3) {
                e = e3;
                m62 = this;
                str7 = str;
                str8 = str2;
                str9 = str3;
                r63 = r6;
                a(m62, str7, str8, str9, r63, e);
            } catch (URISyntaxException e4) {
                e = e4;
                m6 = this;
                str4 = str;
                str5 = str2;
                str6 = str3;
                r62 = r6;
                a(m6, str4, str5, str6, r62, e);
            }
        } catch (NullPointerException e5) {
            a(this, str, str2, str3, r6, e5);
        } catch (Exception e6) {
            F6 f62 = F6.g;
            J6.a(f62, r6, (Integer) 9, (Function2) G6.a(f62, "funnelState", this));
            Ub ub = this.d;
            if (ub != null) {
                Intrinsics.checkNotNullParameter("Unexpected error", "message");
                ub.a.a(str, "Unexpected error", "openExternal");
            }
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            AbstractC2228h7.a((byte) 1, "M6", "Could not open URL SDK encountered an unexpected error");
            InterfaceC2513z5 interfaceC2513z5 = this.g;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("M6", rf.a(e6, H6.a("M6", "TAG", "SDK encountered unexpected error in handling openExternal() request from creative ")));
            }
        }
    }

    public final void c(String str, String str2, String str3) {
        Ub ub = this.d;
        if (ub != null) {
            ub.a.getListener().a();
        }
        Ub ub2 = this.d;
        if (ub2 != null) {
            GestureDetectorOnGestureListenerC2185ec.a(ub2.a, str, str2, str3);
        }
    }

    public final void b(String str, String str2, String str3) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z5).c("M6", str + " called with invalid url (" + str3 + ')');
        }
        Ub ub = this.d;
        if (ub != null) {
            Intrinsics.checkNotNullParameter("Invalid URL", "message");
            ub.a.a(str2, "Invalid URL", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014e  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.inmobi.media.k2] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.String r21, java.lang.String r22, java.lang.String r23, com.inmobi.media.R6 r24, com.inmobi.media.C2239i2 r25) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.M6.a(java.lang.String, java.lang.String, java.lang.String, com.inmobi.media.R6, com.inmobi.media.i2):int");
    }

    public final K6 a(String str, String str2, String str3, R6 r6) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z5).a("M6", "In processInMobiDeepLinkScheme");
        }
        Uri uri = Uri.parse(str3);
        int iA = a(str, uri.getQueryParameter("primaryUrl"), uri.getQueryParameter("primaryTrackingUrl"));
        if (iA != 0 && iA != 1) {
            int iA2 = a(str, uri.getQueryParameter("fallbackUrl"), uri.getQueryParameter("fallbackTrackingUrl"));
            if (r6 != null) {
                r6.g = "EX_NATIVE";
            }
            if (iA2 != 0 && iA2 != 1) {
                Ub ub = this.d;
                if (ub != null) {
                    Intrinsics.checkNotNullParameter("Invalid URL", "message");
                    ub.a.a(str2, "Invalid URL", str);
                }
                InterfaceC2513z5 interfaceC2513z52 = this.g;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                    ((A5) interfaceC2513z52).c("M6", "InMobiDeepLinkScheme Fallback Url handling failed");
                }
                F6 f6 = F6.g;
                J6.a(f6, r6, Integer.valueOf(iA2), G6.a(f6, "funnelState", this));
                return new K6(2, Integer.valueOf(iA2));
            }
            InterfaceC2513z5 interfaceC2513z53 = this.g;
            if (interfaceC2513z53 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z53).c("M6", "InMobiDeepLinkScheme Fallback Url handled successfully");
            }
            F6 f62 = F6.f;
            J6.a(f62, r6, (Integer) null, G6.a(f62, "funnelState", this));
            c(str, str2, str3);
            return new K6(1);
        }
        InterfaceC2513z5 interfaceC2513z54 = this.g;
        if (interfaceC2513z54 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z54).c("M6", "InMobiDeepLinkScheme Primary Url handled successfully");
        }
        if (r6 != null) {
            r6.g = "EX_NATIVE";
        }
        F6 f63 = F6.f;
        J6.a(f63, r6, (Integer) null, G6.a(f63, "funnelState", this));
        c(str, str2, str3);
        return new K6(1);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    public final int a(String str, String str2, String str3) {
        InterfaceC2513z5 interfaceC2513z5 = this.g;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("M6", "TAG");
            ((A5) interfaceC2513z5).c("M6", "inMobiDeepLinkSchemeUrlHandled - url - " + str2 + " trackingUrl " + str3);
        }
        if (str2 != null && str2.length() != 0) {
            if (C3.a(str2, this.a, this.e, this.g)) {
                if (B2.a(str3)) {
                    C2478x2 c2478x2 = C2478x2.a;
                    Intrinsics.checkNotNull(str3);
                    c2478x2.a(str3, true, this.g);
                } else {
                    InterfaceC2513z5 interfaceC2513z52 = this.g;
                    if (interfaceC2513z52 != null) {
                        Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                        ((A5) interfaceC2513z52).b("M6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                    }
                }
                InterfaceC2513z5 interfaceC2513z53 = this.g;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                    ((A5) interfaceC2513z53).c("M6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
                }
                return 0;
            }
            int iA = C3.a(this.a, str2, this.e, str, this.g);
            if (iA != 0 && iA != 1) {
                InterfaceC2513z5 interfaceC2513z54 = this.g;
                if (interfaceC2513z54 != null) {
                    Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                    ((A5) interfaceC2513z54).c("M6", "InMobiDeepLinkScheme scheme applink/http url handling failed");
                }
                return iA;
            }
            if (B2.a(str3)) {
                C2478x2 c2478x22 = C2478x2.a;
                Intrinsics.checkNotNull(str3);
                c2478x22.a(str3, true, this.g);
            } else {
                InterfaceC2513z5 interfaceC2513z55 = this.g;
                if (interfaceC2513z55 != null) {
                    Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                    ((A5) interfaceC2513z55).b("M6", "InMobiDeepLinkScheme scheme tracking url handling is invalid ");
                }
            }
            InterfaceC2513z5 interfaceC2513z56 = this.g;
            if (interfaceC2513z56 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z56).c("M6", "InMobiDeepLinkScheme scheme applink/http url handled successfully");
            }
            return 0;
        }
        InterfaceC2513z5 interfaceC2513z57 = this.g;
        if (interfaceC2513z57 == null) {
            return 2;
        }
        Intrinsics.checkNotNullExpressionValue("M6", "TAG");
        ((A5) interfaceC2513z57).b("M6", "InMobiDeepLinkScheme url is Empty or null");
        return 2;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.inmobi.media.X1, com.inmobi.media.yb] */
    public final int a(String url, String api, R6 r6) {
        R6 r62;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(api, "api");
        if (r6 != null) {
            r6.g = "IN_CUSTOM";
        }
        if (url.length() == 0) {
            InterfaceC2513z5 interfaceC2513z5 = this.g;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("M6", "TAG");
                ((A5) interfaceC2513z5).b("M6", "processOpenEmbeddedRequest failed due to empty URL");
            }
            F6 f6 = F6.e;
            J6.a(f6, r6, (Integer) null, G6.a(f6, "funnelState", this));
            return 2;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
        if (AbstractC2510z2.a(uri)) {
            Intent intent = new Intent(this.a, (Class<?>) InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", url);
            intent.putExtra("viewTouchTimestamp", this.e.getViewTouchTimestamp());
            if (r6 != null) {
                S6 landingPageTelemetryMetaData = r6.a;
                String urlType = r6.b;
                int i2 = r6.c;
                long j = r6.d;
                Intrinsics.checkNotNullParameter(landingPageTelemetryMetaData, "landingPageTelemetryMetaData");
                Intrinsics.checkNotNullParameter(urlType, "urlType");
                r62 = new R6(landingPageTelemetryMetaData, urlType, i2, j);
                F6 f62 = F6.d;
                r62.f = 2;
                Unit unit = Unit.INSTANCE;
            } else {
                r62 = null;
            }
            intent.putExtra("lpTelemetryControlInfo", r62);
            InterfaceC2513z5 obj = this.g;
            if (obj != null) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                HashMap map = AbstractC2306m5.a;
                String key = string.toString();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(obj, "obj");
                AbstractC2306m5.a.put(key, new WeakReference(obj));
                intent.putExtra("loggerCacheKey", string.toString());
            }
            Ub ub = this.d;
            if (ub != null) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                intent.putExtra("creativeId", ub.a.getCreativeId());
                intent.putExtra("impressionId", ub.a.getImpressionId());
                intent.putExtra(com.smartdigimkt.f3.b.v, ub.a.getPlacementId());
                SparseArray sparseArray = InMobiAdActivity.k;
                GestureDetectorOnGestureListenerC2185ec gestureDetectorOnGestureListenerC2185ec = ub.a;
                InMobiAdActivity.l = gestureDetectorOnGestureListenerC2185ec;
                Uc.a.a(gestureDetectorOnGestureListenerC2185ec.getContainerContext(), intent);
            }
            F6 f63 = F6.f;
            J6.a(f63, r6, (Integer) null, G6.a(f63, "funnelState", this));
            Ub ub2 = this.d;
            if (ub2 == null) {
                return 1;
            }
            GestureDetectorOnGestureListenerC2185ec.a(ub2.a, null, null, url);
            return 1;
        }
        InterfaceC2513z5 interfaceC2513z52 = this.g;
        if (interfaceC2513z52 == null) {
            return 10;
        }
        Intrinsics.checkNotNullExpressionValue("M6", "TAG");
        ((A5) interfaceC2513z52).b("M6", "Embedded request unable to handle ".concat(url));
        return 10;
    }

    public static final void a(M6 m6, String str, String str2, String str3, R6 r6, Exception exc) {
        InterfaceC2513z5 interfaceC2513z5 = m6.g;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).b("M6", rf.a(exc, H6.a("M6", "TAG", "Error message in processing openExternal: ")));
        }
        Ub ub = m6.d;
        if (ub != null) {
            StringBuilder sb = new StringBuilder("Cannot resolve URI (");
            try {
                String strEncode = URLEncoder.encode(str2, "UTF-8");
                Intrinsics.checkNotNull(strEncode);
                str2 = strEncode;
            } catch (UnsupportedEncodingException unused) {
            }
            sb.append(str2);
            sb.append(')');
            String message = sb.toString();
            Intrinsics.checkNotNullParameter(message, "message");
            ub.a.a(str, message, "openExternal");
        }
        if (str3 != null) {
            m6.e(str, str3, null, r6);
        }
    }
}
