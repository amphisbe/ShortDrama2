package com.tapjoy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.tapjoy.internal.b1;
import com.tapjoy.internal.e1;
import com.tapjoy.internal.g1;
import com.tapjoy.internal.h1;
import com.tapjoy.internal.i1;
import com.tapjoy.internal.t0;
import com.tapjoy.internal.u0;
import com.tapjoy.internal.v1;
import com.tapjoy.internal.w0;
import com.tapjoy.internal.y0;
import com.tapjoy.internal.z0;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TapjoyConnectCore {
    public static TapjoyConnectCore j = new TapjoyConnectCore();
    public PackageManager f;
    public Context a = null;
    public TJConnectListener b = null;
    public boolean c = false;
    public String d = "";
    public String e = "";
    public Hashtable g = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;
    public final ConcurrentLinkedQueue h = new ConcurrentLinkedQueue();
    public final ExecutorService i = Executors.newSingleThreadExecutor();

    public final /* synthetic */ void a(int i, String str) {
        TJConnectListener tJConnectListener = this.b;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i, str);
        }
    }

    public final void b(final int i, final String str) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.l1IIi1丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f15367ill.a(i, str);
            }
        });
    }

    public void release() {
        j = null;
        TapjoyLog.d("Releasing core static instance.");
    }

    public static TapjoyConnectCore getInstance() {
        if (j == null) {
            j = new TapjoyConnectCore();
        }
        return j;
    }

    public void addConnectFlag(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2.concat("/");
        }
        this.g.put(str, str2);
    }

    public final /* synthetic */ void b() {
        new w0().a(this.b);
    }

    public final /* synthetic */ void c() {
        new TJAppSetId().fetch(this.a, new TJTaskHandler() { // from class: iLLI丨I.I丨Ii
            @Override // com.tapjoy.TJTaskHandler
            public final void onComplete(Object obj) {
                this.f30082IL1Iii.a((String) obj);
            }
        });
    }

    public final /* synthetic */ void d() {
        TJTracking.INSTANCE.fetchAdvertisingID(getContext());
    }

    public Map<String, String> getBaseURLParams() {
        t0 t0Var = new t0();
        HashMap params = new HashMap();
        g1 g1Var = t0Var.f;
        g1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Boolean bool = g1Var.a;
        String str = "0";
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_BELOW_CONSENT_AGE, bool != null ? bool.booleanValue() ? "1" : "0" : null, true);
        Boolean bool2 = g1Var.b;
        if (bool2 == null) {
            str = null;
        } else if (bool2.booleanValue()) {
            str = "1";
        }
        TapjoyUtil.safePut(params, "gdpr", str, true);
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_USER_CONSENT, g1Var.c, true);
        TapjoyUtil.safePut(params, TapjoyConstants.PREF_US_PRIVACY, g1Var.d, true);
        t0Var.g.a(params);
        h1 h1Var = t0Var.c;
        if (h1Var != null) {
            Intrinsics.checkNotNullParameter(params, "params");
            TapjoyUtil.safePut(params, TJVerifierKt.TJC_VERIFIER, h1Var.a, true);
            Boolean bool3 = h1Var.b;
            TapjoyUtil.safePut(params, com.smartdigimkt.w7.a.y0, bool3 != null ? bool3.toString() : null, true);
            TapjoyUtil.safePut(params, "test_id", h1Var.f, true);
            TapjoyUtil.safePut(params, "install_id", h1Var.g, true);
            TapjoyUtil.safePut(params, "plugin", h1Var.e, true);
            TapjoyUtil.safePut(params, "sdk_type", h1Var.c, true);
            TapjoyUtil.safePut(params, "library_version", h1Var.h, true);
            TapjoyUtil.safePut(params, "library_revision", h1Var.i, true);
            TapjoyUtil.safePut(params, "bridge_version", h1Var.j, true);
            TapjoyUtil.safePut(params, "installed", h1Var.d);
            i1 i1Var = h1Var.k;
            i1Var.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            TapjoyUtil.safePut(params, "session_id", i1Var.a, true);
            TapjoyUtil.safePut(params, "fq7", i1Var.g);
            TapjoyUtil.safePut(params, "fq30", i1Var.h);
            TapjoyUtil.safePut(params, "session_total_count", i1Var.d);
            TapjoyUtil.safePut(params, "session_total_length", i1Var.e);
            TapjoyUtil.safePut(params, "session_last_at", i1Var.c);
            TapjoyUtil.safePut(params, "session_last_length", i1Var.b);
            TapjoyUtil.safePut(params, "session_duration", i1Var.f);
        }
        com.tapjoy.internal.p0 p0Var = t0Var.d;
        p0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "app_id", p0Var.a, true);
        TapjoyUtil.safePut(params, "app_version", p0Var.d, true);
        TapjoyUtil.safePut(params, "app_group_id", p0Var.h, true);
        TapjoyUtil.safePut(params, "pkg_ver", p0Var.f, true);
        TapjoyUtil.safePut(params, "pkg_rev", p0Var.g, true);
        TapjoyUtil.safePut(params, "pkg_id", p0Var.e, true);
        TapjoyUtil.safePut(params, "category", p0Var.i, true);
        e1 e1Var = p0Var.j;
        e1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "cp", e1Var.a, true);
        y0 y0Var = t0Var.e;
        y0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "managed_device_id", y0Var.a, true);
        TapjoyUtil.safePut(params, "device_name", y0Var.e, true);
        TapjoyUtil.safePut(params, "device_type", y0Var.b, true);
        TapjoyUtil.safePut(params, "connection_type", y0Var.c, true);
        TapjoyUtil.safePut(params, "connection_subtype", y0Var.d, true);
        TapjoyUtil.safePut(params, MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, y0Var.f);
        TapjoyUtil.safePut(params, "brightness", y0Var.h);
        TapjoyUtil.safePut(params, "battery", y0Var.g);
        TapjoyUtil.safePut(params, "display_w", y0Var.i);
        TapjoyUtil.safePut(params, "display_h", y0Var.j);
        TapjoyUtil.safePut(params, "display_d", y0Var.k);
        TapjoyUtil.safePut(params, "screen_density", y0Var.k);
        z0 z0Var = y0Var.l;
        z0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, com.smartdigimkt.b0.a.H1, z0Var.a, true);
        b1 b1Var = y0Var.n;
        b1Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "advertising_id", b1Var.e, true);
        TapjoyUtil.safePut(params, "platform", b1Var.f, true);
        TapjoyUtil.safePut(params, com.smartdigimkt.b0.a.h1, b1Var.g, true);
        TapjoyUtil.safePut(params, "language_code", b1Var.a, true);
        TapjoyUtil.safePut(params, "theme", b1Var.i, true);
        TapjoyUtil.safePut(params, "timezone", b1Var.h, true);
        TapjoyUtil.safePut(params, "store", b1Var.b, true);
        TapjoyUtil.safePut(params, "store_view", String.valueOf(b1Var.c), true);
        TapjoyUtil.safePut(params, "ad_tracking_enabled", String.valueOf(b1Var.d), true);
        com.tapjoy.internal.n0 n0Var = b1Var.j;
        n0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "android_id", n0Var.d, true);
        TapjoyUtil.safePut(params, "device_manufacturer", n0Var.e, true);
        TapjoyUtil.safePut(params, "installer", n0Var.b, true);
        TapjoyUtil.safePut(params, "ad_id_check_disabled", String.valueOf(n0Var.i), true);
        TapjoyUtil.safePut(params, "legacy_id_fallback_allowed", String.valueOf(n0Var.j), true);
        TapjoyUtil.safePut(params, "packaged_gps_version", n0Var.g, true);
        TapjoyUtil.safePut(params, "device_gps_version", n0Var.f, true);
        TapjoyUtil.safePut(params, "optout_adid", String.valueOf(n0Var.h), true);
        TapjoyUtil.safePut(params, "app_set_id", n0Var.c, true);
        TapjoyUtil.safePut(params, "pkg_sign", n0Var.k, true);
        TapjoyUtil.safePut(params, "screen_layout_size", n0Var.a);
        TapjoyUtil.safePut(params, "avail_disk", n0Var.l);
        TapjoyUtil.safePut(params, "total_disk", n0Var.m);
        TapjoyUtil.safePut(params, "target_sdk", n0Var.q);
        TapjoyUtil.safePut(params, "min_sdk", n0Var.p);
        TapjoyUtil.safePut(params, "ad_unit_theme_changed", String.valueOf(n0Var.n), true);
        TapjoyUtil.safePut(params, "web_theme_changed", String.valueOf(n0Var.o), true);
        u0 u0Var = y0Var.m;
        u0Var.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        TapjoyUtil.safePut(params, "carrier_name", u0Var.a, true);
        TapjoyUtil.safePut(params, "carrier_country_code", u0Var.c, true);
        TapjoyUtil.safePut(params, "mobile_network_code", u0Var.e, true);
        TapjoyUtil.safePut(params, "mobile_country_code", u0Var.d, true);
        TapjoyUtil.safePut(params, "country_sim", u0Var.f, true);
        TapjoyUtil.safePut(params, "timestamp", Long.valueOf(t0Var.b));
        return params;
    }

    public String getConnectFlagValue(String str) {
        Hashtable hashtable = this.g;
        return (hashtable == null || hashtable.get(str) == null) ? "" : this.g.get(str).toString();
    }

    @Nullable
    public Context getContext() {
        if (this.a == null) {
            Context context = com.tapjoy.internal.h.a;
            if (context == null) {
                WeakReference weakReference = com.tapjoy.internal.h.c.a;
                context = (Context) (weakReference != null ? weakReference.get() : null);
            }
            this.a = context;
        }
        return this.a;
    }

    public String getCustomParameter() {
        return this.d;
    }

    public String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public String getRedirectDomain() {
        return this.e;
    }

    public boolean isConnected() {
        return this.c;
    }

    public boolean isViewOpen() {
        TapjoyLog.d("isViewOpen: " + this.h.size());
        return !this.h.isEmpty();
    }

    public void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        if (hashtable != null) {
            this.g.putAll(hashtable);
            com.tapjoy.internal.h0 h0Var = v1.c.a;
            h0Var.getClass();
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : hashtable.entrySet()) {
                String key = (String) com.tapjoy.internal.h0.f.get(entry.getKey());
                if (key == null) {
                    key = entry.getKey();
                }
                h0Var.c.a.remove(key);
                map.put(key, entry.getValue());
            }
            h0Var.d.a = map;
            h0Var.setChanged();
        }
        this.b = tJConnectListener;
        try {
            a(context, str);
            a();
        } catch (TapjoyIntegrationException e) {
            TapjoyLog.e(e.getMessage());
            b(1, e.getMessage());
            com.tapjoy.internal.p.b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e2) {
            TapjoyLog.e(e2.getMessage());
            b(2, e2.getMessage());
            com.tapjoy.internal.p.b.notifyObservers(Boolean.FALSE);
        }
    }

    public void setConnected(boolean z) {
        this.c = z;
    }

    public void setCustomParameter(String str) {
        this.d = str;
    }

    public void viewDidClose(String str) {
        TapjoyLog.d("viewDidClose: " + str);
        this.h.remove(str);
        com.tapjoy.internal.p.d.notifyObservers();
    }

    public void viewWillOpen(String str) {
        TapjoyLog.d("viewWillOpen: " + str);
        this.h.offer(str);
    }

    public final void a() {
        this.i.execute(new Runnable() { // from class: iLLI丨I.L丨1l
            @Override // java.lang.Runnable
            public final void run() {
                this.f15353ill.c();
            }
        });
    }

    public final /* synthetic */ void a(String str) {
        TJTracking.INSTANCE.setAppSetID(str);
        this.i.execute(new Runnable() { // from class: iLLI丨I.丨iI丨丨LLl
            @Override // java.lang.Runnable
            public final void run() {
                this.f15384ill.b();
            }
        });
    }

    public final void a(Context context, String str) {
        this.a = context;
        this.f = context.getPackageManager();
        TJApiDecoded.INSTANCE.decode(str);
        TJTracking.INSTANCE.init();
        v1.c.a();
        TJPrivacyPolicy.getInstance().a(context);
        this.i.submit(new Runnable() { // from class: iLLI丨I.llI
            @Override // java.lang.Runnable
            public final void run() {
                this.f15372ill.d();
            }
        });
        if (this.g == null) {
            this.g = new Hashtable();
        }
        try {
            PackageManager packageManager = this.f;
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.a.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    for (String str2 : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy." + str2);
                        if (string != null) {
                            TapjoyLog.d("Found manifest flag: " + str2 + ", " + string);
                            addConnectFlag(str2, string);
                        }
                    }
                    TapjoyLog.d("Metadata successfully loaded");
                } else {
                    TapjoyLog.d("No metadata present.");
                }
            }
        } catch (Exception e) {
            TapjoyLog.e("Error reading manifest meta-data -- " + e);
        }
        int identifier = this.a.getResources().getIdentifier("raw/tapjoy_config", null, this.a.getPackageName());
        if (identifier != 0) {
            try {
                Properties properties = new Properties();
                properties.load(this.a.getResources().openRawResource(identifier));
                Enumeration enumerationKeys = properties.keys();
                while (enumerationKeys.hasMoreElements()) {
                    try {
                        String str3 = (String) enumerationKeys.nextElement();
                        addConnectFlag(str3, (String) properties.get(str3));
                    } catch (ClassCastException unused) {
                        TapjoyLog.e("Error parsing configuration properties in tapjoy_config.txt");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        TJIntegrationCheck.INSTANCE.integrationCheck();
        this.e = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
        if (this.g != null) {
            TapjoyLog.i("Connect Flags:");
            TapjoyLog.i("--------------------");
            for (Map.Entry entry : this.g.entrySet()) {
                TapjoyLog.i("key: " + ((String) entry.getKey()) + ", value: " + Uri.encode(entry.getValue().toString()));
            }
            TapjoyLog.i("hostURL: [" + getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL) + "]");
            TapjoyLog.i("redirectDomain: [" + this.e + "]");
            TapjoyLog.i("--------------------");
        }
        new TapjoyCache(context);
    }
}
