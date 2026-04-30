package com.bytedance.sdk.openadsdk.component.reward.gb;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.smartdigimkt.m6.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pn {
    private volatile long Czi;
    private com.bytedance.adsdk.ugeno.pFY.ax Db;
    private volatile long Ofk;
    private boolean ZMn;
    private FrameLayout ax;
    private volatile long cHk;
    final bwT gb;
    private String id;
    private final gb pFY;
    private com.bytedance.adsdk.ugeno.pFY.ax pn;
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private final AtomicBoolean LQ = new AtomicBoolean(false);
    private long Is = 0;
    private long Rct = 0;
    private String kf = null;
    private boolean YM = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void pn() {
        com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVarOR;
        bwT bwt = this.gb;
        if (bwt == null || (gbVarOR = bwt.OR()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Is.gq.pFY pfy = new com.bytedance.sdk.openadsdk.core.Is.gq.pFY(this.pFY.Lb, this.gb, gbVarOR, this.id, new com.bytedance.sdk.openadsdk.core.Is.Czi.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.pn.3
            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void gb(String str) {
                pn.this.Rct = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void pFY(String str) {
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, true, pnVar.id, "success", SystemClock.elapsedRealtime() - pn.this.Rct, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void gb(int i, String str, String str2) {
                pn.this.jK.set(false);
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, true, pnVar.id, a.r.o, SystemClock.elapsedRealtime() - pn.this.Rct, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb(int i, String str) {
                pn.this.jK.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
                pn.this.pn = axVar;
                pn.this.jK.set(true);
            }
        });
        pfy.gb(new com.bytedance.sdk.openadsdk.core.Is.Czi.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.pn.4
            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gb
            public String gb() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gb
            public void pFY() {
                pn.this.YM = true;
                pn.this.pFY.Xia.LQ().performClick();
            }
        });
        pfy.gb();
        pfy.gb(this.pFY.Xia.LQ());
    }

    public void Czi() {
        LQ();
        id();
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.Db;
        if (axVar != null) {
            this.ax.addView(axVar.Is(), new FrameLayout.LayoutParams(this.Db.UF(), this.Db.Xia()));
        }
    }

    public boolean Db() {
        return this.jK.get();
    }

    public void LQ() {
        com.bytedance.sdk.openadsdk.gq.ax.ax(this.gb, this.id);
    }

    public void Ofk() {
        com.bytedance.adsdk.ugeno.pFY.ax axVar = this.pn;
        if (axVar != null) {
            this.ax.addView(axVar.Is(), new FrameLayout.LayoutParams(this.pn.UF(), this.pn.Xia()));
        }
    }

    public boolean Rct() {
        return this.gq.get();
    }

    public void cHk() {
        this.Ofk = SystemClock.elapsedRealtime();
    }

    public boolean gq() {
        return this.YM;
    }

    public void id() {
        if (this.Ofk <= 0 || this.Czi <= 0 || this.LQ.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.ax.pFY(this.Czi - this.Ofk, this.gb, this.id, this.kf);
    }

    public void jK() {
        this.cHk = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.gq.ax.gb(this.gb, this.id);
    }

    public pn(gb gbVar) {
        this.pFY = gbVar;
        this.gb = gbVar.pFY;
        this.id = gbVar.jK;
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.gq.ax.gb(SystemClock.elapsedRealtime() - this.Ofk, this.gb, this.id);
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.core.Is.Ofk.gb gbVarIxo;
        bwT bwt = this.gb;
        if (bwt == null || (gbVarIxo = bwt.ixo()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.Is.gq.pFY pfy = new com.bytedance.sdk.openadsdk.core.Is.gq.pFY(this.pFY.Lb, this.gb, gbVarIxo, this.id, new com.bytedance.sdk.openadsdk.core.Is.Czi.pFY() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.pn.1
            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void gb(String str) {
                pn.this.Is = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void gb(int i, String str, String str2) {
                pn.this.kf = str2;
                pn.this.gq.set(false);
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, false, pnVar.id, a.r.o, SystemClock.elapsedRealtime() - pn.this.Is, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.ax
            public void pFY(String str) {
                pn.this.kf = str;
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, false, pnVar.id, "success", SystemClock.elapsedRealtime() - pn.this.Is, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb() {
                pn.this.jK();
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb(int i, String str) {
                pn.this.gq.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, pnVar.id, jElapsedRealtime - pn.this.cHk, i, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.pFY
            public void gb(com.bytedance.adsdk.ugeno.pFY.ax<View> axVar) {
                pn.this.Db = axVar;
                pn.this.gq.set(true);
                pn.this.Czi = SystemClock.elapsedRealtime();
                if (pn.this.pFY.MW.lK()) {
                    View viewLQ = pn.this.pFY.Xia.LQ();
                    if (viewLQ instanceof com.bytedance.sdk.openadsdk.core.jK.gq) {
                        ((com.bytedance.sdk.openadsdk.core.jK.gq) viewLQ).setImageResource(com.bytedance.sdk.component.utils.bwT.gq(pn.this.pFY.HzY, "tt_skip_btn"));
                    }
                }
                pn.this.pn();
                pn.this.id();
                pn pnVar = pn.this;
                com.bytedance.sdk.openadsdk.gq.ax.gb(pnVar.gb, pnVar.id, pn.this.Czi - pn.this.cHk);
            }
        });
        if (this.gb.OR() != null) {
            pfy.gb(new com.bytedance.sdk.openadsdk.core.Is.Czi.gb() { // from class: com.bytedance.sdk.openadsdk.component.reward.gb.pn.2
                @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gb
                public void pFY() {
                }

                @Override // com.bytedance.sdk.openadsdk.core.Is.Czi.gb
                public String gb() {
                    return "normal";
                }
            });
        }
        pfy.gb();
        pfy.gb(this.pFY.Xia.LQ());
    }

    public void pFY() {
        this.ax = (FrameLayout) this.pFY.iwK.findViewById(com.bytedance.sdk.openadsdk.utils.YM.kf);
    }

    public void gb() {
        if (this.ZMn) {
            return;
        }
        this.ZMn = true;
        pFY();
    }

    public void gb(int i) {
        Lb.gb((View) this.ax, i);
    }
}
