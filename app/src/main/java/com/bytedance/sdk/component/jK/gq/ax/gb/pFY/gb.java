package com.bytedance.sdk.component.jK.gq.ax.gb.pFY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.ZMn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb implements ZMn {
    private int ax;
    private long gb = 4194304;
    private com.bytedance.sdk.component.jK.gq.ax.gb.ax<String, Bitmap> gq;
    private int pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean pFY(String str) {
        return this.gq.gb(str) != null;
    }

    public gb(int i, int i2) {
        this.pFY = i2;
        this.ax = i;
        this.gq = new com.bytedance.sdk.component.jK.gq.ax.gb.ax<>(i2);
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, Bitmap bitmap) {
        if (str != null && bitmap != null) {
            try {
                int iGb = gb(bitmap);
                if (iGb <= this.gb && iGb != 0) {
                    this.gq.gb(str, bitmap);
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public Bitmap gb(String str) {
        try {
            return this.gq.gb(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int gb(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
