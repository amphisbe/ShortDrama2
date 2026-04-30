package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzgwp {
    public static byte[] zza(zzgwj zzgwjVar) throws GeneralSecurityException {
        return ((zzhfx) zzhfb.zza().zzk(zzgwjVar, zzhfx.class)).zzc().zzaN();
    }

    public static zzgwj zzb(byte[] bArr) throws GeneralSecurityException {
        try {
            zzhla zzhlaVarZzd = zzhla.zzd(bArr, zzhvy.zza());
            zzhfb zzhfbVarZza = zzhfb.zza();
            zzhfx zzhfxVarZzb = zzhfx.zzb(zzhlaVarZzd);
            if (!zzhfbVarZza.zzi(zzhfxVarZzb)) {
                return new zzhej(zzhfxVarZzb);
            }
            return zzhfbVarZza.zzj(zzhfxVarZzb);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }
}
