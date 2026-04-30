package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db {
    private jK ax;
    private final boolean gb;
    private final ArrayList<jK> gq = new ArrayList<>();
    private final String jK;
    private jK pFY;

    public void gb(jK jKVar) {
        this.gq.add(jKVar);
    }

    public void pFY(jK jKVar) {
        this.pFY = jKVar;
        this.ax = jKVar;
    }

    public void gb() {
        if (this.gb) {
            ax();
        }
    }

    public Db(String str, boolean z) {
        this.jK = str;
        this.gb = z;
    }

    private void ax() {
        double dGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.Is.gb().gb(this.jK, this.pFY.QLD(), this.pFY.jnv());
        jK jKVar = this.pFY;
        if (jKVar != null && dGb != -1.0d) {
            int iBn = jKVar.Bn();
            int iChH = this.pFY.ChH();
            if (iBn != -1 && iChH != -1 && dGb <= iBn && dGb > iChH) {
                this.pFY.ax(dGb);
                return;
            } else {
                gb(dGb);
                return;
            }
        }
        this.pFY = this.ax;
    }

    public jK pFY() {
        return this.pFY;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, String str) {
        if (this.gb) {
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Is.gb().gb(axVar, str, this.ax.QLD());
            ax();
        }
    }

    private void gb(double d) {
        jK next;
        Iterator<jK> it = this.gq.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iBn = next.Bn();
            int iChH = next.ChH();
            if (iBn != -1 && iChH != -1 && d <= iBn && d > iChH) {
                next.ax(d);
                break;
            }
        }
        if (next == null) {
            this.pFY = this.ax;
        } else {
            this.pFY = next;
        }
    }
}
