package com.bytedance.sdk.component.cHk.pFY.gb;

import android.content.Context;
import android.os.Looper;
import com.bytedance.sdk.component.utils.eo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq {
    public static final gq gb = new gq();

    private void pFY(gb gbVar, Context context) {
        ax.gb(context, "context == null");
        ax.gb(gbVar, "AdLogConfig == null");
        ax.gb(gbVar.gq(), "AdLogDepend ==null");
    }

    private boolean ax() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public void gb(gb gbVar, Context context) {
        pFY(gbVar, context);
        Ofk.Czi().gb(context);
        Ofk.Czi().gb(gbVar.LQ());
        Ofk.Czi().pFY(gbVar.Czi());
        Ofk.Czi().ax(gbVar.Ofk());
        Ofk.Czi().gb(gbVar.pFY());
        Ofk.Czi().gq(gbVar.id());
        Ofk.Czi().jK(gbVar.cHk());
        Ofk.Czi().gb(gbVar.gb() == null ? com.bytedance.sdk.component.cHk.pFY.gb.gb.gb.jK.gb : gbVar.gb());
        Ofk.Czi().pFY(gbVar.Is());
        Ofk.Czi().gb(gbVar.gq());
        Ofk.Czi().gb(gbVar.ax());
        Ofk.Czi().gb(gbVar.jK());
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.gb(gbVar.Db());
        com.bytedance.sdk.component.cHk.pFY.gb.pFY.ax.ax.pFY(gbVar.Rct());
        gb(gbVar);
    }

    private void pFY(final com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        final jK jKVarYM = Ofk.Czi().YM();
        if (gbVar == null || jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null) {
            return;
        }
        if (Ofk.Czi().pFY()) {
            boolean zGb = gb(Ofk.Czi().cHk(), jKVarYM);
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("dispatchEvent mainProcess:".concat(String.valueOf(zGb)));
            if (zGb) {
                Ofk.Czi().gb(gbVar);
                return;
            }
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("sub thread dispatch:" + ax());
            if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.pFY.gb.jK.ax("dispatchEvent") { // from class: com.bytedance.sdk.component.cHk.pFY.gb.gq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.this.gb(gbVar, jKVarYM.cHk());
                    }
                });
                return;
            } else {
                gb(gbVar, jKVarYM.cHk());
                return;
            }
        }
        Ofk.Czi().gb(gbVar);
    }

    public void pFY() {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("flushMemoryAndDB");
        Ofk.Czi().Is();
    }

    private void gb(gb gbVar) {
        Executor executorJK;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.pFY()) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb();
            return;
        }
        jK jKVarGq = gbVar.gq();
        if (jKVarGq == null || !com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.pFY() || (executorJK = jKVarGq.jK()) == null) {
            return;
        }
        executorJK.execute(new Runnable() { // from class: com.bytedance.sdk.component.cHk.pFY.gb.gq.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.cHk.pFY.gb.ax.gb.gb();
            }
        });
    }

    public void gb(boolean z) {
        Ofk.Czi().gb(z);
    }

    private boolean gb(Context context, jK jKVar) {
        if (context == null || jKVar == null) {
            return false;
        }
        if (jKVar.cHk() == 2) {
            return true;
        }
        if (jKVar.cHk() == 1) {
            return jKVar.LQ();
        }
        try {
            return eo.gb(context);
        } catch (Throwable th) {
            com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gq(th.getMessage());
            return true;
        }
    }

    public void gb() {
        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("EventMultiUtils start");
        final jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null) {
            return;
        }
        if (Ofk.Czi().pFY()) {
            if (gb(Ofk.Czi().cHk(), jKVarYM)) {
                Ofk.Czi().id();
                return;
            } else if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.pFY.gb.jK.ax("start") { // from class: com.bytedance.sdk.component.cHk.pFY.gb.gq.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.component.cHk.pFY.gb.ax.ax.gb("TTExecutor start");
                        gq.this.gb(jKVarYM.cHk());
                    }
                });
                return;
            } else {
                gb(jKVarYM.cHk());
                return;
            }
        }
        Ofk.Czi().id();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY.gb.gb();
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY.pFY.gb();
        }
    }

    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar) {
        pFY(gbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.cHk.pFY.gb.gq.gb gbVar, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY.gb.gb(gbVar);
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.pFY.gb.pFY.pFY.pFY.gb(gbVar);
        }
    }
}
