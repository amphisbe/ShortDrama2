package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Is.YM;
import com.bytedance.sdk.openadsdk.mediation.Is.pn;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class cHk extends com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq implements com.bytedance.sdk.openadsdk.mediation.gb.pFY.pFY {
    private AtomicBoolean KiD;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY Kj;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax wQM;

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void jK() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax axVar = this.wQM;
        if (axVar != null) {
            axVar.gb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> map) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY pfy = this.Kj;
        if (pfy != null) {
            pfy.onAdReturnRevenue(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()), 1, 0, YM.gb(this.Bn) ? YM.pFY(Thread.currentThread().getStackTrace()) : null);
        gb(pAGMErrorModel);
    }

    public cHk(Context context, String str) {
        super(context, str);
        this.KiD = new AtomicBoolean(false);
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq gqVar, @NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax axVar2) {
        if (Czi()) {
            this.wQM = axVar2;
            this.Ofk = axVar;
            if (axVar != null) {
                axVar.gq(8);
                this.Ofk.ax(1);
            }
            this.jnv = this;
            this.lK = gqVar;
            Ofk();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gq() {
        super.gq();
        this.Kj = null;
        this.wQM = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAdClicked() {
        /*
            r8 = this;
            boolean r0 = com.bytedance.sdk.openadsdk.mediation.Is.pn.gb()
            r1 = 0
            if (r0 == 0) goto L5f
            com.bytedance.sdk.openadsdk.mediation.ax.ax r0 = r8.Bn
            if (r0 == 0) goto L4f
            java.lang.String r2 = "pangle"
            java.lang.String r0 = r0.BPf()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            boolean r0 = com.bytedance.sdk.openadsdk.mediation.Is.pn.pFY(r0)
            if (r0 != 0) goto L3c
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            java.lang.String r6 = com.bytedance.sdk.openadsdk.mediation.Is.YM.gb(r0)
            com.bytedance.sdk.openadsdk.mediation.ax.ax r1 = r8.Bn
            com.bytedance.sdk.openadsdk.mediation.pFY.ax r2 = r8.Ofk
            r4 = 1
            r5 = 0
            r3 = 5
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(r1, r2, r3, r4, r5, r6)
            return
        L3c:
            boolean r0 = com.bytedance.sdk.openadsdk.mediation.Is.pn.cHk()
            if (r0 == 0) goto L4f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.mediation.Is.YM.gb(r0)
            goto L50
        L4f:
            r0 = r1
        L50:
            boolean r2 = r8.ax()
            if (r2 != 0) goto L5d
            com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY r2 = r8.Kj
            if (r2 == 0) goto L5d
            r2.onAdClicked()
        L5d:
            r6 = r0
            goto L67
        L5f:
            com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY r0 = r8.Kj
            if (r0 == 0) goto L66
            r0.onAdClicked()
        L66:
            r6 = r1
        L67:
            com.bytedance.sdk.openadsdk.mediation.ax.ax r0 = r8.Bn
            boolean r0 = com.bytedance.sdk.openadsdk.mediation.Is.YM.gb(r0)
            if (r0 == 0) goto L7b
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            java.lang.String r1 = com.bytedance.sdk.openadsdk.mediation.Is.YM.pFY(r0)
        L7b:
            r5 = r1
            com.bytedance.sdk.openadsdk.mediation.ax.ax r2 = r8.Bn
            com.bytedance.sdk.openadsdk.mediation.pFY.ax r3 = r8.Ofk
            r4 = 0
            boolean r7 = r2.gq()
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.gb.cHk.onAdClicked():void");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdDismissed() {
        if (pn.gb()) {
            com.bytedance.sdk.openadsdk.mediation.ax.ax axVar = this.Bn;
            if (axVar != null && PAGMConst.ADN_NAME_PANGLE.equals(axVar.BPf())) {
                if (!pn.pFY(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, 2, 1, 0, YM.gb(Thread.currentThread().getStackTrace()));
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.Bn, this.Ofk, 2, 0, 0, (String) null);
            }
            if (!ax()) {
                Lb();
                com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY pfy = this.Kj;
                if (pfy != null) {
                    pfy.onAdDismissed();
                }
            }
        } else {
            Lb();
            com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY pfy2 = this.Kj;
            if (pfy2 != null) {
                pfy2.onAdDismissed();
            }
        }
        gb.pFY(this.Bn);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAdShowed() {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.gq.gb.cHk.onAdShowed():void");
    }

    @MainThread
    public void gb(Activity activity, Map<String, Object> map) {
        super.gb(activity, map, new gq.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.cHk.1
            @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.gq.gb
            public void gb() {
                cHk.this.gb(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            }
        });
        if (this.Kj == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "Note: if GMFullVideoAdListener is not set, you will not receive callback information such as ad play/click/close");
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY pfy) {
        this.Kj = pfy;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.gq.cHk.jK
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax axVar = this.wQM;
        if (axVar != null) {
            axVar.gb(gbVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.pFY(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gb.cHk.2
            @Override // java.lang.Runnable
            public void run() {
                if (cHk.this.Kj != null) {
                    cHk.this.Kj.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }
}
