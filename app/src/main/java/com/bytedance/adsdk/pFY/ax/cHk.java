package com.bytedance.adsdk.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class cHk {
    private final String ax;
    public final float gb;
    public final float pFY;

    public boolean gb(String str) {
        if (this.ax.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.ax.endsWith("\r")) {
            String str2 = this.ax;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public cHk(String str, float f, float f2) {
        this.ax = str;
        this.pFY = f2;
        this.gb = f;
    }
}
