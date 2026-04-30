package com.lzx.starrysky.service;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u0011\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lzx/starrysky/service/WifiLockHelper;", "", "<init>", "()V", "mWifiLock", "Landroid/net/wifi/WifiManager$WifiLock;", "Landroid/net/wifi/WifiManager;", "mCellularLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "acquire", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "isWifiConnected", "", "isMobileNetwork", "release", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WifiLockHelper {

    @NotNull
    public static final WifiLockHelper INSTANCE = new WifiLockHelper();

    @Nullable
    private static PowerManager.WakeLock mCellularLock;

    @Nullable
    private static WifiManager.WifiLock mWifiLock;

    private final boolean isMobileNetwork(Context context) {
        NetworkInfo activeNetworkInfo;
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0 && type != 6) {
            return false;
        }
        int subtype = activeNetworkInfo.getSubtype();
        return subtype >= 3 || subtype == 1 || subtype == 2;
    }

    private final boolean isWifiConnected(Context context) {
        NetworkInfo activeNetworkInfo;
        NetworkInfo activeNetworkInfo2;
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1 || (activeNetworkInfo2 = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo2.isAvailable()) ? false : true;
    }

    public final void acquire(@NotNull Context context) {
        PowerManager powerManager;
        WifiManager.WifiLock wifiLock;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isWifiConnected(context) || mWifiLock != null) {
            if (mCellularLock == null && isMobileNetwork(context) && (powerManager = (PowerManager) context.getSystemService(PowerManager.class)) != null) {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "WifiLockHelper Lock_Cellular");
                mCellularLock = wakeLockNewWakeLock;
                if (wakeLockNewWakeLock != null) {
                    wakeLockNewWakeLock.acquire(600000L);
                    return;
                }
                return;
            }
            return;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService(WifiManager.class);
        if (wifiManager != null) {
            mWifiLock = wifiManager.createWifiLock(1, "LockHelper Lock_Wifi");
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                NetworkInfo.DetailedState detailedStateOf = WifiInfo.getDetailedStateOf(connectionInfo.getSupplicantState());
                if ((detailedStateOf == NetworkInfo.DetailedState.CONNECTED || detailedStateOf == NetworkInfo.DetailedState.CONNECTING || detailedStateOf == NetworkInfo.DetailedState.OBTAINING_IPADDR) && (wifiLock = mWifiLock) != null) {
                    wifiLock.acquire();
                }
            }
        }
    }

    public final void release() {
        PowerManager.WakeLock wakeLock;
        WifiManager.WifiLock wifiLock;
        WifiManager.WifiLock wifiLock2 = mWifiLock;
        if (wifiLock2 != null && wifiLock2.isHeld() && (wifiLock = mWifiLock) != null) {
            wifiLock.release();
        }
        mWifiLock = null;
        PowerManager.WakeLock wakeLock2 = mCellularLock;
        if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = mCellularLock) != null) {
            wakeLock.release();
        }
        mCellularLock = null;
    }

    private WifiLockHelper() {
    }
}
