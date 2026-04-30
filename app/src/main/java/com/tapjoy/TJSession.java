package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0007J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u0003\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0012J\r\u0010%\u001a\u00020\u0014¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010(\u001a\u00020\u0014H\u0001¢\u0006\u0004\b'\u0010#¨\u0006)"}, d2 = {"Lcom/tapjoy/TJSession;", "", "", "getSessionId", "()Ljava/lang/String;", "", "getSessionLastDuration", "()Ljava/lang/Long;", "getSessionLastTime", "", "getSessionTotalCount", "()I", "getSessionWeeklyFrequency", "getSessionMonthlyFrequency", "getSessionLastLength", "getSessionTotalLength", "", "isSemiAutoSessionTrackingStarted", "()Z", "started", "", "setSemiAutoSessionTrackingStarted", "(Z)V", "Landroid/content/Context;", "applicationContext", "Ljava/util/Hashtable;", "flags", "setAutomaticSessionTracking", "(Landroid/content/Context;Ljava/util/Hashtable;)V", "Landroid/app/Activity;", "activity", "onActivityStart", "(Landroid/app/Activity;)V", "onActivityStop", "initSession", "()V", "startSession", "endSession", "getDuration", "reset$TapjoySDK_release", "reset", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJSession {

    @NotNull
    public static final TJSession INSTANCE = new TJSession();
    public static String a = "";
    public static Integer b;
    public static Integer c;
    public static Integer d;
    public static Long e;
    public static Long f;
    public static long g;
    public static Long h;
    public static volatile boolean i;
    public static boolean j;
    public static final TJKeyValueStorage k;
    public static boolean l;

    static {
        Context context = TapjoyConnectCore.getInstance().getContext();
        if (context != null) {
            TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
            k = tJKeyValueStorage;
            SharedPreferences sharedPreferences = context.getSharedPreferences("fiverocks", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            new TJPreferencesMigration(tJKeyValueStorage, sharedPreferences, MapsKt.mapOf(TuplesKt.to("fql", "pref_daily_frequency_last"), TuplesKt.to("fq", "pref_daily_frequency"), TuplesKt.to(com.smartdigimkt.b0.a.g0, "pref_session_total_count"), TuplesKt.to("std", "pref_session_total_duration"), TuplesKt.to("slt", "pref_session_last_time"), TuplesKt.to("sld", "pref_session_last_duration")), CollectionsKt.emptyList()).migrateAllKeysIfExists();
            int i2 = tJKeyValueStorage.getInt("pref_daily_frequency", 0);
            b = Integer.valueOf(Integer.bitCount(i2 & 127));
            c = Integer.valueOf(Integer.bitCount(i2 & LockFreeTaskQueueCore.MAX_CAPACITY_MASK));
            int i3 = tJKeyValueStorage.getInt("pref_session_total_count", 0);
            if (i3 > 0) {
                d = Integer.valueOf(i3);
            }
            long j2 = tJKeyValueStorage.getLong("pref_session_total_duration", 0L);
            if (j2 > 0) {
                e = Long.valueOf(j2);
            }
            long j3 = tJKeyValueStorage.getLong("pref_session_last_time", 0L);
            if (j3 > 0) {
                f = Long.valueOf(j3);
            }
            long j4 = tJKeyValueStorage.getLong("pref_session_last_duration", 0L);
            if (j4 > 0) {
                h = Long.valueOf(j4);
            }
        }
    }

    public final void endSession() {
        l = true;
        if (i) {
            i = false;
            TapjoyLog.i("The session ended");
            long jCurrentTimeMillis = System.currentTimeMillis() - g;
            TJKeyValueStorage tJKeyValueStorage = k;
            long j2 = (tJKeyValueStorage != null ? tJKeyValueStorage.getLong("pref_session_total_duration", 0L) : 0L) + jCurrentTimeMillis;
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_total_duration", Long.valueOf(j2));
            }
            e = Long.valueOf(j2);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_last_time", Long.valueOf(jCurrentTimeMillis2));
            }
            if (tJKeyValueStorage != null) {
                tJKeyValueStorage.setValue("pref_session_last_duration", Long.valueOf(jCurrentTimeMillis));
            }
            f = Long.valueOf(jCurrentTimeMillis2);
            h = Long.valueOf(jCurrentTimeMillis);
            com.tapjoy.internal.p.c.notifyObservers();
        }
    }

    public static String a() {
        TapjoyLog.i("generating sessionID...");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            UUID uuidRandomUUID = UUID.randomUUID();
            StringBuilder sb = new StringBuilder();
            sb.append(jCurrentTimeMillis);
            sb.append(uuidRandomUUID);
            String strSHA256 = TapjoyUtil.SHA256(sb.toString());
            Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
            return strSHA256;
        } catch (Exception e2) {
            TapjoyLog.e("unable to generate session id: " + e2);
            return "";
        }
    }

    @Nullable
    public final Long getDuration() {
        if (g > 0) {
            return Long.valueOf(System.currentTimeMillis() - g);
        }
        return null;
    }

    @NotNull
    public final String getSessionId() {
        if (a.length() == 0) {
            a = a();
        }
        return a;
    }

    @Nullable
    public final Long getSessionLastDuration() {
        return h;
    }

    @Nullable
    public final Long getSessionLastLength() {
        return h;
    }

    @Nullable
    public final Long getSessionLastTime() {
        return f;
    }

    public final int getSessionMonthlyFrequency() {
        Integer num = c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int getSessionTotalCount() {
        Integer num = d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final Long getSessionTotalLength() {
        return e;
    }

    public final int getSessionWeeklyFrequency() {
        Integer num = b;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void initSession() {
        if (l) {
            a = a();
            l = false;
        }
        if (startSession()) {
            com.tapjoy.internal.e.a(null);
        }
    }

    public final boolean isSemiAutoSessionTrackingStarted() {
        return j;
    }

    public final void onActivityStart(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStart: The given activity was null");
            return;
        }
        com.tapjoy.internal.h.a(activity.getApplication());
        com.tapjoy.internal.h.b++;
        com.tapjoy.internal.h.c.a = new WeakReference(activity);
        if (startSession()) {
            com.tapjoy.internal.e.a(activity);
        }
    }

    public final void onActivityStop(@Nullable Activity activity) {
        if (activity == null) {
            TapjoyLog.e("onActivityStop: The given activity was null");
            return;
        }
        int i2 = com.tapjoy.internal.h.b - 1;
        com.tapjoy.internal.h.b = i2;
        com.tapjoy.internal.h.c.a = null;
        if (i2 < 0) {
            com.tapjoy.internal.h.b = 0;
        }
        if (com.tapjoy.internal.h.b > 0) {
            return;
        }
        endSession();
    }

    @VisibleForTesting
    public final void reset$TapjoySDK_release() {
        TJKeyValueStorage tJKeyValueStorage = k;
        if (tJKeyValueStorage != null) {
            tJKeyValueStorage.reset();
        }
    }

    public final void setAutomaticSessionTracking(@NotNull Context applicationContext, @Nullable Hashtable<String, ?> flags) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (flags == null || !StringsKt.equals(String.valueOf(flags.get(TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING)), "true", true)) {
            com.tapjoy.internal.c.a(applicationContext);
        } else {
            TapjoyLog.i("Automatic session tracking is disabled.");
        }
    }

    public final void setSemiAutoSessionTrackingStarted(boolean started) {
        j = started;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean startSession() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJSession.startSession():boolean");
    }
}
