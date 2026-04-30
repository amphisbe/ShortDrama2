package com.novelah.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.IiL;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0017\u001a\u00020\u0018H\u0003J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\rR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/novelah/widget/MusicView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mIsplay", "", "getMIsplay", "()Z", "setMIsplay", "(Z)V", "rotationAnim", "Landroid/animation/ObjectAnimator;", "iv_music_bg", "Landroid/widget/ImageView;", "vpicon", "init", "", "setPlayState", "isplay", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicView extends RelativeLayout {

    @Nullable
    private ImageView iv_music_bg;
    private boolean mIsplay;

    @Nullable
    private ObjectAnimator rotationAnim;

    @Nullable
    private ImageView vpicon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public final boolean getMIsplay() {
        return this.mIsplay;
    }

    public final void setMIsplay(boolean z) {
        this.mIsplay = z;
    }

    public final void setPlayState(boolean isplay) {
        this.mIsplay = isplay;
        if (!isplay) {
            ObjectAnimator objectAnimator = this.rotationAnim;
            if (objectAnimator != null) {
                objectAnimator.pause();
            }
            ImageView imageView = this.vpicon;
            if (imageView == null || imageView == null) {
                return;
            }
            imageView.setImageResource(R$drawable.icon_music_puase);
            return;
        }
        ObjectAnimator objectAnimator2 = this.rotationAnim;
        if (objectAnimator2 == null || !objectAnimator2.isPaused()) {
            ObjectAnimator objectAnimator3 = this.rotationAnim;
            if (objectAnimator3 != null) {
                objectAnimator3.start();
            }
        } else {
            ObjectAnimator objectAnimator4 = this.rotationAnim;
            if (objectAnimator4 != null) {
                objectAnimator4.resume();
            }
        }
        if (this.vpicon != null) {
            IiL iiLLIlIl = com.bumptech.glide.ILil.I11li1(getContext()).m4204IL().lIlIl(Integer.valueOf(R$drawable.animation_music));
            ImageView imageView2 = this.vpicon;
            Intrinsics.checkNotNull(imageView2);
            iiLLIlIl.m4194iLI(imageView2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    private final void init() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.view_music_layout, this);
        this.iv_music_bg = (ImageView) viewInflate.findViewById(R$id.iv_music_bg);
        this.vpicon = (ImageView) viewInflate.findViewById(R$id.iv_music_line);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.iv_music_bg, "rotation", 0.0f, 359.0f);
        this.rotationAnim = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        }
        ObjectAnimator objectAnimator = this.rotationAnim;
        if (objectAnimator != null) {
            objectAnimator.setDuration(10000L);
        }
        ObjectAnimator objectAnimator2 = this.rotationAnim;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(-1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }
}
