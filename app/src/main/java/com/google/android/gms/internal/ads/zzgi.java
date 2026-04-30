package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzgi implements zzga {

    @Nullable
    private zzgz zzb;

    @Nullable
    private String zzc;
    private boolean zzf;
    private final zzgt zza = new zzgt();
    private int zzd = 8000;
    private int zze = 8000;

    public final zzgi zzb(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final zzgi zzc(int i) {
        this.zzd = i;
        return this;
    }

    public final zzgi zzd(int i) {
        this.zze = i;
        return this;
    }

    public final zzgi zze(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzgi zzf(@Nullable zzgz zzgzVar) {
        this.zzb = zzgzVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzga
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzgm zza() {
        zzgm zzgmVar = new zzgm(this.zzc, this.zzd, this.zze, this.zzf, false, this.zza, null, false, null);
        zzgz zzgzVar = this.zzb;
        if (zzgzVar != null) {
            zzgmVar.zze(zzgzVar);
        }
        return zzgmVar;
    }
}
