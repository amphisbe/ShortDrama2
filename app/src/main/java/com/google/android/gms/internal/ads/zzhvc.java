package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhvc extends zzhvg {
    private final int zzc;
    private final int zzd;

    @Override // com.google.android.gms.internal.ads.zzhvg, com.google.android.gms.internal.ads.zzhvi
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhvg
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhvg, com.google.android.gms.internal.ads.zzhvi
    public final byte zza(int i) {
        zzhvi.zzz(i, this.zzd);
        return ((zzhvg) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.ads.zzhvg, com.google.android.gms.internal.ads.zzhvi
    public final byte zzb(int i) {
        return ((zzhvg) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.ads.zzhvg, com.google.android.gms.internal.ads.zzhvi
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzhvg) this).zza, this.zzc + i, bArr, i2, i3);
    }

    public zzhvc(byte[] bArr, int i, int i2) {
        super(bArr);
        zzhvi.zzA(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }
}
