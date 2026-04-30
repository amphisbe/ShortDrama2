package com.bytedance.adsdk.pFY.ax;

import com.bytedance.adsdk.pFY.ax.pFY.YM;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gq {
    private final double ax;
    private final String cHk;
    private final List<YM> gb;
    private final double gq;
    private final String jK;
    private final char pFY;

    public static int gb(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return gb(this.pFY, this.cHk, this.jK);
    }

    public double pFY() {
        return this.gq;
    }

    public gq(List<YM> list, char c, double d, double d2, String str, String str2) {
        this.gb = list;
        this.pFY = c;
        this.ax = d;
        this.gq = d2;
        this.jK = str;
        this.cHk = str2;
    }

    public List<YM> gb() {
        return this.gb;
    }
}
