package com.google.android.recaptcha.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhm extends zzhn implements Serializable {
    final byte[] zza;

    @Override // com.google.android.recaptcha.internal.zzhn
    public final int zza() {
        byte[] bArr = this.zza;
        int length = bArr.length;
        if (length >= 4) {
            return ((bArr[1] & 255) << 8) | (bArr[0] & 255) | ((bArr[2] & 255) << 16) | ((bArr[3] & 255) << 24);
        }
        throw new IllegalStateException(zzha.zza("HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(length)));
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final int zzb() {
        return this.zza.length * 8;
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final byte[] zze() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final byte[] zzd() {
        return (byte[]) this.zza.clone();
    }

    public zzhm(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.recaptcha.internal.zzhn
    public final boolean zzc(zzhn zzhnVar) {
        boolean z;
        if (this.zza.length != zzhnVar.zze().length) {
            return false;
        }
        boolean z2 = true;
        int i = 0;
        while (true) {
            byte[] bArr = this.zza;
            if (i < bArr.length) {
                if (bArr[i] == zzhnVar.zze()[i]) {
                    z = true;
                } else {
                    z = false;
                }
                z2 &= z;
                i++;
            } else {
                return z2;
            }
        }
    }
}
