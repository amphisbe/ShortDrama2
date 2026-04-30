package com.bytedance.sdk.openadsdk.mediation.Is;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.thinkup.core.common.n.mo;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class YM {
    private static final HashSet gb = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace"));

    public static String gb(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                if (!gb.contains(stackTraceElement.getClassName() + mo.ono + stackTraceElement.getMethodName())) {
                    String className = stackTraceElement.getClassName();
                    if (className != null && className.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_APP)) {
                        break;
                    }
                    jSONArray.put(stackTraceElement.toString());
                } else {
                    continue;
                }
            }
        }
        return jSONArray.toString();
    }

    public static String pFY(StackTraceElement[] stackTraceElementArr) {
        Map<String, List<String>> mapQLD = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().QLD();
        if (mapQLD != null && !mapQLD.isEmpty()) {
            for (String str : mapQLD.keySet()) {
                if (gb(mapQLD.get(str), stackTraceElementArr)) {
                    return str;
                }
            }
            return null;
        }
        return null;
    }

    public static String gb(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            if (gb(map.get(str))) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private static boolean gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean gb(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (list.get(i) != null && stackTraceElement.toString().contains(list.get(i))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        return axVar != null && axVar.Lb() && axVar.wQM();
    }

    public static boolean gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf kfVar) {
        return kfVar != null && kfVar.OR() && kfVar.MW();
    }
}
