package com.bytedance.sdk.component.jK.pFY;

import com.bytedance.sdk.component.jK.jK;
import com.bytedance.sdk.component.jK.pn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY implements jK {
    private boolean ax;
    private String gb;
    private pn gq;
    private boolean pFY;

    @Override // com.bytedance.sdk.component.jK.jK
    public boolean ax() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.component.jK.jK
    public String gb() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.jK.jK
    public boolean pFY() {
        return this.pFY;
    }

    public pFY(String str, boolean z, boolean z2, pn pnVar) {
        this.gb = str;
        this.pFY = z;
        this.ax = z2;
        this.gq = pnVar;
    }
}
