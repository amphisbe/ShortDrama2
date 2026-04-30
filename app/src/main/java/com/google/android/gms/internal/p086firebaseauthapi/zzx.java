package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzx {
    private final zzh zza;
    private final zzad zzb;
    private final int zzc;

    private zzx(zzad zzadVar) {
        this(zzadVar, false, zzl.zza, Integer.MAX_VALUE);
    }

    public static zzx zza(char c) {
        zzj zzjVar = new zzj(c);
        zzy.zza(zzjVar);
        return new zzx(new zzaa(zzjVar));
    }

    private zzx(zzad zzadVar, boolean z, zzh zzhVar, int i) {
        this.zzb = zzadVar;
        this.zza = zzhVar;
        this.zzc = Integer.MAX_VALUE;
    }

    public static zzx zza(String str) {
        zzn zznVarZza = zzt.zza(str);
        if (!zznVarZza.zza("").zzc()) {
            return new zzx(new zzac(zznVarZza));
        }
        throw new IllegalArgumentException(zzag.zza("The pattern may not match the empty string: %s", zznVarZza));
    }

    public final List<String> zza(CharSequence charSequence) {
        zzy.zza(charSequence);
        Iterator<String> itZza = this.zzb.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZza.hasNext()) {
            arrayList.add(itZza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
