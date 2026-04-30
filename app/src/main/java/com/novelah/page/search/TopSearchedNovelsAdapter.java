package com.novelah.page.search;

import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.IiL;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¨\u0006\f"}, d2 = {"Lcom/novelah/page/search/TopSearchedNovelsAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/net/response/ShortVideoPlay;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "mutableList", "", "<init>", "(Ljava/util/List;)V", "convert", "", "holder", "bean", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TopSearchedNovelsAdapter extends BaseQuickAdapter<ShortVideoPlay, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopSearchedNovelsAdapter(@NotNull List<ShortVideoPlay> mutableList) {
        super(R$layout.item_top_search, mutableList);
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull final ShortVideoPlay bean) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(bean, "bean");
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(getContext()).m4203ILl(bean.getPhoto()).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI((ImageView) holder.getView(R$id.iv_img));
        holder.setText(R$id.tv_book_name, bean.getPlayletName());
        holder.setText(R$id.tv_author, getContext().getString(R$string.x_episodes, String.valueOf(bean.getPlayletSum())));
        ExposureLayout exposureLayout = (ExposureLayout) holder.getView(R$id.exposureLayout);
        exposureLayout.setTimeLimit(2000);
        exposureLayout.setShowRatio(0.5f);
        exposureLayout.setExposureCallback(new IExposureCallback() { // from class: com.novelah.page.search.TopSearchedNovelsAdapter.convert.1
            @Override // com.novelah.widget.IExposureCallback
            public void show() {
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.search.lI丨lii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TopSearchedNovelsAdapter.convert$lambda$0(bean, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(ShortVideoPlay shortVideoPlay, TopSearchedNovelsAdapter topSearchedNovelsAdapter, View view) {
        if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
            VideoActivity.Companion.open$default(VideoActivity.INSTANCE, topSearchedNovelsAdapter.getContext(), shortVideoPlay.getPlayletId(), false, 4, null);
        }
    }
}
