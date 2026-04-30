package com.bytedance.sdk.component.pFY.gb.pFY;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class jK {
    jK Czi;
    int ax;
    jK cHk;
    final byte[] gb;
    boolean gq;
    boolean jK;
    int pFY;

    public jK() {
        this.gb = new byte[8192];
        this.jK = true;
        this.gq = false;
    }

    public final jK gb() {
        this.gq = true;
        return new jK(this.gb, this.pFY, this.ax, true, false);
    }

    public final jK pFY() {
        jK jKVar = this.cHk;
        jK jKVar2 = jKVar != this ? jKVar : null;
        jK jKVar3 = this.Czi;
        if (jKVar3 != null) {
            jKVar3.cHk = jKVar;
        }
        jK jKVar4 = this.cHk;
        if (jKVar4 != null) {
            jKVar4.Czi = jKVar3;
        }
        this.cHk = null;
        this.Czi = null;
        return jKVar2;
    }

    public final jK gb(jK jKVar) {
        jKVar.Czi = this;
        jKVar.cHk = this.cHk;
        this.cHk.Czi = jKVar;
        this.cHk = jKVar;
        return jKVar;
    }

    public jK(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.gb = bArr;
        this.pFY = i;
        this.ax = i2;
        this.gq = z;
        this.jK = z2;
    }
}
