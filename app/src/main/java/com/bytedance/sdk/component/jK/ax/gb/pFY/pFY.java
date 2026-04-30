package com.bytedance.sdk.component.jK.ax.gb.pFY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.ZMn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY implements ZMn {
    private com.bytedance.sdk.component.jK.ax.gb.ax<String, Bitmap> ax;
    private int gb;
    private int pFY;

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean pFY(String str) {
        return this.ax.gb(str) != null;
    }

    public pFY(int i, int i2) {
        this.pFY = i;
        this.gb = i2;
        this.ax = new com.bytedance.sdk.component.jK.ax.gb.ax<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.jK.ax.gb.pFY.pFY.1
            @Override // com.bytedance.sdk.component.jK.ax.gb.ax
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int pFY(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return pFY.gb(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.ax.gb(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public Bitmap gb(String str) {
        return this.ax.gb(str);
    }

    public static int gb(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
