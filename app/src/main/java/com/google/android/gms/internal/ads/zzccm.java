package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzccm implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzccv zzb;

    public zzccm(zzccv zzccvVar, MediaPlayer mediaPlayer) {
        this.zza = mediaPlayer;
        Objects.requireNonNull(zzccvVar);
        this.zzb = zzccvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzccv zzccvVar = this.zzb;
        zzccvVar.zzs(this.zza);
        if (zzccvVar.zzt() != null) {
            zzccvVar.zzt().zzb();
        }
    }
}
