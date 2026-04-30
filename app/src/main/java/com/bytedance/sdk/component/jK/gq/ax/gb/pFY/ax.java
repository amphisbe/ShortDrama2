package com.bytedance.sdk.component.jK.gq.ax.gb.pFY;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.jK.ZMn;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax implements ZMn {
    private final ZMn gb;
    private final com.bytedance.sdk.component.jK.gq.ax.gb.gb pFY;

    public ax(ZMn zMn) {
        this(zMn, null);
    }

    public ax(ZMn zMn, com.bytedance.sdk.component.jK.gq.ax.gb.gb gbVar) {
        this.gb = zMn;
        this.pFY = gbVar;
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
