package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final /* synthetic */ class zzecu implements zzgtq {
    static final /* synthetic */ zzecu zza = new zzecu();

    private /* synthetic */ zzecu() {
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
        Throwable cause = (ExecutionException) obj;
        if (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return zzgui.zzc(cause);
    }
}
