package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class id extends gq implements cHk {
    private int Db;
    protected int Is;
    protected int LQ;
    protected Handler Ofk;
    protected boolean Rct;
    protected List<gb> id;
    private BigDecimal kf;
    private long pn;

    public static class gb {
        public int gb = 0;
        public BigDecimal pFY;

        public void gb(int i) {
            this.gb = i;
        }

        public gb(String str) {
            this.pFY = BigDecimal.valueOf(Double.parseDouble(str));
        }
    }

    public void gq() {
        if (gb()) {
            return;
        }
        for (int i = 0; i < this.LQ; i++) {
            if (this.id.get(i).gb == 0) {
                return;
            }
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf all failed");
        this.cHk = 2;
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void ax() {
        this.Ofk.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void pFY() {
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf start request");
        Handler handler = this.Ofk;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.1
                @Override // java.lang.Runnable
                public void run() {
                    int i = 0;
                    List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list = id.this.gq;
                    if (list == null || list.isEmpty()) {
                        id idVar = id.this;
                        idVar.cHk = 2;
                        idVar.gb.gb();
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, id.this.pFY.jK(), "wf empty callback");
                        return;
                    }
                    id.this.Is = Math.min(id.this.Db, id.this.LQ) - 1;
                    while (true) {
                        id idVar2 = id.this;
                        if (i > idVar2.Is) {
                            return;
                        }
                        idVar2.gb(i);
                        i++;
                    }
                }
            });
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf thread error callback");
        this.cHk = 2;
        this.gb.gb();
    }

    public id(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar) {
        super(is, chk, axVar, gqVar, pfy, gbVar);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gq
    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar) {
        this.gq = gqVar.ax();
        this.Ofk = com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.pFY();
        this.Db = gqVar.pn();
        this.pn = gqVar.Wm();
        this.id = new ArrayList();
        List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list = this.gq;
        if (list != null) {
            Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> it = list.iterator();
            while (it.hasNext()) {
                this.id.add(new gb(it.next().jK()));
            }
            this.LQ = this.id.size();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.cHk
    public void gb(final String str) {
        Handler handler;
        if (gb() || (handler = this.Ofk) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.2
            @Override // java.lang.Runnable
            public void run() {
                if (id.this.gb()) {
                    return;
                }
                id.this.kf = new BigDecimal(str);
                int i = 0;
                boolean z = false;
                while (true) {
                    if (i >= id.this.id.size()) {
                        break;
                    }
                    gb gbVar = id.this.id.get(i);
                    if (gbVar.pFY.compareTo(id.this.kf) < 0) {
                        id.this.LQ = i;
                        break;
                    } else {
                        if (gbVar.gb == 0) {
                            z = true;
                        }
                        i++;
                    }
                }
                for (int i2 = id.this.LQ; i2 < id.this.id.size(); i2++) {
                    id.this.id.get(i2).gb(4);
                }
                if (z) {
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, id.this.pFY.jK(), "sb break wf");
                id idVar = id.this;
                idVar.cHk = 2;
                idVar.gb.gb();
            }
        });
    }

    public void gb(final int i) {
        if (i < this.LQ && i < this.gq.size() && !gb() && !this.Rct) {
            final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy = this.gq.get(i);
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.ax(new com.bytedance.sdk.component.Ofk.Ofk("pagm_wf_adn_load") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.3
                @Override // java.lang.Runnable
                public void run() {
                    final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            id idVar = id.this;
                            int i2 = idVar.Is + 1;
                            idVar.Is = i2;
                            idVar.gb(i2);
                        }
                    };
                    com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, id.this.pFY.jK(), pfy.pFY(), "wf start request real");
                    com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk ofk = new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk(id.this.pFY, pfy);
                    id idVar = id.this;
                    idVar.Ofk.postDelayed(runnable, idVar.pn);
                    id.this.jK.gb(ofk, new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.3.2
                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, id.this.pFY.jK(), pfy.pFY(), "wf fill, now wf callback");
                            id.this.Ofk.removeCallbacks(runnable);
                            id.this.ax.gb(axVar);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            id.this.gb(true, i);
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void pFY(@NonNull com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
                            if (!id.this.Czi.Czi()) {
                                id.this.ax.gb(axVar);
                            }
                            if (id.this.pFY.BPf().QLD()) {
                                com.bytedance.sdk.openadsdk.mediation.Rct.gq.gq.gb().pFY(axVar);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gb
                        public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, id.this.pFY.jK(), pfy.pFY(), "wf fill fail code:", Integer.valueOf(gbVar.gb), "msg:", gbVar.pFY);
                            id.this.Ofk.removeCallbacks(runnable);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            id.this.gb(false, i);
                        }
                    });
                }
            });
        } else {
            gq();
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, this.pFY.jK(), "wf break");
        }
    }

    public void gb(boolean z, final int i) {
        if (z) {
            this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.4
                @Override // java.lang.Runnable
                public void run() {
                    if (i < id.this.id.size()) {
                        gb gbVar = id.this.id.get(i);
                        if (gbVar.gb != 4) {
                            gbVar.gb(1);
                            id idVar = id.this;
                            idVar.Rct = true;
                            idVar.cHk = 1;
                            idVar.gb.gb();
                        }
                    }
                }
            });
        } else {
            this.Ofk.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.id.5
                @Override // java.lang.Runnable
                public void run() {
                    if (i < id.this.id.size()) {
                        id.this.id.get(i).gb(2);
                    }
                    id idVar = id.this;
                    int i2 = idVar.Is + 1;
                    idVar.Is = i2;
                    idVar.gb(i2);
                }
            });
        }
    }
}
