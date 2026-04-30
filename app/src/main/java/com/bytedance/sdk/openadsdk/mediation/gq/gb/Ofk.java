package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ofk {
    private gq Czi;
    private int Db = -1;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY Is;
    private final Handler LQ;
    private com.bytedance.sdk.openadsdk.mediation.gq.Db.gb Ofk;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.jK Rct;
    private final Runnable YM;
    private final String ax;
    private gq cHk;
    private int gb;
    private com.bytedance.sdk.openadsdk.mediation.pFY.ax gq;
    private final Handler id;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY jK;
    private final com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY kf;
    private final Context pFY;
    private final View.OnAttachStateChangeListener pn;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$3$1, reason: invalid class name */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Ofk.this.gb != 0) {
                    if (Ofk.this.Ofk == null || (Ofk.this.Ofk.getWindowVisibility() == 0 && Ofk.this.Ofk.isShown())) {
                        if (Ofk.this.Czi != null && Ofk.this.Db == 2) {
                            View viewPFY = Ofk.this.Czi.pFY();
                            if (viewPFY != null) {
                                Ofk.this.Db = -1;
                                if (Ofk.this.Ofk != null) {
                                    Ofk.this.Ofk.gb(viewPFY);
                                }
                                Ofk.this.LQ.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk.3.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (Ofk.this.cHk != null) {
                                            Ofk.this.cHk.gq();
                                        }
                                        Ofk ofk = Ofk.this;
                                        ofk.cHk = ofk.Czi;
                                        Ofk.this.Ofk();
                                    }
                                }, 250L);
                                return;
                            }
                            if (Ofk.this.Czi != null) {
                                Ofk.this.Czi.gq();
                            }
                        }
                        Ofk.this.Db = 0;
                        Ofk ofk = Ofk.this;
                        ofk.Czi = new gq(ofk.pFY, Ofk.this.ax);
                        Ofk.this.Czi.gb(Ofk.this.kf);
                        Ofk.this.Czi.gb(Ofk.this.Rct);
                        Ofk.this.Czi.gb(Ofk.this.gq, Ofk.this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk.3.1.2
                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax
                            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                                Ofk.this.Db = 1;
                                if (Ofk.this.Ofk != null && Ofk.this.Ofk.getWindowVisibility() == 0 && Ofk.this.Ofk.isShown()) {
                                    Ofk.this.Ofk();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax
                            public void gb() {
                                Ofk.this.Db = 2;
                                if (Ofk.this.Ofk != null && Ofk.this.Ofk.getWindowVisibility() == 0 && Ofk.this.Ofk.isShown()) {
                                    View viewPFY2 = Ofk.this.Czi.pFY();
                                    if (viewPFY2 != null) {
                                        if (Ofk.this.Ofk != null) {
                                            Ofk.this.Ofk.gb(viewPFY2);
                                        }
                                        Ofk.this.LQ.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk.3.1.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                if (Ofk.this.cHk != null) {
                                                    Ofk.this.cHk.gq();
                                                }
                                                Ofk ofk2 = Ofk.this;
                                                ofk2.cHk = ofk2.Czi;
                                                Ofk.this.Ofk();
                                            }
                                        }, 250L);
                                    } else {
                                        if (Ofk.this.Czi != null) {
                                            Ofk.this.Czi.gq();
                                        }
                                        Ofk.this.Ofk();
                                    }
                                    Ofk.this.Db = -1;
                                }
                            }
                        });
                    }
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Ofk.this.LQ.post(new AnonymousClass1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        this.id.removeCallbacksAndMessages(null);
        this.id.postDelayed(this.YM, this.gb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id() {
        this.id.removeCallbacksAndMessages(null);
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq Czi() {
        gq gqVar = this.cHk;
        if (gqVar != null) {
            return gqVar.cHk();
        }
        return null;
    }

    @Nullable
    public View ax() {
        com.bytedance.sdk.openadsdk.mediation.gq.Db.gb gbVar;
        gq gqVar = this.cHk;
        if (gqVar != null) {
            gqVar.pFY((com.bytedance.sdk.openadsdk.mediation.ax.ax) null);
            View viewPFY = this.cHk.pFY();
            if (viewPFY != null && (gbVar = this.Ofk) != null) {
                gbVar.removeAllViews();
                ViewParent parent = viewPFY.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(viewPFY);
                }
                this.Ofk.addView(viewPFY);
                return this.Ofk;
            }
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.gq cHk() {
        gq gqVar = this.cHk;
        if (gqVar != null) {
            return gqVar.lK();
        }
        return null;
    }

    public String gq() {
        gq gqVar = this.cHk;
        if (gqVar != null) {
            return gqVar.lw();
        }
        return null;
    }

    public Map<String, Object> jK() {
        gq gqVar = this.cHk;
        return gqVar != null ? gqVar.sF() : new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006d A[PHI: r0
  0x006d: PHI (r0v10 int) = (r0v6 int), (r0v7 int) binds: [B:12:0x006b, B:15:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Ofk(android.content.Context r3, java.lang.String r4) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.gb = r0
            r0 = -1
            r2.Db = r0
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$1 r0 = new com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$1
            r0.<init>()
            r2.pn = r0
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$2 r1 = new com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$2
            r1.<init>()
            r2.kf = r1
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$3 r1 = new com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$3
            r1.<init>()
            r2.YM = r1
            r2.pFY = r3
            r2.ax = r4
            com.bytedance.sdk.openadsdk.mediation.gq.gb.gq r1 = new com.bytedance.sdk.openadsdk.mediation.gq.gb.gq
            r1.<init>(r3, r4)
            r2.cHk = r1
            if (r3 == 0) goto L3f
            com.bytedance.sdk.openadsdk.mediation.gq.Db.gb r1 = new com.bytedance.sdk.openadsdk.mediation.gq.Db.gb
            r1.<init>(r3)
            r2.Ofk = r1
            r1.addOnAttachStateChangeListener(r0)
            com.bytedance.sdk.openadsdk.mediation.gq.Db.gb r3 = r2.Ofk
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$4 r0 = new com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk$4
            r0.<init>()
            r3.setVisibilityChangeListener(r0)
        L3f:
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r0 = com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY()
            r3.<init>(r0)
            r2.id = r3
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r3.<init>(r0)
            r2.LQ = r3
            com.bytedance.sdk.openadsdk.mediation.gq.Is.gq r3 = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax()
            if (r3 == 0) goto La1
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK r3 = r3.gb(r4)
            if (r3 == 0) goto La1
            int r3 = r3.LQ()
            java.lang.String r4 = "PAGMediationSDK"
            if (r3 <= 0) goto L8b
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r3 >= r0) goto L6f
        L6d:
            r3 = r0
            goto L75
        L6f:
            r0 = 300000(0x493e0, float:4.2039E-40)
            if (r3 <= r0) goto L75
            goto L6d
        L75:
            r2.gb = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "--- == ------ banner Rotation time:"
            r3.<init>(r0)
            int r0 = r2.gb
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(r4, r3)
            return
        L8b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "---==-----banner Carousel time delivery is not available 10*1000 ～ 300*1000 range: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ", prohibit banner rotation "
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(r4, r3)
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.gb.Ofk.<init>(android.content.Context, java.lang.String):void");
    }

    public boolean pFY() {
        gq gqVar = this.cHk;
        if (gqVar != null) {
            return gqVar.ax();
        }
        return false;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY pfy, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax axVar2) {
        this.gq = axVar;
        this.jK = pfy;
        this.cHk.gb(axVar, pfy, axVar2);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY pfy) {
        this.Is = pfy;
        gq gqVar = this.cHk;
        if (gqVar != null) {
            gqVar.gb(this.kf);
        }
    }

    public void gb() {
        this.LQ.removeCallbacksAndMessages(null);
        id();
        com.bytedance.sdk.openadsdk.mediation.gq.Db.gb gbVar = this.Ofk;
        if (gbVar != null) {
            gbVar.removeOnAttachStateChangeListener(this.pn);
        }
        gq gqVar = this.cHk;
        if (gqVar != null) {
            gqVar.gq();
        }
        gq gqVar2 = this.Czi;
        if (gqVar2 != null) {
            gqVar2.gq();
        }
    }

    public void gb(boolean z) {
        gq gqVar = this.cHk;
        if (gqVar != null) {
            gqVar.gb(z);
        }
    }
}
