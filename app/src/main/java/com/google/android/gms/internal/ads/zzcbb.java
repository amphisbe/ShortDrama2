package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzcbb {
    public final com.google.common.util.concurrent.lL zza(Context context, int i) {
        zzcca zzccaVar = new zzcca();
        com.google.android.gms.ads.internal.client.zzbb.zza();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzy(context)) {
            zzcbv.zza.execute(new zzcba(this, context, zzccaVar));
        }
        return zzccaVar;
    }
}
