package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
abstract class zznr extends zzns {
    private boolean zza;

    public abstract boolean zzc();

    public final void zzam() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzc();
        this.zzg.zzt();
        this.zza = true;
    }

    public final boolean zzan() {
        return this.zza;
    }

    public zznr(zznv zznvVar) {
        super(zznvVar);
        this.zzg.zzu();
    }

    public final void zzal() {
        if (zzan()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }
}
