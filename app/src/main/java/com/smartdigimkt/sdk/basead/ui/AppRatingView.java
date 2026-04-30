package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class AppRatingView extends LinearLayout {
    private Context e0;
    private List<StarLevelView> f0;
    private int g0;
    private int h0;

    public AppRatingView(Context context) {
        this(context, null, 0);
    }

    public void setRating(int i) {
        for (int i2 = 0; i2 < this.f0.size(); i2++) {
            StarLevelView starLevelView = this.f0.get(i2);
            if (i2 < i) {
                starLevelView.setState(true);
            } else {
                starLevelView.setState(false);
            }
        }
    }

    public AppRatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setStarMargin(int i) {
        this.h0 = i;
    }

    public void setStarNum(int i) {
        if (this.f0 == null) {
            this.f0 = new ArrayList();
        }
        this.f0.clear();
        removeAllViews();
        setOrientation(0);
        for (int i2 = 0; i2 < i; i2++) {
            StarLevelView starLevelView = new StarLevelView(getContext());
            int i3 = this.g0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            if (i2 != i - 1) {
                layoutParams.setMargins(0, 0, dip2px(getContext(), this.h0), 0);
            }
            starLevelView.setLayoutParams(layoutParams);
            addView(starLevelView);
            this.f0.add(starLevelView);
        }
    }

    public void setStarSizeInDp(int i) {
        this.g0 = dip2px(this.e0, i);
    }

    public AppRatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e0 = context;
        setStarSizeInDp(17);
        setStarMargin(8);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
