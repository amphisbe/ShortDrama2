package com.novelah.page.read.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mcs.viewpager.OrientationViewPager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class HorizonViewPager extends OrientationViewPager {
    public HorizonViewPager(Context context) {
        super(context);
    }

    public HorizonViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HorizonViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.mcs.viewpager.OrientationViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.mcs.viewpager.OrientationViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }
}
