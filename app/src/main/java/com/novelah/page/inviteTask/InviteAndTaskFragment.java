package com.novelah.page.inviteTask;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.example.mvvm.base.BaseFragment;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.ILL;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.adapter.VP2Adapter;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.invite.InviteFragment;
import com.novelah.page.task.TaskCenterFragment;
import com.novelah.page.task.net.GetIncentiveGoldResp;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentInviteTaskLayoutBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgHomeBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LL1IL;
import com.novelah.util.LoginUtil;
import com.novelah.util.l1IIi1;
import com.novelah.widget.badgeview.QBadgeView;
import com.novelah.widget.dialog.AdNotAvailableDialog;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.AdViewRewardSuccessDialog;
import com.novelah.widget.dialog.BaseRewardDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.reward.RewardADConstant;
import com.ruite.ad.reward.RewardAdUtil;
import com.safedk.android.utils.Logger;
import com.thinkup.core.common.om.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0017\u0010\u0004R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\n0-j\b\u0012\u0004\u0012\u00020\n`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109¨\u0006<"}, d2 = {"Lcom/novelah/page/inviteTask/InviteAndTaskFragment;", "Lcom/example/mvvm/base/BaseFragment;", "Lcom/novelah/storyon/databinding/FragmentInviteTaskLayoutBinding;", "<init>", "()V", "", "initTitle", "initListener", "initObserver", "getAppTaskState", "", "adPositionCode", "initRewardAdUtil", "(Ljava/lang/String;)V", "resetRewardDate", "getIncentiveGold", "", "getLayoutRes", "()I", "initView", "reward", "onResume", "onVisible", "lazyInitData", "nextGold", "Ljava/lang/String;", "", "Landroidx/fragment/app/Fragment;", "fragments", "Ljava/util/List;", "Lcom/novelah/util/LL1IL;", "timeCount", "Lcom/novelah/util/LL1IL;", "", "creatTime", "J", "", "isCanClick", "Z", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "taskStateResponse", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "rewardInterface", "Lcom/novelah/widget/dialog/AdRewardLoadingDialog$RewardAdDismiss;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "goldlist", "Ljava/util/ArrayList;", "mRandomNum", "I", "mRewardGold", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "LiIL/IL1Iii;", "mCountbadgeview", "LiIL/IL1Iii;", "mBoxBadgeview", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InviteAndTaskFragment extends BaseFragment<FragmentInviteTaskLayoutBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int currentItemPos;
    private long creatTime;
    private boolean isCanClick;
    private iIL.IL1Iii mBoxBadgeview;
    private iIL.IL1Iii mCountbadgeview;
    private int mRandomNum;
    private int mRewardGold;
    private AdRewardLoadingDialog.RewardAdDismiss rewardInterface;
    private GetAppTaskStateResponse taskStateResponse;
    private LL1IL timeCount;
    private String nextGold = "0";
    private final List<Fragment> fragments = new ArrayList();
    private final ArrayList<String> goldlist = new ArrayList<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/novelah/page/inviteTask/InviteAndTaskFragment$Companion;", "", "<init>", "()V", "currentItemPos", "", "getPagePos", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getPagePos() {
            return InviteAndTaskFragment.currentItemPos;
        }
    }

    private final void initListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetRewardDate() {
        if (this.mRewardGold > 0) {
            Context context = getContext();
            int i = this.mRewardGold;
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            ILLIi.I1I(context, getString(R$string.claimed_coins, sb.toString()));
        }
        this.goldlist.clear();
        RewardADConstant.rewardADShowCount = 0;
        RewardADConstant.rewardADShowGold = 0;
        this.mRewardGold = 0;
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(GoogleADConstant.ACTIVE_TOP_REWARD);
        if (adListPositionResponse != null) {
            try {
                String nummin = adListPositionResponse.getNummin();
                String nummax = adListPositionResponse.getNummax();
                if (TextUtils.isEmpty(nummin) || TextUtils.isEmpty(nummax)) {
                    return;
                }
                Integer numValueOf = Integer.valueOf(nummin);
                Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                int iIntValue = numValueOf.intValue();
                Integer numValueOf2 = Integer.valueOf(nummax);
                Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                this.mRandomNum = l1IIi1.IL1Iii(iIntValue, numValueOf2.intValue());
            } catch (Exception unused) {
            }
        }
    }

    public static void safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(Fragment p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.example.mvvm.base.BaseFragment
    public int getLayoutRes() {
        return R$layout.fragment_invite_task_layout;
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
    }

    private final void initObserver() {
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil("INVITE_FRIEND_NUMBER", String.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment$initObserver$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                iIL.IL1Iii iL1Iii;
                String strM4426IL = Lil.m4426IL();
                if (strM4426IL == null || strM4426IL.length() == 0 || (iL1Iii = this.this$0.mBoxBadgeview) == null) {
                    return;
                }
                iL1Iii.IL1Iii(0);
            }
        });
        p2691lIii.IL1Iii.IL1Iii("TaskCenterNoAd").mo15763IL(this, new Observer() { // from class: com.novelah.page.inviteTask.l丨Li1LL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InviteAndTaskFragment.initObserver$lambda$11(this.f27882IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii("TaskCenterGETAPPSTATE").mo15763IL(this, new Observer() { // from class: com.novelah.page.inviteTask.iI丨LLL1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InviteAndTaskFragment.initObserver$lambda$12(this.f27881IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.INVITE_AND_TASK).mo15763IL(this, new Observer() { // from class: com.novelah.page.inviteTask.I丨iL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InviteAndTaskFragment.initObserver$lambda$13(this.f27880IL1Iii, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$13(InviteAndTaskFragment inviteAndTaskFragment, int i) {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        if (i == 0 || inviteAndTaskFragment.fragments.size() <= 1 || AppUtils.INSTANCE.getUserId().length() <= 0) {
            FragmentInviteTaskLayoutBinding binding = inviteAndTaskFragment.getBinding();
            if (binding == null || (viewPager2 = binding.f11457L11) == null) {
                return;
            }
            viewPager2.setCurrentItem(0);
            return;
        }
        FragmentInviteTaskLayoutBinding binding2 = inviteAndTaskFragment.getBinding();
        if (binding2 == null || (viewPager22 = binding2.f11457L11) == null) {
            return;
        }
        viewPager22.setCurrentItem(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initRewardAdUtil$lambda$14(InviteAndTaskFragment inviteAndTaskFragment, boolean z) {
        if (z) {
            inviteAndTaskFragment.reward();
        } else {
            inviteAndTaskFragment.resetRewardDate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTitle$lambda$2(InviteAndTaskFragment inviteAndTaskFragment, View view) {
        Context context;
        App.Companion companion = App.INSTANCE;
        companion.getFireBaseInstance().IL1Iii("Invite", companion.getAnalyticsBundle("invite_top_friend"));
        if (AbstractC3169il.ILil() || (context = inviteAndTaskFragment.getContext()) == null || !LoginUtil.INSTANCE.isLogin(context)) {
            return;
        }
        safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(inviteAndTaskFragment, H5Activity.INSTANCE.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_INVITEFRIEND)));
        iIL.IL1Iii iL1Iii = inviteAndTaskFragment.mCountbadgeview;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(0);
            HomeActivity.INSTANCE.setMFriendNum(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTitle$lambda$5(final InviteAndTaskFragment inviteAndTaskFragment, View view) {
        FragmentActivity activity;
        App.Companion companion = App.INSTANCE;
        companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("analy_todo"));
        LoginUtil loginUtil = LoginUtil.INSTANCE;
        Context contextRequireContext = inviteAndTaskFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (loginUtil.isLogin(contextRequireContext)) {
            if (!inviteAndTaskFragment.isCanClick || inviteAndTaskFragment.taskStateResponse == null) {
                if (inviteAndTaskFragment.taskStateResponse == null || (activity = inviteAndTaskFragment.getActivity()) == null) {
                    return;
                }
                IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(inviteAndTaskFragment.getContext());
                GetAppTaskStateResponse getAppTaskStateResponse = inviteAndTaskFragment.taskStateResponse;
                Intrinsics.checkNotNull(getAppTaskStateResponse);
                c0067IL1Iii.ILil(new AdViewRewardSuccessDialog(activity, getAppTaskStateResponse.getAdcolonyGold(), true)).show();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - inviteAndTaskFragment.creatTime;
            GetAppTaskStateResponse getAppTaskStateResponse2 = inviteAndTaskFragment.taskStateResponse;
            Intrinsics.checkNotNull(getAppTaskStateResponse2);
            if (jCurrentTimeMillis <= getAppTaskStateResponse2.ttlSecond * ((long) 1000)) {
                FragmentActivity activity2 = inviteAndTaskFragment.getActivity();
                if (activity2 != null) {
                    new IL1Iii.C0067IL1Iii(inviteAndTaskFragment.getContext()).ILil(new AdNotAvailableDialog(activity2)).show();
                    return;
                }
                return;
            }
            if (ADUtil.isShowAdViewByCode(GoogleADConstant.ACTIVE_TOP_REWARD)) {
                inviteAndTaskFragment.resetRewardDate();
                if (RewardAdUtil.getInstance().isRewardAdReady()) {
                    inviteAndTaskFragment.getIncentiveGold();
                } else {
                    RewardAdUtil.getInstance().loadRewardAd();
                }
                BaseRewardDialog.Companion companion2 = BaseRewardDialog.INSTANCE;
                Activity activityIL1Iii = com.blankj.utilcode.util.IL1Iii.IL1Iii();
                Intrinsics.checkNotNullExpressionValue(activityIL1Iii, "getTopActivity(...)");
                GetAppTaskStateResponse getAppTaskStateResponse3 = inviteAndTaskFragment.taskStateResponse;
                Intrinsics.checkNotNull(getAppTaskStateResponse3);
                String adcolonyGold = getAppTaskStateResponse3.getAdcolonyGold();
                Intrinsics.checkNotNullExpressionValue(adcolonyGold, "getAdcolonyGold(...)");
                companion2.showBaseRewardDialog(activityIL1Iii, false, false, false, null, BaseRewardDialog.taskClick, adcolonyGold, "", new BaseRewardDialog.RewardCallBack() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment$initTitle$2$1
                    @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
                    public void deal(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                    }

                    @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
                    public void play(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        this.this$0.reward();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reward$lambda$8(final InviteAndTaskFragment inviteAndTaskFragment) {
        try {
            if (inviteAndTaskFragment.taskStateResponse != null) {
                if (inviteAndTaskFragment.mRandomNum <= 0 || inviteAndTaskFragment.goldlist.size() <= 0) {
                    int i = inviteAndTaskFragment.mRewardGold;
                    GetAppTaskStateResponse getAppTaskStateResponse = inviteAndTaskFragment.taskStateResponse;
                    Intrinsics.checkNotNull(getAppTaskStateResponse);
                    Integer numValueOf = Integer.valueOf(getAppTaskStateResponse.getAdcolonyGold());
                    Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                    inviteAndTaskFragment.mRewardGold = i + numValueOf.intValue();
                    inviteAndTaskFragment.resetRewardDate();
                } else {
                    if (RewardADConstant.rewardADShowCount == 0) {
                        int i2 = inviteAndTaskFragment.mRewardGold;
                        GetAppTaskStateResponse getAppTaskStateResponse2 = inviteAndTaskFragment.taskStateResponse;
                        Intrinsics.checkNotNull(getAppTaskStateResponse2);
                        Integer numValueOf2 = Integer.valueOf(getAppTaskStateResponse2.getAdcolonyGold());
                        Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                        inviteAndTaskFragment.mRewardGold = i2 + numValueOf2.intValue();
                    } else {
                        inviteAndTaskFragment.mRewardGold += RewardADConstant.rewardADShowGold;
                        RewardADConstant.rewardADShowGold = 0;
                    }
                    int i3 = RewardADConstant.rewardADShowCount;
                    if (i3 >= inviteAndTaskFragment.mRandomNum || i3 >= inviteAndTaskFragment.goldlist.size()) {
                        inviteAndTaskFragment.resetRewardDate();
                    } else {
                        inviteAndTaskFragment.mHandler.postDelayed(new Runnable() { // from class: com.novelah.page.inviteTask.L丨1丨1丨I
                            @Override // java.lang.Runnable
                            public final void run() {
                                InviteAndTaskFragment.reward$lambda$8$lambda$7(this.f8880ill);
                            }
                        }, 500L);
                    }
                }
                if (RewardADConstant.rewardADShowCount == 0) {
                    String strM4426IL = Lil.m4426IL();
                    Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
                    strM4426IL.length();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String[]] */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        MagicIndicator magicIndicator;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new String[]{getResources().getString(R$string.invita_tab), getResources().getString(R$string.task_tabbar)};
        this.fragments.add(new InviteFragment());
        this.fragments.add(new TaskCenterFragment());
        FragmentInviteTaskLayoutBinding binding = getBinding();
        if (binding != null && (viewPager22 = binding.f11457L11) != null) {
            viewPager22.setAdapter(new VP2Adapter(this, this.fragments));
        }
        FragmentInviteTaskLayoutBinding binding2 = getBinding();
        if (binding2 != null && (viewPager2 = binding2.f11457L11) != null) {
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment.initView.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int state) {
                    MagicIndicator magicIndicator2;
                    FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                    if (fragmentInviteTaskLayoutBindingAccess$getBinding == null || (magicIndicator2 = fragmentInviteTaskLayoutBindingAccess$getBinding.f11459ill) == null) {
                        return;
                    }
                    magicIndicator2.IL1Iii(state);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    MagicIndicator magicIndicator2;
                    FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                    if (fragmentInviteTaskLayoutBindingAccess$getBinding == null || (magicIndicator2 = fragmentInviteTaskLayoutBindingAccess$getBinding.f11459ill) == null) {
                        return;
                    }
                    magicIndicator2.ILil(position, positionOffset, positionOffsetPixels);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int position) {
                    MagicIndicator magicIndicator2;
                    FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                    if (fragmentInviteTaskLayoutBindingAccess$getBinding != null && (magicIndicator2 = fragmentInviteTaskLayoutBindingAccess$getBinding.f11459ill) != null) {
                        magicIndicator2.I1I(position);
                    }
                    InviteAndTaskFragment.currentItemPos = position;
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.INVITE_AND_TASK_CHANGE, Integer.class).I1I(Integer.valueOf(position));
                }
            });
        }
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(new InviteAndTaskFragment$initView$navigatorAdapter$1(objectRef, this));
        FragmentInviteTaskLayoutBinding binding3 = getBinding();
        if (binding3 != null && (magicIndicator = binding3.f11459ill) != null) {
            magicIndicator.setNavigator(commonNavigator);
        }
        initTitle();
        initListener();
        initObserver();
        initRewardAdUtil(GoogleADConstant.ACTIVE_TOP_REWARD);
    }

    public static final /* synthetic */ FragmentInviteTaskLayoutBinding access$getBinding(InviteAndTaskFragment inviteAndTaskFragment) {
        return inviteAndTaskFragment.getBinding();
    }

    private final void getAppTaskState() {
        if (!ILL.IL1Iii(getContext())) {
            ILLIi.ILil(getContext(), R$string.net_no_networks_found);
        } else {
            JavaToKotlinNet.INSTANCE.getAppTaskState(new J2KCallBackWithT<GetAppTaskStateResponse>() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment.getAppTaskState.1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(GetAppTaskStateResponse resp) {
                    UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding;
                    RelativeLayout relativeLayout;
                    UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding2;
                    TextView textView;
                    LL1IL ll1il;
                    LL1IL ll1il2;
                    UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding3;
                    RelativeLayout relativeLayout2;
                    UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding4;
                    RelativeLayout relativeLayout3;
                    InviteAndTaskFragment.this.taskStateResponse = resp;
                    if (InviteAndTaskFragment.this.taskStateResponse == null) {
                        FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                        if (fragmentInviteTaskLayoutBindingAccess$getBinding != null && (uicompTitleBarWhiteBgHomeBinding4 = fragmentInviteTaskLayoutBindingAccess$getBinding.f11460) != null && (relativeLayout3 = uicompTitleBarWhiteBgHomeBinding4.f12652IIiI) != null) {
                            relativeLayout3.setVisibility(8);
                        }
                        ILLIi.ILil(InviteAndTaskFragment.this.getContext(), R$string.net_request_failure);
                        return;
                    }
                    InviteAndTaskFragment.this.creatTime = System.currentTimeMillis();
                    GetAppTaskStateResponse getAppTaskStateResponse = InviteAndTaskFragment.this.taskStateResponse;
                    if (!Intrinsics.areEqual("1", getAppTaskStateResponse != null ? getAppTaskStateResponse.getAdcolonyFlag() : null)) {
                        InviteAndTaskFragment.this.isCanClick = false;
                        FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding2 = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                        if (fragmentInviteTaskLayoutBindingAccess$getBinding2 == null || (uicompTitleBarWhiteBgHomeBinding = fragmentInviteTaskLayoutBindingAccess$getBinding2.f11460) == null || (relativeLayout = uicompTitleBarWhiteBgHomeBinding.f12652IIiI) == null) {
                            return;
                        }
                        relativeLayout.setVisibility(8);
                        return;
                    }
                    FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding3 = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                    if (fragmentInviteTaskLayoutBindingAccess$getBinding3 != null && (uicompTitleBarWhiteBgHomeBinding3 = fragmentInviteTaskLayoutBindingAccess$getBinding3.f11460) != null && (relativeLayout2 = uicompTitleBarWhiteBgHomeBinding3.f12652IIiI) != null) {
                        relativeLayout2.setVisibility(0);
                    }
                    if (InviteAndTaskFragment.this.timeCount != null && (ll1il2 = InviteAndTaskFragment.this.timeCount) != null) {
                        ll1il2.onFinish();
                    }
                    InviteAndTaskFragment inviteAndTaskFragment = InviteAndTaskFragment.this;
                    GetAppTaskStateResponse getAppTaskStateResponse2 = InviteAndTaskFragment.this.taskStateResponse;
                    Intrinsics.checkNotNull(getAppTaskStateResponse2);
                    String ttl = getAppTaskStateResponse2.getTtl();
                    Intrinsics.checkNotNullExpressionValue(ttl, "getTtl(...)");
                    long j = Long.parseLong(ttl) * ((long) 1000);
                    final InviteAndTaskFragment inviteAndTaskFragment2 = InviteAndTaskFragment.this;
                    inviteAndTaskFragment.timeCount = new LL1IL(j, 1000L, new LL1IL.IL1Iii() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment$getAppTaskState$1$backT$1
                        @Override // com.novelah.util.LL1IL.IL1Iii
                        public void finish() {
                            FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding4;
                            UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding5;
                            TextView textView2;
                            if (inviteAndTaskFragment2.taskStateResponse != null && (fragmentInviteTaskLayoutBindingAccess$getBinding4 = InviteAndTaskFragment.access$getBinding(inviteAndTaskFragment2)) != null && (uicompTitleBarWhiteBgHomeBinding5 = fragmentInviteTaskLayoutBindingAccess$getBinding4.f11460) != null && (textView2 = uicompTitleBarWhiteBgHomeBinding5.f12651I1L11L) != null) {
                                GetAppTaskStateResponse getAppTaskStateResponse3 = inviteAndTaskFragment2.taskStateResponse;
                                Intrinsics.checkNotNull(getAppTaskStateResponse3);
                                textView2.setText("+" + getAppTaskStateResponse3.getAdcolonyGold());
                            }
                            inviteAndTaskFragment2.isCanClick = true;
                        }

                        @Override // com.novelah.util.LL1IL.IL1Iii
                        public void everySecond(long millisUntilFinished) {
                            String str;
                            UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding5;
                            TextView textView2;
                            if (millisUntilFinished < 60000) {
                                long j2 = (millisUntilFinished % ((long) 60000)) / ((long) 1000);
                                if (j2 < 10) {
                                    str = "00:0" + j2;
                                } else {
                                    str = "00:" + j2;
                                }
                            } else if (60000 <= millisUntilFinished && millisUntilFinished < n.m) {
                                long j3 = 60000;
                                long j4 = (millisUntilFinished % j3) / ((long) 1000);
                                if (j4 < 10) {
                                    str = ((millisUntilFinished % ((long) 3600000)) / j3) + ":0" + j4;
                                } else {
                                    str = ((millisUntilFinished % ((long) 3600000)) / j3) + ":" + j4;
                                }
                            } else {
                                str = "";
                            }
                            FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding4 = InviteAndTaskFragment.access$getBinding(inviteAndTaskFragment2);
                            if (fragmentInviteTaskLayoutBindingAccess$getBinding4 != null && (uicompTitleBarWhiteBgHomeBinding5 = fragmentInviteTaskLayoutBindingAccess$getBinding4.f11460) != null && (textView2 = uicompTitleBarWhiteBgHomeBinding5.f12651I1L11L) != null) {
                                textView2.setText(str);
                            }
                            inviteAndTaskFragment2.isCanClick = false;
                        }
                    });
                    GetAppTaskStateResponse getAppTaskStateResponse3 = InviteAndTaskFragment.this.taskStateResponse;
                    Intrinsics.checkNotNull(getAppTaskStateResponse3);
                    if (Intrinsics.areEqual("1", getAppTaskStateResponse3.getIsViewTime())) {
                        InviteAndTaskFragment.this.isCanClick = false;
                        LL1IL ll1il3 = InviteAndTaskFragment.this.timeCount;
                        if (ll1il3 != null) {
                            ll1il3.start();
                            return;
                        }
                        return;
                    }
                    InviteAndTaskFragment.this.isCanClick = true;
                    if (InviteAndTaskFragment.this.timeCount != null && (ll1il = InviteAndTaskFragment.this.timeCount) != null) {
                        ll1il.onFinish();
                    }
                    FragmentInviteTaskLayoutBinding fragmentInviteTaskLayoutBindingAccess$getBinding4 = InviteAndTaskFragment.access$getBinding(InviteAndTaskFragment.this);
                    if (fragmentInviteTaskLayoutBindingAccess$getBinding4 == null || (uicompTitleBarWhiteBgHomeBinding2 = fragmentInviteTaskLayoutBindingAccess$getBinding4.f11460) == null || (textView = uicompTitleBarWhiteBgHomeBinding2.f12651I1L11L) == null) {
                        return;
                    }
                    GetAppTaskStateResponse getAppTaskStateResponse4 = InviteAndTaskFragment.this.taskStateResponse;
                    Intrinsics.checkNotNull(getAppTaskStateResponse4);
                    textView.setText("+" + getAppTaskStateResponse4.getAdcolonyGold());
                }
            });
        }
    }

    private final void getIncentiveGold() {
        if (!ILL.IL1Iii(getContext())) {
            ILLIi.ILil(getContext(), R$string.net_no_networks_found);
        } else {
            JavaToKotlinNet.INSTANCE.getIncentiveGold(new J2KCallBackWithT<GetIncentiveGoldResp>() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment.getIncentiveGold.1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(GetIncentiveGoldResp resp) {
                    List listEmptyList;
                    if (resp == null || TextUtils.isEmpty(resp.incentiveGolds)) {
                        return;
                    }
                    String incentiveGolds = resp.incentiveGolds;
                    Intrinsics.checkNotNullExpressionValue(incentiveGolds, "incentiveGolds");
                    List<String> listSplit = new Regex(",").split(incentiveGolds, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                    if (strArr != null) {
                        if (strArr.length == 0) {
                            return;
                        }
                        InviteAndTaskFragment.this.goldlist.addAll(CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
                        if (InviteAndTaskFragment.this.mRandomNum > InviteAndTaskFragment.this.goldlist.size()) {
                            InviteAndTaskFragment inviteAndTaskFragment = InviteAndTaskFragment.this;
                            inviteAndTaskFragment.mRandomNum = inviteAndTaskFragment.goldlist.size();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$11(InviteAndTaskFragment inviteAndTaskFragment, Object obj) {
        FragmentActivity activity;
        if (inviteAndTaskFragment.getActivity() != null && inviteAndTaskFragment.getContext() != null && (activity = inviteAndTaskFragment.getActivity()) != null) {
            new IL1Iii.C0067IL1Iii(inviteAndTaskFragment.getContext()).ILil(new AdNotAvailableDialog(activity)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserver$lambda$12(InviteAndTaskFragment inviteAndTaskFragment, Object obj) {
        if (inviteAndTaskFragment.getActivity() != null && inviteAndTaskFragment.getContext() != null) {
            inviteAndTaskFragment.getAppTaskState();
        }
    }

    private final void initRewardAdUtil(String adPositionCode) {
        if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
            return;
        }
        this.rewardInterface = new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.inviteTask.I丨L
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                InviteAndTaskFragment.initRewardAdUtil$lambda$14(this.f27879IL1Iii, z);
            }
        };
        RewardAdUtil.getInstance().loadRewardAd();
    }

    private final void initTitle() {
        ImageView imageView;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding;
        RelativeLayout relativeLayout;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding2;
        RelativeLayout relativeLayout2;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding3;
        ImageView imageView2;
        int i;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding4;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding5;
        ImageView imageView3;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding6;
        ImageView imageView4;
        FragmentInviteTaskLayoutBinding binding = getBinding();
        if (binding != null && (uicompTitleBarWhiteBgHomeBinding6 = binding.f11460) != null && (imageView4 = uicompTitleBarWhiteBgHomeBinding6.f12654L11) != null) {
            imageView4.setImageResource(R$drawable.icon_friend);
        }
        FragmentInviteTaskLayoutBinding binding2 = getBinding();
        int i2 = 0;
        if (binding2 != null && (uicompTitleBarWhiteBgHomeBinding5 = binding2.f11460) != null && (imageView3 = uicompTitleBarWhiteBgHomeBinding5.f12654L11) != null) {
            imageView3.setVisibility(0);
        }
        QBadgeView qBadgeView = new QBadgeView(getActivity());
        FragmentInviteTaskLayoutBinding binding3 = getBinding();
        MagicIndicator magicIndicator = null;
        if (binding3 != null && (uicompTitleBarWhiteBgHomeBinding4 = binding3.f11460) != null) {
            imageView = uicompTitleBarWhiteBgHomeBinding4.f12654L11;
        } else {
            imageView = null;
        }
        iIL.IL1Iii iL1IiiILil = qBadgeView.Ilil(imageView).ILil(5.0f, 2.0f, true);
        this.mCountbadgeview = iL1IiiILil;
        if (iL1IiiILil != null) {
            if (HomeActivity.INSTANCE.getMFriendNum() > 0) {
                i = -1;
            } else {
                i = 0;
            }
            iL1IiiILil.IL1Iii(i);
        }
        QBadgeView qBadgeView2 = new QBadgeView(getActivity());
        FragmentInviteTaskLayoutBinding binding4 = getBinding();
        if (binding4 != null) {
            magicIndicator = binding4.f11459ill;
        }
        iIL.IL1Iii iL1IiiILil2 = qBadgeView2.Ilil(magicIndicator).I1I(8388659).ILil(10.0f, 0.0f, true);
        this.mBoxBadgeview = iL1IiiILil2;
        if (iL1IiiILil2 != null) {
            if (Intrinsics.areEqual("1", HomeActivity.INSTANCE.isShowRedHot())) {
                i2 = -1;
            }
            iL1IiiILil2.IL1Iii(i2);
        }
        FragmentInviteTaskLayoutBinding binding5 = getBinding();
        if (binding5 != null && (uicompTitleBarWhiteBgHomeBinding3 = binding5.f11460) != null && (imageView2 = uicompTitleBarWhiteBgHomeBinding3.f12654L11) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.inviteTask.ILil
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InviteAndTaskFragment.initTitle$lambda$2(this.f8879ill, view);
                }
            });
        }
        FragmentInviteTaskLayoutBinding binding6 = getBinding();
        if (binding6 != null && (uicompTitleBarWhiteBgHomeBinding2 = binding6.f11460) != null && (relativeLayout2 = uicompTitleBarWhiteBgHomeBinding2.f12652IIiI) != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.inviteTask.I1I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InviteAndTaskFragment.initTitle$lambda$5(this.f8877ill, view);
                }
            });
        }
        FragmentInviteTaskLayoutBinding binding7 = getBinding();
        if (binding7 != null && (uicompTitleBarWhiteBgHomeBinding = binding7.f11460) != null && (relativeLayout = uicompTitleBarWhiteBgHomeBinding.f12652IIiI) != null) {
            relativeLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reward$lambda$8$lambda$7(final InviteAndTaskFragment inviteAndTaskFragment) {
        FragmentActivity activity;
        String adcolonyGold;
        FragmentActivity activity2 = inviteAndTaskFragment.getActivity();
        if ((activity2 != null && activity2.isDestroyed()) || (((activity = inviteAndTaskFragment.getActivity()) != null && activity.isFinishing()) || inviteAndTaskFragment.taskStateResponse == null)) {
            RewardADConstant.rewardADShowCount = 0;
            RewardADConstant.rewardADShowGold = 0;
            return;
        }
        if (RewardADConstant.rewardADShowCount >= inviteAndTaskFragment.goldlist.size()) {
            inviteAndTaskFragment.resetRewardDate();
            return;
        }
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.ACTIVE_TOP_REWARD)) {
            inviteAndTaskFragment.nextGold = "0";
            int i = RewardADConstant.rewardADShowCount;
            if (i > 0) {
                adcolonyGold = inviteAndTaskFragment.goldlist.get(i - 1);
                inviteAndTaskFragment.nextGold = inviteAndTaskFragment.goldlist.get(RewardADConstant.rewardADShowCount);
            } else {
                GetAppTaskStateResponse getAppTaskStateResponse = inviteAndTaskFragment.taskStateResponse;
                Intrinsics.checkNotNull(getAppTaskStateResponse);
                adcolonyGold = getAppTaskStateResponse.getAdcolonyGold();
                inviteAndTaskFragment.nextGold = inviteAndTaskFragment.goldlist.get(0);
            }
            String str = adcolonyGold;
            final Context context = inviteAndTaskFragment.getContext();
            if (context != null) {
                BaseRewardDialog.INSTANCE.showBaseRewardDialog(context, true, false, false, null, BaseRewardDialog.taskReward, str, inviteAndTaskFragment.nextGold, new BaseRewardDialog.RewardCallBack() { // from class: com.novelah.page.inviteTask.InviteAndTaskFragment$reward$1$1$1$1
                    @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
                    public void deal(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        this.this$0.resetRewardDate();
                    }

                    @Override // com.novelah.widget.dialog.BaseRewardDialog.RewardCallBack
                    public void play(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        if (!RewardAdUtil.getInstance().isRewardAdReady(GoogleADConstant.ACTIVE_TOP_REWARD)) {
                            this.this$0.resetRewardDate();
                            return;
                        }
                        RewardADConstant.rewardADShowCount++;
                        RewardADConstant.rewardADShowGold = Integer.valueOf(this.this$0.nextGold).intValue();
                        AdRewardLoadingDialog.INSTANCE.showDialong(context, GoogleADConstant.ACTIVE_TOP_REWARD, true, this.this$0.rewardInterface);
                    }
                });
                return;
            }
            return;
        }
        inviteAndTaskFragment.resetRewardDate();
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        int i;
        super.onResume();
        getAppTaskState();
        iIL.IL1Iii iL1Iii = this.mCountbadgeview;
        int i2 = 0;
        if (iL1Iii != null) {
            if (HomeActivity.INSTANCE.getMFriendNum() > 0) {
                i = -1;
            } else {
                i = 0;
            }
            iL1Iii.IL1Iii(i);
        }
        iIL.IL1Iii iL1Iii2 = this.mBoxBadgeview;
        if (iL1Iii2 != null) {
            if (Intrinsics.areEqual("1", HomeActivity.INSTANCE.isShowRedHot())) {
                i2 = -1;
            }
            iL1Iii2.IL1Iii(i2);
        }
    }

    @Override // com.example.mvvm.base.BaseFragment
    public void onVisible() {
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        ViewPager2 viewPager23;
        super.onVisible();
        String userId = AppUtils.INSTANCE.getUserId();
        if (userId != null && userId.length() != 0) {
            FragmentInviteTaskLayoutBinding binding = getBinding();
            if (binding != null && (viewPager23 = binding.f11457L11) != null) {
                viewPager23.setUserInputEnabled(true);
                return;
            }
            return;
        }
        FragmentInviteTaskLayoutBinding binding2 = getBinding();
        if (binding2 != null && (viewPager22 = binding2.f11457L11) != null) {
            viewPager22.setCurrentItem(0);
        }
        FragmentInviteTaskLayoutBinding binding3 = getBinding();
        if (binding3 != null && (viewPager2 = binding3.f11457L11) != null) {
            viewPager2.setUserInputEnabled(false);
        }
    }

    public final void reward() {
        FragmentActivity activity;
        FragmentActivity activity2;
        if (getActivity() != null && getContext() != null && (activity = getActivity()) != null && !activity.isDestroyed() && (activity2 = getActivity()) != null && !activity2.isFinishing()) {
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.runOnUiThread(new Runnable() { // from class: com.novelah.page.inviteTask.IL1Iii
                    @Override // java.lang.Runnable
                    public final void run() {
                        InviteAndTaskFragment.reward$lambda$8(this.f8878ill);
                    }
                });
                return;
            }
            return;
        }
        RewardADConstant.rewardADShowCount = 0;
        RewardADConstant.rewardADShowGold = 0;
    }
}
