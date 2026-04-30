package com.novelah.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import com.novelah.net.response.BubbleListItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\rH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/novelah/widget/BubbleImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mBubbleItem", "Lcom/novelah/net/response/BubbleListItem;", "getMBubbleItem", "()Lcom/novelah/net/response/BubbleListItem;", "setMBubbleItem", "(Lcom/novelah/net/response/BubbleListItem;)V", "mAnimatorSet", "Landroid/animation/AnimatorSet;", "getMAnimatorSet", "()Landroid/animation/AnimatorSet;", "setMAnimatorSet", "(Landroid/animation/AnimatorSet;)V", "setDate", "", "bubbleItem", "setAnimator", "animator", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BubbleImageView extends AppCompatImageView {

    @Nullable
    private AnimatorSet mAnimatorSet;

    @Nullable
    private BubbleListItem mBubbleItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubbleImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final AnimatorSet getMAnimatorSet() {
        return this.mAnimatorSet;
    }

    @Nullable
    public final BubbleListItem getMBubbleItem() {
        return this.mBubbleItem;
    }

    public void setAnimator(@NotNull AnimatorSet animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.mAnimatorSet = animator;
    }

    public void setDate(@NotNull BubbleListItem bubbleItem) {
        Intrinsics.checkNotNullParameter(bubbleItem, "bubbleItem");
        this.mBubbleItem = bubbleItem;
    }

    public final void setMAnimatorSet(@Nullable AnimatorSet animatorSet) {
        this.mAnimatorSet = animatorSet;
    }

    public final void setMBubbleItem(@Nullable BubbleListItem bubbleListItem) {
        this.mBubbleItem = bubbleListItem;
    }
}
