package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2334o1 implements InterfaceC2318n1 {
    public final /* synthetic */ HandlerC2350p1 a;

    @Override // com.inmobi.media.InterfaceC2318n1
    public final void a(P9 response, String locationOnDisk, C2252j asset) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(locationOnDisk, "locationOnDisk");
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2413t1 c2413t1 = (C2413t1) this.a.a.get();
        AdConfig.AssetCacheConfig assetCacheConfig = c2413t1 != null ? C2413t1.c : null;
        if (assetCacheConfig == null) {
            C2413t1 c2413t12 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            return;
        }
        C2413t1 c2413t13 = C2413t1.a;
        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        AdConfig.AssetCacheConfig assetCacheConfig2 = assetCacheConfig;
        C2236i c2236iA = new C2236i().a(asset.b, locationOnDisk, response, assetCacheConfig2.getMaxRetries(), assetCacheConfig2.getTimeToLive());
        int i = c2236iA.a;
        String str = c2236iA.c;
        if (str == null) {
            str = "";
        }
        C2252j c2252j = new C2252j(i, str, c2236iA.d, c2236iA.b, c2236iA.e, c2236iA.f, c2236iA.g, c2236iA.h);
        Nc.a().a(c2252j);
        c2252j.j = asset.j;
        c2252j.k = asset.k;
        c2413t1.a(c2252j, (byte) -1);
        HandlerC2350p1 handlerC2350p1 = this.a;
        handlerC2350p1.getClass();
        try {
            handlerC2350p1.sendEmptyMessage(3);
        } catch (Exception unused) {
            C2413t1 c2413t14 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
        }
    }

    public C2334o1(HandlerC2350p1 handlerC2350p1) {
        this.a = handlerC2350p1;
    }

    @Override // com.inmobi.media.InterfaceC2318n1
    public final void a(C2252j asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2413t1 c2413t1 = (C2413t1) this.a.a.get();
        if (c2413t1 != null) {
            C2413t1 c2413t12 = C2413t1.a;
            Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
            C2413t1.k.remove(asset.b);
            int i = asset.d;
            if (i > 0) {
                asset.d = i - 1;
                asset.e = System.currentTimeMillis();
                Nc.a().a(asset);
                this.a.a();
                return;
            }
            c2413t1.a(asset, asset.l);
            HandlerC2350p1 handlerC2350p1 = this.a;
            handlerC2350p1.getClass();
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 4;
                messageObtain.obj = asset;
                handlerC2350p1.sendMessage(messageObtain);
                return;
            } catch (Exception unused) {
                C2413t1 c2413t13 = C2413t1.a;
                Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
                return;
            }
        }
        C2413t1 c2413t14 = C2413t1.a;
        Intrinsics.checkNotNullExpressionValue("t1", "access$getTAG$p(...)");
    }
}
