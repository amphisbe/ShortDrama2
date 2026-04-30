package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Db;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.ax.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ax {
    protected Handler Czi;
    protected int ED;
    protected boolean Is;
    protected boolean LQ;
    protected com.bytedance.sdk.openadsdk.mediation.pFY.ax Ofk;
    protected boolean Rct;
    protected String cHk;
    protected com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK gq;
    protected double id;
    protected Map<Integer, List<kf>> jK;
    protected List<Integer> kf;
    protected com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY lK;
    protected List<Is> oD;
    protected final AtomicBoolean gb = new AtomicBoolean(false);
    protected final AtomicBoolean pFY = new AtomicBoolean(false);
    protected final AtomicBoolean ax = new AtomicBoolean(false);
    protected int Db = -1;
    protected final List<kf> pn = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.ax.ax> YM = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.ax.ax> ZMn = new CopyOnWriteArrayList();
    protected final List<com.bytedance.sdk.openadsdk.mediation.ax.ax> fw = new CopyOnWriteArrayList();
    protected List<com.bytedance.sdk.openadsdk.mediation.ax.ax> BPf = new CopyOnWriteArrayList();
    protected Map<String, Object> CJb = new HashMap();
    protected Ofk eo = new Ofk();
    protected AtomicBoolean bwT = new AtomicBoolean(false);
    protected boolean Wm = true;
    protected Rct lw = new Rct();
    protected final AtomicBoolean rpe = new AtomicBoolean(false);
    protected boolean ixo = false;
    protected int OR = 0;
    protected Map<String, com.bytedance.sdk.openadsdk.mediation.gb.jK> pst = new ConcurrentHashMap();
    protected final com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY MW = new com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY();

    public void Db() {
        gb(0, false);
        kf();
    }

    public abstract void UF();

    public void Xia() {
        if (n_() && com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY(this.cHk, LQ()) == 3) {
            int i = 0;
            int i2 = 0;
            for (List<kf> list : this.jK.values()) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    kf kfVar = list.get(size);
                    if (com.bytedance.sdk.openadsdk.mediation.gq.gb.gb.gb(kfVar.YM())) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, "ignore shown ad ", kfVar.YM(), "for preL V3");
                        list.remove(kfVar);
                    }
                    int iZMn = kfVar.ZMn();
                    if (iZMn == 2) {
                        i++;
                    } else if (iZMn == 1 || iZMn == 3) {
                        i2++;
                    }
                }
            }
            for (Map.Entry<Integer, List<kf>> entry : this.jK.entrySet()) {
                Integer key = entry.getKey();
                if (entry.getValue().isEmpty()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, "ignore level", key, "for preL V3");
                    this.kf.remove(key);
                }
            }
            if (this.kf.isEmpty()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "no config after ignore shown ads for preL V3");
                return;
            }
            if (i == 0) {
                this.LQ = false;
            }
            if (i2 == 0) {
                this.Is = false;
            }
        }
    }

    abstract void gb(int i, boolean z);

    public void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
    }

    public abstract boolean gb(kf kfVar, int i);

    public boolean n_() {
        return false;
    }

    public int o_() {
        return -1;
    }

    public abstract void pFY(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk);

    public abstract void pFY(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar);

    public boolean pFY(String str) {
        if (TextUtils.isEmpty(str) || !fw() || !ED()) {
            return false;
        }
        Iterator<kf> it = this.pn.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().YM())) {
                return false;
            }
        }
        return true;
    }

    public abstract void vA();

    private void ax(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2;
        if (axVar == null || (axVar2 = this.Ofk) == null || !axVar2.Czi() || axVar.Dy() || axVar.Lb()) {
            return;
        }
        axVar.UF();
    }

    public boolean BPf() {
        return this.Is;
    }

    public boolean CJb() {
        return this.Rct;
    }

    public boolean ED() {
        return this.Db == 1;
    }

    public void Is() {
        Rct rct = this.lw;
        if (rct != null) {
            rct.pFY = 2;
        }
    }

    public int LQ() {
        Rct rct = this.lw;
        if (rct != null) {
            return rct.pFY;
        }
        return 0;
    }

    public boolean MW() {
        return this.fw.size() + this.YM.size() >= pst();
    }

    public List<com.bytedance.sdk.openadsdk.mediation.ax.ax> OR() {
        ArrayList arrayList = new ArrayList();
        if (!Wm.gb(this.BPf)) {
            arrayList.addAll(this.BPf);
        }
        Czi.gb(arrayList, Czi.gb());
        return arrayList;
    }

    public String Rct() {
        Rct rct = this.lw;
        if (rct != null) {
            return rct.ax;
        }
        return null;
    }

    public String Wm() {
        Rct rct = this.lw;
        if (rct == null) {
            return null;
        }
        return rct.gb;
    }

    public List<kf> YM() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || jKVar.vA() == null || this.gq.vA().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (kf kfVar : this.gq.vA()) {
            if (kfVar != null && kfVar.ZMn() == 100) {
                arrayList.add(kfVar);
            }
        }
        return arrayList;
    }

    public List<kf> ZMn() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || jKVar.vA() == null || this.gq.vA().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (kf kfVar : this.gq.vA()) {
            if (kfVar != null && !kfVar.UF() && (kfVar.ZMn() == 1 || kfVar.ZMn() == 3)) {
                arrayList.add(kfVar);
            }
        }
        return arrayList;
    }

    public boolean eo() {
        return this.Db > 0;
    }

    public boolean fw() {
        return this.LQ;
    }

    public List<com.bytedance.sdk.openadsdk.mediation.ax.ax> ixo() {
        ArrayList arrayList = new ArrayList();
        if (!Wm.gb(this.YM)) {
            arrayList.addAll(this.YM);
        }
        if (!Wm.gb(this.ZMn)) {
            arrayList.addAll(this.ZMn);
        }
        Czi.gb(arrayList, Czi.gb());
        return arrayList;
    }

    public String lw() {
        return this.cHk;
    }

    public boolean nU() {
        return (this.fw.size() == 0 && this.YM.size() == 0 && this.ZMn.size() == 0 && this.BPf.size() == 0) ? false : true;
    }

    public boolean oD() {
        return this.fw.size() >= pst();
    }

    public int pst() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
        if (axVar == null) {
            return 1;
        }
        return axVar.eo();
    }

    public List<com.bytedance.sdk.openadsdk.mediation.ax.ax> rpe() {
        ArrayList arrayList = new ArrayList();
        if (!Wm.gb(this.BPf)) {
            arrayList.addAll(this.BPf);
        }
        if (!Wm.gb(this.YM)) {
            arrayList.addAll(this.YM);
        }
        if (!Wm.gb(this.ZMn)) {
            arrayList.addAll(this.ZMn);
        }
        Czi.gb(arrayList, Czi.gb());
        if (!Wm.gb(this.fw)) {
            arrayList.addAll(0, this.fw);
        }
        return arrayList;
    }

    public void bwT() {
        Rct rct;
        if (fw() && (rct = this.lw) != null && !TextUtils.isEmpty(rct.gb)) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = this.fw.iterator();
            while (it.hasNext()) {
                it.next().pFY("server_bidding_extra", this.lw.gb);
            }
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it2 = this.ZMn.iterator();
            while (it2.hasNext()) {
                it2.next().pFY("server_bidding_extra", this.lw.gb);
            }
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it3 = this.YM.iterator();
            while (it3.hasNext()) {
                it3.next().pFY("server_bidding_extra", this.lw.gb);
            }
        }
    }

    public void gb(String str) {
        Rct rct = this.lw;
        if (rct != null) {
            rct.ax = str;
        }
    }

    public void kf() {
        if (MW()) {
            if (this.fw.size() >= pst()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "throw successful recovery_P -layer pool ads satisfied the quantity, returned directly ...");
                vA();
                return;
            }
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = this.YM.iterator();
            while (it.hasNext()) {
                if (gb(it.next()) && pn()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "throw successful recovery _ advertisements in the ordinary layer pool meet the quantity, and meet the return conditions of Client Bidding, give successful callbacks, return directly ...... ");
                    vA();
                    return;
                }
            }
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq lK() {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = null;
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().UF() || (listRpe = rpe()) == null || listRpe.size() == 0) {
            return null;
        }
        try {
            axVar = listRpe.get(0);
        } catch (Throwable unused) {
        }
        return Db.gb(axVar, false);
    }

    public boolean pn() {
        if (!BPf() || this.rpe.get() || this.eo.pFY() == 0) {
            return true;
        }
        return false;
    }

    public void gb(Context context, final com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, final List<kf> list, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gq.ax.jK jKVar = new com.bytedance.sdk.openadsdk.mediation.gq.ax.jK();
        this.Db = 0;
        Rct rct = this.lw;
        if (rct != null) {
            rct.gq = true;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.ax.pFY pfy = new com.bytedance.sdk.openadsdk.mediation.gq.ax.pFY();
        pfy.gb = axVar;
        pfy.pFY = list;
        pfy.gq = this.gq;
        pfy.cHk = z;
        pfy.jK = axVar != null ? axVar.iwK() : 1;
        jKVar.gb(this.pst, context, pfy, new gq.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax.1
            @Override // com.bytedance.sdk.openadsdk.mediation.gq.ax.gq.gb
            public void gb(com.bytedance.sdk.openadsdk.mediation.gq.ax.gb gbVar, id idVar) {
                ax.this.gb(axVar, (List<kf>) list, gbVar, idVar);
            }
        });
    }

    public void pFY(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ax((com.bytedance.sdk.openadsdk.mediation.ax.ax) it.next());
        }
        if (this.ZMn.size() == 0) {
            return;
        }
        ArrayList<com.bytedance.sdk.openadsdk.mediation.ax.ax> arrayList2 = new ArrayList();
        arrayList2.addAll(this.ZMn);
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : arrayList2) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    gb(axVar, gb.EnumC0347gb.LOW_PRICE);
                    break;
                }
                com.bytedance.sdk.openadsdk.mediation.ax.ax next = it2.next();
                if (next == null || axVar == null || next != axVar) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, List<kf> list, com.bytedance.sdk.openadsdk.mediation.gq.ax.gb gbVar, id idVar) {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list4;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list5;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list6;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list7;
        if (this.lw != null && gbVar != null && !TextUtils.isEmpty(gbVar.ax)) {
            this.lw.gb = gbVar.ax;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        String strUF = jKVar != null ? jKVar.UF() : null;
        if (gbVar != null) {
            this.oD = gbVar.id;
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, gbVar.jK, gbVar.cHk, strUF, gbVar.ax, this.eo.gb() ? 1 : 0, gbVar.Czi, gbVar.Ofk, gbVar.id, idVar);
        }
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.eo.gb((String) null);
            }
        }
        this.eo.gb(0, true);
        if (gbVar != null && !Wm.gb(gbVar.gb)) {
            this.Db = 1;
            if (this.gb.get() || this.pFY.get()) {
                return;
            }
            Handler handler = this.Czi;
            if (handler != null) {
                handler.removeMessages(4);
                this.Czi.removeMessages(1);
                this.Czi.removeMessages(3);
            }
            this.pn.clear();
            List<kf> list8 = gbVar.gb;
            if (list8 != null) {
                this.pn.addAll(list8);
            }
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar2 = this.gq;
            if (jKVar2 != null) {
                gb(this.pn, jKVar2.gq());
            }
            if (Wm.gb(this.pn)) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "serverBidding response ......... There is no P layer, and ordinary advertisements have not won ..... directly");
                List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list9 = this.fw;
                if ((list9 != null && list9.size() > 0) || (((list5 = this.YM) != null && list5.size() > 0) || (((list6 = this.ZMn) != null && list6.size() > 0) || ((list7 = this.BPf) != null && list7.size() > 0)))) {
                    if (!this.Is) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "No client bidding....Successful callback....");
                        vA();
                    } else if (pn()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "If there is client bidding and the conditions for triggering a successful callback are met, then a successful callback is given....");
                        vA();
                    }
                } else {
                    pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                }
            } else {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "serverBidding responds back.......Start requesting waterFallConfig from scratch");
                Db();
            }
        } else {
            this.Db = 2;
            if (this.gb.get() || this.pFY.get()) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "serverBidding response failed .........");
            if (!this.eo.gb() && this.eo.Czi()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "all ads have been loaded ...");
                List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list10 = this.fw;
                if ((list10 != null && list10.size() > 0) || (((list2 = this.YM) != null && list2.size() > 0) || (((list3 = this.ZMn) != null && list3.size() > 0) || ((list4 = this.BPf) != null && list4.size() > 0)))) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "exchange's response failed and all advertisements have been loaded, then successfully recovered ...");
                    vA();
                } else {
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar3 = this.gq;
                    if (jKVar3 != null && jKVar3.cHk()) {
                        pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(10013, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(10013)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    } else {
                        pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    }
                }
            } else {
                kf();
            }
        }
        if (gbVar == null || !gbVar.pFY) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).gb().pFY(1);
    }

    public void pFY(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().HzY()) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, this.Ofk, YM.gb(Thread.currentThread().getStackTrace()), 2);
        }
    }

    public void pFY(int i) {
        Rct rct = this.lw;
        if (rct != null) {
            rct.pFY = i;
        }
    }

    public boolean gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        Map<Integer, List<kf>> map;
        if (axVar == null || TextUtils.isEmpty(axVar.lw()) || !axVar.HzY() || (map = this.jK) == null) {
            return false;
        }
        List<kf> list = map.get(Integer.valueOf(axVar.td()));
        if (Wm.gb(list)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        Collections.sort(arrayList);
        return !Wm.pFY(arrayList) && axVar.lw().equals(((kf) arrayList.get(0)).YM());
    }

    public void gb(List<kf> list, boolean z) {
        Map<Integer, List<kf>> mapGb;
        this.MW.gb(list);
        if (list == null) {
            list = new ArrayList<>();
        }
        if (z) {
            mapGb = com.bytedance.sdk.openadsdk.mediation.gq.ax.ax.pFY(list);
        } else {
            mapGb = com.bytedance.sdk.openadsdk.mediation.gq.ax.ax.gb(list);
        }
        if (mapGb == null) {
            mapGb = new HashMap<>();
        }
        this.jK = mapGb;
        ArrayList arrayList = new ArrayList();
        this.kf = arrayList;
        arrayList.addAll(this.jK.keySet());
        Xia();
        pFY.gb(this.kf);
        this.eo.pFY(this.kf);
        this.eo.gb(list, YM(), ZMn());
        gb(list);
    }

    public void gb(List<kf> list) {
        if (list != null && list.size() != 0) {
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : this.YM) {
                Iterator<kf> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Ads that have responded: " + axVar.lw() + " are not in the waterFall list of severBidding and need to be removed");
                        this.YM.remove(axVar);
                        this.BPf.add(axVar);
                        break;
                    } else {
                        kf next = it.next();
                        if (axVar == null || next == null || !axVar.lw().equals(next.YM())) {
                        }
                    }
                }
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The advertisements that have responded have been filtered by serverBidding: " + this.YM.size());
            return;
        }
        this.YM.clear();
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "There is no winning ordinary advertisement, ordinary advertisements are all filtered out:" + this.YM.size());
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, gb.EnumC0347gb enumC0347gb) {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2;
        if (axVar == null || (axVar2 = this.Ofk) == null || enumC0347gb == null || !axVar2.Czi()) {
            return;
        }
        new HashMap().put("bidding_lose_reason", enumC0347gb);
    }

    public void gb(boolean z, StackTraceElement[] stackTraceElementArr) {
        if (z) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb((com.bytedance.sdk.openadsdk.mediation.ax.ax) null, this.Ofk, YM.gb(stackTraceElementArr), 3);
        }
    }
}
