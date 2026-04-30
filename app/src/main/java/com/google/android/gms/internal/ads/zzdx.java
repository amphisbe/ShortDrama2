package com.google.android.gms.internal.ads;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzdx extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    private final zzee zza;

    public zzdx(zzee zzeeVar) {
        this.zza = zzeeVar;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        boolean z;
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        int i = 5;
        if (overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5) {
            z = true;
        } else {
            z = false;
        }
        zzee zzeeVar = this.zza;
        if (true == z) {
            i = 10;
        }
        zzeeVar.zze(i);
    }
}
