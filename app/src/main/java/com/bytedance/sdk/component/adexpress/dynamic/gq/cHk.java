package com.bytedance.sdk.component.adexpress.dynamic.gq;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.smartdigimkt.q0.b;
import com.smartdigimkt.x.t;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk {
    private int AHb;
    private int Ah;
    private long Aqy = -1;
    private String BPf;
    private int BbD;
    private boolean Bn;
    private JSONObject Bt;
    private String CJb;
    private int ChH;
    private int Cp;
    private float Czi;
    private String Db;
    private int Dy;
    private String ED;
    private String EHN;
    private int FR;
    private String GwD;
    private boolean HMo;
    private int HSF;
    private int HzY;
    private int Id;
    private JSONObject Irz;
    private double Is;
    private String Iye;
    private int JCb;
    private String Joy;
    private boolean KY;
    private int KiD;
    private int Kj;
    private int Kq;
    private float LQ;
    private int Lb;
    private List<gb> MIe;
    private String MW;
    private double OR;
    private float Ofk;
    private boolean PeT;
    private int QLD;
    private int Qyb;
    private double Rct;
    private int SJ;
    private boolean SMs;
    private int TXb;
    private boolean UF;
    private boolean UZV;
    private boolean VsY;
    private String WM;
    private String Wm;
    private int Xia;
    private int Xr;
    private String YM;
    private String ZMn;
    private float ax;
    private boolean bWe;
    private String bwT;
    private String bzC;
    private float cHk;
    private String cP;
    private int eE;
    private int eff;
    private String eo;
    private boolean fOT;
    private String fw;
    private int gX;
    private float gb;
    private float gq;
    private boolean hZZ;
    private int ib;
    private float id;
    private int iwK;
    private double ixo;
    private boolean jK;
    private double jnv;
    private boolean jtD;
    private String kf;
    private int lK;
    private int lbW;
    private String lm;
    private boolean lw;
    private String nU;
    private String oD;
    private int osh;
    private float pFY;
    private String pn;
    private String pst;
    private int rQe;
    private int rpe;
    private boolean sF;
    private JSONObject sNp;
    private int sS;
    private String tR;
    private int td;
    private String vA;
    private int wQM;
    private boolean we;
    private boolean xQf;
    private String xRg;
    private JSONObject xw;
    private String xz;
    private int yF;
    private double yw;
    private boolean zC;

    public static cHk gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        cHk chk = new cHk();
        chk.pFY(jSONObject.optString("adType", "embeded"));
        chk.kf(jSONObject.optString("clickArea", t.o1));
        chk.YM(jSONObject.optString("clickTigger", "click"));
        chk.ax(jSONObject.optString("fontFamily", "PingFangSC"));
        chk.gq(jSONObject.optString("textAlign", "left"));
        chk.jK(jSONObject.optString("color", "#999999"));
        chk.cHk(jSONObject.optString("bgColor", TJAdUnitConstants.String.TRANSPARENT));
        chk.Czi(jSONObject.optString("bgImgUrl", ""));
        chk.rpe(jSONObject.optString("bgImgData", ""));
        chk.Ofk(jSONObject.optString("borderColor", "#000000"));
        chk.id(jSONObject.optString("borderStyle", "solid"));
        chk.LQ(jSONObject.optString("heightMode", "auto"));
        chk.Is(jSONObject.optString("widthMode", "fixed"));
        chk.Rct(jSONObject.optString("interactText", ""));
        chk.ax(jSONObject.optBoolean("isShowBgControl", false));
        chk.Db(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interactPosition");
        if (jSONObjectOptJSONObject != null) {
            chk.Czi(jSONObjectOptJSONObject.optInt("translateY", 0));
            chk.Ofk(jSONObjectOptJSONObject.optInt("translateX", 0));
            chk.gq(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
            chk.jK(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
        }
        chk.pn(jSONObject.optString("interactType", ""));
        chk.jK(jSONObject.optInt("interactSlideDirection", -1));
        chk.ZMn(jSONObject.optString("justifyHorizontal", "space-around"));
        chk.fw(jSONObject.optString("justifyVertical", "flex-start"));
        chk.pFY(jSONObject.optDouble("timingStart"));
        chk.ax(jSONObject.optDouble("timingEnd"));
        chk.gq((float) jSONObject.optDouble("width", 0.0d));
        chk.ax((float) jSONObject.optDouble("height", 0.0d));
        chk.gb((float) jSONObject.optDouble("borderRadius", 0.0d));
        chk.pFY((float) jSONObject.optDouble("borderSize", 0.0d));
        chk.pFY(jSONObject.optBoolean("interactValidate", false));
        chk.id((float) jSONObject.optDouble("fontSize", 0.0d));
        chk.jK((float) jSONObject.optDouble("paddingBottom", 0.0d));
        chk.cHk((float) jSONObject.optDouble("paddingLeft", 0.0d));
        chk.Czi((float) jSONObject.optDouble("paddingRight", 0.0d));
        chk.Ofk((float) jSONObject.optDouble("paddingTop", 0.0d));
        chk.gq(jSONObject.optBoolean("lineFeed", false));
        chk.id(jSONObject.optInt("lineCount", 0));
        chk.cHk(jSONObject.optDouble("lineHeight", 1.2d));
        chk.pn(jSONObject.optInt("letterSpacing", 0));
        chk.jK(jSONObject.optBoolean("isDataFixed", false));
        chk.kf(jSONObject.optInt("fontWeight"));
        chk.cHk(jSONObject.optBoolean("lineLimit"));
        chk.YM(jSONObject.optInt(b.b0));
        chk.BPf(jSONObject.optString("align"));
        chk.Czi(jSONObject.optBoolean("useLeft"));
        chk.Ofk(jSONObject.optBoolean("useRight"));
        chk.id(jSONObject.optBoolean("useTop"));
        chk.LQ(jSONObject.optBoolean("useBottom"));
        chk.CJb(jSONObject.optString("data"));
        chk.pFY(jSONObject.optJSONObject("i18n"));
        chk.Rct(jSONObject.optInt("marginLeft"));
        chk.Db(jSONObject.optInt("marginRight"));
        chk.LQ(jSONObject.optInt("marginTop"));
        chk.Is(jSONObject.optInt("marginBottom"));
        chk.ZMn(jSONObject.optInt("tagMaxCount"));
        chk.Is(jSONObject.optBoolean("allowTextFlow"));
        chk.fw(jSONObject.optInt("textFlowType"));
        chk.BPf(jSONObject.optInt("textFlowDuration"));
        chk.CJb(jSONObject.optInt("left"));
        chk.eo(jSONObject.optInt("right"));
        chk.ED(jSONObject.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY));
        chk.bwT(jSONObject.optInt("bottom"));
        chk.eo(jSONObject.optString("alignItems", "flex-start"));
        chk.ED(jSONObject.optString("direction", ""));
        chk.gb(jSONObject.optBoolean("loop", false));
        chk.Wm(jSONObject.optInt("zIndex"));
        chk.OR(jSONObject.optInt("interactVisibleTime"));
        chk.lw(jSONObject.optInt("interactHiddenTime"));
        chk.Db(jSONObject.optBoolean("interactEnableMask"));
        chk.pn(jSONObject.optBoolean("interactWontHide"));
        chk.gb(jSONObject.optString("bgGradient"));
        chk.oD(jSONObject.optInt("areaType"));
        chk.MW(jSONObject.optInt("interactSlideThreshold", 0));
        chk.UF(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.gq.pFY() ? 0 : 120));
        chk.fw(jSONObject.optBoolean("openPlayableLandingPage", false));
        chk.ax(jSONObject.optJSONObject("video"));
        chk.gq(jSONObject.optJSONObject("image"));
        chk.nU(jSONObject.optInt("borderShadowExtent"));
        chk.kf(jSONObject.optBoolean("bgGauseBlur"));
        chk.vA(jSONObject.optInt("bgGauseBlurRadius"));
        chk.YM(jSONObject.optBoolean("showTimeProgress", false));
        chk.ZMn(jSONObject.optBoolean("showPlayButton", false));
        chk.gb(jSONObject.optDouble("bgColorCg", 0.0d));
        chk.cHk(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        chk.pFY(jSONObject.optInt("borderTopLeftRadius", 0));
        chk.gb(jSONObject.optInt("borderTopRightRadius", 0));
        chk.gq(jSONObject.optInt("borderBottomLeftRadius", 0));
        chk.ax(jSONObject.optInt("borderBottomRightRadius", 0));
        chk.jK(jSONObject.optJSONObject("interactI18n"));
        chk.Wm(jSONObject.optString("imageObjectFit"));
        chk.lw(jSONObject.optString("interactTitle"));
        chk.pst(jSONObject.optInt("interactTextPositionTop"));
        chk.bwT(jSONObject.optString("imageLottieTosPath"));
        chk.Rct(jSONObject.optBoolean("animationsLoop"));
        chk.lK(jSONObject.optInt("lottieAppNameMaxLength"));
        chk.ixo(jSONObject.optInt("lottieAdDescMaxLength"));
        chk.rpe(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animations");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    gb gbVar = new gb();
                    gbVar.ax(jSONObject2.optString("animationType"));
                    gbVar.gb(jSONObject2.optDouble("animationDuration"));
                    gbVar.pFY(jSONObject2.optDouble("animationScaleX"));
                    gbVar.ax(jSONObject2.optDouble("animationScaleY"));
                    gbVar.gq(jSONObject2.optString("animationTimeFunction"));
                    gbVar.gq(jSONObject2.optDouble("animationDelay"));
                    gbVar.cHk(jSONObject2.optInt("animationIterationCount"));
                    gbVar.jK(jSONObject2.optString("animationDirection"));
                    gbVar.jK(jSONObject2.optDouble("animationInterval"));
                    gbVar.gb(jSONObject2.optInt("animationBorderWidth"));
                    gbVar.gb(jSONObject2.optLong("key"));
                    gbVar.pFY(jSONObject2.optInt("animationEffectWidth"));
                    gbVar.ax(jSONObject2.optInt("animationSwing", 1));
                    gbVar.gq(jSONObject2.optInt("animationTranslateX"));
                    gbVar.jK(jSONObject2.optInt("animationTranslateY"));
                    gbVar.pFY(jSONObject2.optString("animationRippleBackgroundColor"));
                    gbVar.gb(jSONObject2.optString("animationScaleDirection"));
                    gbVar.Czi(jSONObject2.optInt("animationFadeStart"));
                    gbVar.Ofk(jSONObject2.optInt("animationFadeEnd"));
                    gbVar.cHk(jSONObject2.optString("animationFillMode"));
                    gbVar.id(jSONObject2.optInt("animationBounceHeight"));
                    if (chk.BPf() > 0.0d) {
                        gbVar.gq(gbVar.pn() + chk.BPf());
                    }
                    arrayList.add(gbVar);
                }
                chk.gb(arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                chk.lK(jSONObject.optString("triggerSlideDirection", "0"));
                chk.gb(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception unused) {
        }
        return chk;
    }

    private void rpe(String str) {
        this.Iye = str;
    }

    public double BPf() {
        return this.Is;
    }

    public double CJb() {
        return this.Rct;
    }

    public int Czi() {
        return this.eE;
    }

    public boolean Db() {
        return this.jK;
    }

    public String ED() {
        return this.YM;
    }

    public float Is() {
        return this.gb;
    }

    public String LQ() {
        return this.Joy;
    }

    public int MW() {
        return this.lK;
    }

    public String OR() {
        return this.bwT;
    }

    public double Ofk() {
        return this.yw;
    }

    public float Rct() {
        return this.pFY;
    }

    public double UF() {
        return this.OR;
    }

    public String Wm() {
        return this.fw;
    }

    public float YM() {
        return this.Ofk;
    }

    public float ZMn() {
        return this.id;
    }

    public int ax() {
        return this.BbD;
    }

    public String bwT() {
        return this.ZMn;
    }

    public JSONObject cHk() {
        return this.Bt;
    }

    public String eo() {
        return this.kf;
    }

    public float fw() {
        return this.LQ;
    }

    public int gq() {
        return this.Id;
    }

    public int id() {
        return this.rQe;
    }

    public String ixo() {
        return this.ED;
    }

    public int jK() {
        return this.HSF;
    }

    public float kf() {
        return this.Czi;
    }

    public String lK() {
        return this.BPf;
    }

    public String lw() {
        return this.Iye;
    }

    public int nU() {
        return this.rpe;
    }

    public boolean oD() {
        return this.lw;
    }

    public int pFY() {
        return this.Kq;
    }

    public float pn() {
        return this.cHk;
    }

    public String pst() {
        return this.Wm;
    }

    public double vA() {
        return this.ixo;
    }

    public int AHb() {
        return this.SJ;
    }

    public boolean Ah() {
        return this.xQf;
    }

    public void BPf(String str) {
        this.cP = str;
    }

    public boolean BbD() {
        return this.KY;
    }

    public int Bn() {
        return this.Dy;
    }

    public int Bt() {
        return this.eff;
    }

    public void CJb(String str) {
        this.tR = str;
    }

    public int ChH() {
        return this.HzY;
    }

    public boolean Cp() {
        return this.jtD;
    }

    public void Czi(float f) {
        this.Ofk = f;
    }

    public void Db(String str) {
        this.Wm = str;
    }

    public String Dy() {
        return this.nU;
    }

    public void ED(int i) {
        this.Kj = i;
    }

    public boolean EHN() {
        return this.PeT;
    }

    public String FR() {
        return this.tR;
    }

    public long GwD() {
        return this.Aqy;
    }

    public boolean HMo() {
        return this.we;
    }

    public boolean HSF() {
        return this.UZV;
    }

    public String HzY() {
        return this.vA;
    }

    public int Id() {
        return this.ib;
    }

    public boolean Irz() {
        return this.hZZ;
    }

    public void Is(String str) {
        this.ED = str;
    }

    public int JCb() {
        return this.KiD;
    }

    public boolean KY() {
        return this.zC;
    }

    public boolean KiD() {
        return this.sF;
    }

    public int Kj() {
        return this.Ah;
    }

    public int Kq() {
        return this.Xr;
    }

    public void LQ(String str) {
        this.eo = str;
    }

    public String Lb() {
        return this.MW;
    }

    public String MIe() {
        return this.WM;
    }

    public void MW(int i) {
        this.osh = i;
    }

    public void OR(int i) {
        this.JCb = i;
    }

    public void Ofk(float f) {
        this.id = f;
    }

    public boolean PeT() {
        return this.SMs;
    }

    public int QLD() {
        return this.Xia;
    }

    public void Qyb() {
        gb(this, this.Irz);
    }

    public void Rct(String str) {
        this.bwT = str;
    }

    public int SJ() {
        return this.sS;
    }

    public String SMs() {
        return this.xz;
    }

    public boolean TXb() {
        return this.VsY;
    }

    public void UF(int i) {
        this.SJ = i;
    }

    public int UZV() {
        return this.lbW;
    }

    public boolean VsY() {
        return this.Bn;
    }

    public int WM() {
        return this.Cp;
    }

    public void Wm(int i) {
        this.yF = i;
    }

    public String Xia() {
        return this.pst;
    }

    public int Xr() {
        return this.gX;
    }

    public void YM(String str) {
        this.MW = str;
    }

    public void ZMn(String str) {
        this.nU = str;
    }

    public void ax(int i) {
        this.Id = i;
    }

    public int bWe() {
        return this.Qyb;
    }

    public void bwT(int i) {
        this.KiD = i;
    }

    public boolean bzC() {
        return this.bWe;
    }

    public void cHk(int i) {
        this.rQe = i;
    }

    public double cP() {
        return this.jnv;
    }

    public int eE() {
        return this.AHb;
    }

    public String eff() {
        return this.lm;
    }

    public void eo(int i) {
        this.wQM = i;
    }

    public int fOT() {
        return this.FR;
    }

    public void fw(String str) {
        this.vA = str;
    }

    public int gX() {
        return this.Kj;
    }

    public void gq(int i) {
        this.HSF = i;
    }

    public int hZZ() {
        List<gb> list = this.MIe;
        if (list == null) {
            return 0;
        }
        for (gb gbVar : list) {
            if ("translate".equals(gbVar.id()) && gbVar.Czi() < 0) {
                return -gbVar.Czi();
            }
        }
        return 0;
    }

    public String ib() {
        return this.EHN;
    }

    public void id(float f) {
        this.LQ = f;
    }

    public String iwK() {
        return this.oD;
    }

    public void ixo(int i) {
        this.sS = i;
    }

    public void jK(int i) {
        this.eE = i;
    }

    public boolean jnv() {
        return this.UF;
    }

    public int jtD() {
        return this.td;
    }

    public void kf(String str) {
        this.oD = str;
    }

    public void lK(int i) {
        this.lbW = i;
    }

    public String lbW() {
        return this.xRg;
    }

    public int lm() {
        return this.TXb;
    }

    public void lw(int i) {
        this.gX = i;
    }

    public void nU(int i) {
        this.Xr = i;
    }

    public void oD(int i) {
        this.eff = i;
    }

    public int osh() {
        return this.yF;
    }

    public void pFY(int i) {
        this.BbD = i;
    }

    public void pn(String str) {
        this.pst = str;
    }

    public void pst(int i) {
        this.AHb = i;
    }

    public int rQe() {
        return this.osh;
    }

    public String rpe() {
        return this.eo;
    }

    public boolean sF() {
        return this.HMo;
    }

    public String sNp() {
        return this.cP;
    }

    public void sS() {
        gb(this, this.xw);
    }

    public int tR() {
        return this.ChH;
    }

    public int td() {
        return this.Lb;
    }

    public void vA(int i) {
        this.ib = i;
    }

    public JSONObject wQM() {
        return this.sNp;
    }

    public int we() {
        return this.iwK;
    }

    public int xQf() {
        return this.QLD;
    }

    public String xRg() {
        return this.GwD;
    }

    public String xw() {
        return this.bzC;
    }

    public List<gb> xz() {
        return this.MIe;
    }

    public int yF() {
        return this.wQM;
    }

    public int yw() {
        return this.JCb;
    }

    public JSONObject zC() {
        return this.xw;
    }

    public void BPf(int i) {
        this.TXb = i;
    }

    public void CJb(int i) {
        this.FR = i;
    }

    public void Czi(String str) {
        this.fw = str;
    }

    public void Db(int i) {
        this.HzY = i;
    }

    public void ED(String str) {
        this.lm = str;
    }

    public void Is(int i) {
        this.Lb = i;
    }

    public void LQ(int i) {
        this.iwK = i;
    }

    public void Ofk(String str) {
        this.BPf = str;
    }

    public void Rct(int i) {
        this.Dy = i;
    }

    public void Wm(String str) {
        this.bzC = str;
    }

    public void YM(int i) {
        this.ChH = i;
    }

    public void ZMn(int i) {
        this.Ah = i;
    }

    public void ax(float f) {
        this.ax = f;
    }

    public void bwT(String str) {
        this.EHN = str;
    }

    public void cHk(float f) {
        this.Czi = f;
    }

    public void eo(String str) {
        this.WM = str;
    }

    public void fw(int i) {
        this.Cp = i;
    }

    public void gq(float f) {
        this.gq = f;
    }

    public void id(String str) {
        this.CJb = str;
    }

    public void jK(float f) {
        this.cHk = f;
    }

    public void kf(int i) {
        this.td = i;
    }

    public void lK(String str) {
        this.GwD = str;
    }

    public void lw(String str) {
        this.xRg = str;
    }

    public void pFY(float f) {
        this.pFY = f;
    }

    public void pn(int i) {
        this.QLD = i;
    }

    public void rpe(int i) {
        this.Qyb = i;
    }

    public void Czi(int i) {
        this.lK = i;
    }

    public void Db(boolean z) {
        this.SMs = z;
    }

    public void Is(boolean z) {
        this.sF = z;
    }

    public void LQ(boolean z) {
        this.VsY = z;
    }

    public void Ofk(int i) {
        this.rpe = i;
    }

    public void Rct(boolean z) {
        this.zC = z;
    }

    public void YM(boolean z) {
        this.UZV = z;
    }

    public void ZMn(boolean z) {
        this.bWe = z;
    }

    public void ax(double d) {
        this.Rct = d;
    }

    public void cHk(String str) {
        this.ZMn = str;
    }

    public void fw(boolean z) {
        this.PeT = z;
    }

    public void gq(String str) {
        this.kf = str;
    }

    public void id(int i) {
        this.Xia = i;
    }

    public void jK(String str) {
        this.YM = str;
    }

    public void kf(boolean z) {
        this.KY = z;
    }

    public void pFY(boolean z) {
        this.jK = z;
    }

    public void pn(boolean z) {
        this.hZZ = z;
    }

    public void Czi(boolean z) {
        this.xQf = z;
    }

    public void Ofk(boolean z) {
        this.HMo = z;
    }

    public void ax(String str) {
        this.pn = str;
    }

    public void cHk(double d) {
        this.jnv = d;
    }

    public void gq(double d) {
        this.ixo = d;
    }

    public void id(boolean z) {
        this.jtD = z;
    }

    public void jK(double d) {
        this.OR = d;
    }

    public void pFY(double d) {
        this.Is = d;
    }

    public void ax(boolean z) {
        this.lw = z;
    }

    public void cHk(boolean z) {
        this.Bn = z;
    }

    public void gq(boolean z) {
        this.UF = z;
    }

    public void jK(boolean z) {
        this.we = z;
    }

    public void pFY(String str) {
        this.Db = str;
    }

    public void ax(JSONObject jSONObject) {
        this.Irz = jSONObject;
    }

    public void gq(JSONObject jSONObject) {
        this.xw = jSONObject;
    }

    public void jK(JSONObject jSONObject) {
        this.Bt = jSONObject;
    }

    public void pFY(JSONObject jSONObject) {
        this.sNp = jSONObject;
    }

    public boolean gb() {
        return this.fOT;
    }

    public void gb(boolean z) {
        this.fOT = z;
    }

    public void gb(int i) {
        this.Kq = i;
    }

    public void gb(double d) {
        this.yw = d;
    }

    public void gb(String str) {
        this.Joy = str;
    }

    public void gb(float f) {
        this.gb = f;
    }

    public void gb(List<gb> list) {
        this.MIe = list;
    }

    public void gb(long j) {
        this.Aqy = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void gb(cHk chk, JSONObject jSONObject) {
        if (chk == null || jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.getClass();
            byte b = -1;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        b = 0;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        b = 1;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        b = 2;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        b = 3;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        b = 4;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        b = 5;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        b = 6;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        b = 7;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        b = 8;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        b = 9;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        b = 10;
                    }
                    break;
                case -1224696685:
                    if (next.equals("fontFamily")) {
                        b = 11;
                    }
                    break;
                case -1221029593:
                    if (next.equals("height")) {
                        b = 12;
                    }
                    break;
                case -1065511464:
                    if (next.equals("textAlign")) {
                        b = 13;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        b = 14;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        b = 15;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        b = 16;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        b = 17;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        b = 18;
                    }
                    break;
                case -962590849:
                    if (next.equals("direction")) {
                        b = 19;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        b = 20;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        b = 21;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        b = 22;
                    }
                    break;
                case -734428249:
                    if (next.equals("fontWeight")) {
                        b = 23;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        b = 24;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        b = 25;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        b = 26;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        b = 27;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        b = 28;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        b = 29;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        b = 30;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        b = 31;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        b = 32;
                    }
                    break;
                case 115029:
                    if (next.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                        b = 33;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        b = 34;
                    }
                    break;
                case 3317767:
                    if (next.equals("left")) {
                        b = 35;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        b = 36;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        b = 37;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        b = 38;
                    }
                    break;
                case 94842723:
                    if (next.equals("color")) {
                        b = 39;
                    }
                    break;
                case 108511772:
                    if (next.equals("right")) {
                        b = 40;
                    }
                    break;
                case 113126854:
                    if (next.equals("width")) {
                        b = 41;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        b = 42;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        b = 43;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        b = 44;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        b = 45;
                    }
                    break;
                case 365601008:
                    if (next.equals("fontSize")) {
                        b = 46;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        b = 47;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        b = 48;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        b = 49;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        b = 50;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        b = 51;
                    }
                    break;
                case 747804969:
                    if (next.equals(b.b0)) {
                        b = 52;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        b = 53;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        b = 54;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        b = 55;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        b = 56;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        b = 57;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        b = 58;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        b = 59;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        b = 60;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        b = Base64.padSymbol;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        b = 62;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        b = 63;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        b = 64;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        b = 65;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        b = 66;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    chk.ax(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    chk.kf(jSONObject.optString(next));
                    break;
                case 2:
                    chk.lK(jSONObject.optString(next));
                    break;
                case 3:
                    chk.Czi(jSONObject.optString(next));
                    break;
                case 4:
                    chk.id(jSONObject.optInt(next));
                    break;
                case 5:
                    chk.fw(jSONObject.optBoolean(next));
                    break;
                case 6:
                    chk.cHk(jSONObject.optBoolean(next));
                    break;
                case 7:
                    chk.Db(jSONObject.optString(next));
                    break;
                case 8:
                    chk.cHk((float) jSONObject.optDouble(next));
                    break;
                case 9:
                    chk.pFY(jSONObject.optString(next));
                    break;
                case 10:
                    chk.bwT(jSONObject.optInt(next));
                    break;
                case 11:
                    chk.ax(jSONObject.optString(next));
                    break;
                case 12:
                    chk.ax((float) jSONObject.optDouble(next));
                    break;
                case 13:
                    chk.gq(jSONObject.optString(next));
                    break;
                case 14:
                    chk.eo(jSONObject.optString(next));
                    break;
                case 15:
                    chk.pFY(jSONObject.optBoolean(next));
                    break;
                case 16:
                    chk.LQ(jSONObject.optInt(next));
                    break;
                case 17:
                    chk.LQ(jSONObject.optBoolean(next));
                    break;
                case 18:
                    chk.gb(jSONObject.optLong(next));
                    break;
                case 19:
                    chk.ED(jSONObject.optString(next));
                    break;
                case 20:
                    chk.ZMn(jSONObject.optInt(next));
                    break;
                case 21:
                    chk.lw(jSONObject.optInt(next));
                    break;
                case 22:
                    chk.id(jSONObject.optBoolean(next));
                    break;
                case 23:
                    chk.kf(jSONObject.optInt(next));
                    break;
                case 24:
                    chk.Wm(jSONObject.optInt(next));
                    break;
                case 25:
                    chk.pFY(jSONObject.optDouble(next));
                    break;
                case 26:
                    chk.cHk(jSONObject.optDouble(next));
                    break;
                case 27:
                    chk.BPf(jSONObject.optInt(next));
                    break;
                case 28:
                    chk.Ofk(jSONObject.optBoolean(next));
                    break;
                case 29:
                    chk.Is(jSONObject.optInt(next));
                    break;
                case 30:
                    chk.cHk(jSONObject.optString(next));
                    break;
                case 31:
                    chk.Czi(jSONObject.optBoolean(next));
                    break;
                case 32:
                    chk.Is(jSONObject.optString(next));
                    break;
                case 33:
                    chk.ED(jSONObject.optInt(next));
                    break;
                case 34:
                    chk.CJb(jSONObject.optString(next));
                    break;
                case 35:
                    chk.CJb(jSONObject.optInt(next));
                    break;
                case 36:
                    chk.gb(jSONObject.optBoolean(next));
                    break;
                case 37:
                    chk.Ofk((float) jSONObject.optDouble(next));
                    break;
                case 38:
                    chk.BPf(jSONObject.optString(next));
                    break;
                case 39:
                    chk.jK(jSONObject.optString(next));
                    break;
                case 40:
                    chk.eo(jSONObject.optInt(next));
                    break;
                case 41:
                    chk.gq((float) jSONObject.optDouble(next));
                    break;
                case 42:
                    chk.ax(jSONObject.optDouble(next));
                    break;
                case 43:
                    chk.jK((float) jSONObject.optDouble(next));
                    break;
                case 44:
                    chk.Is(jSONObject.optBoolean(next));
                    break;
                case 45:
                    chk.pn(jSONObject.optBoolean(next));
                    break;
                case 46:
                    chk.id((float) jSONObject.optDouble(next));
                    break;
                case 47:
                    chk.fw(jSONObject.optString(next));
                    break;
                case 48:
                    chk.OR(jSONObject.optInt(next));
                    break;
                case 49:
                    chk.Czi((float) jSONObject.optDouble(next));
                    break;
                case 50:
                    chk.Ofk(jSONObject.optString(next));
                    break;
                case 51:
                    chk.id(jSONObject.optString(next));
                    break;
                case 52:
                    chk.YM(jSONObject.optInt(next));
                    break;
                case 53:
                    chk.jK(jSONObject.optBoolean(next));
                    break;
                case 54:
                    chk.Db(jSONObject.optInt(next));
                    break;
                case 55:
                    chk.ZMn(jSONObject.optString(next));
                    break;
                case 56:
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        chk.Czi(jSONObjectOptJSONObject.optInt("translateY", 0));
                        chk.Ofk(jSONObjectOptJSONObject.optInt("translateX", 0));
                        chk.gq(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
                        chk.jK(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
                    }
                    break;
                case 57:
                    chk.gq(jSONObject.optBoolean(next));
                    break;
                case 58:
                    chk.Rct(jSONObject.optString(next));
                    break;
                case 59:
                    chk.pn(jSONObject.optString(next));
                    break;
                case 60:
                    chk.gb((float) jSONObject.optDouble(next));
                    break;
                case 61:
                    chk.YM(jSONObject.optString(next));
                    break;
                case 62:
                    chk.LQ(jSONObject.optString(next));
                    break;
                case 63:
                    chk.fw(jSONObject.optInt(next));
                    break;
                case 64:
                    chk.pFY((float) jSONObject.optDouble(next));
                    break;
                case 65:
                    chk.Rct(jSONObject.optInt(next));
                    break;
                case 66:
                    chk.pn(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
