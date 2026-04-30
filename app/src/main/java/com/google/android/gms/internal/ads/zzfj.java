package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzfj {
    public final zzgpe zza;
    public final zzfc zzb;

    @Nullable
    public final zzfe zzc;

    @Nullable
    public final zzfi zzd;

    public zzfj(zzfa zzfaVar, @Nullable List list, zzfc zzfcVar, @Nullable zzfe zzfeVar, @Nullable zzfi zzfiVar) {
        zzgpe zzgpeVarZzi;
        if (list != null) {
            zzgpeVarZzi = zzgpe.zzq(list);
        } else {
            zzgpeVarZzi = zzgpe.zzi();
        }
        this.zza = zzgpeVarZzi;
        this.zzb = zzfcVar;
        this.zzc = zzfeVar;
        this.zzd = zzfiVar;
    }
}
