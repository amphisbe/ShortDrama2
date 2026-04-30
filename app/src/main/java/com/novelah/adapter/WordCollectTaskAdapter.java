package com.novelah.adapter;

import LlIILI.IL1Iii;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.IiL;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.CardOverTurnRequest;
import com.novelah.net.response.UserCard;
import com.novelah.net.response.WordCard;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.storyon.R$anim;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.lIlii;
import com.novelah.widget.dialog.SendCardDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p039L11.L111;
import p039L11.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J\u0018\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/novelah/adapter/WordCollectTaskAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/novelah/net/response/WordCard;", "Lcom/novelah/adapter/WordCollectTaskAdapter$CardViewHolder;", "mContext", "Landroid/app/Activity;", "homePageRecommendList", "", "<init>", "(Landroid/app/Activity;Ljava/util/List;)V", "scale", "", "selectPos", "", "getSelectPos", "()I", "setSelectPos", "(I)V", "convert", "", "baseViewHolder", "card", "sendOneCard", "openCard", AdminPermission.CONTEXT, "Landroid/content/Context;", "CardViewHolder", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordCollectTaskAdapter extends BaseMultiItemQuickAdapter<WordCard, CardViewHolder> {

    @NotNull
    private final Activity mContext;
    private final float scale;
    private int selectPos;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\nR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/novelah/adapter/WordCollectTaskAdapter$CardViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "overlay", "setOverlayColor", "", "color", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CardViewHolder extends BaseViewHolder {

        @Nullable
        private final View overlay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.overlay = itemView.findViewById(R$id.overlay);
        }

        public final void setOverlayColor(@ColorInt int color) {
            View view = this.overlay;
            if (view == null) {
                return;
            }
            view.setBackgroundColor(color);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordCollectTaskAdapter(@NotNull Activity mContext, @Nullable List<WordCard> list) {
        super(list);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.scale = mContext.getResources().getDisplayMetrics().density * 16000;
        addItemType(0, R$layout.item_collect_card_layout);
        addItemType(1, R$layout.item_collect_card_composed);
        addItemType(2, R$layout.item_collect_card_opne_single);
        addItemType(-1, R$layout.item_card_wait_open_empty);
        addItemType(-2, R$layout.item_card_compound_empty);
        addItemType(-3, R$layout.item_card_wait_open_empty);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$0(WordCard wordCard, Context context, View view) {
        if (wordCard.mIsShowBack && wordCard.itemType == 1) {
            NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
            Intrinsics.checkNotNull(context);
            companion.open(context, String.valueOf(wordCard.itemId));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(WordCard wordCard, WordCollectTaskAdapter wordCollectTaskAdapter, View view) {
        if (wordCard.mIsShowBack) {
            wordCollectTaskAdapter.sendOneCard(wordCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2(WordCard wordCard, WordCollectTaskAdapter wordCollectTaskAdapter, CardViewHolder cardViewHolder, AnimatorSet animatorSet, RelativeLayout relativeLayout, AnimatorSet animatorSet2, RelativeLayout relativeLayout2, Context context, View view) {
        if (wordCard.mIsShowBack || wordCollectTaskAdapter.selectPos != cardViewHolder.getAdapterPosition()) {
            return;
        }
        animatorSet.setTarget(relativeLayout);
        animatorSet2.setTarget(relativeLayout2);
        animatorSet.start();
        animatorSet2.start();
        wordCard.mIsShowBack = true;
        Intrinsics.checkNotNull(context);
        wordCollectTaskAdapter.openCard(context, wordCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3(WordCard wordCard, AnimatorSet animatorSet, RelativeLayout relativeLayout, AnimatorSet animatorSet2, RelativeLayout relativeLayout2, View view) {
        if (wordCard.mIsShowBack) {
            return;
        }
        animatorSet.setTarget(relativeLayout);
        animatorSet2.setTarget(relativeLayout2);
        animatorSet.start();
        animatorSet2.start();
        wordCard.mIsShowBack = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4(WordCard wordCard, Context context, View view) {
        if (wordCard.itemType == 1) {
            NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
            Intrinsics.checkNotNull(context);
            companion.open(context, String.valueOf(wordCard.itemId));
        }
    }

    private final void openCard(Context context, final WordCard card) {
        String taskId = card.taskId;
        Intrinsics.checkNotNullExpressionValue(taskId, "taskId");
        JavaToKotlinNet.INSTANCE.cardOverTurn(new CardOverTurnRequest(taskId, CardOverTurnRequest.SINGLE, card.taskCardId), new J2KCallBack() { // from class: com.novelah.adapter.WordCollectTaskAdapter.openCard.1
            @Override // com.novelah.net.J2KCallBack
            public void backT(Object any) {
                if (any != null) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.OPEN_ONE_CARD).I1I(card);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendOneCard(WordCard card) {
        new IL1Iii.C0067IL1Iii(this.mContext).ILL(true).ILil(new SendCardDialog(this.mContext, card)).show();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull final CardViewHolder baseViewHolder, @NotNull final WordCard card) {
        String str;
        FrameLayout frameLayout;
        RelativeLayout relativeLayout;
        String strReplace;
        int i;
        Intrinsics.checkNotNullParameter(baseViewHolder, "baseViewHolder");
        Intrinsics.checkNotNullParameter(card, "card");
        final Context context = baseViewHolder.itemView.getContext();
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/constanb.ttf");
        int i2 = card.cardType;
        if (i2 == -3) {
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_card_name);
            textView.setTypeface(typefaceCreateFromAsset);
            textView.setVisibility(0);
            textView.setText(card.cardName);
            return;
        }
        if (i2 == -2) {
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_card_name);
            textView2.setTypeface(typefaceCreateFromAsset);
            textView2.setText(card.cardName);
            return;
        }
        if (i2 == -1) {
            TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_card_name);
            textView3.setVisibility(8);
            return;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                TextView textView4 = (TextView) baseViewHolder.getView(R$id.tv_compose_words);
                TextView textView5 = (TextView) baseViewHolder.getView(R$id.tv_card_id);
                RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.rv_words);
                ArrayList arrayList = new ArrayList();
                textView4.setTypeface(Typeface.createFromAsset(this.mContext.getAssets(), "fonts/tahomabd.ttf"));
                if (TextUtils.isEmpty(card.cardName)) {
                    textView4.setText("");
                } else {
                    try {
                        String cardName = card.cardName;
                        Intrinsics.checkNotNullExpressionValue(cardName, "cardName");
                        strReplace = new Regex("#").replace(cardName, " ");
                    } catch (Exception unused) {
                        strReplace = card.cardName;
                    }
                    textView4.setText(strReplace);
                }
                textView5.setText(card.cardCode);
                for (List<UserCard> list : card.userCardList) {
                    if (list.size() > 5) {
                        int size = list.size() % 5;
                        for (int i3 = 0; i3 < 5 - size; i3++) {
                            list.add(new UserCard(null, null, 0, null, null, 31, null));
                        }
                    } else if (list.size() < 5) {
                        int size2 = list.size();
                        for (int i4 = 0; i4 < 5 - size2; i4++) {
                            list.add(new UserCard(null, null, 0, null, null, 31, null));
                        }
                    }
                }
                Iterator<List<UserCard>> it = card.userCardList.iterator();
                while (it.hasNext()) {
                    for (UserCard userCard : it.next()) {
                        Intrinsics.checkNotNull(userCard);
                        arrayList.add(userCard);
                        if (arrayList.size() >= 25) {
                            break;
                        }
                    }
                }
                WordCollectTaskAdapter$convert$commonAdapter$1 wordCollectTaskAdapter$convert$commonAdapter$1 = new WordCollectTaskAdapter$convert$commonAdapter$1(context, arrayList);
                recyclerView.setLayoutManager(new GridLayoutManager(context, 5));
                recyclerView.setAdapter(wordCollectTaskAdapter$convert$commonAdapter$1);
                return;
            }
            if (i2 != 2) {
                return;
            }
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_card_book_img);
            if (TextUtils.isEmpty(card.itemImage)) {
                i = 1;
                imageView.setImageDrawable(null);
            } else {
                i = 1;
                Intrinsics.checkNotNull(((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(card.itemImage).m14002ili(new Ll1(), new L111(lIlii.m8547IL(context, context.getResources().getDimensionPixelOffset(2131165518))))).m4194iLI(imageView));
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordCollectTaskAdapter.convert$lambda$4(card, context, view);
                }
            });
            TextView textView6 = (TextView) baseViewHolder.getView(R$id.tv_open_card_name);
            textView6.setTypeface(typefaceCreateFromAsset);
            textView6.setText(TextUtils.isEmpty(card.cardName) ? "" : card.cardName);
            TextView textView7 = (TextView) baseViewHolder.getView(R$id.tv_gift_name);
            if (TextUtils.isEmpty(card.cardMode)) {
                textView7.setText("");
            } else if (!Intrinsics.areEqual(card.cardMode, "gift")) {
                textView7.setText(context.getString(R$string.someone_present, context.getString(2131951743)) + card.giftTime);
            } else if (TextUtils.isEmpty(card.giftUserName)) {
                textView7.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
            } else if (card.giftUserName.length() > 10) {
                String giftUserName = card.giftUserName;
                Intrinsics.checkNotNullExpressionValue(giftUserName, "giftUserName");
                String strSubstring = giftUserName.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Object[] objArr = new Object[i];
                objArr[0] = strSubstring + "...";
                textView7.setText(context.getString(R$string.someone_present, objArr) + card.giftTime);
            } else {
                textView7.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
            }
            ((TextView) baseViewHolder.getView(R$id.tv_card_num)).setText(TextUtils.isEmpty(card.cardCode) ? "" : card.cardCode);
            ((RelativeLayout) baseViewHolder.getView(R$id.rl_present)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f8448ill.sendOneCard(card);
                }
            });
            return;
        }
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R$id.fl_card);
        final RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R$id.rl_collect_card_no_open);
        RelativeLayout relativeLayout3 = (RelativeLayout) baseViewHolder.getView(R$id.rl_collect_card_open);
        TextView textView8 = (TextView) baseViewHolder.getView(R$id.tv_original_info);
        if (TextUtils.isEmpty(card.cardMode)) {
            str = "null cannot be cast to non-null type android.animation.AnimatorSet";
            frameLayout = frameLayout2;
            textView8.setText("");
        } else if (!Intrinsics.areEqual(card.cardMode, "gift")) {
            str = "null cannot be cast to non-null type android.animation.AnimatorSet";
            frameLayout = frameLayout2;
            textView8.setText(context.getString(R$string.someone_present, context.getString(2131951743)) + card.giftTime);
        } else if (TextUtils.isEmpty(card.giftUserName)) {
            str = "null cannot be cast to non-null type android.animation.AnimatorSet";
            frameLayout = frameLayout2;
            textView8.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
        } else {
            frameLayout = frameLayout2;
            if (card.giftUserName.length() > 10) {
                String giftUserName2 = card.giftUserName;
                Intrinsics.checkNotNullExpressionValue(giftUserName2, "giftUserName");
                str = "null cannot be cast to non-null type android.animation.AnimatorSet";
                String strSubstring2 = giftUserName2.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                textView8.setText(context.getString(R$string.someone_present, strSubstring2 + "...") + card.giftTime);
            } else {
                str = "null cannot be cast to non-null type android.animation.AnimatorSet";
                textView8.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
            }
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_card_book_img);
        if (TextUtils.isEmpty(card.itemImage)) {
            relativeLayout = relativeLayout3;
            imageView2.setImageDrawable(null);
        } else {
            relativeLayout = relativeLayout3;
            Intrinsics.checkNotNull(((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(card.itemImage).m14002ili(new Ll1(), new L111(lIlii.m8547IL(context, context.getResources().getDimensionPixelOffset(2131165518))))).m4194iLI(imageView2));
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordCollectTaskAdapter.convert$lambda$0(card, context, view);
            }
        });
        TextView textView9 = (TextView) baseViewHolder.getView(R$id.tv_open_card_name);
        textView9.setTypeface(typefaceCreateFromAsset);
        textView9.setText(TextUtils.isEmpty(card.cardName) ? "" : card.cardName);
        TextView textView10 = (TextView) baseViewHolder.getView(R$id.tv_gift_name);
        if (TextUtils.isEmpty(card.cardMode)) {
            textView10.setText("");
        } else if (!Intrinsics.areEqual(card.cardMode, "gift")) {
            textView10.setText(context.getString(R$string.someone_present, context.getString(2131951743)) + card.giftTime);
        } else if (TextUtils.isEmpty(card.giftUserName)) {
            textView10.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
        } else if (card.giftUserName.length() > 10) {
            String giftUserName3 = card.giftUserName;
            Intrinsics.checkNotNullExpressionValue(giftUserName3, "giftUserName");
            String strSubstring3 = giftUserName3.substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            textView10.setText(context.getString(R$string.someone_present, strSubstring3 + "...") + card.giftTime);
        } else {
            textView10.setText(context.getString(R$string.someone_present, card.giftUserName) + card.giftTime);
        }
        ((TextView) baseViewHolder.getView(R$id.tv_card_num)).setText(TextUtils.isEmpty(card.cardCode) ? "" : card.cardCode);
        ((RelativeLayout) baseViewHolder.getView(R$id.rl_present)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.iI丨LLL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordCollectTaskAdapter.convert$lambda$1(card, this, view);
            }
        });
        relativeLayout2.setRotationY(0.0f);
        relativeLayout2.setAlpha(1.0f);
        final RelativeLayout relativeLayout4 = relativeLayout;
        relativeLayout4.setAlpha(1.0f);
        if (card.mIsShowBack) {
            relativeLayout2.setVisibility(8);
            relativeLayout4.setVisibility(0);
        } else {
            relativeLayout2.setVisibility(0);
            relativeLayout4.setVisibility(8);
        }
        relativeLayout2.setCameraDistance(this.scale);
        relativeLayout4.setCameraDistance(this.scale);
        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, R$anim.anim_right_out);
        String str2 = str;
        Intrinsics.checkNotNull(animatorLoadAnimator, str2);
        final AnimatorSet animatorSet = (AnimatorSet) animatorLoadAnimator;
        Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(context, R$anim.anim_left_in);
        Intrinsics.checkNotNull(animatorLoadAnimator2, str2);
        final AnimatorSet animatorSet2 = (AnimatorSet) animatorLoadAnimator2;
        final FrameLayout frameLayout3 = frameLayout;
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.novelah.adapter.WordCollectTaskAdapter.convert.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                p2691lIii.IL1Iii.IL1Iii("CardAnimationRunning").I1I(null);
                relativeLayout4.setVisibility(0);
                super.onAnimationStart(animation);
                frameLayout3.setClickable(false);
            }
        });
        animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.novelah.adapter.WordCollectTaskAdapter.convert.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                relativeLayout2.setVisibility(8);
                super.onAnimationEnd(animation);
                p2691lIii.IL1Iii.IL1Iii("CardAnimationFinish").I1I(null);
                frameLayout3.setClickable(true);
            }
        });
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.I丨iL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordCollectTaskAdapter.convert$lambda$2(card, this, baseViewHolder, animatorSet, relativeLayout2, animatorSet2, relativeLayout4, context, view);
            }
        });
        ((Button) baseViewHolder.getView(R$id.bt_open_all)).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.adapter.L丨1丨1丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordCollectTaskAdapter.convert$lambda$3(card, animatorSet, relativeLayout2, animatorSet2, relativeLayout4, view);
            }
        });
    }

    public final int getSelectPos() {
        return this.selectPos;
    }

    public final void setSelectPos(int i) {
        this.selectPos = i;
    }
}
