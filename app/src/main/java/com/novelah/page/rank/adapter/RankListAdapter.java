package com.novelah.page.rank.adapter;

import android.graphics.Color;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.NovelRankingMemberRespChild;
import com.novelah.page.rank.adapter.RankListAdapter;
import com.novelah.page.video.LandscapeVideoActivity;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p2691lIii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/novelah/page/rank/adapter/RankListAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/novelah/net/response/NovelRankingMemberRespChild;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "getIndex", "()I", "setIndex", "(I)V", "convert", "", "holder", LandscapeVideoActivity.EXTRA_ITEM, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRankListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RankListAdapter.kt\ncom/novelah/page/rank/adapter/RankListAdapter\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,34:1\n10#2,2:35\n*S KotlinDebug\n*F\n+ 1 RankListAdapter.kt\ncom/novelah/page/rank/adapter/RankListAdapter\n*L\n19#1:35,2\n*E\n"})
public final class RankListAdapter extends BaseQuickAdapter<NovelRankingMemberRespChild, BaseViewHolder> {
    private int index;

    @NotNull
    private List<NovelRankingMemberRespChild> list;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RankListAdapter(@NotNull List<NovelRankingMemberRespChild> list) {
        super(R$layout.item_rank, list);
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(NovelRankingMemberRespChild novelRankingMemberRespChild, RankListAdapter rankListAdapter, BaseViewHolder baseViewHolder, View view) {
        Bus bus = Bus.INSTANCE;
        IL1Iii.ILil(BusKeyKt.SELECT_RANK_NAME, String.class).I1I(novelRankingMemberRespChild.getCode());
        rankListAdapter.index = baseViewHolder.getBindingAdapterPosition();
        rankListAdapter.notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final BaseViewHolder holder, @NotNull final NovelRankingMemberRespChild item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: l丨Il丨iI.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankListAdapter.convert$lambda$0(item, this, holder, view);
            }
        });
        if (this.index == holder.getBindingAdapterPosition()) {
            holder.setTextColor(R$id.tv_rank, Color.parseColor("#00c47d"));
            holder.setBackgroundColor(R$id.tv_rank, Color.parseColor("#FFFFFF"));
        } else {
            holder.setTextColor(R$id.tv_rank, Color.parseColor("#333333"));
            holder.setBackgroundColor(R$id.tv_rank, Color.parseColor("#F8F8F8"));
        }
        holder.setText(R$id.tv_rank, item.getShortName());
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final List<NovelRankingMemberRespChild> getList() {
        return this.list;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setList(@NotNull List<NovelRankingMemberRespChild> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }
}
