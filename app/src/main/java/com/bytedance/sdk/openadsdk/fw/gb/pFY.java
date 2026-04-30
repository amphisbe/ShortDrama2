package com.bytedance.sdk.openadsdk.fw.gb;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    private byte[] ax;
    int gb;
    private Bitmap gq;
    private Bitmap jK;
    private Drawable pFY;

    public pFY(Drawable drawable, int i) {
        this.ax = null;
        this.gq = null;
        this.jK = null;
        this.pFY = drawable;
        this.gb = i;
    }

    public byte[] ax() {
        try {
            if (this.ax == null) {
                this.ax = gq.gb(this.gq);
            }
        } catch (OutOfMemoryError e) {
            CJb.ax("GifRequestResult", e.getMessage());
        }
        return this.ax;
    }

    public Bitmap gb() {
        return this.gq;
    }

    public Drawable gq() {
        return this.pFY;
    }

    public boolean jK() {
        if (this.gq != null || this.pFY != null) {
            return true;
        }
        byte[] bArr = this.ax;
        return bArr != null && bArr.length > 0;
    }

    public Bitmap pFY() {
        return this.jK;
    }

    public pFY(byte[] bArr, int i) {
        this.pFY = null;
        this.gq = null;
        this.jK = null;
        this.ax = bArr;
        this.gb = i;
    }

    public pFY(Bitmap bitmap, Bitmap bitmap2, int i) {
        this.pFY = null;
        this.ax = null;
        this.jK = bitmap2;
        this.gq = bitmap;
        this.gb = i;
    }
}
