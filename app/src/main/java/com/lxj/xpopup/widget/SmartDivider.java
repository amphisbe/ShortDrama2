package com.lxj.xpopup.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class SmartDivider extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int[] f8347IL = {R.attr.listDivider};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Rect f27767I1I = new Rect();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Drawable f27768IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f27769ILil;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Drawable drawable = this.f27768IL1Iii;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f27769ILil == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.f27768IL1Iii = drawable;
    }

    public void setOrientation(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.f27769ILil = i;
    }

    public SmartDivider(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f8347IL);
        this.f27768IL1Iii = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(i);
    }

    public final void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingStart(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingEnd(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount && i != childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f27767I1I);
            int iRound = this.f27767I1I.right + Math.round(childAt.getTranslationX());
            this.f27768IL1Iii.setBounds(iRound - this.f27768IL1Iii.getIntrinsicWidth(), paddingTop, iRound, height);
            this.f27768IL1Iii.draw(canvas);
        }
        canvas.restore();
    }

    public final void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingStart;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingStart = recyclerView.getPaddingStart();
            width = recyclerView.getWidth() - recyclerView.getPaddingEnd();
            canvas.clipRect(paddingStart, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingStart = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount && i != childCount - 1; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f27767I1I);
            int iRound = this.f27767I1I.bottom + Math.round(childAt.getTranslationY());
            this.f27768IL1Iii.setBounds(paddingStart, iRound - this.f27768IL1Iii.getIntrinsicHeight(), width, iRound);
            this.f27768IL1Iii.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getLayoutManager() != null && this.f27768IL1Iii != null) {
            if (this.f27769ILil == 1) {
                drawVertical(canvas, recyclerView);
            } else {
                drawHorizontal(canvas, recyclerView);
            }
        }
    }
}
