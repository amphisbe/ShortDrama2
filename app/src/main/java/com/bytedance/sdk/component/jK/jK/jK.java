package com.bytedance.sdk.component.jK.jK;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends gb {
    private byte[] gb;
    private com.bytedance.sdk.component.jK.cHk pFY;

    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        com.bytedance.sdk.component.jK.ax.cHk chkFw = axVar.fw();
        com.bytedance.sdk.component.jK.ax.pFY.gb gbVarGb = chkFw.gb(axVar);
        try {
            axVar.eo();
            Bitmap bitmapGb = gbVarGb.gb(this.gb);
            if (bitmapGb == null) {
                gb(1002, "decode failed bitmap null", null, axVar);
                return;
            }
            axVar.gb(new Db(bitmapGb, this.pFY, false));
            chkFw.gb(axVar.BPf()).gb(axVar.LQ(), bitmapGb);
        } catch (Throwable th) {
            gb(1002, "decode failed:" + th.getMessage(), th, axVar);
        }
    }

    public jK(byte[] bArr, com.bytedance.sdk.component.jK.cHk chk) {
        this.gb = bArr;
        this.pFY = chk;
    }

    private void gb(int i, String str, Throwable th, com.bytedance.sdk.component.jK.ax.ax axVar) {
        if (this.pFY == null) {
            axVar.gb(new Is());
        } else {
            axVar.gb(new Ofk(i, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "decode";
    }
}
