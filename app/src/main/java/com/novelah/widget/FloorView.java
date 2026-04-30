package com.novelah.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.novelah.page.myComment.entity.MyCommentResponse;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class FloorView extends LinearLayout {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public MyCommentResponse f13173L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f13174LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13175ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Drawable f13176;

    public FloorView(Context context) {
        super(context);
        IL1Iii(context);
    }

    public final void IL1Iii(Context context) {
        setOrientation(1);
        this.f13175ill = (int) (context.getResources().getDisplayMetrics().density * 3.0f);
    }

    public void setFactory(i1 i1Var) {
    }

    public void setmCommentItemOnClick(Ll11LL11.IL1Iii iL1Iii) {
    }

    public void setBoundDrawer(Drawable drawable) {
        this.f13176 = drawable;
    }

    public void setComments(MyCommentResponse myCommentResponse) {
        this.f13173L11 = myCommentResponse;
    }

    public void setPosition(int i) {
        this.f13174LlIl = i;
    }

    public FloorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        IL1Iii(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public int getFloorNum() {
        return getChildCount();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (getChildCount() <= 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public FloorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        IL1Iii(context);
    }
}
