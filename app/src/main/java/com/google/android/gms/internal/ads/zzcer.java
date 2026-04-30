package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzcer extends zzarb {
    static final zzcer zzb = new zzcer();

    @Override // com.google.android.gms.internal.ads.zzarb
    public final zzarf zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzarh() : "mvhd".equals(str) ? new zzari() : new zzarj(str);
    }
}
