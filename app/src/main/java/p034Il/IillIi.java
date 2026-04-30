package p034Il;

import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.pm.ChangedPackages;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.I11L;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p139il1Li.l;

/* JADX INFO: renamed from: I丨l.丨IillIi, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IillIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f21975IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f21976ILil;

    public static /* synthetic */ Boolean ILil(String str, PackageInfo packageInfo) {
        return Boolean.valueOf(packageInfo.packageName.equals(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection] */
    public final Map Ilil(Context context) {
        ?? packageNames = Playtime.TAG;
        Map mapI1I = I1I(context);
        HashMap map = new HashMap();
        for (Map.Entry entry : mapI1I.entrySet()) {
            lliiI1 lliii1 = new lliiI1();
            lliii1.Ilil((String) entry.getKey());
            lliii1.ILil(2);
            Long l = (Long) entry.getValue();
            lliii1.m1236iILLL1(l != null ? l.longValue() : 0L);
            map.put((String) entry.getKey(), lliii1);
        }
        for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(0)) {
            if ((packageInfo.applicationInfo.flags & 1) == 0) {
                lliiI1 lliii12 = (lliiI1) map.get(packageInfo.packageName);
                if (lliii12 == null) {
                    lliii12 = new lliiI1();
                }
                lliii12.m1233IL(packageInfo);
                lliii12.ILil(lliii12.IL1Iii() | 1);
                map.put(packageInfo.packageName, lliii12);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                ChangedPackages changedPackages = context.getPackageManager().getChangedPackages(0);
                if (changedPackages == null) {
                    iIlL1.m1227Ll1(Playtime.TAG, "PackageManager#getChangedPackages returned null");
                    packageNames = Collections.EMPTY_LIST;
                } else {
                    packageNames = changedPackages.getPackageNames();
                }
            } catch (Exception e) {
                iIlL1.m1226IiL(packageNames, "Exception Raised While Retrieving Changed Packages", e);
                packageNames = Collections.EMPTY_LIST;
            }
            for (String str : packageNames) {
                if (!map.containsKey(str)) {
                    lliiI1 lliii13 = new lliiI1();
                    lliii13.Ilil(str);
                    lliii13.ILil(10);
                    lliii13.m1236iILLL1(1L);
                    map.put(str, lliii13);
                }
            }
            for (Map.Entry entry2 : C3403lIII.f30629ILil.IL1Iii(context).m10899lIlii().entrySet()) {
                if (!map.containsKey(entry2.getKey())) {
                    map.put((String) entry2.getKey(), (lliiI1) entry2.getValue());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m1240iILLL1(Context context) {
        if (this.f21975IL1Iii.isEmpty() && this.f21976ILil.isEmpty()) {
            return "";
        }
        Map mapLL1IL = C3403lIII.f30629ILil.IL1Iii(context).LL1IL();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (lliiI1 lliii1 : this.f21975IL1Iii.values()) {
            String strM1235L11I = lliii1.m1235L11I();
            String strM10822lIiI = I11L.m10822lIiI(lliii1.m1237lLi1LL());
            int iIL1Iii = lliii1.IL1Iii();
            long jM1234IiL = lliii1.m1234IiL();
            if (!AbstractC1215lL.m1243IL(strM1235L11I, strM10822lIiI) && AbstractC1215lL.m1246lLi1LL(strM1235L11I)) {
                if (i != 0) {
                    sb.append('|');
                }
                sb.append(strM1235L11I);
                sb.append('^');
                sb.append(iIL1Iii);
                sb.append('^');
                sb.append(strM10822lIiI);
                sb.append('^');
                L1li1 l1li1 = (L1li1) mapLL1IL.get(strM1235L11I);
                if (l1li1 == null) {
                    sb.append('^');
                } else {
                    if (l1li1.m1196lIiI() != null) {
                        sb.append(l1li1.m1196lIiI());
                    }
                    sb.append('^');
                    if (l1li1.m1204() != null) {
                        sb.append(l1li1.m1204());
                    }
                }
                sb.append('^');
                sb.append(jM1234IiL / 1000);
                i++;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1241lLi1LL(Context context) {
        if (!this.f21976ILil.isEmpty()) {
            C3403lIII c3403lIIIIL1Iii = C3403lIII.f30629ILil.IL1Iii(context);
            Set setKeySet = this.f21976ILil.keySet();
            if (setKeySet != null && !setKeySet.isEmpty()) {
                try {
                    l.I1I(new iil1(c3403lIIIIL1Iii, setKeySet));
                } catch (Exception e) {
                    iIlL1.m1230lLi1LL("SQLiteRepository", e);
                }
            }
        }
        if (this.f21975IL1Iii.isEmpty()) {
            return;
        }
        C3403lIII.f30629ILil.IL1Iii(context).m10891IiL(this.f21975IL1Iii.values());
    }

    public IillIi() {
        Map map = Collections.EMPTY_MAP;
        this.f21975IL1Iii = map;
        this.f21976ILil = map;
    }

    public final Map I1I(Context context) {
        Object next;
        if (!I11L.m10830i11LL(context)) {
            return Collections.EMPTY_MAP;
        }
        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        if (usageStatsManager == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        int i2 = 7;
        boolean z = true;
        while (i < 730 && z) {
            int i3 = i + i2;
            Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(jCurrentTimeMillis - (((long) i3) * 86400000), jCurrentTimeMillis - (((long) i) * 86400000));
            for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
                final String key = entry.getKey();
                Function1 condition = new Function1() { // from class: I丨l.li
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IillIi.ILil(key, (PackageInfo) obj);
                    }
                };
                Intrinsics.checkNotNullParameter(installedPackages, "installedPackages");
                Intrinsics.checkNotNullParameter(condition, "condition");
                Iterator<T> it = installedPackages.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Boolean) condition.invoke(next)).booleanValue()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PackageInfo packageInfo = (PackageInfo) next;
                if (packageInfo == null || (packageInfo.applicationInfo.flags & 1) == 0) {
                    if (!map.containsKey(key)) {
                        map.put(key, Long.valueOf(entry.getValue().getTotalTimeInForeground()));
                    } else {
                        Long l = (Long) map.get(key);
                        if (l == null) {
                            l = 0L;
                        }
                        map.put(key, Long.valueOf(entry.getValue().getTotalTimeInForeground() + l.longValue()));
                    }
                }
            }
            i2 *= 2;
            z = !mapQueryAndAggregateUsageStats.isEmpty();
            i = i3;
        }
        return map;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1239IL(Context context, boolean z) {
        lliiI1 lliii1;
        this.f21975IL1Iii = Ilil(context);
        if (!z) {
            Map mapM10903lL = C3403lIII.f30629ILil.IL1Iii(context).m10903lL();
            for (Map.Entry entry : new HashMap(this.f21975IL1Iii).entrySet()) {
                if (mapM10903lL.containsKey(entry.getKey()) && (lliii1 = (lliiI1) mapM10903lL.get(entry.getKey())) != null && (lliii1.ILL() || ((lliiI1) entry.getValue()).m1238il())) {
                    mapM10903lL.remove(entry.getKey());
                }
            }
            Iterator it = mapM10903lL.keySet().iterator();
            while (it.hasNext()) {
                this.f21975IL1Iii.remove((String) it.next());
            }
            this.f21976ILil = mapM10903lL;
        }
    }
}
