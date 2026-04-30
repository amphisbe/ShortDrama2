package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.widget.ScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class InnerScrollView extends ScrollView {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f13205L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f13206LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13207ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f13208;

    public InnerScrollView(Context context) {
        super(context);
        this.f13207ill = -1;
        this.f13208 = 0.0f;
        this.f13205L11 = 0.0f;
        this.f13206LlIl = false;
    }

    private int getMaxY() {
        if (getChildCount() > 0) {
            return getChildAt(0).getMeasuredHeight() - getHeight();
        }
        return -1;
    }

    public final void IL1Iii(ViewParent viewParent) {
        ViewParent parent = viewParent.getParent();
        if (parent == null) {
            return;
        }
        if (parent instanceof ScrollView) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        IL1Iii(parent);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            if (r0 == 0) goto L58
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L4e
            r3 = 2
            if (r0 == r3) goto L11
            r1 = 3
            if (r0 == r1) goto L4e
            goto L6a
        L11:
            float r0 = r6.getX()
            float r3 = r6.getY()
            float r4 = r5.f13208
            float r0 = r0 - r4
            float r4 = r5.f13205L11
            float r3 = r3 - r4
            boolean r4 = r5.f13206LlIl
            if (r4 != 0) goto L34
            float r3 = java.lang.Math.abs(r3)
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L34
            r5.IL1Iii(r5)
            r5.f13206LlIl = r1
        L34:
            boolean r0 = r5.f13206LlIl
            if (r0 == 0) goto L6a
            int r0 = r5.getScrollY()
            if (r0 <= 0) goto L46
            int r0 = r5.getScrollY()
            int r1 = r5.f13207ill
            if (r0 < r1) goto L6a
        L46:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L6a
        L4e:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r5.f13206LlIl = r2
            goto L6a
        L58:
            float r0 = r6.getX()
            r5.f13208 = r0
            float r0 = r6.getY()
            r5.f13205L11 = r0
            int r0 = r5.getMaxY()
            r5.f13207ill = r0
        L6a:
            boolean r6 = super.dispatchTouchEvent(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.InnerScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public InnerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13207ill = -1;
        this.f13208 = 0.0f;
        this.f13205L11 = 0.0f;
        this.f13206LlIl = false;
    }

    public InnerScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13207ill = -1;
        this.f13208 = 0.0f;
        this.f13205L11 = 0.0f;
        this.f13206LlIl = false;
    }
}
