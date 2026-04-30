package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzhcd extends zzhcb {
    @Override // com.google.android.gms.internal.ads.zzhcb
    public final zzhbz zza(byte[] bArr, int i) throws InvalidKeyException {
        return new zzhcc(bArr, i);
    }

    public zzhcd(byte[] bArr) throws GeneralSecurityException {
        super(bArr);
    }
}
