package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2490xe {
    public static final JSONObject a = new JSONObject();
    public static final LinkedHashSet b = new LinkedHashSet();
    public static Be c;

    public static void a() {
        synchronized (a) {
            c = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b() {
        /*
            org.json.JSONObject r0 = com.inmobi.media.AbstractC2490xe.a
            monitor-enter(r0)
            com.inmobi.media.Be r1 = com.inmobi.media.AbstractC2490xe.c     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.A     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.get()     // Catch: java.lang.Throwable -> L11
            if (r1 != 0) goto L13
            r1 = 1
            goto L14
        L11:
            r1 = move-exception
            goto L16
        L13:
            r1 = 0
        L14:
            monitor-exit(r0)
            return r1
        L16:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.AbstractC2490xe.b():boolean");
    }

    public static void c() {
        Be be;
        synchronized (a) {
            try {
                if (b() && (be = c) != null) {
                    be.A.compareAndSet(false, true);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        d();
    }

    public static void d() {
        LinkedHashMap linkedHashMap = O2.a;
        SignalsConfig.UnifiedIdServiceConfig unifiedIdServiceConfig = ((SignalsConfig) AbstractC2354p5.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getUnifiedIdServiceConfig();
        synchronized (a) {
            String url = unifiedIdServiceConfig.getUrl();
            Config configA = M2.a("signals", Uc.b(), null);
            Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig");
            Be be = new Be(url, new C2442ue(((SignalsConfig) configA).getIncludeIds()), Uc.b(), unifiedIdServiceConfig.getMaxRetries(), unifiedIdServiceConfig.getRetryInterval(), unifiedIdServiceConfig.getTimeout());
            c = be;
            F5 f5 = new F5(new C2506ye(be, b), be);
            HashMap map = new HashMap();
            Pd pd = Pd.a;
            Pd.b("UnifiedIdNetworkCallRequested", map, Td.a);
            ((ScheduledThreadPoolExecutor) AbstractC2512z4.b.getValue()).submit(f5);
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void e() {
        synchronized (a) {
            try {
                Be be = c;
                if (be != null) {
                    be.A.compareAndSet(false, true);
                }
                c = null;
                b.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
