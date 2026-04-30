package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Oa {
    public static TelemetryConfig a;
    public static final Pc b;

    static {
        Na na = new Na();
        LinkedHashMap linkedHashMap = O2.a;
        Config configA = M2.a("telemetry", Uc.b(), na);
        Intrinsics.checkNotNull(configA, "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig");
        TelemetryConfig telemetryConfig = (TelemetryConfig) configA;
        a = telemetryConfig;
        b = new Pc(((double) 1) - telemetryConfig.getPingSamplingFactor());
    }

    public static void a(String eventType, Map keyValueMap) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(keyValueMap, "keyValueMap");
        if (Intrinsics.areEqual(eventType, "PingDBMaxLimitReached")) {
            Pd pd = Pd.a;
            Pd.b(eventType, keyValueMap, Td.a);
        } else if (b.a()) {
            double d = 1;
            keyValueMap.put("samplingRate", Integer.valueOf((int) ((d - a.getSamplingFactor()) * (d - a.getPingSamplingFactor()) * ((double) 100))));
            Pd pd2 = Pd.a;
            Pd.b(eventType, keyValueMap, Td.a);
        }
    }
}
