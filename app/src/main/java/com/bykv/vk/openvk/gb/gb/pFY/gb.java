package com.bykv.vk.openvk.gb.gb.pFY;

import com.bykv.vk.openvk.gb.gb.gb.gb.pFY;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gb {
    public static int ax = 10;
    public static int gb = 10;
    public static int gq = 10;
    private static pFY jK = null;
    public static int pFY = 10;

    public static void gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            gb = jSONObject.optInt("splash", 10);
            pFY = jSONObject.optInt("reward", 10);
            ax = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            gq = iOptInt;
            if (gb < 0) {
                gb = 10;
            }
            if (pFY < 0) {
                pFY = 10;
            }
            if (ax < 0) {
                ax = 10;
            }
            if (iOptInt < 0) {
                gq = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int ax() {
        return pFY;
    }

    public static int gq() {
        return ax;
    }

    public static int jK() {
        return gq;
    }

    public static int pFY() {
        return gb;
    }

    public static void gb(pFY pfy) {
        jK = pfy;
    }

    public static void gb() {
        pFY pfy = jK;
        if (pfy != null) {
            pfy.gq();
        }
    }
}
