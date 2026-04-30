package com.example.mvvm.base;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/example/mvvm/base/ActivityPlusUtil;", "", "<init>", "()V", "activityPlusListener", "Lcom/example/mvvm/base/ActivityPlusListener;", "getActivityPlusListener", "()Lcom/example/mvvm/base/ActivityPlusListener;", "setActivityPlusListener", "(Lcom/example/mvvm/base/ActivityPlusListener;)V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityPlusUtil {

    @NotNull
    public static final ActivityPlusUtil INSTANCE = new ActivityPlusUtil();

    @Nullable
    private static ActivityPlusListener activityPlusListener;

    @Nullable
    public final ActivityPlusListener getActivityPlusListener() {
        return activityPlusListener;
    }

    public final void setActivityPlusListener(@Nullable ActivityPlusListener activityPlusListener2) {
        activityPlusListener = activityPlusListener2;
    }

    private ActivityPlusUtil() {
    }
}
