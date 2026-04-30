package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzifs {
    private final List zza;
    private final List zzb;

    public final zzifs zza(zzifq zzifqVar) {
        this.zza.add(zzifqVar);
        return this;
    }

    public final zzifs zzb(zzifq zzifqVar) {
        this.zzb.add(zzifqVar);
        return this;
    }

    public final zzift zzc() {
        return new zzift(this.zza, this.zzb, null);
    }

    public /* synthetic */ zzifs(int i, int i2, zzifr zzifrVar) {
        this.zza = zzife.zza(i);
        this.zzb = zzife.zza(i2);
    }
}
