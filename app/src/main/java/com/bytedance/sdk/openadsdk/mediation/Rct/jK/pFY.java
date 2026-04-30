package com.bytedance.sdk.openadsdk.mediation.Rct.jK;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.Rct.cHk.gb;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private static volatile pFY gb;
    private final AtomicBoolean ax = new AtomicBoolean(false);
    private final List<Ofk> gq = new ArrayList();
    private int jK = -1;
    private final ax pFY = ax.gb();

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public boolean ax() {
        return this.ax.get();
    }

    public int gq() {
        int i = this.jK;
        if (i != -1) {
            return i;
        }
        if (jK.gb().gq().bwT()) {
            return 0;
        }
        int i2 = jK.gb().gq().ZMn().jK("is_config_from_assert") ? 1 : 2;
        this.jK = i2;
        return i2;
    }

    private pFY() {
    }

    public void pFY() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            jK.gb().gq().gb(true);
            gb(1, SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.ax.set(true);
            synchronized (this.gq) {
                try {
                    if (!this.gq.isEmpty()) {
                        for (final Ofk ofk : this.gq) {
                            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pamg_parsed") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ofk.gb();
                                }
                            });
                        }
                        this.gq.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "loadData", th2);
                gb(1, SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.ax.set(true);
                synchronized (this.gq) {
                    try {
                        if (!this.gq.isEmpty()) {
                            for (final Ofk ofk2 : this.gq) {
                                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pamg_parsed") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ofk2.gb();
                                    }
                                });
                            }
                            this.gq.clear();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                gb(1, SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.ax.set(true);
                synchronized (this.gq) {
                    try {
                        if (!this.gq.isEmpty()) {
                            for (final Ofk ofk3 : this.gq) {
                                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pamg_parsed") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ofk3.gb();
                                    }
                                });
                            }
                            this.gq.clear();
                        }
                        throw th4;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            }
        }
    }

    public void gb(JSONObject jSONObject, boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jSONObject == null) {
            return;
        }
        try {
            jK.gb().gq().gb(jSONObject, z);
        } catch (Throwable unused) {
        }
        gb(0, SystemClock.elapsedRealtime() - jElapsedRealtime);
    }

    private void gb(int i, long j) {
        try {
            com.bytedance.sdk.openadsdk.mediation.Rct.cHk.pFY.gb(i, j);
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pagm_adn_init") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(jK.gb().gq().pFY(false));
                    pFY.this.gb(jK.gb().gq().pFY(true));
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "initThirdSDKs", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Collection<com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb> collection) {
        if (collection.isEmpty()) {
            return;
        }
        for (final com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gbVar : collection) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new com.bytedance.sdk.component.Ofk.Ofk("pagm_adn_init") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.3
                @Override // java.lang.Runnable
                public void run() {
                    final String strGb = gbVar.ax().gb();
                    final cHk chkJK = com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.ax.gb().jK(strGb);
                    if (chkJK == null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, strGb, "adnAdapterInfoModel is null");
                        return;
                    }
                    int iAx = chkJK.ax();
                    if (iAx == cHk.gb || iAx == cHk.gq) {
                        chkJK.gb(cHk.pFY);
                        new com.bytedance.sdk.openadsdk.mediation.Rct.cHk.gb(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb()).gb(strGb, new gb.InterfaceC0305gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.3.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.cHk.gb.InterfaceC0305gb
                            public void gb(int i, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.gb(PAGMUserInfoForSegment.TAG, strGb, "init result: ", Integer.valueOf(i), " msg: ", gbVar2);
                                chkJK.gb(i, gbVar2);
                            }
                        });
                    }
                }
            });
        }
    }

    public void gb(Ofk ofk) {
        if (this.ax.get()) {
            ofk.gb();
            return;
        }
        synchronized (this.gq) {
            try {
                if (this.ax.get()) {
                    ofk.gb();
                } else {
                    this.gq.add(ofk);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(int i) {
        this.pFY.gb(i);
    }
}
