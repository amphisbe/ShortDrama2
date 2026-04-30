package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class T6 implements Ja {
    public T6(AdConfig.PingsV2Config pingsConfig) {
        Intrinsics.checkNotNullParameter(pingsConfig, "pingsConfig");
    }

    @Override // com.inmobi.media.Ja
    public final Object a(C2518za ping) {
        Intrinsics.checkNotNullParameter(ping, "ping");
        N9 mRequest = new N9(ping.a, null);
        HashMap map = new HashMap(ping.c);
        map.put("user-agent", Uc.k());
        mRequest.i.putAll(map);
        mRequest.x = false;
        mRequest.t = false;
        mRequest.u = false;
        mRequest.r = ping.d;
        Intrinsics.checkNotNullParameter(mRequest, "request");
        Intrinsics.checkNotNullParameter(mRequest, "mRequest");
        return mRequest.b();
    }
}
