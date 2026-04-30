package com.bytedance.adsdk.gb.pFY.ax.gb;

import com.bytedance.adsdk.gb.pFY.pFY.gb.YM;
import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        if (!com.bytedance.adsdk.gb.pFY.jK.gb.gq(gb(i, str))) {
            return gbVar.gb(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{gb(i, str), gb(i2, str)});
        if (com.bytedance.adsdk.gb.pFY.gq.ax.gb(str2) != null) {
            deque.push(new YM(com.bytedance.adsdk.gb.pFY.gq.ax.gb(str2)));
            return i + 2;
        }
        String strValueOf = String.valueOf(gb(i, str));
        if (com.bytedance.adsdk.gb.pFY.gq.ax.gb(strValueOf) != null) {
            deque.push(new YM(com.bytedance.adsdk.gb.pFY.gq.ax.gb(strValueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i));
    }
}
