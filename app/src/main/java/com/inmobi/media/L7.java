package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L7 extends Z1 {
    public final /* synthetic */ T7 a;

    @Override // com.inmobi.media.Z1
    public final void a(C2287l2 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        T7 t7 = this.a;
        LinkedHashMap linkedHashMap = t7.R;
        Yd telemetryOnAdImpression = new Yd(linkedHashMap != null ? (U0) linkedHashMap.get("AdImpressionSuccessful") : null, t7.i.f, t7.getCreativeId(), "inmobiJson");
        Intrinsics.checkNotNullParameter("nativeBeacon", "<set-?>");
        telemetryOnAdImpression.e = "nativeBeacon";
        P0 p0 = this.a.w;
        if (p0 != null) {
            Intrinsics.checkNotNullParameter(telemetryOnAdImpression, "telemetryOnAdImpression");
            Intrinsics.checkNotNullParameter("nativeBeacon", "<set-?>");
            telemetryOnAdImpression.e = "nativeBeacon";
            if (p0.a.Z()) {
                telemetryOnAdImpression.b();
            } else {
                p0.a.D.a(telemetryOnAdImpression);
            }
        }
    }

    public L7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.Z1
    public final void a(C2287l2 click, String reason) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(reason, "error");
        T7 t7 = this.a;
        LinkedHashMap linkedHashMap = t7.R;
        Yd yd = new Yd(linkedHashMap != null ? (U0) linkedHashMap.get("AdImpressionSuccessful") : null, t7.i.f, t7.getCreativeId(), "inmobiJson");
        Intrinsics.checkNotNullParameter("nativeBeacon", "<set-?>");
        yd.e = "nativeBeacon";
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMapA = yd.a();
        linkedHashMapA.put("networkType", L3.q());
        linkedHashMapA.put("errorCode", (short) 2178);
        linkedHashMapA.put("reason", reason);
        Pd pd = Pd.a;
        Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
    }
}
