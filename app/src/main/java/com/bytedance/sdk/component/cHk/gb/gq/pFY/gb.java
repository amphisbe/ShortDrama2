package com.bytedance.sdk.component.cHk.gb.gq.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    private int gb;
    private int pFY;

    public static gb ax() {
        return new gb(1, 100, 172800000L);
    }

    public static gb gq() {
        return new gb(1, 100, -1L);
    }

    public static gb jK() {
        return new gb(3, 100, 172800000L);
    }

    public int gb() {
        return this.gb;
    }

    public int pFY() {
        return this.pFY;
    }

    public gb(int i, int i2, long j) {
        if (i2 >= i) {
            this.gb = i;
            this.pFY = i2;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }
}
