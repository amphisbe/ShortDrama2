package com.novelah.widget.discretescrollview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.novelah.storyon.R$string;
import com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class InfiniteScrollAdapter<T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> implements DiscreteScrollLayoutManager.ILil {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RecyclerView.Adapter f13713ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public DiscreteScrollLayoutManager f13714;

    public final boolean ILil() {
        return this.f13713ill.getItemCount() > 1;
    }

    public final void Ilil(int i) {
        this.f13714.scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f13713ill.getItemViewType(m8855IL(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.f13713ill.onAttachedToRecyclerView(recyclerView);
        if (!(recyclerView instanceof DiscreteScrollView)) {
            throw new RuntimeException(recyclerView.getContext().getString(R$string.dsv_ex_msg_adapter_wrong_recycler));
        }
        this.f13714 = (DiscreteScrollLayoutManager) recyclerView.getLayoutManager();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.f13713ill.onCreateViewHolder(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.f13713ill.onDetachedFromRecyclerView(recyclerView);
        this.f13714 = null;
    }

    public final boolean I1I(int i) {
        if (ILil()) {
            if (i <= 100 || i >= 2147483547) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.ILil
    public int IL1Iii() {
        if (ILil()) {
            return LockFreeTaskQueueCore.MAX_CAPACITY_MASK;
        }
        return 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m8855IL(int i) {
        if (i < 1073741823) {
            int itemCount = (LockFreeTaskQueueCore.MAX_CAPACITY_MASK - i) % this.f13713ill.getItemCount();
            if (itemCount == 0) {
                return 0;
            }
            return this.f13713ill.getItemCount() - itemCount;
        }
        return (i - LockFreeTaskQueueCore.MAX_CAPACITY_MASK) % this.f13713ill.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (ILil()) {
            return Integer.MAX_VALUE;
        }
        return this.f13713ill.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (I1I(i)) {
            Ilil(m8855IL(this.f13714.I11li1()) + LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
        } else {
            this.f13713ill.onBindViewHolder(viewHolder, m8855IL(i));
        }
    }
}
