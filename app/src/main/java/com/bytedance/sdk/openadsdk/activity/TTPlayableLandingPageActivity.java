package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.CJb.Czi;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.OR;
import com.bytedance.sdk.openadsdk.core.Xia;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.widget.LQ;
import com.bytedance.sdk.openadsdk.gq.Rct;
import com.bytedance.sdk.openadsdk.gq.ax;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.facebook.share.internal.ShareConstants;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements rpe.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY, com.bytedance.sdk.openadsdk.core.pFY.gq {
    private static final Czi.gb Dy = new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
    };
    private nU BPf;
    private int CJb;
    private com.bytedance.sdk.openadsdk.core.jK.gq Db;
    private String ED;
    private com.bytedance.sdk.openadsdk.core.jK.gq Is;
    private Rct Lb;
    private com.bytedance.sdk.openadsdk.CJb.gb.gb QLD;
    private com.bytedance.sdk.openadsdk.core.jK.gq Rct;
    private ILoader UF;
    private bwT Wm;
    private String YM;
    private String ZMn;
    private com.bytedance.sdk.component.id.cHk cHk;
    private String eo;
    private nU fw;
    OR gb;
    private com.bytedance.sdk.openadsdk.gq.gq.jK iwK;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk ixo;
    private boolean jnv;
    private LQ kf;
    private boolean lK;
    TTAdDislikeToast pFY;
    private Context pn;
    private String pst;
    private boolean rpe;
    private com.bytedance.sdk.openadsdk.CJb.Ofk vA;
    private boolean Czi = true;
    private boolean id = false;
    private boolean LQ = true;
    final AtomicBoolean ax = new AtomicBoolean(false);
    private final String bwT = "embeded_ad";
    private final rpe lw = new rpe(Looper.getMainLooper(), this);
    private final AtomicBoolean OR = new AtomicBoolean(false);
    private final AtomicInteger oD = new AtomicInteger(0);
    private final AtomicInteger MW = new AtomicInteger(0);
    private final AtomicInteger nU = new AtomicInteger(0);
    private boolean Xia = false;
    int gq = -1;
    protected com.bytedance.sdk.openadsdk.Rct.jK jK = new com.bytedance.sdk.openadsdk.Rct.jK() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.Rct.jK
        public void gb() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && ixo.pn(TTPlayableLandingPageActivity.this.Wm) && ixo.kf(TTPlayableLandingPageActivity.this.Wm)) {
                TTPlayableLandingPageActivity.this.lw.removeMessages(2);
                TTPlayableLandingPageActivity.this.lw.sendMessage(TTPlayableLandingPageActivity.this.gb(1, 0));
            }
        }
    };
    private int HzY = 1;

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void BPf() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Czi() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Is() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void YM() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void ZMn() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void e_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void f_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gq(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void id() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public List<bwT> ixo() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public View kf() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!pn.jK()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            ZMn.pFY(this);
            jK();
        } catch (Throwable unused) {
        }
        pFY(bundle);
        bwT bwt = this.Wm;
        if (bwt == null) {
            return;
        }
        this.jnv = bwt.ksd();
        int iYM = ixo.YM(this.Wm);
        if (iYM == 0) {
            setRequestedOrientation(14);
        } else if (iYM == 1) {
            setRequestedOrientation(1);
        } else if (iYM == 2) {
            setRequestedOrientation(0);
            this.HzY = 2;
        }
        this.pn = this;
        try {
            setContentView(Rct());
            CJb();
            Db();
            Wm();
            this.QLD.gb(this);
            this.QLD.gb(false, (com.bytedance.sdk.openadsdk.Rct.cHk) null);
            fw();
            ax.gb.gb(SystemClock.elapsedRealtime() - jElapsedRealtime, this.Wm, "embeded_ad", this.UF, this.pst);
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.QLD;
            if (gbVar != null) {
                gbVar.gb();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pFY(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pn() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void vA() {
    }

    private void CJb() {
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = this.Is;
        if (gqVar != null) {
            gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTPlayableLandingPageActivity$2_onClick_e9e7a863d3f9c18cd26e77a33b62c341(view);
                }

                public void safedk_TTPlayableLandingPageActivity$2_onClick_e9e7a863d3f9c18cd26e77a33b62c341(View p0) {
                    if (TTPlayableLandingPageActivity.this.iwK != null) {
                        TTPlayableLandingPageActivity.this.iwK.Ofk();
                    }
                    TTPlayableLandingPageActivity.this.lw.sendMessage(TTPlayableLandingPageActivity.this.gb(4, 0));
                    TTPlayableLandingPageActivity.this.gb("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = this.Rct;
        if (gqVar2 != null) {
            gqVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTPlayableLandingPageActivity$3_onClick_3ea26895309c16e9185af3fa35f2af8a(view);
                }

                public void safedk_TTPlayableLandingPageActivity$3_onClick_3ea26895309c16e9185af3fa35f2af8a(View p0) {
                    TTPlayableLandingPageActivity.this.ax();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar3 = this.Db;
        if (gqVar3 != null) {
            gqVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/activity/TTPlayableLandingPageActivity$4;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_TTPlayableLandingPageActivity$4_onClick_d18901dd313cf4399b61c94a6754d559(view);
                }

                public void safedk_TTPlayableLandingPageActivity$4_onClick_d18901dd313cf4399b61c94a6754d559(View p0) {
                    TTPlayableLandingPageActivity.this.Xia = !r2.Xia;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.cHk(tTPlayableLandingPageActivity.Xia);
                    if (TTPlayableLandingPageActivity.this.vA != null) {
                        TTPlayableLandingPageActivity.this.vA.gb(TTPlayableLandingPageActivity.this.Xia);
                    }
                }
            });
        }
    }

    private void Db() {
        if (this.Wm.Kq() == 4) {
            this.ixo = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(this.pn, "interaction");
        }
    }

    private void ED() {
        TTAdDislikeToast tTAdDislikeToast = this.pFY;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private View Rct() {
        com.bytedance.sdk.openadsdk.core.jK.ax axVar = new com.bytedance.sdk.openadsdk.core.jK.ax(this);
        axVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.QLD = new com.bytedance.sdk.openadsdk.CJb.gb.gb(this.pn, this.Wm, this.HzY, this.Xia, axVar, true);
        int iPFY = Lb.pFY(this, 5.0f);
        this.Db = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Lb.pFY(this, 28.0f), Lb.pFY(this, 28.0f));
        layoutParams.rightMargin = Lb.pFY(this, 56.0f);
        layoutParams.topMargin = Lb.pFY(this, 20.0f);
        layoutParams.gravity = 8388661;
        this.Db.setLayoutParams(layoutParams);
        this.Db.setPadding(iPFY, iPFY, iPFY, iPFY);
        this.Db.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = this.Db;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gqVar.setScaleType(scaleType);
        this.Db.setImageDrawable(Is.gb(this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar2 = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
        this.Rct = gqVar2;
        gqVar2.setPadding(iPFY, iPFY, iPFY, iPFY);
        this.Rct.setScaleType(scaleType);
        this.Rct.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        this.Rct.setImageResource(com.bytedance.sdk.component.utils.bwT.gq(ZMn.gb(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Lb.pFY(this, 28.0f), Lb.pFY(this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = Lb.pFY(this, 16.0f);
        layoutParams2.topMargin = Lb.pFY(this, 20.0f);
        this.Rct.setLayoutParams(layoutParams2);
        this.Is = new com.bytedance.sdk.openadsdk.core.jK.gq(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(Lb.pFY(this, 28.0f), Lb.pFY(this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = Lb.pFY(this, 20.0f);
        layoutParams3.leftMargin = Lb.pFY(this, 16.0f);
        this.Is.setLayoutParams(layoutParams3);
        this.Is.setPadding(iPFY, iPFY, iPFY, iPFY);
        this.Is.setScaleType(ImageView.ScaleType.FIT_XY);
        this.Is.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        this.Is.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this, "tt_white_lefterbackicon_titlebar"));
        this.Is.setVisibility(0);
        axVar.addView(this.Db);
        axVar.addView(this.Rct);
        axVar.addView(this.Is);
        return axVar;
    }

    private void Wm() {
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.core.pFY.gb(this, this.Wm, "embeded_ad", this.CJb) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.pFY.gb, com.bytedance.sdk.openadsdk.core.pFY.pFY, com.bytedance.sdk.openadsdk.core.pFY.ax
            public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                bwT bwt = ((com.bytedance.sdk.openadsdk.core.pFY.pFY) this).cHk;
                if (bwt == null || bwt.tR() != 1 || z) {
                    super.gb(view, f, f2, f3, f4, sparseArray, z);
                    TTPlayableLandingPageActivity.this.lw();
                    TTPlayableLandingPageActivity.this.lK = true;
                    TTPlayableLandingPageActivity.this.rpe = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.eo);
                    } catch (JSONException e) {
                        CJb.gb("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(TTPlayableLandingPageActivity.this.Wm, ((com.bytedance.sdk.openadsdk.core.pFY.pFY) this).Czi, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        gbVar.gb(this.ixo);
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar2 = this.QLD;
        if (gbVar2 != null) {
            gbVar2.gb(gbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bwT() {
        TTAdDislikeToast tTAdDislikeToast = this.pFY;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void fw() {
        int i = ZMn.gq().lw(String.valueOf(this.Wm.ItR())).ZMn;
        if (i >= 0) {
            this.lw.sendEmptyMessageDelayed(1, ((long) i) * 1000);
        } else {
            Lb.gb((View) this.Is, 0);
        }
    }

    public void cHk(boolean z) {
        try {
            this.Xia = z;
            this.Db.setImageDrawable(z ? Is.gb(this.pn, "tt_mute_wrapper") : Is.gb(this.pn, "tt_unmute_wrapper"));
            com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.vA;
            if (ofk != null) {
                ofk.gb(z);
            }
            com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.QLD;
            if (gbVar != null) {
                gbVar.gb(z);
            }
        } catch (Exception e) {
            CJb.ax("TTPWPActivity", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.pFY.gq
    public void jK(boolean z) {
        com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk;
        this.lK = true;
        this.rpe = z;
        if (!z) {
            try {
                Toast.makeText(this.pn, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.rpe || (chk = this.ixo) == null) {
            return;
        }
        chk.ax(this.Wm);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iGb = this.Wm != null ? com.bytedance.sdk.openadsdk.core.ixo.gb().gb(this.Wm) : -1;
            this.gq = iGb;
            bundle.putInt("meta_index", iGb);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    private void eo() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.Ofk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lw() {
        com.bytedance.sdk.openadsdk.core.ixo.gb().pFY(this.Wm);
    }

    public void ax() {
        if (this.Wm == null || isFinishing()) {
            return;
        }
        if (this.ax.get()) {
            ED();
            return;
        }
        if (this.gb == null) {
            gq();
        }
        this.gb.gb(new OR.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.OR.gb
            public void gb() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.OR.gb
            public void gb(int i, String str) {
                if (TTPlayableLandingPageActivity.this.ax.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.ax.set(true);
                TTPlayableLandingPageActivity.this.bwT();
            }
        });
        OR or = this.gb;
        if (or != null) {
            or.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(String str, JSONObject jSONObject) {
    }

    public void gq() {
        TTPlayableLandingPageActivity tTPlayableLandingPageActivity;
        bwT bwt = this.Wm;
        if (bwt != null) {
            tTPlayableLandingPageActivity = this;
            tTPlayableLandingPageActivity.gb = new com.bytedance.sdk.openadsdk.ax.ax(tTPlayableLandingPageActivity, bwt.Ii(), this.Wm.lka(), "", this.Wm);
        } else {
            tTPlayableLandingPageActivity = this;
        }
        if (tTPlayableLandingPageActivity.pFY == null) {
            tTPlayableLandingPageActivity.pFY = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(tTPlayableLandingPageActivity.pFY);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        eo();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.ixo.gb().ax(this.Wm);
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.QLD;
        if (gbVar != null) {
            gbVar.gq();
        }
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.gb(true);
            this.iwK.Rct();
        }
        this.lw.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.pst)) {
            ax.gb.gb(this.MW.get(), this.oD.get(), this.Wm);
        }
        com.bytedance.sdk.openadsdk.Czi.pFY.gb().gb(this.UF);
        com.bytedance.sdk.component.id.cHk chk = this.cHk;
        if (chk != null) {
            Xia.gb(chk.getWebView());
            this.cHk.YM();
        }
        this.cHk = null;
        nU nUVar = this.fw;
        if (nUVar != null) {
            nUVar.Rct();
        }
        nU nUVar2 = this.BPf;
        if (nUVar2 != null) {
            nUVar2.Rct();
        }
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.vA;
        if (ofk != null) {
            ofk.UF();
        }
        Rct rct = this.Lb;
        if (rct != null) {
            rct.gq(true);
        }
        OR or = this.gb;
        if (or != null) {
            or.pFY();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        nU nUVar = this.fw;
        if (nUVar != null) {
            nUVar.pFY(false);
        }
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.vA;
        if (ofk != null) {
            ofk.gb(true);
            this.vA.ax(false);
        }
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.QLD;
        if (gbVar != null) {
            gbVar.ax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        boolean z;
        super.onResume();
        nU nUVar = this.fw;
        if (nUVar != null) {
            nUVar.Is();
            com.bytedance.sdk.component.id.cHk chk = this.cHk;
            if (chk != null) {
                nU nUVar2 = this.fw;
                if (chk.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                nUVar2.pFY(z);
            }
        }
        nU nUVar3 = this.BPf;
        if (nUVar3 != null) {
            nUVar3.Is();
        }
        com.bytedance.sdk.openadsdk.CJb.Ofk ofk = this.vA;
        if (ofk != null) {
            ofk.ax(true);
        }
        Rct rct = this.Lb;
        if (rct != null) {
            rct.Czi();
        }
        if (DeviceUtils.Czi() == 0) {
            this.Xia = true;
        }
        cHk(this.Xia);
        com.bytedance.sdk.openadsdk.CJb.gb.gb gbVar = this.QLD;
        if (gbVar != null) {
            gbVar.pFY();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.gq >= 0) {
            com.bytedance.sdk.openadsdk.core.ixo.gb().ax(this.gq);
            this.gq = -1;
        }
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.LQ();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.gq.gq.jK jKVar = this.iwK;
        if (jKVar != null) {
            jKVar.id();
        }
        Rct rct = this.Lb;
        if (rct != null) {
            rct.Ofk();
        }
    }

    private void pFY(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
                this.eo = intent.getStringExtra("url");
                this.CJb = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
                this.lK = intent.getBooleanExtra("ad_pending_download", false);
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.Wm = com.bytedance.sdk.openadsdk.core.pFY.gb(PangleNetworkBridge.jsonObjectInit(stringExtra));
                    } catch (Exception e) {
                        CJb.gb("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.YM = intent.getStringExtra("adid");
                this.ZMn = intent.getStringExtra("log_extra");
                this.pst = intent.getStringExtra("gecko_id");
                this.ED = intent.getStringExtra("web_title");
            } else {
                bwT bwtGb = com.bytedance.sdk.openadsdk.core.ixo.gb().gb(com.bytedance.sdk.openadsdk.core.ixo.gb(intent));
                this.Wm = bwtGb;
                if (bwtGb != null) {
                    this.eo = bwtGb.Ofk();
                    this.CJb = this.Wm.LQ();
                    this.lK = this.Wm.Rct();
                    this.YM = this.Wm.yP();
                    this.ZMn = this.Wm.Ii();
                    this.pst = this.Wm.GUg();
                    this.ED = this.Wm.Aqy();
                }
            }
        }
        if (bundle != null) {
            try {
                bwT bwtGb2 = com.bytedance.sdk.openadsdk.core.ixo.gb().gb(bundle.getInt("meta_index", -1));
                this.Wm = bwtGb2;
                if (bwtGb2 != null) {
                    this.YM = bwtGb2.yP();
                    this.ZMn = this.Wm.Ii();
                    this.pst = this.Wm.GUg();
                    this.ED = this.Wm.Aqy();
                    this.eo = this.Wm.Ofk();
                    this.CJb = this.Wm.LQ();
                    this.lK = this.Wm.Rct();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.Wm == null) {
            finish();
            return;
        }
        try {
            this.Xia = ZMn.gq().YM(this.Wm.MIe().getCodeId());
        } catch (Throwable th) {
            CJb.ax("TTPWPActivity", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean gb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public boolean gb(long j, boolean z) {
        return false;
    }

    public void jK() {
        Lb.gb((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTPlayableLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Lb.gb((Activity) TTPlayableLandingPageActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        CJb.ax("TTPWPActivity", e.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message gb(int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i;
        if (i == 3) {
            messageObtain.arg2 = i2;
        }
        return messageObtain;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void cHk() {
        lw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), this.Wm, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        int i = message.what;
        if (i == 1) {
            Lb.gb((View) this.Is, 0);
            return;
        }
        if (i != 2) {
            return;
        }
        LQ lq = this.kf;
        if (lq == null || !lq.gq()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i2 = message.arg2;
                if (i2 != 0) {
                    jSONObject.put("remove_loading_page_reason", i2);
                }
                jSONObject.put("playable_url", this.eo);
                LQ lq2 = this.kf;
                jSONObject.put("duration", lq2 != null ? lq2.getDisplayDuration() : 0L);
            } catch (JSONException e) {
                CJb.gb("TTPWPActivity", "handleMsg json error", e);
            }
            com.bytedance.sdk.openadsdk.gq.ax.pFY(this.Wm, "embeded_ad", "remove_loading_page", jSONObject);
            this.lw.removeMessages(2);
            LQ lq3 = this.kf;
            if (lq3 != null) {
                lq3.ax();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        eo();
    }
}
