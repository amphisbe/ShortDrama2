package com.novelah.page.task.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.page.task.net.QueryShiWanMultipleDetailResponse;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/novelah/page/task/adapter/ShiwanMultipleDetailAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailResponse$RewardItemsDTO;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "progress", "", "<init>", "(Ljava/util/List;I)V", "getProgress", "()I", "setProgress", "(I)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShiwanMultipleDetailAdapter extends BaseQuickAdapter<QueryShiWanMultipleDetailResponse.RewardItemsDTO, BaseViewHolder> {
    private int progress;

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull QueryShiWanMultipleDetailResponse.RewardItemsDTO item) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int layoutPosition = holder.getLayoutPosition();
        if (this.progress > layoutPosition) {
            item.taskState = 2;
        } else {
            item.taskState = 4;
        }
        holder.setText(R$id.tv_new_task_gold, item.gold);
        TextView textView = (TextView) holder.getView(R$id.tv_new_task_gold);
        View view = holder.getView(R$id.v_new_task_triangle);
        View view2 = holder.getView(R$id.v_left_new_task);
        ImageView imageView = (ImageView) holder.getView(R$id.iv_new_task_state);
        View view3 = holder.getView(R$id.v_right_new_task);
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
        String string = getContext().getString(R$string.reach_point, item.plannum.toString());
        item.tasktitle = string;
        textView2.setText(TextUtils.isEmpty(string) ? "" : item.tasktitle);
        if (getData() != null) {
            int i2 = item.taskState;
            if (i2 == 1) {
                i = 1;
                textView.setTextColor(ContextCompat.getColor(getContext(), R$color.color9F9F9F));
                textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_gray));
                view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_gray));
                imageView.setImageResource(R$drawable.icon_gold_gray);
                textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorC3C3C3));
            } else {
                i = 1;
                if (i2 == 2) {
                    textView.setTextColor(ContextCompat.getColor(getContext(), 2131100058));
                    textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_red));
                    view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_red));
                    imageView.setImageResource(R$drawable.icon_gold);
                    textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorFB554B));
                } else if (i2 == 3) {
                    textView.setTextColor(ContextCompat.getColor(getContext(), R$color.colorBA7452));
                    textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_pink));
                    view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_pink));
                    imageView.setImageResource(R$drawable.icon_gold_pink);
                    textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorD9B4A2));
                } else if (i2 == 4 || i2 == 5) {
                    textView.setTextColor(ContextCompat.getColor(getContext(), R$color.colorBA7452));
                    textView.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_tsk_text_pink2));
                    view.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_triangle_down_pink2));
                    imageView.setImageResource(R$drawable.icon_gold_pink);
                    textView2.setTextColor(ContextCompat.getColor(getContext(), R$color.colorD9B4A2));
                }
            }
            if (layoutPosition != 0 && layoutPosition != getData().size() - 1) {
                int i3 = item.taskState;
                if (i3 == i) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    return;
                }
                if (i3 == 2) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    return;
                } else if (i3 == 3) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), 2131099991));
                    return;
                } else {
                    if (i3 == 4 || i3 == 5) {
                        view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorEEE9E3));
                        view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorEEE9E3));
                        return;
                    }
                    return;
                }
            }
            if (layoutPosition == 0) {
                int i4 = item.taskState;
                if (i4 == 1) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                    return;
                }
                if (i4 == 2) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_red));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                    return;
                } else if (i4 == 3) {
                    view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                    view3.setBackground(ContextCompat.getDrawable(getContext(), 2131099991));
                    return;
                } else {
                    if (i4 == 4 || i4 == 5) {
                        view2.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink2));
                        view3.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorEEE9E3));
                        return;
                    }
                    return;
                }
            }
            int i5 = item.taskState;
            if (i5 == 1) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_yellow));
                return;
            }
            if (i5 == 2) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorFB554B));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_red));
            } else if (i5 == 3) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.color6BC8AA));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink));
            } else if (i5 == 4 || i5 == 5) {
                view2.setBackground(ContextCompat.getDrawable(getContext(), R$color.colorEEE9E3));
                view3.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.bg_new_task_pink2));
            }
        }
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public ShiwanMultipleDetailAdapter(@Nullable List<QueryShiWanMultipleDetailResponse.RewardItemsDTO> list, int i) {
        super(R$layout.item_shiwan_multiple_detail, list);
        this.progress = i;
    }
}
