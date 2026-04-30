package com.inmobi.media;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2136be {
    public final Sd a;
    public final Oc b;
    public final C2153ce c;

    public C2136be(Sd telemetryConfigMetaData, List samplingEvents) {
        Intrinsics.checkNotNullParameter(telemetryConfigMetaData, "telemetryConfigMetaData");
        Intrinsics.checkNotNullParameter(samplingEvents, "samplingEvents");
        this.a = telemetryConfigMetaData;
        double dRandom = Math.random();
        this.b = new Oc(telemetryConfigMetaData, dRandom, samplingEvents);
        this.c = new C2153ce(telemetryConfigMetaData, dRandom);
    }

    public final int a(Td telemetryEventType, String eventType) {
        Intrinsics.checkNotNullParameter(telemetryEventType, "telemetryEventType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int iOrdinal = telemetryEventType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            C2153ce c2153ce = this.c;
            c2153ce.getClass();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            if (c2153ce.b >= c2153ce.a.g) {
                return 0;
            }
            Pd pd = Pd.a;
            return 2;
        }
        Oc oc = this.b;
        oc.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!oc.c.contains(eventType)) {
            return 1;
        }
        if (oc.b >= oc.a.g) {
            return 0;
        }
        Pd pd2 = Pd.a;
        return 2;
    }
}
