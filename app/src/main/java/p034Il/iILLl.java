package p034Il;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import androidx.work.PeriodicWorkRequest;
import com.tapjoy.TJDeviceNetworkKt;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.iIi1;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I丨l.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iILLl {

    /* JADX INFO: renamed from: I丨l.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return I11L.m10811L11I(((UsageStats) obj2).getLastTimeUsed(), ((UsageStats) obj).getLastTimeUsed());
        }
    }

    public static String ILil(Context context) {
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        if (usageStatsManager == null) {
            return null;
        }
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<UsageStats> listQueryUsageStats = usageStatsManager.queryUsageStats(4, jCurrentTimeMillis - 14400000, jCurrentTimeMillis);
        if (listQueryUsageStats != null && !listQueryUsageStats.isEmpty()) {
            Collections.sort(listQueryUsageStats, new IL1Iii());
            String packageName = listQueryUsageStats.get(0).getPackageName();
            int i = 1;
            while (true) {
                long j = i;
                if (j > 16) {
                    break;
                }
                UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jCurrentTimeMillis - (j * PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS), jCurrentTimeMillis - (((long) (i - 1)) * PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS));
                UsageEvents.Event event = null;
                UsageEvents.Event event2 = null;
                while (usageEventsQueryEvents.hasNextEvent()) {
                    UsageEvents.Event event3 = new UsageEvents.Event();
                    usageEventsQueryEvents.getNextEvent(event3);
                    if (event3.getEventType() == 1) {
                        event = event3;
                    }
                    if (event3.getPackageName().equals(packageName)) {
                        event2 = event3;
                    }
                }
                if (event != null) {
                    if (!event.getPackageName().equals(packageName)) {
                        if (event.getTimeStamp() > listQueryUsageStats.get(0).getLastTimeUsed()) {
                            return event.getPackageName();
                        }
                        if (event2 != null && event2.getEventType() != 1) {
                            return event.getPackageName();
                        }
                    }
                    return packageName;
                }
                i++;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m1242IL(Context context) {
        switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2g";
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
                return "3g";
            case 13:
            case 18:
            case 19:
                return "4g";
            case 20:
                return "5g";
            default:
                return "other";
        }
    }

    public static String I1I(Context context, ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return "unknown";
        }
        if (networkCapabilities.hasTransport(0)) {
            return m1242IL(context);
        }
        if (networkCapabilities.hasTransport(1)) {
            return TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI;
        }
        if (networkCapabilities.hasTransport(3)) {
            return "ethernet";
        }
        if (networkCapabilities.hasTransport(2)) {
            return "bluetooth";
        }
        if (!networkCapabilities.hasTransport(4)) {
            return "unknown";
        }
        return "vpn";
    }

    public static String IL1Iii(Context context) {
        try {
            return ILil(context);
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
            Intrinsics.checkNotNullParameter("usage-collection", "category");
            new iIi1("usage-collection", null).ILil("Exception in getActivePackage").m10884iILLL1(e).m10883IiL();
            return null;
        }
    }
}
