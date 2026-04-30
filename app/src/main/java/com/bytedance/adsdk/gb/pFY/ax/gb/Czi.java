package com.bytedance.adsdk.gb.pFY.ax.gb;

import com.bytedance.adsdk.gb.pFY.pFY.gb.kf;
import java.util.Deque;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Czi extends cHk {
    private boolean gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque) {
        if ('-' != gb(i, str)) {
            return com.bytedance.adsdk.gb.pFY.jK.gb.ax(gb(i, str));
        }
        if (deque.peek() != null && !com.bytedance.adsdk.gb.pFY.gq.ax.gb(deque.peek().gb())) {
            return false;
        }
        if (com.bytedance.adsdk.gb.pFY.jK.gb.ax(gb(i + 1, str))) {
            return true;
        }
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + str.substring(0, i));
    }

    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        char cGb;
        if (!gb(str, i, deque)) {
            return gbVar.gb(str, i, deque);
        }
        int i2 = gb(i, str) == '-' ? i + 1 : i;
        boolean z = false;
        while (true) {
            cGb = gb(i2, str);
            if (!com.bytedance.adsdk.gb.pFY.jK.gb.ax(cGb) && (z || cGb != '.')) {
                break;
            }
            i2++;
            if (cGb == '.') {
                z = true;
            }
        }
        if (cGb != '.') {
            deque.push(new kf(str.substring(i, i2)));
            return i2;
        }
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + str.substring(i, i2));
    }
}
