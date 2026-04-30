package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.pn.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.id;
import com.bytedance.sdk.openadsdk.utils.pn;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id extends ax {
    private com.bytedance.sdk.openadsdk.component.reward.top.ax Czi;
    private int Db;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk Is;
    private com.bytedance.sdk.openadsdk.core.jK.ax LQ;
    private Is Ofk;
    private pFY.AbstractC0240pFY Rct;
    private int YM;
    private final List<Ofk> cHk;
    private com.bytedance.sdk.openadsdk.core.jK.ax id;
    public pn jK;
    private Ofk kf;
    private jK pn;

    private void ax(Ofk ofk) {
        Is is = this.Ofk;
        if (is != null) {
            Lb.Czi(is);
            this.Ofk = null;
        }
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar = this.Czi;
        if (axVar != null) {
            Lb.Czi(axVar);
            Lb.Czi(this.Czi.getITopLayout());
            this.Czi = null;
        }
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY != null) {
            abstractC0240pFY.ax();
        }
        if (ofk instanceof Czi) {
            ((Czi) ofk).we();
        }
        pn pnVar = this.jK;
        if (pnVar != null) {
            pnVar.ax();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df A[PHI: r11
  0x00df: PHI (r11v1 int) = (r11v0 int), (r11v2 int), (r11v0 int), (r11v0 int) binds: [B:18:0x0078, B:32:0x00c9, B:22:0x0088, B:23:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int pFY(int r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.id.pFY(int, boolean):int");
    }

    private void eo() {
        this.jK = com.bytedance.sdk.openadsdk.utils.id.gb(this.gb, new id.gb() { // from class: com.bytedance.sdk.openadsdk.activity.id.1
            @Override // com.bytedance.sdk.openadsdk.utils.id.gb
            public View gb() {
                if (id.this.Czi != null) {
                    return id.this.Czi.getCloseButton();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.id.gb
            public void pFY() {
                if (id.this.Czi != null) {
                    id.this.Czi.setSkipInvisiable();
                }
            }
        });
    }

    public int BPf() {
        Ofk ofk = this.kf;
        if (ofk != null) {
            return ofk.Is;
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public com.bytedance.sdk.openadsdk.component.reward.top.ax Db() {
        return this.Czi;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public int Is() {
        return this.YM;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public Ofk Rct() {
        return this.kf;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public List<bwT> YM() {
        return this.pFY.Sks();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb() {
        super.gb();
        CJb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public int id() {
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY != null) {
            return abstractC0240pFY.gb();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public boolean jK() {
        if (this.cHk.isEmpty()) {
            return false;
        }
        List<Ofk> list = this.cHk;
        Ofk ofk = list.get(list.size() - 1);
        return (ofk instanceof jK) && ((jK) ofk).gb;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public jK kf() {
        jK jKVar = this.pn;
        if (jKVar != null) {
            return jKVar;
        }
        Ofk ofk = this.kf;
        int i = ofk != null ? ofk.Is : -1;
        int size = this.cHk.size() - 1;
        while (true) {
            if (size <= i) {
                break;
            }
            Ofk ofk2 = this.cHk.get(size);
            if (ofk2 instanceof jK) {
                jK jKVar2 = (jK) ofk2;
                if (jKVar2.gb) {
                    this.pn = jKVar2;
                    break;
                }
            }
            size--;
        }
        return this.pn;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public Ofk pn() {
        Ofk ofk = this.kf;
        if (ofk == null) {
            return null;
        }
        int i = ofk.Is;
        while (true) {
            i++;
            if (i >= this.cHk.size()) {
                return null;
            }
            Ofk ofk2 = this.cHk.get(i);
            if (ofk2 instanceof gb) {
                return ofk2;
            }
            if ((ofk2 instanceof jK) && ixo.ax(ofk2.id) && ofk2.ZMn) {
                return ofk2;
            }
        }
    }

    public id(Activity activity, bwT bwt, pFY pfy) {
        super(activity, bwt, pfy);
        this.cHk = new ArrayList();
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(activity);
        this.id = axVar;
        if (Build.VERSION.SDK_INT >= 35) {
            axVar.setFitsSystemWindows(true);
        }
        activity.setContentView(this.id);
    }

    private void CJb() {
        boolean zDb = Db.Bt().Db(String.valueOf(this.pFY.ItR()));
        int iPFY = 0;
        if (this.gq.ax()) {
            iPFY = pFY(0, zDb);
        }
        if (this.cHk.isEmpty() && !ixo.ax(this.pFY)) {
            int i = iPFY + 1;
            this.cHk.add(gb(this.gq, this.pFY, iPFY, i, true));
            iPFY = i;
        }
        gb(iPFY, zDb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void Czi() {
        super.Czi();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void LQ() {
        super.LQ();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.eo();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void Ofk() {
        super.Ofk();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.gq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gq() {
        super.gq();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.HzY();
        }
        int iBPf = BPf();
        for (Ofk ofk2 : this.cHk) {
            if (ofk2.Is >= iBPf) {
                ofk2.CJb();
            }
        }
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY != null) {
            abstractC0240pFY.ax();
        }
        pn pnVar = this.jK;
        if (pnVar != null) {
            pnVar.ax();
        }
        Ofk ofk3 = this.kf;
        if (ofk3 != null && !ofk3.bwT() && !this.pFY.Hb()) {
            com.bytedance.sdk.openadsdk.core.pn.pFY().post(new pFY.ax(this.pFY));
        }
        this.kf = null;
    }

    private static Ofk gb(pFY pfy, bwT bwt, int i, int i2, boolean z) {
        boolean zBQT = bwt.BQT();
        AdSlot adSlotMIe = bwt.MIe();
        if (adSlotMIe != null) {
            zBQT = adSlotMIe.getDurationSlotType() == 7;
        }
        if (zBQT) {
            return new Czi(pfy, bwt, i, i2, z);
        }
        return new cHk(pfy, bwt, i, i2, z);
    }

    private void gb(int i, boolean z) {
        if (kf() == null && this.gq.ax()) {
            eo();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Bundle bundle) {
        super.gb(bundle);
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this.gb);
        this.LQ = axVar;
        this.id.addView(axVar, new FrameLayout.LayoutParams(-1, -1));
        this.Ofk = new Is(this.gb);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Lb.pFY(this.gb, 2.0f));
        layoutParams.gravity = 80;
        this.id.addView(this.Ofk, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(this.gb);
        this.Is = ofk;
        ofk.setTextColor(-1);
        this.Is.setTextSize(15.0f);
        this.Is.setShadowLayer(1.0f, 0.0f, 1.0f, ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = Lb.pFY(this.gb, 60.0f);
        layoutParams2.rightMargin = Lb.pFY(this.gb, 16.0f);
        layoutParams2.gravity = 8388661;
        this.id.addView(this.Is, layoutParams2);
        com.bytedance.sdk.openadsdk.component.reward.top.ax axVar2 = new com.bytedance.sdk.openadsdk.component.reward.top.ax(this.gb);
        this.Czi = axVar2;
        this.id.addView(axVar2, new FrameLayout.LayoutParams(-1, -2));
        this.Czi.gb(this.pFY);
        this.Czi.setShowDislike(true);
        gb(null, null, new pFY.jK(1, null));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void ax() {
        super.ax();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.Db();
        }
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY != null) {
            abstractC0240pFY.gb(-1);
        }
        pn pnVar = this.jK;
        if (pnVar != null) {
            pnVar.pFY();
        }
    }

    private void pFY(Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
        bwT bwt;
        bwT bwt2;
        if (this.Rct == null) {
            if (ofk2 instanceof cHk) {
                this.Rct = new pFY.gb(this.gq, this.pFY, this.Czi);
            } else {
                this.Rct = new pFY.gq(this.gq, this.pFY, this.Czi);
            }
        }
        this.Rct.pFY();
        int iAx = 0;
        for (int i = ofk2.Is; i < this.cHk.size(); i++) {
            Ofk ofk3 = this.cHk.get(i);
            boolean z = ofk3.ZMn;
            if (ofk3.Xia() && !z) {
                break;
            }
            if (ofk3 instanceof gb) {
                com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = ofk3.id.hZZ();
                iAx = pfyHZZ != null ? (int) (((double) iAx) + pfyHZZ.cHk()) : (int) (((long) iAx) + 10);
            } else if (ofk3 instanceof jK) {
                if (z) {
                    iAx += ixo.bwT(ofk3.id) + ixo.rpe(ofk3.id);
                } else if (this.gq.pFY() && (bwt2 = ofk3.id) != null && !bwt2.rgv()) {
                    iAx += ofk3.id.tG().ax();
                }
            }
        }
        boolean z2 = ofk2 instanceof jK;
        if (z2 && !((jK) ofk2).gb && !ofk2.ZMn && (bwt = ofk2.id) != null && bwt.rgv()) {
            this.Rct.gq();
        } else {
            this.Rct.gb(iAx, ofk2.id);
            if (z2) {
                if (ofk2.Xia() && !ofk2.ZMn) {
                    ax(ofk);
                } else if (!ofk2.ZMn) {
                    this.Rct.ax(ofk2.id.tG().ax());
                } else {
                    this.Rct.gb(ofk2.id, ofk2.fw);
                }
            }
        }
        pn pnVar = this.jK;
        if (pnVar != null && ofk == null) {
            pnVar.gb(iAx * 1000);
        }
        if (ofk2 instanceof gb) {
            this.YM++;
            gb(0.0f);
            pFY(ofk2);
        } else if (z2) {
            if (ofk2.ZMn) {
                this.Is.setVisibility(8);
                int i2 = ofk2.Rct;
                int i3 = this.YM;
                if (i2 >= i3) {
                    this.YM = i3 + 1;
                    return;
                }
                return;
            }
            if (!((jK) ofk2).gb) {
                pFY(ofk2);
            } else {
                this.Is.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Ofk ofk, Ofk ofk2, pFY.jK jKVar) {
        Ofk ofk3 = this.kf;
        if ((ofk3 == null || ofk3 == ofk) && !com.bytedance.sdk.component.utils.pFY.gb(this.gb)) {
            BPf();
            if (ofk2 == null) {
                Ofk ofk4 = this.kf;
                int i = ofk4 != null ? ofk4.Is + 1 : 0;
                if (i < this.cHk.size()) {
                    ofk2 = this.cHk.get(i);
                }
                if (ofk2 == null) {
                    this.gq.gq();
                    return;
                }
            }
            Ofk ofk5 = this.kf;
            if (ofk5 != null) {
                if (ofk5 == ofk2) {
                    return;
                }
                ofk5.Db();
                this.kf.gq();
                com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb = this.kf.gb();
                if (idVarGb != null) {
                    this.LQ.removeView(idVarGb);
                }
                this.kf.CJb();
                this.kf.Db = false;
                if (this.gq.pFY()) {
                    Ofk ofk6 = this.kf;
                    if (ofk6 instanceof gb) {
                        int i2 = ofk6.Is + 1;
                        Ofk ofk7 = i2 < this.cHk.size() ? this.cHk.get(i2) : null;
                        if ((ofk7 instanceof jK) && ofk7 != ofk2) {
                            com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb2 = ofk7.gb();
                            if (idVarGb2 != null && idVarGb2.getParent() != null && (idVarGb2.getParent() instanceof ViewGroup)) {
                                ((ViewGroup) idVarGb2.getParent()).removeView(idVarGb2);
                            }
                            ofk7.CJb();
                        }
                    }
                }
            }
            ofk2.Db = true;
            Ofk ofk8 = this.kf;
            this.kf = ofk2;
            pFY(ofk8, ofk2, jKVar);
            ofk2.pFY(this.gb, jKVar);
            com.bytedance.sdk.openadsdk.component.reward.view.id idVarGb3 = ofk2.gb();
            if (idVarGb3 != null) {
                ViewParent parent = idVarGb3.getParent();
                if (parent != null) {
                    if (parent == this.LQ) {
                        idVarGb3.setVisibility(0);
                    } else if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(idVarGb3);
                    }
                }
                if (idVarGb3.getParent() == null) {
                    this.LQ.addView(idVarGb3, new ViewGroup.LayoutParams(-1, -1));
                }
            }
            for (int i3 = ofk8 != null ? ofk8.Is : 0; i3 < this.cHk.size(); i3++) {
                this.cHk.get(i3).gb(ofk8, this.kf, jKVar);
            }
            this.gq.pFY(this.kf);
        }
    }

    private void pFY(Ofk ofk) {
        try {
            this.Is.setText(this.gb.getString(com.bytedance.sdk.component.utils.bwT.pFY(ZMn.gb(), "tt_multiple_ad_indicator"), Integer.valueOf(ofk.Rct + 1), Integer.valueOf(this.Db)));
            this.Is.setVisibility(0);
        } catch (Throwable th) {
            CJb.gb("SeqSwitchLayoutManager", "updateCurrentAdIndex: ", th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void pFY() {
        super.pFY();
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.ax();
        }
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY != null) {
            abstractC0240pFY.pFY(-1);
        }
        pn pnVar = this.jK;
        if (pnVar != null) {
            pnVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void pFY(Ofk ofk, int i) {
        pFY.AbstractC0240pFY abstractC0240pFY = this.Rct;
        if (abstractC0240pFY == null) {
            return;
        }
        if (i == 2) {
            abstractC0240pFY.gb(i);
            pn pnVar = this.jK;
            if (pnVar != null) {
                pnVar.pFY();
                return;
            }
            return;
        }
        if (i == 1) {
            abstractC0240pFY.pFY(i);
            pn pnVar2 = this.jK;
            if (pnVar2 != null) {
                pnVar2.gb();
                return;
            }
            return;
        }
        if (i == 3 || i == 4) {
            try {
                this.kf.lK().bwT.pst();
            } catch (Throwable th) {
                CJb.ax("SeqSwitchLayoutManager", th);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(int i, int i2) {
        super.gb(i, i2);
        if (i >= 0) {
            if (TextUtils.isEmpty(this.ax)) {
                this.Is.setText(this.gb.getString(com.bytedance.sdk.component.utils.bwT.pFY(ZMn.gb(), "tt_multiple_playable_wait_tips"), Integer.valueOf(i)));
            } else {
                this.Is.setText(String.format(this.ax, Integer.valueOf(i)));
            }
            this.Is.setVisibility(0);
            return;
        }
        this.Is.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(float f) {
        Is is = this.Ofk;
        if (is == null) {
            return;
        }
        is.setProgress(f);
        if (f == 0.0f && this.Ofk.getVisibility() == 0) {
            this.Ofk.setVisibility(4);
        } else {
            if (f <= 0.0f || this.Ofk.getVisibility() == 0) {
                return;
            }
            this.Ofk.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Ofk ofk, pFY.jK jKVar) {
        Ofk ofk2 = this.kf;
        if (ofk2 == null || ofk2 == ofk) {
            if (ofk2 != null && (ofk2 instanceof gb)) {
                final long jDb = (ofk2.lK() == null || this.kf.lK().bwT == null) ? 0L : this.kf.lK().bwT.Db();
                final int i = this.kf.Rct + 1;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ofk ofk3 = this.kf;
                com.bytedance.sdk.openadsdk.gq.ax.gb(jCurrentTimeMillis, ofk3.id, ofk3.b_(), "dislike_skip", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.id.2
                    @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                    public JSONObject gb() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("duration", jDb);
                            JSONObject jSONObject2 = new JSONObject();
                            com.bytedance.sdk.openadsdk.gq.ax.gb(i, jSONObject2);
                            jSONObject.put("ad_extra_data", jSONObject2.toString());
                            return jSONObject;
                        } catch (Throwable th) {
                            th.getMessage();
                            return jSONObject;
                        }
                    }
                });
            }
            Ofk ofkPn = pn();
            if (ofkPn == null) {
                ofkPn = kf();
            }
            gb(this.kf, ofkPn, jKVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Ofk ofk, boolean z, boolean z2, boolean z3, int i) {
        jK jKVarKf;
        Ofk ofk2 = this.kf;
        if ((ofk2 == null || ofk2 == ofk) && (jKVarKf = kf()) != null) {
            pFY.jK jKVar = new pFY.jK(i, ofk != null ? ofk.lK() : null);
            jKVar.gb.putBoolean("isSkip", z);
            jKVar.gb.putBoolean("force", z2);
            jKVar.gb.putBoolean("isFromLandingPage", z3);
            gb(this.kf, jKVarKf, jKVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(gb gbVar, boolean z) {
        pFY.AbstractC0240pFY abstractC0240pFY;
        super.gb(gbVar, z);
        if (gbVar == null || gbVar != this.kf || (abstractC0240pFY = this.Rct) == null) {
            return;
        }
        abstractC0240pFY.pFY(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Ofk ofk) {
        pFY.AbstractC0240pFY abstractC0240pFY;
        super.gb(ofk);
        if (ofk == null) {
            return;
        }
        CJb.gb("SeqSwitchLayoutManager", "onPlayableLoadingDismiss [scene=]" + ofk + ",isActive=" + ofk.Db);
        if (ofk.Db && (abstractC0240pFY = this.Rct) != null) {
            abstractC0240pFY.cHk();
        }
        Ofk ofkPn = pn();
        if (ofkPn instanceof gb) {
            ((gb) ofkPn).ED();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Ofk ofk, boolean z) {
        pFY.AbstractC0240pFY abstractC0240pFY;
        super.gb(ofk, z);
        if (ofk == null) {
            return;
        }
        CJb.gb("SeqSwitchLayoutManager", "setIsHappenInteraction [scene=]" + ofk + ",isActive=" + ofk.Db + ",isHappenInteraction=" + z);
        if (!ofk.Db || (abstractC0240pFY = this.Rct) == null) {
            return;
        }
        abstractC0240pFY.gb(z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(View view) {
        super.gb(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.LQ.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(View view, boolean z) {
        super.gb(view, z);
        if (view.getParent() == null && this.LQ != null) {
            view.setVisibility(4);
            int childCount = this.LQ.getChildCount();
            if (z) {
                this.LQ.addView(view, 0);
            } else {
                this.LQ.addView(view, childCount - 1);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public boolean gb(Ofk ofk, int i) {
        return i == this.cHk.size() - 1 && this.cHk.get(i) != null && (this.cHk.get(i) instanceof jK);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(boolean z) {
        super.gb(z);
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.ax(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.ax
    public void gb(Activity activity) {
        super.gb(activity);
        Ofk ofk = this.kf;
        if (ofk != null) {
            ofk.gb(activity);
        }
    }
}
