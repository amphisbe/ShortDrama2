package com.bytedance.sdk.component.adexpress.dynamic.gq;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ofk {
    private float Czi;
    private String Db;
    private Ofk Is;
    private List<Ofk> LQ;
    private float Ofk;
    private List<List<Ofk>> Rct;
    private float ax;
    private float cHk;
    private String gb;
    private float gq;
    private jK id;
    private float jK;
    private float pFY;
    private boolean pn;
    private Map<String, String> kf = new HashMap();
    private Map<Integer, String> YM = new HashMap();

    public float Czi() {
        return this.ax;
    }

    public String ax() {
        return this.gb;
    }

    public float cHk() {
        return this.pFY;
    }

    public String gb() {
        return this.Db;
    }

    public float gq() {
        return this.gq;
    }

    public float jK() {
        return this.jK;
    }

    public Map<Integer, String> pFY() {
        return this.YM;
    }

    public boolean BPf() {
        return this.pn;
    }

    public Map<String, String> CJb() {
        return this.kf;
    }

    public void Czi(float f) {
        this.Ofk = f;
    }

    public int Db() {
        cHk chkJK = this.id.jK();
        return chkJK.Bn() + chkJK.ChH();
    }

    public boolean ED() {
        return TextUtils.equals(this.id.jK().ixo(), "flex");
    }

    public List<Ofk> Is() {
        return this.LQ;
    }

    public jK LQ() {
        return this.id;
    }

    public float Ofk() {
        return this.cHk;
    }

    public Ofk Rct() {
        return this.Is;
    }

    public boolean Wm() {
        return this.id.jK().gX() < 0 || this.id.jK().JCb() < 0 || this.id.jK().fOT() < 0 || this.id.jK().yF() < 0;
    }

    public float YM() {
        cHk chkJK = this.id.jK();
        return pn() + chkJK.ZMn() + chkJK.pn() + (chkJK.Rct() * 2.0f);
    }

    public List<List<Ofk>> ZMn() {
        return this.Rct;
    }

    public void ax(float f) {
        this.pFY = f;
    }

    public String bwT() {
        return this.id.jK().bwT();
    }

    public void cHk(float f) {
        this.Czi = f;
    }

    public void eo() {
        List<List<Ofk>> list = this.Rct;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (List<Ofk> list2 : this.Rct) {
            if (list2 != null && list2.size() > 0) {
                arrayList.add(list2);
            }
        }
        this.Rct = arrayList;
    }

    public boolean fw() {
        List<Ofk> list = this.LQ;
        return list == null || list.size() <= 0;
    }

    public void gb(String str) {
        this.Db = str;
    }

    public void gq(float f) {
        this.ax = f;
    }

    public float id() {
        return this.Czi;
    }

    public void jK(float f) {
        this.cHk = f;
    }

    public float kf() {
        cHk chkJK = this.id.jK();
        return Db() + chkJK.kf() + chkJK.YM() + (chkJK.Rct() * 2.0f);
    }

    public void pFY(String str) {
        this.gb = str;
    }

    public int pn() {
        cHk chkJK = this.id.jK();
        return chkJK.we() + chkJK.td();
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.gb + "', x=" + this.pFY + ", y=" + this.ax + ", width=" + this.cHk + ", height=" + this.Czi + ", remainWidth=" + this.Ofk + ", rootBrick=" + this.id + ", childrenBrickUnits=" + this.LQ + AbstractJsonLexerKt.END_OBJ;
    }

    public void ax(String str) {
        this.id.jK().cHk(str);
    }

    public void gb(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    this.YM.put(Integer.valueOf(jSONObjectOptJSONObject.optInt("id")), jSONObjectOptJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void pFY(float f) {
        this.jK = f;
    }

    public void pFY(List<List<Ofk>> list) {
        this.Rct = list;
    }

    public void gb(float f) {
        this.gq = f;
    }

    public void gb(jK jKVar) {
        this.id = jKVar;
    }

    public void gb(List<Ofk> list) {
        this.LQ = list;
    }

    public void gb(Ofk ofk) {
        this.Is = ofk;
    }

    public void gb(boolean z) {
        this.pn = z;
    }

    public void gb(String str, String str2) {
        this.kf.put(str, str2);
    }

    public String gb(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.id.pFY());
        sb.append(":");
        sb.append(this.gb);
        if (this.id.jK() != null) {
            sb.append(":");
            sb.append(this.id.jK().Bt());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
