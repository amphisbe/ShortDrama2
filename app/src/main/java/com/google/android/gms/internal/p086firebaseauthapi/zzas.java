package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzas<K, V> {
    zzar zza;
    private Object[] zzb;
    private int zzc;

    public zzas() {
        this(4);
    }

    public final zzas<K, V> zza(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        if (iterable instanceof Collection) {
            zza(this.zzc + ((Collection) iterable).size());
        }
        for (Map.Entry<? extends K, ? extends V> entry : iterable) {
            K key = entry.getKey();
            V value = entry.getValue();
            zza(this.zzc + 1);
            zzai.zza(key, value);
            Object[] objArr = this.zzb;
            int i = this.zzc;
            objArr[i * 2] = key;
            objArr[(i * 2) + 1] = value;
            this.zzc = i + 1;
        }
        return this;
    }

    public zzas(int i) {
        this.zzb = new Object[i * 2];
        this.zzc = 0;
    }

    public final zzap<K, V> zza() {
        zzar zzarVar = this.zza;
        if (zzarVar == null) {
            zzaw zzawVarZza = zzaw.zza(this.zzc, this.zzb, this);
            zzar zzarVar2 = this.zza;
            if (zzarVar2 == null) {
                return zzawVarZza;
            }
            throw zzarVar2.zza();
        }
        throw zzarVar.zza();
    }

    private final void zza(int i) {
        int i2 = i << 1;
        Object[] objArr = this.zzb;
        if (i2 > objArr.length) {
            this.zzb = Arrays.copyOf(objArr, zzam.zza(objArr.length, i2));
        }
    }
}
