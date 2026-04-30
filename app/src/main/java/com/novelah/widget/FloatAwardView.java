package com.novelah.widget;

import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.novelah.dialog.RewardTaskDialog;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.net.response.GetEarnPointsRewardResp;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0019H\u0002J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/novelah/widget/FloatAwardView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rlGoldBox", "ivGoldBox", "Landroid/widget/ImageView;", "ivBoxClose", "tvAward", "Landroidx/appcompat/widget/AppCompatTextView;", "isShortVideoMenu", "", "isShortVideoMenu$app_StoryMorphOnlineRelease", "()Z", "setShortVideoMenu$app_StoryMorphOnlineRelease", "(Z)V", "initView", "", "setColseListen", "listener", "Landroid/view/View$OnClickListener;", "setData", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GetEarnPointsRewardResp;", "jump", "startFrameAnimation", "imageView", "Landroid/view/View;", "stopFrameAnimation", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatAwardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatAwardView.kt\ncom/novelah/widget/FloatAwardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
public final class FloatAwardView extends RelativeLayout {

    @NotNull
    private Context context;
    private boolean isShortVideoMenu;

    @Nullable
    private ImageView ivBoxClose;

    @Nullable
    private ImageView ivGoldBox;

    @Nullable
    private RelativeLayout rlGoldBox;

    @Nullable
    private AppCompatTextView tvAward;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatAwardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    /* JADX INFO: renamed from: isShortVideoMenu$app_StoryMorphOnlineRelease, reason: from getter */
    public final boolean getIsShortVideoMenu() {
        return this.isShortVideoMenu;
    }

    public final void setColseListen(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ImageView imageView = this.ivBoxClose;
        if (imageView != null) {
            imageView.setOnClickListener(listener);
        }
    }

    public final void setData(@NotNull GetEarnPointsRewardResp item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        if (strM4426IL == null || strM4426IL.length() == 0) {
            AppCompatTextView appCompatTextView = this.tvAward;
            if (appCompatTextView != null) {
                appCompatTextView.setText(R$string.key10_finovel);
            }
            ImageView imageView = this.ivGoldBox;
            if (imageView != null) {
                imageView.setImageResource(R$drawable.ic_float_box);
            }
            ImageView imageView2 = this.ivGoldBox;
            if (imageView2 != null) {
                stopFrameAnimation(imageView2);
            }
        } else if (item.getRewardGold() > 0) {
            AppCompatTextView appCompatTextView2 = this.tvAward;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setText(String.valueOf(item.getRewardGold()));
            }
            ImageView imageView3 = this.ivGoldBox;
            if (imageView3 != null) {
                imageView3.setImageResource(R$drawable.ic_float_box);
            }
            ImageView imageView4 = this.ivGoldBox;
            if (imageView4 != null) {
                stopFrameAnimation(imageView4);
            }
            ImageView imageView5 = this.ivGoldBox;
            if (imageView5 != null) {
                startFrameAnimation(imageView5);
            }
        } else {
            AppCompatTextView appCompatTextView3 = this.tvAward;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setText(R$string.key18_finovel);
            }
            ImageView imageView6 = this.ivGoldBox;
            if (imageView6 != null) {
                imageView6.setImageResource(R$drawable.ic_float_box);
            }
            ImageView imageView7 = this.ivGoldBox;
            if (imageView7 != null) {
                stopFrameAnimation(imageView7);
            }
        }
        ImageView imageView8 = this.ivGoldBox;
        if (imageView8 != null) {
            imageView8.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13849ill.jump();
                }
            });
        }
        AppCompatTextView appCompatTextView4 = this.tvAward;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13200ill.jump();
                }
            });
        }
    }

    public final void setShortVideoMenu$app_StoryMorphOnlineRelease(boolean z) {
        this.isShortVideoMenu = z;
    }

    public final void startFrameAnimation(@NotNull View imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imageView, PropertyValuesHolder.ofKeyframe("rotation", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -5.0f), Keyframe.ofFloat(0.2f, 5.0f), Keyframe.ofFloat(0.3f, -5.0f), Keyframe.ofFloat(0.4f, 5.0f), Keyframe.ofFloat(0.5f, -5.0f), Keyframe.ofFloat(0.6f, 5.0f), Keyframe.ofFloat(0.7f, -5.0f), Keyframe.ofFloat(0.8f, 5.0f), Keyframe.ofFloat(0.9f, -5.0f), Keyframe.ofFloat(1.0f, 0.0f)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(2000L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.start();
        imageView.setTag(objectAnimatorOfPropertyValuesHolder);
    }

    public final void stopFrameAnimation(@NotNull View imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Object tag = imageView.getTag();
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        if (animator != null) {
            animator.cancel();
        }
        imageView.setRotation(0.0f);
        imageView.setTag(null);
    }

    private final void initView(Context context) {
        AppCompatTextView appCompatTextView;
        LayoutInflater.from(context).inflate(R$layout.view_float_award_layout, (ViewGroup) this, true);
        this.tvAward = (AppCompatTextView) findViewById(R$id.tv_award);
        this.ivBoxClose = (ImageView) findViewById(R$id.iv_box_close);
        this.ivGoldBox = (ImageView) findViewById(R$id.iv_gold_box);
        this.rlGoldBox = (RelativeLayout) findViewById(R$id.rl_gold_box);
        if (Build.VERSION.SDK_INT < 26 && (appCompatTextView = this.tvAward) != null) {
            appCompatTextView.setTextSize(1, context.getResources().getDimension(2131165722));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jump() {
        if (!AbstractC3169il.ILil() && LoginUtil.INSTANCE.isLogin(this.context)) {
            RewardTaskDialog.Companion.open$default(RewardTaskDialog.INSTANCE, this.context, null, EarnPointTaskPosition.HOME_PAGE, this.isShortVideoMenu, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatAwardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatAwardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }
}
