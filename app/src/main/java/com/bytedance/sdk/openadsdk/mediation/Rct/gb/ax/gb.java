package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import android.os.SystemClock;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> Czi;
    private volatile boolean LQ;
    private com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq Ofk;
    protected Is ax;
    private jK cHk;
    protected Czi gb;
    protected ax gq;
    protected InterfaceC0306gb jK;
    protected cHk pFY;
    private final AtomicBoolean id = new AtomicBoolean(false);
    private final Runnable Is = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.1
        @Override // java.lang.Runnable
        public void run() {
            gb.this.pFY(true);
        }
    };
    private final pFY Rct = new pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.2
        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.pFY
        public void gb() {
            gb.this.pFY(false);
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0306gb {
        void gb();

        void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar);
    }

    public interface pFY {
        void gb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void pFY(boolean z) {
        Czi czi;
        cHk chk;
        try {
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "load ad timeout");
                Czi czi2 = this.gb;
                if (czi2 != null) {
                    czi2.gb(true);
                }
                this.Czi.gb(true);
            } else {
                jK jKVar = this.cHk;
                if ((jKVar != null && !jKVar.gb()) || (((czi = this.gb) != null && !czi.gb()) || ((chk = this.pFY) != null && !chk.gb()))) {
                    return;
                }
            }
            if (this.id.get()) {
                return;
            }
            this.id.set(true);
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().removeCallbacks(this.Is);
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "final judge");
            if (this.gq.gq() == 0) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "All code positions fail");
                gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)));
                return;
            }
            final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarPFY = this.gq.pFY();
            if (!axVarPFY.ax() || axVarPFY.gb()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "load success, count: ", Integer.valueOf(this.gq.gq()));
                gb((com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
            } else {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "top is sb, bidadm ad");
                this.gb.gb(axVarPFY, new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.3
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                        gb.this.gq.pFY(axVarPFY);
                        synchronized (gb.class) {
                            try {
                                if (gb.this.gq.gq() > 0) {
                                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, gb.this.ax.jK(), "load success, bidadm failed, but has other ad, count: ", Integer.valueOf(gb.this.gq.gq()));
                                    gb.this.gb((com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
                                } else {
                                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, gb.this.ax.jK(), "load success, bidadm failed, all ad load failed");
                                    gb.this.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gb(20005, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(20005)));
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        if (!gb.this.LQ) {
                            gb.this.gq.gb(axVar);
                        }
                        if (gb.this.ax.BPf().QLD()) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, gb.this.ax.jK(), "load success, bidadm success count: ", Integer.valueOf(gb.this.gq.gq()));
                        gb.this.gb((com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean id() {
        ax axVarGb;
        if (!this.ax.Db() || (!(this.Ofk.eo() == 2 || this.Ofk.eo() == 3) || (axVarGb = com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(this.ax.jK())) == null)) {
            return false;
        }
        this.gq = axVarGb;
        this.ax.gb(axVarGb.gb());
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax);
        gb((com.bytedance.sdk.openadsdk.mediation.pFY.gb) null);
        return true;
    }

    public boolean Czi() {
        return this.LQ;
    }

    public boolean ax() {
        return this.gq.Czi();
    }

    public ax cHk() {
        return this.gq;
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gq() {
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.ax);
        ArrayList arrayList = new ArrayList();
        while (this.gq.gq() > 0) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarAx = this.gq.ax();
            if (axVarAx.CJb()) {
                return axVarAx;
            }
            axVarAx.ED();
            arrayList.add(axVarAx);
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(arrayList, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
        return null;
    }

    public gb(com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, Is is) {
        this.Czi = chk;
        this.ax = is;
        this.gq = new ax(is);
        this.Ofk = is.BPf();
    }

    private boolean Ofk() {
        if (com.bytedance.sdk.openadsdk.mediation.gq.cHk.gb.gb().pFY()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK() + "request too frequent, triggers the fusion mechanism");
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax);
            gb(new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gb(40043, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40043)));
            return true;
        }
        if (!Db.gb().Ofk(this.ax.jK())) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "Advertising in request trigger frequency interception ...");
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.Czi cziLQ = Db.gb().LQ(this.ax.jK());
            Pair<String, String> pairCHk = Db.gb().cHk(this.ax.jK());
            if (cziLQ != null && pairCHk != null) {
                com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(40041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40041), (String) pairCHk.second, (String) pairCHk.first);
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax);
                gb(pfy);
            }
            return true;
        }
        if (!Db.gb().ax(this.ax.jK()) && this.ax.Rct() == 1) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, "Advertising request trigger time interval ...");
            com.bytedance.sdk.openadsdk.mediation.gq.Czi.id idVarJK = Db.gb().jK(this.ax.jK());
            if (idVarJK != null) {
                String strGb = com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40042);
                StringBuilder sb = new StringBuilder();
                sb.append(Db.gb().gb(this.ax.jK()));
                com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq gqVar = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.gq(40042, strGb, sb.toString(), idVarJK.Rct());
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax);
                gb(gqVar);
            }
            return true;
        }
        return false;
    }

    public static gb gb(com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, Is is) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarBPf = is.BPf();
        if (gqVarBPf != null && gqVarBPf.QLD()) {
            return new com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.pFY(chk, is);
        }
        return new gb(chk, is);
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax jK() {
        if (!com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().jK()) {
            return null;
        }
        while (this.gq.gq() > 0) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarPFY = this.gq.pFY();
            if (axVarPFY.CJb()) {
                return axVarPFY;
            }
            this.gq.pFY(axVarPFY);
        }
        return null;
    }

    public void gb(InterfaceC0306gb interfaceC0306gb) {
        gb gbVar;
        int iFw;
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.ax.jK(), "load ad start");
        this.jK = interfaceC0306gb;
        if (Ofk() || id()) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax);
        long jBwT = this.Ofk.bwT();
        if (this.ax.Is() == 3 && (iFw = this.ax.fw()) != 0) {
            long j = iFw;
            if (j < jBwT) {
                jBwT = j;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(this.Is, jBwT);
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> listPFY = this.Ofk.pFY();
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.id> listGq = this.Ofk.gq();
        if ((listPFY == null || listPFY.isEmpty()) && (listGq == null || listGq.isEmpty())) {
            gbVar = this;
        } else {
            jK jKVar = new jK(this.ax, this.Czi, this.gq, this.Ofk, this.Rct, this);
            gbVar = this;
            gbVar.cHk = jKVar;
            jKVar.pFY();
        }
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> listAx = gbVar.Ofk.ax();
        if (listAx != null && !listAx.isEmpty()) {
            Ofk ofk = new Ofk(gbVar.ax, gbVar.Czi, gbVar.gq, gbVar.Ofk, gbVar.Rct, gbVar);
            gbVar.pFY = ofk;
            ofk.pFY();
        }
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> listGb = gbVar.Ofk.gb();
        if (listGb == null || listGb.isEmpty()) {
            return;
        }
        Czi czi = new Czi(gbVar.ax, gbVar.Czi, gbVar.gq, gbVar.Ofk, gbVar.Rct, gbVar);
        gbVar.gb = czi;
        czi.gb(gbVar.pFY);
    }

    public Map<String, Object> pFY() {
        PAGMBaseAd pAGMBaseAdCzi;
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarPFY = this.gq.pFY();
        if (axVarPFY == null || (pAGMBaseAdCzi = axVarPFY.Czi()) == null) {
            return null;
        }
        return pAGMBaseAdCzi.getMediaExtraInfo();
    }

    public String gb() {
        Is is = this.ax;
        if (is != null) {
            return is.jK();
        }
        return "";
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        if (gbVar == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarPFY = this.gq.pFY();
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarPFY, this.gq.jK(), this.gq.cHk(), this.ax, (com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax) null);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax, axVarPFY, SystemClock.elapsedRealtime() - this.ax.ZMn(), (com.bytedance.sdk.openadsdk.mediation.Rct.Czi.ax) null);
            this.jK.gb();
        } else {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.ax, gbVar, SystemClock.elapsedRealtime() - this.ax.ZMn());
            this.jK.gb(gbVar);
        }
        cHk chk = this.pFY;
        if (chk != null) {
            chk.ax();
        }
    }

    public void gb(boolean z) {
        this.LQ = z;
    }
}
