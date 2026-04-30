package com.thinkup.core.common.inner.mixad.shake;

import android.content.Context;
import android.widget.FrameLayout;
import com.thinkup.core.api.TUShakeViewListener;
import com.thinkup.core.common.inner.ui.ShakeThumbView;
import com.thinkup.core.common.on.oon;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MixNativeAdShakeView extends FrameLayout implements com.thinkup.core.common.mn.o {
    private int m;
    private TUShakeViewListener n;
    private oon o;

    public MixNativeAdShakeView(Context context) {
        super(context);
    }

    public MixNativeAdShakeView(Context context, oon oonVar, int i) {
        super(context);
        this.o = oonVar;
        this.m = i;
    }

    public void initView(int i, int i2, TUShakeViewListener tUShakeViewListener) {
        this.n = tUShakeViewListener;
        ShakeThumbView shakeThumbView = new ShakeThumbView(getContext());
        if (i <= 0) {
            i = -2;
        }
        if (i2 <= 0) {
            i2 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 17;
        shakeThumbView.setLayoutParams(layoutParams);
        addView(shakeThumbView);
        shakeThumbView.setShakeSetting(this.o, this.m != 1 ? 3 : 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TUShakeViewListener tUShakeViewListener = this.n;
        if (tUShakeViewListener != null) {
            tUShakeViewListener.onDismiss();
        }
    }
}
