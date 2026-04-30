package com.bytedance.sdk.component.adexpress.dynamic.jK;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY {
    private double Czi;
    private String Ofk;
    private int cHk;
    private Db id;
    private double jK;
    public Map<String, ax> gb = new HashMap();
    public Map<String, ax> pFY = new HashMap();
    public Map<String, ax> ax = new HashMap();
    private double gq = Math.random();

    public static class ax {
        float gb;
        float pFY;

        public ax() {
        }

        public ax(float f, float f2) {
            this.gb = f;
            this.pFY = f2;
        }

        public String toString() {
            return "UnitSize{width=" + this.gb + ", height=" + this.pFY + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.jK.pFY$pFY, reason: collision with other inner class name */
    public static class C0216pFY {
        int ax;
        float gb;
        double gq;
        float jK;
        int pFY;

        public static JSONObject gb(C0216pFY c0216pFY) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0216pFY.gb);
                jSONObject.put("letterSpacing", c0216pFY.pFY);
                jSONObject.put("lineHeight", c0216pFY.gq);
                jSONObject.put("maxWidth", c0216pFY.jK);
                jSONObject.put("fontWeight", c0216pFY.ax);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    private ax jK(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        String str = ofk.ax() + "_" + f + "_" + f2;
        if (this.ax.containsKey(str)) {
            return this.ax.get(str);
        }
        ax axVarCHk = cHk(ofk, f, f2);
        this.ax.put(str, axVarCHk);
        return axVarCHk;
    }

    public ax ax(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        if (ofk == null) {
            return null;
        }
        ax axVarGb = gb(ofk);
        if (axVarGb != null && (axVarGb.gb != 0.0f || axVarGb.pFY != 0.0f)) {
            return axVarGb;
        }
        ax axVarGq = gq(ofk, f, f2);
        gb(ofk, axVarGq);
        return axVarGq;
    }

    public ax gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(ofk.LQ().ax()) && ofk.LQ().jK().FR() == null) {
            return new ax(0.0f, 0.0f);
        }
        if (TextUtils.equals(ofk.LQ().pFY(), "creative-playable-bait")) {
            return new ax(0.0f, 0.0f);
        }
        float fOfk = ofk.Ofk();
        float fId = ofk.id();
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = ofk.LQ().jK();
        String strIxo = chkJK.ixo();
        String strRpe = chkJK.rpe();
        float fDb = ofk.Db();
        float fPn = ofk.pn();
        float fKf = ofk.kf();
        float fYM = ofk.YM();
        if (TextUtils.equals(strIxo, "fixed")) {
            f = Math.min(fOfk, f);
            if (TextUtils.equals(strRpe, "auto")) {
                f3 = pFY(ofk, f - fKf, f2 - fYM).pFY;
                fId = f3 + fYM;
            }
        } else if (TextUtils.equals(strIxo, "auto")) {
            ax axVarPFY = pFY(ofk, f - fKf, f2 - fYM);
            f = axVarPFY.gb + fKf;
            if (TextUtils.equals(strRpe, "auto")) {
                f3 = axVarPFY.pFY;
                fId = f3 + fYM;
            }
        } else if (!TextUtils.equals(strIxo, "flex")) {
            f = fOfk;
        } else if (TextUtils.equals(strRpe, "auto")) {
            f3 = pFY(ofk, f - fKf, f2 - fYM).pFY;
            fId = f3 + fYM;
        }
        if (TextUtils.equals(strRpe, "scale")) {
            float fRound = Math.round((f - fDb) / fId) + fPn;
            if (fRound > f2) {
                f = Math.round((f2 - fPn) * fId) + fDb;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strRpe, "fixed")) {
            f2 = Math.min(fId + fPn, f2);
        } else if (!TextUtils.equals(strRpe, "flex")) {
            f2 = fId;
        }
        ax axVar = new ax();
        axVar.gb = f;
        axVar.pFY = f2;
        return axVar;
    }

    public ax gq(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        float fMin;
        float f3;
        float f4;
        ax axVar = new ax();
        float f5 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            axVar.gb = 0.0f;
            axVar.pFY = 0.0f;
            return axVar;
        }
        if (ofk.fw()) {
            return gb(ofk, f, f2);
        }
        float fOfk = ofk.Ofk();
        float fId = ofk.id();
        float fKf = ofk.kf();
        float fYM = ofk.YM();
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = ofk.LQ().jK();
        String strIxo = chkJK.ixo();
        String strRpe = chkJK.rpe();
        float fMin2 = ((TextUtils.equals(strIxo, "flex") || TextUtils.equals(strIxo, "auto")) ? f : Math.min(fOfk, f)) - fKf;
        if (TextUtils.equals(strRpe, "scale")) {
            fMin = Math.round(fMin2 / fId) + fYM;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fYM) * fId);
            }
        } else {
            fMin = (TextUtils.equals(strRpe, "auto") || TextUtils.equals(strRpe, "flex")) ? f2 : Math.min(fId, f2);
        }
        float f6 = fMin - fYM;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> listZMn = ofk.ZMn();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        for (List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list : listZMn) {
            float f7 = f5;
            float f8 = fKf;
            ax axVarPFY = pFY(list, fMin2, f6);
            if (pFY(list)) {
                f4 = f7 + 1.0f;
            } else {
                fMax = Math.max(fMax, axVarPFY.gb);
                f4 = f7;
            }
            float f9 = f4;
            float f10 = fMin2;
            fMax2 = ofk.LQ().pFY().equals("carousel") ? Math.max(ofk.id(), axVarPFY.pFY) : fMax2 + axVarPFY.pFY;
            fKf = f8;
            f5 = f9;
            fMin2 = f10;
        }
        float f11 = f5;
        float f12 = fMin2;
        float f13 = fKf;
        if (!TextUtils.equals(strIxo, "auto")) {
            f3 = f12;
        } else if (f11 == listZMn.size()) {
            f3 = f;
        } else {
            for (List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list2 : listZMn) {
                ax(list2);
                pFY(list2, fMax, f6);
            }
            f3 = fMax;
        }
        if (TextUtils.equals(strRpe, "auto")) {
            if (fMax2 <= f2) {
                f6 = fMax2;
            } else {
                gb(listZMn, f3, f6);
            }
        } else if ((TextUtils.equals(strRpe, "fixed") || TextUtils.equals(strRpe, "flex")) && f6 < fMax2) {
            gb(listZMn, f3, f6);
        }
        axVar.gb = Math.min(f3 + f13, f);
        axVar.pFY = Math.min(f6 + fYM, f2);
        return axVar;
    }

    public ax pFY(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        ax axVar = new ax();
        if (ofk.LQ().jK() == null) {
            return axVar;
        }
        ax axVarJK = jK(ofk, f, f2);
        float f3 = axVarJK.gb;
        float f4 = axVarJK.pFY;
        axVar.gb = Math.min(f3, f);
        axVar.pFY = Math.min(f4, f2);
        return axVar;
    }

    public static class gb implements Cloneable {
        float ax;
        float gb;
        boolean pFY;

        public Object clone() {
            try {
                return (gb) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    private ax cHk(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, float f, float f2) {
        new ax();
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = ofk.LQ().jK();
        ofk.LQ().ax();
        chkJK.HMo();
        float fFw = chkJK.fw();
        int iXQf = chkJK.xQf();
        double dCP = chkJK.cP();
        int iJtD = chkJK.jtD();
        boolean zJnv = chkJK.jnv();
        boolean zVsY = chkJK.VsY();
        int iQLD = chkJK.QLD();
        C0216pFY c0216pFY = new C0216pFY();
        c0216pFY.gb = fFw;
        c0216pFY.pFY = iXQf;
        c0216pFY.ax = iJtD;
        c0216pFY.gq = dCP;
        c0216pFY.jK = f;
        return gb(ofk.LQ().ax(), c0216pFY, zJnv, zVsY, iQLD, ofk);
    }

    public pFY(double d, int i, double d2, String str, Db db) {
        this.jK = d;
        this.cHk = i;
        this.Czi = d2;
        this.Ofk = str;
        this.id = db;
    }

    private ax ax(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list, float f, float f2) {
        float fMax;
        gq(list);
        ax axVar = new ax();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk : list) {
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = ofk.LQ().jK();
            if (chkJK.tR() == 1 || chkJK.tR() == 2) {
                arrayList.add(ofk);
            }
            if (chkJK.tR() != 1 && chkJK.tR() != 2) {
                arrayList2.add(ofk);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ax((com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return axVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(ax(it2.next(), f, f2).gb));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2 = arrayList2.get(i);
            String strIxo = ofk2.LQ().jK().ixo();
            float fOfk = ofk2.Ofk();
            boolean zEquals = TextUtils.equals(strIxo, "flex");
            if (TextUtils.equals(strIxo, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> listZMn = ofk2.ZMn();
                if (listZMn == null || listZMn.size() <= 0) {
                    zEquals = false;
                } else {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> it3 = listZMn.iterator();
                    while (it3.hasNext()) {
                        if (pFY(it3.next())) {
                            zEquals = true;
                            break;
                        }
                    }
                    zEquals = false;
                }
            }
            gb gbVar = new gb();
            if (!zEquals) {
                fOfk = ((Float) arrayList3.get(i)).floatValue();
            }
            gbVar.gb = fOfk;
            gbVar.pFY = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            gbVar.ax = fMax;
            arrayList4.add(gbVar);
            i++;
        }
        gb(arrayList4, f, arrayList2);
        List<gb> listGb = LQ.gb(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listGb.get(i2).gb;
            if (((Float) arrayList3.get(i2)).floatValue() != listGb.get(i2).gb) {
                gq(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            i3++;
            if (!pFY(it4.next())) {
                z = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z = true;
            }
        }
        fMax = z ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk3 = arrayList2.get(i4);
            ax axVarAx = ax(ofk3, listGb.get(i4).gb, f2);
            if (!pFY(ofk3)) {
                fMax = Math.max(fMax, axVarAx.pFY);
            }
            arrayList5.add(axVarAx);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((ax) it5.next()).pFY));
        }
        if (!z) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk4 = arrayList2.get(i5);
                if (pFY(ofk4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    gq(ofk4);
                    ax(ofk4, listGb.get(i5).gb, fMax);
                }
            }
        }
        axVar.gb = f3;
        axVar.pFY = fMax;
        return axVar;
    }

    private boolean pFY(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> listZMn;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().LQ().jK().ixo(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk : list) {
                if (TextUtils.equals(ofk.LQ().jK().ixo(), "auto") && (listZMn = ofk.ZMn()) != null) {
                    int i = 0;
                    for (List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list2 : listZMn) {
                        i++;
                        if (!pFY(list2)) {
                            break;
                        }
                        if (i == list2.size()) {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    private String jK(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        return ofk.ax();
    }

    private ax pFY(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list, float f, float f2) {
        ax axVarGb = gb(list);
        if (axVarGb != null && (axVarGb.gb != 0.0f || axVarGb.pFY != 0.0f)) {
            return axVarGb;
        }
        ax axVarAx = ax(list, f, f2);
        gb(list, axVarAx);
        return axVarAx;
    }

    private boolean pFY(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        if (ofk == null) {
            return false;
        }
        if (TextUtils.equals(ofk.LQ().jK().rpe(), "flex")) {
            return true;
        }
        return ax(ofk);
    }

    private ax gb(String str, C0216pFY c0216pFY, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        return Is.gb(str, ofk.LQ().pFY(), C0216pFY.gb(c0216pFY).toString(), z, z2, i, ofk, this.jK, this.cHk, this.Czi, this.Ofk, this.id);
    }

    private void gb(List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (gb(it.next(), false)) {
                z = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list2 : list) {
            gb gbVar = new gb();
            boolean zGb = gb(list2, !z);
            gbVar.gb = zGb ? 1.0f : pFY(list2, f, f2).pFY;
            gbVar.pFY = !zGb;
            arrayList.add(gbVar);
        }
        List<gb> listGb = LQ.gb(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((gb) arrayList.get(i)).gb != listGb.get(i).gb) {
                List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list3 = list.get(i);
                ax(list3);
                pFY(list3, f, listGb.get(i).gb);
            }
        }
    }

    private void gq(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        this.gb.remove(jK(ofk));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> listZMn = ofk.ZMn();
        if (listZMn == null || listZMn.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> it = listZMn.iterator();
        while (it.hasNext()) {
            ax(it.next());
        }
    }

    private String gq(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strAx = list.get(i).ax();
            if (i < list.size() - 1) {
                sb.append(strAx);
                sb.append("-");
            } else {
                sb.append(strAx);
            }
        }
        return sb.toString();
    }

    private boolean gb(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list, boolean z) {
        for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk : list) {
            com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK = ofk.LQ().jK();
            String strRpe = chkJK.rpe();
            if (TextUtils.equals(strRpe, "flex") || (z && ((TextUtils.equals(chkJK.ixo(), "flex") && TextUtils.equals(chkJK.rpe(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.gq.jK.gb.get(ofk.LQ().pFY()).intValue() == 7) || TextUtils.equals(strRpe, "flex")))) {
                return true;
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = list.iterator();
        while (it.hasNext()) {
            if (ax(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean ax(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> listZMn;
        if (!ofk.fw() && TextUtils.equals(ofk.LQ().jK().rpe(), "auto") && (listZMn = ofk.ZMn()) != null && listZMn.size() > 0) {
            if (listZMn.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = listZMn.get(0).iterator();
                while (it.hasNext()) {
                    if (!pFY(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk>> it2 = listZMn.iterator();
            while (it2.hasNext()) {
                if (gb(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void gb(List<gb> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list2) {
        float f2 = 0.0f;
        for (gb gbVar : list) {
            if (gbVar.pFY) {
                f2 += gbVar.gb;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).pFY && list2.get(i2).ED()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    gb gbVar2 = list.get(i3);
                    if (gbVar2.pFY && list2.get(i3).ED()) {
                        gbVar2.gb -= fCeil;
                    }
                }
            }
        }
    }

    private void ax(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.pFY.remove(gq(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = list.iterator();
        while (it.hasNext()) {
            gq(it.next());
        }
    }

    public void gb() {
        this.ax.clear();
        this.gb.clear();
        this.pFY.clear();
    }

    public ax gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        return this.gb.get(jK(ofk));
    }

    public ax gb(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list) {
        return this.pFY.get(gq(list));
    }

    private void gb(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, ax axVar) {
        this.gb.put(jK(ofk), axVar);
    }

    private void gb(List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> list, ax axVar) {
        this.pFY.put(gq(list), axVar);
    }
}
