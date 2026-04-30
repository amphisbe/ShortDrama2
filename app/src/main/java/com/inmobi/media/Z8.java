package com.inmobi.media;

import com.vungle.ads.internal.Constants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Z8 implements InterfaceC2459w {
    public final /* synthetic */ C2114a9 a;

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a() {
        Intrinsics.checkNotNullExpressionValue(this.a.X, "access$getTAG$p(...)");
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.c();
        }
    }

    public Z8(C2114a9 c2114a9) {
        this.a = c2114a9;
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void b(Object obj) {
        Xe viewableAd;
        Intrinsics.checkNotNullExpressionValue(this.a.X, "access$getTAG$p(...)");
        C2148c9 c2148c9 = obj instanceof C2148c9 ? (C2148c9) obj : null;
        if (c2148c9 != null) {
            HashMap map = c2148c9.t;
            Boolean bool = Boolean.FALSE;
            map.put("didRequestFullScreen", bool);
            map.put("isFullScreen", bool);
            c2148c9.w = null;
            HashMap map2 = c2148c9.t;
            map2.put("didRequestFullScreen", bool);
            map2.put("isFullScreen", bool);
            c2148c9.w = null;
        }
        C2114a9 c2114a9 = this.a;
        if (c2114a9.a == 0) {
            Xe viewableAd2 = c2114a9.getViewableAd();
            if (viewableAd2 != null) {
                viewableAd2.a((byte) 2);
            }
            T7 t7 = this.a.v;
            if (t7 != null && (viewableAd = t7.getViewableAd()) != null) {
                viewableAd.a((byte) 16);
            }
            if (c2148c9 != null) {
                c2148c9.a("exitFullscreen", this.a.j(c2148c9), (L7) null, this.a.W);
            }
        } else {
            Xe viewableAd3 = c2114a9.getViewableAd();
            if (viewableAd3 != null) {
                viewableAd3.a((byte) 3);
            }
        }
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.b();
        }
        InterfaceC2513z5 interfaceC2513z5 = this.a.W;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a();
        }
    }

    @Override // com.inmobi.media.InterfaceC2459w
    public final void a(Object obj) {
        if (this.a.f() == null) {
            return;
        }
        C2148c9 c2148c9 = obj instanceof C2148c9 ? (C2148c9) obj : null;
        Intrinsics.checkNotNullExpressionValue(this.a.X, "access$getTAG$p(...)");
        if (c2148c9 != null) {
            HashMap map = c2148c9.t;
            Boolean bool = Boolean.TRUE;
            map.put("didRequestFullScreen", bool);
            map.put("isFullScreen", bool);
            map.put("shouldAutoPlay", bool);
            C2164d8 c2164d8 = c2148c9.w;
            if (c2164d8 != null) {
                HashMap map2 = c2164d8.t;
                map2.put("didRequestFullScreen", bool);
                map2.put("isFullScreen", bool);
                map2.put("shouldAutoPlay", bool);
            }
        }
        C2114a9 c2114a9 = this.a;
        if (c2114a9.a == 0) {
            Xe viewableAd = c2114a9.getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 1);
            }
            if (c2148c9 != null) {
                c2148c9.a(Constants.TEMPLATE_TYPE_FULLSCREEN, this.a.j(c2148c9), (L7) null, this.a.W);
            }
        }
        P0 p0 = this.a.w;
        if (p0 != null) {
            p0.d();
        }
    }
}
