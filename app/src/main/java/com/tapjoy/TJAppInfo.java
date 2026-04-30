package com.tapjoy;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import com.tapjoy.sdk.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0007J\u0017\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0007J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/tapjoy/TJAppInfo;", "", "", "getInstallTime", "()J", "", "getInstaller", "()Ljava/lang/String;", "getPkgId", "getPkgVer", "", "getPkgRev", "()Ljava/lang/Integer;", "getPkgSign", "getAppVersion", "appGroupId", "", "setAppGroupId", "(Ljava/lang/String;)V", "getAppGroupId", "getAppCategory", "deviceID", "setManagedDeviceID", "getManagedDeviceID", "getTargetSdkVersion", "getMinSdkVersion", "", "getAdUnitThemeChanged", "()Ljava/lang/Boolean;", "getWebThemeChanged", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJAppInfo {

    @NotNull
    public static final TJAppInfo INSTANCE = new TJAppInfo();
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final Integer f;
    public static final Integer g;
    public static final Integer h;
    public static final Boolean i;
    public static final Boolean j;
    public static String k;
    public static final String l;
    public static String m;
    public static final TJKeyValueStorage n;

    public static boolean a(PackageManager packageManager, String str, String str2) {
        ActivityInfo activityInfo;
        try {
            activityInfo = packageManager.getActivityInfo(new ComponentName(str, str2), 0);
            Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
        } catch (Exception unused) {
        }
        return activityInfo.getThemeResource() != R.style.TranslucentTheme;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:17:0x0074). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f4 -> B:54:0x00f5). Please report as a decompilation issue!!! */
    static {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAppInfo.<clinit>():void");
    }

    @Nullable
    public final Boolean getAdUnitThemeChanged() {
        return i;
    }

    @Nullable
    public final String getAppCategory() {
        return l;
    }

    @Nullable
    public final String getAppGroupId() {
        return k;
    }

    @Nullable
    public final String getAppVersion() {
        return a;
    }

    public final long getInstallTime() {
        TJKeyValueStorage tJKeyValueStorage = n;
        long j2 = tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_installed", 0L) : 0L;
        if (j2 != 0) {
            return j2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (tJKeyValueStorage != null) {
            tJKeyValueStorage.setValue("pref_installed", Long.valueOf(jCurrentTimeMillis));
        }
        return jCurrentTimeMillis;
    }

    @Nullable
    public final String getInstaller() {
        return b;
    }

    @Nullable
    public final String getManagedDeviceID() {
        return m;
    }

    @Nullable
    public final Integer getMinSdkVersion() {
        return h;
    }

    @Nullable
    public final String getPkgId() {
        return c;
    }

    @Nullable
    public final Integer getPkgRev() {
        return f;
    }

    @Nullable
    public final String getPkgSign() {
        return d;
    }

    @Nullable
    public final String getPkgVer() {
        return e;
    }

    @Nullable
    public final Integer getTargetSdkVersion() {
        return g;
    }

    @Nullable
    public final Boolean getWebThemeChanged() {
        return j;
    }

    public final void setAppGroupId(@Nullable String appGroupId) {
        k = appGroupId;
    }

    public final void setManagedDeviceID(@Nullable String deviceID) {
        m = deviceID;
    }
}
