package com.dylanc.viewbinding.base;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/dylanc/viewbinding/base/DoubleDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "viewbinding-base-ktx"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DoubleDiffCallback extends DiffUtil.ItemCallback<Double> {
    public boolean areContentsTheSame(double oldItem, double newItem) {
        return oldItem == newItem;
    }

    public boolean areItemsTheSame(double oldItem, double newItem) {
        return oldItem == newItem;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public /* bridge */ /* synthetic */ boolean areContentsTheSame(Double d, Double d2) {
        return areContentsTheSame(d.doubleValue(), d2.doubleValue());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public /* bridge */ /* synthetic */ boolean areItemsTheSame(Double d, Double d2) {
        return areItemsTheSame(d.doubleValue(), d2.doubleValue());
    }
}
