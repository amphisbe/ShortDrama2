package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class M extends Z1 {
    public final N a;
    public final Yd b;

    @Override // com.inmobi.media.Z1
    public final void a(C2287l2 click) {
        Intrinsics.checkNotNullParameter(click, "click");
        this.a.a(this.b);
    }

    public M(N adImpressionCallbackHandler, Yd yd) {
        Intrinsics.checkNotNullParameter(adImpressionCallbackHandler, "adImpressionCallbackHandler");
        this.a = adImpressionCallbackHandler;
        this.b = yd;
    }

    @Override // com.inmobi.media.Z1
    public final void a(C2287l2 click, String reason) {
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(reason, "error");
        Yd yd = this.b;
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMapA = yd.a();
        linkedHashMapA.put("networkType", L3.q());
        linkedHashMapA.put("errorCode", (short) 2178);
        linkedHashMapA.put("reason", reason);
        Pd pd = Pd.a;
        Pd.b("AdImpressionSuccessful", linkedHashMapA, Td.a);
    }
}
