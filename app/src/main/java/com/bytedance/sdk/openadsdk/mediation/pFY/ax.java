package com.bytedance.sdk.openadsdk.mediation.pFY;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax extends com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pFY {
    private jK BPf;
    private String CJb;
    private int Czi;
    private int Db;
    private int ED;
    private int Is;
    private int LQ;
    private boolean OR;
    private boolean Ofk;
    private String Rct;
    private boolean Wm;
    private Map<String, String> YM;
    private int ZMn;
    private long ax;
    private int bwT;
    private int cHk;
    private boolean eo;
    private cHk fw;
    private String gq;
    private int id;
    private int ixo;
    private int jK;
    private String kf;
    private double lK;
    private boolean lw;
    private String pFY;
    private String pn;
    private String pst;
    private int rpe;

    public static class gb {
        private String Czi;
        private jK Db;
        private boolean ED;
        private int Is;
        private int LQ;
        private Map<String, String> Ofk;
        private cHk Rct;
        private boolean Wm;
        private String YM;
        private boolean ZMn;
        private boolean bwT;
        private int cHk;
        private String id;
        private String jK;
        private String lw;
        private int gb = 640;
        private int pFY = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        private boolean ax = true;
        private int gq = 1;
        private int pn = 2;
        private int kf = 3;
        private boolean fw = false;
        private boolean BPf = false;
        private int CJb = 1;
        private int eo = 0;

        public gb ax(int i) {
            this.kf = i;
            return this;
        }

        public gb gb(String str) {
            this.lw = str;
            return this;
        }

        public gb gq(int i) {
            this.gq = i;
            return this;
        }

        public gb jK(int i) {
            this.cHk = i;
            return this;
        }

        public gb pFY(boolean z) {
            this.ED = z;
            return this;
        }

        public gb Czi(int i) {
            this.Is = i;
            return this;
        }

        public gb Ofk(int i) {
            this.pn = i;
            return this;
        }

        public gb ax(boolean z) {
            this.ax = z;
            return this;
        }

        public gb cHk(int i) {
            this.LQ = i;
            return this;
        }

        public gb gb(boolean z) {
            this.Wm = z;
            return this;
        }

        public gb gq(String str) {
            this.id = str;
            return this;
        }

        public gb jK(String str) {
            this.YM = str;
            return this;
        }

        public gb pFY(int i) {
            this.eo = i;
            return this;
        }

        public gb ax(String str) {
            this.Czi = str;
            return this;
        }

        public gb gb(int i) {
            this.CJb = i;
            return this;
        }

        public gb gq(boolean z) {
            this.ZMn = z;
            return this;
        }

        public gb jK(boolean z) {
            this.bwT = z;
            return this;
        }

        public gb pFY(String str) {
            this.jK = str;
            return this;
        }

        public gb gb(cHk chk) {
            this.Rct = chk;
            return this;
        }

        public gb gb(jK jKVar) {
            this.Db = jKVar;
            return this;
        }

        public gb gb(int i, int i2) {
            this.gb = i;
            this.pFY = i2;
            return this;
        }

        public gb gb(Map<String, String> map) {
            this.Ofk = map;
            return this;
        }

        public ax gb() {
            ax axVar = new ax();
            axVar.Czi = this.gq;
            axVar.Ofk = this.ax;
            axVar.jK = this.gb;
            axVar.cHk = this.pFY;
            axVar.Rct = this.jK;
            axVar.Db = this.cHk;
            axVar.pn = this.Czi;
            axVar.YM = this.Ofk;
            axVar.kf = this.id;
            axVar.ZMn = this.LQ;
            axVar.id = this.Is;
            axVar.LQ = this.pn;
            axVar.fw = this.Rct;
            axVar.BPf = this.Db;
            axVar.Is = this.kf;
            axVar.CJb = this.YM;
            axVar.eo = this.ZMn;
            axVar.ED = this.CJb;
            axVar.bwT = this.eo;
            axVar.Wm = this.ED;
            axVar.lw = this.bwT;
            axVar.OR = this.Wm;
            axVar.pst = this.lw;
            return axVar;
        }
    }

    private ax() {
        this.LQ = 2;
        this.Is = 3;
    }

    public int BPf() {
        return this.cHk;
    }

    public boolean CJb() {
        return this.Ofk;
    }

    public boolean Czi() {
        return this.Wm;
    }

    public jK Db() {
        if (this.BPf == null) {
            this.BPf = new jK();
        }
        return this.BPf;
    }

    public String ED() {
        return this.Rct;
    }

    public int Is() {
        return this.Is;
    }

    public String LQ() {
        return this.CJb;
    }

    public boolean OR() {
        return this.eo;
    }

    public int Ofk() {
        return this.ED;
    }

    public cHk Rct() {
        return this.fw;
    }

    public String Wm() {
        return this.pn;
    }

    public long YM() {
        return this.ax;
    }

    public String ZMn() {
        return this.gq;
    }

    public int bwT() {
        return this.Db;
    }

    public boolean cHk() {
        return this.lw;
    }

    public int fw() {
        return this.jK;
    }

    public int id() {
        return this.bwT;
    }

    public int ixo() {
        return this.id;
    }

    public String kf() {
        return this.pFY;
    }

    public String lK() {
        return this.kf;
    }

    public Map<String, String> lw() {
        return this.YM;
    }

    public int pn() {
        return this.LQ;
    }

    public int rpe() {
        return this.ZMn;
    }

    public int eo() {
        int iPst = pst();
        if (iPst > 3) {
            iPst = 3;
        }
        if (iPst > 0) {
            return iPst;
        }
        return this.Czi;
    }

    public int ax() {
        return this.rpe;
    }

    public int gq() {
        return this.ixo;
    }

    public double jK() {
        return this.lK;
    }

    public boolean pFY() {
        return this.OR;
    }

    public void ax(String str) {
        this.gq = str;
    }

    public void gq(int i) {
        this.id = i;
    }

    public void pFY(int i) {
        this.ixo = i;
    }

    public void ax(int i) {
        this.Czi = i;
    }

    public void pFY(String str) {
        this.pFY = str;
    }

    public String gb() {
        return this.pst;
    }

    public void gb(String str) {
        this.pst = str;
    }

    public void gb(int i) {
        this.rpe = i;
    }

    public void gb(double d) {
        this.lK = d;
    }

    public void gb(long j) {
        this.ax = j;
    }
}
