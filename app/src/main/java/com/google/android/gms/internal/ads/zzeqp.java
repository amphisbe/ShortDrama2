package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzeqp implements zzeya {
    private final Set zza;

    public zzeqp(Set set) {
        this.zza = set;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final com.google.common.util.concurrent.lL zza() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return zzgui.zza(new zzeqo(arrayList, null));
    }
}
