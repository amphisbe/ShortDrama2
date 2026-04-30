package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2329nc {
    public final C2233hc a;
    public long b;
    public long c;
    public int d;
    public int e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public long h;

    public final Map a() {
        String str = this.a.k;
        if (str == null) {
            str = "";
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("trigger", str), TuplesKt.to("plType", String.valueOf(this.a.a.m())), TuplesKt.to("plId", String.valueOf(this.a.a.l())), TuplesKt.to("adType", String.valueOf(this.a.a.b())), TuplesKt.to("markupType", this.a.b), TuplesKt.to("networkType", L3.q()), TuplesKt.to("retryCount", String.valueOf(this.a.d)), TuplesKt.to("creativeType", this.a.e), TuplesKt.to("adPosition", String.valueOf(this.a.h)), TuplesKt.to("isRewarded", String.valueOf(this.a.g)));
        if (this.a.c.length() > 0) {
            mapMutableMapOf.put("metadataBlob", this.a.c);
        }
        return mapMutableMapOf;
    }

    public C2329nc(C2233hc renderViewMetaData) {
        Intrinsics.checkNotNullParameter(renderViewMetaData, "renderViewMetaData");
        this.a = renderViewMetaData;
        LinkedHashMap linkedHashMap = O2.a;
        TelemetryConfig telemetryConfig = (TelemetryConfig) AbstractC2354p5.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null);
        C2313mc c2313mc = renderViewMetaData.j;
        this.f = new AtomicInteger(c2313mc != null ? c2313mc.a : telemetryConfig.getMaxTemplateEvents());
        this.g = new AtomicBoolean(false);
    }

    public final void b() {
        String strA = a("WebViewLoadCalled");
        this.c = SystemClock.elapsedRealtime();
        Map mapA = a();
        if (Intrinsics.areEqual(strA, "CompanionWebViewLoadCalled")) {
            long j = this.b;
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        } else {
            T0 t0 = this.a.i;
            if (t0 != null) {
                long j2 = t0.a.c;
                ScheduledExecutorService scheduledExecutorService2 = Ie.a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
            }
        }
        mapA.put("creativeId", this.a.f);
        Pd pd = Pd.a;
        Pd.b(strA, mapA, Td.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String a(String str) {
        if (!Intrinsics.areEqual(this.a.k, "default")) {
            switch (str.hashCode()) {
                case -1395724590:
                    if (str.equals("PageStarted")) {
                        return "CompanionWebViewPageStarted";
                    }
                    break;
                case -81019210:
                    if (str.equals("FireAdFailed")) {
                        return "CompanionFireAdFailed";
                    }
                    break;
                case 147127306:
                    if (str.equals("FireAdReady")) {
                        return "CompanionFireAdReady";
                    }
                    break;
                case 260281564:
                    if (str.equals("WebViewLoadCalled")) {
                        return "CompanionWebViewLoadCalled";
                    }
                    break;
                case 520950289:
                    if (str.equals("WebViewLoadFinished")) {
                        return "CompanionWebViewLoadFinished";
                    }
                    break;
                case 570988141:
                    if (str.equals("RenderProcessResponsive")) {
                        return "RenderProcessResponsive";
                    }
                    break;
                case 1001819046:
                    if (str.equals("RenderProcessUnResponsive")) {
                        return "CompanionRenderProcessUnResponsive";
                    }
                    break;
            }
        }
        return str;
    }
}
