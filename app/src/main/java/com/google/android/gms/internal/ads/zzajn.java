package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzajn extends zzajw {

    @Nullable
    private zzadn zza;

    @Nullable
    private zzajm zzb;

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final long zzb(zzeg zzegVar) {
        if (zzd(zzegVar.zzi())) {
            int i = (zzegVar.zzi()[2] & 255) >> 4;
            if (i != 6) {
                if (i == 7) {
                    i = 7;
                    zzegVar.zzk(4);
                    zzegVar.zzO();
                }
            } else {
                zzegVar.zzk(4);
                zzegVar.zzO();
            }
            int iZzc = zzadi.zzc(zzegVar, i);
            zzegVar.zzh(0);
            return iZzc;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    public final boolean zzc(zzeg zzegVar, long j, zzaju zzajuVar) {
        byte[] bArrZzi = zzegVar.zzi();
        zzadn zzadnVar = this.zza;
        if (zzadnVar == null) {
            zzadn zzadnVar2 = new zzadn(bArrZzi, 17);
            this.zza = zzadnVar2;
            zzt zztVarZza = zzadnVar2.zzc(Arrays.copyOfRange(bArrZzi, 9, zzegVar.zze()), null).zza();
            zztVarZza.zzl("audio/ogg");
            zzajuVar.zza = zztVarZza.zzM();
            return true;
        }
        if ((bArrZzi[0] & 127) == 3) {
            zzadm zzadmVarZzc = zzadk.zzc(zzegVar);
            zzadn zzadnVarZze = zzadnVar.zze(zzadmVarZzc);
            this.zza = zzadnVarZze;
            this.zzb = new zzajm(zzadnVarZze, zzadmVarZzc);
            return true;
        }
        if (!zzd(bArrZzi)) {
            return true;
        }
        zzajm zzajmVar = this.zzb;
        if (zzajmVar != null) {
            zzajmVar.zzd(j);
            zzajuVar.zzb = this.zzb;
        }
        zzajuVar.zza.getClass();
        return false;
    }
}
