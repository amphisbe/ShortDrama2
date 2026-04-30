package com.novelah.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.IiL;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.net.response.CountAllTaskCardResp;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.lIlii;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039L11.L111;
import p039L11.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\n\u0010\u0012\u001a\u00060\u0002R\u00020\u0003H\u0014R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/novelah/adapter/WordPackageTaskAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/novelah/net/response/CountAllTaskCardResp$CardPackage;", "Lcom/novelah/net/response/CountAllTaskCardResp;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "homePageRecommendList", "", "<init>", "(Ljava/util/List;)V", "selectPos", "", "getSelectPos", "()I", "setSelectPos", "(I)V", "convert", "", "baseViewHolder", "card", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordPackageTaskAdapter extends BaseMultiItemQuickAdapter<CountAllTaskCardResp.CardPackage, BaseViewHolder> {
    private int selectPos;

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder baseViewHolder, @NotNull CountAllTaskCardResp.CardPackage card) {
        Intrinsics.checkNotNullParameter(baseViewHolder, "baseViewHolder");
        Intrinsics.checkNotNullParameter(card, "card");
        Context context = baseViewHolder.itemView.getContext();
        if (card.getItemType() != 0) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.rl_my_card);
        RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R$id.rl_mask);
        RelativeLayout relativeLayout3 = (RelativeLayout) baseViewHolder.getView(R$id.rl_mask_abc);
        relativeLayout2.setVisibility(8);
        relativeLayout3.setVisibility(8);
        if (this.selectPos == baseViewHolder.getBindingAdapterPosition()) {
            relativeLayout.setBackground(ContextCompat.getDrawable(context, R$drawable.bg_card_select));
        } else {
            relativeLayout.setBackground(null);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_card_type);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_click_open);
        textView2.setText("");
        TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_abc_pack);
        textView3.setText("");
        TextView textView4 = (TextView) baseViewHolder.getView(R$id.tv_package_count);
        int i = card.count;
        if (i > 0) {
            if (i > 99) {
                textView4.setText("+99");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                textView4.setText(sb.toString());
            }
            textView4.setVisibility(0);
        } else {
            textView4.setText("");
            textView4.setVisibility(8);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_package_img);
        RelativeLayout relativeLayout4 = (RelativeLayout) baseViewHolder.getView(R$id.rl_my_card_book_img);
        relativeLayout4.setBackground(null);
        int i2 = card.cardType;
        if (i2 == 0) {
            textView.setText(R$string.to_be_opened);
            textView.setTextColor(ContextCompat.getColor(context, R$color.colorFECDFF));
            textView2.setText(R$string.click_to_open);
            imageView.setImageResource(R$drawable.bg_no_open_package);
            return;
        }
        if (i2 == 1) {
            textView.setTextColor(ContextCompat.getColor(context, R$color.colorFFBC6C));
            textView.setText(R$string.compound_card);
            imageView.setImageResource(R$drawable.bg_compound_package);
            return;
        }
        if (i2 != 2) {
            return;
        }
        textView.setText(card.cardName);
        textView3.setText(card.cardName);
        if (TextUtils.isEmpty(card.itemImage)) {
            imageView.setImageResource(R$drawable.bg_abc_package);
            textView.setTextColor(ContextCompat.getColor(context, R$color.color614D6F));
            relativeLayout2.setVisibility(8);
            relativeLayout3.setVisibility(0);
            return;
        }
        relativeLayout4.setBackground(ContextCompat.getDrawable(context, R$drawable.bg_card_img_select));
        ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(card.itemImage).m139951(R$drawable.bg_abc_package)).m14002ili(new Ll1(), new L111(lIlii.m8547IL(context, context.getResources().getDimensionPixelOffset(2131165518))))).m4194iLI(imageView);
        textView.setTextColor(ContextCompat.getColor(context, R$color.colorFED7FF));
        relativeLayout2.setVisibility(0);
        relativeLayout3.setVisibility(8);
    }

    public final int getSelectPos() {
        return this.selectPos;
    }

    public final void setSelectPos(int i) {
        this.selectPos = i;
    }

    public WordPackageTaskAdapter(@Nullable List<CountAllTaskCardResp.CardPackage> list) {
        super(list);
        addItemType(0, R$layout.item_card_type_layout);
    }
}
