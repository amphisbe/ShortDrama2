package com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax;

import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class gq {
    protected final gb Czi;
    protected final ax ax;
    protected int cHk = 0;
    protected final gb.pFY gb;
    protected List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> gq;
    protected final com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> jK;
    protected final Is pFY;

    public abstract void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar);

    public boolean gb() {
        return this.cHk != 0;
    }

    public gq(Is is, com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.cHk<?> chk, ax axVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVar, gb.pFY pfy, gb gbVar) {
        this.pFY = is;
        this.jK = chk;
        this.ax = axVar;
        this.gb = pfy;
        this.Czi = gbVar;
        gb(gqVar);
    }
}
