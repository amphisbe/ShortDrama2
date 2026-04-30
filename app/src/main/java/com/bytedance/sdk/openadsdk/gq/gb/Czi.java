package com.bytedance.sdk.openadsdk.gq.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
class Czi implements com.bytedance.sdk.component.cHk.gb.jK.ax {
    private final com.bytedance.sdk.component.Czi.pFY.pFY gb;

    @Override // com.bytedance.sdk.component.cHk.gb.jK.ax
    public void gb(String str) {
        this.gb.pFY(str);
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK.ax
    public void gb(String str, String str2) {
        this.gb.pFY(str, str2);
    }

    public Czi() {
        com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
        this.gb = pfyAx;
        pfyAx.gb(7);
        pfyAx.gb("track_url");
    }

    @Override // com.bytedance.sdk.component.cHk.gb.jK.ax
    public com.bytedance.sdk.component.cHk.gb.jK.gq gb() {
        return new id(this.gb.gb());
    }
}
