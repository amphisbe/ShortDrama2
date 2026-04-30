package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zzait extends zzaiw {
    private final int zzc;
    private final int zzd;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaiw, com.google.android.gms.internal.p086firebaseauthapi.zzaip
    public final byte zza(int i) {
        int iZzb = zzb();
        if (((iZzb - (i + 1)) | i) >= 0) {
            return this.zzb[this.zzc + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + iZzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaiw, com.google.android.gms.internal.p086firebaseauthapi.zzaip
    public final byte zzb(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaiw, com.google.android.gms.internal.p086firebaseauthapi.zzaip
    public final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaiw
    public final int zze() {
        return this.zzc;
    }

    public zzait(byte[] bArr, int i, int i2) {
        super(bArr);
        zzaip.zza(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaiw, com.google.android.gms.internal.p086firebaseauthapi.zzaip
    public final void zza(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, zze(), bArr, 0, i3);
    }
}
