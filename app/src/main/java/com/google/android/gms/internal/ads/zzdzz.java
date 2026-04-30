package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final /* synthetic */ class zzdzz implements zzgtq {
    static final /* synthetic */ zzdzz zza = new zzdzz();

    private /* synthetic */ zzdzz() {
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
