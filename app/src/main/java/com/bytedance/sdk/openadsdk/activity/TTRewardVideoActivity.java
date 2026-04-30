package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Is;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.bwT;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.pFY;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.bytedance.sdk.openadsdk.utils.kf;
import com.bytedance.sdk.openadsdk.utils.lw;
import com.bytedance.sdk.openadsdk.utils.pn;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.a;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String BPf;
    private static String CJb;
    private static String YM;
    private static String ZMn;
    private static com.bytedance.sdk.openadsdk.gb.jK.gb bwT;
    private static String fw;
    protected int Db;
    private String ED;
    private String eo;
    protected com.bytedance.sdk.openadsdk.gb.jK.gb kf;
    private boolean lK;
    protected int pn;
    private final AtomicBoolean Wm = new AtomicBoolean(false);
    private int lw = -1;

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean bwT() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
        ax(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(String str, JSONObject jSONObject) {
    }

    public void lK() {
        ax(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        bwT bwt;
        super.onCreate(bundle);
        try {
            if (YM == null) {
                YM = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_reward_msg");
                ZMn = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_msgPlayable");
                fw = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_negtiveBtnBtnText");
                BPf = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_postiveBtnText");
                CJb = com.bytedance.sdk.component.utils.bwT.gb(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            CJb.ax("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (gbVar = this.pFY) == null || (bwt = gbVar.pFY) == null || !bwt.vA()) {
            return;
        }
        this.Wm.set(true);
    }

    private void oD() {
        Is is;
        if (this.Czi) {
            return;
        }
        this.Czi = true;
        CJb.gb("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (is = gbVar.gX) != null) {
            is.gq();
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVar2 = this.kf;
        if (gbVar2 != null) {
            gbVar2.pFY();
        }
    }

    private JSONObject pst() {
        JSONObject jSONObject = new JSONObject();
        int iLK = (int) this.pFY.bwT.lK();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.pFY.pFY.sNp());
            jSONObject.put("reward_amount", this.pFY.pFY.Ah());
            jSONObject.put(a.d, fw.ax(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iSJ = this.pFY.pFY.SJ();
            String strGq = "unKnow";
            if (iSJ == 2) {
                strGq = iwK.pFY();
            } else if (iSJ == 1) {
                strGq = iwK.gq();
            }
            jSONObject.put("user_agent", strGq);
            JSONObject jSONObjectSSB = this.pFY.pFY.SSB();
            jSONObjectSSB.put("gaid", com.bytedance.sdk.openadsdk.BPf.gb.pFY.gb.gb().pFY());
            jSONObject.put("extra", jSONObjectSSB);
            jSONObject.put("media_extra", this.eo);
            jSONObject.put("video_duration", this.pFY.pFY.hZZ().cHk());
            jSONObject.put("play_start_ts", this.Db);
            jSONObject.put("play_end_ts", this.pn);
            jSONObject.put("duration", iLK);
            jSONObject.put("user_id", this.ED);
            jSONObject.put("trans_id", lw.gb().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            CJb.gb("TTAD.RVA", "", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void rpe() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.rpe():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ED() {
        final View viewLQ = this.pFY.Xia.LQ();
        if (viewLQ != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTRewardVideoActivity$4;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTRewardVideoActivity$4_onClick_b4f8549108b88d2c1631344408dcaa1b(view);
                }

                public void safedk_TTRewardVideoActivity$4_onClick_b4f8549108b88d2c1631344408dcaa1b(View p0) {
                    if (TTRewardVideoActivity.this.pFY.MW.lK() && TTRewardVideoActivity.this.pFY.LQ.get()) {
                        boolean zDb = TTRewardVideoActivity.this.pFY.nU.Db();
                        TTRewardVideoActivity.this.pFY.MW.cHk(zDb);
                        TTRewardVideoActivity.this.pFY.Xia.cHk(8);
                        View view = viewLQ;
                        if (view instanceof com.bytedance.sdk.openadsdk.core.jK.gq) {
                            ((com.bytedance.sdk.openadsdk.core.jK.gq) view).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(TTRewardVideoActivity.this.pFY.HzY, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.pFY.jnv.sendEmptyMessageDelayed(600, 5000L);
                        if (!bwT.ax(TTRewardVideoActivity.this.pFY.pFY)) {
                            return;
                        }
                        if (bwT.ax(TTRewardVideoActivity.this.pFY.pFY) && zDb) {
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.pFY.MW.rpe();
                    TTRewardVideoActivity.this.pFY.nU.Is();
                    TTRewardVideoActivity.this.pFY.ixo.cHk();
                    if (ixo.gq(TTRewardVideoActivity.this.pFY.pFY)) {
                        TTRewardVideoActivity.this.gb(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewLQ.setOnClickListener(onClickListener);
            viewLQ.setTag(viewLQ.getId(), onClickListener);
        }
        this.pFY.vA.gb(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.gb(ixo.ax(tTRewardVideoActivity.pFY.pFY), false);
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
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = TTRewardVideoActivity.this.ax;
                if (pfy != null && pfy.gq() != null) {
                    TTRewardVideoActivity.this.ax.gq().gb(TTRewardVideoActivity.this.pFY.td);
                }
                TTRewardVideoActivity.this.pFY.td = !r3.td;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.pFY.td);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.pFY.oD.gb());
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = TTRewardVideoActivity.this.pFY;
                gbVar.bwT.gb(gbVar.td, str);
                if (!ixo.fw(TTRewardVideoActivity.this.pFY.pFY) || TTRewardVideoActivity.this.pFY.LQ.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = TTRewardVideoActivity.this.pFY;
                    gbVar2.MW.jK(gbVar2.td);
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTRewardVideoActivity.this.pFY;
                    gbVar3.lw.cHk(gbVar3.td);
                    bwT bwt = TTRewardVideoActivity.this.pFY.pFY;
                    if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = TTRewardVideoActivity.this.pFY;
                    if (gbVar4.td) {
                        gqVarGb.Ofk(gbVar4.bwT.Rct());
                    } else {
                        gqVarGb.id(gbVar4.bwT.Rct());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void pFY(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.pFY.pst.gb(tTRewardVideoActivity.ax);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ax() {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        super.ax();
        if (this.Wm.get() || (gbVar = this.pFY) == null) {
            return;
        }
        gbVar.gX = new Is(new Is.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.Is.gb
            public void gb() {
                if (TTRewardVideoActivity.this.Wm.get() || TTRewardVideoActivity.this.lK) {
                    return;
                }
                TTRewardVideoActivity.this.ax(1);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.pFY != null) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("videoForceBreak", this.pFY.pFY);
        }
        oD();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void gq() {
        this.pFY.vA.gb(null, TTAdDislikeToast.getSkipText());
        this.pFY.vA.jK(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bwT = this.kf;
        if (this.Wm.get() && (gbVar = this.pFY) != null) {
            gbVar.pFY.nU();
        }
        super.onSaveInstanceState(bundle);
    }

    public void pFY(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        boolean z = false;
        if (gbVar != null) {
            if (gbVar.pFY.Cp() >= 0 && this.pFY.pFY.Uu() >= 0) {
                z = true;
            }
            if (z) {
                j2 = this.pFY.pFY.Uu();
            }
        }
        long j3 = j + (((long) this.pFY.ChH) * 1000);
        if (z) {
            gb(j3, j2);
            return;
        }
        if (this.lw == -1) {
            this.lw = ZMn.gq().lw(String.valueOf(this.pFY.cHk)).cHk;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            lK();
        } else if ((j3 * 100) / j2 >= this.lw) {
            lK();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OR() {
        CJb.gb("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.kf;
        if (gbVar != null) {
            gbVar.onAdClicked();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void BPf() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.core.settings.cHk r0 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.pFY
            int r1 = r1.cHk
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.bytedance.sdk.openadsdk.core.settings.pFY r0 = r0.lw(r1)
            int r0 = r0.cHk
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.pFY
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r1.pFY
            boolean r1 = com.bytedance.sdk.openadsdk.core.model.ixo.fw(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L39
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.YM r1 = r1.bwT
            double r4 = r1.UF()
            int r1 = r8.cHk
            double r6 = (double) r1
            double r6 = r6 / r4
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 - r6
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 * r6
            double r0 = (double) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L36
            goto L37
        L36:
            r2 = r3
        L37:
            r3 = r2
            goto L8a
        L39:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.pFY
            com.bytedance.sdk.openadsdk.core.model.bwT r1 = r1.pFY
            int r1 = r1.cTe()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.pFY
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
            if (r0 < 0) goto L58
            r0 = r2
            goto L59
        L58:
            r0 = r3
        L59:
            com.bytedance.sdk.openadsdk.core.settings.cHk r1 = com.bytedance.sdk.openadsdk.core.ZMn.gq()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.pFY
            int r4 = r4.cHk
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r1 = r1.gb(r4)
            if (r1 != 0) goto L87
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r1 = r8.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.ZMn r1 = r1.MW
            com.bytedance.sdk.openadsdk.core.nU r1 = r1.Rct()
            boolean r1 = r1.cHk()
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r4 = r8.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.Ofk r4 = r4.lw
            boolean r4 = r4.ax()
            if (r4 == 0) goto L82
            r1 = r2
        L82:
            if (r0 == 0) goto L36
            if (r1 == 0) goto L36
            goto L37
        L87:
            if (r1 != r2) goto L8a
            r3 = r0
        L8a:
            if (r3 == 0) goto L8f
            r8.lK()
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.BPf():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Rct() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = this.kf;
            if (gbVar != null) {
                gbVar.gb();
            }
        }
        if (Wm()) {
            this.pFY.lK.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void ZMn() {
        lK();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void cHk() {
        OR();
        this.pFY.pFY.ce();
        this.pFY.pFY.ax(true);
        if (bwT.jK(this.pFY.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
            bwT bwt = gbVar.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, gbVar.jK, bwt.GZH());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
        OR();
    }

    public void finalize() throws Throwable {
        super.finalize();
        bwT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fw() {
        com.bytedance.sdk.openadsdk.component.reward.view.gq gqVarGb;
        super.fw();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (gqVarGb = gbVar.lK.gb()) != null) {
            gqVarGb.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.jK
                public void gb() {
                    TTRewardVideoActivity.this.OR();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        oD();
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("recycleRes");
        }
        this.kf = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        Is is;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (is = gbVar.gX) != null) {
            is.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        Is is;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (is = gbVar.gX) != null) {
            is.pFY();
        }
    }

    public void ax(final int i) {
        if (this.Wm.get() || this.lK) {
            return;
        }
        this.Wm.set(true);
        Is is = this.pFY.gX;
        if (is != null) {
            is.ax();
        }
        if (ZMn.gq().kf(String.valueOf(this.pFY.cHk))) {
            gb(true, this.pFY.pFY.Ah(), this.pFY.pFY.sNp(), 0, "", i);
        } else {
            ZMn.ax().gb(pst(), new ED.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.9
                @Override // com.bytedance.sdk.openadsdk.core.ED.pFY
                public void gb(int i2, String str) {
                    TTRewardVideoActivity.this.gb(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ED.pFY
                public void gb(bwT.pFY pfy) {
                    boolean z = pfy.pFY;
                    TTRewardVideoActivity.this.gb(pfy.pFY, pfy.ax.gb(), pfy.ax.pFY(), 0, "", i);
                }
            });
        }
    }

    public void gb(String str) {
        gb(str, false, 0, "", 0, "");
    }

    private void gb(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.pFY(0).executeRewardVideoCallback(TTRewardVideoActivity.this.pFY.we, str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    CJb.ax("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            this.kf = com.bytedance.sdk.openadsdk.core.ixo.gb().pFY();
        }
        if (this.kf != null || bundle == null) {
            return;
        }
        this.kf = bwT;
        bwT = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pFY(boolean z) {
        if (z) {
            lK();
            return;
        }
        if ((1.0d - (((double) this.cHk) / this.pFY.bwT.UF())) * 100.0d >= ZMn.gq().lw(String.valueOf(this.pFY.cHk)).cHk) {
            lK();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final boolean z, boolean z2) {
        if (!z2 && this.lK && this.pFY.LQ.get()) {
            if (ixo.Ofk(this.pFY.pFY)) {
                this.pFY.MW.Ofk();
                return;
            } else if (ixo.LQ(this.pFY.pFY)) {
                this.pFY.lw.ZMn();
                return;
            }
        }
        if (!ZMn.gq().Czi(String.valueOf(this.pFY.cHk))) {
            if (!z2 && this.pFY.LQ.get()) {
                if (ixo.Ofk(this.pFY.pFY)) {
                    this.pFY.MW.Ofk();
                    return;
                } else if (ixo.LQ(this.pFY.pFY)) {
                    this.pFY.lw.ZMn();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                rpe();
                return;
            }
        }
        if (this.Wm.get()) {
            if (this.pFY.LQ.get()) {
                if (ixo.Ofk(this.pFY.pFY)) {
                    this.pFY.MW.Ofk();
                    return;
                } else if (ixo.LQ(this.pFY.pFY)) {
                    this.pFY.lw.ZMn();
                    return;
                }
            }
            if (z) {
                finish();
                return;
            } else {
                rpe();
                return;
            }
        }
        if (ixo.Ofk(this.pFY.pFY) && this.pFY.MW.Is().getVisibility() == 0) {
            this.pFY.MW.Ofk();
            return;
        }
        if (ixo.LQ(this.pFY.pFY) && this.pFY.MW.LQ().getVisibility() == 0) {
            this.pFY.lw.ZMn();
            return;
        }
        this.pFY.CJb.set(true);
        this.pFY.bwT.eo();
        if (z) {
            this.pFY.lw.pn();
        }
        final com.bytedance.sdk.openadsdk.core.widget.pFY pfy = new com.bytedance.sdk.openadsdk.core.widget.pFY(this);
        this.ax.Db = pfy;
        if (z) {
            pfy.gb(ZMn).pFY(CJb).ax(fw);
        } else {
            pfy.gb(YM).pFY(BPf).ax(fw);
        }
        this.ax.Db.gb(new pFY.InterfaceC0278pFY() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void gb() {
                TTRewardVideoActivity.this.pFY.bwT.CJb();
                if (z) {
                    TTRewardVideoActivity.this.pFY.lw.jK(1000);
                }
                pfy.dismiss();
                TTRewardVideoActivity.this.pFY.CJb.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.pFY.InterfaceC0278pFY
            public void pFY() {
                pfy.dismiss();
                TTRewardVideoActivity.this.lK = true;
                TTRewardVideoActivity.this.pFY.CJb.set(false);
                TTRewardVideoActivity.this.pFY.lw.cHk(Integer.MAX_VALUE);
                if (z) {
                    if (ixo.ZMn(TTRewardVideoActivity.this.pFY.pFY)) {
                        if (ixo.Ofk(TTRewardVideoActivity.this.pFY.pFY)) {
                            if (TTRewardVideoActivity.this.pFY.lw.gb()) {
                                TTRewardVideoActivity.this.pFY.lw.gb(5);
                                return;
                            } else {
                                TTRewardVideoActivity.this.pFY.MW.Ofk();
                                return;
                            }
                        }
                        TTRewardVideoActivity.this.pFY.ixo.cHk();
                        if (TTRewardVideoActivity.this.pFY.lw.gb()) {
                            TTRewardVideoActivity.this.pFY.lw.gb(4);
                        }
                        TTRewardVideoActivity.this.finish();
                        return;
                    }
                    if (ixo.cHk(TTRewardVideoActivity.this.pFY.pFY)) {
                        if (ixo.LQ(TTRewardVideoActivity.this.pFY.pFY)) {
                            TTRewardVideoActivity.this.pFY.lw.ZMn();
                            return;
                        } else {
                            TTRewardVideoActivity.this.pFY.ixo.cHk();
                            TTRewardVideoActivity.this.finish();
                            return;
                        }
                    }
                }
                TTRewardVideoActivity.this.rpe();
            }
        }).show();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void gb(@NonNull Intent intent) {
        super.gb(intent);
        this.eo = intent.getStringExtra("media_extra");
        this.ED = intent.getStringExtra("user_id");
    }

    public boolean gb(long j, boolean z) {
        com.bytedance.sdk.openadsdk.gq.Czi czi = new com.bytedance.sdk.openadsdk.gq.Czi();
        czi.gb(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        gbVar.bwT.gb(gbVar.Xia.cHk(), czi);
        ax.gb gbVar2 = new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            boolean gb;

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, int i) {
                pn pnVar;
                if (this.gb) {
                    return;
                }
                this.gb = true;
                TTRewardVideoActivity.this.gq.removeMessages(300);
                TTRewardVideoActivity.this.eo();
                TTRewardVideoActivity.this.lK();
                TTRewardVideoActivity.this.pFY.bwT.gb(j2, j2);
                TTRewardVideoActivity.this.pFY.BPf.set(true);
                if (TTRewardVideoActivity.this.pFY.pFY.HMo() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTRewardVideoActivity.this.pFY;
                    if (gbVar3.ax) {
                        gbVar3.Wm.ax().ax(TTRewardVideoActivity.this.pFY.pFY);
                        kf.pFY();
                    }
                }
                if (TTRewardVideoActivity.this.pFY.pFY.OlL()) {
                    TTRewardVideoActivity.this.pFY.pFY.HzY(1);
                    TTRewardVideoActivity.this.pFY.Xia.ZMn();
                }
                if (TTRewardVideoActivity.this.pFY.pFY.HMo() == 21 && !TTRewardVideoActivity.this.pFY.pFY.pn()) {
                    TTRewardVideoActivity.this.pFY.pFY.gq(true);
                    TTRewardVideoActivity.this.pFY.Xia.ZMn();
                }
                TTRewardVideoActivity.this.pn = (int) (System.currentTimeMillis() / 1000);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity.Is && tTRewardVideoActivity.pFY.lK.Is()) {
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.CJb.gq(TTRewardVideoActivity.this.pFY.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.pFY(TTRewardVideoActivity.this.pFY.pFY) || com.bytedance.sdk.openadsdk.core.model.CJb.jK(TTRewardVideoActivity.this.pFY.pFY)) {
                    TTRewardVideoActivity.this.gb(false, 5);
                    if (!com.bytedance.sdk.openadsdk.core.model.CJb.pFY(TTRewardVideoActivity.this.pFY.pFY) || (pnVar = TTRewardVideoActivity.this.pFY.Kj) == null) {
                        return;
                    }
                    pnVar.gb(0L);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.model.CJb.gb(TTRewardVideoActivity.this.pFY.pFY) && !TTRewardVideoActivity.this.pFY.YM.get()) {
                    TTRewardVideoActivity.this.pFY.gb(true);
                    TTRewardVideoActivity.this.pFY.vA.jK(true);
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = TTRewardVideoActivity.this.pFY;
                if (!gbVar4.ax) {
                    if (gbVar4.pFY.QLD()) {
                        TTRewardVideoActivity.this.pFY.vA.ax();
                        return;
                    }
                    if (!com.bytedance.sdk.openadsdk.core.model.bwT.jK(TTRewardVideoActivity.this.pFY.pFY)) {
                        TTRewardVideoActivity.this.pFY.bwT.gb("skip", true);
                    }
                    TTRewardVideoActivity.this.finish();
                    return;
                }
                if (gbVar4.pFY.QLD()) {
                    TTRewardVideoActivity.this.pFY.vA.ax();
                    return;
                }
                TTRewardVideoActivity.this.gb(false, 5);
                if (com.bytedance.sdk.openadsdk.core.model.bwT.jK(TTRewardVideoActivity.this.pFY.pFY)) {
                    return;
                }
                TTRewardVideoActivity.this.pFY.bwT.gb("skip", true);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void pFY(long j2, int i) {
                TTRewardVideoActivity.this.gq.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.CJb cJb = TTRewardVideoActivity.this.pFY.Xia.kf;
                if (cJb != null) {
                    cJb.LQ();
                }
                if (TTRewardVideoActivity.this.pFY.bwT.cHk()) {
                    TTRewardVideoActivity.this.CJb();
                    return;
                }
                TTRewardVideoActivity.this.pFY.bwT.BPf();
                TTRewardVideoActivity.this.lK();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = tTRewardVideoActivity.pFY;
                if (!gbVar3.ax) {
                    tTRewardVideoActivity.finish();
                    return;
                }
                YM ym = gbVar3.bwT;
                ym.gb(!ym.vA() ? 1 : 0, 2);
                TTRewardVideoActivity.this.gb(false, true, 3);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb() {
                TTRewardVideoActivity.this.gq.removeMessages(300);
                TTRewardVideoActivity.this.eo();
                TTRewardVideoActivity.this.lK();
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = tTRewardVideoActivity.pFY;
                if (gbVar3.ax) {
                    YM ym = gbVar3.bwT;
                    ym.gb(!ym.vA() ? 1 : 0, !TTRewardVideoActivity.this.pFY.bwT.vA() ? 1 : 0);
                    TTRewardVideoActivity.this.gb(false, true, 6);
                } else {
                    tTRewardVideoActivity.finish();
                }
                TTRewardVideoActivity.this.pFY.bwT.BPf();
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTRewardVideoActivity.this.pFY;
                if (!gbVar3.Bn && gbVar3.bwT.cHk()) {
                    TTRewardVideoActivity.this.pFY.bwT.eo();
                }
                if (TTRewardVideoActivity.this.pFY.LQ.get()) {
                    return;
                }
                TTRewardVideoActivity.this.gq.removeMessages(300);
                if (j2 != TTRewardVideoActivity.this.pFY.bwT.Db()) {
                    TTRewardVideoActivity.this.eo();
                }
                TTRewardVideoActivity.this.pFY.bwT.gb(j2, j3);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                long j4 = j2 / 1000;
                double d = j4;
                tTRewardVideoActivity.cHk = (int) (tTRewardVideoActivity.pFY.bwT.UF() - d);
                TTRewardVideoActivity tTRewardVideoActivity2 = TTRewardVideoActivity.this;
                int i = tTRewardVideoActivity2.cHk;
                if (i >= 0) {
                    tTRewardVideoActivity2.pFY.vA.gb(String.valueOf(i), null);
                }
                TTRewardVideoActivity tTRewardVideoActivity3 = TTRewardVideoActivity.this;
                tTRewardVideoActivity3.cHk = (int) (tTRewardVideoActivity3.pFY.bwT.UF() - d);
                int i2 = (int) j4;
                int iZU = TTRewardVideoActivity.this.pFY.pFY.zU();
                boolean z2 = iZU >= 0;
                if ((TTRewardVideoActivity.this.pFY.CJb.get() || TTRewardVideoActivity.this.pFY.Is.get()) && TTRewardVideoActivity.this.pFY.bwT.cHk()) {
                    TTRewardVideoActivity.this.pFY.bwT.eo();
                }
                TTRewardVideoActivity.this.pFY.Xia.jK(i2);
                TTRewardVideoActivity.this.pFY(j2, j3);
                TTRewardVideoActivity tTRewardVideoActivity4 = TTRewardVideoActivity.this;
                if (tTRewardVideoActivity4.cHk > 0) {
                    tTRewardVideoActivity4.pFY.vA.gq(true);
                    if (z2 && i2 >= iZU) {
                        TTRewardVideoActivity.this.pFY.gb(true);
                        TTRewardVideoActivity tTRewardVideoActivity5 = TTRewardVideoActivity.this;
                        tTRewardVideoActivity5.pFY.vA.gb(String.valueOf(tTRewardVideoActivity5.cHk), TTAdDislikeToast.getSkipText());
                        TTRewardVideoActivity.this.pFY.vA.jK(true);
                        return;
                    }
                    TTRewardVideoActivity tTRewardVideoActivity6 = TTRewardVideoActivity.this;
                    tTRewardVideoActivity6.pFY.vA.gb(String.valueOf(tTRewardVideoActivity6.cHk), null);
                }
            }
        };
        this.pFY.bwT.gb(gbVar2);
        com.bytedance.sdk.openadsdk.core.model.CJb cJb = this.pFY.Xia.kf;
        if (cJb != null) {
            cJb.gb(gbVar2);
        }
        boolean zGb = this.pFY.bwT.gb(j, z, null, this.ax);
        if (zGb && !z) {
            this.Db = (int) (System.currentTimeMillis() / 1000);
        }
        return zGb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final boolean z, final int i, final String str, final int i2, final String str2, final int i3) {
        CJb.gb("BVA", "invoke callback onRewardVerify: " + z + ", " + i + ", " + str + ", " + i2 + ", " + str2 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onRewardVerify", z, i, str, i2, str2);
            Is.gb(this.pFY.pFY, z, i3);
        } else {
            UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.gb.jK.gb gbVar = TTRewardVideoActivity.this.kf;
                    if (gbVar != null) {
                        gbVar.gb(z, i, str, i2, str2);
                        Is.gb(TTRewardVideoActivity.this.pFY.pFY, z, i3);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(int i) {
        if (i == 10000) {
            lK();
        }
    }

    public void gb(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.lw == -1) {
            this.lw = Math.min(100, this.pFY.pFY.Cp());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.lw) {
            lK();
        }
    }
}
