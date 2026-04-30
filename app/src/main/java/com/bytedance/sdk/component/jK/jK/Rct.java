package com.bytedance.sdk.component.jK.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Rct extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        byte[] bArrGb = axVar.fw().pFY(axVar.BPf()).gb(axVar.id());
        if (bArrGb == null) {
            axVar.gb(new cHk());
        } else {
            axVar.gb(new pFY(bArrGb, null));
        }
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "raw_cache";
    }
}
