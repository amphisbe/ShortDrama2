package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.Db;
import com.bytedance.sdk.openadsdk.component.reward.gb.Is;
import com.bytedance.sdk.openadsdk.component.reward.gb.Rct;
import com.bytedance.sdk.openadsdk.component.reward.gb.YM;
import com.bytedance.sdk.openadsdk.component.reward.view.LQ;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.OR;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.gq.pFY;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.kf;
import com.bytedance.sdk.openadsdk.utils.oD;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements rpe.gb, com.bytedance.sdk.openadsdk.core.Db.gq.pFY {
    boolean Czi;
    private boolean Db;
    protected boolean Is;
    int LQ;
    protected com.bytedance.sdk.openadsdk.Rct.cHk Rct;
    private final AtomicBoolean YM;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.pFY.pFY ax;
    int cHk;
    public final String gb;
    final rpe gq;
    protected oD id;
    protected IListenerManager jK;
    private final Rct.pFY kf;
    com.bytedance.sdk.openadsdk.component.reward.gb.gb pFY;
    private int pn;

    public static class gb implements Runnable {
        boolean gb;
        AdSlot pFY;

        @Override // java.lang.Runnable
        public void run() {
            if (this.gb) {
                Db.gb(ZMn.gb()).gb(this.pFY);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.jK.gb(ZMn.gb()).gb(this.pFY);
            }
        }

        public gb(boolean z, AdSlot adSlot) {
            this.gb = z;
            this.pFY = adSlot;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Czi() {
    }

    public abstract void ED();

    public abstract void Rct();

    public boolean Wm() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void ZMn() {
    }

    public abstract boolean bwT();

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(h.u, me);
        return super.dispatchTouchEvent(me);
    }

    public void fw() {
    }

    public void gb(@NonNull Intent intent) {
    }

    public abstract void gq();

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gq(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar;
        super.onCreate(bundle);
        CJb.gb("BVA", "onCreate ".concat(String.valueOf(this)));
        ZMn.pFY(getApplicationContext());
        if (!pn.jK()) {
            finish();
            return;
        }
        bwT bwtGb = com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(getIntent(), bundle, this);
        if (bwtGb == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.utils.pFY.gb(bwtGb);
        this.LQ = bwtGb.Rnz();
        gb(bwtGb, bundle);
        if (bundle != null) {
            if (bwtGb.MW()) {
                this.YM.set(true);
            }
            if (bwtGb.Xia() && (gbVar = this.pFY) != null) {
                gbVar.Db.set(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
            if (gbVar2 != null) {
                gbVar2.ixo.Czi();
            }
        }
        try {
            ax();
            lK();
        } catch (Throwable th) {
            CJb.gb("TTAD.BVA", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.kf.ax.pFY();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void pFY() {
        rpe();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void vA() {
        this.Is = true;
    }

    private boolean OR() {
        if (this.pFY.LQ.get() && this.pFY.Czi) {
            return false;
        }
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.pFY.LQ.get();
        }
        return true;
    }

    private void lK() {
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        this.ax.gb(this.Rct);
        this.cHk = (int) this.pFY.bwT.UF();
        ED();
        jK();
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = this.pFY.pFY.BuU();
        if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.gb(0L);
    }

    private void rpe() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy;
        if (this.pFY == null || (pfy = this.ax) == null) {
            super.onBackPressed();
        } else {
            pfy.bwT();
        }
    }

    public void CJb() {
        Message message = new Message();
        message.what = 400;
        if (bwT()) {
            gb(10000);
        }
        this.gq.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void Is() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.Db();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void YM() {
        if (!this.pFY.pn.getAndSet(true) || ixo.ax(this.pFY.pFY)) {
            this.pFY.ixo.gb();
        }
    }

    public void ax() {
        setContentView(this.pFY.iwK);
        this.pFY.iwK.gb(this.ax);
        this.ax.gb(this, this.gq);
        this.ax.Is();
    }

    public void eo() {
        this.gq.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public final void id() {
        if (this.YM.compareAndSet(false, true)) {
            CJb.gb("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
            Rct();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public List<bwT> ixo() {
        return this.pFY.pFY.Sks();
    }

    public void jK() {
        if (ixo.ax(this.pFY.pFY)) {
            gb(false, pFY.C0287pFY.ax);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy != null) {
            pfy.gb(this.pFY.Xia.cHk());
            this.ax.lK();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public View kf() {
        return this.pFY.bwT.iwK();
    }

    public void lw() {
        bwT bwt;
        OR orRs;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar == null || (bwt = gbVar.pFY) == null || (orRs = bwt.Rs()) == null) {
            return;
        }
        if (orRs.pFY() == 1 || orRs.pFY() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
            oD oDVar = new oD(gbVar2, gbVar2.pFY);
            this.id = oDVar;
            YM ym = this.pFY.bwT;
            if (ym != null) {
                ym.gb(oDVar);
            }
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (gbVar.Db.get()) {
            this.pFY.pFY.Czi(true);
        }
        if (this.YM.get()) {
            this.pFY.pFY.oD();
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(this.pFY, bundle);
        super.onSaveInstanceState(bundle);
    }

    public IListenerManager pFY(int i) {
        if (this.jK == null) {
            this.jK = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.gb.gb().gb(i));
        }
        return this.jK;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void pn() {
        this.pFY.bwT.Xia();
    }

    public TTBaseVideoActivity() {
        String str;
        if (bwT()) {
            str = "rewarded_video";
        } else {
            str = "fullscreen_interstitial_ad";
        }
        this.gb = str;
        this.gq = new rpe(Looper.getMainLooper(), this);
        this.Db = false;
        this.pn = 0;
        this.LQ = 1;
        this.kf = new Rct.pFY();
        this.Is = false;
        this.YM = new AtomicBoolean(false);
        this.Rct = new com.bytedance.sdk.openadsdk.Rct.cHk() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.Rct.cHk
            public void gb() {
                TTBaseVideoActivity.this.BPf();
            }
        };
    }

    public void Db() {
        if (!Wm() || this.Db) {
            return;
        }
        this.Db = true;
        getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = tTBaseVideoActivity.pFY;
                com.bytedance.sdk.openadsdk.component.reward.gb.cHk chk = gbVar.OR;
                float[] fArrGb = gbVar.rpe.gb(tTBaseVideoActivity.LQ);
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                chk.gb(fArrGb, tTBaseVideoActivity2, tTBaseVideoActivity2.ax);
                TTBaseVideoActivity.this.fw();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.pFY != null) {
            if (com.bytedance.sdk.openadsdk.utils.rpe.jK()) {
                Lb.pFY((Activity) this);
            }
            if (ixo.Czi(this.pFY.pFY) && !this.pFY.LQ.get()) {
                ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
            } else if (ixo.jK(this.pFY.pFY) && !this.pFY.lw.Ofk(com.bytedance.sdk.openadsdk.component.reward.gb.Ofk.pFY)) {
                ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.gq.pFY
    public void gb(boolean z) {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar == null) {
            return;
        }
        gbVar.rpe.gb();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        rpe();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CJb.gb("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && this.ax != null) {
            if (gbVar.sF > 0 && gbVar.Db.get()) {
                String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.pFY.sF);
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
                com.bytedance.sdk.openadsdk.gq.ax.gb(strValueOf, gbVar2.pFY, this.gb, gbVar2.bwT.jK());
                this.pFY.sF = 0L;
            }
            this.pFY.pst.pFY();
            this.gq.removeCallbacksAndMessages(null);
            this.ax.ED();
            com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(this.pFY.pFY);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.pFY(this.pFY.pFY);
            AdSlot adSlotMIe = this.pFY.pFY.MIe();
            if (!this.pFY.bwT.oD() && adSlotMIe != null && TextUtils.isEmpty(adSlotMIe.getBidAdm()) && !this.pFY.pFY.Hb()) {
                pn.pFY().post(new gb(bwT(), adSlotMIe));
            }
            kf.gb();
            oD oDVar = this.id;
            if (oDVar != null) {
                oDVar.jK();
                this.id = null;
            }
            this.kf.gb(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CJb.gb("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.CJb();
    }

    @Override // android.app.Activity
    public void onRestart() {
        bwT bwt;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (bwt = gbVar.pFY) != null) {
            if (this.Ofk && !bwt.SC() && !TextUtils.isEmpty(bwT.gb(this, bwt))) {
                finish();
            }
            if (bwt.SC()) {
                bwt.Is(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy;
        boolean z;
        super.onResume();
        CJb.gb("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.pFY != null && (pfy = this.ax) != null) {
            pfy.ZMn();
            com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
            gbVar.Bn = true;
            this.kf.gb(this, gbVar.xQf, gbVar.HMo);
            if (OR()) {
                com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
                gbVar2.vA.gb(gbVar2.pFY.EIm());
            }
            this.pFY.Xia.kf();
            this.pFY.MW.ED();
            this.pFY.lw.Db();
            if (this.ax.pFY()) {
                this.pFY.bwT.gb(this.ax);
                YM ym = this.pFY.bwT;
                if (this.pn != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ym.gb(false, this, z);
            }
            this.pn++;
            Db();
            LQ lq = this.pFY.lK;
            if (lq != null) {
                lq.Czi();
            }
            this.pFY.rpe.gb(this.gq);
            this.ax.BPf();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        CJb.gb("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar == null) {
            return;
        }
        gbVar.MW.MW();
        com.bytedance.sdk.openadsdk.utils.gq.gb(this, this.pFY.pFY);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        CJb.gb("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.eo();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        Is is;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.pFY;
        if (gbVar != null && (is = gbVar.ixo) != null) {
            is.pFY(z);
            this.pFY.ixo.ax(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean gb() {
        return true;
    }

    private void gb(bwT bwt, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = new com.bytedance.sdk.openadsdk.component.reward.gb.gb(this, this.gq, bwt, this, 0);
        this.pFY = gbVar;
        com.bytedance.sdk.openadsdk.component.reward.gb.pFY.gb(gbVar, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            gb(intent);
            bwt.gb(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.pFY.sNp) {
            gq();
        }
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfyGb = com.bytedance.sdk.openadsdk.component.reward.pFY.cHk.gb(this.pFY);
        this.ax = pfyGb;
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.pFY;
        gbVar2.FR = pfyGb;
        kf.gb(gbVar2);
        Objects.toString(this.ax);
    }

    public void gb(boolean z, int i) {
        gb(z, false, i);
    }

    public void gb(boolean z, boolean z2, int i) {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.gb(z, z2, false, i);
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.pFY.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.gb(message);
    }
}
