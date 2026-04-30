package com.dylanc.viewbinding.nonreflection;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00010\u0005¢\u0006\u0002\u0010\u0007\u001a2\u0010\b\u001a\u00020\t\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H\n0\u0005\u001aG\u0010\u000f\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00010\u00052\u001d\u0010\r\u001a\u0019\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011\u001aE\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0012\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00122#\u0010\r\u001a\u001f\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0012\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\b\u0011¨\u0006\u0013"}, d2 = {"getBinding", "VB", "Landroidx/viewbinding/ViewBinding;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "bind", "Lkotlin/Function1;", "Landroid/view/View;", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Lkotlin/jvm/functions/Function1;)Landroidx/viewbinding/ViewBinding;", "onItemClick", "", "T", "Lcom/dylanc/viewbinding/nonreflection/OnItemClickListener;", "holder", "block", "", "withBinding", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "Lcom/dylanc/viewbinding/nonreflection/BindingViewHolder;", "viewbinding-nonreflection-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewHolderKt {
    @NotNull
    public static final <VB extends ViewBinding> RecyclerView.ViewHolder withBinding(@NotNull RecyclerView.ViewHolder viewHolder, @NotNull Function1<? super View, ? extends VB> bind, @NotNull Function2<? super VB, ? super RecyclerView.ViewHolder, Unit> block) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(getBinding(viewHolder, bind), viewHolder);
        return viewHolder;
    }

    @NotNull
    public static final <VB extends ViewBinding> VB getBinding(@NotNull RecyclerView.ViewHolder viewHolder, @NotNull Function1<? super View, ? extends VB> bind) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        Intrinsics.checkNotNullParameter(bind, "bind");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return (VB) ViewKt.getBinding(itemView, bind);
    }

    public static final <T> void onItemClick(@NotNull OnItemClickListener<T> onItemClickListener, @NotNull RecyclerView.ViewHolder holder, @NotNull Function1<? super Integer, ? extends T> block) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "<this>");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(block, "block");
        onItemClickListener.onItemClick(block.invoke(Integer.valueOf(holder.getAdapterPosition())), holder.getAdapterPosition());
    }

    @NotNull
    public static final <VB extends ViewBinding> BindingViewHolder<VB> withBinding(@NotNull BindingViewHolder<VB> bindingViewHolder, @NotNull Function2<? super VB, ? super BindingViewHolder<VB>, Unit> block) {
        Intrinsics.checkNotNullParameter(bindingViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(bindingViewHolder.getBinding(), bindingViewHolder);
        return bindingViewHolder;
    }
}
