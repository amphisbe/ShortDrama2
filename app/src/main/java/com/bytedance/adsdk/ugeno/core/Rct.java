package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.Czi;
import com.bytedance.adsdk.ugeno.pFY.gb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Rct {
    private id BPf;
    private YM Czi;
    private com.bytedance.adsdk.ugeno.gq.gb.gb Db;
    private Is LQ;
    private Czi Ofk;
    private jK YM;
    private float ZMn;
    private com.bytedance.adsdk.ugeno.pFY.ax<View> ax;
    private fw cHk;
    private float fw;
    private Context gb;
    private Ofk gq;
    private String id;
    private kf jK;
    private List<String> kf;
    private JSONObject pFY;
    private boolean pn;
    private boolean Is = true;
    private boolean Rct = false;

    public void gb(String str, Is is) {
        this.LQ = is;
        this.id = str;
        if (is != null) {
            this.pFY = is.gb();
        }
    }

    public com.bytedance.adsdk.ugeno.pFY.ax<View> pFY(Czi.gb gbVar, com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
        List<Czi.gb> listAx;
        gb.C0203gb c0203gbLQ = null;
        if (!Czi.gq(gbVar)) {
            return null;
        }
        String strAx = gbVar.ax();
        pFY pfyGb = gq.gb(strAx);
        if (pfyGb == null) {
            "not found component ".concat(String.valueOf(strAx));
            this.pn = true;
            if (this.kf == null) {
                this.kf = new ArrayList();
            }
            this.kf.add(strAx);
            return null;
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarGb = pfyGb.gb(this.gb);
        if (axVarGb == null) {
            return null;
        }
        axVarGb.Czi(com.bytedance.adsdk.ugeno.ax.pFY.gb(gbVar.gb(), this.pFY));
        axVarGb.Ofk(strAx);
        axVarGb.ax(gbVar.gq());
        axVarGb.gb(gbVar);
        axVarGb.gb(this.LQ);
        if (axVar instanceof com.bytedance.adsdk.ugeno.pFY.gb) {
            com.bytedance.adsdk.ugeno.pFY.gb gbVar2 = (com.bytedance.adsdk.ugeno.pFY.gb) axVar;
            axVarGb.gb(gbVar2);
            c0203gbLQ = gbVar2.LQ();
        }
        Iterator<String> itKeys = gbVar.gq().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(gbVar.gq().optString(next), this.pFY);
            axVarGb.gb(next, strGb);
            if (c0203gbLQ != null) {
                c0203gbLQ.gb(this.gb, next, strGb);
            }
        }
        if (axVarGb instanceof com.bytedance.adsdk.ugeno.pFY.gb) {
            List<Czi.gb> listJK = gbVar.jK();
            if (listJK == null || listJK.size() <= 0) {
                if (TextUtils.equals(axVarGb.vA(), "RecyclerLayout") && (listAx = this.Ofk.ax()) != null && listAx.size() > 0) {
                    Iterator<Czi.gb> it = listAx.iterator();
                    while (it.hasNext()) {
                        com.bytedance.adsdk.ugeno.pFY.ax<View> axVarPFY = pFY(it.next(), axVarGb);
                        if (axVarPFY != null && axVarPFY.iwK()) {
                            ((com.bytedance.adsdk.ugeno.pFY.gb) axVarGb).gb(axVarPFY);
                        }
                    }
                }
                return axVarGb;
            }
            if (TextUtils.equals(axVarGb.vA(), "Swiper")) {
                listJK.size();
            }
            Iterator<Czi.gb> it2 = listJK.iterator();
            while (it2.hasNext()) {
                com.bytedance.adsdk.ugeno.pFY.ax<View> axVarPFY2 = pFY(it2.next(), axVarGb);
                if (axVarPFY2 != null && axVarPFY2.iwK()) {
                    ((com.bytedance.adsdk.ugeno.pFY.gb) axVarGb).gb(axVarPFY2);
                }
            }
        }
        if (c0203gbLQ != null) {
            axVarGb.gb(c0203gbLQ.gb());
        }
        this.ax = axVarGb;
        return axVarGb;
    }

    public Rct(Context context) {
        this.gb = context;
    }

    public com.bytedance.adsdk.ugeno.pFY.ax<View> gb(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.pFY = jSONObject2;
        fw fwVar = this.cHk;
        if (fwVar != null) {
            fwVar.gb();
        }
        Czi czi = new Czi(jSONObject, jSONObject2, jSONObject3);
        this.Ofk = czi;
        czi.gb(this.ZMn, this.fw);
        this.Db = new com.bytedance.adsdk.ugeno.gq.gb.gb();
        if (!(this.jK instanceof com.bytedance.adsdk.ugeno.core.gb.pFY)) {
            this.ax = gb(this.Ofk.gb(), (com.bytedance.adsdk.ugeno.pFY.ax<View>) null);
            if (this.BPf == null) {
                fw fwVar2 = this.cHk;
                if (fwVar2 != null) {
                    fwVar2.pFY();
                    this.ax.gb(this.cHk);
                    this.cHk.ax();
                }
                gb(this.ax);
                if (this.cHk != null) {
                    ZMn zMn = new ZMn();
                    zMn.gb(0);
                    zMn.gb(this.ax);
                    this.cHk.gb(zMn);
                }
                return this.ax;
            }
            throw null;
        }
        this.Ofk.pFY();
        throw null;
    }

    public com.bytedance.adsdk.ugeno.pFY.ax<View> gb(Czi.gb gbVar, JSONObject jSONObject, JSONObject jSONObject2) {
        this.pFY = jSONObject;
        fw fwVar = this.cHk;
        if (fwVar != null) {
            fwVar.gb();
        }
        this.Db = new com.bytedance.adsdk.ugeno.gq.gb.gb();
        if (!(this.jK instanceof com.bytedance.adsdk.ugeno.core.gb.pFY)) {
            this.ax = gb(gbVar, (com.bytedance.adsdk.ugeno.pFY.ax<View>) null);
            fw fwVar2 = this.cHk;
            if (fwVar2 != null) {
                fwVar2.pFY();
                this.ax.gb(this.cHk);
            }
            gb(this.ax);
            return this.ax;
        }
        throw null;
    }

    public com.bytedance.adsdk.ugeno.pFY.ax<View> gb(Czi.gb gbVar, com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
        gb.C0203gb c0203gbLQ;
        List<Czi.gb> listAx;
        if (!Czi.gq(gbVar)) {
            return null;
        }
        String strAx = gbVar.ax();
        pFY pfyGb = gq.gb(strAx);
        pFY pfy = pfyGb;
        if (pfyGb == null) {
            this.pn = true;
            if (this.kf == null) {
                this.kf = new ArrayList();
            }
            this.kf.add(strAx);
            strAx = "View";
            gbVar.gb("View");
            pFY pfyGb2 = gq.gb("View");
            pfy = pfyGb2;
            if (pfyGb2 == null) {
                "not found component ".concat("View");
                return null;
            }
        }
        com.bytedance.adsdk.ugeno.pFY.ax axVarGb = pfy.gb(this.gb);
        if (axVarGb == null) {
            return null;
        }
        JSONObject jSONObjectGq = gbVar.gq();
        axVarGb.Czi(com.bytedance.adsdk.ugeno.ax.pFY.gb(gbVar.gb(), this.pFY));
        axVarGb.Ofk(strAx);
        axVarGb.ax(jSONObjectGq);
        axVarGb.gb(gbVar);
        axVarGb.pFY(this.pFY);
        Czi czi = this.Ofk;
        if (czi == null) {
            axVarGb.gb(true);
        } else {
            axVarGb.gb(czi.gq());
        }
        axVarGb.gb(this.LQ);
        axVarGb.gb(this.Db);
        Iterator<String> itKeys = jSONObjectGq.keys();
        if (axVar instanceof com.bytedance.adsdk.ugeno.pFY.gb) {
            com.bytedance.adsdk.ugeno.pFY.gb gbVar2 = (com.bytedance.adsdk.ugeno.pFY.gb) axVar;
            c0203gbLQ = gbVar2.LQ();
            axVarGb.gb(gbVar2);
        } else {
            c0203gbLQ = null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectGq.optString(next), this.pFY);
            axVarGb.gb(next, strGb);
            if (this.BPf != null) {
                throw null;
            }
            if (c0203gbLQ != null) {
                c0203gbLQ.gb(this.gb, next, strGb);
            }
        }
        if (c0203gbLQ != null) {
            axVarGb.gb(c0203gbLQ.gb());
        }
        if (axVarGb instanceof com.bytedance.adsdk.ugeno.pFY.gb) {
            List<Czi.gb> listJK = gbVar.jK();
            if (listJK != null && listJK.size() > 0) {
                if (TextUtils.equals(axVarGb.vA(), "Swiper")) {
                    listJK.size();
                }
                try {
                    Collections.sort(listJK, new Comparator<Czi.gb>() { // from class: com.bytedance.adsdk.ugeno.core.Rct.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
                        public int compare(Czi.gb gbVar3, Czi.gb gbVar4) {
                            return gbVar3.gq().optInt("order", 0) - gbVar4.gq().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<Czi.gb> it = listJK.iterator();
                while (it.hasNext()) {
                    com.bytedance.adsdk.ugeno.pFY.ax<View> axVarGb2 = gb(it.next(), (com.bytedance.adsdk.ugeno.pFY.ax<View>) axVarGb);
                    if (axVarGb2 != null && !axVarGb2.cP()) {
                        ((com.bytedance.adsdk.ugeno.pFY.gb) axVarGb).gb(axVarGb2, axVarGb2.OR());
                    }
                }
            } else {
                if (TextUtils.equals(axVarGb.vA(), "RecyclerLayout") && (listAx = this.Ofk.ax()) != null && listAx.size() > 0) {
                    Iterator<Czi.gb> it2 = listAx.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.adsdk.ugeno.pFY.ax<View> axVarGb3 = gb(it2.next(), (com.bytedance.adsdk.ugeno.pFY.ax<View>) axVarGb);
                        if (axVarGb3 != null && axVarGb3.iwK()) {
                            ((com.bytedance.adsdk.ugeno.pFY.gb) axVarGb).gb(axVarGb3);
                        }
                    }
                }
                return axVarGb;
            }
        }
        this.ax = axVarGb;
        return axVarGb;
    }

    public void pFY(JSONObject jSONObject) {
        fw fwVar = this.cHk;
        if (fwVar != null) {
            fwVar.ax();
        }
        this.pFY = jSONObject;
        gb(this.ax, jSONObject);
        gb(this.ax);
        if (this.cHk != null) {
            ZMn zMn = new ZMn();
            zMn.gb(0);
            zMn.gb(this.ax);
            this.cHk.gb(zMn);
        }
    }

    private void pFY(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        try {
            if (!axVar.oD() || axVar.pst() == null || axVar.pst().cHk() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", axVar.pst().cHk());
            this.pFY.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public List<String> pFY() {
        return this.kf;
    }

    public com.bytedance.adsdk.ugeno.pFY.ax<View> gb(JSONObject jSONObject) {
        fw fwVar = this.cHk;
        if (fwVar != null) {
            fwVar.gb();
        }
        Czi czi = new Czi(jSONObject, this.pFY);
        this.Ofk = czi;
        if (!(this.jK instanceof com.bytedance.adsdk.ugeno.core.gb.pFY)) {
            this.ax = pFY(czi.gb(), null);
            fw fwVar2 = this.cHk;
            if (fwVar2 != null) {
                fwVar2.pFY();
                this.ax.gb(this.cHk);
            }
            return this.ax;
        }
        czi.pFY();
        throw null;
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        if (axVar == null) {
            return;
        }
        if (axVar instanceof com.bytedance.adsdk.ugeno.pFY.gb) {
            axVar.gb(jSONObject);
            List<com.bytedance.adsdk.ugeno.pFY.ax<View>> listId = ((com.bytedance.adsdk.ugeno.pFY.gb) axVar).id();
            if (listId == null || listId.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.pFY.ax<View>> it = listId.iterator();
            while (it.hasNext()) {
                gb(it.next(), jSONObject);
            }
            return;
        }
        axVar.gb(jSONObject);
    }

    private void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
        List<com.bytedance.adsdk.ugeno.pFY.ax<View>> listId;
        if (axVar == null) {
            return;
        }
        JSONObject jSONObjectLK = axVar.lK();
        Iterator<String> itKeys = jSONObjectLK.keys();
        com.bytedance.adsdk.ugeno.pFY.gb gbVarMW = axVar.MW();
        gb.C0203gb c0203gbLQ = gbVarMW != null ? gbVarMW.LQ() : null;
        pFY(axVar);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(jSONObjectLK.optString(next), this.pFY);
            axVar.gb(next, strGb);
            if (c0203gbLQ != null) {
                c0203gbLQ.gb(this.gb, next, strGb);
            }
        }
        axVar.gb(this.gq);
        axVar.gb(this.jK);
        axVar.gb(this.Czi);
        id idVar = this.BPf;
        if (idVar != null) {
            axVar.gb(idVar);
        }
        jK jKVar = this.YM;
        if (jKVar != null) {
            axVar.gb(jKVar);
        }
        if ((axVar instanceof com.bytedance.adsdk.ugeno.pFY.gb) && (listId = ((com.bytedance.adsdk.ugeno.pFY.gb) axVar).id()) != null && listId.size() > 0) {
            Iterator<com.bytedance.adsdk.ugeno.pFY.ax<View>> it = listId.iterator();
            while (it.hasNext()) {
                gb(it.next());
            }
        }
        if (c0203gbLQ != null) {
            axVar.gb(c0203gbLQ.gb());
        }
        axVar.pFY();
    }

    public void gb(kf kfVar) {
        com.bytedance.adsdk.ugeno.core.gb.gb gbVarJK = com.bytedance.adsdk.ugeno.jK.gb().jK();
        if (gbVarJK == null) {
            this.jK = kfVar;
        } else {
            if (gbVarJK.gb(kfVar) == null) {
                this.jK = kfVar;
                return;
            }
            throw null;
        }
    }

    public void gb(YM ym) {
        this.Czi = ym;
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.pFY.ax<View>> listId;
        if (axVar == null) {
            return;
        }
        axVar.gb(str, objArr);
        if (!(axVar instanceof com.bytedance.adsdk.ugeno.pFY.gb) || (listId = ((com.bytedance.adsdk.ugeno.pFY.gb) axVar).id()) == null || listId.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.pFY.ax<View>> it = listId.iterator();
        while (it.hasNext()) {
            gb(it.next(), str, objArr);
        }
    }

    public boolean gb() {
        return this.pn;
    }

    public void gb(jK jKVar) {
        this.YM = jKVar;
    }
}
