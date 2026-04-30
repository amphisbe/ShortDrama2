package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgtr extends zzgtt {
    public zzgtr(zzgpa zzgpaVar, boolean z) {
        super(zzgpaVar, z);
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzgtt
    public final /* bridge */ /* synthetic */ Object zzD(List list) {
        Object obj;
        ArrayList arrayListZzb = zzgqe.zzb(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgts zzgtsVar = (zzgts) it.next();
            if (zzgtsVar != null) {
                obj = zzgtsVar.zza;
            } else {
                obj = null;
            }
            arrayListZzb.add(obj);
        }
        return Collections.unmodifiableList(arrayListZzb);
    }
}
