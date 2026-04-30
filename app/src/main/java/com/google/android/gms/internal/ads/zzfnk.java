package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzfnk extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzfnm zza;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.zza.zzk(true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.zza.zzk(false);
    }

    public zzfnk(zzfnm zzfnmVar) {
        Objects.requireNonNull(zzfnmVar);
        this.zza = zzfnmVar;
    }
}
