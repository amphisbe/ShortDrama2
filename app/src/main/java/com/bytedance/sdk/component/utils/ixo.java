package com.bytedance.sdk.component.utils;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ixo {
    private static final HashMap<Class<?>, Class<?>> ax;
    public static final Class<?>[] gb;
    private static Map<String, Method> pFY = new HashMap();

    public static int gb(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    static {
        HashMap<Class<?>, Class<?>> map = new HashMap<>();
        ax = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        map.put(Void.TYPE, Void.class);
        gb = new Class[0];
    }

    public static int gb(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
