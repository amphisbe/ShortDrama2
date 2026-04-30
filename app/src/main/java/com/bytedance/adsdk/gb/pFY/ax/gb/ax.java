package com.bytedance.adsdk.gb.pFY.ax.gb;

import com.bytedance.adsdk.gb.pFY.pFY.gb.ED;
import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        char cGb = gb(i, str);
        return (com.bytedance.adsdk.gb.pFY.jK.gb.pFY(cGb) || cGb == '$') ? gb(str, i, deque) : gbVar.gb(str, i, deque);
    }

    private int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i3 + i;
            char cGb = gb(i2, str);
            if (!com.bytedance.adsdk.gb.pFY.jK.gb.pFY(cGb) && !com.bytedance.adsdk.gb.pFY.jK.gb.ax(cGb) && '.' != cGb && '[' != cGb && ']' != cGb && '_' != cGb && '-' != cGb && '$' != cGb) {
                break;
            }
            i3++;
        }
        String strSubstring = str.substring(i, i2);
        if (com.bytedance.adsdk.gb.pFY.gq.gb.gb(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.gb.pFY.pFY.gb.Czi(strSubstring));
            return i2;
        }
        deque.push(new ED(strSubstring));
        return i2;
    }
}
