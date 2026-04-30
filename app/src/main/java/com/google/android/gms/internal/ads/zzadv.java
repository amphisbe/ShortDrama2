package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzadv implements zzaed {
    private final zzdu zza;
    private final zzdu zzb;
    private long zzc;

    @Override // com.google.android.gms.internal.ads.zzaed
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final boolean zzb() {
        return this.zzb.zzd() > 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final zzaeb zzc(long j) {
        zzdu zzduVar = this.zzb;
        if (zzduVar.zzd() == 0) {
            zzaee zzaeeVar = zzaee.zza;
            return new zzaeb(zzaeeVar, zzaeeVar);
        }
        int iZzn = zzep.zzn(zzduVar, j, true, true);
        long jZzc = zzduVar.zzc(iZzn);
        zzdu zzduVar2 = this.zza;
        zzaee zzaeeVar2 = new zzaee(jZzc, zzduVar2.zzc(iZzn));
        if (zzaeeVar2.zzb == j || iZzn == zzduVar.zzd() - 1) {
            return new zzaeb(zzaeeVar2, zzaeeVar2);
        }
        int i = iZzn + 1;
        return new zzaeb(zzaeeVar2, new zzaee(zzduVar.zzc(i), zzduVar2.zzc(i)));
    }

    public zzadv(long[] jArr, long[] jArr2, long j) {
        boolean z;
        int length = jArr.length;
        int length2 = jArr2.length;
        if (length == length2) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zza(z);
        if (length2 > 0 && jArr2[0] > 0) {
            int i = length2 + 1;
            zzdu zzduVar = new zzdu(i);
            this.zza = zzduVar;
            zzdu zzduVar2 = new zzdu(i);
            this.zzb = zzduVar2;
            zzduVar.zza(0L);
            zzduVar2.zza(0L);
        } else {
            this.zza = new zzdu(length2);
            this.zzb = new zzdu(length2);
        }
        this.zza.zzb(jArr);
        this.zzb.zzb(jArr2);
        this.zzc = j;
    }
}
