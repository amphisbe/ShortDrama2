package com.novelah.page.read;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.key.PurchaseConstant;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.RewardConfigurationReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.view.AdVideoView;
import com.novelah.page.read.view.AnswerView;
import com.novelah.page.read.view.BalanceAdequateView;
import com.novelah.page.read.view.BookOverRecommend;
import com.novelah.page.read.view.CommentView;
import com.novelah.page.read.view.VerticalBookView;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.NativeAdView;
import com.novelah.widget.RewardAdFreeView;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.CommentBookDialog;
import com.novelah.widget.dialog.iIl1il;
import com.novelah.widget.dialog.reward.GiveRewardDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.mrec.MrecAdByOneUtil;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.utils.ScreenUtils;
import com.ruite.ad.views.LoadingDailog;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.o1.b;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002/.B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/novelah/page/read/VerticalBookPageAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Lcom/novelah/page/read/丨li1Ii1i;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "txtPageList", "Lcom/novelah/net/response/NovelBean;", "mBook", "Lcom/novelah/page/read/丨IL1i丨LI;", "touchListener", "<init>", "(Ljava/util/List;Lcom/novelah/net/response/NovelBean;Lcom/novelah/page/read/丨IL1i丨LI;)V", "Landroid/view/View;", "view", "", "visibility", "", "setVisibility", "(Landroid/view/View;I)V", "baseViewHolder", "txtPage", "convert", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/novelah/page/read/丨li1Ii1i;)V", "Ljava/util/List;", "getTxtPageList", "()Ljava/util/List;", "setTxtPageList", "(Ljava/util/List;)V", "Lcom/novelah/net/response/NovelBean;", "getMBook", "()Lcom/novelah/net/response/NovelBean;", "setMBook", "(Lcom/novelah/net/response/NovelBean;)V", "Lcom/novelah/page/read/丨IL1i丨LI;", "getTouchListener", "()Lcom/novelah/page/read/丨IL1i丨LI;", "setTouchListener", "(Lcom/novelah/page/read/丨IL1i丨LI;)V", "Ljava/util/Random;", "random", "Ljava/util/Random;", "rewardRatio", "I", "", "isFreeAdTime", "()Z", "Companion", "BookOverRecommendListener", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VerticalBookPageAdapter extends BaseMultiItemQuickAdapter<li1Ii1i, BaseViewHolder> {

    @NotNull
    private static final String TAG;

    @Nullable
    private NovelBean mBook;

    @NotNull
    private final Random random;
    private final int rewardRatio;

    @Nullable
    private IL1iLI touchListener;

    @NotNull
    private List<li1Ii1i> txtPageList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/novelah/page/read/VerticalBookPageAdapter$BookOverRecommendListener;", "", "noData", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface BookOverRecommendListener {
        void noData();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    static {
        String simpleName = VerticalBookPageAdapter.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalBookPageAdapter(@NotNull List<li1Ii1i> txtPageList, @Nullable NovelBean novelBean, @Nullable IL1iLI iL1iLI) {
        super(txtPageList);
        Intrinsics.checkNotNullParameter(txtPageList, "txtPageList");
        this.txtPageList = txtPageList;
        this.mBook = novelBean;
        this.touchListener = iL1iLI;
        this.random = new Random();
        this.rewardRatio = MMKVUtils.INSTANCE.getInt(MainConstant.APP_CONFIG_REWARD_RATIO, 100);
        addItemType(0, R$layout.view_vertical_book);
        addItemType(1, R$layout.view_loading);
        addItemType(2, R$layout.view_ad_vertical);
        addItemType(3, R$layout.view_answer_vertical);
        addItemType(4, R$layout.view_comment_vertical);
        addItemType(5, R$layout.view_book_over);
        addItemType(6, R$layout.view_ad_video_vertical);
        addItemType(7, R$layout.view_ad_vertical_mrec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1(VerticalBookPageAdapter verticalBookPageAdapter, final View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (AbstractC3169il.I1I(v.getId())) {
            return;
        }
        AdRewardLoadingDialog.INSTANCE.showDialong(verticalBookPageAdapter.getContext(), GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE, ReadSettingUtil.INSTANCE.isDay(), new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.read.lIlIl
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                VerticalBookPageAdapter.convert$lambda$1$lambda$0(v, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$1$lambda$0(View view, boolean z) {
        if (z) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.CHAPTER_BOTTOM_AD_FREE_SUCC).I1I(Boolean.TRUE);
            view.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$2(final ChapterBean chapterBean, li1Ii1i li1ii1i, final VerticalBookPageAdapter verticalBookPageAdapter, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (AbstractC3169il.I1I(v.getId()) || chapterBean == null) {
            return;
        }
        ReadActivity.INSTANCE.setClickBuyPointChapter(li1ii1i.f9640L11);
        if (LoginUtil.INSTANCE.isLogin(verticalBookPageAdapter.getContext())) {
            LoadingDailog.show(verticalBookPageAdapter.getContext(), 2131952574);
            JavaToKotlinNet.INSTANCE.rewardConfiguration(new RewardConfigurationReq(), new J2KCallBackWithT<PointsConfiguration>() { // from class: com.novelah.page.read.VerticalBookPageAdapter$convert$2$1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(PointsConfiguration any) {
                    LoadingDailog.dismiss();
                    if (any == null) {
                        return;
                    }
                    try {
                        LoadingDailog.dismiss();
                        if (this.this$0.getContext() instanceof Activity) {
                            Context context = this.this$0.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            Activity activity = (Activity) context;
                            if (activity.isFinishing()) {
                                return;
                            }
                            if (activity.isDestroyed()) {
                                return;
                            }
                        }
                        HomeActivity.Companion companion = HomeActivity.INSTANCE;
                        long novelId = chapterBean.getNovelId();
                        StringBuilder sb = new StringBuilder();
                        sb.append(novelId);
                        companion.setNovelId(sb.toString());
                        long novelChapterId = chapterBean.getNovelChapterId();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(novelChapterId);
                        companion.setNovelChapterId(sb2.toString());
                        companion.setSource(PurchaseConstant.NOVEL_READING_TIP);
                        IL1Iii.C0067IL1Iii c0067IL1IiiM2545lLi1LL = new IL1Iii.C0067IL1Iii(this.this$0.getContext()).m2545lLi1LL(false);
                        Context context2 = this.this$0.getContext();
                        long novelId2 = chapterBean.getNovelId();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(novelId2);
                        String string = sb3.toString();
                        final ChapterBean chapterBean2 = chapterBean;
                        final VerticalBookPageAdapter verticalBookPageAdapter2 = this.this$0;
                        c0067IL1IiiM2545lLi1LL.ILil(new GiveRewardDialog(context2, string, any, new GiveRewardDialog.IL() { // from class: com.novelah.page.read.VerticalBookPageAdapter$convert$2$1$backT$1
                            @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
                            public void submit() {
                                if (chapterBean2.popUps == 0) {
                                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
                                    return;
                                }
                                if (LoginUtil.INSTANCE.isLogin(verticalBookPageAdapter2.getContext()) && (verticalBookPageAdapter2.getContext() instanceof Activity)) {
                                    Context context3 = verticalBookPageAdapter2.getContext();
                                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                                    Activity activity2 = (Activity) context3;
                                    long novelId3 = chapterBean2.getNovelId();
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(novelId3);
                                    CommentBookDialog commentBookDialog = new CommentBookDialog(activity2, 5, "", sb4.toString(), 0, new iIl1il() { // from class: com.novelah.page.read.VerticalBookPageAdapter$convert$2$1$backT$1$submit$dialog$1
                                        @Override // com.novelah.widget.dialog.iIl1il
                                        public void add(int star) {
                                        }

                                        @Override // com.novelah.widget.dialog.iIl1il
                                        public void justClose() {
                                            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
                                        }
                                    });
                                    new IL1Iii.C0067IL1Iii(verticalBookPageAdapter2.getContext()).iIi1(commentBookDialog).ILil(commentBookDialog).show();
                                }
                            }
                        }, "read")).show();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$3(li1Ii1i li1ii1i, VerticalBookPageAdapter verticalBookPageAdapter, View view) {
        ReadActivity.Companion companion = ReadActivity.INSTANCE;
        companion.setClickBuyPointChapter(li1ii1i.f9640L11);
        companion.setClickPage(li1ii1i.f9636I1L11L);
        if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(verticalBookPageAdapter.getContext())) {
            SubscribeActivity.INSTANCE.open(verticalBookPageAdapter.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$4(li1Ii1i li1ii1i, VerticalBookPageAdapter verticalBookPageAdapter, View view) {
        ReadActivity.Companion companion = ReadActivity.INSTANCE;
        companion.setClickBuyPointChapter(li1ii1i.f9640L11);
        companion.setClickPage(li1ii1i.f9636I1L11L);
        if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(verticalBookPageAdapter.getContext())) {
            SubscribeActivity.INSTANCE.open(verticalBookPageAdapter.getContext());
        }
    }

    private final void setVisibility(View view, int visibility) {
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(@NotNull BaseViewHolder baseViewHolder, @NotNull final li1Ii1i txtPage) {
        ChapterBean chapterBeanIIlLiL;
        NovelBean novelBean;
        ChapterBean chapterBeanIIlLiL2;
        NovelBean novelBean2;
        View showNativeAds;
        Intrinsics.checkNotNullParameter(baseViewHolder, "baseViewHolder");
        Intrinsics.checkNotNullParameter(txtPage, "txtPage");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        switch (txtPage.f9642LlIl) {
            case 0:
                final ChapterBean chapterBeanIIlLiL3 = iILLL1.llliI().iIlLiL(this.txtPageList.get(adapterPosition).f9640L11);
                VerticalBookView verticalBookView = (VerticalBookView) baseViewHolder.getView(R$id.bookView);
                TextView textView = (TextView) baseViewHolder.getView(R$id.tv_reward);
                RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R$id.rl_content_container);
                ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
                relativeLayout.setBackgroundColor(readSettingUtil.bgColorId());
                ViewGroup.LayoutParams layoutParams = verticalBookView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                ViewGroup.LayoutParams layoutParams3 = relativeLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) layoutParams3;
                RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R$id.rl_reward);
                ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_reward);
                RewardAdFreeView rewardAdFreeView = (RewardAdFreeView) baseViewHolder.getView(R$id.rewardAdFreeView);
                relativeLayout2.setVisibility(8);
                rewardAdFreeView.setVisibility(8);
                try {
                    if (readSettingUtil.isDay()) {
                        relativeLayout2.setBackgroundResource(R$drawable.bg_give_reward_new);
                        textView.setTextColor(getContext().getResources().getColor(2131101285));
                        imageView.setImageResource(R$drawable.icon_vote_integral_white);
                    } else {
                        relativeLayout2.setBackgroundResource(R$drawable.bg_give_reward_new_night);
                        textView.setTextColor(getContext().getResources().getColor(R$color.colorb7b4b1));
                        imageView.setImageResource(R$drawable.icon_vote_integral_black_night);
                    }
                    break;
                } catch (Exception unused) {
                }
                if (!txtPage.f9637IIiI || txtPage.f9648ill == 0) {
                    layoutParams2.height = txtPage.f9649lliiI1;
                    verticalBookView.setLayoutParams(layoutParams2);
                    ((ViewGroup.MarginLayoutParams) layoutParams4).height = txtPage.f9649lliiI1;
                    relativeLayout.setLayoutParams(layoutParams4);
                } else {
                    int iDip2px = txtPage.f9649lliiI1;
                    layoutParams2.height = iDip2px;
                    verticalBookView.setLayoutParams(layoutParams2);
                    if (chapterBeanIIlLiL3 != null && chapterBeanIIlLiL3.freeMinutes > 0 && !isFreeAdTime() && RewardAdUtil.getInstance().isRewardAdReady(GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE)) {
                        iDip2px += ScreenUtils.dip2px(getContext(), 120.0f);
                        ((ViewGroup.MarginLayoutParams) layoutParams4).height = iDip2px;
                        rewardAdFreeView.isDay(ReadSettingUtil.INSTANCE.isDay());
                        int i = chapterBeanIIlLiL3.freeMinutes;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i);
                        rewardAdFreeView.setTime(sb.toString());
                        rewardAdFreeView.setVisibility(0);
                    }
                    if ((chapterBeanIIlLiL3 == null || chapterBeanIIlLiL3.whetherToReward != 1 || this.rewardRatio <= 0 || this.random.nextInt(100) >= this.rewardRatio) && (chapterBeanIIlLiL3 == null || !chapterBeanIIlLiL3.isShoWwhetherToReward)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams4).height = iDip2px;
                    } else {
                        chapterBeanIIlLiL3.isShoWwhetherToReward = true;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).height = iDip2px + ScreenUtils.dip2px(getContext(), 75.0f);
                        relativeLayout2.setVisibility(0);
                    }
                }
                rewardAdFreeView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.i丨LI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VerticalBookPageAdapter.convert$lambda$1(this.f9507ill, view);
                    }
                });
                relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.Lll丨I11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VerticalBookPageAdapter.convert$lambda$2(chapterBeanIIlLiL3, txtPage, this, view);
                    }
                });
                BalanceAdequateView balanceAdequateView = (BalanceAdequateView) baseViewHolder.getView(R$id.balanceAdequateView);
                verticalBookView.m8091ill(this.mBook, iILLL1.llliI().m8039lL(this.txtPageList.get(adapterPosition).f9640L11), this.txtPageList.get(adapterPosition), false, chapterBeanIIlLiL3);
                verticalBookView.setCallBack(new IL1iLI() { // from class: com.novelah.page.read.VerticalBookPageAdapter.convert.3
                    @Override // com.novelah.page.read.IL1iLI
                    public boolean onTouch() {
                        return true;
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void cancel() {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, b.P3);
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.cancel();
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void center() {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "center");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.center();
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void nextPage() {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "nextPage");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.nextPage();
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void onIconClick(int pos, int chapterPos) {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "onIconClick");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.onIconClick(pos, chapterPos);
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void onLongPress(boolean bl, float x, float y, int selectParagraphIndex, int chapterPos) {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "onLongPress");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.onLongPress(bl, x, y, selectParagraphIndex, chapterPos);
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void onTouchClearCursor() {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "onTouchClearCursor");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.onTouchClearCursor();
                        }
                    }

                    @Override // com.novelah.page.read.IL1iLI
                    public void prePage() {
                        LogUtil.INSTANCE.e(VerticalBookPageAdapter.TAG, "prePage");
                        if (VerticalBookPageAdapter.this.getTouchListener() != null) {
                            IL1iLI touchListener = VerticalBookPageAdapter.this.getTouchListener();
                            Intrinsics.checkNotNull(touchListener);
                            touchListener.prePage();
                        }
                    }
                });
                if (chapterBeanIIlLiL3 == null) {
                    setVisibility(balanceAdequateView, 8);
                } else if (chapterBeanIIlLiL3.getVip() == 1 && balanceAdequateView != null) {
                    String fullContent = chapterBeanIIlLiL3.getFullContent();
                    chapterBeanIIlLiL3.getBalanceGold();
                    chapterBeanIIlLiL3.getGold();
                    if (fullContent == null || Intrinsics.areEqual(fullContent, "true")) {
                        setVisibility(balanceAdequateView, 8);
                    } else {
                        if (getContext() instanceof ReadActivity) {
                            Context context = getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.novelah.page.read.ReadActivity");
                            if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_CHAPTER_POINT_MISS) && RewardAdUtil.getInstance().isRewardAdReady()) {
                                balanceAdequateView.m8056il(true);
                                balanceAdequateView.m8053L11I(2, this.txtPageList.get(adapterPosition).f9640L11);
                            } else {
                                balanceAdequateView.m8056il(false);
                                balanceAdequateView.m8053L11I(3, this.txtPageList.get(adapterPosition).f9640L11);
                            }
                        }
                        balanceAdequateView.setVisibility(0);
                        balanceAdequateView.setData(chapterBeanIIlLiL3);
                        layoutParams2.height = -1;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).height = -1;
                        verticalBookView.setLayoutParams(layoutParams2);
                        relativeLayout.setLayoutParams(layoutParams4);
                    }
                } else {
                    setVisibility(balanceAdequateView, 8);
                }
                break;
            case 1:
                RelativeLayout relativeLayout3 = (RelativeLayout) baseViewHolder.getView(R$id.rl_loading);
                TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_loading);
                ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
                relativeLayout3.setBackgroundColor(readSettingUtil2.bgColorId());
                textView2.setTextColor(readSettingUtil2.textColorId());
                break;
            case 2:
                RelativeLayout relativeLayout4 = (RelativeLayout) baseViewHolder.getView(R$id.rl_ad);
                relativeLayout4.setVisibility(0);
                ReadSettingUtil readSettingUtil3 = ReadSettingUtil.INSTANCE;
                relativeLayout4.setBackgroundColor(readSettingUtil3.bgColorId());
                NativeAdView nativeAdView = (NativeAdView) baseViewHolder.getView(R$id.adContainer);
                TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_tips);
                textView3.setText(getContext().getString(R$string.vip_card_free) + ">");
                if (readSettingUtil3.isDay()) {
                    textView3.setTextColor(getContext().getResources().getColor(2131099813));
                } else {
                    textView3.setTextColor(getContext().getResources().getColor(2131099805));
                }
                if (ReadActivity.INSTANCE.getOpenAd()) {
                    nativeAdView.m8594lLi1LL();
                }
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.IL1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VerticalBookPageAdapter.convert$lambda$3(txtPage, this, view);
                    }
                });
                break;
            case 3:
                AnswerView answerView = (AnswerView) baseViewHolder.getView(R$id.answerView);
                ((LinearLayout) baseViewHolder.getView(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (answerView != null && (chapterBeanIIlLiL = iILLL1.llliI().iIlLiL(this.txtPageList.get(adapterPosition).f9640L11)) != null && (novelBean = this.mBook) != null) {
                    Intrinsics.checkNotNull(novelBean);
                    long novelId = novelBean.getNovelId();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(novelId);
                    String string = sb2.toString();
                    long novelChapterId = chapterBeanIIlLiL.getNovelChapterId();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(novelChapterId);
                    answerView.m8050il(string, sb3.toString(), chapterBeanIIlLiL.questionId, txtPage.f28145iIilII1, txtPage.f9638ILLIi, chapterBeanIIlLiL.rewardGold);
                }
                break;
            case 4:
                CommentView commentView = (CommentView) baseViewHolder.getView(R$id.commentView);
                ((LinearLayout) baseViewHolder.getView(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (commentView != null && (chapterBeanIIlLiL2 = iILLL1.llliI().iIlLiL(this.txtPageList.get(adapterPosition).f9640L11)) != null && (novelBean2 = this.mBook) != null) {
                    Intrinsics.checkNotNull(novelBean2);
                    long novelId2 = novelBean2.getNovelId();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(novelId2);
                    String string2 = sb4.toString();
                    long novelChapterId2 = chapterBeanIIlLiL2.getNovelChapterId();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(novelChapterId2);
                    commentView.m8065IiL(string2, sb5.toString(), txtPage.f28143i1, txtPage.f9647ili11, txtPage.f9641LIl, txtPage.f9650li11);
                }
                break;
            case 5:
                View view = baseViewHolder.getView(R$id.rl);
                final BookOverRecommend bookOverRecommend = (BookOverRecommend) view.findViewById(R$id.bookOverRecommend);
                TextView textView4 = (TextView) view.findViewById(R$id.tv_more_book);
                TextView textView5 = (TextView) view.findViewById(R$id.tv_over);
                final TextView textView6 = (TextView) view.findViewById(R$id.tv_recommend_for_u);
                ImageView imageView2 = (ImageView) view.findViewById(R$id.iv_end);
                View viewFindViewById = view.findViewById(R$id.v_left_line);
                View viewFindViewById2 = view.findViewById(R$id.v_right_line);
                LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.rl);
                ReadSettingUtil readSettingUtil4 = ReadSettingUtil.INSTANCE;
                view.setBackgroundColor(readSettingUtil4.bgColorId());
                linearLayout.setBackgroundColor(readSettingUtil4.bgColorId());
                imageView2.setImageResource(readSettingUtil4.endDrawableId());
                textView4.setTextColor(readSettingUtil4.endMoreBookTextColorId());
                textView4.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, getContext().getResources().getDrawable(readSettingUtil4.endMoreBookIconId()), (Drawable) null);
                viewFindViewById.setBackgroundColor(readSettingUtil4.endLineColorId());
                viewFindViewById2.setBackgroundColor(readSettingUtil4.endLineColorId());
                if (readSettingUtil4.isDay()) {
                    textView5.setTextColor(getContext().getResources().getColor(R$color.color333333));
                    textView6.setTextColor(getContext().getResources().getColor(R$color.color333333));
                } else {
                    textView5.setTextColor(getContext().getResources().getColor(2131099924));
                    textView6.setTextColor(getContext().getResources().getColor(2131099924));
                }
                bookOverRecommend.ILL();
                bookOverRecommend.f9557L11.notifyDataSetChanged();
                NovelBean novelBean3 = this.mBook;
                Intrinsics.checkNotNull(novelBean3);
                long novelId3 = novelBean3.getNovelId();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(novelId3);
                bookOverRecommend.m8061lLi1LL(sb6.toString());
                bookOverRecommend.setBookOverRecommendListener(new BookOverRecommendListener() { // from class: com.novelah.page.read.VerticalBookPageAdapter.convert.6
                    @Override // com.novelah.page.read.VerticalBookPageAdapter.BookOverRecommendListener
                    public void noData() {
                        textView6.setVisibility(8);
                        bookOverRecommend.setVisibility(8);
                    }
                });
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.LIiiILi
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        VerticalBookPageAdapter.convert$lambda$5(this.f9277ill, view2);
                    }
                });
                break;
            case 6:
                AdVideoView adVideoView = (AdVideoView) baseViewHolder.getView(R$id.adVideoView);
                ((LinearLayout) baseViewHolder.getView(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                adVideoView.setData(this.txtPageList.get(adapterPosition).f28144iI);
                break;
            case 7:
                RelativeLayout relativeLayout5 = (RelativeLayout) baseViewHolder.getView(R$id.rl_ad);
                relativeLayout5.setVisibility(0);
                ReadSettingUtil readSettingUtil5 = ReadSettingUtil.INSTANCE;
                relativeLayout5.setBackgroundColor(readSettingUtil5.bgColorId());
                LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R$id.adContainer);
                TextView textView7 = (TextView) baseViewHolder.getView(R$id.tv_tips);
                textView7.setText(getContext().getString(R$string.vip_card_free) + ">");
                if (readSettingUtil5.isDay()) {
                    textView7.setTextColor(getContext().getResources().getColor(2131099813));
                } else {
                    textView7.setTextColor(getContext().getResources().getColor(2131099805));
                }
                if (ReadActivity.INSTANCE.getOpenAd() && (showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(getContext(), GoogleADConstant.NOVEL_UNITE_MREC)) != null) {
                    if (showNativeAds.getParent() != null) {
                        ViewParent parent = showNativeAds.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) parent).removeView(showNativeAds);
                    }
                    linearLayout2.removeAllViews();
                    linearLayout2.addView(showNativeAds);
                }
                textView7.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.Ll1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        VerticalBookPageAdapter.convert$lambda$4(txtPage, this, view2);
                    }
                });
                break;
        }
    }

    @Nullable
    public final NovelBean getMBook() {
        return this.mBook;
    }

    @Nullable
    public final IL1iLI getTouchListener() {
        return this.touchListener;
    }

    @NotNull
    public final List<li1Ii1i> getTxtPageList() {
        return this.txtPageList;
    }

    public final void setMBook(@Nullable NovelBean novelBean) {
        this.mBook = novelBean;
    }

    public final void setTouchListener(@Nullable IL1iLI iL1iLI) {
        this.touchListener = iL1iLI;
    }

    public final void setTxtPageList(@NotNull List<li1Ii1i> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.txtPageList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void convert$lambda$5(VerticalBookPageAdapter verticalBookPageAdapter, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(verticalBookPageAdapter.getContext(), HomeActivity.INSTANCE.getIntent(verticalBookPageAdapter.getContext(), HomeActivity.Tab_Book_City));
    }

    private final boolean isFreeAdTime() {
        if (System.currentTimeMillis() < MMKVUtils.INSTANCE.getLong(SpKeyConstantKt.CHAPTER_BOTTOM_AD_FREE_ENDTIME, 0L)) {
            return true;
        }
        return false;
    }
}
