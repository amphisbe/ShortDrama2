package com.bytedance.sdk.component.cHk.gb;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.eo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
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
        Ofk.Czi().gb(gbVar.gb() == null ? com.bytedance.sdk.component.cHk.gb.gb.gb.jK.gb : gbVar.gb());
        Ofk.Czi().pFY(gbVar.Is());
        Ofk.Czi().gb(gbVar.gq());
        Ofk.Czi().gb(gbVar.ax());
        Ofk.Czi().gb(gbVar.jK());
        com.bytedance.sdk.component.cHk.gb.pFY.ax.ax.gb(gbVar.Db());
        com.bytedance.sdk.component.cHk.gb.pFY.ax.ax.pFY(gbVar.Rct());
        gb(gbVar);
    }

    public void pFY() {
        final jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null) {
            return;
        }
        if (Ofk.Czi().pFY()) {
            if (gb(Ofk.Czi().cHk(), jKVarYM)) {
                Ofk.Czi().Is();
                return;
            } else if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.gb.jK.jK("stop") { // from class: com.bytedance.sdk.component.cHk.gb.gq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.this.pFY(jKVarYM.cHk());
                    }
                });
                return;
            } else {
                pFY(jKVarYM.cHk());
                return;
            }
        }
        Ofk.Czi().Is();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(int i) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.gb.pFY();
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY.pFY();
        }
    }

    private void pFY(final com.bytedance.sdk.component.cHk.gb.gq.gb gbVar) {
        final jK jKVarYM = Ofk.Czi().YM();
        if (gbVar == null || jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null) {
            return;
        }
        if (Ofk.Czi().pFY()) {
            if (gb(Ofk.Czi().cHk(), jKVarYM)) {
                Ofk.Czi().gb(gbVar);
                return;
            }
            ax();
            if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.gb.jK.jK("dispatchEvent") { // from class: com.bytedance.sdk.component.cHk.gb.gq.4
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

    private void gb(gb gbVar) {
        Executor executorJK;
        if (Looper.myLooper() != Looper.getMainLooper() && com.bytedance.sdk.component.cHk.gb.ax.gb.pFY()) {
            com.bytedance.sdk.component.cHk.gb.ax.gb.gb();
            return;
        }
        jK jKVarGq = gbVar.gq();
        if (jKVarGq == null || !com.bytedance.sdk.component.cHk.gb.ax.gb.pFY() || (executorJK = jKVarGq.jK()) == null) {
            return;
        }
        executorJK.execute(new Runnable() { // from class: com.bytedance.sdk.component.cHk.gb.gq.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.cHk.gb.ax.gb.gb();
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
            return jKVar.pn();
        }
        try {
            return eo.gb(context);
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public void gb() {
        final jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null) {
            return;
        }
        if (Ofk.Czi().pFY()) {
            if (gb(Ofk.Czi().cHk(), jKVarYM)) {
                Ofk.Czi().id();
                return;
            } else if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.gb.jK.jK("start") { // from class: com.bytedance.sdk.component.cHk.gb.gq.2
                    @Override // java.lang.Runnable
                    public void run() {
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
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.gb.gb();
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY.gb();
        }
    }

    public void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar) {
        pFY(gbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.component.cHk.gb.gq.gb gbVar, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.gb.gb(gbVar);
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY.gb(gbVar);
        }
    }

    public void gb(final String str, final List<String> list, final boolean z, Map<String, String> map, final int i, final String str2) {
        final jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null || !jKVarYM.Ofk()) {
            return;
        }
        if (jKVarYM.cHk() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (jKVarYM.cHk() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (Ofk.Czi().pFY() && !gb(Ofk.Czi().cHk(), jKVarYM)) {
            if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.gb.jK.jK("trackFailed") { // from class: com.bytedance.sdk.component.cHk.gb.gq.5
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.this.gb(str, (List<String>) list, z, jKVarYM.cHk(), i, str2);
                    }
                });
                return;
            } else {
                gb(str, list, z, jKVarYM.cHk(), i, str2);
                return;
            }
        }
        Ofk.Czi().gb(str, list, z, map, i, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, List<String> list, boolean z, int i, int i2, String str2) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.gb.gb(str, list, z);
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY.gb(str, list, z, i2, str2);
        }
    }

    public void gb(final String str, final boolean z) {
        final jK jKVarYM = Ofk.Czi().YM();
        if (jKVarYM == null || Ofk.Czi().cHk() == null || jKVarYM.gq() == null || !jKVarYM.Ofk() || (jKVarYM.cHk() == 0 && TextUtils.isEmpty(str))) {
            return;
        }
        if (Ofk.Czi().pFY() && !gb(Ofk.Czi().cHk(), jKVarYM)) {
            if (ax()) {
                jKVarYM.gq().execute(new com.bytedance.sdk.component.cHk.gb.jK.jK("trackFailed") { // from class: com.bytedance.sdk.component.cHk.gb.gq.6
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.this.gb(str, jKVarYM.cHk(), z);
                    }
                });
                return;
            } else {
                gb(str, jKVarYM.cHk(), z);
                return;
            }
        }
        Ofk.Czi().gb(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, int i, boolean z) {
        if (i == 0) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.gb.gb(str);
        } else if (i == 1) {
            com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY.gb(str, z);
        }
    }
}
