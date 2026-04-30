package com.bytedance.sdk.openadsdk.multipro.gq;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.pFY;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.id;
import com.safedk.android.analytics.brandsafety.m;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
class pFY {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> gb;

    public static SharedPreferences gb(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(gb(str), 0);
        } catch (Throwable th) {
            CJb.ax("SPMultiHelperImpl", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    private static void pFY(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = gb;
        if (softReference == null || softReference.get() == null || (map = gb.get().get(gb(str))) == null) {
            return;
        }
        map.clear();
    }

    public static Map<String, ?> ax(Context context, String str) {
        SharedPreferences sharedPreferencesGb = gb(context, str);
        if (sharedPreferencesGb == null) {
            return null;
        }
        return sharedPreferencesGb.getAll();
    }

    private static String gb(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    private static Object gb(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = gb;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(gb(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    private static Object pFY(Context context, String str, String str2, String str3) {
        String strGb = gb(str);
        if (!gb(context, strGb, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return gb.gb(context, strGb, str2, (String) null);
        }
        if (str3.equalsIgnoreCase(TypedValues.Custom.S_BOOLEAN)) {
            return Boolean.valueOf(gb.gb(context, strGb, str2, false));
        }
        if (str3.equalsIgnoreCase(m.w)) {
            return Integer.valueOf(gb.gb(context, strGb, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(gb.gb(context, strGb, str2, 0L));
        }
        if (str3.equalsIgnoreCase(TypedValues.Custom.S_FLOAT)) {
            return Float.valueOf(gb.gb(context, strGb, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return gb.gb(context, strGb, str2, (String) null);
        }
        return null;
    }

    private static void gb(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = gb;
        if (softReference == null || softReference.get() == null) {
            gb = new SoftReference<>(new ConcurrentHashMap());
        }
        String strGb = gb(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = gb.get();
        if (concurrentHashMap.get(strGb) == null) {
            concurrentHashMap.put(strGb, new HashMap());
        }
        concurrentHashMap.get(strGb).put(str2, obj);
    }

    public static synchronized <T> void gb(Context context, String str, String str2, T t) {
        String strGb = gb.gb(str, str2);
        if (id.Czi(strGb)) {
            com.bytedance.sdk.component.pFY pfyGb = com.bytedance.sdk.component.pFY.gb(context, strGb);
            if (t.equals(gb(strGb, str2))) {
                return;
            }
            pFY.ax axVarPFY = pfyGb.pFY();
            gb(axVarPFY, str2, (Object) t);
            axVarPFY.apply();
            gb(strGb, str2, t);
            return;
        }
        SharedPreferences sharedPreferencesGb = gb(context, strGb);
        if (sharedPreferencesGb == null) {
            return;
        }
        if (t.equals(gb(strGb, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesGb.edit();
        gb(editorEdit, str2, t);
        editorEdit.apply();
        gb(strGb, str2, t);
    }

    public static void pFY(Context context, String str, String str2) {
        try {
            String strGb = gb.gb(str, str2);
            if (id.Czi(strGb)) {
                com.bytedance.sdk.component.pFY.gb(context, strGb).pFY().remove(str2).apply();
                return;
            }
            SharedPreferences sharedPreferencesGb = gb(context, strGb);
            if (sharedPreferencesGb == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesGb.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = gb;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            Map<String, Object> map = gb.get().get(gb(strGb));
            if (map != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void pFY(Context context, String str) {
        if (id.Czi(str)) {
            com.bytedance.sdk.component.pFY.gb(context, str).pFY().clear().apply();
            pFY(str);
            return;
        }
        SharedPreferences sharedPreferencesGb = gb(context, str);
        if (sharedPreferencesGb == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesGb.edit();
        editorEdit.clear();
        editorEdit.apply();
        pFY(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void gb(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void gb(pFY.ax axVar, String str, T t) {
        if (t instanceof Integer) {
            axVar.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            axVar.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            axVar.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            axVar.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            axVar.putString(str, (String) t);
        }
    }

    public static String gb(Context context, String str, String str2, String str3) {
        Object objGb = gb(str, str2);
        if (objGb != null) {
            return String.valueOf(objGb);
        }
        Object objPFY = pFY(context, str, str2, str3);
        gb(str, str2, objPFY);
        return String.valueOf(objPFY);
    }

    public static boolean gb(Context context, String str, String str2) {
        String strGb = gb.gb(str, str2);
        if (id.Czi(strGb)) {
            return com.bytedance.sdk.component.pFY.gb(context, strGb).gb(str2);
        }
        SharedPreferences sharedPreferencesGb = gb(context, strGb);
        return sharedPreferencesGb != null && sharedPreferencesGb.contains(str2);
    }
}
