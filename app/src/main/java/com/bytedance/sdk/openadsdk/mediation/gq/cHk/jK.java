package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.OR;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.gb.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.id;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY;
import com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY;
import com.thinkup.core.common.oo0.on;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class jK extends ax implements jK.gb {
    protected com.bytedance.sdk.openadsdk.mediation.ax.ax Ah;
    protected com.bytedance.sdk.openadsdk.mediation.ax.ax Bn;
    protected com.bytedance.sdk.openadsdk.mediation.gq.Is.gq Dy;
    protected com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK HMo;
    protected Context HzY;
    private boolean Kj;
    protected long Lb;
    protected long UF;
    protected long Xia;
    protected long iwK;
    protected com.bytedance.sdk.openadsdk.mediation.gb.pFY.jK jnv;
    protected pFY.ax sF;
    protected int sNp;
    protected int tR;
    private final long nU = 500;
    protected volatile boolean QLD = false;
    protected volatile boolean we = false;
    protected volatile boolean td = false;
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gb.jK> TXb = new HashMap();
    protected int ChH = -1000;
    protected int cP = -1000;
    protected final AtomicBoolean xQf = new AtomicBoolean(false);
    private ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.pFY.pFY> FR = new ConcurrentHashMap<>();
    protected long jtD = 0;
    private long wQM = 0;
    private final Map<Integer, List<kf>> KiD = new HashMap();
    protected boolean VsY = false;
    private final AtomicBoolean WM = new AtomicBoolean(false);
    protected int Cp = 0;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gq> lm = new ConcurrentHashMap<>();
    private final Comparator<kf> fOT = new Comparator<kf>() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.6
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compare(kf kfVar, kf kfVar2) {
            return kfVar.bwT() - kfVar2.bwT();
        }
    };
    private final Comparator<kf> yF = new Comparator<kf>() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.7
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compare(kf kfVar, kf kfVar2) {
            if (kfVar.eo() >= kfVar2.eo()) {
                return -1;
            }
            return 1;
        }
    };
    protected final long vA = SystemClock.elapsedRealtime();

    private com.bytedance.sdk.openadsdk.mediation.ax.ax cHk(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = null;
        if (list != null && list.size() != 0) {
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : list) {
                if (axVar == null || axVar2.YM() < axVar.YM()) {
                    axVar = axVar2;
                }
            }
        }
        return axVar;
    }

    public void ChH() {
        gb(0, false);
    }

    public boolean Czi(int i) {
        Map<Integer, List<kf>> map = this.jK;
        if (map == null) {
            this.Cp = 2;
            return false;
        }
        List<kf> list = map.get(0);
        if (list == null || list.size() == 0) {
            this.Cp = 2;
            return false;
        }
        kf kfVar = list.get(i);
        boolean zGb = gb(kfVar, list.size());
        if (zGb) {
            this.Czi.sendEmptyMessageDelayed(10, kfVar != null ? kfVar.Lb() : 5000L);
            return zGb;
        }
        this.Cp = 2;
        return zGb;
    }

    public abstract void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar);

    public boolean gq(int i) {
        kf next;
        List<kf> list = this.jK.get(Integer.valueOf(i));
        if (list != null) {
            Iterator<kf> it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next != null && next.ixo() && TextUtils.equals(next.pn(), PAGMConst.ADN_NAME_PANGLE)) {
                    break;
                }
            }
            next = null;
        } else {
            next = null;
        }
        return next != null && next.id() == 3;
    }

    public abstract void jK();

    public boolean jK(int i) {
        List<kf> list;
        Handler handler;
        Handler handler2;
        Map<Integer, List<kf>> map = this.jK;
        if (map == null || (list = map.get(Integer.valueOf(i))) == null || list.size() == 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "loadAdByLoadSort start...execute the currently loaded level：loadSort:" + i + "  waterFallConfig.size:" + list.size());
        boolean z = list.get(0) != null && list.get(0).ZMn() == 100;
        boolean z2 = list.get(0) != null && (list.get(0).ZMn() == 1 || list.get(0).ZMn() == 3);
        boolean z3 = list.get(0) != null && list.get(0).ZMn() == 2;
        boolean z4 = list.get(0) != null && list.get(0).ZMn() == 0;
        if (z2) {
            this.eo.pFY(list.size());
        }
        this.eo.gb(i, list.size());
        Message message = new Message();
        if (z) {
            message.what = 4;
        } else if (z2) {
            message.what = 5;
        } else if (z4) {
            message.what = 1;
            message.arg1 = on.n;
        }
        long j = z2 ? this.Lb : this.Xia;
        if (!z3 && (handler2 = this.Czi) != null) {
            if (message.what == 4) {
                handler2.removeMessages(4);
            } else {
                handler2.removeMessages(1);
            }
            this.Czi.sendMessageDelayed(message, j);
        }
        if (this.UF != 0 && (handler = this.Czi) != null) {
            handler.removeMessages(3);
            this.Czi.sendEmptyMessageDelayed(3, this.UF);
        }
        boolean z5 = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                if (gb(list.get(i2), list.size())) {
                    z5 = true;
                }
            } catch (Throwable unused) {
            }
        }
        return z5;
    }

    public void pFY(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
    }

    private boolean Dy() {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list = this.fw;
        if (list != null) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().sF()) {
                    return true;
                }
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2 = this.ZMn;
        if (list2 != null) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next().sF()) {
                    return true;
                }
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3 = this.YM;
        if (list3 == null) {
            return false;
        }
        Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next().sF()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FR() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
        if ((axVar == null || axVar.ixo() != 7) && this.Ofk.ixo() != 8) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2 = this.Ofk;
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 = this.Bn;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.wQM;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar2, axVar3, jElapsedRealtime, jKVar != null ? jKVar.UF() : null);
    }

    private void Lb() {
        Handler handler = this.Czi;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    private void TXb() {
        if (this.Czi != null) {
            if (!Dy()) {
                this.Czi.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!jK.this.gb.get() || jK.this.ax.get()) {
                            return;
                        }
                        jK.this.ax.set(true);
                        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = jK.this.Ofk;
                        if ((axVar != null && axVar.ixo() == 7) || jK.this.Ofk.ixo() == 8) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "M-SDK ---- Setting CacheTimeout has reached time [" + com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().pFY(jK.this.Ofk.kf()) + "], Give the external invokeadvideocache ...");
                        }
                        if (jK.this.n_()) {
                            return;
                        }
                        jK.this.FR();
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                            }
                        });
                    }
                }, com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().pFY(this.Ofk.kf()));
                return;
            }
            if (!this.gb.get() || this.ax.get()) {
                return;
            }
            this.ax.set(true);
            com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
            if ((axVar != null && axVar.ixo() == 7) || this.Ofk.ixo() == 8) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "From onAdLoaded to external invokeAdVideoCache");
            }
            if (n_()) {
                return;
            }
            FR();
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.3
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    private void id() {
        if (this.HMo != null) {
            throw null;
        }
        pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40027, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40027)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
    }

    private int iwK() {
        List<kf> list;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        int size = 0;
        if (jKVar == null) {
            return 0;
        }
        Map<Integer, List<kf>> mapZMn = jKVar.ZMn();
        if (mapZMn != null && mapZMn.size() != 0) {
            ArrayList<Integer> arrayList = new ArrayList();
            arrayList.addAll(mapZMn.keySet());
            for (Integer num : arrayList) {
                if (this.eo.gq(num.intValue()) && (list = mapZMn.get(num)) != null) {
                    size += list.size();
                }
            }
        }
        return size;
    }

    public void Ah() {
        kf kfVarXQf;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || (kfVarXQf = jKVar.xQf()) == null) {
            return;
        }
        int iED = kfVarXQf.ED();
        List<Integer> list = this.kf;
        if (list != null) {
            list.add(Integer.valueOf(iED));
        }
        List<kf> arrayList = this.jK.get(Integer.valueOf(iED));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.jK.put(Integer.valueOf(iED), arrayList);
        }
        arrayList.add(kfVarXQf);
        Ofk ofk = this.eo;
        ofk.gb(ofk.gq() + 1);
        gb(this.kf.size() - 1, false);
    }

    public List<kf> Cp() {
        boolean z;
        List<kf> arrayList = new ArrayList<>();
        if (this.td) {
            return arrayList;
        }
        List<Integer> list = this.kf;
        int i = 0;
        if (list == null || list.size() <= 0) {
            z = false;
        } else {
            int i2 = 0;
            z = false;
            while (i < list.size()) {
                Integer num = list.get(i);
                int iIntValue = num.intValue();
                if (iIntValue == -100) {
                    i2 = 1;
                }
                if (iIntValue < -100) {
                    z = true;
                }
                if (this.jK.get(num) != null) {
                    arrayList.addAll(this.jK.get(num));
                }
                i++;
            }
            i = i2;
        }
        if (i == 0 && BPf() && !Wm.pFY(this.ZMn)) {
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : this.ZMn) {
                if (this.gq != null && (axVar.Dy() || axVar.Lb())) {
                    kf kfVarCHk = this.gq.cHk(axVar.lw());
                    if (kfVarCHk != null) {
                        arrayList.add(kfVarCHk);
                    }
                }
            }
        }
        if (!z) {
            List<kf> listYM = YM();
            if (!Wm.gb(listYM)) {
                arrayList.addAll(listYM);
            }
        }
        Iterator<kf> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                it.remove();
            }
        }
        if (fw() || BPf()) {
            return Czi(arrayList);
        }
        Collections.sort(arrayList, this.fOT);
        return arrayList;
    }

    public void HMo() {
        com.bytedance.sdk.openadsdk.mediation.gb.jK value;
        for (Map.Entry<String, com.bytedance.sdk.openadsdk.mediation.gb.jK> entry : this.TXb.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                value.gb(true);
            }
        }
    }

    public int HzY() {
        return this.sNp;
    }

    public void QLD() {
        this.Ofk.jK(LQ());
        this.Ofk.cHk(Rct());
        this.Ofk.pFY(this.cHk);
        this.Ofk.Czi(Czi.gq());
        this.Ofk.Ofk(Czi.ax());
        this.Ofk.gb(this.gq);
        if (this.Ofk.Db() != null) {
            this.Ofk.Db().gb().put("tt_request_ad_type", Integer.valueOf(this.Ofk.pn()));
        }
        this.Ofk.id(com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY(this.cHk, LQ()));
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null) {
            this.Ofk.gb(jKVar.fw());
            this.Ofk.ax(this.gq.bwT());
            this.Ofk.cHk(this.gq.BPf());
            this.Ofk.Czi(this.gq.CJb());
            this.Ofk.jK(this.gq.Is());
            this.Ofk.gb(this.gq.id());
            this.Ofk.gb(this.gq.Xia());
            this.Ofk.pFY(this.gq.iwK());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void UF() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
        if ((axVar != null && axVar.ixo() == 7) || this.Ofk.ixo() == 8) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "advertising cache is successful! Return to the outside: InvokeAdvideocacheonMainui ...");
        }
        if (n_()) {
            return;
        }
        FR();
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.5
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void VsY() {
        if (this.HMo != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk);
            throw null;
        }
        ax(41006);
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Ofk, -4);
        id();
    }

    public void ax(int i) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Ofk, jKVar != null ? jKVar.UF() : null, !n_(), Wm(), i);
    }

    public void cP() {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        this.eo.gb(true);
        HMo();
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3 = this.fw;
        if ((list3 == null || list3.size() <= 0) && (((list = this.YM) == null || list.size() <= 0) && ((list2 = this.ZMn) == null || list2.size() <= 0))) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "total load time timeout ....... without advertising recovery failure");
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(on.n, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(on.n)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "total load time timeout ....... there is a successful recovery");
        vA();
    }

    public void gb(String str, String str2, String str3, String str4, int i, String str5) {
        com.bytedance.sdk.openadsdk.mediation.pFY.pFY pfy = this.FR.get(str);
        if (pfy == null) {
            pfy = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY();
        }
        pfy.pFY(str).ax(str2).gq(str3).gb(i).jK(str5).gb(str4);
        this.FR.put(str, pfy);
    }

    public void jnv() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null) {
            this.id = jKVar.YM();
            this.UF = this.gq.rpe();
            this.Xia = this.gq.ixo();
            this.iwK = this.gq.OR();
            this.Lb = this.gq.Db();
            this.Is = this.gq.ED();
            this.LQ = this.gq.eo();
            this.Rct = this.gq.Rct() == 0;
            this.tR = this.gq.Xia();
            this.sNp = this.gq.iwK();
        }
    }

    public void jtD() {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        if (this.eo.pFY() != 0 || this.rpe.get()) {
            return;
        }
        this.Czi.removeMessages(5);
        if (fw() && eo()) {
            if (MW()) {
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
                if (jKVar == null || !jKVar.jK() || this.YM.size() < pst()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding advertisement successfully returned ... All clientBidding has returned results and did not reach its layer time ... The number of advertisements in the current advertising pool meets the requirements ... Return directly ... ");
                    vA();
                } else if (this.MW.gb()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "price mode, best price CallBackForClientBidding ...Give a successful callback...");
                    vA();
                }
            }
            if (this.eo.gb() || !this.eo.Czi()) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "all ads have been loaded ...");
            List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list4 = this.fw;
            if ((list4 == null || list4.size() <= 0) && (((list = this.YM) == null || list.size() <= 0) && (((list2 = this.ZMn) == null || list2.size() <= 0) && ((list3 = this.BPf) == null || list3.size() <= 0)))) {
                pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding advertisement returns and reaches clientBidding, all the advertisements have returned results ... directly ...");
            vA();
        }
    }

    public Map<String, Object> sF() {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
        if (axVar != null) {
            return axVar.Kj();
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
        return (listRpe == null || listRpe.size() == 0) ? new HashMap() : listRpe.get(0).Kj();
    }

    public void tR() {
        this.xQf.set(false);
        this.bwT.set(false);
        this.ZMn.clear();
        this.YM.clear();
        this.fw.clear();
        this.gb.set(false);
        this.pFY.set(false);
        this.ax.set(false);
        Handler handler = this.Czi;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Ofk ofk = this.eo;
        if (ofk != null) {
            ofk.jK();
        }
        Rct rct = this.lw;
        if (rct != null) {
            rct.gb = null;
        }
    }

    public boolean td() {
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> listGq;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "mLoadSortList: " + this.kf);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(this.cHk, this.Ofk, jKVar != null ? jKVar.UF() : null) && (listGq = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gq(this.cHk)) != null && listGq.size() > 0) {
            for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2 : listGq) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jKVar2.gb);
                gq(arrayList);
            }
            if (this.fw.size() > 0 || this.ZMn.size() > 0 || this.YM.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "--==-- hit cache!!! -----");
                return true;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "--==-- not hit cache!!! -----");
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void vA() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar;
        if (this.WM.compareAndSet(false, true) && (jKVar = this.gq) != null && jKVar.Dy() && this.gq.xQf() != null && this.fw.size() < this.ED) {
            Ah();
            return;
        }
        if (sNp()) {
            return;
        }
        Lb();
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + " advertisement is successfully loaded! Return to the outside: InvokeadloadCallBackonMainui ........ P.Size:" + this.fw.size() + "   bidding.size:" + this.ZMn.size() + "   normal.size:" + this.YM.size() + " filter.size " + this.BPf.size());
        this.gb.set(true);
        bwT();
        if ((Kj() || (wQM() && !this.VsY)) && (fw() || BPf())) {
            List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(listRpe.size() > 0 ? listRpe.get(0) : null, listRpe.size() > 1 ? listRpe.get(1) : null, this.oD, this.Ofk);
        }
        if (n_()) {
            gb(true);
            return;
        }
        int iPst = (this.fw.size() + this.YM.size()) + this.ZMn.size() >= pst() ? pst() : this.fw.size() + this.YM.size() + this.ZMn.size();
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.12
            @Override // java.lang.Runnable
            public void run() {
                jK.this.jK();
            }
        });
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe2 = rpe();
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = (listRpe2 == null || listRpe2.isEmpty()) ? null : listRpe2.get(0);
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2 = this.Ofk;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.jtD;
        int iIwK = iwK();
        int iCHk = cHk(this.ChH);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar2 = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar2, axVar, jElapsedRealtime, iIwK, iCHk, 0, jKVar2 != null ? jKVar2.UF() : null, iPst, !n_());
        TXb();
    }

    public ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.mediation.pFY.pFY> we() {
        return this.FR;
    }

    public void xQf() {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "exceeds the shortest loading time of the current layer ...");
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        if (oD()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Exceeded the shortest loading time of the current layer...There is a P-layer advertisement callback successfully sent out....");
            vA();
        }
        if (fw() && !eo()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "exceeds the shortest loading time of the current layer ..... There is currently a Serverbidding advertisement, the serverBidding request has not been launched or returned ...");
            return;
        }
        if (MW() && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "exceeds the shortest loading time of the current layer and meets the client bidding restriction.... There is an advertisement callback successfully sent out....");
            vA();
        }
    }

    public jK(Context context, String str) {
        Map<Integer, List<kf>> mapZMn;
        this.HzY = context;
        this.cHk = str;
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq gqVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax();
        this.Dy = gqVarAx;
        if (gqVarAx != null) {
            pFY(gqVarAx.we());
            gb(this.Dy.BPf());
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb = this.Dy.gb(this.cHk);
            this.gq = jKVarGb;
            this.MW.gb(jKVarGb);
            jnv();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null && (mapZMn = jKVar.ZMn()) != null) {
            for (Map.Entry<Integer, List<kf>> entry : mapZMn.entrySet()) {
                List<kf> value = entry.getValue();
                if (value != null && value.size() > 0 && value.get(0).ZMn() == 100) {
                    this.KiD.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Looper looperPFY = com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY();
        if (looperPFY != null) {
            this.Czi = new Handler(looperPFY) { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    jK.this.gb(message);
                }
            };
        }
    }

    private boolean Kj() {
        if (n_() && o_() == 2) {
            return true;
        }
        return false;
    }

    private com.bytedance.sdk.openadsdk.mediation.gb.jK pFY(kf kfVar) {
        if (kfVar == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, "wfcBean is null getTTAbsAdLoaderAdapter fail");
            return null;
        }
        return Czi.gb(this.cHk, kfVar);
    }

    private boolean wQM() {
        if (!n_()) {
            return true;
        }
        return false;
    }

    public void Bn() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarPFY = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().pFY(this.cHk);
        if (axVarPFY != null) {
            this.Ofk.Ofk(axVarPFY.Xia());
            this.Ofk.Ofk(axVarPFY.iwK());
        }
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(this.cHk, this.Ofk);
        ax(0);
        ax((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null);
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax axVarAx = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().ax(this.cHk);
        if (axVarAx != null) {
            this.lw = axVarAx.lw;
            this.FR = axVarAx.we();
        }
        vA();
    }

    public void Ofk() {
        final StackTraceElement[] stackTrace;
        if (com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().HMo()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.8
                @Override // java.lang.Runnable
                public void run() {
                    jK.this.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41007, "Pangle Mediation can't serve ad requests from current region"));
                }
            });
            return;
        }
        final boolean zHzY = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().HzY();
        if (zHzY) {
            stackTrace = Thread.currentThread().getStackTrace();
        } else {
            stackTrace = null;
        }
        if (this.Czi == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "msdk ThreadHandler can't be null!");
            ax(41043);
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(41043, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41043)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.9
            @Override // java.lang.Runnable
            public void run() {
                List<Integer> list;
                Map<Integer, List<kf>> map;
                com.bytedance.sdk.openadsdk.mediation.gq.Is.gq gqVar;
                jK.this.jtD = SystemClock.elapsedRealtime();
                jK.this.ax();
                if (!com.bytedance.sdk.openadsdk.mediation.id.pFY.pFY()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "msdk is not initialized !!!");
                    jK.this.ax(1);
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(1, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(1)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                if (jK.this.td) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "Call the destroyer_destroy () !!!");
                    jK.this.ax(41044);
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(41044, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41044)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                jK jKVar = jK.this;
                if (jKVar.HzY == null) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "context is null !!!");
                    jK.this.ax(41005);
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(41005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                if (jKVar.Ofk == null) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "adslot cannot be null!");
                    jK.this.ax(40026);
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40026, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40026)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                if (jKVar.gq == null && (gqVar = jKVar.Dy) != null) {
                    jKVar.gq = gqVar.gb(jKVar.cHk);
                    jK.this.jnv();
                    jK.this.ax();
                }
                jK.this.QLD = true;
                jK.this.tR();
                if (gb.gb().pFY()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "request too frequent, triggers the fusion mechanism");
                    jK.this.ax(40043);
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40043, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40043)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                String strGb = com.bytedance.sdk.openadsdk.mediation.gq.Rct.gb.gb(jK.this.Ofk.LQ());
                if (!TextUtils.isEmpty(strGb)) {
                    jK.this.Is();
                    jK jKVar2 = jK.this;
                    jKVar2.gq = com.bytedance.sdk.openadsdk.mediation.gq.Rct.gb.gb(jKVar2.gq, strGb);
                    jK.this.jnv();
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "test tool loaded advertisements ......... TotalWaterfallCount:  ,rit_id:" + jK.this.cHk + " ,slot_id:" + strGb);
                } else if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                    String strGb2 = com.bytedance.sdk.component.pFY.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), "tt_single_source").gb("single_source", "");
                    if (!TextUtils.isEmpty(strGb2)) {
                        jK.this.Is();
                        jK jKVar3 = jK.this;
                        jKVar3.gq = com.bytedance.sdk.openadsdk.mediation.gq.Rct.gb.pFY(jKVar3.gq, strGb2);
                        jK.this.jnv();
                    }
                }
                jK.this.QLD();
                if (jK.this.Ofk.ixo() == 3 && TextUtils.equals(OR.gb(), "com.header.app.untext") && jK.this.Ofk.cHk()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "Forced opening the screen pocket ...");
                    jK.this.VsY();
                    return;
                }
                jK jKVar4 = jK.this;
                if (jKVar4.gq == null) {
                    if (jKVar4.Ofk.ixo() == 3 && !com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Lb() && jK.this.HMo != null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, "execute the opening of the screen pocket ...");
                        jK.this.VsY();
                        return;
                    }
                    if (jK.this.Dy == null || com.bytedance.sdk.openadsdk.mediation.LQ.pFY.gb.cHk().jK()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "settings config.......no settings config configuration information, AdUnitId = " + jK.this.Ofk.kf());
                        jK.this.ax(40045);
                        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(jK.this.Ofk, 1);
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "settings config ....... note, adUnitId =" + jK.this.Ofk.kf() + " configuration information is null !!");
                        jK.this.ax(40045);
                        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(jK.this.Ofk, 2);
                    }
                    jK jKVar5 = jK.this;
                    jKVar5.gb(jKVar5.cHk, jKVar5.xQf);
                    return;
                }
                jKVar4.ED = jKVar4.Ofk.eo();
                jK jKVar6 = jK.this;
                jKVar6.jK = jKVar6.gq.ZMn();
                jK.this.kf = new ArrayList(jK.this.gq.Wm());
                if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().cHk(jK.this.cHk) || (list = jK.this.kf) == null || list.size() == 0 || (map = jK.this.jK) == null || map.size() == 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jK.this.cHk) + "settings config.......Attention, AdUnitId = " + jK.this.Ofk.kf() + " There is no corresponding waterfall configuration information");
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(jK.this.Ofk, 3);
                    jK.this.ax(40045);
                    jK jKVar7 = jK.this;
                    jKVar7.gb(jKVar7.cHk, jKVar7.xQf);
                    return;
                }
                if (!Db.gb().Ofk(jK.this.cHk)) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "Advertising in request trigger frequency interception ...");
                    com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi cziLQ = Db.gb().LQ(jK.this.cHk);
                    Pair<String, String> pairCHk = Db.gb().cHk(jK.this.cHk);
                    if (cziLQ == null || pairCHk == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(40041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40041), (String) pairCHk.second, (String) pairCHk.first);
                    jK.this.ax(pfy.gb);
                    jK.this.pFY(pfy, (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                if (!Db.gb().ax(jK.this.cHk) && !jK.this.n_()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "Advertising request trigger time interval ...");
                    id idVarJK = Db.gb().jK(jK.this.cHk);
                    if (idVarJK != null) {
                        String strGb3 = com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40042);
                        StringBuilder sb = new StringBuilder();
                        sb.append(Db.gb().gb(jK.this.cHk));
                        com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar2 = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq(40042, strGb3, sb.toString(), idVarJK.Rct());
                        jK.this.ax(gqVar2.gb);
                        jK.this.pFY(gqVar2, (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                        return;
                    }
                    return;
                }
                pFY.gb(jK.this.kf);
                boolean z = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb().gb(jK.this.cHk) == null;
                if (!jK.this.n_() && !z && jK.this.td()) {
                    jK jKVar8 = jK.this;
                    jKVar8.VsY = true;
                    jKVar8.Bn();
                    return;
                }
                if (!jK.this.n_() && !z) {
                    jK.this.Ofk.Ofk(3);
                }
                com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb();
                jK jKVar9 = jK.this;
                pfyGb.gb(jKVar9.cHk, jKVar9.Ofk);
                jK.this.Xia();
                jK.this.ax(0);
                jK.this.gb(zHzY, stackTrace);
                jK jKVar10 = jK.this;
                jKVar10.eo.gb(jKVar10.kf);
                jK jKVar11 = jK.this;
                jKVar11.eo.gb(jKVar11.gq.kf());
                jK jKVar12 = jK.this;
                Handler handler = jKVar12.Czi;
                if (handler != null) {
                    handler.sendEmptyMessageDelayed(2, jKVar12.iwK);
                }
                jK.this.ChH();
                com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).pFY(1);
            }
        });
    }

    public boolean sNp() {
        List<Is> list;
        int i;
        if (!fw() || !ED() || (list = this.oD) == null || list.size() == 0 || (i = this.Cp) == 2) {
            return false;
        }
        if (i == 1) {
            return true;
        }
        int iPst = pst();
        this.Cp = 1;
        if (this.fw.size() + this.YM.size() + this.ZMn.size() >= iPst) {
            List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listRpe = rpe();
            if (listRpe.size() < iPst) {
                return Czi(0);
            }
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = listRpe.get(iPst - 1);
            if (!axVar.jnv() && Double.parseDouble(this.oD.get(0).cHk()) >= axVar.ixo()) {
                return Czi(0);
            }
            this.Cp = 3;
            return false;
        }
        return Czi(0);
    }

    public int cHk(int i) {
        List<Integer> list = this.kf;
        if (list == null) {
            return -1;
        }
        return list.indexOf(Integer.valueOf(i)) + 1;
    }

    private void pFY(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        this.Kj = true;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Ofk, gbVar, jKVar != null ? jKVar.UF() : null, Wm(), SystemClock.elapsedRealtime() - this.vA, !n_());
    }

    public void gq(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        String str;
        if (Wm.pFY(list)) {
            return;
        }
        if (this.eo.gb()) {
            pFY((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(10012, "load ad timeout !!!"));
        } else {
            pFY(list, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
        }
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = list.get(0);
        if (axVar.jnv()) {
            this.fw.addAll(list);
            Czi.gb(this.fw, (Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null);
            if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : list) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The advertisement was successfully loaded ................................................................................................................................................................................................................................... have P -layer advertisements_The number of ads cache pools in the current P layer:" + this.fw.size() + ", slotid:" + axVar2.lw() + ", advertising type:" + axVar2.BPf() + ",loadSort=" + axVar2.td() + ",showSort=" + axVar2.we() + ",CPM=" + axVar2.ixo());
                }
                return;
            }
            return;
        }
        if (axVar.UF()) {
            this.ZMn.addAll(list);
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : list) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Advertisement loaded successfully.......Returned ServerBidding layer advertisement_Current ServerBidding layer advertisement buffer pool quantity:" + this.ZMn.size() + ",slotId：" + axVar3.lw() + ",adType：" + axVar3.BPf() + ",loadSort=" + axVar3.td() + ",showSort=" + axVar3.we() + ",CPM=" + axVar3.ixo());
            }
            return;
        }
        if (!axVar.Dy() && !axVar.Lb()) {
            this.YM.addAll(list);
            Czi.gb(this.YM, (Comparator<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null);
            if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar4 : list) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Advertisement loaded successfully.......Returned ordinary layer advertisement_the current number of common advertisement cache pool:" + this.YM.size() + ",slotId: " + axVar4.lw() + ", Ad type: " + axVar4.BPf() + ",loadSort=" + axVar4.td() + ",showSort=" + axVar4.we() + ",CPM=" + axVar4.ixo());
                }
                return;
            }
            return;
        }
        this.ZMn.addAll(list);
        if (axVar.Dy()) {
            str = "Multi-level base price";
        } else {
            str = "clientBidding";
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar5 : list) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Ad loaded successfully.......returned " + str + " layer advertisement_current " + str + " number of layer advertisement buffer pools:" + this.ZMn.size() + ", slotId: " + axVar5.lw() + ", ad type: " + axVar5.BPf() + ",loadSort=" + axVar5.td() + ",showSort=" + axVar5.we() + ",CPM=" + axVar5.ixo());
        }
        this.eo.ax();
        jtD();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar = this.Ofk;
        if (axVar == null || this.gq == null) {
            return;
        }
        axVar.gq("network_ad_num_" + this.gq.Ofk());
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy = this.lK;
        if (pfy != null) {
            pfy.gb("network_ad_num_" + this.gq.Ofk());
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq cHk() {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
        if (axVar == null) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.mediation.Is.Db.gb(axVar, true);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void gb(int i, boolean z) {
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        if (i < this.kf.size()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...start to execute index: " + i + " Layer number: " + this.kf.get(i) + " config configuration. ..........");
        }
        if (this.td) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... have been called Destroy method, no longer continue to advertise requests");
            return;
        }
        if (i >= this.kf.size() || this.eo.gq(this.kf.get(i).intValue())) {
            if (this.eo.Czi()) {
                if (this.fw.size() <= 0 && this.YM.size() <= 0 && this.ZMn.size() <= 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... all advertisements have been loaded and no advertisement returns ...");
                    pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... All advertisements have been loaded and there are advertisements returning ..............invokeAdLoadedOnMSDKThread");
                if (pn()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "existing client bidding and satisfying the condition of triggering successful recovery, then successfully call back ...");
                    vA();
                    return;
                }
            }
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...the advertisement of this layer has been loaded, isFromFailCallback is true....");
                return;
            }
            if (i >= this.kf.size()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... index >= totalSize .........");
                return;
            }
            if (this.kf.get(i).intValue() == -100 && CJb()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... This layer of advertisements have been loaded, PRO and ClientBidding multi -order base advertisement is parallel, and the P layer has been executed and and the PRE has been executed. All requests fail, no need to request the next layer ... ");
                return;
            }
        }
        Integer num = this.kf.get(i);
        int iIntValue = num.intValue();
        if (!this.eo.gq(iIntValue)) {
            if (iIntValue < -100) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...Start executing P-layer advertisement....");
            } else if (iIntValue == -100) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation...Start executing clientBidding and multi -order base price layer advertisements ...");
            } else if (iIntValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...began to execute serverBidding layer advertisement...hasServerBidding: " + fw());
            } else {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...began to execute common layer advertisement....");
            }
            if (iIntValue == 0 && fw() && !this.eo.Ofk()) {
                this.eo.pFY(true);
                if (gq(iIntValue)) {
                    pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("wrong render type"), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                    return;
                } else {
                    gb(this.HzY, this.Ofk, this.jK.get(num), !n_());
                    gb(i + 1, false);
                    return;
                }
            }
            if (iIntValue < -100) {
                this.cP = iIntValue;
            } else {
                this.ChH = iIntValue;
            }
            this.eo.jK(iIntValue);
            this.eo.gb(iIntValue, true);
            if (!jK(iIntValue)) {
                gb(i + 1, false);
                return;
            }
            if (iIntValue == -100 || iIntValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "execute......ClientBidding,ServerBidding ,Simultaneous filing request............");
                gb(i + 1, false);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... INDEX:" + i + "layer:" + this.kf.get(i) + "has been loaded over , Start executing the next layer ... ");
        gb(i + 1, false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void pFY(final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        int i;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar;
        if (gbVar != null && (((i = gbVar.gb) == 20005 || i == 10013 || i == 10003) && this.WM.compareAndSet(false, true) && (jKVar = this.gq) != null && jKVar.Dy() && this.gq.xQf() != null && this.fw.size() < this.ED)) {
            Ah();
            return;
        }
        if (sNp()) {
            return;
        }
        if (gbVar == null) {
            gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005));
        }
        Lb();
        if (this.pFY.get() || this.gb.get()) {
            return;
        }
        this.pFY.set(true);
        pFY(gbVar);
        if (n_()) {
            gb(false);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Ad loading failed! to the external callback: invokeAdLoadFailCallbackOnMainUI...... error Code = " + gbVar.gb + " error Message = " + gbVar.pFY);
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.13
            @Override // java.lang.Runnable
            public void run() {
                jK.this.gb(gbVar);
            }
        });
    }

    private List<kf> Czi(List<kf> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<kf> it = list.iterator();
        while (it.hasNext()) {
            kf next = it.next();
            if (next.pst()) {
                it.remove();
                arrayList2.add(next);
            } else if (next.ixo() || next.oD() || next.OR()) {
                it.remove();
                kf kfVar = new kf();
                kfVar.jK(next.YM());
                kfVar.id(next.ZMn());
                kfVar.ax(next.pn());
                kfVar.ax(next.Czi());
                kfVar.gb(next.cHk());
                kfVar.LQ(next.ED());
                kfVar.Is(next.bwT());
                kfVar.Ofk(next.Rct());
                StringBuilder sb = new StringBuilder();
                sb.append(next.eo());
                kfVar.cHk(sb.toString());
                kfVar.pFY(next.Db());
                kfVar.Czi(next.Wm());
                kfVar.Ofk(next.lw());
                kfVar.gb(next.lK());
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVarAx = ax(kfVar);
                if (axVarAx != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(axVarAx.ixo());
                    kfVar.cHk(sb2.toString());
                }
                arrayList.add(kfVar);
            }
        }
        list.addAll(arrayList);
        Collections.sort(list, this.yF);
        Collections.sort(arrayList2, this.fOT);
        list.addAll(0, arrayList2);
        return list;
    }

    private static JSONObject ax(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (axVar.WM()) {
            jSONObject.put("price", 0.0d);
        } else {
            jSONObject.put("price", axVar.ixo());
        }
        jSONObject.put("adn_name", axVar.BPf());
        jSONObject.put("adn_slot_id", axVar.lw());
        jSONObject.put("is_def", axVar.WM() ? 1 : 0);
        return jSONObject;
    }

    public void ax(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk2;
        if (list == null || list.size() <= 0) {
            return;
        }
        String strLw = list.get(0).lw();
        if (list.get(0).Xia() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gq(this.cHk, strLw, LQ())) {
            ArrayList arrayList = new ArrayList();
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
                if (axVar != null) {
                    chk2 = chk;
                    arrayList.add(new com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK(axVar, chk2, 0L, this.Ofk));
                } else {
                    chk2 = chk;
                }
                chk = chk2;
            }
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = ((com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK) arrayList.get(0)).gb;
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising replica: successful advertising cache ------" + axVar2.BPf() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar2.cP(), axVar2.Is()) + ", adslotid:" + axVar2.lw() + ", number ad:" + arrayList.size());
                com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(strLw, arrayList);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public final void pFY(final List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || !jKVar.cHk()) {
            return;
        }
        if (this.td) {
            gbVar = new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41044, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41044));
            list = null;
        }
        if (n_()) {
            return;
        }
        if (!Wm.gb(list)) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Single ad loaded! to the external callback: invokeSingleAdLoadCallbackUI......");
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk, "fill") + "AdNetWorkName[" + axVar.BPf() + "] AdUnitId[" + axVar.lw() + "]  successful request (loadSort=" + axVar.td() + ",showSort=" + axVar.we() + ")");
            }
        }
        if (gbVar != null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Single ad failed to load! to the external callback: invokeSingleAdLoadCallbackUI...... errorCode:" + gbVar.gb + "  errorMsg:" + gbVar.pFY);
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.2
            @Override // java.lang.Runnable
            public void run() {
                jK.this.gb(list, gbVar);
            }
        });
    }

    public void ax(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        if (this.Ah == null) {
            this.Ah = cHk(list);
        }
        if (this.bwT.get() || this.Kj) {
            return;
        }
        this.wQM = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Ah, this.Ofk, this.gq, this.wQM - this.jtD, Wm(), !n_(), list != null ? list.size() : 0);
        this.bwT.set(true);
    }

    public HashMap<String, com.bytedance.sdk.openadsdk.mediation.ax.ax> jK(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list) {
        HashMap<String, com.bytedance.sdk.openadsdk.mediation.ax.ax> map = new HashMap<>();
        if (list != null && list.size() > 0) {
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
                if (axVar != null) {
                    map.put(axVar.lw(), axVar);
                }
            }
        }
        return map;
    }

    private com.bytedance.sdk.openadsdk.mediation.ax.ax ax(kf kfVar) {
        if (kfVar == null) {
            return null;
        }
        String strYM = kfVar.YM();
        String strAx = kfVar.lK() != null ? kfVar.lK().ax() : null;
        if (TextUtils.isEmpty(strYM)) {
            return null;
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : this.fw) {
            if (axVar != null && strYM.equals(axVar.lw())) {
                return axVar;
            }
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 : this.YM) {
            if (axVar2 != null && strYM.equals(axVar2.lw())) {
                return axVar2;
            }
        }
        for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3 : this.ZMn) {
            if (axVar3 != null) {
                if (axVar3.UF() && !TextUtils.isEmpty(strAx) && !TextUtils.isEmpty(axVar3.Ofk())) {
                    if (strYM.equals(axVar3.lw()) && strAx.equals(axVar3.Ofk())) {
                        return axVar3;
                    }
                } else if (strYM.equals(axVar3.lw())) {
                    return axVar3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0218  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf r14, int r15) {
        /*
            Method dump skipped, instruction units count: 659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf, int):boolean");
    }

    public void ax(String str) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gq gqVar = this.lm.get(str);
        if (gqVar != null) {
            this.Czi.removeMessages(6, gqVar);
        }
    }

    public void gq() {
        try {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
            if (axVar != null) {
                axVar.FR();
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY();
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Handler handler = jK.this.Czi;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list = jK.this.fw;
                    if (list != null) {
                        list.clear();
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2 = jK.this.YM;
                    if (list2 != null) {
                        list2.clear();
                    }
                    List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3 = jK.this.ZMn;
                    if (list3 != null) {
                        list3.clear();
                    }
                    if (jK.this.TXb != null) {
                        for (Map.Entry entry : jK.this.TXb.entrySet()) {
                            if (entry != null) {
                                com.bytedance.sdk.openadsdk.mediation.gb.jK jKVar = (com.bytedance.sdk.openadsdk.mediation.gb.jK) entry.getValue();
                                jKVar.gb((jK.gb) null);
                                jKVar.id();
                            }
                        }
                        jK.this.TXb.clear();
                    }
                    jK.this.eo.jK();
                } catch (Throwable unused2) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY();
                }
                jK jKVar2 = jK.this;
                jKVar2.jnv = null;
                jKVar2.Dy = null;
                jKVar2.jK = null;
                jKVar2.HzY = null;
                jKVar2.HMo = null;
                jKVar2.td = true;
                if (jK.this.QLD) {
                    jK.this.pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(41044, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41044)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                }
            }
        });
    }

    public void gq(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2 = this.Ofk;
        int iCHk = axVar.cHk(axVar2 != null ? axVar2.Xia() : null);
        axVar.cHk(3);
        axVar.Czi(iCHk);
    }

    private boolean gb(int i, int i2, kf kfVar, int i3, long j, com.bytedance.sdk.openadsdk.mediation.gq.gb.pFY pfy, com.bytedance.sdk.openadsdk.mediation.gb.jK jKVar) {
        PAGMAdapter pAGMAdapterPFY;
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().jK(kfVar.pn())) {
            pAGMAdapterPFY = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(kfVar.pn());
        } else {
            pAGMAdapterPFY = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().pFY(kfVar.pn());
        }
        PAGMAdapter pAGMAdapter = pAGMAdapterPFY;
        if (jKVar != null && pAGMAdapter != null) {
            int iCJb = com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().CJb();
            if (iCJb >= -1 && iCJb <= 1) {
                if (iCJb == 0 && !pAGMAdapter.supportNonPersonalizedAds()) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax axVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax(41045, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41045));
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, this.Ofk, com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(kfVar.YM()), !n_(), 2, i3, i, i2, axVar, -1L);
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, this.Ofk, kfVar, i3, i, i2, com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(kfVar.YM()), 0L, (String) null, (String) null, (String) null);
                    return false;
                }
                jKVar.Ofk = pAGMAdapter;
                if (this.HzY != null) {
                    jKVar.gb(this);
                    Rct rct = this.lw;
                    if (rct != null) {
                        kfVar.Ofk(rct.gb);
                    }
                    if (kfVar.ZMn() == 2 && kfVar.lK() != null) {
                        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, this.Ofk, jKVar.Ofk());
                    }
                    jKVar.gb(this.HzY, kfVar, gb(i, i2, kfVar, j), this.Ofk, this.lw, i3, this.lK, pAGMAdapter, this.gq, pfy);
                    com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(this.cHk, kfVar.YM(), kfVar, i3);
                    return true;
                }
                gb(kfVar, i, i2);
            } else {
                com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax axVar2 = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.ax(10004, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(10004));
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, this.Ofk, com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(kfVar.YM()), !n_(), 2, i3, i, i2, axVar2, -1L);
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar2, this.Ofk, kfVar, i3, i, i2, com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(kfVar.YM()), 0L, (String) null, (String) null, (String) null);
                return false;
            }
        } else {
            gb(kfVar, i, i2);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "creation TTAbsAdLoaderAdapter failure");
        }
        return false;
    }

    private Map<String, Object> gb(int i, int i2, kf kfVar, long j) {
        Map<String, Object> mapGb = Czi.gb(kfVar, this.Ofk, this.CJb, this.HMo, i, i2, !n_(), j);
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null && jKVar.xQf() == kfVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_bottom", kfVar.UF() ? 1 : 0);
                jSONObject.put("req_bidding_type", kfVar.ZMn());
                jSONObject.put("bid_floor", Math.max(this.gq.id(), kfVar.iwK()));
                List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listIxo = ixo();
                if (!listIxo.isEmpty()) {
                    jSONObject.put("max_bid_price", ax(listIxo.get(0)));
                    if (listIxo.size() > 1) {
                        jSONObject.put("sec_bid_price", ax(listIxo.get(1)));
                    } else {
                        List<Is> list = this.oD;
                        if (list != null && !list.isEmpty()) {
                            jSONObject.put("sec_bid_price", gb(this.oD.get(0)));
                        }
                    }
                } else {
                    List<Is> list2 = this.oD;
                    if (list2 != null && !list2.isEmpty()) {
                        jSONObject.put("max_bid_price", gb(this.oD.get(0)));
                        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> listOR = OR();
                        if (!listOR.isEmpty()) {
                            jSONObject.put("sec_bid_price", ax(listOR.get(0)));
                        }
                    }
                }
                mapGb.put(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, jSONObject.toString());
            } catch (Exception unused) {
            }
        }
        return mapGb;
    }

    private static JSONObject gb(Is is) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (is.Db()) {
            jSONObject.put("price", 0.0d);
        } else {
            jSONObject.put("price", is.cHk());
        }
        jSONObject.put("adn_name", is.Ofk());
        jSONObject.put("adn_slot_id", is.id());
        jSONObject.put("is_def", is.Db() ? 1 : 0);
        return jSONObject;
    }

    public void gb(kf kfVar, int i, int i2) {
        if (kfVar != null) {
            gb(kfVar);
            kfVar.Ofk(Wm());
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(kfVar, this.Ofk, i, i2);
        }
    }

    private boolean gb(String str, kf kfVar, int i) {
        String strXia;
        com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(this.cHk, str, kfVar, i);
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> listGb = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(str, this.Ofk);
        if (listGb == null || listGb.size() <= 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = listGb.get(0).gb;
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar2 = this.Ofk;
        int iCHk = axVar.cHk(axVar2 != null ? axVar2.Xia() : null);
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, this.Ofk, 3, iCHk);
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVar, this.Ofk, com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().gb(str), !n_(), 1, i, 3, iCHk, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) null, -1L);
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar : listGb) {
            jKVar.gb.cHk(3);
            jKVar.gb.Czi(iCHk);
            gb(jKVar.gb, str);
            arrayList.add(jKVar.gb);
        }
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2 = listGb.get(0);
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarAx = jKVar2.ax();
        if (axVarAx != null) {
            strXia = axVarAx.Xia();
        } else {
            strXia = "";
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(jKVar2.gb, 0, "adn cache hit", 0L, this.Ofk, i, arrayList.size(), 2, (String) null, -1L, strXia);
        gb(arrayList, listGb.get(0).pFY);
        return true;
    }

    public void gb(Message message) {
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        pFY.gb gbVarLQ;
        int i = message.what;
        if (i != 10) {
            switch (i) {
                case 1:
                    if (fw() && !eo()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out.... server Bidding has not returned an interface, try to execute the lower layer (not necessarily executed)....mTTCommonAdPoolList.size()=" + this.YM.size());
                        gb(cHk(this.ChH), false);
                    } else if (!MW()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out...the common advertising pool has no advertisements or the number is not up to the standard, try to execute the lower layer (not necessarily executed)....mTTCommonAdPoolList.size()=" + this.YM.size());
                        gb(cHk(this.ChH), false);
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer has timed out...the advertisement pool already has an advertisement and does not execute the lower layer...mTTCommonAdPoolList.size()=" + this.YM.size());
                        if (pn()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out...the advertisement pool already has an advertisement that does not execute the lower layer and meets the return conditions of client bidding...mTTCommonAdPoolList.size()=" + this.YM.size());
                            vA();
                        }
                    }
                    break;
                case 2:
                    cP();
                    break;
                case 3:
                    xQf();
                    break;
                case 4:
                    if (!oD()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Current layer timed out.... P layer advertising pool has no advertisements or the number is not up to the standard. Try to execute the lower layer (not necessarily executed)....mTTPAdPoolList.size()=" + this.fw.size());
                        gb(cHk(this.cP), false);
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out...the advertisement pool already has a P-type advertisement and does not execute the lower layer...mTTPAdPoolList.size()=" + this.fw.size());
                        vA();
                    }
                    break;
                case 5:
                    this.rpe.set(true);
                    if (fw() && eo()) {
                        if (MW()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The waiting time for SeverBidding advertisements to return and reach ClientBidding, the number of advertisements in the advertisement pool is sufficient...Return directly...");
                            vA();
                        }
                        if (!this.eo.gb() && this.eo.Czi()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "all ads have been loaded ...");
                            List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list4 = this.fw;
                            if ((list4 != null && list4.size() > 0) || (((list = this.YM) != null && list.size() > 0) || (((list2 = this.ZMn) != null && list2.size() > 0) || ((list3 = this.BPf) != null && list3.size() > 0)))) {
                                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding advertisement returns and reaches clientBidding, all the advertisements have returned results ... directly ...");
                                vA();
                            } else {
                                pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                            }
                            break;
                        }
                    }
                    break;
                case 6:
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "ADN_REQUEST_TIME_OUT");
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gq gqVar = (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gq) message.obj;
                    kf kfVarGb = gqVar.gb();
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk = new com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk();
                    if (kfVarGb != null) {
                        chk.gb(kfVarGb.jK()).ax(kfVarGb.ZMn()).gq(kfVarGb.ED()).jK(kfVarGb.bwT()).pFY(kfVarGb.pn()).gb(kfVarGb.kf()).ax(kfVarGb.YM());
                    }
                    chk.pFY(this.Ofk.ixo()).gb(true);
                    com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
                    if (jKVar != null && jKVar.jK() && (gbVarLQ = gqVar.pFY().LQ()) != null) {
                        this.MW.gb(gbVarLQ, 4);
                    }
                    gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(95102, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(95102)), chk);
                    break;
            }
            return;
        }
        this.Cp = 2;
        if (nU()) {
            vA();
        } else {
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20006, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20006)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(axVar);
        gb(arrayList, chk);
    }

    public void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        if (this.Czi == null || chk == null) {
            return;
        }
        ax(chk.Db());
        gb(chk.Db(), chk.Is(), chk.Rct(), com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(chk.pFY(), chk.gb()), 0, "Profit Load");
        ax(list, chk);
        if (chk.Ofk() == 0 && !Wm.pFY(list)) {
            String strLw = list.get(0).lw();
            if (pFY(strLw)) {
                this.BPf.addAll(list);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "returned ordinary advertisements were filtered by Server Bidding ... Slotid:" + strLw);
                return;
            }
        }
        if (!chk.ax()) {
            this.eo.gb(chk.Db());
        }
        if (n_()) {
            pFY(list, chk);
        }
        gq(list);
        ax(list);
        if (chk.ax()) {
            this.Cp = 2;
            vA();
            return;
        }
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        if (!Wm.pFY(list) && list.get(0).jnv() && oD()) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = list.get(0);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "P layer advertisement has successfully returned loadSort:" + axVar.td() + " ,showSort:" + axVar.td() + " mTTPAdPoolList.size:" + this.fw.size());
            vA();
            return;
        }
        if (((!fw() && !BPf()) || (fw() && eo())) && !Wm.pFY(list) && gb(list.get(0)) && MW()) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = list.get(0);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The ad with the highest priority in the current layer of common ad has successfully returned loadSort:" + axVar2.td() + " ,showSort:" + axVar2.we() + " mTTCommonAdPoolList.size:" + this.YM.size());
            if (pn()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Satisfies the return conditions of the advertisement...return directly...");
                vA();
                return;
            }
            return;
        }
        if (chk.ax() && MW()) {
            if (this.fw.size() >= pst()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding ads have ads in the P layer pool and return directly ...");
                vA();
                return;
            }
            Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = this.YM.iterator();
            while (it.hasNext()) {
                if (gb(it.next()) && pn()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding advertisement returns and meets clientBidding. There is an advertisement in the ordinary pool directly ...");
                    vA();
                    return;
                }
            }
        }
        if (this.eo.Czi() && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "all levels and all Waterfall have been completed and met the clientBidding waiting time directly ...");
            vA();
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        jK jKVar;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        if (this.Czi == null || chk == null) {
            return;
        }
        ax(chk.Db());
        pFY((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, gbVar);
        if (gbVar != null) {
            jKVar = this;
            jKVar.gb(chk.Db(), chk.Is(), chk.Rct(), com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(chk.pFY(), chk.gb()), gbVar.ax, gbVar.gq);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "Failed to load ad...........adnName:" + chk.Is() + " ,slotId:" + chk.Db() + ",slotType:" + chk.Ofk() + ",loadSort:" + chk.id() + ",showSort:" + chk.LQ() + ", adError:" + gbVar.toString());
        } else {
            jKVar = this;
        }
        if (chk.Ofk() == 0 && pFY(chk.Db())) {
            return;
        }
        if (!chk.ax()) {
            jKVar.eo.gb(chk.Db());
        }
        jKVar.eo.gb(chk.id(), chk.Db());
        if (chk.jK() || chk.gq()) {
            jKVar.eo.ax();
            jtD();
        }
        if (chk.ax()) {
            if (MW()) {
                if (jKVar.fw.size() >= pst()) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "severbidding ads have ads in the P layer pool directly ...");
                    vA();
                    return;
                }
                Iterator<com.bytedance.sdk.openadsdk.mediation.ax.ax> it = jKVar.YM.iterator();
                while (it.hasNext()) {
                    if (gb(it.next()) && pn()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "severbidding advertisement has a return result and meets clientBidding. There is an advertisement in the ordinary pool directly ...");
                        vA();
                        return;
                    }
                }
            }
            jKVar.Cp = 2;
            if (nU()) {
                vA();
                return;
            } else {
                pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20006, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20006)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                return;
            }
        }
        if (jKVar.gb.get() || jKVar.pFY.get()) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list4 = jKVar.fw;
        if ((list4 != null && list4.size() > 0) || (((list = jKVar.YM) != null && list.size() > 0) || (((list2 = jKVar.ZMn) != null && list2.size() > 0) || ((list3 = jKVar.BPf) != null && list3.size() > 0)))) {
            if (!jKVar.eo.gb() && jKVar.eo.Czi() && pn()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                vA();
                return;
            }
        } else if (!jKVar.eo.gb() && jKVar.eo.Czi() && (axVar = jKVar.Ofk) != null && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.gq.Rct.gb.gb(axVar.LQ()))) {
            pFY(gbVar, chk);
            return;
        }
        if (!gb(chk) && jKVar.eo.ax(chk.id()) == 0) {
            int iCHk = cHk(chk.id());
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "onAdFailed--》 load the next layer -nextIdx=" + iCHk);
            if (iCHk < jKVar.kf.size() && !jKVar.eo.gq(jKVar.kf.get(iCHk).intValue())) {
                if (chk.cHk()) {
                    Handler handler = jKVar.Czi;
                    if (handler != null) {
                        handler.removeMessages(4);
                    }
                } else {
                    Handler handler2 = jKVar.Czi;
                    if (handler2 != null) {
                        handler2.removeMessages(1);
                    }
                }
            }
            gb(iCHk, true);
        }
        if ((jKVar.eo.gb() || jKVar.eo.Czi()) && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(jKVar.cHk) + "all ads have failed to load ....");
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), chk);
        }
    }

    public void gb(kf kfVar) {
        if (kfVar == null || kfVar.ixo()) {
            return;
        }
        this.eo.gb(kfVar.YM());
        this.eo.gb(kfVar.ED(), kfVar.YM());
        if (kfVar.oD() || kfVar.OR()) {
            this.eo.ax();
            jtD();
        }
    }

    public boolean gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        if (chk == null) {
            return false;
        }
        return chk.gq() || chk.jK() || chk.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
    public void gb() {
        if (this.Czi == null || this.pFY.get() || this.ax.get() || !this.gb.get()) {
            return;
        }
        this.ax.set(true);
        UF();
    }

    public void gb(String str, AtomicBoolean atomicBoolean) {
        if (n_()) {
            return;
        }
        if (!com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().Ofk(str)) {
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk = new com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk();
            chk.gq(-1);
            chk.jK(-1);
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(44406, "Ad slot ID is invalid"), chk);
        }
        gb(Czi.gb(this.Ofk, -1, -1), -1);
        com.bytedance.sdk.openadsdk.mediation.gq.Is.ax.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()).pFY(1);
    }

    private void gb(final boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK.11
            @Override // java.lang.Runnable
            public void run() {
                jK jKVar = jK.this;
                pFY.ax axVar = jKVar.sF;
                if (axVar != null) {
                    axVar.gb(jKVar.cHk, z);
                }
            }
        });
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, String str) {
        kf kfVarJK = com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.gb().jK(this.cHk, str);
        if (axVar == null || kfVarJK == null) {
            return;
        }
        axVar.Rct(kfVarJK.ED());
        axVar.Is(kfVarJK.bwT());
        if (axVar.iwK()) {
            return;
        }
        axVar.id(kfVarJK.Db());
        axVar.LQ(kfVarJK.ZMn());
        axVar.gb(kfVarJK.eo());
        axVar.gq(kfVarJK.Dy());
    }
}
