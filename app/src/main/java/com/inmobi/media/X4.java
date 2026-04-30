package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class X4 extends Ra {
    public final int p;

    /* JADX WARN: Illegal instructions before constructor call */
    public X4(AdConfig.ViewabilityConfig viewabilityConfig, byte b, InterfaceC2513z5 interfaceC2513z5) {
        P4 visibilityChecker = S4.k;
        Intrinsics.checkNotNullParameter(visibilityChecker, "visibilityChecker");
        super(visibilityChecker, viewabilityConfig, b, interfaceC2513z5);
        this.p = 1000;
    }

    @Override // com.inmobi.media.Ra, com.inmobi.media.lf
    public int c() {
        AdConfig.ViewabilityConfig viewabilityConfig = this.n;
        return viewabilityConfig != null ? viewabilityConfig.getWebVisibilityThrottleMillis() : this.p;
    }
}
