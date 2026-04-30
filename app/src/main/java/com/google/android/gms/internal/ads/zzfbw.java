package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfbw extends zzfbe {
    @Override // com.google.android.gms.internal.ads.zzfbe
    public final /* bridge */ /* synthetic */ zzcxu zzc(zzcrd zzcrdVar, zzcxx zzcxxVar, zzdeo zzdeoVar) {
        zzcqt zzcqtVarZzk = this.zza.zzk();
        zzcqtVarZzk.zzd(zzcxxVar);
        zzcqtVarZzk.zze(zzdeoVar);
        return zzcqtVarZzk;
    }

    public zzfbw(Context context, Executor executor, zzcjn zzcjnVar, zzfdm zzfdmVar, zzfbu zzfbuVar, zzfgm zzfgmVar, VersionInfoParcel versionInfoParcel) {
        super(context, executor, zzcjnVar, zzfdmVar, zzfbuVar, zzfgmVar, versionInfoParcel);
    }
}
