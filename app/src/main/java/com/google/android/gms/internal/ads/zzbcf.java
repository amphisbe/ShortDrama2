package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzbcf implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbbv zzbbvVar = (zzbbv) obj;
        zzbbv zzbbvVar2 = (zzbbv) obj2;
        if (zzbbvVar.zzb() < zzbbvVar2.zzb()) {
            return -1;
        }
        if (zzbbvVar.zzb() > zzbbvVar2.zzb()) {
            return 1;
        }
        if (zzbbvVar.zza() < zzbbvVar2.zza()) {
            return -1;
        }
        if (zzbbvVar.zza() > zzbbvVar2.zza()) {
            return 1;
        }
        float fZzd = (zzbbvVar.zzd() - zzbbvVar.zzb()) * (zzbbvVar.zzc() - zzbbvVar.zza());
        float fZzd2 = (zzbbvVar2.zzd() - zzbbvVar2.zzb()) * (zzbbvVar2.zzc() - zzbbvVar2.zza());
        if (fZzd > fZzd2) {
            return -1;
        }
        return fZzd < fZzd2 ? 1 : 0;
    }

    public zzbcf(zzbcg zzbcgVar) {
        Objects.requireNonNull(zzbcgVar);
    }
}
