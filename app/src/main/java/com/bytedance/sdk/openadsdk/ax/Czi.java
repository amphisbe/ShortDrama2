package com.bytedance.sdk.openadsdk.ax;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Czi extends LinearLayout {
    private final LQ ax;
    private final FilterWord gb;
    private Ofk pFY;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void ax() {
        String name = this.gb.getName();
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = Lb.pFY(getContext(), 12.0f);
        layoutParams.gravity = 17;
        ofk.setGravity(17);
        ofk.setText(name);
        ofk.setTextColor(Color.argb(85, 22, 24, 35));
        ofk.setTextSize(this.ax.id() ? 14 : 10);
        addView(ofk, layoutParams);
    }

    private void pFY() {
        this.pFY = new Ofk(getContext(), this.ax);
        new LinearLayout.LayoutParams(-1, -2);
        this.pFY.gb(this.gb.getOptions());
        addView(this.pFY);
    }

    public Czi(Context context, FilterWord filterWord, LQ lq) {
        super(context);
        setOrientation(1);
        this.gb = filterWord;
        this.ax = lq;
        gb();
    }

    private void gb() {
        ax();
        pFY();
    }
}
