package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
abstract class zzhcb {
    private final zzhbz zza;
    private final zzhbz zzb;

    public abstract zzhbz zza(byte[] bArr, int i) throws InvalidKeyException;

    public zzhcb(byte[] bArr) throws GeneralSecurityException {
        if (zzhcy.zza(1)) {
            this.zza = zza(bArr, 1);
            this.zzb = zza(bArr, 0);
            return;
        }
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public final byte[] zzb(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int i2;
        if (byteBuffer.remaining() >= 16) {
            int iPosition = byteBuffer.position();
            byte[] bArr3 = new byte[16];
            byteBuffer.position(byteBuffer.limit() - 16);
            byteBuffer.get(bArr3);
            byteBuffer.position(iPosition);
            byteBuffer.limit(byteBuffer.limit() - 16);
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            try {
                byte[] bArr4 = new byte[32];
                this.zzb.zzd(bArr, 0).get(bArr4);
                int length = bArr2.length;
                int i3 = length & 15;
                if (i3 == 0) {
                    i = length;
                } else {
                    i = (length + 16) - i3;
                }
                int iRemaining = byteBuffer.remaining();
                int i4 = iRemaining % 16;
                if (i4 == 0) {
                    i2 = iRemaining;
                } else {
                    i2 = (iRemaining + 16) - i4;
                }
                int i5 = i2 + i;
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(i5 + 16).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.put(bArr2);
                byteBufferOrder.position(i);
                byteBufferOrder.put(byteBuffer);
                byteBufferOrder.position(i5);
                byteBufferOrder.putLong(length);
                byteBufferOrder.putLong(iRemaining);
                if (MessageDigest.isEqual(zzhcf.zza(bArr4, byteBufferOrder.array()), bArr3)) {
                    byteBuffer.position(iPosition);
                    return this.zza.zzc(bArr, byteBuffer);
                }
                throw new GeneralSecurityException("invalid MAC");
            } catch (GeneralSecurityException e) {
                throw new AEADBadTagException(e.toString());
            }
        }
        throw new GeneralSecurityException("ciphertext too short");
    }
}
