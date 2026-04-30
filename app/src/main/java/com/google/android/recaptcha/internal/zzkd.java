package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzkd {
    static final zzkd zza = new zzkd(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private final Map zzd;

    public zzkd() {
        this.zzd = new HashMap();
    }

    public zzkd(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }

    public final zzkq zza(zzlx zzlxVar, int i) {
        return (zzkq) this.zzd.get(new zzkc(zzlxVar, i));
    }
}
