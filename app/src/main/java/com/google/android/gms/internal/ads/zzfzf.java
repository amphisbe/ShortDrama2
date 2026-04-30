package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzfzf implements zzfzg {
    private final zzhxz zza;

    public zzfzf(zzhxz zzhxzVar) {
        this.zza = zzhxzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfzg
    public final /* synthetic */ Object zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfzg
    public final /* synthetic */ void zza(Object obj, OutputStream outputStream) throws IOException {
        ((zzhxz) obj).zzaO(outputStream);
    }

    @Override // com.google.android.gms.internal.ads.zzfzg
    public final /* bridge */ /* synthetic */ Object zzb(InputStream inputStream) {
        try {
            return (zzhxz) this.zza.zzbd().zza(inputStream, zzhvy.zza());
        } catch (zzhxd e) {
            throw new zzfzc("Cannot read proto.", e);
        }
    }
}
