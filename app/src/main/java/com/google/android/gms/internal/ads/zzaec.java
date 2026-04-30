package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class zzaec implements zzaed {
    private final long zza;
    private final zzaeb zzb;

    @Override // com.google.android.gms.internal.ads.zzaed
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzaed
    public final zzaeb zzc(long j) {
        return this.zzb;
    }

    public zzaec(long j, long j2) {
        zzaee zzaeeVar;
        this.zza = j;
        if (j2 == 0) {
            zzaeeVar = zzaee.zza;
        } else {
            zzaeeVar = new zzaee(0L, j2);
        }
        this.zzb = new zzaeb(zzaeeVar, zzaeeVar);
    }
}
