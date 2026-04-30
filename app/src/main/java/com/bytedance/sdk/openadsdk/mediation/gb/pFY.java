package com.bytedance.sdk.openadsdk.mediation.gb;

import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class pFY {
    private static final Set<String> gb;

    public static List<String> gb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PAGMConst.ADN_NAME_PANGLE);
        arrayList.add("admob");
        arrayList.add("unity");
        arrayList.add(PAGMConst.ADN_NAME_APPLOVIN);
        arrayList.add("ironsource");
        arrayList.add(PAGMConst.ADN_NAME_MINTEGRAL);
        arrayList.add(PAGMConst.ADN_NAME_LIFTOFF);
        arrayList.add(PAGMConst.ADN_NAME_BIGO);
        arrayList.add("gam");
        arrayList.add(PAGMConst.ADN_NAME_DTEXCHANGE);
        arrayList.add(PAGMConst.ADN_NAME_CHARTBOOST);
        arrayList.add(PAGMConst.ADN_NAME_LINE);
        arrayList.add(PAGMConst.ADN_NAME_INMOBI);
        arrayList.add(PAGMConst.ADN_NAME_WEBEYE);
        return arrayList;
    }

    static {
        HashSet hashSet = new HashSet();
        gb = hashSet;
        hashSet.add("com.bytedance.sdk.openadsdk.adapter.PangleMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.unity.UnityMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.ironsource.IronSourceMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.bigo.BigoMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.gam.GoogleAdManagerMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.dtexchange.DTExchangeMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.chartboost.ChartboostMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.line.LineMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.webeye.WebEyeMediationAdapter");
    }

    public static String gb(String str) {
        if (PAGMConst.ADN_NAME_PANGLE.equals(str)) {
            return "com.bytedance.sdk.openadsdk.adapter.PangleMediationAdapter";
        }
        if ("unity".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.unity.UnityMediationAdapter";
        }
        if ("admob".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_APPLOVIN.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinMediationAdapter";
        }
        if ("ironsource".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.ironsource.IronSourceMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_MINTEGRAL.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_LIFTOFF.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_BIGO.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.bigo.BigoMediationAdapter";
        }
        if ("gam".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.gam.GoogleAdManagerMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_DTEXCHANGE.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.dtexchange.DTExchangeMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_CHARTBOOST.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.chartboost.ChartboostMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_LINE.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.line.LineMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_INMOBI.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiMediationAdapter";
        }
        if (PAGMConst.ADN_NAME_WEBEYE.equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.webeye.WebEyeMediationAdapter";
        }
        if ("test".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.test.TestMediationAdapter";
        }
        return "";
    }
}
