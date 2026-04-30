package com.bykv.vk.openvk.gb.gb.gb.ax;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax implements Serializable {
    private boolean BPf;
    private int CJb;
    private pFY Czi;
    private String Db;
    private String Ofk;
    private String YM;
    private long ZMn;
    public int ax;
    private pFY cHk;
    private int eo;
    private boolean fw;
    private boolean id;
    private int kf;
    private int lK;
    public String pFY;
    private int pn;
    private int LQ = 204800;
    private int Is = 0;
    private int Rct = 0;
    protected float gb = -1.0f;
    public final HashMap<String, Object> gq = new HashMap<>();
    private int ED = 10000;
    private int bwT = 10000;
    private int Wm = 10000;
    private int lw = 0;
    public int jK = 1;
    private JSONObject rpe = new JSONObject();

    public boolean Czi() {
        return this.BPf;
    }

    public int Ofk() {
        return this.pn;
    }

    public JSONObject ax() {
        return this.rpe;
    }

    public int cHk() {
        if (pn()) {
            return this.Czi.kf();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.kf();
        }
        return 0;
    }

    public void gb(int i) {
        this.lK = i;
    }

    public int gq() {
        return this.rpe.optInt("pitaya_cache_size", 0);
    }

    public String jK() {
        return this.Ofk;
    }

    public boolean pFY() {
        return this.lK == 2;
    }

    public int BPf() {
        return this.ED;
    }

    public int CJb() {
        return this.bwT;
    }

    public void Czi(int i) {
        this.Wm = i;
    }

    public int ED() {
        return this.lw;
    }

    public boolean Is() {
        return this.fw;
    }

    public long LQ() {
        return this.ZMn;
    }

    public void Ofk(int i) {
        this.lw = i;
    }

    public pFY Wm() {
        return this.Czi;
    }

    public void ax(int i) {
        this.kf = i;
    }

    public pFY bwT() {
        return this.cHk;
    }

    public int eo() {
        return this.Wm;
    }

    public int fw() {
        return this.CJb;
    }

    public boolean gb() {
        int i = this.lK;
        return i == 1 || i == 2;
    }

    public void gq(String str) {
        this.pFY = str;
    }

    public int id() {
        return this.kf;
    }

    public synchronized Object jK(String str) {
        return this.gq.get(str);
    }

    public float kf() {
        float f = this.gb;
        if (f != -1.0f) {
            return f;
        }
        if (pn()) {
            return this.Czi.Ofk();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.Ofk();
        }
        return -1.0f;
    }

    public boolean lw() {
        return this.id;
    }

    public void pFY(String str) {
        this.Db = str;
    }

    public boolean pn() {
        pFY pfy;
        if (this.eo != 1 || (pfy = this.Czi) == null || TextUtils.isEmpty(pfy.Is())) {
            return false;
        }
        return com.bykv.vk.openvk.gb.gb.gb.ax.cHk() == 2 ? Build.VERSION.SDK_INT >= 26 : this.CJb == 1;
    }

    public ax(String str, pFY pfy, pFY pfy2, int i, int i2) {
        this.CJb = 0;
        this.eo = 0;
        this.Ofk = str;
        this.cHk = pfy;
        this.Czi = pfy2;
        this.CJb = i;
        this.eo = i2;
    }

    public boolean Db() {
        if (pn()) {
            return this.Czi.eo();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.eo();
        }
        return true;
    }

    public long Rct() {
        if (pn()) {
            return this.Czi.jK();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.jK();
        }
        return 0L;
    }

    public String YM() {
        if (pn()) {
            return this.Czi.Is();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.Is();
        }
        return null;
    }

    public String ZMn() {
        if (pn()) {
            return this.Czi.pn();
        }
        pFY pfy = this.cHk;
        if (pfy != null) {
            return pfy.pn();
        }
        return null;
    }

    public void ax(String str) {
        this.YM = str;
    }

    public void gb(String str) {
        this.Ofk = str;
    }

    public void gq(int i) {
        this.ax = i;
    }

    public void jK(int i) {
        this.ED = i;
    }

    public void pFY(int i) {
        this.pn = i;
    }

    public void gb(long j) {
        this.ZMn = j;
    }

    public void pFY(boolean z) {
        this.id = z;
    }

    public void cHk(int i) {
        this.bwT = i;
    }

    public void gb(boolean z) {
        this.fw = z;
    }

    public synchronized void gb(String str, Object obj) {
        this.gq.put(str, obj);
    }
}
