package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Ka {
    public final Ja a;

    public Ka(AdConfig.PingsV2Config pingsV2Config) {
        Intrinsics.checkNotNullParameter(pingsV2Config, "pingsV2Config");
        this.a = pingsV2Config.getEnableOkhttp() ? new C2199fa(pingsV2Config) : new T6(pingsV2Config);
    }

    public final Da a(C2518za ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        Ja ja = this.a;
        Object objA = ja != null ? ja.a(ping) : null;
        if (objA instanceof O9) {
            O9 o9 = (O9) objA;
            String str = ping.a;
            o9.a();
            o9.b();
            return new Da(ping, o9.a(), o9.b());
        }
        if (!(objA instanceof P9)) {
            EnumC2321n4[] enumC2321n4Arr = EnumC2321n4.a;
            return new Da(ping, -106, "Ping response is unknown");
        }
        P9 p9 = (P9) objA;
        String str2 = ping.a;
        p9.getClass();
        Integer num = p9.c;
        int iIntValue = num != null ? num.intValue() : 0;
        I9 i9 = p9.d;
        return new Da(ping, iIntValue, i9 != null ? i9.b : null);
    }
}
