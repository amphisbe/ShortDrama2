package com.novelah.page.task.adapter;

import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.mvvm.bus.Bus;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.page.task.net.UserReceiveReadChallengeBoxReq;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/task/adapter/ReadEarnPointAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/page/task/net/QueryReadChallengeDetailResp$RewardItemsDTO;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "progress", "", "<init>", "(Ljava/util/List;I)V", "getProgress", "()I", "setProgress", "(I)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "frameHolder1", "Landroid/animation/PropertyValuesHolder;", "frameHolder2", "frameHolder3", "initAnimator", "setAnimator", "view", "Landroid/view/View;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadEarnPointAdapter extends BaseQuickAdapter<QueryReadChallengeDetailResp.RewardItemsDTO, BaseViewHolder> {

    @Nullable
    private PropertyValuesHolder frameHolder1;

    @Nullable
    private PropertyValuesHolder frameHolder2;

    @Nullable
    private PropertyValuesHolder frameHolder3;
    private int progress;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(final QueryReadChallengeDetailResp.RewardItemsDTO rewardItemsDTO, final ReadEarnPointAdapter readEarnPointAdapter, final BaseViewHolder baseViewHolder, View view) {
        if (rewardItemsDTO.taskState == 2 && rewardItemsDTO.rewardStatus == 0) {
            JavaToKotlinNet.INSTANCE.userReceiveReadChallengeBoxReq(new UserReceiveReadChallengeBoxReq("", rewardItemsDTO.id), new J2KCallBackWithT<Object>() { // from class: com.novelah.page.task.adapter.ReadEarnPointAdapter$convert$1$1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(Object any) {
                    if (any == null) {
                        return;
                    }
                    rewardItemsDTO.rewardStatus = 1;
                    readEarnPointAdapter.notifyItemChanged(baseViewHolder.getBindingAdapterPosition());
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil("REFRESHREAD_EARN_POINT", String.class).I1I("");
                    ILLIi.I1I(readEarnPointAdapter.getContext(), readEarnPointAdapter.getContext().getString(R$string.Reward_x_points, rewardItemsDTO.gold));
                }
            });
        }
    }

    private final void initAnimator() {
        this.frameHolder1 = PropertyValuesHolder.ofKeyframe("rotation", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, -5.0f), Keyframe.ofFloat(0.2f, 5.0f), Keyframe.ofFloat(0.3f, -5.0f), Keyframe.ofFloat(0.4f, 5.0f), Keyframe.ofFloat(0.5f, -5.0f), Keyframe.ofFloat(0.6f, 5.0f), Keyframe.ofFloat(0.7f, -5.0f), Keyframe.ofFloat(0.8f, 5.0f), Keyframe.ofFloat(0.9f, -5.0f), Keyframe.ofFloat(1.0f, 0.0f));
        this.frameHolder2 = PropertyValuesHolder.ofKeyframe("ScaleX", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.3f), Keyframe.ofFloat(0.2f, 1.3f), Keyframe.ofFloat(0.3f, 1.3f), Keyframe.ofFloat(0.4f, 1.3f), Keyframe.ofFloat(0.5f, 1.3f), Keyframe.ofFloat(0.6f, 1.3f), Keyframe.ofFloat(0.7f, 1.3f), Keyframe.ofFloat(0.8f, 1.3f), Keyframe.ofFloat(0.9f, 1.3f), Keyframe.ofFloat(1.0f, 1.0f));
        this.frameHolder3 = PropertyValuesHolder.ofKeyframe("ScaleY", Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.1f, 1.3f), Keyframe.ofFloat(0.2f, 1.3f), Keyframe.ofFloat(0.3f, 1.3f), Keyframe.ofFloat(0.4f, 1.3f), Keyframe.ofFloat(0.5f, 1.3f), Keyframe.ofFloat(0.6f, 1.3f), Keyframe.ofFloat(0.7f, 1.3f), Keyframe.ofFloat(0.8f, 1.3f), Keyframe.ofFloat(0.9f, 1.3f), Keyframe.ofFloat(1.0f, 1.0f));
    }

    private final void setAnimator(View view, BaseViewHolder holder) {
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        PropertyValuesHolder propertyValuesHolder3 = this.frameHolder1;
        if (propertyValuesHolder3 == null || (propertyValuesHolder = this.frameHolder2) == null || (propertyValuesHolder2 = this.frameHolder3) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolder3, propertyValuesHolder, propertyValuesHolder2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setDuration(2000L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.start();
        holder.itemView.setTag(objectAnimatorOfPropertyValuesHolder);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull final QueryReadChallengeDetailResp.RewardItemsDTO item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int layoutPosition = holder.getLayoutPosition();
        if (this.progress > layoutPosition) {
            item.taskState = 2;
        } else {
            item.taskState = 4;
        }
        if (holder.itemView.getTag() != null) {
            Object tag = holder.itemView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.animation.Animator");
            ((Animator) tag).cancel();
        }
        holder.setText(R$id.tv_new_task_gold, item.gold);
        TextView textView = (TextView) holder.getView(R$id.tv_new_task_gold);
        View view = holder.getView(R$id.v_new_task_triangle);
        View view2 = holder.getView(R$id.v_left_new_task);
        ImageView imageView = (ImageView) holder.getView(R$id.iv_new_task_state);
        View view3 = holder.getView(R$id.v_right_new_task);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.task.adapter.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ReadEarnPointAdapter.convert$lambda$0(item, this, holder, view4);
            }
        });
        TextView textView2 = (TextView) holder.getView(R$id.tv_new_task_name);
        if (TextUtils.isEmpty(item.gold)) {
            textView.setText("");
            textView.setVisibility(8);
            view.setVisibility(8);
        } else {
            textView.setText(item.gold);
            textView.setVisibility(0);
            view.setVisibility(0);
        }
        item.tasktitle = getContext().getString(R$string.minutes_time, item.minutes.toString());
        if (this.progress == layoutPosition) {
            textView.setVisibility(0);
            view.setVisibility(0);
        } else {
            textView.setVisibility(4);
            view.setVisibility(4);
        }
        textView2.setText(TextUtils.isEmpty(item.tasktitle) ? "" : item.tasktitle);
        if (getData() != null) {
            int i = item.taskState;
            if (i == 1) {
                textView.setTextColor(ContextCompat.getColor(getContext(), R$color.color9F9F9F));
                textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_gray));
                view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_gray));
                imageView.setImageResource(R$drawable.icon_gold_gray);
                textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorC3C3C3));
            } else if (i == 2) {
                if (item.rewardStatus == 1) {
                    imageView.setImageResource(R$drawable.ic_box_grey);
                    textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorB4B4B4));
                } else {
                    imageView.setImageResource(R$drawable.ic_box_lingqu);
                    textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorB05224));
                    if (holder.itemView.getTag() == null) {
                        setAnimator(imageView, holder);
                    } else {
                        Object tag2 = holder.itemView.getTag();
                        Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.animation.Animator");
                        ((Animator) tag2).start();
                    }
                }
            } else if (i == 3) {
                textView.setTextColor(ContextCompat.getColor(getContext(), R$color.colorBA7452));
                textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_pink));
                view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_pink));
                imageView.setImageResource(R$drawable.icon_gold_pink);
                textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorD9B4A2));
            } else if (i == 4 || i == 5) {
                imageView.setImageResource(R$drawable.ic_box_weilingqu);
                textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorD9B4A2));
            }
            if (layoutPosition != 0 && layoutPosition != getData().size() - 1) {
                int i2 = item.taskState;
                if (i2 == 1) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    return;
                }
                if (i2 == 2) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    return;
                } else if (i2 == 3) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), 2131099991));
                    return;
                } else {
                    if (i2 == 4 || i2 == 5) {
                        view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink3));
                        view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorF9EDE3));
                        return;
                    }
                    return;
                }
            }
            if (layoutPosition == 0) {
                int i3 = item.taskState;
                if (i3 == 1) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    return;
                }
                if (i3 == 2) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_red));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    return;
                } else if (i3 == 3) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), 2131099991));
                    return;
                } else {
                    if (i3 == 4 || i3 == 5) {
                        view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink3));
                        view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorF9EDE3));
                        return;
                    }
                    return;
                }
            }
            int i4 = item.taskState;
            if (i4 == 1) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                return;
            }
            if (i4 == 2) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_red));
            } else if (i4 == 3) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink));
            } else if (i4 == 4 || i4 == 5) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink3));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorF9EDE3));
            }
        }
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public ReadEarnPointAdapter(@Nullable List<QueryReadChallengeDetailResp.RewardItemsDTO> list, int i) {
        super(R$layout.item_read_earn_point, list);
        this.progress = i;
        initAnimator();
    }
}
