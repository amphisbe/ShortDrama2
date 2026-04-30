package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzfqu {
    private final zzfpv zza;
    private final ArrayList zzb;

    public final zzfpv zzb() {
        return this.zza;
    }

    public final ArrayList zzc() {
        return this.zzb;
    }

    public final void zza(String str) {
        this.zzb.add(str);
    }

    public zzfqu(zzfpv zzfpvVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.zzb = arrayList;
        this.zza = zzfpvVar;
        arrayList.add(str);
    }
}
