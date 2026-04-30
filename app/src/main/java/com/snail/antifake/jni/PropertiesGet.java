package com.snail.antifake.jni;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class PropertiesGet {
    private static native String native_get(String str);

    static {
        System.loadLibrary("property_get");
    }

    public static String IL1Iii(String str) {
        return native_get(str);
    }
}
