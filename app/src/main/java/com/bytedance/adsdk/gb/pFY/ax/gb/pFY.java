package com.bytedance.adsdk.gb.pFY.ax.gb;

import com.bytedance.adsdk.gb.pFY.pFY.gb.CJb;
import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        if ('\'' != gb(i, str)) {
            return gbVar.gb(str, i, deque);
        }
        int i2 = i + 1;
        int length = str.length();
        int i3 = i2;
        while (i3 < length && gb(i3, str) != '\'') {
            i3++;
        }
        if (gb(i3, str) == '\'') {
            deque.push(new CJb(str.substring(i2, i3)));
            return i3 + 1;
        }
        throw new com.bytedance.adsdk.gb.gb.gb("String expression not surrounded by '", str.substring(i));
    }
}
