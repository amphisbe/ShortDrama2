package com.bytedance.sdk.openadsdk.Ofk;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.vA;
import com.smartdigimkt.x.g;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class gq extends gb {
    public static ax gb;

    public static String gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, String str) {
        ax axVarGb;
        Map map;
        if (!vA.ax() || (axVarGb = pFY.gb("net")) == null || (map = (Map) axVarGb.gb(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get(g.B);
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                axVar.pFY(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}
