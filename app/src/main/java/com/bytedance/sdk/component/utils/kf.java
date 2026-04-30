package com.bytedance.sdk.component.utils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf {
    private static String ax = "";
    private static boolean gb = false;
    private static int pFY = 4;

    public static void ax() {
        gb = false;
        gb(7);
    }

    public static void gb(String str) {
        ax = str;
    }

    public static void pFY() {
        gb = true;
        gb(3);
    }

    public static void gb(int i) {
        pFY = i;
    }

    public static boolean gq() {
        return gb;
    }

    public static boolean gb() {
        return pFY <= 3;
    }
}
