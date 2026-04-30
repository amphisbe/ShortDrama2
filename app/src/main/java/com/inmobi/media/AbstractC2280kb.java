package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC2280kb {
    public static final void a(AbstractC2264jb telemetryType) {
        Intrinsics.checkNotNullParameter(telemetryType, "telemetryType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (telemetryType instanceof C2200fb) {
            linkedHashMap.put("trigger", ((C2200fb) telemetryType).a);
            Pd pd = Pd.a;
            Pd.b("BillingClientConnectionError", linkedHashMap, Td.a);
            return;
        }
        if (telemetryType instanceof C2216gb) {
            linkedHashMap.put("errorCode", Short.valueOf(((C2216gb) telemetryType).a));
            Pd pd2 = Pd.a;
            Pd.b("IAPFetchFailed", linkedHashMap, Td.a);
        } else {
            if (!(telemetryType instanceof C2248ib)) {
                if (telemetryType instanceof C2232hb) {
                    Pd pd3 = Pd.a;
                    Pd.b("IAPFetchSuccess", linkedHashMap, Td.a);
                    return;
                }
                return;
            }
            String str = ((C2248ib) telemetryType).a;
            if (str != null) {
                linkedHashMap.put("trigger", str);
            }
            Pd pd4 = Pd.a;
            Pd.b("BillingClientNotCompatible", linkedHashMap, Td.a);
        }
    }
}
