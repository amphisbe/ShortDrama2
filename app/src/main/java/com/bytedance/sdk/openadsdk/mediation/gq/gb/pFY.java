package com.bytedance.sdk.openadsdk.mediation.gq.gb;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY {
    private gb ax;
    private boolean gb;
    private boolean gq;
    private gb pFY;

    private synchronized void pFY(@NonNull gb gbVar) {
        try {
            if (this.gb && gbVar != null && gbVar.pFY != 2) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationLink", "unLink : " + gbVar.gb);
                gb gbVar2 = gbVar.ax;
                gb gbVar3 = gbVar.gq;
                if (gbVar3 == null) {
                    this.pFY = gbVar2;
                } else {
                    gbVar3.ax = gbVar2;
                    gbVar.gq = null;
                }
                if (gbVar2 == null) {
                    this.ax = gbVar3;
                } else {
                    gbVar2.gq = gbVar3;
                    gbVar.ax = null;
                }
                gq();
            }
        } finally {
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVar) {
        if (jKVar != null) {
            this.gb = jKVar.jK();
        }
    }

    public boolean ax() {
        return this.gb;
    }

    public synchronized void gb(@NonNull gb gbVar) {
        try {
            if (this.gb && gbVar != null) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationLink", "addNewNodeLink : " + gbVar.gb);
                gb gbVar2 = this.ax;
                gbVar.gq = gbVar2;
                this.ax = gbVar;
                if (gbVar2 == null) {
                    this.pFY = gbVar;
                } else {
                    gbVar2.ax = gbVar;
                }
                gq();
            }
        } finally {
        }
    }

    public static class gb {
        gb ax;
        public String gb;
        gb gq;
        int pFY;

        public gb() {
            this.gb = "";
            this.pFY = 1;
        }

        public gb(String str, int i) {
            this.gb = str;
            this.pFY = i;
        }
    }

    private void gq() {
        if (com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().Ofk() || com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().id()) {
            gb gbVar = this.pFY;
            StringBuilder sb = new StringBuilder();
            if (gbVar != null) {
                sb.append(gbVar.gb);
                sb.append("->");
                while (true) {
                    gbVar = gbVar.ax;
                    if (gbVar != null) {
                        sb.append(gbVar.gb);
                        sb.append("->");
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationLink", sb);
                        return;
                    }
                }
            }
        }
    }

    public synchronized void gb(@NonNull gb gbVar, int i) {
        int i2;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gq("PAGMediationLink", "updateNodeStatusLink : " + gbVar.gb + " , status " + i);
        if (this.gb && (i2 = gbVar.pFY) != 2 && i2 != 3) {
            gbVar.pFY = i;
            if (i == 2) {
                this.gq = true;
            } else {
                if (i == 3) {
                    pFY(gbVar);
                }
            }
        }
    }

    public synchronized boolean pFY() {
        if (!this.gb) {
            return false;
        }
        return this.gq;
    }

    public synchronized void gb(List<kf> list) {
        try {
            HashSet hashSet = new HashSet();
            Iterator<kf> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().YM());
            }
            gb gbVar = this.pFY;
            while (gbVar != null) {
                gb gbVar2 = gbVar.ax;
                if (!hashSet.contains(gbVar.gb)) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb("PAGMediationLink", "bidding callback filter id: ".concat(String.valueOf(hashSet)));
                    pFY(gbVar);
                }
                gbVar = gbVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean gb() {
        gb gbVar = this.pFY;
        if (gbVar == null) {
            return false;
        }
        for (gb gbVar2 = gbVar; gbVar2 != null; gbVar2 = gbVar2.ax) {
            if (gbVar2.pFY == 2) {
                return true;
            }
            if (gbVar.pFY == 1) {
                return false;
            }
        }
        return false;
    }
}
