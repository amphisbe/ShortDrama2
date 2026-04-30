package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Ea implements N2 {
    public final /* synthetic */ Fa a;

    public Ea(Fa fa) {
        this.a = fa;
    }

    @Override // com.inmobi.media.N2
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config instanceof AdConfig) {
            AdConfig.PingsV2Config pingV2 = ((AdConfig) config).getPingV2();
            Fa fa = this.a;
            fa.getClass();
            Intrinsics.checkNotNullParameter(pingV2, "<set-?>");
            fa.f = pingV2;
        }
    }
}
