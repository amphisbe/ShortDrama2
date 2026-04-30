package com.lxj.easyadapter;

import android.util.SparseArray;
import com.novelah.page.video.LandscapeVideoActivity;
import com.smartdigimkt.q0.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J5\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\r\u001a\u00020\bJ\u001b\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u0019\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\bR\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/lxj/easyadapter/ItemDelegateManager;", "T", "", "()V", "delegates", "Landroid/util/SparseArray;", "Lcom/lxj/easyadapter/ItemDelegate;", "itemViewDelegateCount", "", "getItemViewDelegateCount", "()I", "addDelegate", "delegate", "viewType", "convert", "", "holder", "Lcom/lxj/easyadapter/ViewHolder;", LandscapeVideoActivity.EXTRA_ITEM, b.b0, "payloads", "", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;ILjava/util/List;)V", "getItemLayoutId", "getItemViewDelegate", "getItemViewType", "(Ljava/lang/Object;I)I", "itemViewDelegate", "removeDelegate", "itemType", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ItemDelegateManager<T> {

    @NotNull
    private SparseArray<ItemDelegate<T>> delegates = new SparseArray<>();

    @NotNull
    public final ItemDelegateManager<T> addDelegate(@NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegates.put(this.delegates.size(), delegate);
        return this;
    }

    public final int getItemViewType(T item, int position) {
        int size = this.delegates.size() - 1;
        if (size < 0) {
            return 0;
        }
        while (true) {
            int i = size - 1;
            if (this.delegates.valueAt(size).isThisType(item, position)) {
                return this.delegates.keyAt(size);
            }
            if (i < 0) {
                return 0;
            }
            size = i;
        }
    }

    @NotNull
    public final ItemDelegateManager<T> removeDelegate(@NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        int iIndexOfValue = this.delegates.indexOfValue(delegate);
        if (iIndexOfValue >= 0) {
            this.delegates.removeAt(iIndexOfValue);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void convert$default(ItemDelegateManager itemDelegateManager, ViewHolder viewHolder, Object obj, int i, List list, int i2, Object obj2) {
        if ((i2 & 8) != 0) {
            list = null;
        }
        itemDelegateManager.convert(viewHolder, obj, i, list);
    }

    public final void convert(@NotNull ViewHolder holder, T item, int position, @Nullable List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int size = this.delegates.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ItemDelegate<T> itemDelegateValueAt = this.delegates.valueAt(i);
            if (itemDelegateValueAt.isThisType(item, position)) {
                List<? extends Object> list = payloads;
                if (list == null || list.isEmpty()) {
                    itemDelegateValueAt.bind(holder, item, position);
                    return;
                } else {
                    itemDelegateValueAt.bindWithPayloads(holder, item, position, payloads);
                    return;
                }
            }
            i = i2;
        }
    }

    @NotNull
    public final ItemDelegate<T> getItemViewDelegate(int viewType) {
        ItemDelegate<T> itemDelegate = this.delegates.get(viewType);
        Intrinsics.checkNotNull(itemDelegate);
        return itemDelegate;
    }

    public final int getItemViewDelegateCount() {
        return this.delegates.size();
    }

    @NotNull
    public final ItemDelegateManager<T> addDelegate(int viewType, @NotNull ItemDelegate<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (this.delegates.get(viewType) == null) {
            this.delegates.put(viewType, delegate);
            return this;
        }
        throw new IllegalArgumentException("An ItemDelegate is already registered for the viewType = " + viewType + ". Already registered ItemDelegate is " + this.delegates.get(viewType));
    }

    public final int getItemLayoutId(int viewType) {
        return getItemViewDelegate(viewType).getLayoutId();
    }

    @NotNull
    public final ItemDelegateManager<T> removeDelegate(int itemType) {
        int iIndexOfKey = this.delegates.indexOfKey(itemType);
        if (iIndexOfKey >= 0) {
            this.delegates.removeAt(iIndexOfKey);
        }
        return this;
    }

    public final int getItemViewType(@NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkNotNullParameter(itemViewDelegate, "itemViewDelegate");
        return this.delegates.indexOfValue(itemViewDelegate);
    }
}
