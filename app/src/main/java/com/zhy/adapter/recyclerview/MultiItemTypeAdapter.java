package com.zhy.adapter.recyclerview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.Adapter<ViewHolder> {
    protected Context mContext;
    protected List<T> mDatas;
    protected p072L1ILII.ILil mItemViewDelegateManager = new p072L1ILII.ILil();
    protected I1I mOnItemClickListener;

    public interface I1I {
        void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int i);

        boolean onItemLongClick(View view, RecyclerView.ViewHolder viewHolder, int i);
    }

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewHolder f14446ill;

        public IL1Iii(ViewHolder viewHolder) {
            this.f14446ill = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MultiItemTypeAdapter.this.mOnItemClickListener != null) {
                MultiItemTypeAdapter.this.mOnItemClickListener.onItemClick(view, this.f14446ill, this.f14446ill.getAdapterPosition());
            }
        }
    }

    public class ILil implements View.OnLongClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewHolder f14448ill;

        public ILil(ViewHolder viewHolder) {
            this.f14448ill = viewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (MultiItemTypeAdapter.this.mOnItemClickListener == null) {
                return false;
            }
            return MultiItemTypeAdapter.this.mOnItemClickListener.onItemLongClick(view, this.f14448ill, this.f14448ill.getAdapterPosition());
        }
    }

    public MultiItemTypeAdapter addItemViewDelegate(p072L1ILII.IL1Iii iL1Iii) {
        this.mItemViewDelegateManager.ILil(iL1Iii);
        return this;
    }

    public boolean isEnabled(int i) {
        return true;
    }

    public void onViewHolderCreated(ViewHolder viewHolder, View view) {
    }

    public MultiItemTypeAdapter addItemViewDelegate(int i, p072L1ILII.IL1Iii iL1Iii) {
        this.mItemViewDelegateManager.IL1Iii(i, iL1Iii);
        return this;
    }

    public void convert(ViewHolder viewHolder, T t) {
        this.mItemViewDelegateManager.I1I(viewHolder, t, viewHolder.getAdapterPosition());
    }

    public List<T> getDatas() {
        return this.mDatas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDatas.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        convert(viewHolder, this.mDatas.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ViewHolder viewHolderILil = ViewHolder.ILil(this.mContext, viewGroup, this.mItemViewDelegateManager.m2720IL(i).I1I());
        onViewHolderCreated(viewHolderILil, viewHolderILil.getConvertView());
        setListener(viewGroup, viewHolderILil, i);
        return viewHolderILil;
    }

    public void setOnItemClickListener(I1I i1i) {
        this.mOnItemClickListener = i1i;
    }

    public boolean useItemViewDelegateManager() {
        return this.mItemViewDelegateManager.Ilil() > 0;
    }

    public MultiItemTypeAdapter(Context context, List list) {
        this.mContext = context;
        this.mDatas = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!useItemViewDelegateManager()) {
            return super.getItemViewType(i);
        }
        return this.mItemViewDelegateManager.m2721lLi1LL(this.mDatas.get(i), i);
    }

    public void setListener(ViewGroup viewGroup, ViewHolder viewHolder, int i) {
        if (!isEnabled(i)) {
            return;
        }
        viewHolder.getConvertView().setOnClickListener(new IL1Iii(viewHolder));
        viewHolder.getConvertView().setOnLongClickListener(new ILil(viewHolder));
    }
}
