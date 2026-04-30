package com.novelah.page.read;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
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
import com.novelah.page.read.BookViewPagerAdapter;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.VerticalBookPageAdapter;
import com.novelah.page.read.view.AnswerView;
import com.novelah.page.read.view.BalanceAdequateView;
import com.novelah.page.read.view.BookOverRecommend;
import com.novelah.page.read.view.CommentView;
import com.novelah.page.read.view.HorizontalAdVideoView;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.LoginUtil;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.IExposureCallback;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class BookViewPagerAdapter extends RecyclerView.Adapter<IL1Iii> {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final String f27953LLL = "BookViewPagerAdapter";

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public NovelBean f9222L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1iLI f9223LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9224ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f9226;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Random f9221IIiI = new Random();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9225lliiI1 = MMKVUtils.INSTANCE.getInt(MainConstant.APP_CONFIG_REWARD_RATIO, 100);

    public class IL1Iii extends RecyclerView.ViewHolder {

        public class I1I implements IExposureCallback {
            public I1I() {
            }

            @Override // com.novelah.widget.IExposureCallback
            public void show() {
                App.fireBaseInstance.IL1Iii("ReadEnd_recomm_show", new Bundle());
            }
        }

        /* JADX INFO: renamed from: com.novelah.page.read.BookViewPagerAdapter$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0649IL1Iii extends GiveRewardDialog.IL {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ ChapterBean f27957IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ Context f27958ILil;

            /* JADX INFO: renamed from: com.novelah.page.read.BookViewPagerAdapter$IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0650IL1Iii implements iIl1il {
                @Override // com.novelah.widget.dialog.iIl1il
                public void add(int i) {
                }

                public C0650IL1Iii() {
                }

                @Override // com.novelah.widget.dialog.iIl1il
                public void justClose() {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
                }
            }

            public C0649IL1Iii(ChapterBean chapterBean, Context context) {
                this.f27957IL1Iii = chapterBean;
                this.f27958ILil = context;
            }

            @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
            public void submit() {
                if (this.f27957IL1Iii.popUps == 0) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
                    return;
                }
                if (LoginUtil.INSTANCE.isLogin(this.f27958ILil) && (this.f27958ILil instanceof Activity)) {
                    CommentBookDialog commentBookDialog = new CommentBookDialog((Activity) this.f27958ILil, 5, "", this.f27957IL1Iii.getNovelId() + "", 0, new C0650IL1Iii());
                    new IL1Iii.C0067IL1Iii(this.f27958ILil).iIi1(commentBookDialog).ILil(commentBookDialog).show();
                }
            }
        }

        public class ILil implements IL1iLI {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ IL1iLI f27961IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ BookView f27962ILil;

            @Override // com.novelah.page.read.IL1iLI
            public boolean onTouch() {
                return true;
            }

            public ILil(IL1iLI iL1iLI, BookView bookView) {
                this.f27961IL1Iii = iL1iLI;
                this.f27962ILil = bookView;
            }

            @Override // com.novelah.page.read.IL1iLI
            public void cancel() {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, b.P3);
                IL1iLI iL1iLI = this.f27961IL1Iii;
                if (iL1iLI != null) {
                    iL1iLI.cancel();
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void center() {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "center");
                IL1iLI iL1iLI = this.f27961IL1Iii;
                if (iL1iLI != null) {
                    iL1iLI.center();
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void nextPage() {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "nextPage");
                if (this.f27962ILil.getLayoutDirection() == 1) {
                    IL1iLI iL1iLI = this.f27961IL1Iii;
                    if (iL1iLI != null) {
                        iL1iLI.prePage();
                        return;
                    }
                    return;
                }
                IL1iLI iL1iLI2 = this.f27961IL1Iii;
                if (iL1iLI2 != null) {
                    iL1iLI2.nextPage();
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void onIconClick(int i, int i2) {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "onIconClick");
                IL1iLI iL1iLI = this.f27961IL1Iii;
                if (iL1iLI != null) {
                    iL1iLI.onIconClick(i, i2);
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void onLongPress(boolean z, float f, float f2, int i, int i2) {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "onLongPress");
                IL1iLI iL1iLI = this.f27961IL1Iii;
                if (iL1iLI != null) {
                    iL1iLI.onLongPress(z, f, f2, i, i2);
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void onTouchClearCursor() {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "onTouchClearCursor");
                IL1iLI iL1iLI = this.f27961IL1Iii;
                if (iL1iLI != null) {
                    iL1iLI.onTouchClearCursor();
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void prePage() {
                LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, "prePage");
                if (this.f27962ILil.getLayoutDirection() == 1) {
                    IL1iLI iL1iLI = this.f27961IL1Iii;
                    if (iL1iLI != null) {
                        iL1iLI.nextPage();
                        return;
                    }
                    return;
                }
                IL1iLI iL1iLI2 = this.f27961IL1Iii;
                if (iL1iLI2 != null) {
                    iL1iLI2.prePage();
                }
            }
        }

        /* JADX INFO: renamed from: com.novelah.page.read.BookViewPagerAdapter$IL1Iii$I丨L, reason: invalid class name */
        public class IL implements View.OnClickListener {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ li1Ii1i f9228ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Context f9229;

            public IL(li1Ii1i li1ii1i, Context context) {
                this.f9228ill = li1ii1i;
                this.f9229 = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ReadActivity.Companion companion = ReadActivity.INSTANCE;
                companion.setClickBuyPointChapter(this.f9228ill.f9640L11);
                companion.setClickPage(this.f9228ill.f9636I1L11L);
                if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(this.f9229)) {
                    SubscribeActivity.INSTANCE.open(this.f9229);
                }
            }
        }

        /* JADX INFO: renamed from: com.novelah.page.read.BookViewPagerAdapter$IL1Iii$l丨Li1LL, reason: invalid class name */
        public class lLi1LL implements View.OnClickListener {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ li1Ii1i f9231ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Context f9232;

            public lLi1LL(li1Ii1i li1ii1i, Context context) {
                this.f9231ill = li1ii1i;
                this.f9232 = context;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ReadActivity.Companion companion = ReadActivity.INSTANCE;
                companion.setClickBuyPointChapter(this.f9231ill.f9640L11);
                companion.setClickPage(this.f9231ill.f9636I1L11L);
                if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(this.f9232)) {
                    SubscribeActivity.INSTANCE.open(this.f9232);
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static /* synthetic */ void m7883IL(View view) {
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m7886IiL(li1Ii1i li1ii1i, NovelBean novelBean, IL1iLI iL1iLI, final Context context, int i, Random random) {
            View showNativeAds;
            int i2 = li1ii1i.f9642LlIl;
            if (i2 == 0) {
                final ChapterBean chapterBeanIIlLiL = iILLL1.llliI().iIlLiL(li1ii1i.f9640L11);
                BookView bookView = (BookView) this.itemView.findViewById(R$id.bookView);
                TextView textView = (TextView) this.itemView.findViewById(R$id.tv_reward);
                RelativeLayout relativeLayout = (RelativeLayout) this.itemView.findViewById(R$id.rl_reward);
                ImageView imageView = (ImageView) this.itemView.findViewById(R$id.iv_reward);
                RewardAdFreeView rewardAdFreeView = (RewardAdFreeView) this.itemView.findViewById(R$id.rewardAdFreeView);
                relativeLayout.setVisibility(8);
                rewardAdFreeView.setVisibility(8);
                try {
                    if (ReadSettingUtil.INSTANCE.isDay()) {
                        relativeLayout.setBackgroundResource(R$drawable.bg_give_reward_new);
                        textView.setTextColor(context.getResources().getColor(2131101285));
                        imageView.setImageResource(R$drawable.icon_vote_integral_white);
                    } else {
                        relativeLayout.setBackgroundResource(R$drawable.bg_give_reward_new_night);
                        textView.setTextColor(context.getResources().getColor(R$color.colorb7b4b1));
                        imageView.setImageResource(R$drawable.icon_vote_integral_black_night);
                    }
                } catch (Exception unused) {
                }
                BalanceAdequateView balanceAdequateView = (BalanceAdequateView) this.itemView.findViewById(R$id.balanceAdequateView);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                if (li1ii1i.f9637IIiI && li1ii1i.f9648ill != 0) {
                    int iDip2px = li1ii1i.f9649lliiI1;
                    if (LL1IL.ILil().f28007iIlLiL - iDip2px > ScreenUtils.dip2px(context, 75.0f) && chapterBeanIIlLiL != null && chapterBeanIIlLiL.freeMinutes > 0 && !m7888L11I() && RewardAdUtil.getInstance().isRewardAdReady(GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE)) {
                        iDip2px += ScreenUtils.dip2px(App.instance, 75.0f);
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) rewardAdFreeView.getLayoutParams();
                        layoutParams2.topMargin = ScreenUtils.dip2px(App.instance, 10.0f) + iDip2px;
                        rewardAdFreeView.isDay(ReadSettingUtil.INSTANCE.isDay());
                        rewardAdFreeView.setTime(chapterBeanIIlLiL.freeMinutes + "");
                        rewardAdFreeView.setVisibility(0);
                        rewardAdFreeView.setLayoutParams(layoutParams2);
                    }
                    if ((LL1IL.ILil().f28007iIlLiL - iDip2px > ScreenUtils.dip2px(App.instance, 75.0f) && chapterBeanIIlLiL != null && chapterBeanIIlLiL.whetherToReward == 1 && i > 0 && random.nextInt(100) < i) || (chapterBeanIIlLiL != null && chapterBeanIIlLiL.isShoWwhetherToReward)) {
                        chapterBeanIIlLiL.isShoWwhetherToReward = true;
                        int iDip2px2 = iDip2px + ScreenUtils.dip2px(App.instance, 75.0f);
                        relativeLayout.setVisibility(0);
                        layoutParams.topMargin = iDip2px2;
                        relativeLayout.setLayoutParams(layoutParams);
                    }
                }
                rewardAdFreeView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iIi1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BookViewPagerAdapter.IL1Iii.ILil(context, view);
                    }
                });
                relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iIlLiL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f9480ill.ILL(chapterBeanIIlLiL, context, view);
                    }
                });
                if (bookView != null) {
                    try {
                        bookView.LLL(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i, chapterBeanIIlLiL);
                    } catch (Exception unused2) {
                    }
                    bookView.setCallBack(new ILil(iL1iLI, bookView));
                }
                if (chapterBeanIIlLiL == null) {
                    m7887Ll1(balanceAdequateView, 8);
                    return;
                }
                if (chapterBeanIIlLiL.getVip() != 1 || balanceAdequateView == null) {
                    m7887Ll1(balanceAdequateView, 8);
                    return;
                }
                String fullContent = chapterBeanIIlLiL.getFullContent();
                chapterBeanIIlLiL.getBalanceGold();
                chapterBeanIIlLiL.getGold();
                if (fullContent == null || fullContent.equals("true")) {
                    m7887Ll1(balanceAdequateView, 8);
                    return;
                }
                if (context instanceof ReadActivity) {
                    if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_CHAPTER_POINT_MISS) && RewardAdUtil.getInstance().isRewardAdReady()) {
                        balanceAdequateView.m8056il(true);
                        balanceAdequateView.m8053L11I(2, li1ii1i.f9640L11);
                    } else {
                        balanceAdequateView.m8056il(false);
                        balanceAdequateView.m8053L11I(3, li1ii1i.f9640L11);
                    }
                }
                balanceAdequateView.setVisibility(0);
                balanceAdequateView.setData(chapterBeanIIlLiL);
                return;
            }
            if (i2 == 1) {
                RelativeLayout relativeLayout2 = (RelativeLayout) this.itemView.findViewById(R$id.rl_loading);
                TextView textView2 = (TextView) this.itemView.findViewById(R$id.tv_loading);
                ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
                relativeLayout2.setBackgroundColor(readSettingUtil.bgColorId());
                textView2.setTextColor(readSettingUtil.textColorId());
                return;
            }
            if (i2 == 3) {
                ((RelativeLayout) this.itemView.findViewById(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                BookView bookView2 = (BookView) this.itemView.findViewById(R$id.bookView);
                AnswerView answerView = (AnswerView) this.itemView.findViewById(R$id.answerView);
                if (answerView == null) {
                    this.itemView.setVisibility(8);
                    return;
                }
                ChapterBean chapterBeanIIlLiL2 = iILLL1.llliI().iIlLiL(li1ii1i.f9640L11);
                if (chapterBeanIIlLiL2 == null) {
                    this.itemView.setVisibility(8);
                    return;
                }
                if (bookView2 != null) {
                    try {
                        answerView.m8050il(BookViewPagerAdapter.this.f9222L11.getNovelId() + "", chapterBeanIIlLiL2.getNovelChapterId() + "", chapterBeanIIlLiL2.questionId, li1ii1i.f28145iIilII1, li1ii1i.f9638ILLIi, chapterBeanIIlLiL2.rewardGold);
                        bookView2.m7874lliiI1(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                        return;
                    } catch (Exception e) {
                        LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, e.getMessage());
                        return;
                    }
                }
                return;
            }
            if (i2 == 4) {
                CommentView commentView = (CommentView) this.itemView.findViewById(R$id.commentView);
                ((RelativeLayout) this.itemView.findViewById(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (commentView == null) {
                    return;
                }
                BookView bookView3 = (BookView) this.itemView.findViewById(R$id.bookView);
                if (bookView3 != null) {
                    try {
                        bookView3.m7874lliiI1(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                    } catch (Exception e2) {
                        LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, e2.getMessage());
                        return;
                    }
                }
                ChapterBean chapterBeanIIlLiL3 = iILLL1.llliI().iIlLiL(li1ii1i.f9640L11);
                if (chapterBeanIIlLiL3 != null && BookViewPagerAdapter.this.f9222L11 != null) {
                    commentView.m8065IiL(BookViewPagerAdapter.this.f9222L11.getNovelId() + "", chapterBeanIIlLiL3.getNovelChapterId() + "", li1ii1i.f28143i1, li1ii1i.f9647ili11, li1ii1i.f9641LIl, li1ii1i.f9650li11);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                ExposureLayout exposureLayout = (ExposureLayout) this.itemView.findViewById(R$id.exposureLayout);
                exposureLayout.setTimeLimit(2000);
                exposureLayout.setShowRatio(0.5f);
                exposureLayout.setExposureCallback(new I1I());
                final BookOverRecommend bookOverRecommend = (BookOverRecommend) this.itemView.findViewById(R$id.bookOverRecommend);
                TextView textView3 = (TextView) this.itemView.findViewById(R$id.tv_more_book);
                TextView textView4 = (TextView) this.itemView.findViewById(R$id.tv_over);
                final TextView textView5 = (TextView) this.itemView.findViewById(R$id.tv_recommend_for_u);
                ImageView imageView2 = (ImageView) this.itemView.findViewById(R$id.iv_end);
                View viewFindViewById = this.itemView.findViewById(R$id.v_left_line);
                View viewFindViewById2 = this.itemView.findViewById(R$id.v_right_line);
                LinearLayout linearLayout = (LinearLayout) this.itemView.findViewById(R$id.rl);
                View view = this.itemView;
                ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
                view.setBackgroundColor(readSettingUtil2.bgColorId());
                linearLayout.setBackgroundColor(readSettingUtil2.bgColorId());
                imageView2.setImageResource(readSettingUtil2.endDrawableId());
                textView3.setTextColor(readSettingUtil2.endMoreBookTextColorId());
                textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, context.getResources().getDrawable(readSettingUtil2.endMoreBookIconId()), (Drawable) null);
                viewFindViewById.setBackgroundColor(readSettingUtil2.endLineColorId());
                viewFindViewById2.setBackgroundColor(readSettingUtil2.endLineColorId());
                if (readSettingUtil2.isDay()) {
                    textView4.setTextColor(context.getResources().getColor(R$color.color333333));
                    textView5.setTextColor(context.getResources().getColor(R$color.color333333));
                } else {
                    textView4.setTextColor(context.getResources().getColor(2131099924));
                    textView5.setTextColor(context.getResources().getColor(2131099924));
                }
                bookOverRecommend.ILL();
                bookOverRecommend.f9557L11.notifyDataSetChanged();
                bookOverRecommend.m8061lLi1LL(BookViewPagerAdapter.this.f9222L11.getNovelId() + "");
                bookOverRecommend.setBookOverRecommendListener(new VerticalBookPageAdapter.BookOverRecommendListener() { // from class: com.novelah.page.read.I11li1
                    @Override // com.novelah.page.read.VerticalBookPageAdapter.BookOverRecommendListener
                    public final void noData() {
                        BookViewPagerAdapter.IL1Iii.m7884iILLL1(textView5, bookOverRecommend);
                    }
                });
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨lL
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Context context2 = context;
                        BookViewPagerAdapter.IL1Iii.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City));
                    }
                });
                return;
            }
            if (i2 == 6) {
                RelativeLayout relativeLayout3 = (RelativeLayout) this.itemView.findViewById(R$id.rl_root);
                BookView bookView4 = (BookView) this.itemView.findViewById(R$id.bookView);
                if (bookView4 != null) {
                    try {
                        bookView4.LLL(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i, null);
                    } catch (Exception unused3) {
                    }
                }
                HorizontalAdVideoView horizontalAdVideoView = (HorizontalAdVideoView) this.itemView.findViewById(R$id.adVideoView);
                relativeLayout3.setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (iILLL1.llliI().iIlLiL(li1ii1i.f9640L11) != null) {
                    horizontalAdVideoView.setData(li1ii1i.f28144iI);
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.I11L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BookViewPagerAdapter.IL1Iii.m7883IL(view2);
                    }
                });
                return;
            }
            if (i2 != 7) {
                RelativeLayout relativeLayout4 = (RelativeLayout) this.itemView.findViewById(R$id.rl_ad);
                relativeLayout4.setVisibility(0);
                ReadSettingUtil readSettingUtil3 = ReadSettingUtil.INSTANCE;
                relativeLayout4.setBackgroundColor(readSettingUtil3.bgColorId());
                NativeAdView nativeAdView = (NativeAdView) this.itemView.findViewById(R$id.adContainer);
                TextView textView6 = (TextView) this.itemView.findViewById(R$id.tv_tips);
                textView6.setText(context.getString(R$string.vip_card_free) + ">");
                if (readSettingUtil3.isDay()) {
                    textView6.setTextColor(context.getResources().getColor(2131099813));
                } else {
                    textView6.setTextColor(context.getResources().getColor(2131099805));
                }
                BookView bookView5 = (BookView) this.itemView.findViewById(R$id.bookView);
                if (bookView5 != null) {
                    try {
                        bookView5.m7874lliiI1(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                    } catch (Exception e3) {
                        LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, e3.getMessage());
                    }
                }
                if (ReadActivity.INSTANCE.getOpenAd()) {
                    nativeAdView.m8594lLi1LL();
                }
                textView6.setOnClickListener(new lLi1LL(li1ii1i, context));
                return;
            }
            RelativeLayout relativeLayout5 = (RelativeLayout) this.itemView.findViewById(R$id.rl_ad);
            relativeLayout5.setVisibility(0);
            ReadSettingUtil readSettingUtil4 = ReadSettingUtil.INSTANCE;
            relativeLayout5.setBackgroundColor(readSettingUtil4.bgColorId());
            LinearLayout linearLayout2 = (LinearLayout) this.itemView.findViewById(R$id.adContainer);
            TextView textView7 = (TextView) this.itemView.findViewById(R$id.tv_tips);
            textView7.setText(context.getString(R$string.vip_card_free) + ">");
            if (readSettingUtil4.isDay()) {
                textView7.setTextColor(context.getResources().getColor(2131099813));
            } else {
                textView7.setTextColor(context.getResources().getColor(2131099805));
            }
            BookView bookView6 = (BookView) this.itemView.findViewById(R$id.bookView);
            if (bookView6 != null) {
                try {
                    bookView6.m7874lliiI1(BookViewPagerAdapter.this.f9222L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                } catch (Exception e4) {
                    LogUtil.INSTANCE.e(BookViewPagerAdapter.f27953LLL, e4.getMessage());
                }
            }
            if (ReadActivity.INSTANCE.getOpenAd() && (showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(context, GoogleADConstant.NOVEL_UNITE_MREC)) != null) {
                if (showNativeAds.getParent() != null) {
                    ((ViewGroup) showNativeAds.getParent()).removeView(showNativeAds);
                }
                linearLayout2.removeAllViews();
                linearLayout2.addView(showNativeAds);
            }
            textView7.setOnClickListener(new IL(li1ii1i, context));
        }

        public IL1Iii(View view) {
            super(view);
        }

        public static /* synthetic */ void I1I(View view, boolean z) {
            if (z) {
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.CHAPTER_BOTTOM_AD_FREE_SUCC).I1I(Boolean.TRUE);
                view.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static /* synthetic */ void m7884iILLL1(TextView textView, BookOverRecommend bookOverRecommend) {
            textView.setVisibility(8);
            bookOverRecommend.setVisibility(8);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m7887Ll1(View view, int i) {
            if (view != null) {
                view.setVisibility(i);
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final /* synthetic */ void m7889il(Context context, ChapterBean chapterBean, PointsConfiguration pointsConfiguration) {
            LoadingDailog.dismiss();
            if (pointsConfiguration == null) {
                return;
            }
            try {
                LoadingDailog.dismiss();
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        return;
                    }
                }
                HomeActivity.Companion companion = HomeActivity.INSTANCE;
                companion.setNovelId(chapterBean.getNovelId() + "");
                companion.setNovelChapterId(chapterBean.getNovelChapterId() + "");
                companion.setSource(PurchaseConstant.NOVEL_READING_TIP);
                new IL1Iii.C0067IL1Iii(context).m2545lLi1LL(false).iIi1(new ReadActivity.XPOPLifeCallBack()).ILil(new GiveRewardDialog(context, chapterBean.getNovelId() + "", pointsConfiguration, new C0649IL1Iii(chapterBean, context), "read")).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static /* synthetic */ void ILil(Context context, final View view) {
            if (AbstractC3169il.I1I(view.getId())) {
                return;
            }
            AdRewardLoadingDialog.INSTANCE.showDialong(context, GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE, ReadSettingUtil.INSTANCE.isDay(), new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.read.llliI
                @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
                public final void dismissAd(boolean z) {
                    BookViewPagerAdapter.IL1Iii.I1I(view, z);
                }
            });
        }

        public final /* synthetic */ void ILL(final ChapterBean chapterBean, final Context context, View view) {
            if (!AbstractC3169il.I1I(view.getId()) && chapterBean != null && LoginUtil.INSTANCE.isLogin(context)) {
                LoadingDailog.show(context, 2131952574);
                JavaToKotlinNet.INSTANCE.rewardConfiguration(new RewardConfigurationReq(), new J2KCallBackWithT() { // from class: com.novelah.page.read.丨l丨
                    @Override // com.novelah.net.J2KCallBackWithT
                    public final void backT(Object obj) {
                        this.f28149IL1Iii.m7889il(context, chapterBean, (PointsConfiguration) obj);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final boolean m7888L11I() {
            if (System.currentTimeMillis() < MMKVUtils.INSTANCE.getLong(SpKeyConstantKt.CHAPTER_BOTTOM_AD_FREE_ENDTIME, 0L)) {
                return true;
            }
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(IL1Iii iL1Iii, int i) {
        li1Ii1i li1ii1i = (li1Ii1i) this.f9226.get(i);
        if (li1ii1i != null) {
            iL1Iii.m7886IiL(li1ii1i, this.f9222L11, this.f9223LlIl, this.f9224ill, this.f9225lliiI1, this.f9221IIiI);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public IL1Iii onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new IL1Iii(LayoutInflater.from(viewGroup.getContext()).inflate(i != 0 ? i != 1 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? i != 7 ? R$layout.view_ad : R$layout.view_ad_mrec : R$layout.view_ad_video_horizon : R$layout.view_book_over : R$layout.view_comment_horizontal : R$layout.view_answer_horizontal : R$layout.view_loading : R$layout.view_book, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.f9226;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        li1Ii1i li1ii1i = (li1Ii1i) this.f9226.get(i);
        if (li1ii1i != null) {
            return li1ii1i.f9642LlIl;
        }
        return 8;
    }

    public BookViewPagerAdapter(Context context, List list, NovelBean novelBean, IL1iLI iL1iLI) {
        this.f9224ill = context;
        this.f9226 = list;
        this.f9222L11 = novelBean;
        this.f9223LlIl = iL1iLI;
    }
}
