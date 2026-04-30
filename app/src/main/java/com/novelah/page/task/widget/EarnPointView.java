package com.novelah.page.task.widget;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.novelah.page.task.adapter.ShiwanMultipleDetailAdapter;
import com.novelah.page.task.net.QueryShiWanMultipleDetailResponse;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ItemTaskcenterShiwanTaskEarnPointLayoutBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/novelah/page/task/widget/EarnPointView;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/novelah/storyon/databinding/ItemTaskcenterShiwanTaskEarnPointLayoutBinding;", "getBinding", "()Lcom/novelah/storyon/databinding/ItemTaskcenterShiwanTaskEarnPointLayoutBinding;", "setBinding", "(Lcom/novelah/storyon/databinding/ItemTaskcenterShiwanTaskEarnPointLayoutBinding;)V", "setData", "", "queryShiWanMultipleDetailResponse", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailResponse;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EarnPointView extends RelativeLayout {

    @NotNull
    private ItemTaskcenterShiwanTaskEarnPointLayoutBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EarnPointView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setData(@Nullable QueryShiWanMultipleDetailResponse queryShiWanMultipleDetailResponse) {
        if (queryShiWanMultipleDetailResponse != null) {
            this.binding.f12352iI1iI.setText(Html.fromHtml(getContext().getString(R$string.try_app_earn_point, "<b><font color='#FF493E' >" + queryShiWanMultipleDetailResponse.totalReward + "</font></b>")));
            this.binding.f12349IIiI.setText(queryShiWanMultipleDetailResponse.curTotalGold);
            this.binding.f12354lliiI1.setText(queryShiWanMultipleDetailResponse.curTotalReward);
            this.binding.f28734LLL.setText(Html.fromHtml(queryShiWanMultipleDetailResponse.bottomContent));
            this.binding.f12353ill.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            this.binding.f12353ill.setAdapter(new ShiwanMultipleDetailAdapter(queryShiWanMultipleDetailResponse.rewardItems, queryShiWanMultipleDetailResponse.curStage));
            List<QueryShiWanMultipleDetailResponse.RewardItemsDTO> list = queryShiWanMultipleDetailResponse.rewardItems;
            if (list != null) {
                try {
                    int size = list.size();
                    int i = queryShiWanMultipleDetailResponse.curStage;
                    if (size == i) {
                        this.binding.f12353ill.scrollToPosition(i - 1);
                    } else {
                        this.binding.f12353ill.scrollToPosition(i);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public /* synthetic */ EarnPointView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final ItemTaskcenterShiwanTaskEarnPointLayoutBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(@NotNull ItemTaskcenterShiwanTaskEarnPointLayoutBinding itemTaskcenterShiwanTaskEarnPointLayoutBinding) {
        Intrinsics.checkNotNullParameter(itemTaskcenterShiwanTaskEarnPointLayoutBinding, "<set-?>");
        this.binding = itemTaskcenterShiwanTaskEarnPointLayoutBinding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EarnPointView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ItemTaskcenterShiwanTaskEarnPointLayoutBinding itemTaskcenterShiwanTaskEarnPointLayoutBinding = (ItemTaskcenterShiwanTaskEarnPointLayoutBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R$layout.item_taskcenter_shiwan_task_earn_point_layout, this, true);
        this.binding = itemTaskcenterShiwanTaskEarnPointLayoutBinding;
        itemTaskcenterShiwanTaskEarnPointLayoutBinding.getRoot();
    }
}
