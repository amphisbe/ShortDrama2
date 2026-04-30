package com.bytedance.sdk.component.jK.gq.pFY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.BPf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb<T> implements cHk {
    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar, BPf bPf, com.bytedance.sdk.component.jK.gq.ax.gb gbVar) {
        Bitmap bitmapGb;
        String strLQ = axVar.LQ();
        axVar.gb();
        com.bytedance.sdk.component.jK.pFY pfyFw = axVar.fw();
        com.bytedance.sdk.component.jK.gq.ax.cHk chkZMn = axVar.ZMn();
        if (pfyFw == null || chkZMn == null || !pfyFw.jK() || !gb(axVar) || (bitmapGb = chkZMn.gb(pfyFw).gb(strLQ)) == null) {
            return true;
        }
        axVar.gb();
        gbVar.gb(new com.bytedance.sdk.component.jK.gq.ax.gq().gb(axVar, bitmapGb, null, false));
        return false;
    }

    private boolean gb(com.bytedance.sdk.component.jK.gq.ax.ax axVar) {
        int iRct = axVar.Rct();
        return iRct == 1 || iRct == 2;
    }

    @Override // com.bytedance.sdk.component.jK.gq.pFY.cHk
    public String gb() {
        return "bitmap_cache";
    }
}
