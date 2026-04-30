package com.drake.brv.listener;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/drake/brv/listener/ProxyDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "newModels", "", "", "oldModels", "callback", "Lcom/drake/brv/listener/ItemDifferCallback;", "(Ljava/util/List;Ljava/util/List;Lcom/drake/brv/listener/ItemDifferCallback;)V", "getCallback", "()Lcom/drake/brv/listener/ItemDifferCallback;", "areContentsTheSame", "", "oldItemPosition", "", "newItemPosition", "areItemsTheSame", "getChangePayload", "getNewListSize", "getOldListSize", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ProxyDiffCallback extends DiffUtil.Callback {

    @NotNull
    private final ItemDifferCallback callback;

    @Nullable
    private final List<Object> newModels;

    @Nullable
    private final List<Object> oldModels;

    public ProxyDiffCallback(@Nullable List<? extends Object> list, @Nullable List<? extends Object> list2, @NotNull ItemDifferCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.newModels = list;
        this.oldModels = list2;
        this.callback = callback;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        List<Object> list = this.oldModels;
        if (list != null && this.newModels != null) {
            Object obj = list.get(oldItemPosition);
            Object obj2 = this.newModels.get(newItemPosition);
            if (obj != null && obj2 != null) {
                return this.callback.areContentsTheSame(obj, obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        List<Object> list = this.oldModels;
        if (list != null && this.newModels != null) {
            Object obj = list.get(oldItemPosition);
            Object obj2 = this.newModels.get(newItemPosition);
            if (obj != null && obj2 != null) {
                return this.callback.areItemsTheSame(obj, obj2);
            }
            if (obj == null && obj2 == null) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final ItemDifferCallback getCallback() {
        return this.callback;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    @Nullable
    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        List<Object> list = this.oldModels;
        if (list != null && this.newModels != null) {
            Object obj = list.get(oldItemPosition);
            Object obj2 = this.newModels.get(newItemPosition);
            if (obj != null && obj2 != null) {
                return this.callback.getChangePayload(obj, obj2);
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        List<Object> list = this.newModels;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        List<Object> list = this.oldModels;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
