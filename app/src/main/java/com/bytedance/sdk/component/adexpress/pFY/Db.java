package com.bytedance.sdk.component.adexpress.pFY;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Db {
    private int BPf;
    private int CJb;
    private String Czi;
    private String Db;
    private int ED;
    private long Is;
    private int LQ;
    private int MW;
    private JSONObject OR;
    private String Ofk;
    private int Rct;
    private final String UF;
    private double Wm;
    private boolean YM;
    private String ZMn;
    private String ax;
    private String bwT;
    private String cHk;
    private int eo;
    private int fw;
    private JSONObject gb;
    private id gq;
    private boolean id;
    private JSONObject ixo;
    private int jK;
    private int kf;
    private boolean lK;
    private int lw;
    private final boolean nU;
    private String oD;
    private jK pFY;
    private Map<String, String> pn;
    private boolean pst;
    private JSONObject rpe;
    private final String vA;

    public static class gb {
        private int BPf;
        private int CJb;
        private String Czi;
        private String Db;
        private int ED;
        private long Is;
        private int LQ;
        private JSONObject OR;
        private String Ofk;
        private int Rct;
        private int UF;
        private double Wm;
        private boolean YM;
        private String ZMn;
        private String ax;
        private String bwT;
        private String cHk;
        private int eo;
        private int fw;
        private JSONObject gb;
        private id gq;
        private boolean id;
        private JSONObject ixo;
        private int jK;
        private int kf;
        private int lw;
        private String nU;
        private String oD;
        private jK pFY;
        private Map<String, String> pn;
        private boolean pst;
        private JSONObject rpe;
        private String vA;
        private boolean lK = true;
        private boolean MW = true;

        public gb Czi(String str) {
            this.nU = str;
            return this;
        }

        public gb Ofk(String str) {
            this.vA = str;
            return this;
        }

        public gb ax(String str) {
            this.Czi = str;
            return this;
        }

        public gb cHk(String str) {
            this.oD = str;
            return this;
        }

        public gb gb(jK jKVar) {
            this.pFY = jKVar;
            return this;
        }

        public gb gq(String str) {
            this.Ofk = str;
            return this;
        }

        public gb jK(String str) {
            this.ZMn = str;
            return this;
        }

        public gb pFY(String str) {
            this.cHk = str;
            return this;
        }

        public gb ax(boolean z) {
            this.MW = z;
            return this;
        }

        public gb cHk(int i) {
            this.UF = i;
            return this;
        }

        public gb gb(boolean z) {
            this.lK = z;
            return this;
        }

        public gb gq(int i) {
            this.kf = i;
            return this;
        }

        public gb jK(int i) {
            this.lw = i;
            return this;
        }

        public gb pFY(boolean z) {
            this.id = z;
            return this;
        }

        public gb ax(int i) {
            this.Rct = i;
            return this;
        }

        public gb gb(String str) {
            this.ax = str;
            return this;
        }

        public gb gq(boolean z) {
            this.YM = z;
            return this;
        }

        public gb jK(boolean z) {
            this.pst = z;
            return this;
        }

        public gb pFY(int i) {
            this.LQ = i;
            return this;
        }

        public gb gb(id idVar) {
            this.gq = idVar;
            return this;
        }

        public gb gb(int i) {
            this.jK = i;
            return this;
        }

        public gb gb(long j) {
            this.Is = j;
            return this;
        }

        public gb gb(Map<String, String> map) {
            this.pn = map;
            return this;
        }

        public Db gb() {
            return new Db(this);
        }

        public gb gb(double d) {
            this.Wm = d;
            return this;
        }
    }

    public JSONObject BPf() {
        return this.ixo;
    }

    public JSONObject CJb() {
        return this.OR;
    }

    public int Czi() {
        return this.lw;
    }

    public boolean Db() {
        return this.YM;
    }

    public int ED() {
        return this.ED;
    }

    public Map<String, String> Is() {
        return this.pn;
    }

    public int LQ() {
        return this.Rct;
    }

    public boolean Ofk() {
        return this.id;
    }

    public int Rct() {
        return this.kf;
    }

    public String Wm() {
        return this.oD;
    }

    public int YM() {
        return this.BPf;
    }

    public int ZMn() {
        return this.CJb;
    }

    public JSONObject ax() {
        jK jKVar;
        if (this.gb == null && (jKVar = this.pFY) != null) {
            this.gb = jKVar.gb();
        }
        return this.gb;
    }

    public boolean bwT() {
        return this.pst;
    }

    public int cHk() {
        return this.jK;
    }

    public int eo() {
        return this.eo;
    }

    public JSONObject fw() {
        return this.rpe;
    }

    public boolean gb() {
        return this.lK;
    }

    public String gq() {
        return this.ax;
    }

    public long id() {
        return this.Is;
    }

    public String ixo() {
        return this.UF;
    }

    public id jK() {
        return this.gq;
    }

    public int kf() {
        return this.fw;
    }

    public boolean lK() {
        return this.nU;
    }

    public int lw() {
        return this.MW;
    }

    public double pFY() {
        return this.Wm;
    }

    public String pn() {
        return this.ZMn;
    }

    public String rpe() {
        return this.vA;
    }

    public Db(gb gbVar) {
        this.gb = gbVar.gb;
        this.pFY = gbVar.pFY;
        this.ax = gbVar.ax;
        this.gq = gbVar.gq;
        this.jK = gbVar.jK;
        this.cHk = gbVar.cHk;
        this.Czi = gbVar.Czi;
        this.Ofk = gbVar.Ofk;
        this.id = gbVar.id;
        this.LQ = gbVar.LQ;
        this.Is = gbVar.Is;
        this.Rct = gbVar.Rct;
        this.Db = gbVar.Db;
        this.pn = gbVar.pn;
        this.kf = gbVar.kf;
        this.YM = gbVar.YM;
        this.ZMn = gbVar.ZMn;
        this.fw = gbVar.fw;
        this.BPf = gbVar.BPf;
        this.CJb = gbVar.CJb;
        this.eo = gbVar.eo;
        this.ED = gbVar.ED;
        this.bwT = gbVar.bwT;
        this.Wm = gbVar.Wm;
        this.lw = gbVar.lw;
        this.lK = gbVar.lK;
        this.rpe = gbVar.rpe;
        this.ixo = gbVar.ixo;
        this.OR = gbVar.OR;
        this.pst = gbVar.pst;
        this.oD = gbVar.oD;
        this.MW = gbVar.UF;
        this.nU = gbVar.MW;
        this.vA = gbVar.nU;
        this.UF = gbVar.vA;
    }
}
