package com.bytedance.sdk.component.jK.jK;

import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax extends gb {
    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        if (TextUtils.isEmpty(axVar.LQ())) {
            com.bytedance.sdk.component.jK.Rct rctCHk = axVar.fw().cHk();
            axVar.pFY(rctCHk.gb(axVar));
            axVar.gb(rctCHk.pFY(axVar));
        }
        axVar.gb(new Czi());
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "generate_key";
    }
}
