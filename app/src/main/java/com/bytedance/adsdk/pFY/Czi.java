package com.bytedance.adsdk.pFY;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Czi {
    private pFY BPf;
    private SparseArray<com.bytedance.adsdk.pFY.ax.gq> Czi;
    private float Db;
    private float Is;
    private Rect LQ;
    private LongSparseArray<com.bytedance.adsdk.pFY.ax.ax.jK> Ofk;
    private float Rct;
    private ax YM;
    private Map<String, List<com.bytedance.adsdk.pFY.ax.ax.jK>> ax;
    private List<com.bytedance.adsdk.pFY.ax.cHk> cHk;
    private gb fw;
    private Map<String, LQ> gq;
    private List<com.bytedance.adsdk.pFY.ax.ax.jK> id;
    private Map<String, com.bytedance.adsdk.pFY.ax.ax> jK;
    private boolean pn;
    private final fw gb = new fw();
    private final HashSet<String> pFY = new HashSet<>();
    private int kf = 0;
    private String ZMn = "";

    public static class ax {
        public JSONArray Czi;
        public String ax;
        public String cHk;
        public int gb;
        public String gq;
        public int[] jK;
        public String pFY;
    }

    public static class gb {
        public JSONArray Czi;
        public Map<String, Object> ax;
        public String cHk;
        public int gb;
        public int gq;
        public int jK;
        public Map<String, Object> pFY;
    }

    public static class pFY {
        public JSONArray ax;
        public String gb;
        public int[][] pFY;
    }

    public fw ax() {
        return this.gb;
    }

    public void gb(Rect rect, float f, float f2, float f3, List<com.bytedance.adsdk.pFY.ax.ax.jK> list, LongSparseArray<com.bytedance.adsdk.pFY.ax.ax.jK> longSparseArray, Map<String, List<com.bytedance.adsdk.pFY.ax.ax.jK>> map, Map<String, LQ> map2, SparseArray<com.bytedance.adsdk.pFY.ax.gq> sparseArray, Map<String, com.bytedance.adsdk.pFY.ax.ax> map3, List<com.bytedance.adsdk.pFY.ax.cHk> list2, ax axVar, String str, gb gbVar, pFY pfy) {
        this.LQ = rect;
        this.Is = f;
        this.Rct = f2;
        this.Db = f3;
        this.id = list;
        this.Ofk = longSparseArray;
        this.ax = map;
        this.gq = map2;
        this.Czi = sparseArray;
        this.jK = map3;
        this.cHk = list2;
        this.YM = axVar;
        this.ZMn = str;
        this.fw = gbVar;
        this.BPf = pfy;
    }

    public int pFY() {
        return this.kf;
    }

    public float Czi() {
        return this.Rct;
    }

    public List<com.bytedance.adsdk.pFY.ax.ax.jK> Db() {
        return this.id;
    }

    public gb Is() {
        return this.fw;
    }

    public pFY LQ() {
        return this.BPf;
    }

    public ax Ofk() {
        return this.YM;
    }

    public float Rct() {
        return this.Db;
    }

    public Map<String, LQ> YM() {
        return this.gq;
    }

    public float ZMn() {
        return this.Rct - this.Is;
    }

    public com.bytedance.adsdk.pFY.ax.cHk ax(String str) {
        int size = this.cHk.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.adsdk.pFY.ax.cHk chk = this.cHk.get(i);
            if (chk.gb(str)) {
                return chk;
            }
        }
        return null;
    }

    public float cHk() {
        return this.Is;
    }

    public Rect gq() {
        return this.LQ;
    }

    public String id() {
        return this.ZMn;
    }

    public Map<String, com.bytedance.adsdk.pFY.ax.ax> kf() {
        return this.jK;
    }

    public void pFY(boolean z) {
        this.gb.gb(z);
    }

    public SparseArray<com.bytedance.adsdk.pFY.ax.gq> pn() {
        return this.Czi;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<com.bytedance.adsdk.pFY.ax.ax.jK> it = this.id.iterator();
        while (it.hasNext()) {
            sb.append(it.next().gb("\t"));
        }
        return sb.toString();
    }

    public float jK() {
        return (long) ((ZMn() / this.Db) * 1000.0f);
    }

    public List<com.bytedance.adsdk.pFY.ax.ax.jK> pFY(String str) {
        return this.ax.get(str);
    }

    public void gb(String str) {
        this.pFY.add(str);
    }

    public void gb(boolean z) {
        this.pn = z;
    }

    public void gb(int i) {
        this.kf += i;
    }

    public boolean gb() {
        return this.pn;
    }

    public com.bytedance.adsdk.pFY.ax.ax.jK gb(long j) {
        return this.Ofk.get(j);
    }

    public float gb(float f) {
        return com.bytedance.adsdk.pFY.cHk.jK.gb(this.Is, this.Rct, f);
    }
}
