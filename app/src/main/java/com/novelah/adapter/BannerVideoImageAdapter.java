package com.novelah.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.novelah.net.response.Banner;
import com.novelah.storyon.R$layout;
import com.youth.banner.adapter.BannerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/novelah/adapter/BannerVideoImageAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "Lcom/novelah/net/response/Banner;", "Lcom/novelah/adapter/BannerVideoImageHolder;", "datas", "", "<init>", "(Ljava/util/List;)V", "onCreateHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BannerVideoImageAdapter extends BannerAdapter<Banner, BannerVideoImageHolder> {
    @Override // com.youth.banner.holder.IViewHolder
    @NotNull
    public BannerVideoImageHolder onCreateHolder(@Nullable ViewGroup parent, int viewType) {
        Intrinsics.checkNotNull(parent);
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_banner_video_image_list, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new BannerVideoImageHolder(viewInflate);
    }

    public BannerVideoImageAdapter(@Nullable List<Banner> list) {
        super(list);
    }
}
