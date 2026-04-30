package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK extends gq {
    int Ofk;
    private List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id> id;

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id> list = this.id;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id> it = list.iterator();
        while (it.hasNext()) {
            it.next().gb(this.pFY, new id.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.3
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id.gb
                public void gb() {
                    jK.this.gb(false, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null);
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, boolean z) {
                    jK.this.gb(pfy, z);
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id.gb
                public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                    jK.this.gb(true, axVar);
                }
            });
        }
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "cb start request");
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pgm_client_load") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.1
            @Override // java.lang.Runnable
            public void run() {
                List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list = jK.this.gq;
                if ((list == null || list.isEmpty()) && (jK.this.id == null || jK.this.id.isEmpty())) {
                    jK.this.gb.gb();
                    return;
                }
                int size = jK.this.gq.size();
                jK jKVar = jK.this;
                jKVar.Ofk = jKVar.id.size() + size;
                for (int i = 0; i < size; i++) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy = jK.this.gq.get(i);
                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb start request inner");
                    jK.this.gb(pfy);
                }
                jK.this.ax();
            }
        });
    }

    public jK(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, gb gbVar) {
        super(is, chk, axVar, gqVar, pfy, gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gq
    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        this.gq = gqVar.pFY();
        this.id = gqVar.gq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.pFY(new com.bytedance.sdk.component.Ofk.Ofk("pgm_client_load") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb start request real");
                jK.this.jK.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(jK.this.pFY, pfy), new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.2.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb fill");
                        jK.this.gb(true, axVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        if (!jK.this.Czi.Czi()) {
                            jK.this.ax.gb(axVar);
                        }
                        if (jK.this.pFY.BPf().QLD()) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb fill fail code:", Integer.valueOf(gbVar.gb), "msg:", gbVar.pFY);
                        jK.this.gb(false, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy, final boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfy.pFY(), true);
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.pFY(new com.bytedance.sdk.component.Ofk.Ofk("pgm_client_load") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb start request real");
                jK.this.jK.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(jK.this.pFY, pfy).gb(z ? 1 : 2), new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.jK.4.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        synchronized (com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfy.pFY(), false);
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb fill");
                        jK.this.gb(true, axVar);
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        if (!jK.this.Czi.Czi()) {
                            jK.this.ax.gb(axVar);
                        }
                        if (jK.this.pFY.BPf().QLD()) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                        synchronized (com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.pFY.gb.gb(pfy.pFY(), false);
                        }
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, pfy.pFY(), "cb fill fail code:", Integer.valueOf(gbVar.gb), "msg:", gbVar.pFY);
                        jK.this.gb(false, (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax) null);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(boolean z, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        if (z) {
            try {
                this.cHk = 1;
                this.ax.gb(axVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i = this.Ofk - 1;
        this.Ofk = i;
        if (i == 0) {
            if (!z && this.cHk != 1) {
                this.cHk = 2;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "cb all has result, cb finish");
            this.gb.gb();
        }
    }
}
