package com.bytedance.sdk.component.jK.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        com.bytedance.sdk.component.jK.pFY pfyBPf = axVar.BPf();
        if (pfyBPf != null) {
            if (pfyBPf.jK()) {
                axVar.gb(new LQ());
                return;
            } else if (pfyBPf.Czi()) {
                axVar.gb(new cHk());
                return;
            }
        }
        axVar.gb(new Is());
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "cache_policy";
    }
}
