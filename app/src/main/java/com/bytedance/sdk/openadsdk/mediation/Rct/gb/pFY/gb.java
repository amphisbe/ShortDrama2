package com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb {
    private Handler Czi;
    private final Rct Is;
    private PAGBannerAdInteractionCallback LQ;
    private com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY Ofk;
    private final View.OnAttachStateChangeListener YM;
    private final com.bytedance.sdk.openadsdk.mediation.gq.Db.gb ax;
    private Handler cHk;
    private final PAGBannerRequest gb;
    private int gq;
    private com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY id;
    private int jK;
    private final String pFY;
    private final AtomicInteger Rct = new AtomicInteger(-1);
    private final AtomicBoolean Db = new AtomicBoolean(false);
    private final Runnable pn = new AnonymousClass1();
    private final Runnable kf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.2
        @Override // java.lang.Runnable
        public void run() {
            gb.this.Db.set(true);
            if (gb.this.gq != 0 && gb.this.ax.getWindowVisibility() == 0 && gb.this.ax.isShown()) {
                if (gb.this.Rct.get() == 1) {
                    gb.this.Czi();
                    return;
                }
                if (gb.this.Rct.get() != 2) {
                    return;
                }
                gb.this.Rct.set(-1);
                if (gb.this.id == null) {
                    gb.this.Czi();
                    return;
                }
                final View viewGb = gb.this.id.gb(gb.this.LQ);
                if (viewGb != null) {
                    gb.this.Czi.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            gb.this.ax.gb(viewGb);
                        }
                    });
                    gb.this.Czi.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (gb.this.Ofk != null) {
                                gb.this.Ofk.pFY();
                            }
                            gb gbVar = gb.this;
                            gbVar.Ofk = gbVar.id;
                            gb.this.Czi();
                        }
                    }, 250L);
                } else {
                    if (gb.this.id != null) {
                        gb.this.id.pFY();
                    }
                    gb.this.Czi();
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = gb.this.Rct.get();
            if (gb.this.gq == 0 || i == 0 || i == 2 || gb.this.ax.getWindowVisibility() != 0 || !gb.this.ax.isShown()) {
                return;
            }
            gb.this.Rct.set(0);
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_banner_refresh") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.1.1
                @Override // java.lang.Runnable
                public void run() {
                    gb gbVar = gb.this;
                    gbVar.id = new com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY(gbVar.gb, gb.this.pFY, gb.this.Is);
                    gb.this.id.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.1.1.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                            gb.this.Rct.set(1);
                            if (gb.this.Db.get() && gb.this.ax.getWindowVisibility() == 0 && gb.this.ax.isShown()) {
                                gb.this.Czi();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                        public void gb() {
                            gb.this.Rct.set(2);
                            if (gb.this.Db.get()) {
                                gb.this.kf.run();
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Czi() {
        this.Db.set(false);
        Handler handler = this.cHk;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.cHk.postDelayed(this.pn, this.jK);
            this.cHk.postDelayed(this.kf, this.gq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ofk() {
        this.Db.set(false);
        Handler handler = this.cHk;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public boolean ax() {
        return this.Ofk.jK();
    }

    public Is cHk() {
        return this.Ofk.gb();
    }

    public void gq() {
        Handler handler = this.Czi;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Ofk();
        com.bytedance.sdk.openadsdk.mediation.gq.Db.gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.removeOnAttachStateChangeListener(this.YM);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY pfy = this.Ofk;
        if (pfy != null) {
            pfy.pFY();
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY pfy2 = this.id;
        if (pfy2 != null) {
            pfy2.pFY();
        }
    }

    public PAGRevenueInfo jK() {
        return this.Is;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0058 A[PHI: r2
  0x0058: PHI (r2v6 int) = (r2v4 int), (r2v5 int) binds: [B:9:0x0056, B:12:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public gb(com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest r4, java.lang.String r5) {
        /*
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.gq = r0
            r3.jK = r0
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r2 = -1
            r1.<init>(r2)
            r3.Rct = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r1.<init>(r0)
            r3.Db = r1
            com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$1 r0 = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$1
            r0.<init>()
            r3.pn = r0
            com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$2 r0 = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$2
            r0.<init>()
            r3.kf = r0
            com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$3 r0 = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$3
            r0.<init>()
            r3.YM = r0
            r3.gb = r4
            r3.pFY = r5
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct r1 = new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct
            java.lang.String r2 = "Banner"
            r1.<init>(r2)
            r3.Is = r1
            com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY r2 = new com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY
            r2.<init>(r4, r5, r1)
            r3.Ofk = r2
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is r4 = r2.gb()
            if (r4 == 0) goto L9a
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq r4 = r4.BPf()
            if (r4 == 0) goto L9a
            int r5 = r4.YM()
            java.lang.String r1 = "PAGMediationSDK"
            if (r5 <= 0) goto L84
            r2 = 10000(0x2710, float:1.4013E-41)
            if (r5 >= r2) goto L5a
        L58:
            r5 = r2
            goto L60
        L5a:
            r2 = 300000(0x493e0, float:4.2039E-40)
            if (r5 <= r2) goto L60
            goto L58
        L60:
            r3.gq = r5
            int r4 = r4.ZMn()
            int r5 = r5 - r4
            if (r5 >= 0) goto L6e
            int r4 = r3.gq
            r3.jK = r4
            goto L70
        L6e:
            r3.jK = r5
        L70:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "--- == ------ banner Rotation time:"
            r4.<init>(r5)
            int r5 = r3.gq
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(r1, r4)
            goto L9a
        L84:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "---==-----banner Carousel time delivery is not available 10*1000 ～ 300*1000 range: "
            r4.<init>(r2)
            r4.append(r5)
            java.lang.String r5 = ", prohibit banner rotation "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(r1, r4)
        L9a:
            com.bytedance.sdk.openadsdk.mediation.gq.Db.gb r4 = new com.bytedance.sdk.openadsdk.mediation.gq.Db.gb
            android.content.Context r5 = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()
            r4.<init>(r5)
            r3.ax = r4
            int r5 = r3.gq
            if (r5 != 0) goto Laa
            return
        Laa:
            r4.addOnAttachStateChangeListener(r0)
            com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$4 r5 = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb$4
            r5.<init>()
            r4.setVisibilityChangeListener(r5)
            android.os.Handler r4 = com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb()
            r3.cHk = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            r3.Czi = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.<init>(com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest, java.lang.String):void");
    }

    public void gb(final gb.InterfaceC0306gb interfaceC0306gb) {
        this.Ofk.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb.5
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                interfaceC0306gb.gb(gbVar);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb() {
                gb.this.Is.gb(gb.this.Ofk.ax());
                interfaceC0306gb.gb();
            }
        });
    }

    public Map<String, Object> pFY() {
        return this.Ofk.gq();
    }

    public void gb(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        this.LQ = pAGBannerAdInteractionCallback;
    }

    public View gb() {
        View viewGb = this.Ofk.gb(this.LQ);
        if (viewGb != null) {
            this.ax.removeAllViews();
            ViewParent parent = viewGb.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(viewGb);
            }
        } else {
            viewGb = new View(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        }
        this.ax.addView(viewGb);
        return this.ax;
    }
}
