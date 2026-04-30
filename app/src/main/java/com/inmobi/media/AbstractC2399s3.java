package com.inmobi.media;

import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;

/* JADX INFO: renamed from: com.inmobi.media.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2399s3 {
    public static void safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(CustomTabsIntent p0, Context p1, Uri p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/browser/customtabs/CustomTabsIntent;->launchUrl(Landroid/content/Context;Landroid/net/Uri;)V");
        if (p2 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p2, com.safedk.android.utils.h.i);
        p0.launchUrl(p1, p2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r5, androidx.browser.customtabs.CustomTabsIntent r6, android.net.Uri r7, com.inmobi.media.InterfaceC2175e2 r8, com.inmobi.media.R6 r9, com.inmobi.media.InterfaceC2503yb r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "customTabsIntent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "api"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = com.inmobi.media.AbstractC2479x3.a(r5)
            r1 = 0
            java.lang.String r2 = "toString(...)"
            if (r0 != 0) goto L31
            java.lang.String r6 = "v3"
            java.lang.String r0 = "access$getLOG_TAG$cp(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L4f
            if (r8 == 0) goto L80
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Exception -> L4f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)     // Catch: java.lang.Exception -> L4f
            r8.a(r6, r11, r9)     // Catch: java.lang.Exception -> L4f
            return
        L31:
            android.content.Intent r3 = r6.intent     // Catch: java.lang.Exception -> L4f
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            r3.setFlags(r4)     // Catch: java.lang.Exception -> L4f
            android.content.Intent r3 = r6.intent     // Catch: java.lang.Exception -> L4f
            r3.setPackage(r0)     // Catch: java.lang.Exception -> L4f
            safedk_CustomTabsIntent_launchUrl_46a735ad316dd66561bc1347435a4f91(r6, r5, r7)     // Catch: java.lang.Exception -> L4f
            if (r9 != 0) goto L43
            goto L47
        L43:
            java.lang.String r6 = "IN_NATIVE"
            r9.g = r6     // Catch: java.lang.Exception -> L4f
        L47:
            if (r8 == 0) goto L80
            com.inmobi.media.F6 r6 = com.inmobi.media.F6.f     // Catch: java.lang.Exception -> L4f
            r8.a(r6, r9, r1)     // Catch: java.lang.Exception -> L4f
            return
        L4f:
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Exception -> L5e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)     // Catch: java.lang.Exception -> L5e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Exception -> L5e
            int r5 = com.inmobi.media.AbstractC2510z2.a(r5, r6, r10, r11)     // Catch: java.lang.Exception -> L5e
            goto L60
        L5e:
            r5 = 9
        L60:
            if (r9 != 0) goto L63
            goto L67
        L63:
            java.lang.String r6 = "EX_NATIVE"
            r9.g = r6
        L67:
            if (r5 == 0) goto L79
            r6 = 1
            if (r5 != r6) goto L6d
            goto L79
        L6d:
            if (r8 == 0) goto L80
            com.inmobi.media.F6 r6 = com.inmobi.media.F6.g
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r8.a(r6, r9, r5)
            goto L80
        L79:
            if (r8 == 0) goto L80
            com.inmobi.media.F6 r5 = com.inmobi.media.F6.f
            r8.a(r5, r9, r1)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC2399s3.a(android.content.Context, androidx.browser.customtabs.CustomTabsIntent, android.net.Uri, com.inmobi.media.e2, com.inmobi.media.R6, com.inmobi.media.yb, java.lang.String):void");
    }
}
