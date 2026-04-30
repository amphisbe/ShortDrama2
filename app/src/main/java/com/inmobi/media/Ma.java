package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Ma;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Ma {
    public final Pa a;
    public final ConcurrentHashMap b;
    public final AdConfig.PingsV2Config c;
    public final Ka d;

    public static void a(C2518za c2518za, short s) {
        Unit unit;
        C2233hc c2233hc = c2518za.k;
        if (c2233hc != null) {
            C2329nc c2329nc = new C2329nc(c2233hc);
            String priority = c2518za.e;
            int i = c2518za.g;
            Intrinsics.checkNotNullParameter(priority, "priority");
            Map mapA = c2329nc.a();
            mapA.put("errorCode", Short.valueOf(s));
            mapA.put("trigger", priority);
            mapA.put("retryCount", String.valueOf(i));
            Oa.a("PingFailed", mapA);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            TelemetryConfig telemetryConfig = Oa.a;
            Oa.a("PingFailed", MapsKt.mutableMapOf(TuplesKt.to("trigger", c2518za.e), TuplesKt.to("errorCode", Short.valueOf(s)), TuplesKt.to("retryCount", Integer.valueOf(c2518za.g))));
        }
    }

    public abstract void a(C2518za c2518za);

    public final void b(final C2518za ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).execute(new Runnable() { // from class: i丨l.il1L丨
            @Override // java.lang.Runnable
            public final void run() {
                Ma.a(this.f16350ill, ping);
            }
        });
    }

    public Ma(Pa dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.a = dao;
        this.b = new ConcurrentHashMap();
        LinkedHashMap linkedHashMap = O2.a;
        AdConfig.PingsV2Config pingV2 = ((AdConfig) AbstractC2354p5.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getPingV2();
        this.c = pingV2;
        this.d = new Ka(pingV2);
    }

    public final void b(Da pingResult, La la) {
        Unit unit;
        Intrinsics.checkNotNullParameter(pingResult, "pingResult");
        Intrinsics.checkNotNullExpressionValue(Ma.class.getSimpleName(), "getSimpleName(...)");
        String str = pingResult.a.a;
        Objects.toString(la);
        Unit unit2 = null;
        if (la != null) {
            C2518za ping = pingResult.a;
            int i = pingResult.b;
            long j = pingResult.d;
            Ia ia = (Ia) la;
            Intrinsics.checkNotNullParameter(ping, "ping");
            if (!ia.d.get()) {
                String str2 = ping.a;
                if (Intrinsics.areEqual("high", ping.e) && ping.f) {
                    String str3 = ping.b;
                    Ha ha = ia.a;
                    if (ha != null) {
                        ((Yb) ha).a(str3, i, null, j, ping.g);
                    }
                }
                String priority = ping.e;
                long jCurrentTimeMillis = System.currentTimeMillis() - ping.i;
                C2329nc c2329nc = ia.b;
                if (c2329nc != null) {
                    Intrinsics.checkNotNullParameter(priority, "priority");
                    Map mapA = c2329nc.a();
                    mapA.put("trigger", priority);
                    mapA.put("latency", Long.valueOf(jCurrentTimeMillis));
                    Oa.a("PingSuccess", mapA);
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            C2518za c2518za = pingResult.a;
            C2233hc c2233hc = c2518za.k;
            if (c2233hc != null) {
                C2329nc c2329nc2 = new C2329nc(c2233hc);
                String priority2 = c2518za.e;
                long j2 = c2518za.i;
                Intrinsics.checkNotNullParameter(priority2, "priority");
                Map mapA2 = c2329nc2.a();
                mapA2.put("trigger", priority2);
                mapA2.put("latency", Long.valueOf(j2));
                Oa.a("PingSuccess", mapA2);
                unit2 = Unit.INSTANCE;
            }
            if (unit2 == null) {
                TelemetryConfig telemetryConfig = Oa.a;
                Oa.a("PingSuccess", MapsKt.mutableMapOf(TuplesKt.to("trigger", c2518za.e), TuplesKt.to("retryCount", Integer.valueOf(c2518za.g))));
            }
        }
        Pa pa = this.a;
        C2518za ping2 = pingResult.a;
        Intrinsics.checkNotNullParameter(ping2, "ping");
        pa.a("id = ?", new String[]{ping2.b});
    }

    public final boolean a(String priority) {
        C2518za c2518zaA;
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (T1.a(this.a, null, null, 63) < this.c.getMaxEntries()) {
            return true;
        }
        TelemetryConfig telemetryConfig = Oa.a;
        Oa.a("PingDBMaxLimitReached", new LinkedHashMap());
        if (Intrinsics.areEqual(priority, "high")) {
            c2518zaA = this.a.a("normal");
            if (c2518zaA == null) {
                c2518zaA = this.a.a("high");
            }
        } else {
            c2518zaA = this.a.a("normal");
        }
        if (c2518zaA == null) {
            return false;
        }
        a(c2518zaA, Intrinsics.areEqual(priority, "high") ? (short) 2259 : (short) 2260);
        return true;
    }

    public final void a(Da pingResult, La la) {
        int maxRetries;
        Pair pair;
        Intrinsics.checkNotNullParameter(pingResult, "pingResult");
        C2518za ping = pingResult.a;
        String str = ping.a;
        int i = pingResult.b;
        C2273k4 c2273k4 = EnumC2305m4.b;
        if (i != -22) {
            C2289l4 c2289l4 = EnumC2337o4.b;
            if (i != -22) {
                int i2 = ping.g + 1;
                if (Intrinsics.areEqual(ping.e, "high")) {
                    maxRetries = this.c.getRetryConfig().getHigh().getMaxRetries();
                } else {
                    maxRetries = this.c.getRetryConfig().getNormal().getMaxRetries();
                }
                if (i2 > maxRetries) {
                    Pa pa = this.a;
                    Intrinsics.checkNotNullParameter(ping, "ping");
                    pa.a("id = ?", new String[]{ping.b});
                    a(pingResult.b, pingResult.c, (short) 2249, ping, pingResult.d, la);
                    return;
                }
                if (Intrinsics.areEqual(ping.e, "high")) {
                    pair = new Pair(Long.valueOf(this.c.getRetryConfig().getHigh().getRetryInterval()), Double.valueOf(this.c.getRetryConfig().getHigh().getFactor()));
                } else {
                    pair = new Pair(Long.valueOf(this.c.getRetryConfig().getNormal().getRetryInterval()), Double.valueOf(this.c.getRetryConfig().getNormal().getFactor()));
                }
                Long lValueOf = Long.valueOf(System.currentTimeMillis() + ((long) (Math.pow(((Number) pair.component2()).doubleValue(), i2) * ((Number) pair.component1()).longValue() * 1000)));
                String url = ping.a;
                String id = ping.b;
                Map headers = ping.c;
                boolean z = ping.d;
                String priority = ping.e;
                boolean z2 = ping.f;
                String ownerId = ping.h;
                long j = ping.i;
                C2233hc c2233hc = ping.k;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(priority, "priority");
                Intrinsics.checkNotNullParameter(ownerId, "ownerId");
                C2518za ping2 = new C2518za(url, id, headers, z, priority, z2, i2, ownerId, j, lValueOf, c2233hc);
                Pa pa2 = this.a;
                Intrinsics.checkNotNullParameter(ping2, "ping");
                pa2.b(ping2, "id = ?", new String[]{id});
                a(pingResult.b, pingResult.c, (short) 2247, ping, pingResult.d, la);
                return;
            }
        }
        Pa pa3 = this.a;
        Intrinsics.checkNotNullParameter(ping, "ping");
        pa3.a("id = ?", new String[]{ping.b});
        a(pingResult.b, "Redirect URL is malformed", (short) 2258, pingResult.a, pingResult.d, la);
    }

    public static void a(int i, String str, short s, C2518za ping, long j, La la) {
        Unit unit;
        int i2;
        Intrinsics.checkNotNullParameter(ping, "ping");
        Intrinsics.checkNotNullExpressionValue(Ma.class.getSimpleName(), "getSimpleName(...)");
        String str2 = ping.a;
        Intrinsics.checkNotNullExpressionValue(Ma.class.getSimpleName(), "getSimpleName(...)");
        Objects.toString(la);
        int i3 = ping.g;
        if (la != null) {
            Ia ia = (Ia) la;
            Intrinsics.checkNotNullParameter(ping, "ping");
            if (!ia.d.get()) {
                if (Intrinsics.areEqual("high", ping.e) && ping.f && (i2 = ping.g) < 1) {
                    String str3 = ping.b;
                    Ha ha = ia.a;
                    if (ha != null) {
                        ((Yb) ha).a(str3, i, str, j, i2);
                    }
                }
                String priority = ping.e;
                C2329nc c2329nc = ia.b;
                if (c2329nc != null) {
                    if (priority == null) {
                        priority = "unknown";
                    }
                    Intrinsics.checkNotNullParameter(priority, "priority");
                    Map mapA = c2329nc.a();
                    mapA.put("errorCode", (short) 2247);
                    mapA.put("trigger", priority);
                    mapA.put("retryCount", String.valueOf(i3));
                    Oa.a("PingFailed", mapA);
                }
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            a(ping, s);
        }
    }

    public static final void a(Ma this$0, C2518za ping) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(ping, "$ping");
        this$0.a(ping);
    }
}
