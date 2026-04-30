package com.inmobi.media;

import android.os.Debug;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC2183ea {
    public static final CrashConfig a;

    public static void a(JSONObject payload, boolean z, boolean z2, long j) {
        int i;
        int i2;
        long[] jArr;
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (a.getCrashConfig().getReportOOMInfo() && z) {
            AbstractC2368q3 crashType = z2 ? C2352p3.d : C2320n3.d;
            Intrinsics.checkNotNullParameter(crashType, "type");
            C6 c6A = V5.a();
            if (c6A != null) {
                String key = crashType.c;
                Intrinsics.checkNotNullParameter(key, "key");
                c6A.a(crashType.c, c6A.a.getInt(key, 0) + 1, true);
            }
            Intrinsics.checkNotNullParameter(crashType, "crashType");
            C6 c6A2 = V5.a();
            if (c6A2 != null) {
                String key2 = crashType.a;
                Intrinsics.checkNotNullParameter(key2, "key");
                long j2 = c6A2.a.getLong(key2, 0L);
                String str = crashType.b;
                if (j2 == 0) {
                    c6A2.a(str, j, true);
                } else {
                    c6A2.a(str, j - j2, true);
                }
            }
            if (z2) {
                C2352p3 type = C2352p3.d;
                Intrinsics.checkNotNullParameter(type, "type");
                C6 c6A3 = V5.a();
                if (c6A3 != null) {
                    String key3 = type.c;
                    Intrinsics.checkNotNullParameter(key3, "key");
                    i = c6A3.a.getInt(key3, 0);
                } else {
                    i = 0;
                }
                C2320n3 type2 = C2320n3.d;
                Intrinsics.checkNotNullParameter(type2, "type");
                C6 c6A4 = V5.a();
                if (c6A4 != null) {
                    String key4 = type2.c;
                    Intrinsics.checkNotNullParameter(key4, "key");
                    i2 = c6A4.a.getInt(key4, 0);
                } else {
                    i2 = 0;
                }
                int i3 = i + i2;
                float f = i3 > 0 ? (i * 100.0f) / i3 : 0.0f;
                payload.put("inmobiOOMCount", i);
                payload.put("appOOMCount", i2);
                payload.put("appOomCrashInterval", V5.a(type2));
                payload.put("inmOOMCrashInterval", V5.a(type));
                payload.put("oomRatioInMobiToApp", Float.valueOf(f));
                if (L3.a.H()) {
                    long jLongValue = 0;
                    long jLongValue2 = 0;
                    for (Map.Entry<String, String> entry : Debug.getRuntimeStats().entrySet()) {
                        String key5 = entry.getKey();
                        String value = entry.getValue();
                        if (Intrinsics.areEqual(key5, "art.gc.blocking-gc-count")) {
                            Intrinsics.checkNotNull(value);
                            Long longOrNull = StringsKt.toLongOrNull(value);
                            jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
                        } else if (Intrinsics.areEqual(key5, "art.gc.gc-count")) {
                            Intrinsics.checkNotNull(value);
                            Long longOrNull2 = StringsKt.toLongOrNull(value);
                            jLongValue2 = longOrNull2 != null ? longOrNull2.longValue() : 0L;
                        }
                    }
                    jArr = new long[]{jLongValue, jLongValue2};
                } else {
                    jArr = null;
                }
                if (jArr != null) {
                    payload.put("blockingGcCount", jArr[0]);
                    payload.put("gcCount", jArr[1]);
                }
            }
        }
    }

    static {
        LinkedHashMap linkedHashMap = O2.a;
        a = (CrashConfig) AbstractC2354p5.a("crashReporting", "null cannot be cast to non-null type com.inmobi.commons.core.configs.CrashConfig", null);
        System.currentTimeMillis();
    }
}
