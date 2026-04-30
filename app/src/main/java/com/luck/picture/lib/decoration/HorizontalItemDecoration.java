package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class HorizontalItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f27626IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27627ILil;

    public HorizontalItemDecoration(int i, int i2) {
        this.f27626IL1Iii = i;
        this.f27627ILil = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f27626IL1Iii;
        int i2 = childAdapterPosition % i;
        if (childAdapterPosition == 0) {
            int i3 = this.f27627ILil;
            rect.left = i3 - ((i2 * i3) / i);
        } else {
            rect.left = (this.f27627ILil * i2) / i;
        }
        int i4 = this.f27627ILil;
        rect.right = i4 - (((i2 + 1) * i4) / i);
        if (childAdapterPosition < i) {
            rect.top = i4;
        }
        rect.bottom = i4;
    }
}
