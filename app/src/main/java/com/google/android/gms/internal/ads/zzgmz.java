package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzgmz {
    public static zzgmv zza(zzgmv zzgmvVar) {
        return ((zzgmvVar instanceof zzgmy) || (zzgmvVar instanceof zzgmw)) ? zzgmvVar : zzgmvVar instanceof Serializable ? new zzgmw(zzgmvVar) : new zzgmy(zzgmvVar);
    }
}
