package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzys {
    public final int zza;
    public final zzlq[] zzb;
    public final zzyk[] zzc;
    public final zzbn zzd;

    @Nullable
    public final Object zze;

    public final boolean zzb(@Nullable zzys zzysVar, int i) {
        return zzysVar != null && Objects.equals(this.zzb[i], zzysVar.zzb[i]) && Objects.equals(this.zzc[i], zzysVar.zzc[i]);
    }

    public final boolean zza(int i) {
        return this.zzb[i] != null;
    }

    public zzys(zzlq[] zzlqVarArr, zzyk[] zzykVarArr, zzbn zzbnVar, @Nullable Object obj) {
        boolean z;
        int length = zzlqVarArr.length;
        if (length == zzykVarArr.length) {
            z = true;
        } else {
            z = false;
        }
        zzgmd.zza(z);
        this.zzb = zzlqVarArr;
        this.zzc = (zzyk[]) zzykVarArr.clone();
        this.zzd = zzbnVar;
        this.zze = obj;
        this.zza = length;
    }
}
