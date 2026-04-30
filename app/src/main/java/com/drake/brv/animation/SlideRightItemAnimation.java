package com.drake.brv.animation;

import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/drake/brv/animation/SlideRightItemAnimation;", "Lcom/drake/brv/animation/ItemAnimation;", "()V", "onItemEnterAnimation", "", "view", "Landroid/view/View;", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SlideRightItemAnimation implements ItemAnimation {
    @Override // com.drake.brv.animation.ItemAnimation
    public void onItemEnterAnimation(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator.ofFloat(view, "translationX", view.getRootView().getWidth(), 0.0f).setDuration(300L).start();
    }
}
