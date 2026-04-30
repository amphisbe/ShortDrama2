package com.novelah.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.novelah.net.response.DailyTaskReservationScrollInfoItem;
import com.novelah.storyon.R$layout;
import com.youth.banner.adapter.BannerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/novelah/adapter/BannerReserveUserAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "Lcom/novelah/net/response/DailyTaskReservationScrollInfoItem;", "Lcom/novelah/adapter/BannerReserveUserHolder;", "datas", "", "<init>", "(Ljava/util/List;)V", "onCreateHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BannerReserveUserAdapter extends BannerAdapter<DailyTaskReservationScrollInfoItem, BannerReserveUserHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerReserveUserAdapter(@NotNull List<DailyTaskReservationScrollInfoItem> datas) {
        super(datas);
        Intrinsics.checkNotNullParameter(datas, "datas");
    }

    @Override // com.youth.banner.holder.IViewHolder
    @NotNull
    public BannerReserveUserHolder onCreateHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_banner_reserve_user_layout, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new BannerReserveUserHolder(viewInflate);
    }
}
