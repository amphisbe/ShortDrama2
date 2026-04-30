package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.component.cHk;
import com.bytedance.sdk.openadsdk.core.CJb;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.Ofk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.eo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.lK;
import com.bytedance.sdk.openadsdk.core.model.pst;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.thinkup.core.common.oo0.on;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Czi implements rpe.gb {
    private PAGAppOpenAdLoadListener Czi;
    private boolean Is;
    private int Ofk;
    private final cHk ax;
    private AdSlot cHk;
    private final Context gb;
    private final ED<com.bytedance.sdk.openadsdk.gq.gb> pFY;
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private int jK = 0;
    private volatile int id = 0;
    private final pst LQ = new pst();

    private void ax(final AdSlot adSlot) {
        final Xia xiaPFY = Xia.pFY();
        lK lKVar = new lK();
        lKVar.Is = this.LQ;
        lKVar.gq = 1;
        lKVar.id = 2;
        this.pFY.gb(adSlot, lKVar, 3, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.Czi.1
            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                Czi.this.id = 3;
                Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                Czi.this.gb(gbVar, axVar, adSlot, xiaPFY);
            }
        });
    }

    private void gq(final AdSlot adSlot) {
        final Xia xiaPFY = Xia.pFY();
        lK lKVar = new lK();
        lKVar.Is = this.LQ;
        lKVar.gq = 1;
        lKVar.id = 2;
        this.pFY.gb(adSlot, lKVar, 3, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.Czi.2
            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                Czi.this.id = 3;
                Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                Czi.this.gb(gbVar, axVar, adSlot, xiaPFY);
            }
        });
    }

    private void pFY(@NonNull AdSlot adSlot) {
        this.id = 1;
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            ax(adSlot);
        } else {
            gq(adSlot);
        }
    }

    public Czi(Context context) {
        if (context != null) {
            this.gb = context.getApplicationContext();
        } else {
            this.gb = ZMn.gb();
        }
        this.pFY = ZMn.ax();
        this.ax = cHk.gb(this.gb);
    }

    public static Czi gb(Context context) {
        return new Czi(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        final Xia xiaPFY = Xia.pFY();
        lK lKVar = new lK();
        lKVar.Is = this.LQ;
        lKVar.gq = 1;
        lKVar.id = 2;
        this.id = 1;
        this.pFY.gb(this.cHk, lKVar, 3, (CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.Czi.5
            boolean gb = false;

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public String gb() {
                return Czi.this.ax.ax(Czi.this.jK);
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.CJb
            public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
                bwT bwtCHk;
                if (gbVar != null && gbVar.jK() && (bwtCHk = gbVar.cHk()) != null) {
                    boolean zJK = bwT.jK(bwtCHk);
                    if (!bwtCHk.lw() && zJK && TextUtils.isEmpty(Czi.this.ax.gb(bwtCHk))) {
                        this.gb = false;
                        com.bytedance.sdk.openadsdk.component.gq.gb.pFY(gbVar.cHk());
                    } else {
                        this.gb = true;
                    }
                    com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(bwtCHk);
                }
                return this.gb;
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(int i, String str) {
                Czi.this.id = 3;
                Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
            public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                if (this.gb) {
                    Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 101, gbVar.cHk(), (com.bytedance.sdk.openadsdk.core.model.gb) null));
                } else {
                    Czi czi = Czi.this;
                    czi.gb(gbVar, axVar, czi.cHk, xiaPFY);
                }
            }
        });
    }

    public void gb(@NonNull AdSlot adSlot, com.bytedance.sdk.openadsdk.common.cHk chk, int i) {
        if (chk == null) {
            return;
        }
        if (i <= 0) {
            i = 3500;
        }
        this.cHk = adSlot;
        this.LQ.gb = !TextUtils.isEmpty(adSlot.getBidAdm());
        if (chk instanceof PAGAppOpenAdLoadListener) {
            this.Czi = (PAGAppOpenAdLoadListener) chk;
        }
        this.jK = gb(this.cHk);
        this.Ofk = i;
        this.LQ.gb(Xia.pFY());
        if (this.LQ.gb) {
            pFY(this.cHk);
        } else {
            new rpe(pn.pFY().getLooper(), this).sendEmptyMessageDelayed(1, i);
            gb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        bwT bwtGq = this.ax.gq(this.jK);
        if (bwtGq != null) {
            if (bwtGq.MIe() == null) {
                bwtGq.gb(this.cHk);
            }
            com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(bwtGq);
            boolean zJK = bwT.jK(bwtGq);
            if (!bwtGq.lw() && zJK) {
                if (TextUtils.isEmpty(this.ax.gb(bwtGq))) {
                    gb(false);
                    com.bytedance.sdk.openadsdk.component.gq.gb.pFY(bwtGq);
                    return;
                } else {
                    gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 101, bwtGq, (com.bytedance.sdk.openadsdk.core.model.gb) null));
                    return;
                }
            }
            gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 101, bwtGq, (com.bytedance.sdk.openadsdk.core.model.gb) null));
            return;
        }
        gb(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar, AdSlot adSlot, Xia xia) {
        this.id = 2;
        if (gbVar != null && gbVar.gq() != null && gbVar.gq().size() != 0) {
            final bwT bwt = gbVar.gq().get(0);
            long jCP = bwt.cP();
            this.LQ.pFY = jCP;
            boolean zCzi = bwT.Czi(bwt);
            if (bwt.lw()) {
                gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
                return;
            }
            if (!zCzi && !bwt.Hb()) {
                if (bwT.jK(bwt)) {
                    int iLQ = ZMn.gq().LQ();
                    if (iLQ != 1 && iLQ != 3) {
                        gb(bwt, adSlot, !this.LQ.gb, gbVar);
                        if (this.LQ.gb) {
                            com.bytedance.sdk.openadsdk.kf.ax.gb(bwt, xia.gq());
                            if (jCP == 0) {
                                this.LQ.gb(2);
                                gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
                                return;
                            } else {
                                pn.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.Czi.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Czi.this.LQ.gb(2);
                                        Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
                                    }
                                }, jCP);
                                return;
                            }
                        }
                        return;
                    }
                    pst pstVar = this.LQ;
                    pstVar.pFY = -1L;
                    pstVar.gb(3);
                    gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
                    gb(bwt, adSlot, false, gbVar);
                    return;
                }
                pst pstVar2 = this.LQ;
                pstVar2.pFY = -1L;
                pstVar2.gb(3);
                gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
                gb(bwt, false, gbVar);
                return;
            }
            gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar));
            if (bwT.jK(bwt)) {
                gb(bwt, adSlot, false, gbVar);
                return;
            } else {
                gb(bwt, false, gbVar);
                return;
            }
        }
        this.id = 3;
        gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, Ofk.gb(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)));
        axVar.gb(-3);
        axVar.ax(3);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
    }

    private void gb() {
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.Czi.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
                    Czi.this.pFY();
                } else {
                    Czi.this.ax();
                }
            }
        });
    }

    private void gb(boolean z) {
        if (z) {
            this.ax.cHk(this.jK);
        }
        pFY(this.cHk);
    }

    private void gb(@NonNull final bwT bwt, AdSlot adSlot, final boolean z, final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        this.ax.gb(bwt, adSlot, this.LQ, new cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.component.Czi.6
            @Override // com.bytedance.sdk.openadsdk.component.cHk.pFY
            public void gb() {
                if (z) {
                    Czi.this.id = 4;
                    com.bytedance.sdk.openadsdk.component.jK.pFY pfy = new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar);
                    pfy.gb(true);
                    Czi.this.gb(pfy);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.cHk.pFY
            public void gb(int i, String str) {
                if (z) {
                    Czi.this.id = 5;
                    Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, on.n, Ofk.gb(on.n)));
                }
            }
        });
    }

    private void gb(@NonNull final bwT bwt, final boolean z, final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        this.ax.gb(bwt, this.LQ, new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.component.Czi.7
            @Override // com.bytedance.sdk.openadsdk.component.cHk.gb
            public void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
                if (z) {
                    Czi.this.id = 4;
                    com.bytedance.sdk.openadsdk.component.jK.pFY pfy2 = new com.bytedance.sdk.openadsdk.component.jK.pFY(1, 100, bwt, gbVar);
                    pfy2.gb(true);
                    Czi.this.gb(pfy2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.cHk.gb
            public void gb() {
                if (z) {
                    Czi.this.id = 5;
                    Czi.this.gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(2, 100, on.n, Ofk.gb(on.n)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.component.jK.pFY pfy) {
        int iPFY = pfy.pFY();
        int iAx = pfy.ax();
        if (!this.gq.compareAndSet(false, true)) {
            if (iPFY == 1 && iAx == 100 && !this.LQ.gb) {
                cHk.gb(ZMn.gb()).gb(new com.bytedance.sdk.openadsdk.component.jK.gb(this.jK, pfy.gq(), pfy.gb()));
                if (this.Is) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(pfy.gq(), 1, this.LQ);
                return;
            }
            return;
        }
        if (iPFY != 1) {
            if (iPFY == 2 || iPFY == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.Czi;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(pfy.jK(), pfy.cHk());
                }
                if (iPFY == 3) {
                    com.bytedance.sdk.openadsdk.component.gq.gb.gb(this.id, this.Ofk);
                    return;
                }
                return;
            }
            return;
        }
        if (iAx == 100 && !this.LQ.gb) {
            this.ax.gb(new com.bytedance.sdk.openadsdk.component.jK.gb(this.jK, pfy.gq(), pfy.gb()));
        }
        if (this.Czi != null) {
            this.Czi.onAdLoaded(new gq(this.gb, pfy.gq(), iAx == 101, this.cHk));
        }
        if (iAx == 101) {
            com.bytedance.sdk.openadsdk.component.gq.gb.gb(pfy.gq(), this.LQ.gb().gq());
        } else if (iAx == 100) {
            com.bytedance.sdk.openadsdk.component.gq.gb.gb(pfy.gq(), 0, this.LQ);
            this.Is = true;
        }
    }

    public int gb(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what != 1 || this.gq.get()) {
            return;
        }
        gb(new com.bytedance.sdk.openadsdk.component.jK.pFY(3, 102, 10002, Ofk.gb(10002)));
    }
}
