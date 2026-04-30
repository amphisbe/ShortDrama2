package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.bolts.AppLinks;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class zzfaf {
    private final zzbxj zza;
    private final int zzb;

    public zzfaf(zzbxj zzbxjVar, int i) {
        this.zza = zzbxjVar;
        this.zzb = i;
    }

    public final int zzf() {
        return this.zzb;
    }

    public final String zza() {
        return this.zza.zzd;
    }

    public final String zzb() {
        return zzgmu.zza(this.zza.zza.getString("ms"));
    }

    @Nullable
    public final PackageInfo zzc() {
        return this.zza.zzf;
    }

    public final List zzd() {
        return this.zza.zze;
    }

    public final String zze() {
        return this.zza.zzh;
    }

    public final boolean zzg() {
        return this.zza.zzk;
    }

    public final boolean zzh() {
        return this.zza.zzl;
    }

    public final int zzi() {
        Bundle bundle = this.zza.zza.getBundle(AppLinks.KEY_NAME_EXTRAS);
        if (bundle != null && !bundle.isEmpty()) {
            switch (bundle.getString("query_info_type", "")) {
            }
            return -1;
        }
        return -1;
    }

    public final int zzj() {
        return this.zza.zzo;
    }
}
