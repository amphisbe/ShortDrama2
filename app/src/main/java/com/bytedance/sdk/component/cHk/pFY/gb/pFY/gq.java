package com.bytedance.sdk.component.cHk.pFY.gb.pFY;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.cHk.pFY.gb.Ofk;
import com.bytedance.sdk.component.cHk.pFY.gb.jK;
import com.safedk.android.analytics.events.CrashEvent;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq {
    private final Comparator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> Is;
    private volatile Handler LQ;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> Rct;
    private volatile com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax id;
    public static final gq gb = new gq();
    public static final com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gq = new com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb();
    public static final AtomicLong jK = new AtomicLong(0);
    public static final AtomicLong cHk = new AtomicLong(0);
    public static final long Czi = System.currentTimeMillis();
    public static long Ofk = 0;
    public volatile boolean pFY = false;
    public volatile boolean ax = false;

    public void ax() {
        if (this.id == null || !this.id.isAlive()) {
            return;
        }
        synchronized (this) {
            try {
                if (this.id != null && this.id.isAlive()) {
                    if (this.LQ != null) {
                        this.LQ.removeCallbacksAndMessages(null);
                    }
                    this.id.gb(false);
                    this.id.quitSafely();
                    this.id = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean gq() {
        try {
            if (this.id != null || com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY()) {
                return false;
            }
            synchronized (this) {
                if (this.id != null) {
                    return false;
                }
                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("--start LogThread--");
                this.id = new com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax(this.Rct);
                this.id.start();
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq(th.getMessage());
            return false;
        }
    }

    public void jK() {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(gq.vA(), 1);
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("flushMemoryAndDB()");
        final com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax axVar = this.id;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (axVar != null) {
                axVar.ax(2);
                return;
            }
            return;
        }
        jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.ax("discard flush");
            return;
        }
        Executor executorGq = jKVarYM.gq();
        if (executorGq == null) {
            executorGq = jKVarYM.jK();
        }
        if (executorGq != null) {
            executorGq.execute(new com.bytedance.sdk.component.cHk.pFY.gb.jK.ax("flush") { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.3
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax axVar2 = axVar;
                    if (axVar2 != null) {
                        axVar2.ax(2);
                    }
                }
            });
        }
    }

    private gq() {
        Comparator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> comparator = new Comparator<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb>() { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int compare(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar2) {
                return gq.this.gb(gbVar, gbVar2);
            }
        };
        this.Is = comparator;
        this.Rct = new PriorityBlockingQueue<>(8, comparator);
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.cHk.pFY.gb.gq.gb> gb() {
        return this.Rct;
    }

    public void pFY() {
        gq();
        jK();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar2) {
        long jGb;
        long jPFY;
        long jPFY2;
        long jGb2;
        if (gbVar == null) {
            return gbVar2 == null ? 0 : -1;
        }
        if (gbVar2 == null) {
            return 1;
        }
        if (gbVar.jK() == gbVar2.jK()) {
            if (gbVar.gb() != null) {
                jGb = gbVar.gb().gb();
                jPFY = gbVar.gb().pFY();
            } else {
                jGb = 0;
                jPFY = 0;
            }
            if (gbVar2.gb() != null) {
                jGb2 = gbVar2.gb().gb();
                jPFY2 = gbVar2.gb().pFY();
            } else {
                jPFY2 = 0;
                jGb2 = 0;
            }
            if (jGb == 0 || jGb2 == 0) {
                return 0;
            }
            long j = jGb - jGb2;
            if (Math.abs(j) > 2147483647L) {
                return 0;
            }
            if (j != 0) {
                return (int) j;
            }
            if (jPFY == 0 || jPFY2 == 0) {
                return 0;
            }
            return (int) (jPFY - jPFY2);
        }
        return gbVar.jK() - gbVar2.jK();
    }

    public void gb(Handler handler) {
        this.LQ = handler;
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        gq();
        jK jKVarYM = Ofk.Czi().YM();
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax axVar = this.id;
        if (axVar != null) {
            gb(jKVarYM, gbVar);
            axVar.gb(gbVar, gbVar.jK() == 4);
        }
    }

    private void gb(final jK jKVar, com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        if (jKVar != null) {
            try {
                if (jKVar.Czi()) {
                    final long jPFY = (gbVar == null || gbVar.gb() == null) ? 0L : gbVar.gb().pFY();
                    if (jPFY == 1) {
                        Ofk = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongSNp = gq.sNp();
                    com.bytedance.sdk.component.cHk.pFY.gb.ax.pFY.gb(atomicLongSNp, 1);
                    if (atomicLongSNp.get() == 200) {
                        try {
                            if (Looper.getMainLooper() == Looper.myLooper()) {
                                Executor executorGq = jKVar.gq();
                                if (executorGq == null) {
                                    executorGq = jKVar.jK();
                                }
                                if (executorGq != null) {
                                    executorGq.execute(new com.bytedance.sdk.component.cHk.pFY.gb.jK.ax(CrashEvent.e) { // from class: com.bytedance.sdk.component.cHk.pFY.gb.pFY.gq.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            gq.this.gb(jKVar, jPFY);
                                        }
                                    });
                                }
                            } else {
                                com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("==> monitor upload index1:".concat(String.valueOf(jPFY)));
                                gb(jKVar, jPFY);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(jK jKVar, long j) {
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax axVar = this.id;
        if (jKVar == null || axVar == null) {
            return;
        }
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.gb.gb gbVar = gq;
        axVar.gb(jKVar.gb(gbVar.pFY(j)), true);
        gbVar.QLD();
    }
}
