package com.inmobi.media;

import android.app.NotificationManager;
import android.app.usage.StorageStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.WorkerThread;
import com.applovin.sdk.AppLovinEventTypes;
import com.inmobi.media.L3;
import com.tapjoy.TJDeviceNetworkKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p138il.AbstractC3502IiL;
import p138il.LLii1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L3 {
    public static String d;
    public static final C2477x1 e;
    public static final C2477x1 f;
    public static final String g;
    public static final Pair h;
    public static final String i;
    public static final String j;
    public static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(L3.class, "maxDeviceVolume", "getMaxDeviceVolume()I", 0)), Reflection.property1(new PropertyReference1Impl(L3.class, "curDeviceVolume", "getCurDeviceVolume()I", 0))};
    public static final L3 a = new L3();
    public static long c = -1;

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 21)
    public static final boolean G() {
        return true;
    }

    @JvmStatic
    public static /* synthetic */ void r() {
    }

    @ChecksSdkIntAtLeast(api = 17)
    public final boolean E() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 20)
    public final boolean F() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 23)
    public final boolean H() {
        return true;
    }

    public final int a(@Nullable Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        int iIntValue = ((Number) f.getValue(this, b[1])).intValue();
        int iM = m();
        if (iM > 0) {
            return (iIntValue * 100) / iM;
        }
        Intrinsics.checkNotNullExpressionValue(L3.class.getSimpleName(), "getSimpleName(...)");
        return 0;
    }

    static {
        int i2 = 15;
        e = new C2477x1((Integer) i2, (Function0) K3.a, false, 12);
        f = new C2477x1((Integer) i2, (Function0) J3.a, true, 8);
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        g = RELEASE;
        h = new Pair("d-api-lev", "" + Build.VERSION.SDK_INT);
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        i = MANUFACTURER;
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        j = MODEL;
    }

    @JvmStatic
    @ChecksSdkIntAtLeast(api = 24)
    public static final boolean I() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static void K() {
        Uc.a(new Runnable() { // from class: i丨l.Lii1i丨i
            @Override // java.lang.Runnable
            public final void run() {
                L3.L();
            }
        });
    }

    public static final void L() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            long availableBytes = statFs.getAvailableBytes();
            long availableBytes2 = statFs2.getAvailableBytes() + availableBytes;
            if (Environment.getExternalStorageState().equals("mounted")) {
                availableBytes = availableBytes2;
            }
            c = availableBytes / ((long) 1048576);
        } catch (Exception e2) {
            C2191f2 event = new C2191f2(e2);
            S5 s5 = S5.a;
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
    }

    public static void M() {
        Uc.a(new Runnable() { // from class: i丨l.il
            @Override // java.lang.Runnable
            public final void run() {
                L3.N();
            }
        });
    }

    public static void O() {
        Uc.a(new Runnable() { // from class: i丨l.LLIIllII
            @Override // java.lang.Runnable
            public final void run() {
                L3.P();
            }
        });
    }

    public static final void P() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            float blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            float blockCountLong2 = (statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) + blockCountLong;
            if (Environment.getExternalStorageState().equals("mounted")) {
                blockCountLong = blockCountLong2;
            }
            d = "" + (blockCountLong / 1048576);
        } catch (Exception e2) {
            C2191f2 event = new C2191f2(e2);
            S5 s5 = S5.a;
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        }
    }

    public static void Q() {
        Uc.a(new Runnable() { // from class: i丨l.丨丨I丨
            @Override // java.lang.Runnable
            public final void run() {
                L3.R();
            }
        });
    }

    @NotNull
    public static final String q() {
        int iP = a.p();
        return iP != 0 ? iP != 1 ? "NIL" : TJDeviceNetworkKt.TJC_CONNECTION_TYPE_WIFI : "carrier";
    }

    @ChecksSdkIntAtLeast(api = 31)
    public final boolean A() {
        return Build.VERSION.SDK_INT >= 31;
    }

    @ChecksSdkIntAtLeast(api = 33)
    public final boolean B() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public final boolean C() {
        return Build.VERSION.SDK_INT >= 34;
    }

    @ChecksSdkIntAtLeast(api = 35)
    public final boolean D() {
        return Build.VERSION.SDK_INT >= 35;
    }

    @ChecksSdkIntAtLeast(api = 26)
    public final boolean J() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @NotNull
    public final Pair<String, String> c() {
        return h;
    }

    @Nullable
    public final Pair<String, String> d() {
        if (Build.VERSION.SDK_INT >= 26) {
            M();
        } else {
            K();
        }
        long j2 = c;
        if (j2 != -1) {
            return new Pair<>("d-av-disk", String.valueOf(j2));
        }
        return null;
    }

    public final long e() {
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlin.Pair<java.lang.String, java.lang.String> k() {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.Context r1 = com.inmobi.media.Uc.d()
            if (r1 != 0) goto Ld
            r0 = 0
            return r0
        Ld:
            java.lang.String r2 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            java.util.List r2 = r1.getEnabledInputMethodList()
            java.lang.String r3 = "getEnabledInputMethodList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L27:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L95
            java.lang.Object r3 = r2.next()
            android.view.inputmethod.InputMethodInfo r3 = (android.view.inputmethod.InputMethodInfo) r3
            r4 = 1
            java.util.List r3 = r1.getEnabledInputMethodSubtypeList(r3, r4)
            java.lang.String r4 = "getEnabledInputMethodSubtypeList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            java.util.Iterator r3 = r3.iterator()
        L41:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L27
            java.lang.Object r4 = r3.next()
            android.view.inputmethod.InputMethodSubtype r4 = (android.view.inputmethod.InputMethodSubtype) r4
            java.lang.String r5 = r4.getMode()
            java.lang.String r6 = "keyboard"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L41
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 24
            if (r5 < r6) goto L7b
            java.lang.String r5 = p138il.AbstractC3505LllL.IL1Iii(r4)
            java.lang.String r6 = "getLanguageTag(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            int r5 = r5.length()
            if (r5 <= 0) goto L7b
            java.lang.String r4 = p138il.AbstractC3505LllL.IL1Iii(r4)
            java.util.Locale r4 = java.util.Locale.forLanguageTag(r4)
            java.lang.String r4 = r4.getLanguage()
            goto L88
        L7b:
            java.util.Locale r5 = new java.util.Locale
            java.lang.String r4 = r4.getLocale()
            r5.<init>(r4)
            java.lang.String r4 = r5.getLanguage()
        L88:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r5 = r4.length()
            if (r5 <= 0) goto L41
            r0.add(r4)
            goto L41
        L95:
            kotlin.Pair r1 = new kotlin.Pair
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r2 = "d-key-lang"
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L3.k():kotlin.Pair");
    }

    @NotNull
    public final String l() {
        return i;
    }

    public final int m() {
        return ((Number) e.getValue(this, b[0])).intValue();
    }

    @NotNull
    public final String n() {
        return j;
    }

    @NotNull
    public final String s() {
        return g;
    }

    @Nullable
    public final Pair<String, String> t() {
        if (Build.VERSION.SDK_INT >= 26) {
            Q();
        } else {
            O();
        }
        String str = d;
        if (str != null) {
            return new Pair<>("d-tot-disk", str);
        }
        return null;
    }

    @ChecksSdkIntAtLeast(api = 27)
    public final boolean w() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public final boolean x() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @ChecksSdkIntAtLeast(api = 29)
    public final boolean y() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @ChecksSdkIntAtLeast(api = 30)
    public final boolean z() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static final void N() {
        UUID uuidFromString;
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        Object systemService = contextD.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerIL1Iii = AbstractC3502IiL.IL1Iii(systemService);
        Object systemService2 = contextD.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long freeBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeIL1Iii = LLii1I.IL1Iii(it.next());
            String uuid = storageVolumeIL1Iii.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                Intrinsics.checkNotNull(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    Intrinsics.checkNotNull(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolumeIL1Iii.getState().equals("mounted")) {
                try {
                    freeBytes += storageStatsManagerIL1Iii.getFreeBytes(uuidFromString);
                } catch (Exception e2) {
                    C2191f2 event = new C2191f2(e2);
                    S5 s5 = S5.a;
                    Intrinsics.checkNotNullParameter(event, "event");
                    S5.d.a(event);
                }
            }
        }
        c = freeBytes / ((long) 1048576);
    }

    public static final void R() {
        UUID uuidFromString;
        Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        Object systemService = contextD.getSystemService("storagestats");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.usage.StorageStatsManager");
        StorageStatsManager storageStatsManagerIL1Iii = AbstractC3502IiL.IL1Iii(systemService);
        Object systemService2 = contextD.getSystemService("storage");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.storage.StorageManager");
        List storageVolumes = ((StorageManager) systemService2).getStorageVolumes();
        Intrinsics.checkNotNullExpressionValue(storageVolumes, "getStorageVolumes(...)");
        Iterator it = storageVolumes.iterator();
        long totalBytes = 0;
        while (it.hasNext()) {
            StorageVolume storageVolumeIL1Iii = LLii1I.IL1Iii(it.next());
            String uuid = storageVolumeIL1Iii.getUuid();
            if (uuid == null) {
                uuidFromString = StorageManager.UUID_DEFAULT;
                Intrinsics.checkNotNull(uuidFromString);
            } else {
                try {
                    uuidFromString = UUID.fromString(uuid);
                    Intrinsics.checkNotNull(uuidFromString);
                } catch (Exception unused) {
                }
            }
            if (storageVolumeIL1Iii.getState().equals("mounted")) {
                try {
                    totalBytes += storageStatsManagerIL1Iii.getTotalBytes(uuidFromString);
                } catch (Exception e2) {
                    C2191f2 event = new C2191f2(e2);
                    S5 s5 = S5.a;
                    Intrinsics.checkNotNullParameter(event, "event");
                    S5.d.a(event);
                }
            }
        }
        d = "" + (totalBytes / ((long) 1048576));
    }

    public static String o() {
        ConnectivityManager connectivityManager;
        String string;
        Context contextD = Uc.d();
        if (contextD == null || !AbstractC2470wa.a(contextD, "android.permission.ACCESS_NETWORK_STATE")) {
            return "";
        }
        Object systemService = contextD.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager == null) {
            return "";
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception e2) {
            Intrinsics.checkNotNullExpressionValue(L3.class.getSimpleName(), "getSimpleName(...)");
            e2.toString();
        }
        if (activeNetworkInfo == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 28) {
            int type = activeNetworkInfo.getType();
            int subtype = activeNetworkInfo.getSubtype();
            if (type != 0) {
                if (type != 1) {
                    string = String.valueOf(type);
                }
                return "1";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(type);
            sb.append('|');
            sb.append(subtype);
            string = sb.toString();
            return string;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return "";
        }
        if (networkCapabilities.hasTransport(0)) {
            string = "0|" + activeNetworkInfo.getSubtype();
        } else {
            if (!networkCapabilities.hasTransport(1)) {
                if (networkCapabilities.hasTransport(2)) {
                    string = "7";
                } else if (networkCapabilities.hasTransport(3)) {
                    string = com.smartdigimkt.f3.b.j;
                } else if (networkCapabilities.hasTransport(4)) {
                    string = "17";
                } else if (networkCapabilities.hasTransport(5)) {
                    string = "10";
                } else if (networkCapabilities.hasTransport(6)) {
                    string = "11";
                } else {
                    string = "8";
                }
            }
            return "1";
        }
        return string;
    }

    @Nullable
    public final Pair<String, String> b() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        if (Settings.Global.getInt(contextD.getContentResolver(), "airplane_mode_on", 0) != 0) {
            return new Pair<>("d-airplane-m", "1");
        }
        return new Pair<>("d-airplane-m", "0");
    }

    @Nullable
    public final Pair<String, String> f() {
        String str;
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        Intent intentA = B2.a(contextD, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = -1;
        if (intentA != null) {
            intExtra = intentA.getIntExtra("status", -1);
        }
        if (intExtra == 2) {
            str = "1";
        } else {
            str = "0";
        }
        return new Pair<>("d-bat-chrg", str);
    }

    @Nullable
    public final Pair<String, String> g() {
        Context contextD = Uc.d();
        Integer numValueOf = null;
        if (contextD == null) {
            return null;
        }
        if (B2.a(contextD, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) != null) {
            numValueOf = Integer.valueOf((int) ((r0.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / r0.getIntExtra("scale", -1)));
        }
        return new Pair<>("d-bat-lev", "" + numValueOf);
    }

    @Nullable
    public final Pair<String, String> h() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        Object systemService = contextD.getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        if (((PowerManager) systemService).isPowerSaveMode()) {
            return new Pair<>("d-bat-sav", "1");
        }
        return new Pair<>("d-bat-sav", "0");
    }

    @Nullable
    public final Pair<String, String> i() {
        String str;
        int i2 = Resources.getSystem().getConfiguration().uiMode & 48;
        if (i2 != 16) {
            if (i2 != 32) {
                return null;
            }
            str = "1";
        } else {
            str = "0";
        }
        return new Pair<>("d-drk-m", str);
    }

    @Nullable
    public final Pair<String, String> j() {
        String str;
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        Object systemService = contextD.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
            if (currentInterruptionFilter != 2 && currentInterruptionFilter != 3 && currentInterruptionFilter != 4) {
                str = "0";
            } else {
                str = "1";
            }
            return new Pair<>("d-dnd", str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final int p() {
        String strO = o();
        if (StringsKt.startsWith$default(strO, "0", false, 2, (Object) null)) {
            return 0;
        }
        if (!StringsKt.startsWith$default(strO, "1", false, 2, (Object) null)) {
            return 2;
        }
        return 1;
    }

    @Nullable
    public final Pair<String, String> u() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        Intent intentA = B2.a(contextD, (BroadcastReceiver) null, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        if (intentA != null && intentA.getIntExtra("state", 0) == 1) {
            return new Pair<>("d-w-h", "1");
        }
        return new Pair<>("d-w-h", "0");
    }

    @WorkerThread
    public final void v() {
        d();
        t();
        m();
    }

    @NotNull
    public final String a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        return networkOperatorName == null ? "" : networkOperatorName;
    }

    @NotNull
    public final Map<String, String> a(boolean z) {
        HashMap map = new HashMap();
        try {
            map.put("os-v", g);
            String BRAND = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
            map.put("d-brand-name", BRAND);
            map.put("d-manufacturer-name", i);
            map.put("d-model-name", j);
            map.put("d-nettype-raw", o());
            String string = Locale.getDefault().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            map.put("d-localization", string);
            String language = Locale.getDefault().getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
            map.put("d-language", language);
            map.put("d-media-volume", String.valueOf(a(Uc.d(), z)));
            return map;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue(L3.class.getSimpleName(), "getSimpleName(...)");
            return map;
        }
    }

    @NotNull
    public final I3 a() {
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long jFreeMemory = runtime.freeMemory();
        return new I3(jMaxMemory, jFreeMemory, jMaxMemory - jFreeMemory);
    }
}
