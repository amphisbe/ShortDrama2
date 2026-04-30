package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.google.android.exoplayer2.util.Log;
import com.tapjoy.TJDeviceNetworkKt;

/* JADX INFO: renamed from: com.google.android.exoplayer2.丨ll丨I11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class llI11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f26361I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WifiManager f26362IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public WifiManager.WifiLock f26363ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f6288IL;

    public final void I1I() {
        WifiManager.WifiLock wifiLock = this.f26363ILil;
        if (wifiLock == null) {
            return;
        }
        if (this.f26361I1I && this.f6288IL) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void IL1Iii(boolean z) {
        if (z && this.f26363ILil == null) {
            WifiManager wifiManager = this.f26362IL1Iii;
            if (wifiManager == null) {
                Log.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f26363ILil = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f26361I1I = z;
        I1I();
    }

    public void ILil(boolean z) {
        this.f6288IL = z;
        I1I();
    }

    public llI11I(Context context) {
        this.f26362IL1Iii = (WifiManager) context.getApplicationContext().getSystemService(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI);
    }
}
