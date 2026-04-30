package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pn {
    private gq ax;
    private final String cHk;
    private final boolean gb;
    private gq gq;
    private final ArrayList<gq> jK = new ArrayList<>();
    private final boolean pFY;

    public void gb(gq gqVar) {
        this.jK.add(gqVar);
    }

    public void pFY(gq gqVar) {
        this.ax = gqVar;
        this.gq = gqVar;
    }

    public void gb() {
        if (this.gb || this.pFY) {
            ax();
        }
    }

    public pn(String str, boolean z, boolean z2) {
        this.cHk = str;
        this.gb = z;
        this.pFY = z2;
    }

    private void ax() {
        double dGb = com.bytedance.sdk.openadsdk.mediation.gq.gb.Is.gb().gb(this.cHk, this.ax.MW(), this.ax.oD());
        com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.kf().gb(this.cHk, String.valueOf(dGb));
        if (this.gb) {
            gq gqVar = this.ax;
            if (gqVar != null && dGb != -1.0d) {
                int iUF = gqVar.UF();
                int iXia = this.ax.Xia();
                if (iUF != -1 && iXia != -1 && dGb <= iUF && dGb > iXia) {
                    this.ax.gb(dGb);
                    return;
                } else {
                    gb(dGb);
                    return;
                }
            }
            this.ax = this.gq;
        }
    }

    public gq pFY() {
        return this.ax;
    }

    public void gb(ax axVar, String str) {
        if (this.gb || this.pFY) {
            com.bytedance.sdk.openadsdk.mediation.gq.gb.Is.gb().gb(axVar, str, this.gq.MW());
            ax();
        }
    }

    private void gb(double d) {
        gq next;
        Iterator<gq> it = this.jK.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iUF = next.UF();
            int iXia = next.Xia();
            if (iUF != -1 && iXia != -1 && d <= iUF && d > iXia) {
                next.gb(d);
                break;
            }
        }
        if (next == null) {
            this.ax = this.gq;
        } else {
            this.ax = next;
        }
    }
}
