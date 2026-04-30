package com.novelah.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.lIiI;
import com.bumptech.glide.IiL;
import com.novelah.net.response.UserCard;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.lIlii;
import com.smartdigimkt.q0.b;
import com.zhy.adapter.recyclerview.CommonAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p039L11.L111;
import p039L11.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"com/novelah/adapter/WordCollectTaskAdapter$convert$commonAdapter$1", "Lcom/zhy/adapter/recyclerview/CommonAdapter;", "Lcom/novelah/net/response/UserCard;", "convert", "", "holder", "Lcom/zhy/adapter/recyclerview/base/ViewHolder;", "userCard", b.b0, "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordCollectTaskAdapter$convert$commonAdapter$1 extends CommonAdapter<UserCard> {
    final /* synthetic */ Context $context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordCollectTaskAdapter$convert$commonAdapter$1(Context context, List<UserCard> list) {
        super(context, R$layout.item_collect_card_small_word_compound, list);
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(Context context, UserCard userCard, View view) {
        try {
            NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
            Intrinsics.checkNotNull(context);
            String novelId = userCard.getNovelId();
            Intrinsics.checkNotNull(novelId);
            companion.open(context, novelId);
        } catch (Exception unused) {
            lIiI.m4140il("小说id有问题");
        }
    }

    @Override // com.zhy.adapter.recyclerview.CommonAdapter
    public void convert(ViewHolder holder, final UserCard userCard, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(userCard, "userCard");
        if (userCard.getCardType() == 0) {
            holder.m9284iILLL1(R$id.rl_collect_card_small_layout, false);
            return;
        }
        if (userCard.getCardType() == 1) {
            holder.m9284iILLL1(R$id.rl_collect_card_small_layout, true);
            holder.Ilil(R$id.tv_word, userCard.getCardName());
            final Context context = this.$context;
            holder.m9283IL(R$id.rl_collect_card_small_layout, new View.OnClickListener() { // from class: com.novelah.adapter.Ll丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordCollectTaskAdapter$convert$commonAdapter$1.convert$lambda$0(context, userCard, view);
                }
            });
            IiL iiL = (IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(((CommonAdapter) this).mContext).m4203ILl(userCard.getItemImage()).m14002ili(new Ll1(), new L111(lIlii.m8547IL(this.$context, r3.getResources().getDimensionPixelOffset(2131165406))))).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default);
            View view = holder.getView(R$id.iv_book_cover);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
            iiL.m4194iLI((ImageView) view);
        }
    }
}
