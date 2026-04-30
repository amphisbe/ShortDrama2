package com.bytedance.adsdk.gb.pFY.ax.gb;

import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class cHk {
    public char gb(int i, String str) {
        if (i >= str.length()) {
            return (char) 26;
        }
        return str.charAt(i);
    }

    public abstract int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar);

    public int pFY(int i, String str) {
        while (com.bytedance.adsdk.gb.pFY.jK.gb.gb(gb(i, str))) {
            i++;
        }
        return i;
    }
}
