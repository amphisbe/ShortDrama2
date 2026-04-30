package com.bytedance.sdk.openadsdk.ax;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class cHk extends ScrollView {
    private final LQ gb;
    private final com.bytedance.sdk.openadsdk.core.jK.jK pFY;

    private void gb() {
        if (this.gb.Ofk() != 0) {
            return;
        }
        this.gb.gb(Lb.ax(getContext()), Lb.jK(getContext()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private static List<FilterWord> ax(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = 0;
        int i2 = -1;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (list.get(i3).hasSecondOptions()) {
                i2 = i3;
            }
        }
        if (i2 != -1 && i2 <= list.size()) {
            i = i2;
        }
        FilterWord filterWord = list.get(i);
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            FilterWord next = it.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it.remove();
            }
        }
        return list;
    }

    private void pFY(List<FilterWord> list) {
        this.pFY.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            FilterWord filterWord = list.get(i);
            if (filterWord != null) {
                this.pFY.addView(new Czi(getContext(), filterWord, this.gb));
            }
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iPFY = Lb.pFY(getContext(), this.gb.id() ? 16.0f : 8.0f);
                layoutParams.topMargin = iPFY;
                layoutParams.bottomMargin = iPFY;
                this.pFY.addView(new Is(getContext()), layoutParams);
            }
        }
    }

    public cHk(Context context, LQ lq) {
        super(context);
        this.gb = lq;
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        this.pFY = jKVar;
        jKVar.setOrientation(1);
        addView(jKVar, new FrameLayout.LayoutParams(-1, -2));
        if (lq.Ofk() == 0) {
            gb();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    public void gb(List<FilterWord> list) {
        List<FilterWord> listAx = ax(list);
        if (listAx == null) {
            return;
        }
        pFY(listAx);
    }
}
