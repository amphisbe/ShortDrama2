package com.zhy.adapter.recyclerview.wrapper;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import p076Li.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LoadMoreWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14457L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView.Adapter f14458ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f14459;

    public class IL1Iii implements IL1Iii.ILil {
        public IL1Iii() {
        }

        @Override // L丨i.IL1Iii.ILil
        public int IL1Iii(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i) {
            if (LoadMoreWrapper.this.m9286IL(i)) {
                return gridLayoutManager.getSpanCount();
            }
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i);
            }
            return 1;
        }
    }

    private void setFullSpan(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    public final boolean I1I() {
        return (this.f14459 == null && this.f14457L11 == 0) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f14458ill.getItemCount() + (I1I() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        p076Li.IL1Iii.IL1Iii(this.f14458ill, recyclerView, new IL1Iii());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        this.f14458ill.onViewAttachedToWindow(viewHolder);
        if (m9286IL(viewHolder.getLayoutPosition())) {
            setFullSpan(viewHolder);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m9286IL(int i) {
        if (I1I() && i >= this.f14458ill.getItemCount()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m9286IL(i)) {
            return 2147483645;
        }
        return this.f14458ill.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (m9286IL(i)) {
            return;
        }
        this.f14458ill.onBindViewHolder(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 2147483645) {
            if (this.f14459 != null) {
                return ViewHolder.IL1Iii(viewGroup.getContext(), this.f14459);
            }
            return ViewHolder.ILil(viewGroup.getContext(), viewGroup, this.f14457L11);
        }
        return this.f14458ill.onCreateViewHolder(viewGroup, i);
    }
}
