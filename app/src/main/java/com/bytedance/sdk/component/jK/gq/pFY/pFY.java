package com.bytedance.sdk.component.jK.gq.pFY;

import android.text.TextUtils;
import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.utils.YM;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY implements cHk {
    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, BPf bPf, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        if (TextUtils.isEmpty(axVar.LQ())) {
            String strGb = gb(axVar);
            axVar.pFY(strGb);
            axVar.gb(strGb);
        }
        axVar.gb();
        return true;
    }

    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public String gb() {
        return "generate_key";
    }

    private String gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar) {
        return YM.gb(axVar.gb());
    }
}
