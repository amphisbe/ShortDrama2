package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzfzl {
    private final zzifb zza;
    private final zzifb zzb;
    private final ExecutorService zzc;
    private final zzifb zzd;
    private com.google.common.util.concurrent.lL zze = null;

    public zzfzl(zzifb zzifbVar, zzifb zzifbVar2, ExecutorService executorService, zzifb zzifbVar3) {
        this.zza = zzifbVar;
        this.zzb = zzifbVar2;
        this.zzc = executorService;
        this.zzd = zzifbVar3;
    }

    public final synchronized com.google.common.util.concurrent.lL zza() {
        try {
            com.google.common.util.concurrent.lL lLVar = this.zze;
            if (lLVar != null) {
                return lLVar;
            }
            Set set = (Set) this.zzb.zzb();
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzfzj) it.next()).zza());
            }
            zzgjd zzgjdVar = (zzgjd) this.zzd.zzb();
            com.google.common.util.concurrent.lL lLVarZzk = zzgui.zzk(zzgui.zzm(arrayList), zzfzk.zza, this.zzc);
            zzgjdVar.zze(2, lLVarZzk);
            this.zze = lLVarZzk;
            Iterator it2 = ((Set) this.zza.zzb()).iterator();
            while (it2.hasNext()) {
                ((zzfzj) it2.next()).zza();
            }
            com.google.common.util.concurrent.lL lLVar2 = this.zze;
            if (lLVar2 != null) {
                return lLVar2;
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized com.google.common.util.concurrent.lL zzb() {
        com.google.common.util.concurrent.lL lLVar;
        lLVar = this.zze;
        if (lLVar == null) {
            throw null;
        }
        return lLVar;
    }
}
