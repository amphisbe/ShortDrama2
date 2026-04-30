package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class U5 {
    public final Pc a;
    public final Pc b;
    public final Pc c;
    public final Pc d;

    public U5(CrashConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = new Pc(config.getCrashConfig().getSamplingPercent());
        this.b = new Pc(config.getCatchConfig().getSamplingPercent());
        this.c = new Pc(config.getAnr().getWatchdog().getSamplingPercent());
        this.d = new Pc(config.getAnr().getAppExitReason().getSamplingPercent());
    }
}
