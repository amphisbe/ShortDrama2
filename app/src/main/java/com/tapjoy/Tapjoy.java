package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import com.tapjoy.internal.o1;
import com.tapjoy.internal.p1;
import com.tapjoy.internal.q1;
import com.tapjoy.internal.s1;
import com.tapjoy.internal.u1;
import java.util.Hashtable;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Tapjoy {
    @Deprecated
    public static void actionComplete(String str) {
    }

    public static boolean connect(Context context, String str) {
        u1 u1Var = q1.a;
        u1Var.getClass();
        u1Var.d = 0;
        return u1Var.e.a(context, str, null, null);
    }

    @Deprecated
    public static String getSupportURL() {
        return "";
    }

    @Deprecated
    public static void setActivity(Activity activity) {
    }

    @Deprecated
    public static void setGLSurfaceView(GLSurfaceView gLSurfaceView) {
    }

    @Deprecated
    public static void trackPurchase(String str, String str2, String str3, String str4) {
    }

    public static void addUserTag(String str) {
        q1.a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TJUser tJUser = TJUser.INSTANCE;
        Set<String> userTags = tJUser.getUserTags();
        if (userTags.add(str)) {
            tJUser.setUserTags(userTags);
        }
    }

    public static void awardCurrency(int i, TJAwardCurrencyListener tJAwardCurrencyListener) {
        u1 u1Var = q1.a;
        u1Var.getClass();
        if (!s1.a("awardCurrency")) {
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = u1Var.b;
            if (tJCurrency != null) {
                tJCurrency.awardCurrency(i, tJAwardCurrencyListener);
            }
        }
    }

    public static void clearUserTags() {
        q1.a.getClass();
        TJUser.INSTANCE.setUserTags(null);
    }

    public static void endSession() {
        q1.a.getClass();
        if (s1.a("endSession")) {
            com.tapjoy.internal.c.a();
            TJSession tJSession = TJSession.INSTANCE;
            tJSession.setSemiAutoSessionTrackingStarted(false);
            tJSession.endSession();
        }
    }

    public static void getCurrencyBalance(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        u1 u1Var = q1.a;
        u1Var.getClass();
        if (!s1.a("getCurrencyBalance")) {
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = u1Var.b;
            if (tJCurrency != null) {
                tJCurrency.getCurrencyBalance(tJGetCurrencyBalanceListener);
            }
        }
    }

    public static String getCustomParameter() {
        q1.a.getClass();
        return TapjoyConnectCore.getInstance().getCustomParameter();
    }

    public static TJLogLevel getLoggingLevel() {
        q1.a.getClass();
        return TapjoyLog.getLoggingLevel();
    }

    public static int getMaxLevel() {
        q1.a.getClass();
        return TJUser.INSTANCE.getUserMaxLevel();
    }

    public static boolean getOptOutAdvertisingID(Context context) {
        q1.a.getClass();
        return TJTracking.INSTANCE.getOptOutAdvertisingID(context);
    }

    public static TJPlacement getPlacement(String str, TJPlacementListener tJPlacementListener) {
        TJPlacement tJPlacement;
        q1.a.getClass();
        synchronized (TJPlacementManager.a) {
            tJPlacement = new TJPlacement(TJPlacementManager.a(str, false), tJPlacementListener);
        }
        return tJPlacement;
    }

    public static TJPrivacyPolicy getPrivacyPolicy() {
        q1.a.getClass();
        return TJPrivacyPolicy.getInstance();
    }

    @Deprecated
    public static String getSupportURL(String str) {
        return "";
    }

    public static String getUserID() {
        q1.a.getClass();
        return TJUser.INSTANCE.getUserID();
    }

    public static int getUserLevel() {
        q1.a.getClass();
        return TJUser.INSTANCE.getUserLevel();
    }

    public static TJSegment getUserSegment() {
        q1.a.getClass();
        return TJUser.INSTANCE.getUserSegment();
    }

    public static Set<String> getUserTags() {
        q1.a.getClass();
        return TJUser.INSTANCE.getUserTags();
    }

    public static String getVersion() {
        q1.a.getClass();
        return "14.4.0";
    }

    public static boolean isConnected() {
        q1.a.getClass();
        return TapjoyConnectCore.getInstance().isConnected();
    }

    public static void loadSharedLibrary() {
        try {
            System.loadLibrary("tapjoy");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static void onActivityStart(Activity activity) {
        TapjoyUtil.runOnMainThread(new o1(activity));
    }

    public static void onActivityStop(Activity activity) {
        TapjoyUtil.runOnMainThread(new p1(activity));
    }

    public static void optOutAdvertisingID(Context context, boolean z) {
        q1.a.getClass();
        TJTracking.INSTANCE.optOutAdvertisingID(context, z);
    }

    public static void removeUserTag(String str) {
        q1.a.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TJUser tJUser = TJUser.INSTANCE;
        Set<String> userTags = tJUser.getUserTags();
        if (userTags.remove(str)) {
            tJUser.setUserTags(userTags);
        }
    }

    public static void setCustomParameter(String str) {
        q1.a.getClass();
        TapjoyConnectCore.getInstance().setCustomParameter(str);
    }

    @Deprecated
    public static void setDebugEnabled(boolean z) {
        q1.a.getClass();
        TapjoyLog.setDebugEnabled(z);
    }

    public static void setEarnedCurrencyListener(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        u1 u1Var = q1.a;
        if (u1Var.b == null || !s1.a("setEarnedCurrencyListener")) {
            return;
        }
        u1Var.b.setEarnedCurrencyListener(tJEarnedCurrencyListener);
    }

    public static void setLoggingLevel(TJLogLevel tJLogLevel) {
        q1.a.getClass();
        if (TapjoyAppSettings.INSTANCE.getLoggingLevel() == null) {
            TapjoyLog.setLoggingLevel(tJLogLevel, false);
        } else {
            TapjoyLog.w("Server-side logging enabled. Cannot override.");
        }
    }

    public static void setMaxLevel(int i) {
        q1.a.getClass();
        TJUser.INSTANCE.setUserMaxLevel(i);
    }

    public static void setUserID(String str, TJSetUserIDListener tJSetUserIDListener) {
        q1.a.b(str, tJSetUserIDListener);
    }

    public static void setUserLevel(int i) {
        q1.a.getClass();
        TJUser.INSTANCE.setUserLevel(i);
    }

    public static void setUserSegment(TJSegment tJSegment) {
        q1.a.getClass();
        TJUser.INSTANCE.setUserSegment(tJSegment);
    }

    public static void setUserTags(Set<String> set) {
        q1.a.getClass();
        TJUser.INSTANCE.setUserTags(set);
    }

    public static void spendCurrency(int i, TJSpendCurrencyListener tJSpendCurrencyListener) {
        u1 u1Var = q1.a;
        u1Var.getClass();
        if (!s1.a("spendCurrency")) {
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Tapjoy SDK is not connected");
            }
        } else {
            TJCurrency tJCurrency = u1Var.b;
            if (tJCurrency != null) {
                tJCurrency.spendCurrency(i, tJSpendCurrencyListener);
            }
        }
    }

    public static void startSession() {
        q1.a.getClass();
        if (s1.a("startSession")) {
            com.tapjoy.internal.c.a();
            TJSession.INSTANCE.initSession();
        }
    }

    public static void trackPurchase(String str, double d) {
        q1.a.getClass();
        TJPurchases.INSTANCE.trackPurchase(str, Double.valueOf(d));
    }

    public static boolean connect(Context context, String str, Hashtable<String, ?> hashtable) {
        u1 u1Var = q1.a;
        u1Var.d = 0;
        return u1Var.e.a(context, str, hashtable, null);
    }

    @Deprecated
    public static void trackPurchase(String str, String str2, double d, String str3) {
        q1.a.getClass();
        TJPurchases.INSTANCE.trackPurchase(str2, Double.valueOf(d));
    }

    public static synchronized boolean connect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        u1 u1Var;
        u1Var = q1.a;
        u1Var.d = 0;
        return u1Var.e.a(context, str, hashtable, tJConnectListener);
    }
}
