package com.smartdigimkt.n8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.smartdigimkt.g8.b;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.r6.g;
import com.smartdigimkt.sdk.core.bridge.entity.AppInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.DeviceInfoEntity;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    static String B0 = null;
    private static volatile String J = null;
    private static volatile String K = null;
    public static final String L = "unknown";
    private static volatile String M = null;
    private static volatile String N = null;
    private static volatile String O = null;
    private static volatile String P = null;
    private static volatile String Q = null;
    private static String R = null;
    private static String S = null;
    private static String T = null;
    private static String U = null;
    private static String V = null;
    private static String W = null;
    private static String X = null;
    private static String Y = null;
    private static String Z = null;
    private static final String a = "c";
    private static String a0;
    private static String b0;
    private static volatile String c;
    private static String c0;
    private static String d0;
    public static String e;
    private static volatile PackageInfo e0;
    public static String f;
    private static BatteryManager f0;
    private static volatile String h;
    private static com.smartdigimkt.v6.d h0;
    private static int i;
    private static DeviceInfoEntity i0;
    private static volatile boolean j;
    private static AppInfoEntity j0;
    private static String k;
    private static volatile PackageInfo l;
    private static volatile String m;
    private static final JSONObject b = new JSONObject();
    private static String d = null;
    public static String g = "";
    private static volatile String n = null;
    private static volatile boolean o = false;
    private static String p = "";
    private static String q = "";
    private static String r = "";
    private static String s = "";
    private static int t = 0;
    private static String u = "";
    private static String v = "";
    private static String w = null;
    private static String x = "";
    private static String y = "";
    private static volatile String z = null;
    private static volatile String A = null;
    private static volatile int B = -1;
    private static volatile double C = 0.0d;
    private static volatile int D = -1;
    private static volatile int E = -999;
    private static volatile int F = -1;
    private static volatile int G = -1;
    private static volatile int H = -1;
    private static volatile int I = -1;
    private static volatile String g0 = null;
    private static final Object k0 = new Object();
    private static final Object l0 = new Object();
    private static final Object m0 = new Object();
    private static final Object n0 = new Object();
    private static final Object o0 = new Object();
    private static final Object p0 = new Object();
    private static final Object q0 = new Object();
    private static final Object r0 = new Object();
    private static final Object s0 = new Object();
    private static final Object t0 = new Object();
    private static final Object u0 = new Object();
    private static final Object v0 = new Object();
    private static final Object w0 = new Object();
    private static final Object x0 = new Object();
    private static final Object y0 = new Object();
    private static final Object z0 = new Object();
    private static final Object A0 = new Object();

    public class b implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ String Y;

        public b(int i, String str) {
            this.X = i;
            this.Y = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.b) {
                if (c.b.has(String.valueOf(this.X))) {
                    return;
                }
                try {
                    c.b.put(String.valueOf(this.X), this.Y);
                    String unused = c.d = c.b.toString();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.n8.c$c, reason: collision with other inner class name */
    public class RunnableC0822c implements Runnable {
        final /* synthetic */ Context X;

        public RunnableC0822c(Context context) {
            this.X = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = new WebView(this.X);
                f.a(webView);
                String unused = c.n = webView.getSettings().getUserAgentString();
                p.b(this.X, "sdm_sdk", b.a.q, c.n);
            } catch (Throwable unused2) {
            }
        }
    }

    public class d implements Callable<String> {
        final /* synthetic */ Context a;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            try {
                try {
                    Object objInvoke = AdvertisingIdClient.class.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, this.a);
                    Method method = AdvertisingIdClient.Info.class.getMethod("getId", null);
                    method.setAccessible(true);
                    return (String) method.invoke(objInvoke, null);
                } catch (Throwable unused) {
                    return new com.smartdigimkt.n8.a().a(this.a).a();
                }
            } catch (Throwable unused2) {
                String unused3 = c.a;
                return "";
            }
        }

        public d(Context context) {
            this.a = context;
        }
    }

    public static String A(Context context) {
        if (com.smartdigimkt.m6.b.p().a("app_vc")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        if (t != 0) {
            return t + "";
        }
        try {
            t = f(context).versionCode;
            return t + "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String B(Context context) {
        if (com.smartdigimkt.m6.b.p().a("app_vn")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        try {
            if (!TextUtils.isEmpty(s)) {
                return s;
            }
            String str = f(context).versionName;
            s = str;
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void C(Context context) {
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB != null) {
            cVarB.initDeviceInfo(context);
        }
    }

    public static String D() {
        if (com.smartdigimkt.m6.b.p().a("model")) {
            return "";
        }
        try {
            return !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a() ? "" : Build.MODEL;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String E() {
        if (com.smartdigimkt.m6.b.p().a("os_vn")) {
            return "";
        }
        if (TextUtils.isEmpty(p)) {
            p = Build.VERSION.RELEASE;
        }
        return p;
    }

    public static void F(Context context) {
        synchronized (o0) {
            try {
                if (TextUtils.isEmpty(com.smartdigimkt.m6.b.p().t())) {
                    DeviceInfoEntity deviceInfoEntity = i0;
                    if (deviceInfoEntity != null) {
                        String upId = deviceInfoEntity.getUpId();
                        if (!TextUtils.isEmpty(upId)) {
                            com.smartdigimkt.m6.b.p().g(upId);
                            return;
                        }
                    }
                    com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
                    String uniqueId = cVarB != null ? cVarB.getUniqueId(context) : "";
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = m(context);
                    }
                    if (TextUtils.isEmpty(uniqueId) || g(uniqueId)) {
                        uniqueId = f();
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = a(context);
                    }
                    if (TextUtils.isEmpty(uniqueId)) {
                        uniqueId = UUID.randomUUID().toString();
                    }
                    com.smartdigimkt.m6.b.p().g(e.b(uniqueId));
                    a("initUpId() >>> called, upId: %s", com.smartdigimkt.m6.b.p().t());
                    com.smartdigimkt.i7.d.a("", "3", "", String.valueOf(System.currentTimeMillis()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String G() {
        if (com.smartdigimkt.m6.b.p().a("os_vc")) {
            return "";
        }
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            if (TextUtils.isEmpty(q)) {
                q = H() + "";
            }
            return q;
        } catch (Exception unused) {
            return "";
        }
    }

    public static int H() {
        return Build.VERSION.SDK_INT;
    }

    public static String I() {
        if (com.smartdigimkt.m6.b.p().a("brand")) {
            return "";
        }
        try {
            return !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a() ? "" : Build.BRAND;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String J() {
        if (j("isroot")) {
            return "";
        }
        if (N == null) {
            synchronized (x0) {
                try {
                    if (N == null) {
                        N = k.b();
                        a("getRootState() >>> rootState: %s", N);
                    }
                } finally {
                }
            }
        }
        return N;
    }

    public static int K(Context context) {
        if (com.smartdigimkt.m6.b.p().a("orient")) {
            return 0;
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        return context.getResources().getConfiguration().orientation == 2 ? 2 : 1;
    }

    public static String L() {
        if (g0 != null) {
            return g0;
        }
        if (com.smartdigimkt.m6.b.p().a("sys_ua")) {
            return "";
        }
        if (g0 == null) {
            synchronized (k0) {
                if (g0 == null) {
                    try {
                        g0 = System.getProperty("http.agent");
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (g0 == null) {
            g0 = "";
        }
        return g0;
    }

    public static int a(int i2) {
        if (i2 == 20) {
            return 16;
        }
        switch (i2) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
                return 13;
            default:
                return -1;
        }
    }

    public static JSONObject e() {
        try {
            return new JSONObject(d);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static int f(String str) {
        if (I != -1) {
            return I;
        }
        I = 0;
        try {
            I = ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", null).invoke(e(str), null)).intValue();
        } catch (Throwable unused) {
        }
        return I;
    }

    public static void g(Context context) {
        if (context != null && !com.smartdigimkt.m6.b.p().a("ua") && com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a() && TextUtils.isEmpty(S())) {
            synchronized (n0) {
                try {
                    if (o) {
                        return;
                    }
                    o = true;
                    try {
                        n = WebSettings.getDefaultUserAgent(context);
                        p.b(context, "sdm_sdk", b.a.q, n);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void h(String str) {
        c = str;
        p.b(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.d, c);
    }

    public static int i(Context context) {
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int j(Context context) {
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static String k(Context context) {
        if (O == null) {
            synchronized (y0) {
                try {
                    if (O == null) {
                        O = k.c(context);
                        a("getEmulatorStatus() >>> emulatorStatus: %s", O);
                    }
                } finally {
                }
            }
        }
        return O;
    }

    public static String l(Context context) {
        if (P == null) {
            synchronized (z0) {
                try {
                    if (P == null) {
                        P = k.d(context);
                    }
                } finally {
                }
            }
        }
        return P;
    }

    public static String m(Context context) {
        if (context == null || com.smartdigimkt.m6.b.p().a("gaid")) {
            return "";
        }
        String strY = y();
        if (!TextUtils.isEmpty(strY)) {
            return strY;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return "";
        }
        synchronized (p0) {
            try {
                if (!TextUtils.isEmpty(c)) {
                    return c;
                }
                DeviceInfoEntity deviceInfoEntity = i0;
                if (deviceInfoEntity != null) {
                    String gaid = deviceInfoEntity.getGaid();
                    if (!TextUtils.isEmpty(gaid) && !g(gaid)) {
                        c = gaid;
                        h(gaid);
                    }
                }
                if (!TextUtils.isEmpty(c)) {
                    return c;
                }
                d dVar = new d(context);
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                Future futureSubmit = threadPoolExecutor.submit(dVar);
                try {
                    a("getGaid() >>> start. googleAdId: %s", c);
                    String str = (String) futureSubmit.get(2L, TimeUnit.SECONDS);
                    if (!TextUtils.isEmpty(str) && !g(str)) {
                        h(str);
                        a("getGaid() >>> succeed. gaid: %s", str);
                    }
                    try {
                        threadPoolExecutor.shutdown();
                    } catch (Throwable unused) {
                    }
                    return str;
                } catch (Throwable unused2) {
                    threadPoolExecutor.shutdown();
                }
            } catch (Throwable unused3) {
            }
            return "";
        }
    }

    public static String n(Context context) {
        if (w == null) {
            synchronized (l0) {
                try {
                    if (w == null && !com.smartdigimkt.m6.b.p().y()) {
                        try {
                            String str = context.getPackageManager().getPackageInfo("com.android.vending", 0).versionName;
                            w = str;
                            a("getGoogleVersion() >>> gPVersion: %s", str);
                            if (w == null) {
                                w = "";
                            }
                            return w;
                        } catch (Exception unused) {
                            w = "";
                            return "";
                        }
                    }
                    if (w == null) {
                        w = "";
                    }
                } finally {
                }
            }
        }
        return w;
    }

    public static String o(Context context) {
        if (com.smartdigimkt.m6.b.p().a("language")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            if (!TextUtils.isEmpty(u)) {
                return u;
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            u = language;
            return language;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String p(Context context) {
        if (com.smartdigimkt.m6.b.p().a("mcc")) {
            return "";
        }
        if (context == null) {
            com.smartdigimkt.m6.b.p().k();
        }
        try {
            return !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a() ? "" : x;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String q(Context context) {
        if (com.smartdigimkt.m6.b.p().a("mnc")) {
            return "";
        }
        if (context == null) {
            com.smartdigimkt.m6.b.p().k();
        }
        try {
            return !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a() ? "" : y;
        } catch (Exception unused) {
            return "";
        }
    }

    public static int r(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return -1;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || !h.b("android.permission.ACCESS_NETWORK_STATE", context) || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return -1;
            }
            if (activeNetworkInfo.getType() == 1) {
                return -2;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return -1;
            }
            return telephonyManager.getNetworkType();
        } catch (Throwable unused) {
        }
        return -1;
    }

    public static String s(Context context) {
        if (com.smartdigimkt.m6.b.p().a("network_type")) {
            return "";
        }
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            if (context == null) {
                return "-1";
            }
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    return "-1";
                }
                if (h.b("android.permission.ACCESS_NETWORK_STATE", context)) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        return "-1";
                    }
                    if (activeNetworkInfo.getType() == 1) {
                        return "-2";
                    }
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager == null) {
                            return "-3";
                        }
                        return a(telephonyManager.getNetworkType()) + "";
                    } catch (Throwable unused) {
                    }
                }
                return "-3";
            } catch (Throwable unused2) {
                return "-1";
            }
        } catch (Exception unused3) {
            return "";
        }
    }

    public static String t(Context context) {
        if (com.smartdigimkt.m6.b.p().a("package_name")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        try {
            if (!TextUtils.isEmpty(r)) {
                return r;
            }
            String str = f(context).packageName;
            r = str;
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String u(Context context) {
        return j("battery") ? "" : k.e(context);
    }

    public static String v(Context context) {
        if (TextUtils.isEmpty(f)) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            f = String.valueOf(displayMetrics.density);
        }
        return f;
    }

    public static String w(Context context) {
        if (com.smartdigimkt.m6.b.p().a("screen")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            return j(context) + ProxyConfig.MATCH_ALL_SCHEMES + i(context);
        } catch (Exception unused) {
            return "";
        }
    }

    public static DeviceInfoEntity x() {
        return i0;
    }

    public static String y() {
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            if (c == null) {
                synchronized (p0) {
                    try {
                        if (c == null) {
                            c = p.a(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.d, "");
                        }
                    } finally {
                    }
                }
            }
            return c;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String z(Context context) {
        return (L(context) || j("is_vpn")) ? "" : k.f(context);
    }

    public class a implements g.a {
        @Override // com.smartdigimkt.r6.g.a
        public void a(PackageInfo packageInfo) {
            synchronized (c.l0) {
                if (packageInfo != null) {
                    try {
                        String unused = c.w = packageInfo.versionName;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public static int H(Context context) {
        try {
        } catch (Throwable unused) {
            E = -1;
        }
        if (!j("s_c") && !L(context)) {
            if (E != -999) {
                return E;
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                E = -1;
            } else if (telephonyManager.getSimState() == 5) {
                E = 2;
            } else if (telephonyManager.getSimState() == 1) {
                E = 1;
            } else {
                E = -1;
            }
            return E;
        }
        return -1;
    }

    public static com.smartdigimkt.v6.d N() {
        if (h0 == null) {
            synchronized (A0) {
                try {
                    if (h0 == null) {
                        h0 = new com.smartdigimkt.v6.d();
                    }
                } finally {
                }
            }
        }
        try {
            h0.d(G(com.smartdigimkt.m6.b.p().k()));
            h0.a(Q());
            h0.b(P());
            h0.c(f(O()));
        } catch (Throwable unused) {
        }
        return h0;
    }

    public static int P() {
        if (H != -1) {
            return H;
        }
        H = 0;
        try {
            H = ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null)).intValue();
        } catch (Throwable unused) {
        }
        return H;
    }

    public static int Q() {
        if (G == -1) {
            try {
                Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
                Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
                G = 1;
            } catch (Throwable unused) {
                G = 0;
            }
        }
        return G;
    }

    public static boolean R() {
        AppInfoEntity appInfoEntity = j0;
        return appInfoEntity != null && appInfoEntity.getMediationPlatform() == 1;
    }

    private static String S() {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        synchronized (n0) {
            try {
                if (!TextUtils.isEmpty(n)) {
                    return n;
                }
                DeviceInfoEntity deviceInfoEntity = i0;
                if (deviceInfoEntity != null) {
                    String userAgent = deviceInfoEntity.getUserAgent();
                    if (!TextUtils.isEmpty(userAgent)) {
                        n = userAgent;
                        if (!TextUtils.isEmpty(n)) {
                            p.b(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.q, n);
                        }
                    }
                }
                if (n == null) {
                    n = p.a(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.q, "");
                    a("readLocalUserAgent() >>> sp userAgent: %s", n);
                }
                return n;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a(String str, Throwable th) {
    }

    public static String d(String str) {
        try {
            return b.getString(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String x(Context context) {
        if (com.smartdigimkt.m6.b.p().a("it_src")) {
            return "";
        }
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            String installerPackageName = context.getPackageManager().getInstallerPackageName(t(context));
            e = installerPackageName;
            return installerPackageName;
        } catch (Throwable unused) {
            return "";
        }
    }

    private c() {
    }

    public static String C() {
        AppInfoEntity appInfoEntity = j0;
        if (appInfoEntity != null) {
            return appInfoEntity.getMediationVersion();
        }
        return f.a();
    }

    public static String M() {
        if (com.smartdigimkt.m6.b.p().a("timezone")) {
            return "";
        }
        try {
            if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
                return "";
            }
            try {
                if (TextUtils.isEmpty(v)) {
                    String displayName = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                    v = displayName;
                    return displayName;
                }
            } catch (Throwable unused) {
            }
            return v;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String O() {
        String strU = com.smartdigimkt.m6.b.p().u();
        if (!TextUtils.isEmpty(strU)) {
            return strU;
        }
        com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
        if (aVarB != null) {
            return aVarB.J0();
        }
        return null;
    }

    private static boolean T() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (com.smartdigimkt.s6.d.a(contextK).a() && !L(contextK) && !com.smartdigimkt.m6.b.p().a("device_minor_data_deny")) {
            return false;
        }
        return true;
    }

    private static void a(String str, Object... objArr) {
    }

    public static String b(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String strA = a(context);
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            if (TextUtils.isEmpty(B0)) {
                B0 = e.c(strA);
            }
        } catch (Throwable unused) {
        }
        return B0;
    }

    public static PackageInfo c(Context context, String str) {
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", Context.class, String.class).invoke(null, com.smartdigimkt.m6.b.p().k(), str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int h(Context context) {
        if (com.smartdigimkt.m6.b.p().a("d_s")) {
            return -1;
        }
        if (B != -1) {
            return B;
        }
        int i2 = Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0);
        a("getDeveloperModeEnabledType() >>> model: %s", Integer.valueOf(i2));
        if (i2 != 0) {
            B = 2;
        } else {
            B = 1;
        }
        return B;
    }

    public static void D(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.smartdigimkt.r6.a(a.t.a, "hw_ver"));
        arrayList.add(new com.smartdigimkt.r6.a(a.t.b, "hw_hms_ver"));
        arrayList.add(new com.smartdigimkt.r6.a(a.t.h, "mi_global_ver"));
        com.smartdigimkt.r6.h.e().a(arrayList);
    }

    public static boolean I(Context context) {
        return K(context) == 2;
    }

    public static String d(Context context, String str) {
        if (context == null) {
            context = com.smartdigimkt.m6.b.p().k();
        }
        if (context != null) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0).versionCode + "";
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static String i() {
        if (T()) {
            return "";
        }
        if (d0 == null) {
            try {
                d0 = Build.BOARD;
            } catch (Throwable unused) {
                d0 = "";
            }
        }
        String str = d0;
        if (str == null) {
            d0 = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return d0;
    }

    public static String j() {
        if (T()) {
            return "";
        }
        if (V == null) {
            try {
                V = Build.BOOTLOADER;
            } catch (Throwable unused) {
                V = "";
            }
        }
        String str = V;
        if (str == null) {
            V = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return V;
    }

    public static String u() {
        if (T()) {
            return "";
        }
        if (c0 == null) {
            try {
                c0 = String.valueOf(1);
            } catch (Throwable unused) {
                c0 = "";
            }
        }
        return c0;
    }

    public static String z() {
        if (j("http_able")) {
            return "";
        }
        if (Q == null) {
            Q = h.b() ? "1" : "0";
        }
        return Q;
    }

    public static String K() {
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        String strS = com.smartdigimkt.m6.b.p().s();
        if (!TextUtils.isEmpty(strS)) {
            g = strS;
            return strS;
        }
        String strS2 = com.smartdigimkt.m6.b.p().s();
        if (TextUtils.isEmpty(strS2)) {
            try {
                Class.forName("com.unity3d.player.UnityPlayer");
                strS2 = "2";
            } catch (Throwable unused) {
                strS2 = "1";
            }
            try {
                Class.forName("org.cocos2dx.lib.Cocos2dxActivity");
                Class.forName("org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge");
                strS2 = "4";
            } catch (Throwable unused2) {
            }
            try {
                Class.forName("com.facebook.react.ReactActivity");
                strS2 = "5";
            } catch (Throwable unused3) {
            }
            try {
                Class.forName("io.flutter.embedding.android.FlutterActivity");
                strS2 = "6";
            } catch (Throwable unused4) {
            }
        }
        g = strS2;
        return strS2;
    }

    public static PackageInfo c(Context context) {
        PackageInfo packageInfo;
        if (e0 == null) {
            synchronized (v0) {
                try {
                    if (e0 == null) {
                        try {
                            e0 = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                            a("getAppSignaturesPI() >>> appSignaturesPI: %s", e0);
                        } catch (Throwable unused) {
                            if (e0 == null) {
                                packageInfo = new PackageInfo();
                                e0 = packageInfo;
                            }
                        }
                        if (e0 == null) {
                            packageInfo = new PackageInfo();
                            e0 = packageInfo;
                        }
                    }
                } finally {
                }
            }
        }
        return e0;
    }

    public static String p() {
        if (T()) {
            return "";
        }
        if (U == null) {
            try {
                U = Build.RADIO;
            } catch (Throwable unused) {
                U = "";
            }
        }
        String str = U;
        if (str == null) {
            U = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return U;
    }

    public static String q() {
        if (T()) {
            return "";
        }
        if (a0 == null) {
            try {
                a0 = Build.SERIAL;
            } catch (Throwable unused) {
                a0 = "";
            }
        }
        String str = a0;
        if (str == null) {
            a0 = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return a0;
    }

    public static String w() {
        if (com.smartdigimkt.m6.b.p().a("ua") || !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
            return "";
        }
        synchronized (n0) {
            try {
                String strS = S();
                if (!TextUtils.isEmpty(strS)) {
                    return strS;
                }
                a("getDefaultUA() >>> userAgent: %s", n);
                String str = Build.VERSION.RELEASE;
                String strD = D();
                String str2 = Build.ID;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strD) && !TextUtils.isEmpty(str2)) {
                    return "Mozilla/5.0 (Linux; Android " + str + "; " + strD + " Build/" + str2 + ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
                }
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String B() {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.n8.c.B():java.lang.String");
    }

    public static void E(Context context) {
        if (!com.smartdigimkt.m6.b.p().y()) {
            if (w == null) {
                synchronized (l0) {
                    try {
                        try {
                            if (w == null) {
                                w = context.getPackageManager().getPackageInfo("com.android.vending", 0).versionName;
                            }
                        } catch (Throwable unused) {
                            if (w == null) {
                            }
                        }
                        if (w == null) {
                            w = "";
                        }
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        com.smartdigimkt.r6.h.e().a(context, "com.android.vending", new a());
    }

    public static void a(Context context, Map<String, Object> map) {
        try {
            a(map);
            F(context);
            C(context);
            g(context);
            w();
            G();
            t(context);
            B(context);
            A(context);
            K(context);
            D();
            I();
            a(context);
            m(context);
            o(context);
            M();
            E(context);
            H(context);
            y(context);
            d(context);
            h(context);
            try {
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (h.c(simOperator) && simOperator.length() > 3) {
                    x = simOperator.substring(0, 3);
                    y = simOperator.substring(3, simOperator.length());
                }
            } catch (Throwable unused) {
            }
            D(context);
            v();
            J();
            k(context);
            l(context);
            z();
            s();
            r();
            t();
            p();
            j();
            m();
            n();
            k();
            o();
            q();
            l();
            u();
            i();
        } catch (Exception unused2) {
        }
    }

    public static String t() {
        if (T()) {
            return "";
        }
        if (T == null) {
            try {
                T = Build.USER;
            } catch (Throwable unused) {
                T = "";
            }
        }
        String str = T;
        if (str == null) {
            T = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return T;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String A() {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.n8.c.A():java.lang.String");
    }

    public static int G(Context context) {
        if (F == -1) {
            F = h.b(context, com.smartdigimkt.b0.a.G1) ? 1 : 0;
        }
        return F;
    }

    public static String e(Context context) {
        if (j("is_charge")) {
            return "";
        }
        return k.b(context);
    }

    public static String l() {
        if (T()) {
            return "";
        }
        if (b0 == null) {
            try {
                b0 = Build.DISPLAY;
            } catch (Throwable unused) {
                b0 = "";
            }
        }
        String str = b0;
        if (str == null) {
            b0 = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return b0;
    }

    public static String r() {
        if (T()) {
            return "";
        }
        if (TextUtils.isEmpty(S)) {
            try {
                S = Build.TAGS;
            } catch (Throwable unused) {
            }
        }
        String str = S;
        if (str == null) {
            S = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return S;
    }

    public static String v() {
        if (j("cpu")) {
            return "";
        }
        if (M == null) {
            synchronized (w0) {
                try {
                    if (M == null) {
                        M = k.a();
                        a("getCpuInfo() >>> cpuInfo: %s", M);
                    }
                } finally {
                }
            }
        }
        return M;
    }

    public static String b(Context context, String str) {
        Signature[] signatureArr;
        Signature signature;
        if (com.smartdigimkt.m6.b.p().a(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(J)) {
            return J;
        }
        try {
            PackageInfo packageInfoC = c(context);
            if (packageInfoC != null && (signatureArr = packageInfoC.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(com.smartdigimkt.n8.b.a("U0hBMQ==")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b2 : bArrDigest) {
                    sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(":");
                }
                J = sb.substring(0, sb.length() - 1);
                return J;
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static double d(Context context) {
        if (j("battery")) {
            return 0.0d;
        }
        if (C != 0.0d) {
            return C;
        }
        if (f0 == null) {
            f0 = (BatteryManager) context.getSystemService("batterymanager");
        }
        BatteryManager batteryManager = f0;
        if (batteryManager != null) {
            C = ((double) batteryManager.getIntProperty(4)) / 100.0d;
            return C;
        }
        return C;
    }

    public static String k() {
        if (T()) {
            return "";
        }
        if (Y == null) {
            try {
                Y = Build.VERSION.CODENAME;
            } catch (Throwable unused) {
                Y = "";
            }
        }
        String str = Y;
        if (str == null) {
            Y = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return Y;
    }

    public static String o() {
        if (T()) {
            return "";
        }
        if (Z == null) {
            try {
                Z = Build.VERSION.INCREMENTAL;
            } catch (Throwable unused) {
                Z = "";
            }
        }
        String str = Z;
        if (str == null) {
            Z = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return Z;
    }

    public static String f() {
        if (com.smartdigimkt.m6.b.p().a("amazon_id") || !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
            return "";
        }
        if (h == null) {
            synchronized (q0) {
                try {
                    if (h == null) {
                        h = p.a(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.e, "");
                        if (TextUtils.isEmpty(h)) {
                            try {
                                h = Settings.Secure.getString(com.smartdigimkt.m6.b.p().k().getContentResolver(), "advertising_id");
                                a("getAmazonId() >>> amazon_id: %s", h);
                                if (!TextUtils.isEmpty(h)) {
                                    p.b(com.smartdigimkt.m6.b.p().k(), "sdm_sdk", b.a.e, h);
                                } else {
                                    h = "";
                                }
                            } catch (Throwable unused) {
                                if (h == null) {
                                }
                            }
                            if (h == null) {
                                h = "";
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public static String J(Context context) {
        if (j("isagent")) {
            return "";
        }
        return k.i(context);
    }

    public static int y(Context context) {
        if (com.smartdigimkt.m6.b.p().a("u_a")) {
            return -1;
        }
        if (E != -1) {
            return E;
        }
        if (Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1) {
            D = 2;
        } else {
            D = 1;
        }
        return D;
    }

    public static AppInfoEntity h() {
        return j0;
    }

    private static boolean g(String str) {
        return Pattern.matches("^[0-]+$", str);
    }

    public static void i(String str) {
        k = str;
    }

    private static boolean j(String str) {
        return com.smartdigimkt.m6.b.p().a(str) || !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a();
    }

    public static String s() {
        if (T()) {
            return "";
        }
        if (R == null) {
            try {
                R = Build.TYPE;
            } catch (Throwable unused) {
            }
        }
        String str = R;
        if (str == null) {
            R = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return R;
    }

    private static boolean L(Context context) {
        return !com.smartdigimkt.k8.a.e().b().O0();
    }

    public static int g() {
        if (!com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
            return -1;
        }
        if (i <= 0 && !j) {
            synchronized (r0) {
                try {
                    if (!j) {
                        j = true;
                        int i2 = Settings.Secure.getInt(com.smartdigimkt.m6.b.p().k().getContentResolver(), "limit_ad_tracking") == 0 ? 1 : 2;
                        i = i2;
                        a("getAmazonLat() >>> amazon_lat: %s", Integer.valueOf(i2));
                    }
                } catch (Throwable unused) {
                    i = -1;
                } finally {
                }
            }
        }
        return i;
    }

    public static String n() {
        if (T()) {
            return "";
        }
        if (X == null) {
            try {
                X = Build.HOST;
            } catch (Throwable unused) {
                X = "";
            }
        }
        String str = X;
        if (str == null) {
            X = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return X;
    }

    public static String F() {
        return k;
    }

    public static PackageInfo f(Context context) {
        PackageInfo packageInfo;
        if (l == null) {
            synchronized (s0) {
                try {
                    if (l == null) {
                        try {
                            l = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                            a("getCurrentAppPI() >>> currrentAppPI: %s", l);
                        } catch (Throwable unused) {
                            if (l == null) {
                                packageInfo = new PackageInfo();
                                l = packageInfo;
                            }
                        }
                        if (l == null) {
                            packageInfo = new PackageInfo();
                            l = packageInfo;
                        }
                    }
                } finally {
                }
            }
        }
        return l;
    }

    public static String m() {
        if (T()) {
            return "";
        }
        if (W == null) {
            try {
                W = Build.HARDWARE;
            } catch (Throwable unused) {
                W = "";
            }
        }
        String str = W;
        if (str == null) {
            W = "";
        } else if ("unknown".equals(str)) {
            return "";
        }
        return W;
    }

    public static void a(Map<String, Object> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                Object obj = map.get("sdm_device_data");
                Object obj2 = map.get("sdm_app_data");
                a(obj instanceof Bundle ? (DeviceInfoEntity) com.smartdigimkt.n6.b.a((Bundle) obj, DeviceInfoEntity.class) : null, obj2 instanceof Bundle ? (AppInfoEntity) com.smartdigimkt.n6.b.a((Bundle) obj2, AppInfoEntity.class) : null);
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(DeviceInfoEntity deviceInfoEntity, AppInfoEntity appInfoEntity) {
        DeviceInfoEntity deviceInfoEntity2 = i0;
        AppInfoEntity appInfoEntity2 = j0;
        if (deviceInfoEntity2 == null) {
            i0 = deviceInfoEntity;
        } else if (deviceInfoEntity != null) {
            String userAgent = deviceInfoEntity.getUserAgent();
            if (!TextUtils.isEmpty(userAgent)) {
                deviceInfoEntity2.setUserAgent(userAgent);
            }
            String oaid = deviceInfoEntity.getOaid();
            if (!TextUtils.isEmpty(oaid)) {
                deviceInfoEntity2.setOaid(oaid);
            }
            String ssid = deviceInfoEntity.getSsid();
            if (!TextUtils.isEmpty(ssid)) {
                deviceInfoEntity2.setSsid(ssid);
            }
            String imei = deviceInfoEntity.getImei();
            if (!TextUtils.isEmpty(imei)) {
                deviceInfoEntity2.setImei(imei);
            }
            String imsi = deviceInfoEntity.getImsi();
            if (!TextUtils.isEmpty(imsi)) {
                deviceInfoEntity2.setImsi(imsi);
            }
            String mac = deviceInfoEntity.getMac();
            if (!TextUtils.isEmpty(mac)) {
                deviceInfoEntity2.setMac(mac);
            }
        }
        if (appInfoEntity2 == null) {
            j0 = appInfoEntity;
        } else if (appInfoEntity != null) {
            appInfoEntity2.setMediationPlatform(appInfoEntity.getMediationPlatform());
            appInfoEntity2.setMediationVersion(appInfoEntity.getMediationVersion());
            appInfoEntity2.setMediationAppId(appInfoEntity.getMediationAppId());
            appInfoEntity2.setMediationAppKey(appInfoEntity.getMediationAppKey());
        }
    }

    public static String a(Context context) {
        if (com.smartdigimkt.m6.b.p().a("android_id") || !com.smartdigimkt.s6.d.a(com.smartdigimkt.m6.b.p().k()).a()) {
            return "";
        }
        if (m != null) {
            return m;
        }
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB != null) {
            if (context == null) {
                context = com.smartdigimkt.m6.b.p().k();
            }
            synchronized (m0) {
                try {
                    if (m != null) {
                        return m;
                    }
                    m = p.a(context, "sdm_sdk", b.a.f, "");
                    if (TextUtils.isEmpty(m)) {
                        DeviceInfoEntity deviceInfoEntity = i0;
                        if (deviceInfoEntity != null) {
                            String androidId = deviceInfoEntity.getAndroidId();
                            if (!TextUtils.isEmpty(androidId)) {
                                m = androidId;
                            }
                        }
                        if (TextUtils.isEmpty(m)) {
                            m = cVarB.getAid(context);
                        }
                        a("getAndroidId() >>> androidId: %s", m);
                        if (!TextUtils.isEmpty(m)) {
                            p.b(context, "sdm_sdk", b.a.f, m);
                        }
                    }
                    if (m == null) {
                        m = "";
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public static void a(int i2, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.smartdigimkt.l7.b.a().b((Runnable) new b(i2, str), 13);
    }

    public static String a(Context context, String str) {
        Signature[] signatureArr;
        Signature signature;
        if (com.smartdigimkt.m6.b.p().a(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(K)) {
            return K;
        }
        try {
            PackageInfo packageInfoC = c(context);
            if (packageInfoC != null && (signatureArr = packageInfoC.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(com.smartdigimkt.n8.b.a("TUQ1")).digest(signature.toByteArray());
                StringBuilder sb = new StringBuilder();
                for (byte b2 : bArrDigest) {
                    sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                    sb.append(":");
                }
                K = sb.substring(0, sb.length() - 1);
                return K;
            }
        } catch (Throwable unused) {
        }
        return "";
    }
}
