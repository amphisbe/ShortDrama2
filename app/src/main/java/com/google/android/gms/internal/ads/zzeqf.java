package com.google.android.gms.internal.ads;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final /* synthetic */ class zzeqf implements zzgtq {
    static final /* synthetic */ zzeqf zza = new zzeqf();

    private /* synthetic */ zzeqf() {
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final /* synthetic */ com.google.common.util.concurrent.lL zza(Object obj) {
        return ((Throwable) obj) instanceof TimeoutException ? zzgui.zza(new zzeqi(Integer.toString(17))) : zzgui.zza(new zzeqi(null));
    }
}
