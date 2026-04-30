package com.bytedance.adsdk.pFY.ax.ax;

import com.bytedance.adsdk.pFY.ax.gb.Is;
import com.bytedance.adsdk.pFY.ax.gb.Rct;
import java.util.List;
import java.util.Locale;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class jK {
    private final com.bytedance.adsdk.pFY.ax.gb.pFY BPf;
    private final List<com.bytedance.adsdk.pFY.Czi.gb<Float>> CJb;
    private final String Czi;
    private final float Db;
    private final boolean ED;
    private final int Is;
    private final int LQ;
    private final List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> Ofk;
    private final int Rct;
    private final com.bytedance.adsdk.pFY.jK.LQ Wm;
    private final float YM;
    private final com.bytedance.adsdk.pFY.ax.gb.LQ ZMn;
    private final String ax;
    private final com.bytedance.adsdk.pFY.ax.pFY.gb bwT;
    private final long cHk;
    private final pFY eo;
    private final Is fw;
    private final List<com.bytedance.adsdk.pFY.ax.pFY.ax> gb;
    private final long gq;
    private final Rct id;
    private final gb jK;
    private final float kf;
    private final com.bytedance.adsdk.pFY.Czi pFY;
    private final float pn;

    public enum gb {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum pFY {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public com.bytedance.adsdk.pFY.Czi gb() {
        return this.pFY;
    }

    public com.bytedance.adsdk.pFY.ax.gb.LQ BPf() {
        return this.ZMn;
    }

    public Is CJb() {
        return this.fw;
    }

    public String Czi() {
        return this.Czi;
    }

    public long Db() {
        return this.cHk;
    }

    public boolean ED() {
        return this.ED;
    }

    public gb Is() {
        return this.jK;
    }

    public List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> LQ() {
        return this.Ofk;
    }

    public float Ofk() {
        return this.kf;
    }

    public pFY Rct() {
        return this.eo;
    }

    public com.bytedance.adsdk.pFY.jK.LQ Wm() {
        return this.Wm;
    }

    public int YM() {
        return this.Rct;
    }

    public int ZMn() {
        return this.Is;
    }

    public float ax() {
        return this.pn / this.pFY.ZMn();
    }

    public com.bytedance.adsdk.pFY.ax.pFY.gb bwT() {
        return this.bwT;
    }

    public String cHk() {
        return this.ax;
    }

    public com.bytedance.adsdk.pFY.ax.gb.pFY eo() {
        return this.BPf;
    }

    public int fw() {
        return this.LQ;
    }

    public String gb(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(cHk());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        jK jKVarGb = this.pFY.gb(Db());
        if (jKVarGb != null) {
            sb.append("\t\tParents: ");
            sb.append(jKVarGb.cHk());
            jK jKVarGb2 = this.pFY.gb(jKVarGb.Db());
            while (jKVarGb2 != null) {
                sb.append("->");
                sb.append(jKVarGb2.cHk());
                jKVarGb2 = this.pFY.gb(jKVarGb2.Db());
            }
            sb.append(str);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (!LQ().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(LQ().size());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (fw() != 0 && ZMn() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(fw()), Integer.valueOf(ZMn()), Integer.valueOf(YM())));
        }
        if (!this.gb.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.bytedance.adsdk.pFY.ax.pFY.ax axVar : this.gb) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(axVar);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    public List<com.bytedance.adsdk.pFY.Czi.gb<Float>> gq() {
        return this.CJb;
    }

    public float id() {
        return this.YM;
    }

    public long jK() {
        return this.gq;
    }

    public Rct kf() {
        return this.id;
    }

    public float pFY() {
        return this.Db;
    }

    public List<com.bytedance.adsdk.pFY.ax.pFY.ax> pn() {
        return this.gb;
    }

    public String toString() {
        return gb("");
    }

    public jK(List<com.bytedance.adsdk.pFY.ax.pFY.ax> list, com.bytedance.adsdk.pFY.Czi czi, String str, long j, gb gbVar, long j2, String str2, List<com.bytedance.adsdk.pFY.ax.pFY.Ofk> list2, Rct rct, int i, int i2, int i3, float f, float f2, float f3, float f4, com.bytedance.adsdk.pFY.ax.gb.LQ lq, Is is, List<com.bytedance.adsdk.pFY.Czi.gb<Float>> list3, pFY pfy, com.bytedance.adsdk.pFY.ax.gb.pFY pfy2, boolean z, com.bytedance.adsdk.pFY.ax.pFY.gb gbVar2, com.bytedance.adsdk.pFY.jK.LQ lq2) {
        this.gb = list;
        this.pFY = czi;
        this.ax = str;
        this.gq = j;
        this.jK = gbVar;
        this.cHk = j2;
        this.Czi = str2;
        this.Ofk = list2;
        this.id = rct;
        this.LQ = i;
        this.Is = i2;
        this.Rct = i3;
        this.Db = f;
        this.pn = f2;
        this.kf = f3;
        this.YM = f4;
        this.ZMn = lq;
        this.fw = is;
        this.CJb = list3;
        this.eo = pfy;
        this.BPf = pfy2;
        this.ED = z;
        this.bwT = gbVar2;
        this.Wm = lq2;
    }
}
