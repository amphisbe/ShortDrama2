package com.zhy.adapter.recyclerview.wrapper;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import p076Li.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class EmptyWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14451L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView.Adapter f14452ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f14453;

    public class IL1Iii implements IL1Iii.ILil {
        public IL1Iii() {
        }

        @Override // L丨i.IL1Iii.ILil
        public int IL1Iii(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i) {
            if (EmptyWrapper.this.I1I()) {
                return gridLayoutManager.getSpanCount();
            }
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i);
            }
            return 1;
        }
    }

    public final boolean I1I() {
        return !(this.f14453 == null && this.f14451L11 == 0) && this.f14452ill.getItemCount() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        p076Li.IL1Iii.IL1Iii(this.f14452ill, recyclerView, new IL1Iii());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        this.f14452ill.onViewAttachedToWindow(viewHolder);
        if (I1I()) {
            p076Li.IL1Iii.ILil(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (I1I()) {
            return 1;
        }
        return this.f14452ill.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (I1I()) {
            return 2147483646;
        }
        return this.f14452ill.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (I1I()) {
            return;
        }
        this.f14452ill.onBindViewHolder(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (I1I()) {
            if (this.f14453 != null) {
                return ViewHolder.IL1Iii(viewGroup.getContext(), this.f14453);
            }
            return ViewHolder.ILil(viewGroup.getContext(), viewGroup, this.f14451L11);
        }
        return this.f14452ill.onCreateViewHolder(viewGroup, i);
    }
}
