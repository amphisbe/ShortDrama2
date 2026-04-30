package com.inmobi.media;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2132ba extends N9 {
    public final C2115aa y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2132ba(C2115aa novatiqData, InterfaceC2513z5 interfaceC2513z5) {
        super(novatiqData.c.getBeaconUrl(), interfaceC2513z5);
        Intrinsics.checkNotNullParameter(novatiqData, "novatiqData");
        this.y = novatiqData;
        this.t = false;
        this.u = false;
        this.x = false;
    }

    @Override // com.inmobi.media.N9
    public final void f() {
        InterfaceC2513z5 interfaceC2513z5 = this.e;
        if (interfaceC2513z5 != null) {
            this.y.getClass();
            ((A5) interfaceC2513z5).a("Novatiq", "preparing Novatiq request with data - hyperId - " + this.y.a + " - sspHost - " + this.y.b + " - pubId - inmobi");
        }
        super.f();
        HashMap map = this.j;
        if (map != null) {
            map.put("sptoken", this.y.a);
        }
        HashMap map2 = this.j;
        if (map2 != null) {
            this.y.getClass();
            map2.put("sspid", "i6i");
        }
        HashMap map3 = this.j;
        if (map3 != null) {
            map3.put("ssphost", this.y.b);
        }
        HashMap map4 = this.j;
        if (map4 != null) {
            this.y.getClass();
            map4.put(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, PAGMConst.ADN_NAME_INMOBI);
        }
    }
}
