package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lK {
    private static final Object gb = new Object();
    private static final Map<gb, Object> pFY = new ConcurrentHashMap();
    private static AtomicBoolean ax = new AtomicBoolean(false);
    private static volatile int gq = -1;
    private static volatile long jK = 0;
    private static volatile int cHk = 60000;
    private static BPf Czi = null;
    private static final AtomicBoolean Ofk = new AtomicBoolean(false);

    public interface gb {
        void gb(Context context, Intent intent, boolean z, int i);
    }

    public static class pFY extends BroadcastReceiver {
        private pFY() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                boolean z = false;
                boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
                if (lK.pFY != null && lK.pFY.size() > 0) {
                    z = true;
                }
                lK.pFY(context, intent, z, booleanExtra);
            } catch (Throwable unused) {
            }
        }
    }

    private static int ax(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    return type != 1 ? 1 : 4;
                }
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 2;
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
                        return 3;
                    case 13:
                    case 18:
                    case 19:
                        BPf bPf = Czi;
                        return (bPf == null || !bPf.gb(context, telephonyManager)) ? 5 : 6;
                    case 20:
                        return 6;
                    default:
                        String subtypeName = activeNetworkInfo.getSubtypeName();
                        return (TextUtils.isEmpty(subtypeName) || !(subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000"))) ? 1 : 3;
                }
            }
            return 0;
        } catch (Throwable unused) {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(final Context context, final Intent intent, final boolean z, final boolean z2) {
        if (!z && z2) {
            gq = 0;
        } else if (Ofk.compareAndSet(false, true)) {
            com.bytedance.sdk.component.Ofk.cHk.pFY(new com.bytedance.sdk.component.Ofk.Ofk("getNetworkType") { // from class: com.bytedance.sdk.component.utils.lK.1
                @Override // java.lang.Runnable
                public void run() {
                    int unused = lK.gq = z2 ? 0 : lK.pFY(context);
                    lK.Ofk.set(false);
                    if (z) {
                        lK.pFY(context, intent, lK.gq, z2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(Context context, Intent intent, int i, boolean z) {
        Map<gb, Object> map = pFY;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (gb gbVar : map.keySet()) {
            if (gbVar != null) {
                try {
                    gbVar.gb(context, intent, !z, i);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static int gb(Context context, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jK + j <= jElapsedRealtime) {
            return pFY(context);
        }
        if (gq == -1) {
            return pFY(context);
        }
        if (jElapsedRealtime - jK >= cHk) {
            pFY(context, (Intent) null, false, false);
        }
        return gq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int pFY(Context context) {
        gq = ax(context);
        jK = SystemClock.elapsedRealtime();
        return gq;
    }

    public static void gb(gb gbVar, Context context) {
        if (gbVar == null) {
            return;
        }
        if (!ax.get()) {
            try {
                context.registerReceiver(new pFY(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                ax.set(true);
            } catch (Throwable unused) {
            }
        }
        pFY.put(gbVar, gb);
    }

    public static void gb(gb gbVar) {
        if (gbVar == null) {
            return;
        }
        pFY.remove(gbVar);
    }
}
