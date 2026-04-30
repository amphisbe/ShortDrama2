package com.novelah.page.video.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0002H\u0014J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0002R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/video/adapter/ShortAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "", "callBack", "Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;", "<init>", "(Ljava/util/List;Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getCallBack", "()Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;", "setCallBack", "(Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;)V", "server", "Lcom/novelah/net/response/DetailShortSeriesResp;", "selectPosition", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "setResp", "setSelect", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "CallBack", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortAdapter extends BaseQuickAdapter<Integer, BaseViewHolder> {

    @NotNull
    private CallBack callBack;

    @NotNull
    private List<Integer> list;
    private int selectPosition;

    @Nullable
    private DetailShortSeriesResp server;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/novelah/page/video/adapter/ShortAdapter$CallBack;", "", "dis", "", "episodesNo", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CallBack {
        void dis(int episodesNo, int index);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Integer num) {
        convert(baseViewHolder, num.intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortAdapter(@NotNull List<Integer> list, @NotNull CallBack callBack) {
        super(R$layout.item_short, list);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.list = list;
        this.callBack = callBack;
        this.selectPosition = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2$lambda$1(ShortAdapter shortAdapter, int i, Ref.IntRef intRef, View view) {
        shortAdapter.callBack.dis(i, intRef.element);
    }

    public void convert(@NotNull BaseViewHolder holder, final int item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = item - 1;
        View view = holder.getView(R$id.rl);
        View view2 = holder.getView(R$id.iv_playing);
        View view3 = holder.getView(R$id.tv_short_number);
        View view4 = holder.getView(R$id.rl_lock);
        DetailShortSeriesResp detailShortSeriesResp = this.server;
        if (detailShortSeriesResp != null) {
            ((RelativeLayout) view).setBackground(ContextCompat.getDrawable(getContext(), detailShortSeriesResp.getLastReadEpisodesNo() == item ? R$drawable.bg_0ea324 : (detailShortSeriesResp.getList().get(intRef.element).isVip() == 0 || detailShortSeriesResp.getList().get(intRef.element).isUnlock() == 1) ? R$drawable.bg_2e2e2e : R$drawable.bg_2e2e2e_gray));
            ImageView imageView = (ImageView) view2;
            imageView.setVisibility(detailShortSeriesResp.getLastReadEpisodesNo() == item ? 0 : 8);
            ((TextView) view3).setVisibility(detailShortSeriesResp.getLastReadEpisodesNo() == item ? 8 : 0);
            com.bumptech.glide.ILil.I11li1(getContext()).m4204IL().lIlIl(Integer.valueOf(R$drawable.short_playing)).m4194iLI(imageView);
            ((RelativeLayout) view4).setVisibility(8);
        }
        ((TextView) view3).setText(String.valueOf(item));
        ((RelativeLayout) view).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.adapter.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ShortAdapter.convert$lambda$2$lambda$1(this.f9991ill, item, intRef, view5);
            }
        });
    }

    @NotNull
    public final CallBack getCallBack() {
        return this.callBack;
    }

    @NotNull
    public final List<Integer> getList() {
        return this.list;
    }

    public final void setCallBack(@NotNull CallBack callBack) {
        Intrinsics.checkNotNullParameter(callBack, "<set-?>");
        this.callBack = callBack;
    }

    public final void setList(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setResp(@NotNull DetailShortSeriesResp server) {
        Intrinsics.checkNotNullParameter(server, "server");
        this.server = server;
    }

    public final void setSelect(int index) {
        this.selectPosition = index;
    }
}
