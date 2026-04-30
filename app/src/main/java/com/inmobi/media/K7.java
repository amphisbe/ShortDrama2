package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class K7 implements InterfaceC2175e2 {
    public final /* synthetic */ T7 a;

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(int i, int i2, int i3, int i4, int i5) {
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void c() {
    }

    public K7(T7 t7) {
        this.a = t7;
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void b() {
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(String url, String api, R6 r6) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(api, "api");
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a(F6 landingPageFunnelState, R6 r6, Integer num) {
        Intrinsics.checkNotNullParameter(landingPageFunnelState, "landingPageFunnelState");
        J6.a(landingPageFunnelState, r6, num, 8);
    }

    @Override // com.inmobi.media.InterfaceC2175e2
    public final void a() {
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.b();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a.j;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a();
        }
    }
}
