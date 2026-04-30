package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.app.Activity;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.Db.gq.gb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class YM {
    private String BPf;
    private final Activity Czi;
    private boolean Db;
    private final gb ED;
    private long Is;
    private final String LQ;
    private com.bytedance.sdk.openadsdk.gq.Czi OR;
    private final bwT Ofk;
    private long Rct;
    private long ZMn;
    boolean ax;
    private boolean bwT;
    com.bykv.vk.openvk.gb.gb.gb.gq.ax cHk;
    private boolean eo;
    private long fw;
    final boolean gq;
    private FrameLayout id;
    private gb.InterfaceC0249gb ixo;
    private boolean pn;
    protected boolean gb = false;
    boolean pFY = false;
    protected boolean jK = false;
    private long kf = -1;
    private int YM = -1;
    private boolean Wm = false;
    private int lw = 0;
    private float lK = 1.0f;
    private boolean rpe = false;
    private HashSet<String> CJb = new HashSet<>();

    public void MW() {
        this.Wm = false;
        fw();
    }

    public boolean gq() {
        int i;
        return this.rpe ? this.Wm && this.lw == 1 : this.Wm && ((i = this.lw) == 2 || i == 1);
    }

    private void we() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar == null || axVar.Is() == null) {
            return;
        }
        this.Is = this.cHk.cHk();
        if (this.cHk.Is().ax() || !this.cHk.Is().pFY()) {
            this.cHk.pFY();
            this.cHk.gq();
            this.gb = true;
        }
    }

    public void BPf() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.jK();
        }
    }

    public void CJb() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.ax();
        }
    }

    public boolean Czi() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return axVar != null && axVar.Db();
    }

    public long Db() {
        return this.Rct;
    }

    public void Dy() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
            ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar).HzY();
        }
    }

    public long ED() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.id();
        }
        return 0L;
    }

    public void HzY() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb();
        }
    }

    public boolean Is() {
        return this.gb;
    }

    public boolean LQ() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return axVar != null && axVar.pn();
    }

    public void Lb() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
            ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar).Dy();
        }
    }

    public boolean OR() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return axVar != null && axVar.Is() == null;
    }

    public com.bykv.vk.openvk.gb.gb.gb.pFY.gb Ofk() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar instanceof com.bytedance.sdk.openadsdk.component.reward.ax ? ((com.bytedance.sdk.openadsdk.component.reward.ax) axVar).ZMn() : axVar.Rct();
        }
        return null;
    }

    public boolean QLD() {
        return this.Db;
    }

    public long Rct() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return axVar != null ? axVar.cHk() : this.Is;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double UF() {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r5.Ofk
            com.bytedance.sdk.openadsdk.core.model.eo r0 = r0.BPf()
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r5.Ofk
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.CJb.gq(r1)
            if (r1 == 0) goto L16
            if (r0 == 0) goto L16
            long r0 = r0.pFY()
        L14:
            double r0 = (double) r0
            goto L3b
        L16:
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r5.Ofk
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.CJb.jK(r1)
            if (r1 == 0) goto L25
            if (r0 == 0) goto L25
            long r0 = r0.gq()
            goto L14
        L25:
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r5.Ofk
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY r0 = r0.hZZ()
            if (r0 == 0) goto L39
            double r1 = r0.cHk()
            int r0 = r0.ED()
            double r3 = (double) r0
            double r0 = r1 * r3
            goto L3b
        L39:
            r0 = 0
        L3b:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r2 = r5.ED
            com.bytedance.sdk.openadsdk.component.reward.Is r2 = r2.gX
            if (r2 == 0) goto L45
            long r3 = (long) r0
            r2.gb(r3)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.gb.YM.UF():double");
    }

    public int Wm() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.Ofk();
        }
        return 0;
    }

    public void Xia() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
            ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar).Xia();
        }
    }

    public long YM() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.Czi();
        }
        return 0L;
    }

    public com.bykv.vk.openvk.gb.gb.gb.gb ZMn() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.Is();
        }
        return null;
    }

    public boolean ax() {
        return this.Wm;
    }

    public int bwT() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.LQ();
        }
        return 0;
    }

    public boolean cHk() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return (axVar == null || axVar.Is() == null || !this.cHk.Is().cHk()) ? false : true;
    }

    public void eo() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.pFY();
        }
    }

    public void fw() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar == null) {
            return;
        }
        axVar.gq();
        this.cHk = null;
    }

    public long gb() {
        return this.kf;
    }

    public boolean id() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        return (axVar == null || axVar.Is() == null || !this.cHk.Is().Czi()) ? false : true;
    }

    public View iwK() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
            return (View) ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar).Lb();
        }
        return null;
    }

    public boolean ixo() {
        return this.cHk != null;
    }

    public com.bytedance.sdk.openadsdk.gq.Czi jK() {
        return this.OR;
    }

    public void jnv() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar == null || axVar.Is() == null) {
            return;
        }
        this.Is = this.cHk.cHk();
        BPf();
        gb(true);
        this.Db = true;
    }

    public long lK() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.id();
        }
        return 0L;
    }

    public long lw() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            return axVar.id() + this.cHk.Czi();
        }
        return 0L;
    }

    public boolean oD() {
        return this.ax;
    }

    public long pFY() {
        return this.ZMn;
    }

    public long pn() {
        return this.Is;
    }

    public void pst() {
        int i = this.lw;
        if (i == 1 || i == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                gb(jSONObject);
            } catch (Throwable th) {
                CJb.gb("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public boolean rpe() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            if (axVar.Is() != null) {
                com.bykv.vk.openvk.gb.gb.gb.gb gbVarIs = this.cHk.Is();
                if (gbVarIs.Czi() || gbVarIs.Ofk()) {
                    com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar2 = this.cHk;
                    if (axVar2 instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
                        ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar2).iwK();
                    }
                    return true;
                }
            } else if (Is()) {
                gb(false);
                com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar3 = this.cHk;
                if (axVar3 instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
                    ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) axVar3).iwK();
                }
                return true;
            }
        }
        return false;
    }

    public boolean vA() {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar == null || axVar.Is() == null) {
            return false;
        }
        return this.cHk.Is().gb();
    }

    public YM(gb gbVar) {
        this.ED = gbVar;
        this.Czi = gbVar.Lb;
        this.Ofk = gbVar.pFY;
        this.gq = gbVar.gq;
        this.LQ = gbVar.jK;
    }

    private void pFY(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.YM) - j);
        int i = this.YM;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.CJb.contains(this.BPf)) {
            return;
        }
        if (this.YM > j) {
            com.bytedance.sdk.openadsdk.core.pn.ax().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.YM.1
                @Override // java.lang.Runnable
                public void run() {
                    YM.this.nU();
                    YM.this.ED.lK.gb(YM.this.YM, YM.this.BPf);
                }
            }, iAbs);
        } else {
            nU();
            this.ED.lK.gb(this.YM, this.BPf);
        }
        this.CJb.add(this.BPf);
    }

    public void ax(boolean z) {
        this.ax = z;
    }

    public void gb(long j) {
        this.kf = j;
    }

    public void kf() {
        try {
            if (cHk()) {
                this.cHk.pFY();
            }
        } catch (Throwable th) {
            CJb.ax("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage(), new Object[0]);
        }
    }

    public void nU() {
        try {
            if (cHk()) {
                this.jK = true;
                eo();
            }
        } catch (Exception e) {
            CJb.ax("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public void gb(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.gq.Czi czi) {
        if (this.eo) {
            return;
        }
        this.eo = true;
        this.id = frameLayout;
        if (this.Ofk.Rs() != null) {
            this.lw = this.Ofk.Rs().pFY();
            this.lK = this.Ofk.Rs().gb();
        }
        this.OR = czi;
        if (bwT.jK(this.Ofk)) {
            this.rpe = true;
            this.cHk = new com.bytedance.sdk.openadsdk.core.Db.gq.gb(this.Czi, this.id, this.Ofk, czi);
            gq(this.bwT);
            gb.InterfaceC0249gb interfaceC0249gb = this.ixo;
            if (interfaceC0249gb != null) {
                ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) this.cHk).gb(interfaceC0249gb);
                return;
            }
            return;
        }
        this.rpe = false;
        com.bytedance.sdk.openadsdk.component.reward.ax axVar = new com.bytedance.sdk.openadsdk.component.reward.ax(this.Ofk, czi);
        this.cHk = axVar;
        gb.InterfaceC0249gb interfaceC0249gb2 = this.ixo;
        if (interfaceC0249gb2 != null) {
            axVar.gb(interfaceC0249gb2);
        }
    }

    public void gq(boolean z) {
        this.bwT = z;
        if (this.cHk instanceof com.bytedance.sdk.openadsdk.core.Db.gq.gb) {
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) this.cHk).pFY(this.Ofk.hZZ().ED());
            } else {
                this.Ofk.hZZ().LQ(1);
                ((com.bytedance.sdk.openadsdk.core.Db.gq.gb) this.cHk).pFY(1);
            }
        }
    }

    public void pFY(long j) {
        this.Is = j;
    }

    public void pFY(boolean z) {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.pFY();
            this.pn = z;
        }
    }

    public void pFY(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        if (!rpe() || pfy == null) {
            return;
        }
        pfy.gb(pn(), true);
    }

    public void gb(com.bytedance.sdk.openadsdk.gq.Czi czi) {
        this.OR = czi;
    }

    public void gb(long j, long j2) {
        this.Rct = j;
        pFY(j, j2);
    }

    public void gb(int i, String str) {
        this.YM = i;
        this.BPf = str;
    }

    public void gb(boolean z) {
        this.gb = z;
    }

    public void gb(int i, int i2) {
        if (this.cHk != null) {
            kf.gb gbVar = new kf.gb();
            gbVar.ax(YM());
            gbVar.gq(lw());
            gbVar.pFY(Rct());
            gbVar.gb(i);
            gbVar.pFY(i2);
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gq(this.cHk.Rct(), gbVar);
        }
    }

    public void gb(ax.gb gbVar) {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    public void gb(boolean z, String str) {
        com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
        if (axVar != null) {
            axVar.gb(z, str);
        }
    }

    public void gb(String str, boolean z) {
        if (this.cHk != null) {
            long jRct = Rct();
            if (this.Ofk.QLD()) {
                jRct = this.ED.ax();
            }
            long j = jRct;
            JSONObject jSONObjectGb = iwK.gb(this.Ofk, this.cHk.Czi(), this.cHk.Is());
            try {
                jSONObjectGb.put("auto_click", z);
                if (!z) {
                    gb gbVar = this.ED;
                    com.bytedance.sdk.openadsdk.gq.ax.gb(jSONObjectGb, gbVar.gq ? gbVar.pFY.zU() : gbVar.pFY.RuP(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.Ofk, this.LQ, str, j, bwT(), jSONObjectGb, this.OR);
            lw();
            bwT();
        }
        Lb();
    }

    public boolean gb(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        boolean zGb;
        boolean z2 = false;
        if (!ixo()) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.CJb.gq(this.ED.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.jK(this.ED.pFY)) {
            return true;
        }
        if (!z || !OR()) {
            gb(pfy);
        }
        try {
            zGb = gb(j, this.ED.td);
            try {
                this.Db = false;
            } catch (Exception unused) {
                z2 = zGb;
                zGb = z2;
            }
        } catch (Exception unused2) {
        }
        if (zGb && !z) {
            this.ED.ixo.gb(map);
        }
        return zGb;
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy) {
        if (this.ED.LQ.get()) {
            return;
        }
        gb gbVar = this.ED;
        if (!gbVar.Bn || ixo.ax(gbVar.pFY)) {
            return;
        }
        if ((!bwT.jK(this.ED.pFY) && com.bytedance.sdk.openadsdk.core.ZMn.gq().Rct(String.valueOf(this.ED.cHk)) == 1 && this.ED.lK.gq()) || com.bytedance.sdk.openadsdk.core.model.CJb.gq(this.ED.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.jK(this.ED.pFY) || this.jK || !pfy.cHk()) {
            return;
        }
        this.ED.jnv.removeMessages(300);
        Message messageObtain = Message.obtain();
        messageObtain.what = 300;
        this.ED.jnv.sendMessageDelayed(messageObtain, 5000L);
    }

    public boolean gb(JSONObject jSONObject) {
        int i;
        if (this.cHk != null && jSONObject != null && ((i = this.lw) == 1 || i == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.lK = fOptDouble;
            if (fOptDouble <= 0.0f && this.ED.pFY.Rs() != null) {
                this.lK = this.ED.pFY.Rs().gb();
            }
            if (iOptInt == 0) {
                this.lK = 1.0f;
                if (this.Wm) {
                    long jCurrentTimeMillis = this.ZMn + (System.currentTimeMillis() - this.fw);
                    this.ZMn = jCurrentTimeMillis;
                    com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar = this.cHk;
                    if (axVar != null) {
                        axVar.gb(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy = this.ED.Dy;
                    if (pfy != null) {
                        pfy.gq(false);
                    }
                }
            } else if (iOptInt == 1 && !this.Wm) {
                this.fw = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy2 = this.ED.Dy;
                if (pfy2 != null) {
                    pfy2.gq(true);
                }
            }
            this.Wm = iOptInt == 1;
            if (this.lw == 1) {
                return true;
            }
            com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar2 = this.cHk;
            if (axVar2 == null) {
                return false;
            }
            return axVar2.gb(this.lK);
        }
        this.Wm = false;
        return false;
    }

    private boolean gb(long j, boolean z) {
        if (this.cHk == null || this.Ofk.hZZ() == null) {
            return false;
        }
        String strGb = CacheDirFactory.getICacheDir(this.Ofk.Wa()).gb();
        File file = new File(strGb, this.Ofk.hZZ().pn());
        if (file.exists() && file.length() > 0) {
            this.pFY = true;
        }
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(strGb, this.Ofk);
        pfyGb.pFY(this.Ofk.yP());
        pfyGb.pFY(this.id.getWidth());
        pfyGb.ax(this.id.getHeight());
        pfyGb.ax(this.Ofk.Ii());
        pfyGb.gb(j);
        pfyGb.gb(z);
        return this.cHk.gb(pfyGb);
    }

    public void gb(com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy) {
        try {
            this.jK = false;
            if (Is()) {
                we();
                pFY(pfy);
            } else if (id()) {
                CJb();
            }
        } catch (Throwable th) {
            CJb.ax("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void gb(boolean z, com.bytedance.sdk.openadsdk.core.Db.gq.pFY pfy, boolean z2) {
        if (this.pn || !(!z2 || z || this.jK)) {
            if (id()) {
                CJb();
            } else {
                we();
                pFY(pfy);
            }
            this.pn = false;
        }
    }

    public void gb(gb.InterfaceC0249gb interfaceC0249gb) {
        this.ixo = interfaceC0249gb;
    }
}
