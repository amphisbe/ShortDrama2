package com.bytedance.sdk.openadsdk.core.Is.pFY;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.ZMn;
import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.bytedance.sdk.component.adexpress.pFY.LQ;
import com.bytedance.sdk.component.adexpress.pFY.Ofk;
import com.bytedance.sdk.component.adexpress.pFY.pn;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.id.kf;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Czi implements LQ {
    private Db ax;
    private kf cHk;
    private Context gb;
    private ScheduledFuture<?> gq;
    private AtomicBoolean jK = new AtomicBoolean(false);
    private com.bytedance.sdk.openadsdk.core.Is.cHk.ax pFY;

    public class gb implements Runnable {
        private int ax;
        LQ.gb gb;

        public gb(int i, LQ.gb gbVar) {
            this.ax = i;
            this.gb = gbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ax == 1) {
                Czi.this.pFY.gb(true);
                Czi.this.gb(this.gb, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "real time out" + Czi.this.ax.cHk());
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public void gb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        try {
            ScheduledFuture<?> scheduledFuture = this.gq;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.gq.cancel(false);
            this.gq = null;
        } catch (Throwable th) {
            CJb.ax("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public Czi(Context context, com.bytedance.sdk.openadsdk.core.Is.cHk.ax axVar, Ofk ofk, Db db) {
        this.gb = context;
        this.pFY = axVar;
        this.ax = db;
        this.pFY.gb(ofk);
    }

    public void gb(kf kfVar) {
        this.cHk = kfVar;
        this.pFY.gb(kfVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public boolean gb(final LQ.gb gbVar) {
        int iCHk = this.ax.cHk();
        if (iCHk < 0) {
            gb(gbVar, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "time is ".concat(String.valueOf(iCHk)));
        } else {
            this.gq = UF.gb().schedule(new gb(1, gbVar), iCHk, TimeUnit.MILLISECONDS);
            this.pFY.gb(new com.bytedance.sdk.component.adexpress.pFY.Czi() { // from class: com.bytedance.sdk.openadsdk.core.Is.pFY.Czi.1
                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(View view, pn pnVar) {
                    Czi.this.pFY();
                    if (gbVar.ax()) {
                        return;
                    }
                    ZMn zMn = new ZMn();
                    zMn.gb(0);
                    ((com.bytedance.sdk.openadsdk.core.Is.cHk.gb) Czi.this.ax).MW().gb(zMn);
                    Czi.this.ax.jK().LQ();
                    com.bytedance.sdk.component.adexpress.pFY.kf kfVarPFY = gbVar.pFY();
                    if (kfVarPFY == null) {
                        return;
                    }
                    kfVarPFY.gb(Czi.this.pFY, pnVar);
                    gbVar.gb(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(int i, String str) {
                    Czi.this.gb(gbVar, i, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(LQ.gb gbVar, int i, String str) {
        com.bytedance.sdk.component.adexpress.pFY.kf kfVarPFY;
        if (gbVar.ax() || this.jK.get()) {
            return;
        }
        pFY();
        ZMn zMn = new ZMn();
        zMn.gb(i);
        zMn.gb(str);
        ((com.bytedance.sdk.openadsdk.core.Is.cHk.gb) this.ax).MW().gb(zMn);
        if (gbVar.pFY(this)) {
            gbVar.gb(this);
        } else {
            if (gbVar.ax() || (kfVarPFY = gbVar.pFY()) == null) {
                return;
            }
            gbVar.gb(true);
            kfVarPFY.a_(i);
        }
        this.jK.getAndSet(true);
    }
}
