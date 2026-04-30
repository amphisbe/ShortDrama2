package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzph extends BroadcastReceiver {
    final /* synthetic */ zzpj zza;

    public /* synthetic */ zzph(zzpj zzpjVar, byte[] bArr) {
        Objects.requireNonNull(zzpjVar);
        this.zza = zzpjVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!isInitialStickyBroadcast()) {
            zzpj zzpjVar = this.zza;
            zzpjVar.zzf(zzpe.zzb(context, intent, zzpjVar.zzj(), zzpjVar.zzh()));
        }
    }
}
