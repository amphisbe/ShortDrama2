package com.dylanc.viewbinding.base;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.novelah.page.video.LandscapeVideoActivity;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004:\u0002\u001b\u001cB\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ\u0014\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ%\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0014H&¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0010\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0014H\u0016R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/dylanc/viewbinding/base/SimpleListAdapter;", "T", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/dylanc/viewbinding/base/SimpleListAdapter$BindingViewHolder;", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "onItemClickListener", "Lcom/dylanc/viewbinding/base/SimpleListAdapter$OnItemClickListener;", "onItemLongClickListener", "doOnItemClick", "", "block", "doOnItemLongClick", "onBindViewHolder", "binding", LandscapeVideoActivity.EXTRA_ITEM, b.b0, "", "(Landroidx/viewbinding/ViewBinding;Ljava/lang/Object;I)V", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "BindingViewHolder", "OnItemClickListener", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SimpleListAdapter<T, VB extends ViewBinding> extends ListAdapter<T, BindingViewHolder<VB>> {

    @Nullable
    private OnItemClickListener<T> onItemClickListener;

    @Nullable
    private OnItemClickListener<T> onItemLongClickListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0004\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/dylanc/viewbinding/base/SimpleListAdapter$BindingViewHolder;", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "(Landroidx/viewbinding/ViewBinding;)V", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "Landroidx/viewbinding/ViewBinding;", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class BindingViewHolder<VB extends ViewBinding> extends RecyclerView.ViewHolder {

        @NotNull
        private final VB binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BindingViewHolder(@NotNull VB binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        @NotNull
        public final VB getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/dylanc/viewbinding/base/SimpleListAdapter$OnItemClickListener;", "T", "", "onItemClick", "", LandscapeVideoActivity.EXTRA_ITEM, b.b0, "", "(Ljava/lang/Object;I)V", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnItemClickListener<T> {
        void onItemClick(T item, int position);
    }

    public abstract void onBindViewHolder(@NotNull VB binding, T item, int position);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleListAdapter(@NotNull DiffUtil.ItemCallback<T> diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreateViewHolder$lambda-2$lambda-0, reason: not valid java name */
    public static final void m4407onCreateViewHolder$lambda2$lambda0(SimpleListAdapter this$0, BindingViewHolder this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        OnItemClickListener<T> onItemClickListener = this$0.onItemClickListener;
        if (onItemClickListener == null) {
            return;
        }
        onItemClickListener.onItemClick(this$0.getItem(this_apply.getAdapterPosition()), this_apply.getAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreateViewHolder$lambda-2$lambda-1, reason: not valid java name */
    public static final boolean m4408onCreateViewHolder$lambda2$lambda1(SimpleListAdapter this$0, BindingViewHolder this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        OnItemClickListener<T> onItemClickListener = this$0.onItemLongClickListener;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(this$0.getItem(this_apply.getAdapterPosition()), this_apply.getAdapterPosition());
        }
        return this$0.onItemLongClickListener != null;
    }

    public final void doOnItemClick(@NotNull OnItemClickListener<T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onItemClickListener = block;
    }

    public final void doOnItemLongClick(@NotNull OnItemClickListener<T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onItemLongClickListener = block;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BindingViewHolder<VB> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        onBindViewHolder(holder.getBinding(), getItem(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BindingViewHolder<VB> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final BindingViewHolder<VB> bindingViewHolder = new BindingViewHolder<>(ViewBindingUtil.inflateWithGeneric(this, parent));
        bindingViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.dylanc.viewbinding.base.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SimpleListAdapter.m4407onCreateViewHolder$lambda2$lambda0(this.f4710ill, bindingViewHolder, view);
            }
        });
        bindingViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.dylanc.viewbinding.base.I1I
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SimpleListAdapter.m4408onCreateViewHolder$lambda2$lambda1(this.f4707ill, bindingViewHolder, view);
            }
        });
        return bindingViewHolder;
    }
}
