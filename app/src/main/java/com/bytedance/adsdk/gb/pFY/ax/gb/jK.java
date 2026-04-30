package com.bytedance.adsdk.gb.pFY.ax.gb;

import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        char cGb;
        int i2 = i;
        while (true) {
            cGb = gb(i2, str);
            if (!com.bytedance.adsdk.gb.pFY.jK.gb.pFY(cGb) && !com.bytedance.adsdk.gb.pFY.jK.gb.ax(cGb)) {
                break;
            }
            i2++;
        }
        if (cGb != '(') {
            return gbVar.gb(str, i, deque);
        }
        deque.push(new com.bytedance.adsdk.gb.pFY.pFY.gb.LQ(str.substring(i, i2)));
        return i2 + 1;
    }
}
