package com.bytedance.sdk.openadsdk.mediation.Rct.LQ;

import com.facebook.internal.AnalyticsEvents;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY {
    public static String ax = "Waterfall_Ad_Loader";
    public static String cHk = "Cache";
    public static String gb = "Init";
    public static String gq = "Server_Bidding_Ad_Loader";
    public static String jK = "Client_Bidding_Ad_Loader";
    public static String pFY = "Ad_Loader";

    public static String gb(int i) {
        return i != 1 ? i != 3 ? i != 7 ? i != 8 ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : "FullVideo" : "RewardVideo" : "Splash" : "Banner";
    }
}
