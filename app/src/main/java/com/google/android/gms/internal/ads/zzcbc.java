package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzcbc {
    final /* synthetic */ zzcbd zza;
    private long zzb;
    private long zzc;

    public final long zza() {
        return this.zzc;
    }

    public final void zzb() {
        this.zzc = this.zza.zzk().elapsedRealtime();
    }

    public final void zzc() {
        this.zzb = this.zza.zzk().elapsedRealtime();
    }

    public final Bundle zzd() {
        Bundle bundle = new Bundle();
        bundle.putLong("topen", this.zzb);
        bundle.putLong("tclose", this.zzc);
        return bundle;
    }

    public zzcbc(zzcbd zzcbdVar) {
        Objects.requireNonNull(zzcbdVar);
        this.zza = zzcbdVar;
        this.zzb = -1L;
        this.zzc = -1L;
    }
}
