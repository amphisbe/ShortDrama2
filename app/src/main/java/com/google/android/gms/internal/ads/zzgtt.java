package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
abstract class zzgtt extends zzgtk {
    private List zza;

    public zzgtt(zzgpa zzgpaVar, boolean z) {
        super(zzgpaVar, z, true);
        List listZzb = zzgpaVar.isEmpty() ? Collections.EMPTY_LIST : zzgqe.zzb(zzgpaVar.size());
        for (int i = 0; i < zzgpaVar.size(); i++) {
            listZzb.add(null);
        }
        this.zza = listZzb;
    }

    public abstract Object zzD(List list);

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzw(int i, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i, new zzgts(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzx() {
        List list = this.zza;
        if (list != null) {
            zza(zzD(list));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzA(int i) {
        super.zzA(i);
        this.zza = null;
    }
}
