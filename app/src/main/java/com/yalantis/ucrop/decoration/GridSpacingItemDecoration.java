package com.yalantis.ucrop.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f29392I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f29393IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29394ILil;

    public GridSpacingItemDecoration(int i, int i2, boolean z) {
        this.f29393IL1Iii = i;
        this.f29394ILil = i2;
        this.f29392I1I = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f29393IL1Iii;
        int i2 = childAdapterPosition % i;
        if (this.f29392I1I) {
            int i3 = this.f29394ILil;
            rect.left = i3 - ((i2 * i3) / i);
            rect.right = ((i2 + 1) * i3) / i;
        } else {
            int i4 = this.f29394ILil;
            rect.left = (i2 * i4) / i;
            rect.right = i4 - (((i2 + 1) * i4) / i);
        }
        if (childAdapterPosition < i) {
            rect.top = this.f29394ILil;
        }
        rect.bottom = this.f29394ILil;
    }
}
