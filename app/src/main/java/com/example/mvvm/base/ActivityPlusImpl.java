package com.example.mvvm.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0014\u0010\b\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0014\u0010\t\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0014\u0010\n\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016J\u0014\u0010\u000b\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0016¨\u0006\f"}, d2 = {"Lcom/example/mvvm/base/ActivityPlusImpl;", "Lcom/example/mvvm/base/ActivityPlusListener;", "<init>", "()V", "observeExtraKey", "", "activity", "Lcom/example/mvvm/base/BaseActivity;", "createExtra", "resumeExtra", "pauseExtra", "destroyExtra", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ActivityPlusImpl implements ActivityPlusListener {
    @Override // com.example.mvvm.base.ActivityPlusListener
    public void createExtra(@NotNull BaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.example.mvvm.base.ActivityPlusListener
    public void destroyExtra(@NotNull BaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.example.mvvm.base.ActivityPlusListener
    public void observeExtraKey(@NotNull BaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.example.mvvm.base.ActivityPlusListener
    public void pauseExtra(@NotNull BaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.example.mvvm.base.ActivityPlusListener
    public void resumeExtra(@NotNull BaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
