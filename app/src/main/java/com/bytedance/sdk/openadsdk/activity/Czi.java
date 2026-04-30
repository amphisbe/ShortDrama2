package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.activity.pFY;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.pFY;
import com.bytedance.sdk.openadsdk.utils.kf;
import com.bytedance.sdk.openadsdk.utils.pn;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Czi extends gb {
    private static String ED;
    private static String Wm;
    private static String bwT;
    private static String eo;
    private static String lw;
    protected int Czi;
    int Ofk;
    protected int cHk;
    private int lK;
    private boolean rpe;

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
        gq(2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pFY(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void cP() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r0 = r0.bwT
            r0.pst()
            com.bytedance.sdk.openadsdk.gq.jK.pFY.kf$gb r0 = new com.bytedance.sdk.openadsdk.gq.jK.pFY.kf$gb
            r0.<init>()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            long r1 = r1.Rct()
            r0.pFY(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            long r1 = r1.lw()
            r0.gq(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            long r1 = r1.YM()
            r0.ax(r1)
            r1 = 3
            r0.ax(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            int r1 = r1.Wm()
            r0.gq(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            long r1 = r1.pFY()
            r0.gb(r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            com.bykv.vk.openvk.gb.gb.gb.pFY.gb r1 = r1.Ofk()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r2 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r2 = r2.bwT
            com.bytedance.sdk.openadsdk.gq.Czi r2 = r2.jK()
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(r1, r0, r2)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            int r0 = r0.cHk
            com.bytedance.sdk.openadsdk.core.lK.ax(r0)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r0 = r0.bwT
            java.lang.String r1 = "skip"
            r2 = 0
            r0.gb(r1, r2)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            boolean r0 = r0.ax
            if (r0 == 0) goto L8a
            r0 = 1
            r1 = 4
            r3.gb(r0, r1)
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r0.pFY
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.CJb.gb(r0)
            if (r0 == 0) goto L8d
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.YM
            boolean r0 = r0.get()
            if (r0 != 0) goto L8d
        L8a:
            r3.Dy()
        L8d:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r0.pFY
            com.bytedance.sdk.openadsdk.core.model.gq r0 = r0.BuU()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.core.Rct.gq r0 = r0.gb()
            if (r0 == 0) goto Lab
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r3.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            long r1 = r1.Rct()
            r0.cHk(r1)
            r0.jK(r1)
        Lab:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r0.pFY
            r1 = 5
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.Czi.cP():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.activity.Ofk, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void BPf() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r8.id
            boolean r0 = r0.BQT()
            if (r0 != 0) goto La
            goto L97
        La:
            com.bytedance.sdk.openadsdk.core.settings.cHk r0 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.ax
            int r1 = r1.cHk
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.pFY r0 = r0.lw(r1)
            int r0 = r0.cHk
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r1.pFY
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ixo.fw(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L41
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            double r4 = r1.UF()
            int r1 = r8.Ofk
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L92
        L3f:
            r2 = r3
            goto L92
        L41:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.ax
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r1.pFY
            int r1 = r1.cTe()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.Ofk r4 = r4.lw
            float r4 = r4.pFY()
            float r1 = (float) r1
            float r4 = r4 / r1
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = r2
        L61:
            com.bytedance.sdk.openadsdk.core.settings.cHk r1 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.ax
            int r4 = r4.cHk
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.gb(r4)
            if (r1 != 0) goto L8f
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.ZMn r1 = r1.MW
            com.bytedance.sdk.openadsdk.core.nU r1 = r1.Rct()
            boolean r1 = r1.cHk()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.ax
            com.bytedance.sdk.openadsdk.component.reward.gb.Ofk r4 = r4.lw
            boolean r4 = r4.ax()
            if (r4 == 0) goto L8a
            r1 = r3
        L8a:
            if (r0 == 0) goto L92
            if (r1 == 0) goto L92
            goto L3f
        L8f:
            if (r1 != r3) goto L92
            r2 = r0
        L92:
            if (r2 == 0) goto L97
            r8.we()
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.Czi.BPf():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void c_() {
        this.ax.pst.gb(((gb) this).pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public boolean d_() {
        return this.ax.td;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb
    public void jK() {
        final View viewLQ = this.ax.Xia.LQ();
        if (viewLQ != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/Czi$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_Czi$1_onClick_c63edb8e57824dc249fef2698bc96e98(view);
                }

                public void safedk_Czi$1_onClick_c63edb8e57824dc249fef2698bc96e98(View p0) {
                    if (Czi.this.ax.MW.lK() && Czi.this.ax.LQ.get()) {
                        boolean zDb = Czi.this.ax.nU.Db();
                        Czi.this.ax.MW.cHk(zDb);
                        Czi.this.ax.Xia.cHk(8);
                        Czi.this.ax.jnv.sendEmptyMessageDelayed(600, 5000L);
                        if (!bwT.ax(Czi.this.ax.pFY)) {
                            return;
                        }
                        if (bwT.ax(Czi.this.ax.pFY) && zDb) {
                            return;
                        }
                    }
                    Czi.this.ax.MW.rpe();
                    Czi.this.ax.nU.Is();
                    Czi.this.ax.ixo.cHk();
                    if (ixo.gq(Czi.this.ax.pFY)) {
                        Czi.this.gb(true, true, (Runnable) null);
                    } else {
                        Czi.this.Dy();
                    }
                }
            };
            viewLQ.setOnClickListener(onClickListener);
            viewLQ.setTag(viewLQ.getId(), onClickListener);
        }
        this.ax.vA.gb(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                Czi czi = Czi.this;
                czi.gb(ixo.ax(czi.ax.pFY), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gq(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void ax(View view) {
                View view2 = viewLQ;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view, String str) {
                Czi.this.gb(str);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void pFY(View view) {
                Czi.this.c_();
            }
        });
    }

    public Czi(pFY pfy, bwT bwt, int i, int i2, boolean z) {
        super(pfy, bwt, i, i2, z);
        this.lK = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb
    public void LQ() {
        jnv();
        if (this.id.jK()) {
            this.ax.lK.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void UF() {
        super.UF();
        this.rpe = false;
        this.ax.lK.pFY(false);
        this.ax.bwT.HzY();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void ZMn() {
        we();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
        QLD();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb
    public void pFY() {
        this.ax.vA.gb(null, TTAdDislikeToast.getSkipText());
        this.ax.vA.jK(true);
    }

    public void pFY(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.lK == -1) {
            this.lK = Math.min(100, this.id.Cp());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.lK) {
            we();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(Activity activity, pFY.jK jKVar) {
        pFY pfy;
        super.gb(activity, jKVar);
        if (com.bytedance.sdk.component.utils.pFY.gb(activity)) {
            return;
        }
        Intent intent = activity.getIntent();
        this.YM = intent.getStringExtra("media_extra");
        this.kf = intent.getStringExtra("user_id");
        try {
            if (Wm == null) {
                Wm = com.bytedance.sdk.component.utils.bwT.gb(this.ax.HzY, "tt_reward_msg");
                eo = com.bytedance.sdk.component.utils.bwT.gb(this.ax.HzY, "tt_msgPlayable");
                bwT = com.bytedance.sdk.component.utils.bwT.gb(this.ax.HzY, "tt_negtiveBtnBtnText");
                lw = com.bytedance.sdk.component.utils.bwT.gb(this.ax.HzY, "tt_postiveBtnText");
                ED = com.bytedance.sdk.component.utils.bwT.gb(this.ax.HzY, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            CJb.ax("TTAD.RewardAdScene", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        if (gbVar == null || (pfy = this.LQ) == null) {
            return;
        }
        gbVar.gX = pfy.gb;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ofk
    public void gb(String str) {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = ((gb) this).pFY;
        if (pfy != null && pfy.gq() != null) {
            ((gb) this).pFY.gq().gb(this.ax.td);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
        gbVar.td = !gbVar.td;
        LQ lq = gbVar.lK;
        if (lq != null && lq.gb() != null) {
            this.ax.lK.gb().setSoundMute(this.ax.td);
        }
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.ax.td);
        sb.append(" mLastVolume=");
        sb.append(this.ax.oD.gb());
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.ax;
        gbVar2.bwT.gb(gbVar2.td, str);
        if (!ixo.fw(this.ax.pFY) || this.ax.LQ.get()) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = this.ax;
            gbVar3.MW.jK(gbVar3.td);
            bwT bwt = this.ax.pFY;
            if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = this.ax;
            if (gbVar4.td) {
                gqVarGb.Ofk(gbVar4.bwT.Rct());
            } else {
                gqVarGb.id(gbVar4.bwT.Rct());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(int i) {
        if (i == 10000) {
            we();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public boolean gb(long j, boolean z) {
        com.bytedance.sdk.openadsdk.gq.Czi czi;
        this.ax.lK.pFY(false);
        this.rpe = false;
        if (this.id.jK()) {
            LQ lq = this.ax.lK;
            if (lq != null && lq.gb() != null) {
                czi = this.ax.lK.gb().getAdShowTime();
            } else {
                czi = new com.bytedance.sdk.openadsdk.gq.Czi();
            }
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.ax;
            gbVar.bwT.gb(gbVar.lK.pFY(), czi);
            HashMap map = new HashMap();
            LQ lq2 = this.ax.lK;
            if (lq2 != null) {
                map.put("dynamic_show_type", Integer.valueOf(lq2.LQ()));
                JSONObject jSONObjectGb = this.ax.lK.gb((JSONObject) null);
                if (jSONObjectGb != null) {
                    Iterator<String> itKeys = jSONObjectGb.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            map.put(next, jSONObjectGb.get(next));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
            this.ax.bwT.gb(new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.3
                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb(long j2, int i) {
                    if (Czi.this.rpe) {
                        return;
                    }
                    Czi.this.rpe = true;
                    ((gb) Czi.this).gb.removeMessages(300);
                    Czi.this.fw();
                    Czi.this.ax.bwT.gb(j2, j2);
                    Czi.this.ax.lK.pFY(true);
                    Czi.this.cHk = (int) (System.currentTimeMillis() / 1000);
                    Czi czi2 = Czi.this;
                    if (!czi2.ax.KiD) {
                        czi2.we();
                    }
                    if (Czi.this.ax.pFY.HMo() == 36) {
                        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = Czi.this.ax;
                        if (gbVar2.ax) {
                            gbVar2.Wm.ax().ax(Czi.this.ax.pFY);
                            kf.pFY();
                        }
                    }
                    if (Czi.this.ax.pFY.HMo() == 21 && !Czi.this.ax.pFY.pn()) {
                        Czi.this.ax.pFY.gq(true);
                        Czi.this.ax.Xia.ZMn();
                    }
                    Czi czi3 = Czi.this;
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = czi3.ax;
                    if (gbVar3.KiD) {
                        czi3.LQ.gb(czi3, czi3.pFY(5));
                        return;
                    }
                    if (czi3.jK && gbVar3.lK.Is()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = Czi.this.ax;
                    if (!gbVar4.ax) {
                        if (gbVar4.pFY.QLD()) {
                            if (Czi.this.ax.lK.LQ() == 1) {
                                Czi.this.ax.vA.ax();
                                return;
                            }
                            return;
                        } else {
                            if (!bwT.jK(Czi.this.ax.pFY)) {
                                Czi.this.ax.bwT.gb("skip", true);
                            }
                            Czi.this.Dy();
                            return;
                        }
                    }
                    if (gbVar4.pFY.QLD()) {
                        if (Czi.this.ax.lK.LQ() == 1) {
                            Czi.this.ax.vA.ax();
                        }
                    } else {
                        Czi.this.gb(false, 5);
                        if (bwT.jK(Czi.this.ax.pFY)) {
                            return;
                        }
                        Czi.this.ax.bwT.gb("skip", true);
                    }
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void pFY(long j2, int i) {
                    ((gb) Czi.this).gb.removeMessages(300);
                    com.bytedance.sdk.openadsdk.core.model.CJb cJb = Czi.this.ax.Xia.kf;
                    if (cJb != null) {
                        cJb.LQ();
                    }
                    if (Czi.this.ax.bwT.cHk()) {
                        Czi.this.Ofk();
                        return;
                    }
                    Czi czi2 = Czi.this;
                    if (!czi2.ax.KiD) {
                        czi2.we();
                    }
                    Czi.this.ax.bwT.BPf();
                    Czi.this.ax.lK.gb(true);
                    Czi czi3 = Czi.this;
                    czi3.LQ.gb(czi3, czi3.pFY(3));
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb() {
                    ((gb) Czi.this).gb.removeMessages(300);
                    Czi.this.fw();
                    Czi czi2 = Czi.this;
                    if (!czi2.ax.KiD) {
                        czi2.we();
                    }
                    Czi czi3 = Czi.this;
                    czi3.LQ.gb(czi3, czi3.pFY(6));
                }

                @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
                public void gb(long j2, long j3) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = Czi.this.ax;
                    if (!gbVar2.Bn && gbVar2.bwT.cHk()) {
                        Czi.this.ax.bwT.pFY(true);
                    }
                    if (Czi.this.ax.LQ.get()) {
                        return;
                    }
                    ((gb) Czi.this).gb.removeMessages(300);
                    if (j2 != Czi.this.ax.bwT.Db()) {
                        Czi.this.fw();
                    }
                    if (Czi.this.ax.bwT.cHk()) {
                        Czi.this.ax.bwT.gb(j2, j3);
                        int iZU = Czi.this.id.zU();
                        boolean z2 = Czi.this.ax.lK.id() && iZU != -1 && iZU >= 0;
                        Czi czi2 = Czi.this;
                        long j4 = j2 / 1000;
                        czi2.Ofk = (int) (czi2.ax.bwT.UF() - j4);
                        int i = (int) j4;
                        if ((Czi.this.ax.CJb.get() || Czi.this.ax.Is.get()) && Czi.this.ax.bwT.cHk()) {
                            Czi.this.ax.bwT.eo();
                        }
                        Czi czi3 = Czi.this;
                        int i2 = czi3.Ofk;
                        if (i2 >= 0) {
                            czi3.ax.vA.gb(String.valueOf(i2), null);
                        }
                        Czi.this.ax.Xia.jK(i);
                        Czi.this.gb(j2, j3);
                        LQ lq3 = Czi.this.ax.lK;
                        if (lq3 != null && lq3.gb() != null) {
                            Czi.this.ax.lK.gb().setTime(String.valueOf(Czi.this.Ofk), i, 0, false);
                            Czi.this.ax.lK.gb().gb(j2, j3);
                        }
                        Czi.this.gb((j2 * 1.0f) / j3);
                        Czi czi4 = Czi.this;
                        if (czi4.Ofk > 0) {
                            if (z2 && i >= iZU && czi4.ax.pFY.HMo() != 5) {
                                Czi.this.ax.gb(true);
                                Czi czi5 = Czi.this;
                                czi5.ax.vA.gb(String.valueOf(czi5.Ofk), TTAdDislikeToast.getSkipText());
                                Czi.this.ax.vA.jK(true);
                                return;
                            }
                            Czi czi6 = Czi.this;
                            czi6.ax.vA.gb(String.valueOf(czi6.Ofk), null);
                        }
                    }
                }
            });
            boolean zGb = this.ax.bwT.gb(j, z, map, ((gb) this).pFY);
            if (zGb && !z) {
                this.Czi = (int) (System.currentTimeMillis() / 1000);
            }
            return zGb;
        }
        com.bytedance.sdk.openadsdk.gq.Czi czi2 = new com.bytedance.sdk.openadsdk.gq.Czi();
        czi2.gb(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.ax;
        gbVar2.bwT.gb(gbVar2.Xia.cHk(), czi2);
        ax.gb gbVar3 = new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.4
            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, int i) {
                pn pnVar;
                if (Czi.this.rpe) {
                    return;
                }
                Czi.this.rpe = true;
                ((gb) Czi.this).gb.removeMessages(300);
                Czi.this.fw();
                Czi czi3 = Czi.this;
                if (!czi3.ax.KiD) {
                    czi3.we();
                }
                Czi.this.ax.bwT.gb(j2, j2);
                Czi.this.ax.BPf.set(true);
                if (Czi.this.ax.pFY.OlL()) {
                    Czi.this.ax.pFY.HzY(1);
                    Czi.this.ax.Xia.ZMn();
                }
                if (Czi.this.ax.pFY.HMo() == 21 && !Czi.this.ax.pFY.pn()) {
                    Czi.this.ax.pFY.gq(true);
                    Czi.this.ax.Xia.ZMn();
                }
                Czi.this.cHk = (int) (System.currentTimeMillis() / 1000);
                Czi czi4 = Czi.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = czi4.ax;
                if (gbVar4.KiD) {
                    pFY.jK jKVarPFY = czi4.pFY(5);
                    jKVarPFY.jK = true;
                    Czi czi5 = Czi.this;
                    czi5.LQ.gb(czi5, jKVarPFY);
                    return;
                }
                if (czi4.jK && gbVar4.lK.Is()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.CJb.gq(Czi.this.ax.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.pFY(Czi.this.ax.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.jK(Czi.this.ax.pFY)) {
                    Czi.this.gb(false, 5);
                    if (!com.bytedance.sdk.openadsdk.core.model.CJb.pFY(Czi.this.ax.pFY) || (pnVar = Czi.this.ax.Kj) == null) {
                        return;
                    }
                    pnVar.gb(0L);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.CJb.gb(Czi.this.ax.pFY) && !Czi.this.ax.YM.get()) {
                    Czi.this.ax.gb(true);
                    Czi.this.ax.vA.jK(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar5 = Czi.this.ax;
                if (!gbVar5.ax) {
                    if (gbVar5.pFY.QLD()) {
                        Czi.this.ax.vA.ax();
                        return;
                    }
                    if (!bwT.jK(Czi.this.ax.pFY)) {
                        Czi.this.ax.bwT.gb("skip", true);
                    }
                    Czi.this.Dy();
                    return;
                }
                if (gbVar5.pFY.QLD()) {
                    Czi.this.ax.vA.ax();
                    return;
                }
                Czi.this.gb(false, 5);
                if (bwT.jK(Czi.this.ax.pFY)) {
                    return;
                }
                Czi.this.ax.bwT.gb("skip", true);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void pFY(long j2, int i) {
                ((gb) Czi.this).gb.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.CJb cJb = Czi.this.ax.Xia.kf;
                if (cJb != null) {
                    cJb.LQ();
                }
                if (Czi.this.ax.bwT.cHk()) {
                    Czi.this.Ofk();
                    return;
                }
                Czi.this.ax.bwT.BPf();
                Czi czi3 = Czi.this;
                if (!czi3.ax.KiD) {
                    czi3.we();
                }
                Czi czi4 = Czi.this;
                czi4.LQ.gb(czi4, czi4.pFY(3));
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb() {
                ((gb) Czi.this).gb.removeMessages(300);
                Czi.this.fw();
                Czi czi3 = Czi.this;
                if (!czi3.ax.KiD) {
                    czi3.we();
                }
                Czi czi4 = Czi.this;
                czi4.LQ.gb(czi4, czi4.pFY(6));
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = Czi.this.ax;
                if (!gbVar4.Bn && gbVar4.bwT.cHk()) {
                    Czi.this.ax.bwT.pFY(true);
                }
                if (Czi.this.ax.LQ.get()) {
                    return;
                }
                ((gb) Czi.this).gb.removeMessages(300);
                if (j2 != Czi.this.ax.bwT.Db()) {
                    Czi.this.fw();
                }
                Czi.this.ax.bwT.gb(j2, j3);
                Czi czi3 = Czi.this;
                long j4 = j2 / 1000;
                double d = j4;
                czi3.Ofk = (int) (czi3.ax.bwT.UF() - d);
                Czi czi4 = Czi.this;
                int i = czi4.Ofk;
                if (i >= 0) {
                    czi4.ax.vA.gb(String.valueOf(i), null);
                }
                Czi czi5 = Czi.this;
                czi5.Ofk = (int) (czi5.ax.bwT.UF() - d);
                int i2 = (int) j4;
                int iZU = Czi.this.id.zU();
                boolean z2 = iZU >= 0;
                if ((Czi.this.ax.CJb.get() || Czi.this.ax.Is.get()) && Czi.this.ax.bwT.cHk()) {
                    Czi.this.ax.bwT.eo();
                }
                Czi.this.ax.Xia.jK(i2);
                Czi.this.gb(j2, j3);
                Czi.this.gb((j2 * 1.0f) / j3);
                Czi czi6 = Czi.this;
                if (czi6.Ofk > 0) {
                    czi6.ax.vA.gq(true);
                    if (z2 && i2 >= iZU) {
                        Czi.this.ax.gb(true);
                        Czi czi7 = Czi.this;
                        czi7.ax.vA.gb(String.valueOf(czi7.Ofk), TTAdDislikeToast.getSkipText());
                        Czi.this.ax.vA.jK(true);
                        return;
                    }
                    Czi czi8 = Czi.this;
                    czi8.ax.vA.gb(String.valueOf(czi8.Ofk), null);
                }
            }
        };
        this.ax.bwT.gb(gbVar3);
        com.bytedance.sdk.openadsdk.core.model.CJb cJb = this.ax.Xia.kf;
        if (cJb != null) {
            cJb.gb(gbVar3);
        }
        boolean zGb2 = this.ax.bwT.gb(j, z, null, ((gb) this).pFY);
        if (zGb2 && !z) {
            this.Czi = (int) (System.currentTimeMillis() / 1000);
        }
        return zGb2;
    }

    public void gb(long j, long j2) {
        if (this.ax.KiD) {
            return;
        }
        bwT bwt = this.id;
        if (bwt != null && bwt.Cp() >= 0 && this.id.Uu() >= 0) {
            pFY(j, this.id.Uu());
            return;
        }
        if (j2 <= 0) {
            return;
        }
        long j3 = j + (((long) this.ax.ChH) * 1000);
        if (this.lK == -1) {
            this.lK = ZMn.gq().lw(String.valueOf(this.ax.cHk)).cHk;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            we();
        } else if ((j3 * 100) / j2 >= this.lK) {
            we();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && this.LQ.id().getBoolean("user_has_give_up_reward", false) && (ixo.Ofk(this.ax.pFY) || runnable != null)) {
            if (runnable == null) {
                cP();
            }
            return false;
        }
        if (!ZMn.gq().Czi(String.valueOf(this.ax.cHk))) {
            if (runnable == null) {
                if (z) {
                    Dy();
                    return false;
                }
                cP();
            }
            return false;
        }
        if (this.LQ.id().getBoolean("reward_verify", false)) {
            if (runnable == null) {
                if (ixo.Ofk(this.ax.pFY)) {
                    cP();
                    return false;
                }
                if (z) {
                    Dy();
                    return false;
                }
                cP();
            }
            return false;
        }
        this.ax.CJb.set(true);
        this.ax.bwT.eo();
        if (z) {
            this.ax.lw.pn();
        }
        final com.bytedance.sdk.openadsdk.core.widget.pFY pfy = new com.bytedance.sdk.openadsdk.core.widget.pFY(Lb());
        ((gb) this).pFY.Db = pfy;
        if (z) {
            pfy.gb(eo).pFY(ED).ax(bwT);
        } else {
            pfy.gb(Wm).pFY(lw).ax(bwT);
        }
        ((gb) this).pFY.Db.gb(new pFY.InterfaceC0278pFY() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void gb() {
                Czi.this.ax.bwT.CJb();
                if (z) {
                    Czi.this.ax.lw.jK(1000);
                }
                pfy.dismiss();
                Czi.this.ax.CJb.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void pFY() {
                pfy.dismiss();
                Czi.this.LQ.id().putBoolean("user_has_give_up_reward", true);
                Czi.this.ax.CJb.set(false);
                Czi.this.ax.lw.cHk(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                if (!z) {
                    Czi.this.cP();
                    return;
                }
                if (ixo.Ofk(Czi.this.ax.pFY)) {
                    if (Czi.this.ax.lw.gb()) {
                        Czi.this.ax.lw.gb(5);
                        return;
                    } else {
                        Czi.this.cP();
                        return;
                    }
                }
                Czi.this.ax.ixo.cHk();
                if (Czi.this.ax.lw.gb()) {
                    Czi.this.ax.lw.gb(4);
                }
                Czi.this.Dy();
            }
        }).show();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.ax.yF != null && this.LQ.CJb() == null && gb(ixo.ax(this.ax.pFY), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.Czi.6
            @Override // java.lang.Runnable
            public void run() {
                Czi.super.gb(str, jSONObject);
            }
        })) {
            return;
        }
        super.gb(str, jSONObject);
    }
}
