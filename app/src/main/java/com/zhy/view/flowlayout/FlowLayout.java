package com.zhy.view.flowlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FlowLayout extends ViewGroup {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f14460IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f14461L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14462LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f14463ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f14464;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14463ill = new ArrayList();
        this.f14464 = new ArrayList();
        this.f14461L11 = new ArrayList();
        this.f14460IIiI = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.f14462LlIl = typedArrayObtainStyledAttributes.getInt(R$styleable.TagFlowLayout_tag_gravity, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft;
        this.f14463ill.clear();
        this.f14464.clear();
        this.f14461L11.clear();
        this.f14460IIiI.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int iMax = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredWidth + i6 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                    this.f14464.add(Integer.valueOf(iMax));
                    this.f14463ill.add(this.f14460IIiI);
                    this.f14461L11.add(Integer.valueOf(i6));
                    iMax = marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
                    this.f14460IIiI = new ArrayList();
                    i6 = 0;
                }
                i6 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                iMax = Math.max(iMax, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                this.f14460IIiI.add(childAt);
            }
        }
        this.f14464.add(Integer.valueOf(iMax));
        this.f14461L11.add(Integer.valueOf(i6));
        this.f14463ill.add(this.f14460IIiI);
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.f14463ill.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f14460IIiI = (List) this.f14463ill.get(i8);
            int iIntValue = ((Integer) this.f14464.get(i8)).intValue();
            int iIntValue2 = ((Integer) this.f14461L11.get(i8)).intValue();
            int i9 = this.f14462LlIl;
            if (i9 != -1) {
                if (i9 == 0) {
                    i5 = (width - iIntValue2) / 2;
                    paddingLeft = getPaddingLeft();
                } else if (i9 == 1) {
                    i5 = width - iIntValue2;
                    paddingLeft = getPaddingLeft();
                }
                paddingLeft2 = i5 + paddingLeft;
            } else {
                paddingLeft2 = getPaddingLeft();
            }
            for (int i10 = 0; i10 < this.f14460IIiI.size(); i10++) {
                View view = (View) this.f14460IIiI.get(i10);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i11 = marginLayoutParams2.leftMargin + paddingLeft2;
                    int i12 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i11, i12, view.getMeasuredWidth() + i11, view.getMeasuredHeight() + i12);
                    paddingLeft2 += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            paddingTop += iIntValue;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingRight;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int iMax = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 8) {
                if (i4 == childCount - 1) {
                    iMax = Math.max(i5, iMax);
                    i7 += i6;
                }
                i3 = size;
            } else {
                measureChild(childAt, i, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                i3 = size;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                int i8 = i5 + measuredWidth;
                if (i8 > (i3 - getPaddingLeft()) - getPaddingRight()) {
                    iMax = Math.max(iMax, i5);
                    i7 += i6;
                } else {
                    measuredHeight = Math.max(i6, measuredHeight);
                    measuredWidth = i8;
                }
                if (i4 == childCount - 1) {
                    iMax = Math.max(measuredWidth, iMax);
                    i7 += measuredHeight;
                }
                i6 = measuredHeight;
                i5 = measuredWidth;
            }
            i4++;
            size = i3;
        }
        int i9 = size;
        if (mode == 1073741824) {
            paddingRight = i9;
        } else {
            paddingRight = getPaddingRight() + iMax + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i7 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(paddingRight, size2);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }
}
