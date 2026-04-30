package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2397s1 implements InterfaceC2318n1 {
    @Override // com.inmobi.media.InterfaceC2318n1
    public final void a(P9 response, String locationOnDisk, C2252j asset) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(locationOnDisk, "locationOnDisk");
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2413t1 c2413t1 = C2413t1.a;
        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        AdConfig.AssetCacheConfig assetCacheConfig = C2413t1.c;
        if (assetCacheConfig != null) {
            C2236i c2236iA = new C2236i().a(asset.b, locationOnDisk, response, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i = c2236iA.a;
            String str = c2236iA.c;
            if (str == null) {
                str = "";
            }
            C2252j c2252j = new C2252j(i, str, c2236iA.d, c2236iA.b, c2236iA.e, c2236iA.f, c2236iA.g, c2236iA.h);
            Nc.a().a(c2252j);
            c2252j.j = asset.j;
            c2252j.k = asset.k;
            C2413t1.a.a(c2252j, (byte) -1);
        }
        try {
            C2413t1 c2413t12 = C2413t1.a;
            if (C2413t1.j.get()) {
                return;
            }
            c2413t12.c();
        } catch (Exception e) {
            C2413t1 c2413t13 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }

    @Override // com.inmobi.media.InterfaceC2318n1
    public final void a(C2252j asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2413t1 c2413t1 = C2413t1.a;
        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        String str = asset.b;
        C2413t1 c2413t12 = C2413t1.a;
        C2413t1.k.remove(str);
        if (asset.d <= 0) {
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            c2413t12.a(asset, asset.l);
            C2302m1 c2302m1A = Nc.a();
            c2302m1A.getClass();
            Intrinsics.checkNotNullParameter(asset, "asset");
            c2302m1A.a("id = ?", new String[]{String.valueOf(asset.a)});
        } else {
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            asset.e = System.currentTimeMillis();
            Nc.a().a(asset);
            if (T9.a(false) != null) {
                c2413t12.a(asset, asset.l);
            }
        }
        try {
            if (C2413t1.j.get()) {
                return;
            }
            c2413t12.c();
        } catch (Exception e) {
            C2413t1 c2413t13 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
