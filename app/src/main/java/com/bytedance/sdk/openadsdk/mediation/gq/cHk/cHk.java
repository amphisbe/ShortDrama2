package com.bytedance.sdk.openadsdk.mediation.gq.cHk;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.Wm;
import com.bytedance.sdk.openadsdk.mediation.Is.ZMn;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.thinkup.core.common.oo0.on;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class cHk extends jK {
    protected boolean FR;
    protected Map<Integer, Integer> TXb;

    public boolean FR() {
        Integer num;
        for (int i = 0; i < this.kf.size(); i++) {
            if (this.kf.get(i).intValue() < -100 && (num = this.TXb.get(this.kf.get(i))) != null && (num.intValue() == 0 || num.intValue() == 1)) {
                return false;
            }
        }
        return true;
    }

    public int LQ(int i) {
        for (int i2 = 0; i2 < this.kf.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.kf.size()) {
                Integer num = this.kf.get(i3);
                int iIntValue = num.intValue();
                Integer num2 = this.TXb.get(num);
                if (iIntValue > 0 && num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public int Ofk(int i) {
        for (int i2 = 0; i2 < this.kf.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.kf.size()) {
                Integer num = this.kf.get(i3);
                num.intValue();
                Integer num2 = this.TXb.get(num);
                if (num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public int Rct(int i) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.kf.size(); i3++) {
            if (this.kf.get(i3).intValue() == i) {
                i2 = i3;
            }
        }
        return i2;
    }

    public void ax(int i, boolean z) {
        int iId = id(i);
        if (iId >= 0) {
            gb(iId, z);
            return;
        }
        if (!FR() || this.FR) {
            return;
        }
        this.FR = true;
        int iOfk = Ofk(i);
        if (iOfk > 0) {
            if (this.kf.get(iOfk).intValue() > 0) {
                for (int i2 = 0; i2 < HzY(); i2++) {
                    int i3 = iOfk + i2;
                    if (i3 < this.kf.size()) {
                        gb(i3, z);
                    }
                }
                return;
            }
            if (this.kf.get(iOfk).intValue() == 0) {
                gb(iOfk, z);
            } else {
                if (CJb()) {
                    return;
                }
                gb(iOfk, z);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK, com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void gb(int i, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || !jKVar.gq()) {
            super.gb(i, z);
        } else {
            pFY(i, z);
        }
    }

    public int id(int i) {
        for (int i2 = 0; i2 < this.kf.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.kf.size()) {
                Integer num = this.kf.get(i3);
                int iIntValue = num.intValue();
                Integer num2 = this.TXb.get(num);
                if (iIntValue < -100 && num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public void pFY(int i, boolean z) {
        if (this.gb.get() || this.pFY.get()) {
            return;
        }
        if (i < this.kf.size()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... Start executing index:" + i + "layer:" + this.kf.get(i) + " config configuration. ..........");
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
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "If there is client bidding and the conditions for triggering a successful callback are met, then a successful callback is given....");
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
        if (this.eo.gq(iIntValue)) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... INDEX:" + i + "layer:" + this.kf.get(i) + "has been loaded over , Start executing the next layer ........... " + iIntValue);
            gb(i, iIntValue, false);
            return;
        }
        if (iIntValue < -100) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...Start executing P-layer advertisement....");
        } else if (iIntValue == -100) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... Start executing clientBidding and multi -order base price layer advertisements ...");
        } else if (iIntValue == 0) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...began to execute serverBidding layer advertisement...hasServerBidding: " + fw());
        } else {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...began to execute common layer advertisement....");
        }
        if (iIntValue == 0 && fw() && !this.eo.Ofk()) {
            this.eo.pFY(true);
            if (gq(iIntValue)) {
                this.TXb.put(num, 3);
                pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb("wrong render type"), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                return;
            }
            gb(this.HzY, this.Ofk, this.jK.get(num), !n_());
            for (int i2 = 0; i2 < HzY(); i2++) {
                int i3 = i + i2 + 1;
                if (i3 < this.kf.size()) {
                    gb(i3, false);
                }
            }
            return;
        }
        if (iIntValue < -100) {
            this.cP = iIntValue;
        } else {
            this.ChH = iIntValue;
        }
        this.eo.jK(iIntValue);
        this.eo.gb(iIntValue, true);
        Integer num2 = this.TXb.get(num);
        if (num2 != null && num2.intValue() == 0) {
            this.TXb.put(num, 1);
        }
        if (!jK(iIntValue)) {
            this.TXb.put(num, 3);
            gb(i, iIntValue, false);
            return;
        }
        if (iIntValue == -100) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Layer operation...ClientBidding, multi-level, ServerBidding advertisements initiate requests at the same time...");
            gb(i + 1, false);
        }
        if (iIntValue == 0) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "layer operation ... Serverbidding, ordinary advertisements initiate requests at the same time ...");
            for (int i4 = 0; i4 < HzY(); i4++) {
                int i5 = i + i4 + 1;
                if (i5 < this.kf.size()) {
                    gb(i5, false);
                }
            }
        }
    }

    public void wQM() {
        for (int i = 0; i < this.kf.size(); i++) {
            this.TXb.put(this.kf.get(i), 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void ChH() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || !jKVar.gq()) {
            super.ChH();
        } else {
            wQM();
            TXb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void Db() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || !jKVar.gq()) {
            super.Db();
            return;
        }
        this.FR = false;
        TXb();
        kf();
    }

    public boolean Is(int i) {
        List<kf> list;
        Handler handler;
        Handler handler2;
        Map<Integer, List<kf>> map = this.jK;
        if (map == null || (list = map.get(Integer.valueOf(i))) == null || list.size() == 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "loadAdByLoadSort start... Execute the current loading level: loadSort:" + i + "  waterFallConfig.size:" + list.size());
        boolean z = list.get(0) != null && list.get(0).ZMn() == 100;
        boolean z2 = list.get(0) != null && (list.get(0).ZMn() == 1 || list.get(0).ZMn() == 3);
        boolean z3 = list.get(0) != null && list.get(0).ZMn() == 2;
        boolean z4 = list.get(0) != null && list.get(0).ZMn() == 0;
        if (z2) {
            this.eo.pFY(list.size());
        }
        this.eo.gb(i, list.size());
        Message messageObtain = Message.obtain();
        if (z) {
            messageObtain.what = 4;
            messageObtain.obj = ZMn.gb(i);
        } else if (z2) {
            messageObtain.what = 5;
        } else if (z4) {
            messageObtain.what = 1;
            messageObtain.arg1 = on.n;
            messageObtain.obj = ZMn.gb(i);
        }
        long j = z2 ? this.Lb : this.Xia;
        if (!z3 && (handler2 = this.Czi) != null) {
            if (messageObtain.what == 4) {
                handler2.removeMessages(4, ZMn.gb(i));
            } else if (messageObtain.arg1 == 10003) {
                handler2.removeMessages(1, ZMn.gb(i));
            } else {
                handler2.removeMessages(1);
            }
            this.Czi.sendMessageDelayed(messageObtain, j);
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
            } catch (Exception unused) {
            }
        }
        return z5;
    }

    public void TXb() {
        if (Wm.pFY(this.kf)) {
            return;
        }
        int iIntValue = this.kf.get(0).intValue();
        if (iIntValue < -100) {
            for (int i = 0; i < HzY(); i++) {
                if (i < this.kf.size() && this.kf.get(i).intValue() < -100) {
                    gb(i, false);
                }
            }
            return;
        }
        if (iIntValue == -100 || iIntValue == 0) {
            gb(0, false);
            return;
        }
        for (int i2 = 0; i2 < HzY(); i2++) {
            if (i2 < this.kf.size()) {
                gb(i2, false);
            }
        }
    }

    public void gq(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        int i;
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar;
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
                this.TXb.put(Integer.valueOf(list.get(0).we()), 3);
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
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "P layer advertisement has successfully returned to loadsort:" + list.get(0).td() + ", showsort:" + list.get(0).td());
            this.TXb.put(Integer.valueOf(list.get(0).we()), 2);
            vA();
            return;
        }
        if (((!fw() && !BPf()) || (fw() && eo() && ((i = this.Cp) == 2 || i == 3))) && !Wm.pFY(list) && MW() && (((jKVar = this.gq) != null && jKVar.jK() && this.MW.gb()) || (!this.MW.ax() && list.get(0).HzY()))) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Normal layer advertisement has successfully returned loadSort:" + list.get(0).td() + " ,showSort:" + list.get(0).we());
            if (pn()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Satisfies the return conditions of the advertisement...return directly...");
                vA();
                return;
            }
            return;
        }
        if (chk.ax() && !this.MW.ax() && MW() && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding ads return the result and meet the clientBidding waiting time, there is an advertisement in the advertisement pool directly ...");
            vA();
            return;
        }
        if (this.eo.Czi() && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "all levels and all Waterfall have been completed directly ...");
            vA();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public boolean jK(int i) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        return (jKVar == null || !jKVar.gq()) ? super.jK(i) : Is(i);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.ax
    public void kf() {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar == null || !jKVar.gq()) {
            super.kf();
        } else {
            ax();
        }
    }

    public cHk(Context context, String str) {
        super(context, str);
        this.TXb = new HashMap();
        this.FR = false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void Ah() {
        super.Ah();
        if (this.kf.size() > this.TXb.size()) {
            for (Integer num : this.kf) {
                if (!this.TXb.containsKey(num)) {
                    this.TXb.put(num, 0);
                }
            }
        }
    }

    public void gb(int i, int i2, boolean z) {
        int iLQ;
        if (i2 < -100) {
            ax(i, z);
            return;
        }
        if (i2 == -100) {
            gb(i + 1, z);
            return;
        }
        if (i2 == 0) {
            for (int i3 = 0; i3 < HzY(); i3++) {
                int i4 = i + i3 + 1;
                if (i4 < this.kf.size()) {
                    gb(i4, z);
                }
            }
            return;
        }
        if (this.MW.pFY() || (iLQ = LQ(i)) < 0) {
            return;
        }
        gb(iLQ, z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(Message message) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null && jKVar.gq()) {
            pFY(message);
        } else {
            super.gb(message);
        }
    }

    public void ax(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        cHk chk2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar;
        int iLQ;
        int i;
        if (this.Czi == null || chk == null) {
            return;
        }
        ax(chk.Db());
        pFY((List<com.bytedance.sdk.openadsdk.mediation.ax.ax>) null, gbVar);
        if (gbVar != null) {
            chk2 = this;
            chk2.gb(chk.Db(), chk.Is(), chk.Rct(), com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(chk.pFY(), chk.gb()), gbVar.ax, gbVar.gq);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "ad load fail...........adnName:" + chk.Is() + " ,slotId:" + chk.Db() + ",slotType:" + chk.Ofk() + ",loadSort:" + chk.id() + ",showSort:" + chk.LQ() + " ，adError:" + gbVar.toString());
        } else {
            chk2 = this;
        }
        if (chk.Ofk() == 0 && pFY(chk.Db())) {
            return;
        }
        if (!chk.ax()) {
            chk2.eo.gb(chk.Db());
        }
        chk2.eo.gb(chk.id(), chk.Db());
        if (chk.jK() || chk.gq()) {
            chk2.eo.ax();
            jtD();
        }
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = chk2.gq;
        if (jKVar != null && jKVar.jK() && pn() && chk2.MW.gb() && (!fw() || (fw() && eo() && ((i = chk2.Cp) == 2 || i == 3)))) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "price mode ... waterfall best price");
            vA();
            return;
        }
        if (chk.ax()) {
            if (!chk2.MW.ax() && MW() && pn()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "severbidding ads have a return result and meet the advertisement pool in the advertisement pool when the clientBidding wait time ...");
                vA();
                return;
            }
            chk2.Cp = 2;
            if (nU()) {
                vA();
                return;
            } else {
                pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20006, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20006)), (com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk) null);
                return;
            }
        }
        if (chk2.gb.get() || chk2.pFY.get()) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list4 = chk2.fw;
        if ((list4 != null && list4.size() > 0) || (((list = chk2.YM) != null && list.size() > 0) || (((list2 = chk2.ZMn) != null && list2.size() > 0) || ((list3 = chk2.BPf) != null && list3.size() > 0)))) {
            if (!chk2.eo.gb() && chk2.eo.Czi() && pn()) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "all levels and all Waterfall have been completed directly ...");
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                vA();
                return;
            }
        } else if (!chk2.eo.gb() && chk2.eo.Czi() && (axVar = chk2.Ofk) != null && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.gq.Rct.gb.gb(axVar.LQ()))) {
            pFY(gbVar, chk);
            return;
        }
        Integer num = chk2.TXb.get(Integer.valueOf(chk.LQ()));
        if (chk.LQ() < -100) {
            if (num != null && num.intValue() != 4) {
                Handler handler = chk2.Czi;
                if (handler != null) {
                    handler.removeMessages(4, ZMn.gb(chk.LQ()));
                }
                chk2.TXb.put(Integer.valueOf(chk.LQ()), 3);
                int iRct = Rct(chk.LQ());
                if (iRct >= 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "The current level is: " + chk.LQ() + "The P layer request failed -----onAdFailed--》 Load the next layer -nextIdx= " + iRct);
                    ax(iRct, true);
                }
            }
        } else if (chk.Czi() && num != null && num.intValue() != 4) {
            Handler handler2 = chk2.Czi;
            if (handler2 != null) {
                handler2.removeMessages(1, ZMn.gb(chk.LQ()));
            }
            if (!chk2.MW.pFY()) {
                chk2.TXb.put(Integer.valueOf(chk.LQ()), 3);
                int iRct2 = Rct(chk.LQ());
                if (iRct2 >= 0 && (iLQ = LQ(iRct2)) >= 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "The current level is: " + chk.LQ() + "The normal layer request failed -----onAdFailed--》 Load the next layer -nextIdx= " + iLQ);
                    gb(iLQ, true);
                }
            }
        }
        if ((chk2.eo.gb() || chk2.eo.Czi()) && pn()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(chk2.cHk) + "all ads have failed to load ....");
            pFY(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)), chk);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK, com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
    public void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null && jKVar.gq()) {
            gq(list, chk);
        } else {
            super.gb(list, chk);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK, com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk chk) {
        com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
        if (jKVar != null && jKVar.gq()) {
            ax(gbVar, chk);
        } else {
            super.gb(gbVar, chk);
        }
    }

    public void pFY(Message message) {
        int iRct;
        int iLQ;
        int iRct2;
        int iLQ2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list2;
        List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list3;
        int i = message.what;
        if (i != 10) {
            switch (i) {
                case 1:
                    if (message.arg1 == 10003) {
                        Integer num = (Integer) message.obj;
                        int iIntValue = num.intValue();
                        this.TXb.put(num, 4);
                        if (fw() && !eo()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timeout .... Server Bidding's request has not returned, and continue to execute the next layer of ordinary layer (not necessarily executed) .... mttcommonadpoolist.size () =" + this.YM.size());
                            if (!this.MW.pFY() && (iRct2 = Rct(iIntValue)) >= 0 && (iLQ2 = LQ(iRct2)) >= 0) {
                                gb(iLQ2, false);
                                break;
                            }
                        } else if (!MW()) {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timeout .... The ordinary advertising pool has no advertisement to try to execute the lower level (not necessarily executed) .... mttcommonadpoolist.size () =" + this.YM.size());
                            if (!this.MW.pFY() && (iRct = Rct(iIntValue)) >= 0 && (iLQ = LQ(iRct)) >= 0) {
                                gb(iLQ, false);
                                break;
                            }
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timeout .... The advertising pool already has an advertisement that does not execute the lower level .... mttcommonadpoolist.size () =" + this.YM.size());
                            if (pn()) {
                                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
                                if (jKVar != null && jKVar.jK() && this.YM.size() >= pst()) {
                                    if (this.MW.gb()) {
                                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "price mode, best price REQUEST_TIME_OUT_LEVEL  ...Give a successful callback...");
                                        vA();
                                    }
                                } else {
                                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timeout .... Advertising pools have not executed the lower level and meet the return conditions of client bidding .... mttComMonpoolist.size () =" + this.YM.size());
                                    vA();
                                }
                            }
                            break;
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
                    Integer num2 = (Integer) message.obj;
                    int iIntValue2 = num2.intValue();
                    Integer num3 = this.TXb.get(num2);
                    if (num3 != null && num3.intValue() == 1) {
                        this.TXb.put(num2, 4);
                    }
                    if (!oD()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out...the P-layer advertising pool has no advertisements or the number is not up to the standard, try to execute the lower layer (not necessarily executed)....mTTPAdPoolList.size()=" + this.fw.size());
                        int iRct3 = Rct(iIntValue2);
                        if (iRct3 >= 0) {
                            ax(iRct3, false);
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.ax(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "The current layer timed out...the advertisement pool already has a P-type advertisement and does not execute the lower layer...mTTPAdPoolList.size()=" + this.fw.size());
                        vA();
                    }
                    break;
                case 5:
                    this.rpe.set(true);
                    if (fw() && eo()) {
                        if (MW()) {
                            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar2 = this.gq;
                            if (jKVar2 != null && jKVar2.jK() && this.YM.size() >= pst()) {
                                if (this.MW.gb()) {
                                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "REQUEST_TIME_OUT_LEVEL_CLENT price mode, best price ...Give a successful callback...");
                                    vA();
                                }
                            } else {
                                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "severbidding advertisement successfully returned and reached clientBidding, the number of advertisements in the advertising pool is satisfied ... directly ...");
                                vA();
                            }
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
                    super.gb(message);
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

    private void ax() {
        if (MW()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "Throw a successful callback_The number of advertisements in the advertisement pool is satisfied and directly returns...");
            if (pn()) {
                com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar = this.gq;
                if (jKVar != null && jKVar.jK() && this.YM.size() >= pst()) {
                    if (this.MW.gb()) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "price mode, best price ...Give a successful callback...");
                        vA();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(this.cHk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                vA();
            }
        }
    }
}
