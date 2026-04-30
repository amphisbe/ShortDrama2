package com.google.android.gms.internal.ads;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class zzaei extends zzado {
    private final long zza;

    @Override // com.google.android.gms.internal.ads.zzado, com.google.android.gms.internal.ads.zzadb
    public final long zzm() {
        return super.zzm() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzado, com.google.android.gms.internal.ads.zzadb
    public final long zzn() {
        return super.zzn() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzado, com.google.android.gms.internal.ads.zzadb
    public final long zzo() {
        return super.zzo() - this.zza;
    }

    public zzaei(zzadb zzadbVar, long j) {
        boolean z;
        super(zzadbVar);
        if (zzadbVar.zzn() >= j) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zza(z);
        this.zza = j;
    }
}
