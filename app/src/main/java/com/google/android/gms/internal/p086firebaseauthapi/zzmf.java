package com.google.android.gms.internal.p086firebaseauthapi;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzmf implements zzcd {
    private static final Object zza = new Object();

    @RequiresApi(23)
    public zzmf() throws GeneralSecurityException {
        this(new zza());
    }

    public static /* synthetic */ boolean zza() {
        return true;
    }

    public static final class zza {
        @RequiresApi(23)
        public zza() {
            zzmf.zza();
        }
    }

    private zzmf(zza zzaVar) {
    }

    @RequiresApi(23)
    public static boolean zzc(String str) throws GeneralSecurityException {
        synchronized (zza) {
            try {
                String strZza = zzzb.zza("android-keystore://", str);
                if (zzme.zzb(strZza)) {
                    return false;
                }
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strZza, 3).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build();
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(keyGenParameterSpecBuild);
                keyGenerator.generateKey();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzcd
    public final zzbg zza(String str) throws GeneralSecurityException {
        zzmg zzmgVar;
        try {
            synchronized (zza) {
                try {
                    zzmgVar = new zzmg(zzzb.zza("android-keystore://", str));
                    byte[] bArrZza = zzpe.zza(10);
                    byte[] bArr = new byte[0];
                    if (!Arrays.equals(bArrZza, zzmgVar.zza(zzmgVar.zzb(bArrZza, bArr), bArr))) {
                        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzmgVar;
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzcd
    @RequiresApi(23)
    public final boolean zzb(String str) {
        return str.toLowerCase(Locale.US).startsWith("android-keystore://");
    }
}
