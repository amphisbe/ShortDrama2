package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/novelah/widget/RewardAdFreeView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tvAdFreeTime", "Landroid/widget/TextView;", "rlRewardFree", "ivAdEnd", "Landroid/widget/ImageView;", "ivRewardFreeVideo", "initView", "", "isDay", "isday", "", "setTime", "time", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardAdFreeView extends RelativeLayout {

    @NotNull
    private Context context;

    @Nullable
    private ImageView ivAdEnd;

    @Nullable
    private ImageView ivRewardFreeVideo;

    @Nullable
    private RelativeLayout rlRewardFree;

    @Nullable
    private TextView tvAdFreeTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdFreeView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    public final void setTime(@NotNull String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        TextView textView = this.tvAdFreeTime;
        if (textView != null) {
            textView.setText(this.context.getString(R$string.key25_finovel, time));
        }
    }

    private final void initView(Context context) {
        LayoutInflater.from(context).inflate(R$layout.view_reward_ad_free_layout, (ViewGroup) this, true);
        this.tvAdFreeTime = (TextView) findViewById(R$id.tv_ad_free_time);
        this.rlRewardFree = (RelativeLayout) findViewById(R$id.rl_reward_free);
        this.ivRewardFreeVideo = (ImageView) findViewById(R$id.iv_reward_free_video);
        this.ivAdEnd = (ImageView) findViewById(R$id.iv_ad_end);
    }

    public final void isDay(boolean isday) {
        if (isday) {
            RelativeLayout relativeLayout = this.rlRewardFree;
            if (relativeLayout != null) {
                relativeLayout.setBackgroundResource(R$drawable.bg_reward_ad_free_day);
            }
            TextView textView = this.tvAdFreeTime;
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(this.context, 2131100058));
            }
            ImageView imageView = this.ivRewardFreeVideo;
            if (imageView != null) {
                imageView.setImageResource(R$drawable.ic_ad_reward_free);
            }
            ImageView imageView2 = this.ivAdEnd;
            if (imageView2 != null) {
                imageView2.setImageResource(R$drawable.ic_reward_free_right_day);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = this.rlRewardFree;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(R$drawable.bg_reward_ad_free_night);
        }
        TextView textView2 = this.tvAdFreeTime;
        if (textView2 != null) {
            textView2.setTextColor(ContextCompat.getColor(this.context, 2131100058));
        }
        ImageView imageView3 = this.ivRewardFreeVideo;
        if (imageView3 != null) {
            imageView3.setImageResource(R$drawable.ic_ad_reward_free);
        }
        ImageView imageView4 = this.ivAdEnd;
        if (imageView4 != null) {
            imageView4.setImageResource(R$drawable.ic_reward_free_right_night);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdFreeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardAdFreeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        initView(context);
    }
}
