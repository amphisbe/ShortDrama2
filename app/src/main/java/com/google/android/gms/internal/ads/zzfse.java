package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@VisibleForTesting
final class zzfse implements zzfsh {
    private static final zzauz zza;

    @Override // com.google.android.gms.internal.ads.zzfsh
    public final zzauz zza() {
        return zza;
    }

    static {
        zzauc zzaucVarZzj = zzauz.zzj();
        zzaucVarZzj.zzo(ExifInterface.LONGITUDE_EAST);
        zza = (zzauz) zzaucVarZzj.zzbu();
    }
}
