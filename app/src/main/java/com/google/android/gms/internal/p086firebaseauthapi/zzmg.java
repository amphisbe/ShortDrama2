package com.google.android.gms.internal.p086firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzmg implements zzbg {
    private static final String zza = "zzmg";
    private final zzbg zzb;

    private static void zza() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzbg
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return this.zzb.zzb(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException unused) {
            zza();
            return this.zzb.zzb(bArr, bArr2);
        }
    }

    public zzmg(String str) throws GeneralSecurityException, IOException {
        this.zzb = zzme.zza(str);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzbg
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            return this.zzb.zza(bArr, bArr2);
        } catch (BadPaddingException e) {
            throw e;
        } catch (GeneralSecurityException | ProviderException unused) {
            zza();
            return this.zzb.zza(bArr, bArr2);
        }
    }
}
