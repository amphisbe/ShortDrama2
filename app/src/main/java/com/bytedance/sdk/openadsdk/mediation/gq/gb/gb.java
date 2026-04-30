package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    private static final Set<String> gb = Collections.synchronizedSet(new HashSet());

    public static void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar == null) {
            return;
        }
        String strLw = axVar.lw();
        if (TextUtils.isEmpty(strLw)) {
            return;
        }
        gb.add(strLw);
    }

    public static void pFY(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (axVar == null) {
            return;
        }
        String strLw = axVar.lw();
        if (TextUtils.isEmpty(strLw)) {
            return;
        }
        gb.remove(strLw);
    }

    public static boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return gb.contains(str);
    }
}
