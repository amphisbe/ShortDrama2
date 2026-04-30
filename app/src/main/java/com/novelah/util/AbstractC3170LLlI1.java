package com.novelah.util;

/* JADX INFO: renamed from: com.novelah.util.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC3170LLlI1 {
    public static String I1I(int i, String str) {
        return i <= 99 ? String.valueOf(i) : str;
    }

    public static String ILil(int i) {
        return I1I(i, "99+");
    }

    public static int IL1Iii(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }
}
