package com.blankj.utilcode.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class NetworkUtils {

    public interface IL1Iii {
    }

    public static final class NetworkChangedReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public NetworkType f24820IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Set f24821ILil = new HashSet();

        public class I1I implements Runnable {
            public I1I() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkType networkTypeILil = NetworkUtils.ILil();
                if (NetworkChangedReceiver.this.f24820IL1Iii != networkTypeILil) {
                    NetworkChangedReceiver.this.f24820IL1Iii = networkTypeILil;
                    if (networkTypeILil == NetworkType.NETWORK_NO) {
                        Iterator it = NetworkChangedReceiver.this.f24821ILil.iterator();
                        if (it.hasNext()) {
                            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                            throw null;
                        }
                        return;
                    }
                    Iterator it2 = NetworkChangedReceiver.this.f24821ILil.iterator();
                    if (!it2.hasNext()) {
                        return;
                    }
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it2.next());
                    throw null;
                }
            }
        }

        public class IL1Iii implements Runnable {
            public IL1Iii(IL1Iii iL1Iii) {
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = NetworkChangedReceiver.this.f24821ILil.size();
                NetworkChangedReceiver.this.f24821ILil.add(null);
                if (size == 0 && NetworkChangedReceiver.this.f24821ILil.size() == 1) {
                    NetworkChangedReceiver.this.f24820IL1Iii = NetworkUtils.ILil();
                    iIlLiL.IL1Iii().registerReceiver(NetworkChangedReceiver.Ilil(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        }

        public class ILil implements Runnable {
            public ILil(IL1Iii iL1Iii) {
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = NetworkChangedReceiver.this.f24821ILil.size();
                NetworkChangedReceiver.this.f24821ILil.remove(null);
                if (size == 1 && NetworkChangedReceiver.this.f24821ILil.size() == 0) {
                    iIlLiL.IL1Iii().unregisterReceiver(NetworkChangedReceiver.Ilil());
                }
            }
        }

        /* JADX INFO: renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$I丨L, reason: invalid class name */
        public static class IL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public static final NetworkChangedReceiver f24822IL1Iii = new NetworkChangedReceiver();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                I11L.I11L(new I1I(), 1000L);
            }
        }

        public void registerListener(IL1Iii iL1Iii) {
            if (iL1Iii == null) {
                return;
            }
            I11L.m4116lL(new IL1Iii(iL1Iii));
        }

        public void unregisterListener(IL1Iii iL1Iii) {
            if (iL1Iii == null) {
                return;
            }
            I11L.m4116lL(new ILil(iL1Iii));
        }

        public static NetworkChangedReceiver Ilil() {
            return IL.f24822IL1Iii;
        }
    }

    public enum NetworkType {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_5G,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN,
        NETWORK_NO
    }

    public static boolean I1I() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) iIlLiL.IL1Iii().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        if (state != NetworkInfo.State.CONNECTED && state != NetworkInfo.State.CONNECTING) {
            return false;
        }
        return true;
    }

    public static NetworkInfo IL1Iii() {
        ConnectivityManager connectivityManager = (ConnectivityManager) iIlLiL.IL1Iii().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    public static NetworkType ILil() {
        if (I1I()) {
            return NetworkType.NETWORK_ETHERNET;
        }
        NetworkInfo networkInfoIL1Iii = IL1Iii();
        if (networkInfoIL1Iii != null && networkInfoIL1Iii.isAvailable()) {
            if (networkInfoIL1Iii.getType() == 1) {
                return NetworkType.NETWORK_WIFI;
            }
            if (networkInfoIL1Iii.getType() == 0) {
                switch (networkInfoIL1Iii.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return NetworkType.NETWORK_2G;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return NetworkType.NETWORK_3G;
                    case 13:
                    case 18:
                        return NetworkType.NETWORK_4G;
                    case 19:
                    default:
                        String subtypeName = networkInfoIL1Iii.getSubtypeName();
                        if (!subtypeName.equalsIgnoreCase("TD-SCDMA") && !subtypeName.equalsIgnoreCase("WCDMA") && !subtypeName.equalsIgnoreCase("CDMA2000")) {
                            return NetworkType.NETWORK_UNKNOWN;
                        }
                        return NetworkType.NETWORK_3G;
                    case 20:
                        return NetworkType.NETWORK_5G;
                }
            }
            return NetworkType.NETWORK_UNKNOWN;
        }
        return NetworkType.NETWORK_NO;
    }

    public static void registerNetworkStatusChangedListener(IL1Iii iL1Iii) {
        NetworkChangedReceiver.Ilil().registerListener(iL1Iii);
    }

    public static void unregisterNetworkStatusChangedListener(IL1Iii iL1Iii) {
        NetworkChangedReceiver.Ilil().unregisterListener(iL1Iii);
    }
}
