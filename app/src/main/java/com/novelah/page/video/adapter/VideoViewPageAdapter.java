package com.novelah.page.video.adapter;

import androidx.annotation.OptIn;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.media3.common.util.UnstableApi;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.PlayletInfo;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.page.video.orientation.ScreenOrientationManager;
import com.novelah.storyon.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0002H\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/novelah/page/video/adapter/VideoViewPageAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/net/response/PlayletInfo;", "Lcom/novelah/page/video/adapter/RecyclerItemNormalHolder;", "list", "", "owner", "Landroidx/lifecycle/ViewModelStoreOwner;", "screenOrientationManager", "Lcom/novelah/page/video/orientation/ScreenOrientationManager;", "<init>", "(Ljava/util/List;Landroidx/lifecycle/ViewModelStoreOwner;Lcom/novelah/page/video/orientation/ScreenOrientationManager;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getOwner", "()Landroidx/lifecycle/ViewModelStoreOwner;", "setOwner", "(Landroidx/lifecycle/ViewModelStoreOwner;)V", "detailShortSeriesResp", "Lcom/novelah/net/response/DetailShortSeriesResp;", "getDetailShortSeriesResp", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "setDetailShortSeriesResp", "(Lcom/novelah/net/response/DetailShortSeriesResp;)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoViewPageAdapter extends BaseQuickAdapter<PlayletInfo, RecyclerItemNormalHolder> {

    @Nullable
    private DetailShortSeriesResp detailShortSeriesResp;

    @NotNull
    private List<PlayletInfo> list;

    @NotNull
    private ViewModelStoreOwner owner;

    @NotNull
    private final ScreenOrientationManager screenOrientationManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoViewPageAdapter(@NotNull List<PlayletInfo> list, @NotNull ViewModelStoreOwner owner, @NotNull ScreenOrientationManager screenOrientationManager) {
        super(R$layout.layout_viewpager2_item, list);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(screenOrientationManager, "screenOrientationManager");
        this.list = list;
        this.owner = owner;
        this.screenOrientationManager = screenOrientationManager;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @OptIn(markerClass = {UnstableApi.class})
    public void convert(@NotNull RecyclerItemNormalHolder holder, @NotNull PlayletInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.onBind(holder.getBindingAdapterPosition(), item, this.detailShortSeriesResp, this.screenOrientationManager);
    }

    @Nullable
    public final DetailShortSeriesResp getDetailShortSeriesResp() {
        return this.detailShortSeriesResp;
    }

    @NotNull
    public final List<PlayletInfo> getList() {
        return this.list;
    }

    @NotNull
    public final ViewModelStoreOwner getOwner() {
        return this.owner;
    }

    public final void setDetailShortSeriesResp(@Nullable DetailShortSeriesResp detailShortSeriesResp) {
        this.detailShortSeriesResp = detailShortSeriesResp;
    }

    public final void setList(@NotNull List<PlayletInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setOwner(@NotNull ViewModelStoreOwner viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "<set-?>");
        this.owner = viewModelStoreOwner;
    }
}
