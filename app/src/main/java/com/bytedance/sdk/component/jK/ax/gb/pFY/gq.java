package com.bytedance.sdk.component.jK.ax.gb.pFY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.ZMn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gq implements ZMn {
    private final ZMn gb;
    private final com.bytedance.sdk.component.jK.ax.gb.pFY pFY;

    public gq(ZMn zMn) {
        this(zMn, null);
    }

    public gq(ZMn zMn, com.bytedance.sdk.component.jK.ax.gb.pFY pfy) {
        this.gb = zMn;
        this.pFY = pfy;
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean pFY(String str) {
        return this.gb.pFY(str);
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public boolean gb(String str, Bitmap bitmap) {
        return this.gb.gb(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.jK.gb
    public Bitmap gb(String str) {
        return this.gb.gb(str);
    }
}
