package io.reactivex.flowables;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {
    final K key;

    @Nullable
    public K getKey() {
        return this.key;
    }

    public GroupedFlowable(@Nullable K k) {
        this.key = k;
    }
}
