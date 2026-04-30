package com.bytedance.adsdk.gb.pFY.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ZMn implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    protected com.bytedance.adsdk.gb.pFY.gq.ax ax;
    protected com.bytedance.adsdk.gb.pFY.pFY.gb gb;
    protected com.bytedance.adsdk.gb.pFY.pFY.gb pFY;

    public void gb(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar) {
        this.gb = gbVar;
    }

    public void pFY(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar) {
        this.pFY = gbVar;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        return this.gb.pFY() + this.ax.gb() + this.pFY.pFY();
    }

    public ZMn(com.bytedance.adsdk.gb.pFY.gq.ax axVar) {
        this.ax = axVar;
    }

    public String toString() {
        return pFY();
    }
}
