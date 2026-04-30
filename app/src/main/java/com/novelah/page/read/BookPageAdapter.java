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
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.mcs.viewpager.PagerAdapter;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class BookPageAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final String f27924LLL = "BookPageAdapter";

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public NovelBean f9176L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1iLI f9177LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f9178ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f9180;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Random f9175IIiI = new Random();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f9179lliiI1 = MMKVUtils.INSTANCE.getInt(MainConstant.APP_CONFIG_REWARD_RATIO, 100);

    public class I1I implements IExposureCallback {
        public I1I() {
        }

        @Override // com.novelah.widget.IExposureCallback
        public void show() {
            App.fireBaseInstance.IL1Iii("ReadEnd_recomm_show", new Bundle());
        }
    }

    public class IL1Iii extends GiveRewardDialog.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ChapterBean f27926IL1Iii;

        /* JADX INFO: renamed from: com.novelah.page.read.BookPageAdapter$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0648IL1Iii implements iIl1il {
            @Override // com.novelah.widget.dialog.iIl1il
            public void add(int i) {
            }

            public C0648IL1Iii() {
            }

            @Override // com.novelah.widget.dialog.iIl1il
            public void justClose() {
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
            }
        }

        public IL1Iii(ChapterBean chapterBean) {
            this.f27926IL1Iii = chapterBean;
        }

        @Override // com.novelah.widget.dialog.reward.GiveRewardDialog.I1I
        public void submit() {
            if (this.f27926IL1Iii.popUps == 0) {
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Request_Try_Coupon).I1I("");
                return;
            }
            if (LoginUtil.INSTANCE.isLogin(BookPageAdapter.this.f9178ill) && (BookPageAdapter.this.f9178ill instanceof Activity)) {
                CommentBookDialog commentBookDialog = new CommentBookDialog((Activity) BookPageAdapter.this.f9178ill, 5, "", this.f27926IL1Iii.getNovelId() + "", 0, new C0648IL1Iii());
                new IL1Iii.C0067IL1Iii(BookPageAdapter.this.f9178ill).iIi1(commentBookDialog).ILil(commentBookDialog).show();
            }
        }
    }

    public class ILil implements IL1iLI {
        @Override // com.novelah.page.read.IL1iLI
        public boolean onTouch() {
            return true;
        }

        public ILil() {
        }

        @Override // com.novelah.page.read.IL1iLI
        public void cancel() {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, b.P3);
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.cancel();
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void center() {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "center");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.center();
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void nextPage() {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "nextPage");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.nextPage();
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void onIconClick(int i, int i2) {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "onIconClick");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.onIconClick(i, i2);
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void onLongPress(boolean z, float f, float f2, int i, int i2) {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "onLongPress");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.onLongPress(z, f, f2, i, i2);
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void onTouchClearCursor() {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "onTouchClearCursor");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.onTouchClearCursor();
            }
        }

        @Override // com.novelah.page.read.IL1iLI
        public void prePage() {
            LogUtil.INSTANCE.e(BookPageAdapter.f27924LLL, "prePage");
            IL1iLI iL1iLI = BookPageAdapter.this.f9177LlIl;
            if (iL1iLI != null) {
                iL1iLI.prePage();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.BookPageAdapter$I丨L, reason: invalid class name */
    public class IL implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ li1Ii1i f9181ill;

        public IL(li1Ii1i li1ii1i) {
            this.f9181ill = li1ii1i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            companion.setClickBuyPointChapter(this.f9181ill.f9640L11);
            companion.setClickPage(this.f9181ill.f9636I1L11L);
            if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(BookPageAdapter.this.f9178ill)) {
                SubscribeActivity.INSTANCE.open(BookPageAdapter.this.f9178ill);
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.BookPageAdapter$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ li1Ii1i f9183ill;

        public lLi1LL(li1Ii1i li1ii1i) {
            this.f9183ill = li1ii1i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ReadActivity.Companion companion = ReadActivity.INSTANCE;
            companion.setClickBuyPointChapter(this.f9183ill.f9640L11);
            companion.setClickPage(this.f9183ill.f9636I1L11L);
            if (!AbstractC3169il.I1I(view.getId()) && LoginUtil.INSTANCE.isLogin(BookPageAdapter.this.f9178ill)) {
                SubscribeActivity.INSTANCE.open(BookPageAdapter.this.f9178ill);
            }
        }
    }

    public static /* synthetic */ void I1I(View view) {
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public static /* synthetic */ void Ilil(View view, boolean z) {
        if (z) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.CHAPTER_BOTTOM_AD_FREE_SUCC).I1I(Boolean.TRUE);
            view.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m7847lLi1LL(TextView textView, BookOverRecommend bookOverRecommend) {
        textView.setVisibility(8);
        bookOverRecommend.setVisibility(8);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m7848ILl(View view) {
        Context context = this.f9178ill;
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, HomeActivity.INSTANCE.getIntent(context, HomeActivity.Tab_Book_City));
    }

    public final void Lil(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final /* synthetic */ void m7849Ll1(ChapterBean chapterBean, PointsConfiguration pointsConfiguration) {
        LoadingDailog.dismiss();
        if (pointsConfiguration == null) {
            return;
        }
        try {
            LoadingDailog.dismiss();
            Context context = this.f9178ill;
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
            new IL1Iii.C0067IL1Iii(this.f9178ill).m2545lLi1LL(false).iIi1(new ReadActivity.XPOPLifeCallBack()).ILil(new GiveRewardDialog(this.f9178ill, chapterBean.getNovelId() + "", pointsConfiguration, new IL1Iii(chapterBean), "read")).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f9180.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewInflate;
        View showNativeAds;
        li1Ii1i li1ii1i = (li1Ii1i) this.f9180.get(i);
        int i2 = li1ii1i.f9642LlIl;
        if (i2 == 0) {
            viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_book, (ViewGroup) null);
            final ChapterBean chapterBeanIIlLiL = iILLL1.llliI().iIlLiL(((li1Ii1i) this.f9180.get(i)).f9640L11);
            BookView bookView = (BookView) viewInflate.findViewById(R$id.bookView);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_reward);
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R$id.rl_reward);
            ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_reward);
            RewardAdFreeView rewardAdFreeView = (RewardAdFreeView) viewInflate.findViewById(R$id.rewardAdFreeView);
            relativeLayout.setVisibility(8);
            rewardAdFreeView.setVisibility(8);
            try {
                if (ReadSettingUtil.INSTANCE.isDay()) {
                    relativeLayout.setBackgroundResource(R$drawable.bg_give_reward_new);
                    textView.setTextColor(this.f9178ill.getResources().getColor(2131101285));
                    imageView.setImageResource(R$drawable.icon_vote_integral_white);
                } else {
                    relativeLayout.setBackgroundResource(R$drawable.bg_give_reward_new_night);
                    textView.setTextColor(this.f9178ill.getResources().getColor(R$color.colorb7b4b1));
                    imageView.setImageResource(R$drawable.icon_vote_integral_black_night);
                }
            } catch (Exception unused) {
            }
            BalanceAdequateView balanceAdequateView = (BalanceAdequateView) viewInflate.findViewById(R$id.balanceAdequateView);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (li1ii1i.f9637IIiI && li1ii1i.f9648ill != 0) {
                int iDip2px = li1ii1i.f9649lliiI1;
                if (LL1IL.ILil().f28007iIlLiL - iDip2px > ScreenUtils.dip2px(this.f9178ill, 75.0f) && chapterBeanIIlLiL != null && chapterBeanIIlLiL.freeMinutes > 0 && !m7851il() && RewardAdUtil.getInstance().isRewardAdReady(GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE)) {
                    iDip2px += ScreenUtils.dip2px(App.instance, 75.0f);
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) rewardAdFreeView.getLayoutParams();
                    layoutParams2.topMargin = iDip2px;
                    rewardAdFreeView.isDay(ReadSettingUtil.INSTANCE.isDay());
                    rewardAdFreeView.setTime(chapterBeanIIlLiL.freeMinutes + "");
                    rewardAdFreeView.setVisibility(0);
                    rewardAdFreeView.setLayoutParams(layoutParams2);
                }
                if ((LL1IL.ILil().f28007iIlLiL - iDip2px > ScreenUtils.dip2px(App.instance, 75.0f) && chapterBeanIIlLiL != null && chapterBeanIIlLiL.whetherToReward == 1 && this.f9179lliiI1 > 0 && this.f9175IIiI.nextInt(100) < this.f9179lliiI1) || (chapterBeanIIlLiL != null && chapterBeanIIlLiL.isShoWwhetherToReward)) {
                    chapterBeanIIlLiL.isShoWwhetherToReward = true;
                    int iDip2px2 = iDip2px + ScreenUtils.dip2px(App.instance, 75.0f);
                    relativeLayout.setVisibility(0);
                    layoutParams.topMargin = iDip2px2;
                    relativeLayout.setLayoutParams(layoutParams);
                }
            }
            rewardAdFreeView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.L丨1丨1丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9316ill.ILL(view);
                }
            });
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f9632ill.m7850lIiI(chapterBeanIIlLiL, view);
                }
            });
            if (bookView != null) {
                try {
                    bookView.LLL(this.f9176L11, iILLL1.llliI().m8039lL(((li1Ii1i) this.f9180.get(i)).f9640L11), (li1Ii1i) this.f9180.get(i), chapterBeanIIlLiL);
                } catch (Exception unused2) {
                }
                bookView.setCallBack(new ILil());
            }
            if (chapterBeanIIlLiL == null || chapterBeanIIlLiL.getVip() != 1 || balanceAdequateView == null) {
                Lil(balanceAdequateView, 8);
            } else {
                String fullContent = chapterBeanIIlLiL.getFullContent();
                chapterBeanIIlLiL.getBalanceGold();
                chapterBeanIIlLiL.getGold();
                if (fullContent == null || fullContent.equals("true")) {
                    Lil(balanceAdequateView, 8);
                } else {
                    Context context = this.f9178ill;
                    if (context instanceof ReadActivity) {
                        if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_CHAPTER_POINT_MISS) && RewardAdUtil.getInstance().isRewardAdReady()) {
                            balanceAdequateView.m8056il(true);
                            balanceAdequateView.m8053L11I(2, ((li1Ii1i) this.f9180.get(i)).f9640L11);
                        } else {
                            balanceAdequateView.m8056il(false);
                            balanceAdequateView.m8053L11I(3, ((li1Ii1i) this.f9180.get(i)).f9640L11);
                        }
                    }
                    balanceAdequateView.setVisibility(0);
                    balanceAdequateView.setData(chapterBeanIIlLiL);
                }
            }
        } else if (i2 == 1) {
            viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_loading, (ViewGroup) null);
            RelativeLayout relativeLayout2 = (RelativeLayout) viewInflate.findViewById(R$id.rl_loading);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_loading);
            ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
            relativeLayout2.setBackgroundColor(readSettingUtil.bgColorId());
            textView2.setTextColor(readSettingUtil.textColorId());
        } else if (i2 == 3) {
            viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_answer_horizontal, (ViewGroup) null);
            ((RelativeLayout) viewInflate.findViewById(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
            BookView bookView2 = (BookView) viewInflate.findViewById(R$id.bookView);
            AnswerView answerView = (AnswerView) viewInflate.findViewById(R$id.answerView);
            if (answerView == null) {
                viewInflate.setVisibility(8);
                return viewInflate;
            }
            ChapterBean chapterBeanIIlLiL2 = iILLL1.llliI().iIlLiL(((li1Ii1i) this.f9180.get(i)).f9640L11);
            if (chapterBeanIIlLiL2 == null) {
                viewInflate.setVisibility(8);
                return viewInflate;
            }
            if (bookView2 != null) {
                try {
                    answerView.m8050il(this.f9176L11.getNovelId() + "", chapterBeanIIlLiL2.getNovelChapterId() + "", chapterBeanIIlLiL2.questionId, li1ii1i.f28145iIilII1, li1ii1i.f9638ILLIi, chapterBeanIIlLiL2.rewardGold);
                    bookView2.m7874lliiI1(this.f9176L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                } catch (Exception e) {
                    LogUtil.INSTANCE.e(f27924LLL, e.getMessage());
                }
            }
        } else {
            if (i2 == 4) {
                viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_comment_horizontal, (ViewGroup) null);
                CommentView commentView = (CommentView) viewInflate.findViewById(R$id.commentView);
                ((RelativeLayout) viewInflate.findViewById(R$id.rl)).setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (commentView != null) {
                    BookView bookView3 = (BookView) viewInflate.findViewById(R$id.bookView);
                    if (bookView3 != null) {
                        try {
                            bookView3.m7874lliiI1(this.f9176L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                        } catch (Exception e2) {
                            LogUtil.INSTANCE.e(f27924LLL, e2.getMessage());
                        }
                    }
                    ChapterBean chapterBeanIIlLiL3 = iILLL1.llliI().iIlLiL(((li1Ii1i) this.f9180.get(i)).f9640L11);
                    if (chapterBeanIIlLiL3 != null && this.f9176L11 != null) {
                        commentView.m8065IiL(this.f9176L11.getNovelId() + "", chapterBeanIIlLiL3.getNovelChapterId() + "", li1ii1i.f28143i1, li1ii1i.f9647ili11, li1ii1i.f9641LIl, li1ii1i.f9650li11);
                    }
                }
                return viewInflate;
            }
            if (i2 == 5) {
                viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_book_over, (ViewGroup) null);
                ExposureLayout exposureLayout = (ExposureLayout) viewInflate.findViewById(R$id.exposureLayout);
                exposureLayout.setTimeLimit(2000);
                exposureLayout.setShowRatio(0.5f);
                exposureLayout.setExposureCallback(new I1I());
                final BookOverRecommend bookOverRecommend = (BookOverRecommend) viewInflate.findViewById(R$id.bookOverRecommend);
                TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_more_book);
                TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_over);
                final TextView textView5 = (TextView) viewInflate.findViewById(R$id.tv_recommend_for_u);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.iv_end);
                View viewFindViewById = viewInflate.findViewById(R$id.v_left_line);
                View viewFindViewById2 = viewInflate.findViewById(R$id.v_right_line);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.rl);
                ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
                viewInflate.setBackgroundColor(readSettingUtil2.bgColorId());
                linearLayout.setBackgroundColor(readSettingUtil2.bgColorId());
                imageView2.setImageResource(readSettingUtil2.endDrawableId());
                textView3.setTextColor(readSettingUtil2.endMoreBookTextColorId());
                textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f9178ill.getResources().getDrawable(readSettingUtil2.endMoreBookIconId()), (Drawable) null);
                viewFindViewById.setBackgroundColor(readSettingUtil2.endLineColorId());
                viewFindViewById2.setBackgroundColor(readSettingUtil2.endLineColorId());
                if (readSettingUtil2.isDay()) {
                    textView4.setTextColor(this.f9178ill.getResources().getColor(R$color.color333333));
                    textView5.setTextColor(this.f9178ill.getResources().getColor(R$color.color333333));
                } else {
                    textView4.setTextColor(this.f9178ill.getResources().getColor(2131099924));
                    textView5.setTextColor(this.f9178ill.getResources().getColor(2131099924));
                }
                bookOverRecommend.ILL();
                bookOverRecommend.f9557L11.notifyDataSetChanged();
                bookOverRecommend.m8061lLi1LL(this.f9176L11.getNovelId() + "");
                bookOverRecommend.setBookOverRecommendListener(new VerticalBookPageAdapter.BookOverRecommendListener() { // from class: com.novelah.page.read.ILL
                    @Override // com.novelah.page.read.VerticalBookPageAdapter.BookOverRecommendListener
                    public final void noData() {
                        BookPageAdapter.m7847lLi1LL(textView5, bookOverRecommend);
                    }
                });
                textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.Ll丨1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f9314ill.m7848ILl(view);
                    }
                });
            } else if (i2 == 6) {
                viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_ad_video_horizon, (ViewGroup) null);
                RelativeLayout relativeLayout3 = (RelativeLayout) viewInflate.findViewById(R$id.rl_root);
                BookView bookView4 = (BookView) viewInflate.findViewById(R$id.bookView);
                if (bookView4 != null) {
                    try {
                        bookView4.LLL(this.f9176L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i, null);
                    } catch (Exception unused3) {
                    }
                }
                HorizontalAdVideoView horizontalAdVideoView = (HorizontalAdVideoView) viewInflate.findViewById(R$id.adVideoView);
                relativeLayout3.setBackgroundColor(ReadSettingUtil.INSTANCE.bgColorId());
                if (iILLL1.llliI().iIlLiL(((li1Ii1i) this.f9180.get(i)).f9640L11) != null) {
                    horizontalAdVideoView.setData(((li1Ii1i) this.f9180.get(i)).f28144iI);
                }
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.lIi丨I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BookPageAdapter.I1I(view);
                    }
                });
            } else if (i2 != 7) {
                viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_ad, (ViewGroup) null);
                RelativeLayout relativeLayout4 = (RelativeLayout) viewInflate.findViewById(R$id.rl_ad);
                relativeLayout4.setVisibility(0);
                ReadSettingUtil readSettingUtil3 = ReadSettingUtil.INSTANCE;
                relativeLayout4.setBackgroundColor(readSettingUtil3.bgColorId());
                NativeAdView nativeAdView = (NativeAdView) viewInflate.findViewById(R$id.adContainer);
                TextView textView6 = (TextView) viewInflate.findViewById(R$id.tv_tips);
                textView6.setText(this.f9178ill.getString(R$string.vip_card_free) + ">");
                if (readSettingUtil3.isDay()) {
                    textView6.setTextColor(this.f9178ill.getResources().getColor(2131099813));
                } else {
                    textView6.setTextColor(this.f9178ill.getResources().getColor(2131099805));
                }
                BookView bookView5 = (BookView) viewInflate.findViewById(R$id.bookView);
                if (bookView5 != null) {
                    try {
                        bookView5.m7874lliiI1(this.f9176L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                    } catch (Exception e3) {
                        LogUtil.INSTANCE.e(f27924LLL, e3.getMessage());
                    }
                }
                if (ReadActivity.INSTANCE.getOpenAd()) {
                    nativeAdView.m8594lLi1LL();
                }
                textView6.setOnClickListener(new lLi1LL(li1ii1i));
            } else {
                viewInflate = LayoutInflater.from(this.f9178ill).inflate(R$layout.view_ad_mrec, (ViewGroup) null);
                RelativeLayout relativeLayout5 = (RelativeLayout) viewInflate.findViewById(R$id.rl_ad);
                relativeLayout5.setVisibility(0);
                ReadSettingUtil readSettingUtil4 = ReadSettingUtil.INSTANCE;
                relativeLayout5.setBackgroundColor(readSettingUtil4.bgColorId());
                LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R$id.adContainer);
                TextView textView7 = (TextView) viewInflate.findViewById(R$id.tv_tips);
                textView7.setText(this.f9178ill.getString(R$string.vip_card_free) + ">");
                if (readSettingUtil4.isDay()) {
                    textView7.setTextColor(this.f9178ill.getResources().getColor(2131099813));
                } else {
                    textView7.setTextColor(this.f9178ill.getResources().getColor(2131099805));
                }
                BookView bookView6 = (BookView) viewInflate.findViewById(R$id.bookView);
                if (bookView6 != null) {
                    try {
                        bookView6.m7874lliiI1(this.f9176L11, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                    } catch (Exception e4) {
                        LogUtil.INSTANCE.e(f27924LLL, e4.getMessage());
                    }
                }
                if (ReadActivity.INSTANCE.getOpenAd() && (showNativeAds = MrecAdByOneUtil.getInstance().getShowNativeAds(this.f9178ill, GoogleADConstant.NOVEL_UNITE_MREC)) != null) {
                    if (showNativeAds.getParent() != null) {
                        ((ViewGroup) showNativeAds.getParent()).removeView(showNativeAds);
                    }
                    linearLayout2.addView(showNativeAds);
                }
                textView7.setOnClickListener(new IL(li1ii1i));
            }
        }
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    public final /* synthetic */ void ILL(final View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        AdRewardLoadingDialog.INSTANCE.showDialong(this.f9178ill, GoogleADConstant.NOVEL_CHAPTER_BOTTOM_AD_FREE, ReadSettingUtil.INSTANCE.isDay(), new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.read.IL丨丨l
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                BookPageAdapter.Ilil(view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final /* synthetic */ void m7850lIiI(final ChapterBean chapterBean, View view) {
        if (!AbstractC3169il.I1I(view.getId()) && chapterBean != null && LoginUtil.INSTANCE.isLogin(this.f9178ill)) {
            LoadingDailog.show(this.f9178ill, 2131952574);
            JavaToKotlinNet.INSTANCE.rewardConfiguration(new RewardConfigurationReq(), new J2KCallBackWithT() { // from class: com.novelah.page.read.Lil
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f28013IL1Iii.m7849Ll1(chapterBean, (PointsConfiguration) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m7851il() {
        if (System.currentTimeMillis() < MMKVUtils.INSTANCE.getLong(SpKeyConstantKt.CHAPTER_BOTTOM_AD_FREE_ENDTIME, 0L)) {
            return true;
        }
        return false;
    }
}
