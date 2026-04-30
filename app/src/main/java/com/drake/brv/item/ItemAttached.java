package com.drake.brv.item;

import com.drake.brv.BindingAdapter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005R\u00020\u0006H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005R\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/drake/brv/item/ItemAttached;", "", "onViewAttachedToWindow", "", "holder", "Lcom/drake/brv/BindingAdapter$BindingViewHolder;", "Lcom/drake/brv/BindingAdapter;", "onViewDetachedFromWindow", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface ItemAttached {
    void onViewAttachedToWindow(@NotNull BindingAdapter.BindingViewHolder holder);

    void onViewDetachedFromWindow(@NotNull BindingAdapter.BindingViewHolder holder);
}
