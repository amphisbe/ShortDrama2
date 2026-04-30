package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
class zzgoy extends zzgoz {
    Object[] zza;
    int zzb;
    boolean zzc;

    public final void zzb(Object[] objArr, int i) {
        zzgqx.zza(objArr, 2);
        zzf(2);
        System.arraycopy(objArr, 0, this.zza, this.zzb, 2);
        this.zzb += 2;
    }

    @Override // com.google.android.gms.internal.ads.zzgoz
    public /* bridge */ /* synthetic */ zzgoz zzd(Object obj) {
        throw null;
    }

    private final void zzf(int i) {
        int length = this.zza.length;
        int iZze = zzgoz.zze(length, this.zzb + i);
        if (iZze > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZze);
            this.zzc = false;
        }
    }

    public final zzgoz zzc(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            zzf(collection.size());
            if (collection instanceof zzgpa) {
                this.zzb = ((zzgpa) collection).zzg(this.zza, this.zzb);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzd(it.next());
        }
        return this;
    }

    public zzgoy(int i) {
        zzgoc.zzb(i, "initialCapacity");
        this.zza = new Object[i];
        this.zzb = 0;
    }

    public final zzgoy zza(Object obj) {
        obj.getClass();
        zzf(1);
        Object[] objArr = this.zza;
        int i = this.zzb;
        this.zzb = i + 1;
        objArr[i] = obj;
        return this;
    }
}
