package com.inmobi.media;

import android.util.Base64;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.media.AbstractC2347oe;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.inmobi.media.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2347oe {
    public static String a(Map map, String str) {
        HashMap map2;
        A5 a5A = Cb.a("getToken", "AB", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            Vc.a((String) map.get("tp"));
            Vc.b((String) map.get("tp-v"));
        }
        a();
        if (!Uc.q()) {
            if (a5A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
                a5A.b("com.inmobi.media.oe", "InMobi SDK is not initialised. Cannot fetch a token.");
            }
            a(90, jCurrentTimeMillis, a5A);
            return null;
        }
        LinkedHashMap linkedHashMap = O2.a;
        RootConfig rootConfig = (RootConfig) AbstractC2354p5.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null);
        if (rootConfig.getMonetizationDisabled()) {
            a(2012, jCurrentTimeMillis, a5A);
            if (a5A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
                a5A.b("com.inmobi.media.oe", "Monetization disabled. cannot provide token");
            }
            return null;
        }
        AdConfig adConfig = (AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        C2363pe c2363pe = new C2363pe(new C2442ue(adConfig.getIncludeIds()), a5A, rootConfig, adConfig);
        c2363pe.C = map;
        c2363pe.B = str;
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("h-user-agent", Uc.k()));
        if (mapHashMapOf != null && (map2 = c2363pe.k) != null) {
            map2.putAll(mapHashMapOf);
        }
        c2363pe.f();
        if (!c2363pe.d) {
            if (a5A != null) {
                Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
                a5A.b("com.inmobi.media.oe", "get Signals failed - GDPR Compliance");
            }
            a(2141, jCurrentTimeMillis, a5A);
            return null;
        }
        a(jCurrentTimeMillis, a5A);
        if (a5A != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
            a5A.a("com.inmobi.media.oe", "get signals success");
        }
        String strC = c2363pe.c();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strC.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrEncode = Base64.encode(bytes, 8);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "encode(...)");
        return new String(bArrEncode, charset);
    }

    public static final void b() {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("networkType", L3.q()), TuplesKt.to("plType", "AB"));
        Pd pd = Pd.a;
        Pd.b("AdGetSignalsCalled", mapHashMapOf, Td.a);
    }

    public static void a(final int i, final long j, A5 a5) {
        if (a5 != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
            a5.c("com.inmobi.media.oe", "submitAdGetSignalsFailed - errorCode - " + i + ", startTime - " + j);
        }
        Uc.a(new Runnable() { // from class: i丨l.丨II丨
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2347oe.a(j, i);
            }
        });
        if (a5 != null) {
            a5.a();
        }
    }

    public static final void a(long j, int i) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("latency", Long.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("networkType", L3.q()), TuplesKt.to("errorCode", Integer.valueOf(i)), TuplesKt.to("plType", "AB"));
        Pd pd = Pd.a;
        Pd.b("AdGetSignalsFailed", mapHashMapOf, Td.a);
    }

    public static void a(final long j, A5 a5) {
        if (a5 != null) {
            Intrinsics.checkNotNullExpressionValue("com.inmobi.media.oe", "LOG_TAG");
            a5.c("com.inmobi.media.oe", "submitAdGetSignalsSucceeded - startTime - " + j);
        }
        Uc.a(new Runnable() { // from class: i丨l.lii1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2347oe.a(j);
            }
        });
        if (a5 != null) {
            a5.a();
        }
    }

    public static final void a(long j) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("latency", Long.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("networkType", L3.q()), TuplesKt.to("plType", "AB"));
        Pd pd = Pd.a;
        Pd.b("AdGetSignalsSucceeded", mapHashMapOf, Td.a);
    }

    public static void a() {
        Uc.a(new Runnable() { // from class: i丨l.丨i丨i1
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2347oe.b();
            }
        });
    }
}
