package com.bytedance.sdk.component.id;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ax implements View.OnTouchListener {
    private ViewConfiguration gb;
    private int pFY = -1;

    public abstract void gb(View.OnTouchListener onTouchListener);

    public boolean gb(float f, float f2, float f3, float f4, Context context) {
        if (this.gb == null) {
            this.gb = ViewConfiguration.get(context);
        }
        if (this.pFY == -1) {
            this.pFY = this.gb.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.pFY) && Math.abs(f2 - f4) <= ((float) this.pFY);
    }
}
