package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.tapjoy.TJTracking;
import com.tapjoy.internal.k1;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0017J\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0017J\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0017J\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0017J\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b&\u0010\u0014J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0014J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0014J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0017J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u0017J\u000f\u0010,\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010-\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b-\u0010\u0014¨\u0006."}, d2 = {"Lcom/tapjoy/TJTracking;", "", "", "init", "()V", "Landroid/content/Context;", AdminPermission.CONTEXT, "fetchAdvertisingID", "(Landroid/content/Context;)V", "", "optOut", "optOutAdvertisingID", "(Landroid/content/Context;Z)V", "getOptOutAdvertisingID", "(Landroid/content/Context;)Z", "", "id", "setAppSetID", "(Ljava/lang/String;)V", "getAppSetID", "()Ljava/lang/String;", "getAdvertisingID", "isAdvertisingIdPresent", "()Z", "getAndroidID", "isAndroidIdPresent", "getInstallID", "isGpsManifestConfigured", "isGpsAvailable", "isLegacyIdFallbackAllowed", "isGooglePlayServiceIntegrated", "isAdvertisingIdAllowed", "", "getPackagedGpsVersion", "()Ljava/lang/Integer;", "", "getDeviceGpsVersion", "()Ljava/lang/Long;", "getAndroidIDIfAllowed", "getAdvertisingIdIfAllowed", "getAdTrackingEnableIfPresent", "getTestID", "getAdIdCheckDisabled", "getLegacyIdFallbackAllowed", "getUnityAdsIdfi", "getLevelPlayAuid", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJTracking {
    public static String a = null;
    public static String b = null;
    public static String c = "";
    public static String d = "";
    public static String e = "";
    public static String f = "";
    public static String g = "";
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static long m;
    public static int n;
    public static boolean o;
    public static boolean p;
    public static AdvertisingIdClient.Info q;
    public static SharedPreferences r;

    @NotNull
    public static final TJTracking INSTANCE = new TJTracking();
    public static final Lazy s = LazyKt.lazy(k1.a);

    public static final void a(Context context) {
        if (context != null) {
            INSTANCE.fetchAdvertisingID(context);
        }
    }

    public final boolean getOptOutAdvertisingID(@Nullable Context context) {
        if (context == null) {
            return false;
        }
        r = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
        return !isAdvertisingIdAllowed();
    }

    public final void optOutAdvertisingID(@Nullable final Context context, boolean optOut) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit = (context == null || (sharedPreferences = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0)) == null) ? null : sharedPreferences.edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, optOut);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
        if (Tapjoy.isConnected()) {
            if (optOut) {
                c = "";
            } else if (c.length() == 0 || Intrinsics.areEqual(c, "00000000-0000-0000-0000-000000000000")) {
                h = false;
                ((ExecutorService) s.getValue()).submit(new Runnable() { // from class: iLLI丨I.L丨lLLL
                    @Override // java.lang.Runnable
                    public final void run() {
                        TJTracking.a(context);
                    }
                });
            }
        }
    }

    public static String a() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences != null) {
            String str = "";
            String string = sharedPreferences.getString(TapjoyConstants.PREF_INSTALL_ID, "");
            if (string != null) {
                Intrinsics.checkNotNull(string);
                str = string;
            }
            d = str;
            if (str.length() == 0) {
                try {
                    String strSHA256 = TapjoyUtil.SHA256(UUID.randomUUID().toString() + System.currentTimeMillis());
                    Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
                    d = strSHA256;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_INSTALL_ID, d);
                    editorEdit.apply();
                } catch (Exception e2) {
                    TapjoyLog.d("Error generating install id: " + e2.getMessage());
                }
            }
        }
        return d;
    }

    public static String b() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences != null) {
            String str = "";
            String string = sharedPreferences.getString(TapjoyConstants.PREF_TEST_ID, "");
            if (string != null) {
                Intrinsics.checkNotNull(string);
                str = string;
            }
            f = str;
            if (str.length() == 0) {
                try {
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    f = string2;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString(TapjoyConstants.PREF_TEST_ID, f);
                    editorEdit.apply();
                } catch (Exception e2) {
                    TapjoyLog.d("Error generating test id: " + e2.getMessage());
                }
            }
        }
        return f;
    }

    public final void fetchAdvertisingID(@Nullable Context context) {
        if (h || context == null) {
            return;
        }
        try {
            a(context, !isLegacyIdFallbackAllowed());
            h = true;
        } catch (Exception e2) {
            TapjoyLog.e("Error fetching advertising id: " + e2.getMessage());
        }
    }

    public final boolean getAdIdCheckDisabled() {
        return o;
    }

    @NotNull
    public final String getAdvertisingID() {
        return c;
    }

    @NotNull
    public final String getAndroidID() {
        return e;
    }

    @NotNull
    public final String getAppSetID() {
        return g;
    }

    @Nullable
    public final Long getDeviceGpsVersion() {
        long j2 = m;
        if (j2 != 0) {
            return Long.valueOf(j2);
        }
        return null;
    }

    @NotNull
    public final String getInstallID() {
        return d;
    }

    public final boolean getLegacyIdFallbackAllowed() {
        return p;
    }

    @Nullable
    public final String getLevelPlayAuid() {
        return b;
    }

    @Nullable
    public final Integer getPackagedGpsVersion() {
        int i2 = n;
        if (i2 != 0) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    @NotNull
    public final String getTestID() {
        return f;
    }

    @Nullable
    public final String getUnityAdsIdfi() {
        return a;
    }

    public final boolean isAdvertisingIdAllowed() {
        SharedPreferences sharedPreferences = r;
        if (sharedPreferences == null || !sharedPreferences.contains(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID)) {
            return true;
        }
        return !(r != null ? r0.getBoolean(TapjoyConstants.PREF_OPTOUT_ADVERTISING_ID, false) : false);
    }

    public final boolean isAdvertisingIdPresent() {
        return c.length() > 0;
    }

    public final boolean isAndroidIdPresent() {
        return e.length() > 0;
    }

    public final boolean isGpsAvailable() {
        return k;
    }

    public final boolean isGpsManifestConfigured() {
        return l;
    }

    public final void setAppSetID(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        g = id;
    }

    public final boolean getAdTrackingEnableIfPresent() {
        if (isAdvertisingIdPresent()) {
            return i;
        }
        return false;
    }

    @NotNull
    public final String getAdvertisingIdIfAllowed() {
        if (isAdvertisingIdPresent() && isAdvertisingIdAllowed()) {
            return c;
        }
        return "";
    }

    @Nullable
    public final String getAndroidIDIfAllowed() {
        if ((isLegacyIdFallbackAllowed() && !isAdvertisingIdPresent()) || !isGooglePlayServiceIntegrated()) {
            return e;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void init() {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJTracking.init():void");
    }

    public final boolean isGooglePlayServiceIntegrated() {
        String connectFlagValue = TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK);
        if ((k || l) && connectFlagValue != null && Intrinsics.areEqual(connectFlagValue, "true")) {
            return false;
        }
        return true;
    }

    public final boolean isLegacyIdFallbackAllowed() {
        if (TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK) != null && Intrinsics.areEqual(TapjoyConnectCore.getInstance().getConnectFlagValue(TapjoyConnectFlag.ALLOW_LEGACY_ID_FALLBACK), "true")) {
            return true;
        }
        return false;
    }

    public final void a(Context context, boolean z) {
        boolean z2;
        long longVersionCode;
        TapjoyLog.d("Looking for Google Play Services...");
        if (k && l) {
            TapjoyLog.d("Packaged Google Play Services found, fetching advertisingID...");
            TapjoyLog.d("Packaged Google Play Services version: " + n);
            if (isAdvertisingIdAllowed()) {
                try {
                    q = AdvertisingIdClient.getAdvertisingIdInfo(context);
                    z2 = true;
                } catch (Error | Exception unused) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            j = z2;
            try {
                TapjoyLog.d("Device's Google Play Services version: " + m);
            } catch (Exception unused2) {
                TapjoyLog.d("Error getting device's Google Play Services version");
            }
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    longVersionCode = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).getLongVersionCode();
                } else {
                    longVersionCode = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
                }
                m = longVersionCode;
                TapjoyLog.d("Device's Google Play Services version: " + longVersionCode);
            } catch (Exception unused3) {
                TapjoyLog.d("Error getting device's Google Play Services version");
            }
            if (j) {
                AdvertisingIdClient.Info info = q;
                String id = info != null ? info.getId() : null;
                c = id != null ? id : "";
                i = !(q != null ? r8.isLimitAdTrackingEnabled() : true);
                TapjoyLog.d("Found advertising ID: " + c);
                TapjoyLog.d("Is ad tracking enabled: " + i);
                return;
            }
            TapjoyLog.d("Error getting advertisingID from Google Play Services");
            if (z) {
                i = false;
                if (isAdvertisingIdAllowed()) {
                    c = "00000000-0000-0000-0000-000000000000";
                    j = true;
                    return;
                } else {
                    c = "";
                    j = false;
                    return;
                }
            }
            return;
        }
        TapjoyLog.i("Google Play Services not found");
    }
}
