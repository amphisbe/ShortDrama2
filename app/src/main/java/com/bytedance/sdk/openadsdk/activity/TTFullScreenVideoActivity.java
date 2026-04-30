package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.gb.gb.gb.gq.ax;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.lK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.kf;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.pn;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.gb.ax.pFY pn;
    private com.bytedance.sdk.openadsdk.gb.ax.pFY Db;
    private boolean kf;

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void BPf() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean bwT() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void gq() {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.pFY
            com.bytedance.sdk.openadsdk.core.model.bwT r0 = r0.pFY
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.bwT.jK(r0)
            r1 = 0
            if (r0 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.pFY
            boolean r2 = r0.ax
            if (r2 != 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            java.lang.String r2 = "X"
            r0.gb(r1, r2)
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            java.lang.String r2 = com.bytedance.sdk.openadsdk.common.TTAdDislikeToast.getSkipText()
            r0.gb(r1, r2)
        L24:
            com.bytedance.sdk.openadsdk.component.reward.gb.gb r0 = r3.pFY
            com.bytedance.sdk.openadsdk.component.reward.gb.Db r0 = r0.vA
            r1 = 1
            r0.jK(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.gq():void");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar == null || bwT.jK(gbVar.pFY)) {
            return;
        }
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = this.pFY.pFY.hZZ();
        if (pfyHZZ == null) {
            com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfy = new com.bykv.vk.openvk.gb.gb.gb.ax.pFY();
            pfy.gb(10.0d);
            this.pFY.pFY.gb(pfy);
        } else if (pfyHZZ.cHk() <= 0.0d) {
            pfyHZZ.gb(10.0d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pFY(boolean z) {
    }

    private boolean pFY(bwT bwt) {
        if (bwt == null) {
            return false;
        }
        return ZMn.gq().BPf(String.valueOf(this.pFY.cHk));
    }

    private void rpe() {
        if (this.Czi) {
            return;
        }
        this.Czi = true;
        CJb.gb("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Db;
        if (pfy != null) {
            pfy.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ED() {
        final View viewLQ = this.pFY.Xia.LQ();
        if (viewLQ != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTFullScreenVideoActivity$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTFullScreenVideoActivity$3_onClick_2f865e131fb3fb8612e640b50ce81baa(view);
                }

                public void safedk_TTFullScreenVideoActivity$3_onClick_2f865e131fb3fb8612e640b50ce81baa(View p0) {
                    if (TTFullScreenVideoActivity.this.pFY.MW.lK() && TTFullScreenVideoActivity.this.pFY.LQ.get()) {
                        boolean zDb = TTFullScreenVideoActivity.this.pFY.nU.Db();
                        TTFullScreenVideoActivity.this.pFY.MW.cHk(zDb);
                        TTFullScreenVideoActivity.this.pFY.Xia.cHk(8);
                        View view = viewLQ;
                        if (view instanceof com.bytedance.sdk.openadsdk.core.jK.gq) {
                            ((com.bytedance.sdk.openadsdk.core.jK.gq) view).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(TTFullScreenVideoActivity.this.pFY.HzY, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.pFY.jnv.sendEmptyMessageDelayed(600, 5000L);
                        if (!bwT.ax(TTFullScreenVideoActivity.this.pFY.pFY)) {
                            return;
                        }
                        if (bwT.ax(TTFullScreenVideoActivity.this.pFY.pFY) && zDb) {
                            return;
                        }
                    }
                    TTFullScreenVideoActivity.this.pFY.MW.rpe();
                    TTFullScreenVideoActivity.this.pFY.nU.Is();
                    TTFullScreenVideoActivity.this.pFY.ixo.cHk();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewLQ.setOnClickListener(onClickListener);
            viewLQ.setTag(viewLQ.getId(), onClickListener);
        }
        this.pFY.vA.gb(new com.bytedance.sdk.openadsdk.component.reward.top.pFY() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view) {
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                com.bytedance.sdk.openadsdk.component.reward.view.gq gqVarGb2;
                if (ixo.cHk(TTFullScreenVideoActivity.this.pFY.pFY) || (ixo.jK(TTFullScreenVideoActivity.this.pFY.pFY) && TTFullScreenVideoActivity.this.pFY.lw.Ofk(com.bytedance.sdk.openadsdk.component.reward.gb.Ofk.pFY))) {
                    if (ixo.LQ(TTFullScreenVideoActivity.this.pFY.pFY)) {
                        TTFullScreenVideoActivity.this.pFY.lw.ZMn();
                        return;
                    }
                    View view2 = viewLQ;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (ixo.Ofk(TTFullScreenVideoActivity.this.pFY.pFY) && (ixo.ZMn(TTFullScreenVideoActivity.this.pFY.pFY) || TTFullScreenVideoActivity.this.pFY.LQ.get())) {
                    if (TTFullScreenVideoActivity.this.pFY.lw.gb()) {
                        TTFullScreenVideoActivity.this.pFY.lw.gb(5);
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.pFY.MW.Ofk();
                        return;
                    }
                }
                if (ixo.ZMn(TTFullScreenVideoActivity.this.pFY.pFY) || (com.bytedance.sdk.openadsdk.core.model.CJb.gb(TTFullScreenVideoActivity.this.pFY.pFY) && !TTFullScreenVideoActivity.this.pFY.YM.get())) {
                    if (!ixo.Ofk(TTFullScreenVideoActivity.this.pFY.pFY) && TTFullScreenVideoActivity.this.pFY.lw.gb()) {
                        TTFullScreenVideoActivity.this.pFY.lw.gb(4);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                kf.gb gbVar = new kf.gb();
                gbVar.pFY(TTFullScreenVideoActivity.this.pFY.bwT.Rct());
                gbVar.gq(TTFullScreenVideoActivity.this.pFY.bwT.lw());
                gbVar.ax(TTFullScreenVideoActivity.this.pFY.bwT.YM());
                gbVar.ax(3);
                gbVar.gq(TTFullScreenVideoActivity.this.pFY.bwT.Wm());
                gbVar.gb(TTFullScreenVideoActivity.this.pFY.bwT.pFY());
                com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(TTFullScreenVideoActivity.this.pFY.bwT.Ofk(), gbVar, TTFullScreenVideoActivity.this.pFY.bwT.jK());
                lK.ax(TTFullScreenVideoActivity.this.pFY.cHk);
                TTFullScreenVideoActivity.this.pFY.bwT.gb("skip", false);
                TTFullScreenVideoActivity.this.pFY.vA.gq(false);
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = TTFullScreenVideoActivity.this.pFY;
                if (!gbVar2.ax || (com.bytedance.sdk.openadsdk.core.model.CJb.ax(gbVar2.pFY) && (gqVarGb2 = TTFullScreenVideoActivity.this.pFY.lK.gb()) != null && gqVarGb2.gq == 0)) {
                    TTFullScreenVideoActivity.this.finish();
                } else {
                    TTFullScreenVideoActivity.this.gb(true, 4);
                }
                bwT bwt = TTFullScreenVideoActivity.this.pFY.pFY;
                if (bwt != null && (gqVarBuU = bwt.BuU()) != null && (gqVarGb = gqVarBuU.gb()) != null) {
                    gqVarGb.cHk(TTFullScreenVideoActivity.this.pFY.bwT.Rct());
                    gqVarGb.jK(TTFullScreenVideoActivity.this.pFY.bwT.Rct());
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(TTFullScreenVideoActivity.this.pFY.pFY, 5);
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
            public void pFY(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.pFY.pst.gb(tTFullScreenVideoActivity.ax);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.pFY
            public void gb(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.pFY.td = !r0.td;
                com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = tTFullScreenVideoActivity.ax;
                if (pfy != null && pfy.gq() != null) {
                    TTFullScreenVideoActivity.this.ax.gq().gb(TTFullScreenVideoActivity.this.pFY.td);
                }
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = TTFullScreenVideoActivity.this.pFY;
                gbVar.bwT.gb(gbVar.td, str);
                if (!ixo.fw(TTFullScreenVideoActivity.this.pFY.pFY) || TTFullScreenVideoActivity.this.pFY.LQ.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = TTFullScreenVideoActivity.this.pFY;
                    gbVar2.MW.jK(gbVar2.td);
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTFullScreenVideoActivity.this.pFY;
                    gbVar3.lw.cHk(gbVar3.td);
                    bwT bwt = TTFullScreenVideoActivity.this.pFY.pFY;
                    if (bwt == null || (gqVarBuU = bwt.BuU()) == null || (gqVarGb = gqVarBuU.gb()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = TTFullScreenVideoActivity.this.pFY;
                    if (gbVar4.td) {
                        gqVarGb.Ofk(gbVar4.bwT.Rct());
                    } else {
                        gqVarGb.id(gbVar4.bwT.Rct());
                    }
                }
            }
        });
    }

    public void ax(int i) {
        int iRuP = this.pFY.pFY.RuP();
        if (!ZMn.gq().jK(String.valueOf(this.pFY.cHk)) || (!bwT.jK(this.pFY.pFY) && !this.pFY.ax)) {
            if (i >= iRuP) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
                if (!gbVar.sNp) {
                    gbVar.gb(true);
                }
                gq();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
        if (!gbVar2.sNp) {
            gbVar2.gb(true);
        }
        if (i > iRuP) {
            gq();
        } else {
            gq(iRuP - i);
            this.pFY.vA.jK(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
        if (this.pFY.pFY.wIH() != 100.0f) {
            this.kf = true;
        }
        lK();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.pFY != null) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("videoForceBreak", this.pFY.pFY);
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
            gbVar.lw.gb(gbVar.Ah);
        }
        try {
            rpe();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        pn = this.Db;
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lK() {
        CJb.gb("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Db;
        if (pfy != null) {
            pfy.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Rct() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.gb.ax.pFY pfy = this.Db;
            if (pfy != null) {
                pfy.gb();
            }
        }
        if (Wm()) {
            this.pFY.lK.Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void cHk() {
        lK();
        this.pFY.pFY.ce();
        this.pFY.pFY.ax(true);
        if (bwT.jK(this.pFY.pFY)) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
            bwT bwt = gbVar.pFY;
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, gbVar.jK, bwt.GZH());
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        pn = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fw() {
        com.bytedance.sdk.openadsdk.component.reward.view.gq gqVarGb;
        super.fw();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (gqVarGb = gbVar.lK.gb()) != null) {
            gqVarGb.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.jK
                public void gb() {
                    TTFullScreenVideoActivity.this.lK();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rpe();
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("recycleRes");
        }
        this.Db = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && pFY(gbVar.pFY) && !gb(this.pFY.pFY)) {
            if (this.kf) {
                this.kf = false;
                finish();
            } else if (this.pFY.MW.nU()) {
                finish();
            }
        }
    }

    private void gb(final String str) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.pFY(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.pFY.we, str);
                } catch (Throwable th) {
                    CJb.ax("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private void gq(int i) {
        this.pFY.vA.gb(null, String.format(com.bytedance.sdk.component.utils.bwT.gb(ZMn.gb(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void gb(@NonNull Intent intent) {
        super.gb(intent);
        this.pFY.Ah = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            this.Db = com.bytedance.sdk.openadsdk.core.ixo.gb().ax();
        }
        if (this.Db != null || bundle == null) {
            return;
        }
        this.Db = pn;
        pn = null;
    }

    public boolean gb(long j, boolean z) {
        com.bytedance.sdk.openadsdk.gq.Czi czi = new com.bytedance.sdk.openadsdk.gq.Czi();
        czi.gb(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy != null && (pfy instanceof com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk)) {
            this.pFY.bwT.gb(((com.bytedance.sdk.openadsdk.component.reward.pFY.Ofk) pfy).OR(), czi);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
            gbVar.bwT.gb(gbVar.Xia.cHk(), czi);
        }
        ax.gb gbVar2 = new ax.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean gb;

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, int i) {
                pn pnVar;
                if (this.gb) {
                    return;
                }
                this.gb = true;
                TTFullScreenVideoActivity.this.gq.removeMessages(300);
                TTFullScreenVideoActivity.this.eo();
                TTFullScreenVideoActivity.this.pFY.bwT.gb(j2, j2);
                TTFullScreenVideoActivity.this.pFY.BPf.set(true);
                if (TTFullScreenVideoActivity.this.pFY.pFY.HMo() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTFullScreenVideoActivity.this.pFY;
                    if (gbVar3.ax) {
                        gbVar3.Wm.ax().ax(TTFullScreenVideoActivity.this.pFY.pFY);
                        com.bytedance.sdk.openadsdk.utils.kf.pFY();
                    }
                }
                if (TTFullScreenVideoActivity.this.pFY.pFY.OlL()) {
                    TTFullScreenVideoActivity.this.pFY.pFY.HzY(1);
                    TTFullScreenVideoActivity.this.pFY.Xia.ZMn();
                }
                if (TTFullScreenVideoActivity.this.pFY.pFY.HMo() == 21 && !TTFullScreenVideoActivity.this.pFY.pFY.pn()) {
                    TTFullScreenVideoActivity.this.pFY.pFY.gq(true);
                    TTFullScreenVideoActivity.this.pFY.Xia.ZMn();
                }
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.Is && tTFullScreenVideoActivity.pFY.lK.Is()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar4 = TTFullScreenVideoActivity.this.pFY;
                if (!gbVar4.ax) {
                    if (gbVar4.pFY.QLD()) {
                        TTFullScreenVideoActivity.this.pFY.vA.ax();
                        return;
                    }
                    if (!bwT.jK(TTFullScreenVideoActivity.this.pFY.pFY)) {
                        TTFullScreenVideoActivity.this.pFY.bwT.gb("skip", true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                if (gbVar4.pFY.QLD()) {
                    TTFullScreenVideoActivity.this.pFY.vA.ax();
                    return;
                }
                TTFullScreenVideoActivity.this.gb(false, 5);
                if (com.bytedance.sdk.openadsdk.core.model.CJb.pFY(TTFullScreenVideoActivity.this.pFY.pFY) && (pnVar = TTFullScreenVideoActivity.this.pFY.Kj) != null) {
                    pnVar.gb(0L);
                }
                if (bwT.jK(TTFullScreenVideoActivity.this.pFY.pFY)) {
                    return;
                }
                TTFullScreenVideoActivity.this.pFY.bwT.gb("skip", true);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void pFY(long j2, int i) {
                TTFullScreenVideoActivity.this.gq.removeMessages(300);
                com.bytedance.sdk.openadsdk.core.model.CJb cJb = TTFullScreenVideoActivity.this.pFY.Xia.kf;
                if (cJb != null) {
                    cJb.LQ();
                }
                if (TTFullScreenVideoActivity.this.pFY.bwT.cHk()) {
                    TTFullScreenVideoActivity.this.CJb();
                    return;
                }
                TTFullScreenVideoActivity.this.pFY.bwT.BPf();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (!tTFullScreenVideoActivity.pFY.ax) {
                    tTFullScreenVideoActivity.finish();
                    return;
                }
                tTFullScreenVideoActivity.gb(false, true, 3);
                YM ym = TTFullScreenVideoActivity.this.pFY.bwT;
                ym.gb(!ym.vA() ? 1 : 0, 2);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb() {
                TTFullScreenVideoActivity.this.gq.removeMessages(300);
                TTFullScreenVideoActivity.this.eo();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = tTFullScreenVideoActivity.pFY;
                if (gbVar3.ax) {
                    YM ym = gbVar3.bwT;
                    ym.gb(!ym.vA() ? 1 : 0, !TTFullScreenVideoActivity.this.pFY.bwT.vA() ? 1 : 0);
                    TTFullScreenVideoActivity.this.gb(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                TTFullScreenVideoActivity.this.pFY.bwT.BPf();
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
            public void gb(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar3 = TTFullScreenVideoActivity.this.pFY;
                if (!gbVar3.Bn && gbVar3.bwT.cHk()) {
                    TTFullScreenVideoActivity.this.pFY.bwT.eo();
                }
                if (TTFullScreenVideoActivity.this.pFY.LQ.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.gq.removeMessages(300);
                if (j2 != TTFullScreenVideoActivity.this.pFY.bwT.Db()) {
                    TTFullScreenVideoActivity.this.eo();
                }
                TTFullScreenVideoActivity.this.pFY.bwT.gb(j2, j3);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j4 = j2 / 1000;
                tTFullScreenVideoActivity.cHk = (int) (tTFullScreenVideoActivity.pFY.bwT.UF() - j4);
                int i = (int) j4;
                if ((TTFullScreenVideoActivity.this.pFY.CJb.get() || TTFullScreenVideoActivity.this.pFY.Is.get()) && TTFullScreenVideoActivity.this.pFY.bwT.cHk()) {
                    TTFullScreenVideoActivity.this.pFY.bwT.eo();
                }
                TTFullScreenVideoActivity.this.ax(i);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i2 = tTFullScreenVideoActivity2.cHk;
                if (i2 >= 0) {
                    tTFullScreenVideoActivity2.pFY.vA.gb(String.valueOf(i2), null);
                }
            }
        };
        this.pFY.bwT.gb(gbVar2);
        com.bytedance.sdk.openadsdk.core.model.CJb cJb = this.pFY.Xia.kf;
        if (cJb != null) {
            cJb.gb(gbVar2);
        }
        return this.pFY.bwT.gb(j, z, null, this.ax);
    }

    private boolean gb(bwT bwt) {
        return bwt == null || bwt.wIH() == 100.0f;
    }
}
