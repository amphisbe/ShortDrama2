package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzaxf extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzaxg zza;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        synchronized (zzaxg.class) {
            this.zza.zzd(networkCapabilities);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        synchronized (zzaxg.class) {
            this.zza.zzd(null);
        }
    }

    public zzaxf(zzaxg zzaxgVar) {
        Objects.requireNonNull(zzaxgVar);
        this.zza = zzaxgVar;
    }
}
