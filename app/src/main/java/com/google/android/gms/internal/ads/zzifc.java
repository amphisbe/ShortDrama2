package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class zzifc {
    final LinkedHashMap zza;

    public final zzifc zza(Object obj, zzifq zzifqVar) {
        zzifp.zza(obj, "key");
        zzifp.zza(zzifqVar, "provider");
        this.zza.put(obj, zzifqVar);
        return this;
    }

    public zzifc(int i) {
        this.zza = zzife.zzc(i);
    }
}
