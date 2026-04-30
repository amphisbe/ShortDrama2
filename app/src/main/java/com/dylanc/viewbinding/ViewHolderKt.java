package com.dylanc.viewbinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b\u001a\u001e\u0010\u0006\u001a\u0002H\u0002\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u0007H\u0086\b¢\u0006\u0002\u0010\b\u001a2\u0010\t\u001a\u00020\n\"\u0004\b\u0000\u0010\u000b*\b\u0012\u0004\u0012\u0002H\u000b0\f2\u0006\u0010\r\u001a\u00020\u00072\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u000b0\u000f\u001a;\u0010\u0011\u001a\u00020\u0007\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00072\u001d\u0010\u000e\u001a\u0019\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0013H\u0086\bø\u0001\u0000\u001aE\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00012#\u0010\u000e\u001a\u001f\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0002\b\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"BindingViewHolder", "Lcom/dylanc/viewbinding/BindingViewHolder;", "VB", "Landroidx/viewbinding/ViewBinding;", "parent", "Landroid/view/ViewGroup;", "getBinding", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Landroidx/viewbinding/ViewBinding;", "onItemClick", "", "T", "Lcom/dylanc/viewbinding/OnItemClickListener;", "holder", "block", "Lkotlin/Function1;", "", "withBinding", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "viewbinding-ktx"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ViewHolderKt {
    @NotNull
    public static final <VB extends ViewBinding> BindingViewHolder<VB> withBinding(@NotNull BindingViewHolder<VB> bindingViewHolder, @NotNull Function2<? super VB, ? super BindingViewHolder<VB>, Unit> block) {
        Intrinsics.checkNotNullParameter(bindingViewHolder, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(bindingViewHolder.getBinding(), bindingViewHolder);
        return bindingViewHolder;
    }

    public static final /* synthetic */ <VB extends ViewBinding> BindingViewHolder<VB> BindingViewHolder(ViewGroup parent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(parent.context)");
        Intrinsics.reifiedOperationMarker(4, "VB");
        Object objInvoke = ViewBinding.class.getMethod("inflate", LayoutInflater.class, ViewGroup.class, Boolean.TYPE).invoke(null, layoutInflaterFrom, parent, Boolean.FALSE);
        Intrinsics.reifiedOperationMarker(1, "VB");
        return new BindingViewHolder<>((ViewBinding) objInvoke);
    }

    public static final /* synthetic */ <VB extends ViewBinding> VB getBinding(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Intrinsics.reifiedOperationMarker(4, "VB");
        return (VB) ViewKt.getBinding(itemView, ViewBinding.class);
    }

    public static final <T> void onItemClick(@NotNull OnItemClickListener<T> onItemClickListener, @NotNull RecyclerView.ViewHolder holder, @NotNull Function1<? super Integer, ? extends T> block) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "<this>");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(block, "block");
        onItemClickListener.onItemClick(block.invoke(Integer.valueOf(holder.getAdapterPosition())), holder.getAdapterPosition());
    }

    public static final /* synthetic */ <VB extends ViewBinding> RecyclerView.ViewHolder withBinding(RecyclerView.ViewHolder viewHolder, Function2<? super VB, ? super RecyclerView.ViewHolder, Unit> block) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Intrinsics.reifiedOperationMarker(4, "VB");
        block.invoke(ViewKt.getBinding(itemView, ViewBinding.class), viewHolder);
        return viewHolder;
    }
}
