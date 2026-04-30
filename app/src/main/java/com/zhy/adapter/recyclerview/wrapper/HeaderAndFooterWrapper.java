package com.zhy.adapter.recyclerview.wrapper;

import android.view.View;
import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import p076Li.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class HeaderAndFooterWrapper<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public RecyclerView.Adapter f14454L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public SparseArrayCompat f14455ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public SparseArrayCompat f14456;

    public class IL1Iii implements IL1Iii.ILil {
        public IL1Iii() {
        }

        @Override // L丨i.IL1Iii.ILil
        public int IL1Iii(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i) {
            int itemViewType = HeaderAndFooterWrapper.this.getItemViewType(i);
            if (HeaderAndFooterWrapper.this.f14455ill.get(itemViewType) != null) {
                return gridLayoutManager.getSpanCount();
            }
            if (HeaderAndFooterWrapper.this.f14456.get(itemViewType) != null) {
                return gridLayoutManager.getSpanCount();
            }
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i);
            }
            return 1;
        }
    }

    public int getFootersCount() {
        return this.f14456.size();
    }

    public int getHeadersCount() {
        return this.f14455ill.size();
    }

    public final int getRealItemCount() {
        return this.f14454L11.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        p076Li.IL1Iii.IL1Iii(this.f14454L11, recyclerView, new IL1Iii());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.f14455ill.get(i) != null ? ViewHolder.IL1Iii(viewGroup.getContext(), (View) this.f14455ill.get(i)) : this.f14456.get(i) != null ? ViewHolder.IL1Iii(viewGroup.getContext(), (View) this.f14456.get(i)) : this.f14454L11.onCreateViewHolder(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        this.f14454L11.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if (isHeaderViewPos(layoutPosition) || isFooterViewPos(layoutPosition)) {
            p076Li.IL1Iii.ILil(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getHeadersCount() + getFootersCount() + getRealItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (isHeaderViewPos(i)) {
            return this.f14455ill.keyAt(i);
        }
        if (isFooterViewPos(i)) {
            return this.f14456.keyAt((i - getHeadersCount()) - getRealItemCount());
        }
        return this.f14454L11.getItemViewType(i - getHeadersCount());
    }

    public final boolean isFooterViewPos(int i) {
        if (i >= getHeadersCount() + getRealItemCount()) {
            return true;
        }
        return false;
    }

    public final boolean isHeaderViewPos(int i) {
        if (i < getHeadersCount()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (isHeaderViewPos(i) || isFooterViewPos(i)) {
            return;
        }
        this.f14454L11.onBindViewHolder(viewHolder, i - getHeadersCount());
    }
}
