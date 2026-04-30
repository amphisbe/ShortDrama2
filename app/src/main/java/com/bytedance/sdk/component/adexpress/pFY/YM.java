package com.bytedance.sdk.component.adexpress.pFY;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.pFY.LQ;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class YM implements LQ {
    private Ofk ax;
    private AtomicBoolean cHk = new AtomicBoolean(false);
    private Context gb;
    private Db gq;
    private ScheduledFuture<?> jK;
    private com.bytedance.sdk.component.adexpress.jK.gb pFY;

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
                YM.this.pFY.gb(true);
                YM.this.gb(this.gb, 107, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        try {
            ScheduledFuture<?> scheduledFuture = this.jK;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.jK.cancel(false);
            this.jK = null;
        } catch (Throwable unused) {
        }
    }

    public com.bytedance.sdk.component.adexpress.jK.gb pFY() {
        return this.pFY;
    }

    public YM(Context context, Db db, com.bytedance.sdk.component.adexpress.jK.gb gbVar, Ofk ofk) {
        this.gb = context;
        this.gq = db;
        this.ax = ofk;
        this.pFY = gbVar;
        gbVar.gb(this.ax);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public boolean gb(final LQ.gb gbVar) {
        int iCHk = this.gq.cHk();
        if (iCHk < 0) {
            gb(gbVar, 107, "time is ".concat(String.valueOf(iCHk)));
        } else {
            this.jK = com.bytedance.sdk.component.adexpress.gq.gq.gb(new gb(1, gbVar), iCHk, TimeUnit.MILLISECONDS);
            this.pFY.gb(new Czi() { // from class: com.bytedance.sdk.component.adexpress.pFY.YM.1
                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(View view, pn pnVar) {
                    kf kfVarPFY;
                    YM.this.ax();
                    if (gbVar.ax() || (kfVarPFY = gbVar.pFY()) == null) {
                        return;
                    }
                    kfVarPFY.gb(YM.this.pFY, pnVar);
                    gbVar.gb(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.pFY.Czi
                public void gb(int i, String str) {
                    YM.this.gb(gbVar, i, str);
                }
            });
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.LQ
    public void gb() {
        this.pFY.gq();
        ax();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(LQ.gb gbVar, int i, String str) {
        kf kfVarPFY;
        if (gbVar.ax() || this.cHk.get()) {
            return;
        }
        ax();
        this.gq.jK().gb(i, str);
        if (gbVar.pFY(this)) {
            gbVar.gb(this);
        } else {
            if (gbVar.ax() || (kfVarPFY = gbVar.pFY()) == null) {
                return;
            }
            gbVar.gb(true);
            kfVarPFY.a_(i);
        }
        this.cHk.getAndSet(true);
    }
}
