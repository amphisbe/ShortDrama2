package com.google.android.flexbox;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int[] f26365I1I = {R.attr.listDivider};

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Drawable f26366IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f26367ILil;

    public final boolean Ilil() {
        return (this.f26367ILil & 2) > 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m5530IL() {
        return (this.f26367ILil & 1) > 0;
    }

    public final boolean I1I(int i, List list, FlexboxLayoutManager flexboxLayoutManager) {
        int iM5569l1IIi1 = flexboxLayoutManager.m5569l1IIi1(i);
        if ((iM5569l1IIi1 != -1 && iM5569l1IIi1 < flexboxLayoutManager.getFlexLinesInternal().size() && ((ILil) flexboxLayoutManager.getFlexLinesInternal().get(iM5569l1IIi1)).f26403Lil == i) || i == 0) {
            return true;
        }
        if (list.size() != 0 && ((ILil) list.get(list.size() - 1)).f26404LlLI1 == i - 1) {
            return true;
        }
        return false;
    }

    public final void IL1Iii(Canvas canvas, RecyclerView recyclerView) {
        int top2;
        int intrinsicHeight;
        int left;
        int right;
        int i;
        int iMin;
        int left2;
        if (m5530IL()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left3 = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right2 = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    top2 = this.f26366IL1Iii.getIntrinsicHeight() + intrinsicHeight;
                } else {
                    top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    intrinsicHeight = top2 - this.f26366IL1Iii.getIntrinsicHeight();
                }
                if (flexboxLayoutManager.mo5544il()) {
                    if (flexboxLayoutManager.isLayoutRtl()) {
                        iMin = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f26366IL1Iii.getIntrinsicWidth(), right2);
                        left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        this.f26366IL1Iii.setBounds(left2, intrinsicHeight, iMin, top2);
                        this.f26366IL1Iii.draw(canvas);
                    } else {
                        left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f26366IL1Iii.getIntrinsicWidth(), left3);
                        right = childAt.getRight();
                        i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    right = childAt.getRight();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                int i3 = left;
                iMin = right + i;
                left2 = i3;
                this.f26366IL1Iii.setBounds(left2, intrinsicHeight, iMin, top2);
                this.f26366IL1Iii.draw(canvas);
            }
        }
    }

    public final void ILil(Canvas canvas, RecyclerView recyclerView) {
        int left;
        int intrinsicWidth;
        int iMax;
        int bottom;
        int i;
        int i2;
        if (Ilil()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top2 = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = recyclerView.getChildAt(i3);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.isLayoutRtl()) {
                    intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    left = this.f26366IL1Iii.getIntrinsicWidth() + intrinsicWidth;
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    intrinsicWidth = left - this.f26366IL1Iii.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo5544il()) {
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (flexDirection == 3) {
                    int iMin = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f26366IL1Iii.getIntrinsicHeight(), bottom2);
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i2 = iMin;
                    this.f26366IL1Iii.setBounds(intrinsicWidth, iMax, left, i2);
                    this.f26366IL1Iii.draw(canvas);
                } else {
                    iMax = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f26366IL1Iii.getIntrinsicHeight(), top2);
                    bottom = childAt.getBottom();
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i2 = bottom + i;
                this.f26366IL1Iii.setBounds(intrinsicWidth, iMax, left, i2);
                this.f26366IL1Iii.draw(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            return;
        }
        if (!m5530IL() && !Ilil()) {
            rect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
        List listLlI = flexboxLayoutManager.llI();
        m5531iILLL1(rect, childAdapterPosition, flexboxLayoutManager, listLlI, flexboxLayoutManager.getFlexDirection());
        m5532lLi1LL(rect, childAdapterPosition, flexboxLayoutManager, listLlI);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m5531iILLL1(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List list, int i2) {
        if (I1I(i, list, flexboxLayoutManager)) {
            return;
        }
        if (flexboxLayoutManager.mo5544il()) {
            if (!Ilil()) {
                rect.left = 0;
                rect.right = 0;
                return;
            } else if (flexboxLayoutManager.isLayoutRtl()) {
                rect.right = this.f26366IL1Iii.getIntrinsicWidth();
                rect.left = 0;
                return;
            } else {
                rect.left = this.f26366IL1Iii.getIntrinsicWidth();
                rect.right = 0;
                return;
            }
        }
        if (!m5530IL()) {
            rect.top = 0;
            rect.bottom = 0;
        } else if (i2 == 3) {
            rect.bottom = this.f26366IL1Iii.getIntrinsicHeight();
            rect.top = 0;
        } else {
            rect.top = this.f26366IL1Iii.getIntrinsicHeight();
            rect.bottom = 0;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m5532lLi1LL(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List list) {
        if (list.size() != 0 && flexboxLayoutManager.m5569l1IIi1(i) != 0) {
            if (flexboxLayoutManager.mo5544il()) {
                if (!m5530IL()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                } else {
                    rect.top = this.f26366IL1Iii.getIntrinsicHeight();
                    rect.bottom = 0;
                    return;
                }
            }
            if (!Ilil()) {
                return;
            }
            if (flexboxLayoutManager.isLayoutRtl()) {
                rect.right = this.f26366IL1Iii.getIntrinsicWidth();
                rect.left = 0;
            } else {
                rect.left = this.f26366IL1Iii.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        IL1Iii(canvas, recyclerView);
        ILil(canvas, recyclerView);
    }
}
