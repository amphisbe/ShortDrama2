package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2122b0 extends Lambda implements Function0 {
    public final /* synthetic */ C2156d0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2122b0(C2156d0 c2156d0) {
        super(0);
        this.a = c2156d0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C2156d0 c2156d0 = this.a;
        c2156d0.getClass();
        Intrinsics.checkNotNullParameter("AdQualityBeaconExecutor", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("beacon handler execute", "message");
        c2156d0.b.set(true);
        ScheduledExecutorService scheduledExecutorService = C2189f0.a;
        Lazy lazy = Nc.a;
        int iA = T1.a((C2205g0) lazy.getValue(), null, null, 63);
        C2205g0 c2205g0 = (C2205g0) lazy.getValue();
        c2205g0.getClass();
        List<AdQualityResult> listA = T1.a(c2205g0, null, null, null, null, null, Integer.valueOf(iA), 31);
        if (listA.isEmpty()) {
            listA = CollectionsKt.emptyList();
        }
        for (AdQualityResult adQualityResult : listA) {
            if (adQualityResult != null) {
                AdConfig adConfig = c2156d0.a;
                C2498y6 c2498y6 = new C2498y6(adQualityResult, new C2442ue(adConfig.getIncludeIds()), adConfig.getAdQuality());
                C2139c0 onBeaconHit = new C2139c0(c2156d0, adQualityResult);
                Intrinsics.checkNotNullParameter(onBeaconHit, "onBeaconHit");
                Intrinsics.checkNotNullParameter("JsonBeaconRequest", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("hitBeacon", "message");
                c2498y6.f();
                C2424tc retryPolicy = new C2424tc(c2498y6.z.getMaxRetries(), c2498y6.z.getRetryInterval());
                Intrinsics.checkNotNullParameter(retryPolicy, "retryPolicy");
                c2498y6.w = retryPolicy;
                c2498y6.a(new C2482x6(onBeaconHit));
            }
        }
        c2156d0.c.set(true);
        return Unit.INSTANCE;
    }
}
