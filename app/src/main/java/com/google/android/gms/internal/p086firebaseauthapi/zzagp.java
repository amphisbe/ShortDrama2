package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzagp {
    private final String zza;
    private final zzaia zzb;

    public final zzaia zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    public zzagp(String str, zzaia zzaiaVar) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = (zzaia) Preconditions.checkNotNull(zzaiaVar);
    }
}
