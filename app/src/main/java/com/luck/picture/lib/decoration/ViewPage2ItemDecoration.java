package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ViewPage2ItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f27628IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f27629ILil;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f27628IL1Iii;
        int i2 = childAdapterPosition % i;
        int i3 = this.f27629ILil;
        rect.left = i3 - ((i2 * i3) / i);
        rect.right = ((i2 + 1) * i3) / i;
    }
}
