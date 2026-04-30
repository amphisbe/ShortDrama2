package com.bytedance.sdk.openadsdk.mediation.gq.Czi;

import android.text.TextUtils;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax {
    private Map<String, pFY> gb;
    private Map<String, ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb>> pFY;

    public static class gb {
        private static ax gb = new ax();
    }

    public static ax gb() {
        return gb.gb;
    }

    private ax() {
        this.pFY = new ConcurrentHashMap();
    }

    public void gb(ConcurrentHashMap<String, pFY> concurrentHashMap) {
        this.gb = concurrentHashMap;
        if (concurrentHashMap != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "mAdnControlMap = ".concat(String.valueOf(concurrentHashMap)));
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "mAdnControlMap is null ");
        }
    }

    public void gb(String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "setAdnError adnName = " + str + " slotId = " + str2 + " error = " + str3);
        Map<String, pFY> map = this.gb;
        pFY pfy = map != null ? map.get(str) : null;
        if (pfy != null) {
            for (String str4 : pfy.pFY()) {
                if (TextUtils.equals(str4, str3)) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "setadnerror hit errorCode =".concat(String.valueOf(str4)));
                    long time = new Date().getTime() + pfy.gb();
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "setadnerror update time =" + cHk.pFY(time));
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb(str, str2, time);
                    if (this.pFY != null) {
                        ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb> concurrentHashMap = new ConcurrentHashMap<>();
                        concurrentHashMap.put(str2, gbVar);
                        this.pFY.put(str, concurrentHashMap);
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "setAdnError mAdnControlMap = " + this.pFY);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public boolean gb(String str, String str2) {
        com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb gbVar;
        ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb> concurrentHashMap;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "check adn Load adnName = " + str + " slotId = " + str2);
        Map<String, ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Czi.gb>> map = this.pFY;
        if (map == null || (concurrentHashMap = map.get(str)) == null) {
            gbVar = null;
        } else {
            gbVar = concurrentHashMap.get(str2);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "check adn Load taken from showbean =".concat(String.valueOf(gbVar)));
        }
        if (gbVar == null || gbVar.gb() == 0) {
            return true;
        }
        long time = new Date().getTime();
        if (time > gbVar.gb()) {
            return true;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "check adn load current time =" + cHk.pFY(time));
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationSDK_AdnShowControl", "check adn load rules Valid time =" + cHk.pFY(gbVar.gb()));
        return false;
    }
}
