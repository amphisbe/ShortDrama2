package com.inmobi.media;

import android.os.Build;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Xd {
    public TelemetryConfig a;

    public final void a(C2157d1 c2157d1) {
        if (Build.VERSION.SDK_INT < 30 || c2157d1 == null || c2157d1.g != 6) {
            return;
        }
        a("ANREvent", c2157d1);
    }

    public Xd(TelemetryConfig telemetryConfig) {
        Intrinsics.checkNotNullParameter(telemetryConfig, "telemetryConfig");
        this.a = telemetryConfig;
    }

    public final void a(String str, T5 t5) {
        if (this.a.getPriorityEventsList().contains(str) && t5 != null && Ie.a(t5)) {
            Pd.b(str, new LinkedHashMap(), Td.a);
        }
    }
}
