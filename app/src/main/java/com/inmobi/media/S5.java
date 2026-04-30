package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class S5 implements N2 {
    public static final S5 a;
    public static final CrashConfig b;
    public static final H3 c;
    public static final E6 d;

    static {
        S5 s5 = new S5();
        a = s5;
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("crashReporting", Uc.b(), s5);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig");
        CrashConfig crashConfig = (CrashConfig) configA;
        b = crashConfig;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d = new E6(crashConfig);
        Context contextD = Uc.d();
        if (contextD != null) {
            c = new H3(contextD, crashConfig, Uc.f());
        }
        if (crashConfig.getCrashConfig().getReportSessionInfo()) {
            C2336o3 type = C2336o3.d;
            Intrinsics.checkNotNullParameter(type, "type");
            C6 c6A = V5.a();
            if (c6A != null) {
                c6A.a(type.a, jCurrentTimeMillis, true);
            }
            C6 c6A2 = V5.a();
            if (c6A2 != null) {
                C6.a(c6A2, "s-cnt", 0, false, 4, (Object) null);
            }
        }
        if (AbstractC2183ea.a.getCrashConfig().getReportOOMInfo()) {
            for (AbstractC2368q3 type2 : CollectionsKt.listOf((Object[]) new AbstractC2368q3[]{C2352p3.d, C2320n3.d})) {
                Intrinsics.checkNotNullParameter(type2, "type");
                C6 c6A3 = V5.a();
                if (c6A3 != null) {
                    c6A3.a(type2.a, jCurrentTimeMillis, true);
                }
            }
        }
    }

    public static void a(JSONObject payload, boolean z, long j) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (b.getCrashConfig().getReportSessionInfo() && z) {
            C2336o3 crashType = C2336o3.d;
            Intrinsics.checkNotNullParameter(crashType, "crashType");
            C6 c6A = V5.a();
            if (c6A != null) {
                String key = crashType.a;
                Intrinsics.checkNotNullParameter(key, "key");
                long j2 = c6A.a.getLong(key, 0L);
                String str = crashType.b;
                if (j2 == 0) {
                    c6A.a(str, j, true);
                } else {
                    c6A.a(str, j - j2, true);
                }
            }
            payload.put("crashFreeSessionLength", V5.a(crashType));
            C6 c6A2 = V5.a();
            int i = 0;
            if (c6A2 != null) {
                Intrinsics.checkNotNullParameter("s-cnt", "key");
                i = c6A2.a.getInt("s-cnt", 0);
            }
            payload.put("crashFreeSessionCount", i);
        }
    }

    public final void a() {
        C6 c6A;
        if (b.getCrashConfig().getReportSessionInfo() && (c6A = V5.a()) != null) {
            Intrinsics.checkNotNullParameter("s-cnt", "key");
            C6.a(c6A, "s-cnt", c6A.a.getInt("s-cnt", 0) + 1, false, 4, (Object) null);
        }
        H3 h3 = c;
        if (h3 != null) {
            Iterator it = h3.c.iterator();
            while (it.hasNext()) {
                ((G3) it.next()).a();
            }
        }
        d.c();
    }

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof CrashConfig) {
            E6 e6 = d;
            CrashConfig crashConfig = (CrashConfig) config;
            e6.getClass();
            Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
            e6.a = crashConfig;
            U5 u5 = e6.c;
            u5.getClass();
            Intrinsics.checkNotNullParameter(crashConfig, "config");
            u5.a.a = crashConfig.getCrashConfig().getSamplingPercent();
            u5.b.a = crashConfig.getCatchConfig().getSamplingPercent();
            u5.c.a = crashConfig.getAnr().getWatchdog().getSamplingPercent();
            u5.d.a = crashConfig.getAnr().getAppExitReason().getSamplingPercent();
            C2416t4 c2416t4 = e6.b;
            if (c2416t4 != null) {
                C2369q4 eventConfig = crashConfig.getEventConfig();
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                c2416t4.i = eventConfig;
            }
            H3 h3 = c;
            if (h3 != null) {
                Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
                h3.a = crashConfig;
            }
        }
    }
}
