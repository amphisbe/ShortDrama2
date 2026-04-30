package com.google.android.gms.internal.cast;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@MainThread
public final class zzv {
    private final zzg zza;
    private final zzaf zzb;
    private final String zzc;

    @Nullable
    private zzx zzd;
    private final zzs zze = new zzs(this, null);

    public zzv(zzg zzgVar, zzaf zzafVar, String str) {
        this.zza = zzgVar;
        this.zzb = zzafVar;
        this.zzc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzx zzg() {
        if (this.zzd == null) {
            zzx zzxVarZza = zzx.zza(this.zza, this.zzc);
            this.zzd = zzxVarZza;
            zzxVarZza.zzh(1);
        }
        return this.zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzh() {
        zzx zzxVar = this.zzd;
        if (zzxVar != null) {
            zzxVar.zze();
            this.zzd = null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzf(zzv zzvVar, zzz zzzVar) {
        if (zzzVar.zzc() == 2 && zzvVar.zzd != null) {
            zzvVar.zzh();
        }
        if (zzzVar.zzc() == 2) {
            zzvVar.zzd = zzx.zza(zzvVar.zza, zzvVar.zzc);
        } else {
            zzvVar.zzd = zzvVar.zzg();
        }
        ((zzx) Preconditions.checkNotNull(zzvVar.zzd)).zzc(zzzVar);
    }
}
