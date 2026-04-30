package com.bytedance.adsdk.pFY;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LQ {
    private final List<gb> Czi;
    private Bitmap Is;
    private final JSONArray LQ;
    private final String Ofk;
    private final String ax;
    private final String cHk;
    private final int gb;
    private final String gq;
    private final int[][] id;
    private final String jK;
    private final int pFY;

    public static class gb {
        public String Czi;
        public String ax;
        public int cHk;
        public int gb;
        public String gq;
        public int jK;
        public int pFY;
    }

    public int gb() {
        return this.gb;
    }

    public JSONArray Czi() {
        return this.LQ;
    }

    public Bitmap Is() {
        return this.Is;
    }

    public String LQ() {
        return this.jK;
    }

    public String Ofk() {
        return this.ax;
    }

    public List<gb> ax() {
        return this.Czi;
    }

    public int[][] cHk() {
        return this.id;
    }

    public void gb(Bitmap bitmap) {
        this.Is = bitmap;
    }

    public String gq() {
        return this.cHk;
    }

    public String id() {
        return this.gq;
    }

    public String jK() {
        return this.Ofk;
    }

    public int pFY() {
        return this.pFY;
    }

    public LQ(int i, int i2, String str, String str2, String str3, String str4, List<gb> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.gb = i;
        this.pFY = i2;
        this.ax = str;
        this.gq = str2;
        this.jK = str3;
        this.cHk = str4;
        this.Czi = list;
        this.Ofk = str5;
        this.id = iArr;
        this.LQ = jSONArray;
    }
}
