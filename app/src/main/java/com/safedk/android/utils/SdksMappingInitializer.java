package com.safedk.android.utils;

import com.google.android.gms.ads.MobileAds;
import com.mbridge.msdk.out.MBConfiguration;
import java.util.TreeMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes7.dex */
public class SdksMappingInitializer {
    private static final String TAG = "SdksMappingInitializer";

    public static void init(TreeMap<String, String> treeMap, TreeMap<String, String> treeMap2, TreeMap<String, String> treeMap3, TreeMap<String, String> treeMap4, TreeMap<String, String> treeMap5) {
        treeMap.put(h.d, "LiftoffMonetize");
        treeMap2.put(h.d, "217e8f437c9fc4244d6e74653ac8a8c7");
        treeMap4.put(h.d, h.d);
        treeMap5.put("com.applovin.mediation.adapters.VungleMediationAdapter", "217e8f437c9fc4244d6e74653ac8a8c7");
        treeMap.put(h.j, "TapJoy");
        treeMap2.put(h.j, "940b83f1ad78b0b116e4c90e5a0e474c");
        treeMap4.put(h.j, h.j);
        treeMap5.put("com.applovin.mediation.adapters.TapjoyMediationAdapter", "940b83f1ad78b0b116e4c90e5a0e474c");
        treeMap.put(h.o, "Mintegral");
        treeMap4.put(MBConfiguration.LOG_TAG, h.o);
        treeMap2.put(h.o, "1be9e72506f3307ce6a9e78d26d65bd0");
        treeMap4.put(h.o, h.o);
        treeMap5.put("com.applovin.mediation.adapters.MintegralMediationAdapter", "1be9e72506f3307ce6a9e78d26d65bd0");
        treeMap.put(h.i, "InMobi");
        treeMap2.put(h.i, "7eac188d3286b05ccbba774f63a2c049");
        treeMap4.put(h.i, h.i);
        treeMap5.put("com.applovin.mediation.adapters.InMobiMediationAdapter", "7eac188d3286b05ccbba774f63a2c049");
        treeMap.put(h.h, "AdMob");
        treeMap4.put("com.google.android.gms.internal", h.h);
        treeMap4.put(MobileAds.ERROR_DOMAIN, h.h);
        treeMap2.put(h.h, "29015bbfcc182d80e7f75bd2c38e4521");
        treeMap4.put(h.h, h.h);
        treeMap5.put("com.applovin.mediation.adapters.GoogleMediationAdapter", "29015bbfcc182d80e7f75bd2c38e4521");
        treeMap.put(h.u, "Pangle");
        treeMap2.put(h.u, "dd2971b0681141d57b221687791ad1bd");
        treeMap4.put(h.u, h.u);
        treeMap5.put("com.applovin.mediation.adapters.ByteDanceMediationAdapter", "dd2971b0681141d57b221687791ad1bd");
        treeMap.put(h.a, "AppLovin");
        treeMap2.put(h.a, "74616804a7dc29147dfb0afe122a9fd2");
        treeMap4.put(h.a, h.a);
        treeMap5.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", "74616804a7dc29147dfb0afe122a9fd2");
    }
}
