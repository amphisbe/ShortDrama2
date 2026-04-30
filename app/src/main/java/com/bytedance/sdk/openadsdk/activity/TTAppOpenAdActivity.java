package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Wm.pFY.jK;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.kf;
import com.bytedance.sdk.openadsdk.core.Db.gq.gb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.ixo;
import com.bytedance.sdk.openadsdk.core.lK;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements rpe.gb, gb.InterfaceC0249gb {
    private static com.bytedance.sdk.openadsdk.gb.gq.pFY id;
    private boolean BPf;
    private int CJb;
    private TTAdDislikeToast Db;
    private bwT ED;
    private com.bytedance.sdk.openadsdk.component.cHk.pFY Is;
    private boolean OR;
    private kf Rct;
    private com.bytedance.sdk.openadsdk.gb.gq.pFY Wm;
    private com.bytedance.sdk.openadsdk.gq.Czi YM;
    private float ZMn;
    private IListenerManager bwT;
    private String eo;
    private float fw;
    private FrameLayout ixo;
    private int lK;
    private AdSlot oD;
    private com.bytedance.sdk.openadsdk.component.ax pst;
    private int rpe;
    protected final AtomicBoolean gb = new AtomicBoolean(false);
    protected final rpe pFY = new rpe(Looper.getMainLooper(), this);
    final AtomicBoolean ax = new AtomicBoolean(false);
    final AtomicBoolean gq = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.Ofk.gb LQ = new com.bytedance.sdk.openadsdk.component.Ofk.gb();
    protected boolean jK = false;
    private final AtomicBoolean pn = new AtomicBoolean(false);
    private Xia kf = Xia.ax();
    private final AtomicBoolean lw = new AtomicBoolean(false);
    long cHk = 0;
    private volatile boolean MW = false;
    int Czi = -1;
    private final com.bytedance.sdk.openadsdk.component.gb nU = new com.bytedance.sdk.openadsdk.component.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
        public void gb() {
            TTAppOpenAdActivity.this.lw();
            TTAppOpenAdActivity.this.bwT();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
        public void pFY(long j, int i) {
            com.bytedance.sdk.openadsdk.component.Ofk.ax axVarCzi;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append("]");
            if (TTAppOpenAdActivity.this.pst != null && (axVarCzi = TTAppOpenAdActivity.this.pst.Czi()) != null) {
                TTAppOpenAdActivity.this.lw();
                axVarCzi.gb(true);
            }
            TTAppOpenAdActivity.this.bwT();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb
        public void ax() {
            TTAppOpenAdActivity.this.Ofk();
            TTAppOpenAdActivity.this.kf.jK();
            TTAppOpenAdActivity.this.CJb();
            if (TTAppOpenAdActivity.this.BPf) {
                TTAppOpenAdActivity.this.pn();
            }
            if (TTAppOpenAdActivity.this.pst.Czi() == null || TTAppOpenAdActivity.this.pst.Czi().pFY() == null) {
                return;
            }
            TTAppOpenAdActivity.this.pst.Czi().pFY().gb(TTAppOpenAdActivity.this);
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb
        public void gq() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb
        public void jK() {
            TTAppOpenAdActivity.this.ED();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bykv.vk.openvk.gb.gb.gb.gq.ax.gb
        public void gb(long j, long j2) {
            TTAppOpenAdActivity.this.LQ.pFY(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.jK && tTAppOpenAdActivity.pst != null && TTAppOpenAdActivity.this.pst.Czi() != null && TTAppOpenAdActivity.this.pst.Czi().jK()) {
                TTAppOpenAdActivity.this.pst.Czi().Ofk();
            }
            TTAppOpenAdActivity.this.kf();
            if (TTAppOpenAdActivity.this.pst instanceof com.bytedance.sdk.openadsdk.component.pFY) {
                ((com.bytedance.sdk.openadsdk.component.pFY) TTAppOpenAdActivity.this.pst).gb(j, j2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bytedance.sdk.openadsdk.component.cHk.gb
        public void pFY(View view) {
            TTAppOpenAdActivity.this.ax();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bytedance.sdk.openadsdk.component.cHk.gb
        public void pFY() {
            TTAppOpenAdActivity.this.MW = true;
            if (com.bytedance.sdk.openadsdk.eo.gb.gb("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.id();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bytedance.sdk.openadsdk.component.cHk.gb
        public void gb(View view) {
            TTAppOpenAdActivity.this.Wm();
        }

        @Override // com.bytedance.sdk.openadsdk.component.gb, com.bytedance.sdk.openadsdk.component.cHk.gb
        public void gb(int i, boolean z) {
            if (TTAppOpenAdActivity.this.pst != null) {
                TTAppOpenAdActivity.this.pst.gb(i, z);
            }
        }
    };
    private final Runnable vA = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
            com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
            if (TTAppOpenAdActivity.this.pn.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.ED != null && (gqVarBuU = TTAppOpenAdActivity.this.ED.BuU()) != null && (gqVarGb = gqVarBuU.gb()) != null) {
                gqVarGb.gb(0L);
            }
            TTAppOpenAdActivity.this.YM = new com.bytedance.sdk.openadsdk.gq.Czi();
            TTAppOpenAdActivity.this.YM.gb(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.kf.jK();
            if (TTAppOpenAdActivity.this.Is != null) {
                TTAppOpenAdActivity.this.Is.pFY();
            }
            if (TTAppOpenAdActivity.this.pst != null) {
                TTAppOpenAdActivity.this.pst.jK();
            }
            TTAppOpenAdActivity.this.eo();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (viewFindViewById != null) {
                try {
                    jSONObject.put("width", viewFindViewById.getWidth());
                    jSONObject.put("height", viewFindViewById.getHeight());
                    jSONObject.put("alpha", viewFindViewById.getAlpha());
                } catch (JSONException unused) {
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.lK);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.BPf ? "video_normal_ad" : "image_normal_ad");
            if (com.bytedance.sdk.openadsdk.component.id.Ofk.ax() == null) {
                jSONObject2.put("appicon_acquirefail", "1");
            }
            if (TTAppOpenAdActivity.this.OR || TTAppOpenAdActivity.this.ED.TTY()) {
                jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.BPf());
                TTAppOpenAdActivity.this.gb(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.ED.lw() ? 1 : 0);
            com.bytedance.sdk.openadsdk.gq.ax.gb(TTAppOpenAdActivity.this.ED, "open_ad", jSONObject2);
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.ED, new jK.gb(TTAppOpenAdActivity.this.BPf()));
            com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(TTAppOpenAdActivity.this.ED);
            TTAppOpenAdActivity.this.pn.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean gb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ZMn.pFY(getApplicationContext());
        if (!pFY(bundle)) {
            finish();
            return;
        }
        if (!pn.jK()) {
            finish();
            return;
        }
        if (bundle != null) {
            com.bytedance.sdk.openadsdk.gq.ax.jK(this.ED, "open_ad", (JSONObject) null);
        }
        this.BPf = bwT.jK(this.ED);
        new StringBuilder("onCreate: isVideo is ").append(this.BPf);
        if (this.BPf) {
            this.LQ.gb((float) this.ED.hZZ().cHk());
        } else {
            this.LQ.gb(ZMn.gq().ED(String.valueOf(this.CJb)));
        }
        com.bytedance.sdk.openadsdk.component.cHk.pFY pfy = new com.bytedance.sdk.openadsdk.component.cHk.pFY(this.LQ);
        this.Is = pfy;
        pfy.gb(this.nU);
        LQ();
        FrameLayout frameLayout = new FrameLayout(this);
        this.ixo = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.ixo);
            this.ixo.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instruction units count: 215
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List boundingRects;
                            try {
                                DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                                if (displayCutout != null && (boundingRects = displayCutout.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            com.bytedance.sdk.openadsdk.kf.ax.pFY();
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int BPf() {
        if (this.ED.TTY()) {
            return 5;
        }
        if (this.OR) {
            return this.pst.gq();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void CJb() {
        if (this.pn.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.vA);
        } catch (Throwable unused) {
            finish();
        }
    }

    private void Db() {
        if (this.Rct == null) {
            kf kfVar = new kf(this, this.ED);
            this.Rct = kfVar;
            kfVar.setDislikeSource("video_player");
            this.Rct.setCallback(new kf.gb() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void gb(View view) {
                    TTAppOpenAdActivity.this.ax.set(true);
                    TTAppOpenAdActivity.this.jK();
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(TTAppOpenAdActivity.this.ED, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void pFY(View view) {
                    TTAppOpenAdActivity.this.ax.set(false);
                    TTAppOpenAdActivity.this.gq();
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(TTAppOpenAdActivity.this.ED, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kf.gb
                public void gb(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.gq.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.gq.set(true);
                    TTAppOpenAdActivity.this.ZMn();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.Rct);
        if (this.Db == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.Db = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ED() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.gb.gq.pFY pfy = this.Wm;
            if (pfy != null) {
                pfy.onAdClicked();
            }
        }
        if (Db.Bt().bwT(String.valueOf(this.CJb))) {
            this.lw.set(true);
        }
    }

    private void Is() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.rpe);
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    Rct();
                } catch (Throwable th) {
                    CJb.ax("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                Rct();
            }
        }
        Pair<Integer, Integer> pairIs = Lb.Is(getApplicationContext());
        if (this.rpe == 2) {
            iMin = Math.max(((Integer) pairIs.first).intValue(), ((Integer) pairIs.second).intValue());
            iMax = Math.min(((Integer) pairIs.first).intValue(), ((Integer) pairIs.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairIs.first).intValue(), ((Integer) pairIs.second).intValue());
            iMax = Math.max(((Integer) pairIs.first).intValue(), ((Integer) pairIs.second).intValue());
        }
        this.ZMn = iMax;
        this.fw = iMin;
        float fGb = Lb.gb();
        if (Lb.ax((Activity) this)) {
            int i2 = this.rpe;
            if (i2 == 1) {
                this.ZMn -= fGb;
            } else if (i2 == 2) {
                this.fw -= fGb;
            }
        }
        com.bytedance.sdk.openadsdk.component.ax axVar = this.pst;
        if (axVar != null) {
            axVar.gb(this.fw, this.ZMn);
        }
    }

    private void LQ() {
        if (26 != Build.VERSION.SDK_INT) {
            this.rpe = this.ED.Rnz();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.rpe = 1;
        } else {
            this.rpe = 2;
        }
        Is();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        bwT bwt = this.ED;
        int iEo = (bwt == null || bwt.gb() < 0) ? ZMn.gq().eo(String.valueOf(this.CJb)) : this.ED.gb();
        this.Is.gb(this.LQ.pFY());
        this.Is.pFY(iEo);
    }

    private void Rct() {
        if (this.rpe != 2) {
            setRequestedOrientation(1);
        } else if (Czi()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.rpe == 2 || !Lb.ax((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wm() {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.openadsdk.component.ax axVar;
        lK.ax(this.CJb);
        bwT();
        if (this.BPf && (axVar = this.pst) != null && axVar.Czi() != null) {
            lw();
            this.pst.Czi().gb(4);
        }
        com.bytedance.sdk.openadsdk.component.gq.gb.gb(this.ED, (int) this.LQ.ax(), this.Is.gb(), this.LQ.pFY());
        bwT bwt = this.ED;
        if (bwt != null && (gqVarBuU = bwt.BuU()) != null && (gqVarGb = gqVarBuU.gb()) != null) {
            com.bytedance.sdk.openadsdk.component.ax axVar2 = this.pst;
            long jDb = (axVar2 == null || axVar2.Czi() == null) ? 0L : this.pst.Czi().Db();
            gqVarGb.cHk(jDb);
            gqVarGb.jK(jDb);
        }
        finish();
    }

    private void YM() {
        this.Db.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZMn() {
        this.Db.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bwT() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.gq.pFY pfy = this.Wm;
        if (pfy != null) {
            pfy.pFY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eo() {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.gq.pFY pfy = this.Wm;
        if (pfy != null) {
            pfy.gb();
        }
    }

    private void fw() {
        if (ZMn.gq().CJb(String.valueOf(this.CJb)) == 1) {
            if (this.LQ.ax() >= ((long) ZMn.gq().eo(String.valueOf(this.CJb))) * 1000) {
                Wm();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id() {
        CJb.gb("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.gb.gq.pFY pfy = this.Wm;
        if (pfy != null) {
            pfy.ax();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kf() {
        if (!this.BPf || this.ED.lw()) {
            return;
        }
        this.pFY.removeMessages(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lw() {
        bwT bwt;
        try {
            if (this.Is == null || (bwt = this.ED) == null || bwt.Rs() == null) {
                return;
            }
            int iPFY = this.ED.Rs().pFY();
            if (iPFY == 1 || iPFY == 2) {
                this.Is.gb(iPFY, this.ED.Rs().gb(), false);
                com.bytedance.sdk.openadsdk.component.ax axVar = this.pst;
                if (axVar == null || axVar.Czi() == null) {
                    return;
                }
                this.pst.Czi().pFY().gb(this.LQ.gb());
                this.pst.Czi().pFY().gb(1.0f);
            }
        } catch (Throwable th) {
            CJb.ax("TTAppOpenAdActivity", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pn() {
        if (!this.BPf || this.ED.lw() || this.MW) {
            return;
        }
        this.pFY.sendEmptyMessageDelayed(100, 5000L);
    }

    public boolean Czi() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e) {
            CJb.ax("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    public void ax() {
        if (isFinishing()) {
            return;
        }
        if (this.gq.get()) {
            YM();
            return;
        }
        if (this.Rct == null) {
            try {
                Db();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        kf kfVar = this.Rct;
        if (kfVar != null) {
            kfVar.gb();
        }
    }

    public IListenerManager cHk() {
        if (this.bwT == null) {
            this.bwT = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().gb(7));
        }
        return this.bwT;
    }

    public void gq() {
        if (this.ax.get()) {
            return;
        }
        if (this.BPf) {
            com.bytedance.sdk.openadsdk.component.ax axVar = this.pst;
            if (axVar != null && axVar.Czi() != null && this.pst.Czi().cHk()) {
                this.pst.Czi().Is();
            }
            pn();
        }
        com.bytedance.sdk.openadsdk.component.cHk.pFY pfy = this.Is;
        if (pfy != null) {
            pfy.ax();
        }
    }

    public void jK() {
        if (this.BPf) {
            com.bytedance.sdk.openadsdk.component.ax axVar = this.pst;
            if (axVar != null && axVar.Czi() != null && this.pst.Czi().jK()) {
                this.pst.Czi().Ofk();
            }
            kf();
        }
        com.bytedance.sdk.openadsdk.component.cHk.pFY pfy = this.Is;
        if (pfy != null) {
            pfy.gq();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iGb = this.ED != null ? ixo.gb().gb(this.ED) : -1;
            this.Czi = iGb;
            bundle.putInt("meta_index", iGb);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.eo);
            bundle.putInt("ad_source", this.lK);
            bundle.putLong("start_show_time", this.cHk);
        } catch (Throwable th) {
            CJb.ax("TTAppOpenAdActivity", th.getMessage());
        }
        id = this.Wm;
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Lb.gb((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Lb.gb((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        CJb.ax("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        fw();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.ED != null) {
            com.bytedance.sdk.openadsdk.cHk.pFY.gb().gb("videoForceBreak", this.ED);
        }
        this.pFY.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.cHk.pFY pfy = this.Is;
        if (pfy != null) {
            pfy.jK();
        }
        com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.ED);
        com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY(this.ED);
        if (this.BPf) {
            com.bytedance.sdk.openadsdk.component.gq.gb.gb(this.ED, this.LQ.ax(), this.LQ.pFY(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.gq.gb.gb(this.ED, -1L, this.LQ.pFY(), false);
        }
        if (this.kf.cHk() && this.pn.get()) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(String.valueOf(this.kf.gq()), this.ED, "open_ad", this.YM);
            this.kf = Xia.ax();
        }
        com.bytedance.sdk.openadsdk.component.ax axVar = this.pst;
        if (axVar != null) {
            axVar.ax();
        }
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            gb("recycleRes");
        }
        id();
        id = null;
        this.Wm = null;
        kf kfVar = this.Rct;
        if (kfVar != null) {
            kfVar.setCallback(null);
        }
        bwT bwt = this.ED;
        if (bwt != null && !bwT.Czi(bwt) && !this.ED.Hb()) {
            com.bytedance.sdk.openadsdk.component.cHk.gb(ZMn.gb()).gb(this.oD);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.jK = false;
        jK();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.ax axVar;
        super.onResume();
        this.jK = true;
        if (this.gb.getAndSet(true)) {
            if (this.lw.get()) {
                bwT();
                if (this.BPf && (axVar = this.pst) != null && axVar.Czi() != null) {
                    lw();
                    this.pst.Czi().gb(3);
                }
                finish();
                return;
            }
            gq();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.Czi >= 0) {
            ixo.gb().ax(this.Czi);
            this.Czi = -1;
        }
        com.bytedance.sdk.openadsdk.utils.gq.gb(this, this.ED);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        int i;
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.OR) {
                this.kf.jK();
            }
            bwT bwt = this.ED;
            if (bwt != null && bwt.zDC() && !this.ED.ED()) {
                this.ED.cHk(true);
                bwT bwt2 = this.ED;
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt2, "open_ad", bwt2.IrV());
            }
        } else if (this.pn.get()) {
            if (this.kf.cHk()) {
                com.bytedance.sdk.openadsdk.gq.ax.gb(String.valueOf(this.kf.gq()), this.ED, "open_ad", this.YM);
            }
            this.kf = Xia.ax();
        }
        bwT bwt3 = this.ED;
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(bwt3, i);
        com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(this.ED, z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        fw();
    }

    private boolean pFY(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.ED = com.bytedance.sdk.openadsdk.core.pFY.gb(PangleNetworkBridge.jsonObjectInit(stringExtra));
                    } catch (Exception e) {
                        CJb.ax("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
                    }
                }
                this.eo = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.ED = ixo.gb().gb(ixo.gb(getIntent()));
            this.Wm = ixo.gb().gq();
            ixo.gb().jK();
        }
        gb(getIntent());
        gb(bundle);
        bwT bwt = this.ED;
        if (bwt == null) {
            finish();
            return false;
        }
        this.oD = bwt.MIe();
        this.ED.gb(this.cHk);
        this.CJb = this.ED.ItR();
        com.bytedance.sdk.openadsdk.utils.pFY.gb(this.ED);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject gb(JSONObject jSONObject) {
        if (BPf() == 0) {
            return this.pst.gb(jSONObject);
        }
        return null;
    }

    private void gb(final String str) {
        UF.ax(new com.bytedance.sdk.component.Ofk.Ofk("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.cHk().executeAppOpenAdCallback(TTAppOpenAdActivity.this.eo, str);
                } catch (Throwable th) {
                    CJb.ax("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void gb(Intent intent) {
        if (intent != null) {
            this.lK = intent.getIntExtra("ad_source", 0);
            this.cHk = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void gb(Bundle bundle) {
        if (bundle != null) {
            if (this.Wm == null) {
                this.Wm = id;
                id = null;
            }
            try {
                int i = bundle.getInt("meta_index", -1);
                this.eo = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.lK = bundle.getInt("ad_source", 0);
                this.cHk = bundle.getLong("start_show_time", 0L);
                this.ED = ixo.gb().gb(i);
            } catch (Throwable th) {
                CJb.ax("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU;
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        com.bytedance.sdk.openadsdk.component.ax axVar;
        if (message.what == 100) {
            if (this.BPf && (axVar = this.pst) != null && axVar.Czi() != null) {
                lw();
                this.pst.Czi().gb(1);
            }
            bwT bwt = this.ED;
            if (bwt != null && (gqVarBuU = bwt.BuU()) != null && (gqVarGb = gqVarBuU.gb()) != null) {
                gqVarGb.gb(com.bytedance.sdk.openadsdk.core.Rct.gb.gb.GENERAL_LINEAR_AD_ERROR);
            }
            bwT();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.gb.InterfaceC0249gb
    public void gb(int i) {
        if (i == 2 || i == 3 || i == 4) {
            lw();
        }
    }
}
