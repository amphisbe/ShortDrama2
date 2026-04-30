package com.bytedance.sdk.component.jK.gq.ax.gb.pFY;

import com.bytedance.sdk.component.jK.fw;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY implements fw {
    private int ax;
    private long gb = 1048576;
    private com.bytedance.sdk.component.jK.gq.ax.gb.ax<String, byte[]> gq;
    private int pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean pFY(String str) {
        return this.gq.gb(str) != null;
    }

    public pFY(int i, int i2) {
        this.ax = i;
        this.pFY = i2;
        this.gq = new com.bytedance.sdk.component.jK.gq.ax.gb.ax<>(i2);
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            try {
                if (bArr.length > this.gb) {
                    return false;
                }
                this.gq.gb(str, bArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public byte[] gb(String str) {
        try {
            return this.gq.gb(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
