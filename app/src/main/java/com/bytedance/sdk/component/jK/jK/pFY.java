package com.bytedance.sdk.component.jK.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY implements id {
    private byte[] gb;
    private com.bytedance.sdk.component.jK.cHk pFY;

    @Override // com.bytedance.sdk.component.jK.jK.id
    public void gb(com.bytedance.sdk.component.jK.ax.ax axVar) {
        id jKVar;
        int iRct = axVar.Rct();
        axVar.gb(this.gb.length);
        if (iRct == 2) {
            jKVar = com.bytedance.sdk.component.utils.cHk.gb(this.gb) ? new jK(this.gb, this.pFY) : this.pFY == null ? new Is() : new Ofk(1001, "not image format", null);
        } else if (iRct != 3) {
            boolean zPFY = com.bytedance.sdk.component.utils.cHk.pFY(this.gb);
            jKVar = (!zPFY && com.bytedance.sdk.component.utils.cHk.gb(this.gb)) ? new jK(this.gb, this.pFY) : new Db(this.gb, this.pFY, zPFY);
        } else {
            byte[] bArr = this.gb;
            jKVar = new Db(bArr, this.pFY, com.bytedance.sdk.component.utils.cHk.pFY(bArr));
        }
        axVar.gb(jKVar);
    }

    public pFY(byte[] bArr, com.bytedance.sdk.component.jK.cHk chk) {
        this.gb = bArr;
        this.pFY = chk;
    }

    @Override // com.bytedance.sdk.component.jK.jK.id
    public String gb() {
        return "image_type";
    }
}
