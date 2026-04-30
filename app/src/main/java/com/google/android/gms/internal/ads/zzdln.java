package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdln {

    @Nullable
    private zzbif zza;

    public zzdln(zzdky zzdkyVar) {
        this.zza = zzdkyVar;
    }

    @Nullable
    public final synchronized zzbif zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbif zzbifVar) {
        this.zza = zzbifVar;
    }
}
