package com.novelah.page.video.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.adapter.ShortAdapter;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B+\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/novelah/page/video/adapter/ShortSortAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "bean", "Lcom/novelah/net/response/DetailShortSeriesResp;", "callBack", "Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;", "<init>", "(Ljava/util/List;Lcom/novelah/net/response/DetailShortSeriesResp;Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getBean", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "setBean", "(Lcom/novelah/net/response/DetailShortSeriesResp;)V", "getCallBack", "()Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;", "setCallBack", "(Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortSortAdapter extends BaseQuickAdapter<List<Integer>, BaseViewHolder> {

    @NotNull
    private DetailShortSeriesResp bean;

    @NotNull
    private ShortAdapter.CallBack callBack;

    @NotNull
    private List<List<Integer>> list;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortSortAdapter(@NotNull List<List<Integer>> list, @NotNull DetailShortSeriesResp bean, @NotNull ShortAdapter.CallBack callBack) {
        super(R$layout.item_page_video_layout, list);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.list = list;
        this.bean = bean;
        this.callBack = callBack;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder holder, @NotNull List<Integer> item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView recyclerView = (RecyclerView) holder.getView(R$id.recycler_video);
        ShortAdapter shortAdapter = new ShortAdapter(item, this.callBack);
        shortAdapter.setResp(this.bean);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 5));
        shortAdapter.setSelect(this.bean.getLastReadEpisodesNo());
        recyclerView.setAdapter(shortAdapter);
    }

    @NotNull
    public final DetailShortSeriesResp getBean() {
        return this.bean;
    }

    @NotNull
    public final ShortAdapter.CallBack getCallBack() {
        return this.callBack;
    }

    @NotNull
    public final List<List<Integer>> getList() {
        return this.list;
    }

    public final void setBean(@NotNull DetailShortSeriesResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "<set-?>");
        this.bean = detailShortSeriesResp;
    }

    public final void setCallBack(@NotNull ShortAdapter.CallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "<set-?>");
        this.callBack = callBack;
    }

    public final void setList(@NotNull List<List<Integer>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }
}
