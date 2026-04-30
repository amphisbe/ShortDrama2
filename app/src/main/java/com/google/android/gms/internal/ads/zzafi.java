package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzafi implements zzacl {
    private final zzadn zza;
    private final int zzb;
    private final zzadh zzc = new zzadh();

    public /* synthetic */ zzafi(zzadn zzadnVar, int i, byte[] bArr) {
        this.zza = zzadnVar;
        this.zzb = i;
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public /* synthetic */ void zzb() {
        I1I.IL1Iii(this);
    }

    private final long zzc(zzadb zzadbVar) throws IOException {
        while (zzadbVar.zzm() < zzadbVar.zzo() - 6) {
            zzadn zzadnVar = this.zza;
            int i = this.zzb;
            zzadh zzadhVar = this.zzc;
            long jZzm = zzadbVar.zzm();
            zzeg zzegVar = new zzeg(17);
            zzadbVar.zzi(zzegVar.zzi(), 0, 2);
            if (zzegVar.zzo() != i) {
                zzadbVar.zzl();
                zzadbVar.zzk((int) (jZzm - zzadbVar.zzn()));
            } else {
                zzegVar.zzf(zzade.zzb(zzadbVar, zzegVar.zzi(), 2, 15) + 2);
                zzadbVar.zzl();
                zzadbVar.zzk((int) (jZzm - zzadbVar.zzn()));
                if (zzadi.zza(zzegVar, zzadnVar, i, zzadhVar)) {
                    break;
                }
            }
            zzadbVar.zzk(1);
        }
        if (zzadbVar.zzm() >= zzadbVar.zzo() - 6) {
            zzadbVar.zzk((int) (zzadbVar.zzo() - zzadbVar.zzm()));
            return this.zza.zzj;
        }
        return this.zzc.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public final zzack zza(zzadb zzadbVar, long j) throws IOException {
        long jZzn = zzadbVar.zzn();
        long jZzc = zzc(zzadbVar);
        long jZzm = zzadbVar.zzm();
        zzadbVar.zzk(Math.max(6, this.zza.zzc));
        long jZzc2 = zzc(zzadbVar);
        long jZzm2 = zzadbVar.zzm();
        if (jZzc <= j && jZzc2 > j) {
            return zzack.zzc(jZzm);
        }
        if (jZzc2 <= j) {
            return zzack.zzb(jZzc2, jZzm2);
        }
        return zzack.zza(jZzc, jZzn);
    }
}
