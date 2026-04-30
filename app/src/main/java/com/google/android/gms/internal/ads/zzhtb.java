package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhtb {
    private final zzhsz zza;

    private zzhtb(zzhsz zzhszVar) {
        this.zza = zzhszVar;
    }

    public final int zzd() {
        return this.zza.zzd();
    }

    public static zzhtb zza(byte[] bArr, zzgwn zzgwnVar) {
        return new zzhtb(zzhsz.zza(bArr));
    }

    public static zzhtb zzb(int i) {
        return new zzhtb(zzhsz.zza(zzhfz.zza(i)));
    }

    public final byte[] zzc(zzgwn zzgwnVar) {
        return this.zza.zzc();
    }
}
