package com.bytedance.sdk.component.jK.ax.gb.pFY;

import com.bytedance.sdk.component.jK.fw;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax implements fw {
    private com.bytedance.sdk.component.jK.ax.gb.ax<String, byte[]> ax;
    private int gb;
    private int pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean pFY(String str) {
        return this.ax.gb(str) != null;
    }

    public ax(int i, int i2) {
        this.pFY = i;
        this.gb = i2;
        this.ax = new com.bytedance.sdk.component.jK.ax.gb.ax<String, byte[]>(i) { // from class: com.bytedance.sdk.component.jK.ax.gb.pFY.ax.1
            @Override // com.bytedance.sdk.component.jK.ax.gb.ax
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int pFY(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.ax.gb(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public byte[] gb(String str) {
        return this.ax.gb(str);
    }
}
