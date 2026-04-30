package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzbxq {
    private final WeakHashMap zza = new WeakHashMap();

    public final /* synthetic */ WeakHashMap zzb() {
        return this.zza;
    }

    public final Future zza(Context context) {
        return zzcbv.zza.zzc(new zzbxo(this, context));
    }
}
