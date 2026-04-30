package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zzf implements zzbb {
    protected final zzbe zza = new zzbe();

    public abstract void zzc(int i, long j, int i2, boolean z);

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zza() {
        if (zzh() == 3 && zzk() && zzi() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzb(long j) {
        zzc(zzs(), j, 5, false);
    }
}
