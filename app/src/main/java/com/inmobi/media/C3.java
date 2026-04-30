package com.inmobi.media;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.net.URISyntaxException;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class C3 {
    public static int a(Context context, String url, InterfaceC2503yb redirectionValidator, String api, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        Intrinsics.checkNotNullParameter(api, "api");
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("DeeplinkHandler", "In appLinkOrDeepLinkHandled");
        }
        if (url.length() == 0) {
            if (interfaceC2513z5 == null) {
                return 2;
            }
            ((A5) interfaceC2513z5).c("DeeplinkHandler", "AppLink url is Empty or null");
            return 2;
        }
        try {
            List listB = AbstractC2510z2.b(context, url);
            if (!listB.isEmpty()) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).c("DeeplinkHandler", "Resolve Info " + ((ResolveInfo) listB.get(0)).activityInfo.name);
                }
                return a(context, url, (ResolveInfo) listB.get(0), redirectionValidator, api, interfaceC2513z5);
            }
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).c("DeeplinkHandler", " Resolve Info Empty");
            }
            try {
                return AbstractC2510z2.a(context, url, redirectionValidator, api);
            } catch (ActivityNotFoundException unused) {
                return a(context, url, null, redirectionValidator, api, interfaceC2513z5);
            } catch (NullPointerException unused2) {
                return a(context, url, null, redirectionValidator, api, interfaceC2513z5);
            } catch (SecurityException unused3) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).b("DeeplinkHandler", "SecurityException");
                }
                return 12;
            } catch (URISyntaxException unused4) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).b("DeeplinkHandler", "uriSyntaxException");
                }
                return 5;
            } catch (Exception e) {
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).b("DeeplinkHandler", "Exception: " + e);
                }
                return 9;
            }
        } catch (URISyntaxException unused5) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", "URISyntaxException for url: ".concat(url));
            }
            return 5;
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.h.i);
        p0.startActivity(p1);
    }

    public static boolean a(String url, Context context, InterfaceC2503yb redirectionValidator, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        if (!L3.a.z() || !redirectionValidator.a()) {
            return false;
        }
        LinkedHashMap linkedHashMap = O2.a;
        if (!((TelemetryConfig) AbstractC2354p5.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null)).getLpConfig().getUniversalLinkEnabled()) {
            return false;
        }
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(this)");
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Intrinsics.checkNotNullParameter(intent, "<this>");
            intent.addCategory("android.intent.category.BROWSABLE");
            Intrinsics.checkNotNullParameter(intent, "<this>");
            intent.setFlags(268436992);
            Intrinsics.checkNotNullParameter(intent, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            if (interfaceC2513z5 == null) {
                return true;
            }
            ((A5) interfaceC2513z5).a("DeeplinkHandler", "openDefaultApplication: SUCCESS");
            return true;
        } catch (ActivityNotFoundException unused) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", "openDefaultApplication: ActivityNotFoundException");
            }
            return false;
        } catch (NullPointerException unused2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", "openDefaultApplication: NullPointerException");
            }
            return false;
        }
    }

    public static int a(Context context, String str, ResolveInfo resolveInfo, InterfaceC2503yb interfaceC2503yb, String str2, InterfaceC2513z5 interfaceC2513z5) {
        try {
            return AbstractC2510z2.a(context, str, resolveInfo, interfaceC2503yb, str2);
        } catch (ActivityNotFoundException unused) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", AbstractC2221h0.a("ActivityNotFoundException for url: ", str));
            }
            return 6;
        } catch (NullPointerException unused2) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", AbstractC2221h0.a("NullPointerException for url: ", str));
            }
            return 13;
        } catch (SecurityException unused3) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", AbstractC2221h0.a("SecurityException for url: ", str));
            }
            return 12;
        } catch (URISyntaxException unused4) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", AbstractC2221h0.a("URISyntaxException for url: ", str));
            }
            return 5;
        } catch (Exception e) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).b("DeeplinkHandler", "Exception: " + e);
            }
            return 9;
        }
    }
}
