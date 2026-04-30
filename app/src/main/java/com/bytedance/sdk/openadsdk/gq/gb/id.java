package com.bytedance.sdk.openadsdk.gq.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
class id implements com.bytedance.sdk.component.cHk.gb.jK.gq {
    private final com.bytedance.sdk.component.Czi.pFY gb;

    @Override // com.bytedance.sdk.component.cHk.gb.jK.gq
    public String ax() {
        com.bytedance.sdk.component.Czi.pFY pfy = this.gb;
        return pfy != null ? pfy.pFY() : "";
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK.gq
    public boolean gb() {
        com.bytedance.sdk.component.Czi.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.cHk();
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK.gq
    public int pFY() {
        com.bytedance.sdk.component.Czi.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb();
        }
        return -1;
    }

    public id(com.bytedance.sdk.component.Czi.pFY pfy) {
        this.gb = pfy;
    }
}
