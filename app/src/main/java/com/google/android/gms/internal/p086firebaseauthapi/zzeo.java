package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzvq;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzeo implements zzbg {
    private static final byte[] zza = new byte[0];
    private static final Set<String> zzb;
    private final String zzc;
    private final zzch zzd;
    private final zzbg zze;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzb = Collections.unmodifiableSet(hashSet);
    }

    public static zzbg zza(zzcw zzcwVar, zzbg zzbgVar) throws GeneralSecurityException {
        try {
            return new zzeo(zzvu.zza(zzcp.zza(zzcwVar), zzajk.zza()), zzbgVar);
        } catch (zzakf e) {
            throw new GeneralSecurityException(e);
        }
    }

    @Deprecated
    private zzeo(zzvu zzvuVar, zzbg zzbgVar) throws GeneralSecurityException {
        if (zzb.contains(zzvuVar.zzf())) {
            this.zzc = zzvuVar.zzf();
            this.zzd = zzcp.zza(((zzvu) ((zzajy) zzvu.zza(zzvuVar).zza(zzws.RAW).zze())).zzk());
            this.zze = zzbgVar;
        } else {
            throw new IllegalArgumentException("Unsupported DEK key type: " + zzvuVar.zzf() + ". Only Tink AEAD key types are supported.");
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzbg
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zzbp zzbpVarZza = zznv.zza().zza(this.zzd, (Integer) null);
        byte[] bArrZzb = this.zze.zzb(((zzpc) zzof.zza().zza(zzbpVarZza, zzpc.class, zzbq.zza())).zzd().zzd(), zza);
        if (bArrZzb.length <= 4096) {
            byte[] bArrZzb2 = ((zzbg) zzoc.zza().zza(zzbpVarZza, zzbg.class)).zzb(bArr, bArr2);
            return ByteBuffer.allocate(bArrZzb.length + 4 + bArrZzb2.length).putInt(bArrZzb.length).put(bArrZzb).put(bArrZzb2).array();
        }
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzbg
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i > 0 && i <= 4096 && i <= bArr.length - 4) {
                byte[] bArr3 = new byte[i];
                byteBufferWrap.get(bArr3, 0, i);
                byte[] bArr4 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
                return ((zzbg) zzoc.zza().zza(zzof.zza().zza(zzpc.zza(this.zzc, zzaip.zza(this.zze.zza(bArr3, zza)), zzvq.zzb.SYMMETRIC, zzws.RAW, null), zzbq.zza()), zzbg.class)).zza(bArr4, bArr2);
            }
            throw new GeneralSecurityException("length of encrypted DEK too large");
        } catch (IndexOutOfBoundsException e) {
            e = e;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e2) {
            e = e2;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e3) {
            e = e3;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
