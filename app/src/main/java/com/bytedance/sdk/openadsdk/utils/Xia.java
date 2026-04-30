package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Xia {
    public long gb;
    private long pFY;

    public long gb() {
        return this.pFY;
    }

    public static Xia ax() {
        return new Xia(false);
    }

    public static Xia pFY() {
        return new Xia(true);
    }

    public boolean cHk() {
        return this.pFY > 0;
    }

    public long gb(Xia xia) {
        return Math.abs(xia.pFY - this.pFY);
    }

    public String toString() {
        return String.valueOf(this.gb);
    }

    private Xia(boolean z) {
        if (z) {
            jK();
        }
    }

    public long gq() {
        return SystemClock.elapsedRealtime() - this.pFY;
    }

    public void jK() {
        this.gb = System.currentTimeMillis();
        this.pFY = SystemClock.elapsedRealtime();
    }
}
