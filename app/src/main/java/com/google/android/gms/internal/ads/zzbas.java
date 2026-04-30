package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbas extends BroadcastReceiver {
    final /* synthetic */ zzbaw zza;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.zza.zzg(3);
    }

    public zzbas(zzbaw zzbawVar) {
        Objects.requireNonNull(zzbawVar);
        this.zza = zzbawVar;
    }
}
