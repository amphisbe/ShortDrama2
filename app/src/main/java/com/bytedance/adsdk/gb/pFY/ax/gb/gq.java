package com.bytedance.adsdk.gb.pFY.ax.gb;

import com.bytedance.adsdk.gb.pFY.pFY.gb.eo;
import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        if ('(' != gb(i, str)) {
            return gbVar.gb(str, i, deque);
        }
        deque.push(new eo(com.bytedance.adsdk.gb.pFY.gq.gq.LEFT_PAREN));
        return i + 1;
    }
}
