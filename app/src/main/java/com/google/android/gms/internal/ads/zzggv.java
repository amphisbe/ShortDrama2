package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzggv implements zzggu {
    private final zzfyz zza;
    private final zzfyz zzb;
    private final zzifb zzc;
    private final zzgjd zzd;

    public zzggv(zzfyz zzfyzVar, zzfyz zzfyzVar2, zzifb zzifbVar, zzgjd zzgjdVar) {
        this.zza = zzfyzVar;
        this.zzb = zzfyzVar2;
        this.zzc = zzifbVar;
        this.zzd = zzgjdVar;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final com.google.common.util.concurrent.lL zza() {
        com.google.common.util.concurrent.lL lLVarZzb = this.zza.zzb();
        this.zzd.zze(15302, lLVarZzb);
        return lLVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final com.google.common.util.concurrent.lL zzb(zzgaa zzgaaVar) {
        com.google.common.util.concurrent.lL lLVarZzc = this.zza.zzc(zzgaaVar);
        this.zzd.zze(15303, lLVarZzc);
        return lLVarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final com.google.common.util.concurrent.lL zzc() {
        com.google.common.util.concurrent.lL lLVarZzb = this.zzb.zzb();
        this.zzd.zze(15304, lLVarZzb);
        return lLVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final com.google.common.util.concurrent.lL zzd(byte[] bArr) {
        com.google.common.util.concurrent.lL lLVarZzc = this.zzb.zzc(bArr);
        this.zzd.zze(15305, lLVarZzc);
        return lLVarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final File zze() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final com.google.common.util.concurrent.lL zzf(byte[] bArr) {
        com.google.common.util.concurrent.lL lLVarZzc = ((zzfyz) this.zzc.zzb()).zzc(bArr);
        this.zzd.zze(15307, lLVarZzc);
        return lLVarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzggu
    public final File zzg() {
        return ((zzfyz) this.zzc.zzb()).zza();
    }
}
