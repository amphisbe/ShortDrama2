package com.bytedance.sdk.component.adexpress.dynamic.gq;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.adexpress.dynamic.jK.Is;
import com.smartdigimkt.x.t;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Czi {
    public JSONObject ax;
    private String cHk;
    public int gb;
    private cHk gq;
    private jK jK;
    public String pFY;

    public int gb() {
        return (int) this.gq.pn();
    }

    public int pFY() {
        return (int) this.gq.ZMn();
    }

    public static float[] pFY(String str) {
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",");
        return (strArrSplit == null || strArrSplit.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(strArrSplit[0]), Float.parseFloat(strArrSplit[1]), Float.parseFloat(strArrSplit[2]), Float.parseFloat(strArrSplit[3])};
    }

    public int Ah() {
        return this.gq.MW();
    }

    public int BPf() {
        return this.gq.Id();
    }

    public int Bn() {
        return this.gq.yw();
    }

    public boolean CJb() {
        return this.gq.BbD();
    }

    public int ChH() {
        return this.gq.Xr();
    }

    public double Cp() {
        return this.gq.vA();
    }

    public int Czi() {
        return gb(this.gq.ED());
    }

    public double Db() {
        if (this.gb == 11) {
            try {
                return !com.bytedance.sdk.component.adexpress.gq.pFY() ? (int) r0 : Double.parseDouble(this.pFY);
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public int Dy() {
        return this.gq.WM();
    }

    public boolean ED() {
        return this.gq.jnv();
    }

    public int FR() {
        return this.gq.eE();
    }

    public String HMo() {
        return this.gq.xw();
    }

    public String HzY() {
        return this.gq.Xia();
    }

    public String Is() {
        return this.gb == 1 ? this.pFY : "";
    }

    public boolean KiD() {
        return this.gq.KY();
    }

    public String Kj() {
        return this.gq.ib();
    }

    public String LQ() {
        int i = this.gb;
        return (i == 2 || i == 13) ? this.pFY : "";
    }

    public int Lb() {
        return this.gq.lm();
    }

    public int MW() {
        return this.gq.jK();
    }

    public double OR() {
        return this.gq.Ofk();
    }

    public int Ofk() {
        String strEo = this.gq.eo();
        if ("left".equals(strEo)) {
            return 17;
        }
        if ("center".equals(strEo)) {
            return 4;
        }
        return "right".equals(strEo) ? 3 : 2;
    }

    public int QLD() {
        return this.gq.Czi();
    }

    public String Rct() {
        return this.cHk;
    }

    public double TXb() {
        return this.gq.UF();
    }

    public String UF() {
        return this.gq.LQ();
    }

    public boolean VsY() {
        return this.gq.Db();
    }

    public int WM() {
        return this.gq.SJ();
    }

    public String Wm() {
        return this.gq.iwK();
    }

    public String Xia() {
        return this.gq.Lb();
    }

    public int YM() {
        return gb(this.gq.lK());
    }

    public float ZMn() {
        return this.gq.Rct();
    }

    public int ax() {
        return (int) this.gq.kf();
    }

    public int bwT() {
        return this.gq.QLD();
    }

    public String cHk() {
        return this.gb == 0 ? !TextUtils.isEmpty(this.pFY) ? this.pFY : this.ax.optString(com.bytedance.sdk.component.adexpress.gq.Czi.ax(com.bytedance.sdk.component.adexpress.gq.gb())) : "";
    }

    public boolean cP() {
        return this.gq.Irz();
    }

    public String eo() {
        return this.gq.Wm();
    }

    public int fOT() {
        return this.gq.UZV();
    }

    public int fw() {
        return this.gq.Kq();
    }

    public String gX() {
        return this.gq.lw();
    }

    public void gb(float f) {
        this.gq.gb(f);
    }

    public int gq() {
        return (int) this.gq.YM();
    }

    public boolean iwK() {
        return this.gq.KiD();
    }

    public int ixo() {
        return gb(this.gq.bwT());
    }

    public float jK() {
        return this.gq.fw();
    }

    public boolean jnv() {
        return this.gq.PeT();
    }

    public String jtD() {
        return this.gq.SMs();
    }

    public float kf() {
        return this.gq.Is();
    }

    public long lK() {
        return this.gq.GwD();
    }

    public int lm() {
        return this.gq.bWe();
    }

    public String lw() {
        return this.gq.xRg();
    }

    public int nU() {
        return this.gq.gq();
    }

    public int oD() {
        return this.gq.pFY();
    }

    public double pn() {
        return this.gq.BPf();
    }

    public int pst() {
        return this.gq.ax();
    }

    public int rpe() {
        String strIwK = this.gq.iwK();
        if ("skip-with-time-skip-btn".equals(this.jK.pFY()) || "skip".equals(this.jK.pFY()) || TextUtils.equals("skip-with-countdowns-skip-btn", this.jK.pFY())) {
            return 6;
        }
        if (!"skip-with-time-countdown".equals(this.jK.pFY()) && !"skip-with-time".equals(this.jK.pFY())) {
            if (this.gb == 10 && TextUtils.equals(this.gq.Lb(), "click")) {
                return 5;
            }
            if (JCb() && MIe()) {
                return 0;
            }
            if (JCb()) {
                return 7;
            }
            if ("feedback-dislike".equals(this.jK.pFY())) {
                return 3;
            }
            if (!TextUtils.isEmpty(strIwK) && !strIwK.equals("none")) {
                if (strIwK.equals("video") || (this.jK.gb() == 7 && TextUtils.equals(strIwK, "normal"))) {
                    return (com.bytedance.sdk.component.adexpress.gq.pFY() && this.jK.jK() != null && this.jK.jK().bzC()) ? 11 : 4;
                }
                if (strIwK.equals("normal")) {
                    return 1;
                }
                return (strIwK.equals(t.o1) || "slide".equals(this.gq.Lb())) ? 2 : 0;
            }
        }
        return 0;
    }

    public int sF() {
        return this.gq.nU();
    }

    public String sNp() {
        return this.gq.pst();
    }

    public boolean tR() {
        return this.gq.oD();
    }

    public int td() {
        return this.gq.AHb();
    }

    public int vA() {
        return this.gq.id();
    }

    public String wQM() {
        return this.gq.lbW();
    }

    public int we() {
        return this.gq.rQe();
    }

    public String xQf() {
        return this.gq.OR();
    }

    public boolean yF() {
        return this.gq.Irz();
    }

    public Czi(jK jKVar) {
        this.jK = jKVar;
        this.gb = jKVar.gb();
        this.pFY = jKVar.ax();
        this.ax = jKVar.jK().wQM();
        this.cHk = jKVar.gq();
        if (com.bytedance.sdk.component.adexpress.gq.ax() == 1) {
            this.gq = jKVar.Czi();
        } else {
            this.gq = jKVar.jK();
        }
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            this.gq = jKVar.jK();
        }
    }

    private boolean JCb() {
        if ((com.bytedance.sdk.component.adexpress.gq.pFY() && (this.jK.pFY().contains("logo-union") || this.jK.pFY().contains("logounion") || this.jK.pFY().contains("logoad"))) || "logo-union".equals(this.jK.pFY()) || "logounion".equals(this.jK.pFY()) || "logoad".equals(this.jK.pFY())) {
            return true;
        }
        return false;
    }

    private boolean MIe() {
        if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.pFY) || !this.pFY.contains("adx:")) && !Is.pFY()) {
            return false;
        }
        return true;
    }

    public static int gb(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str)) {
            return ViewCompat.MEASURED_STATE_MASK;
        }
        if (str.equals(TJAdUnitConstants.String.TRANSPARENT)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(",")) != null) {
            try {
                if (strArrSplit.length == 4) {
                    return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    public int id() {
        int iOfk = Ofk();
        if (iOfk == 4) {
            return 17;
        }
        if (iOfk == 3) {
            return GravityCompat.END;
        }
        return 8388611;
    }

    public boolean gb(int i) {
        jK jKVar = this.jK;
        if (jKVar == null) {
            return false;
        }
        if (i == 1) {
            this.gq = jKVar.Czi();
        } else {
            this.gq = jKVar.jK();
        }
        return this.gq != null;
    }
}
