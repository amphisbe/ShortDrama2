package com.bytedance.sdk.openadsdk.gb.pFY.gb;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends ax {
    @Override // com.bytedance.sdk.openadsdk.gb.pFY.gb.ax
    public void gb() {
        BPf bPf = new BPf(((ax) this).Ofk, this.pFY, ((ax) this).id, this.Is, false);
        this.LQ = bPf;
        this.gb.gb(bPf.getVideoController());
        ax();
    }

    public com.bytedance.sdk.openadsdk.multipro.pFY.gb pFY() {
        CJb cJb = this.LQ;
        if (cJb != null) {
            return ((BPf) cJb).getVideoModel();
        }
        return null;
    }

    public pFY(@NonNull Context context, bwT bwt, AdSlot adSlot) {
        super(context, bwt, adSlot);
    }
}
