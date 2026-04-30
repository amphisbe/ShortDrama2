package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
abstract class zzifd implements zzifh {
    private final Map zza;

    public final Map zza() {
        return this.zza;
    }

    public zzifd(Map map) {
        this.zza = Collections.unmodifiableMap(map);
    }
}
