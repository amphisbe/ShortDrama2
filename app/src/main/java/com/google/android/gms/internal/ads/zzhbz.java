package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
abstract class zzhbz {
    int[] zza;
    private final int zzb;

    public abstract int[] zza(int[] iArr, int i);

    public abstract int zzb();

    public zzhbz(byte[] bArr, int i) throws InvalidKeyException {
        if (bArr.length == 32) {
            this.zza = zzhbx.zzd(bArr);
            this.zzb = i;
            return;
        }
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    public final byte[] zzc(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        if (bArr.length == zzb()) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining / 64;
            for (int i2 = 0; i2 < i + 1; i2++) {
                ByteBuffer byteBufferZzd = zzd(bArr, this.zzb + i2);
                if (i2 == i) {
                    zzhrm.zzc(byteBufferAllocate, byteBuffer, byteBufferZzd, iRemaining % 64);
                } else {
                    zzhrm.zzc(byteBufferAllocate, byteBuffer, byteBufferZzd, 64);
                }
            }
            return byteBufferAllocate.array();
        }
        int iZzb = zzb();
        StringBuilder sb = new StringBuilder(String.valueOf(iZzb).length() + 36);
        sb.append("The nonce length (in bytes) must be ");
        sb.append(iZzb);
        throw new GeneralSecurityException(sb.toString());
    }

    public final ByteBuffer zzd(byte[] bArr, int i) {
        int[] iArrZza = zza(zzhbx.zzd(bArr), i);
        int[] iArr = (int[]) iArrZza.clone();
        zzhbx.zzb(iArr);
        for (int i2 = 0; i2 < 16; i2++) {
            iArrZza[i2] = iArrZza[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrZza, 0, 16);
        return byteBufferOrder;
    }
}
