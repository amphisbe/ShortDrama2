package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f27623I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f27624IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27625ILil;

    public GridSpacingItemDecoration(int i, int i2, boolean z) {
        this.f27624IL1Iii = i;
        this.f27625ILil = i2;
        this.f27623I1I = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f27624IL1Iii;
        int i2 = childAdapterPosition % i;
        if (this.f27623I1I) {
            int i3 = this.f27625ILil;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
        } else {
            int i4 = this.f27625ILil;
            rect.left = (i2 * i4) / i;
            rect.right = i4 - (((i2 + 1) * i4) / i);
        }
        if (childAdapterPosition < i) {
            rect.top = this.f27625ILil;
        }
        rect.bottom = this.f27625ILil;
    }
}
