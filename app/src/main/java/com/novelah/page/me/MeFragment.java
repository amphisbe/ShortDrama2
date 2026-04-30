package com.novelah.page.me;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.sdk.AppLovinCmpError;
import com.bumptech.glide.IiL;
import com.drake.brv.BindingAdapter;
import com.drake.brv.PageRefreshLayout;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.example.mvvm.base.BaseRecyclerViewModelFragment;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.dialog.VipOfferDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.key.PurchaseConstant;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.net.response.GetUserIsRewardWaitReceiveResp;
import com.novelah.net.response.InteractiveTask;
import com.novelah.net.response.NoticePageListRes;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.history.ViewHistoryActivity;
import com.novelah.page.me.SettingActivity;
import com.novelah.page.message.MessageAndNoticeActivity;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FragmentMeBinding;
import com.novelah.storyon.databinding.UicompTitleBarWhiteBgHomeBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AdJustUtil;
import com.novelah.util.EventUtils;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.badgeview.QBadgeView;
import com.paradoxie.autoscrolltextview.VerticalTextview;
import com.robinhood.ticker.TickerView;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.banner.BannerADUtil;
import com.ruite.ad.mrec.MrecByViewADUtil;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0014¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0014¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0016R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\b0Gj\b\u0012\u0004\u0012\u00020\b`H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006X"}, d2 = {"Lcom/novelah/page/me/MeFragment;", "Lcom/example/mvvm/base/BaseRecyclerViewModelFragment;", "Lcom/novelah/page/me/MeVM;", "Lcom/novelah/storyon/databinding/FragmentMeBinding;", "<init>", "()V", "", "initAnmin", "", "code", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "itemBean", "JuanBingOnClick", "(Ljava/lang/String;Lcom/novelah/net/response/GetMyPageMenuItemBean;)V", "adPositionCode", "initAd", "(Ljava/lang/String;)V", "initMrecAd", "logoutUser", "Lcom/example/mvvm/baseNet/UserInfo;", "userInfo", "dealUserInfo", "(Lcom/example/mvvm/baseNet/UserInfo;)V", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "response", "showTaskIcon", "(Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;)V", "", "Lcom/novelah/net/response/InteractiveTask;", "inviteShareConfigs", "", "getWeightConfigId", "(Ljava/util/List;)Ljava/lang/Integer;", "getLayoutRes", "()I", "initView", "lazyInitData", "observe", "onDestroy", "onPause", "onStop", "onResume", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "Lcom/drake/brv/PageRefreshLayout;", "getPageRefreshLayout", "()Lcom/drake/brv/PageRefreshLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycleView", "()Landroidx/recyclerview/widget/RecyclerView;", "", "EXCHANGE", "J", "LiIL/IL1Iii;", "mVersionbadgeview", "LiIL/IL1Iii;", "getMVersionbadgeview", "()LiIL/IL1Iii;", "setMVersionbadgeview", "(LiIL/IL1Iii;)V", "Lcom/example/mvvm/baseNet/UserInfo;", "getUserInfo", "()Lcom/example/mvvm/baseNet/UserInfo;", "setUserInfo", "Lcom/ruite/ad/banner/BannerADUtil;", "bannerADUtil", "Lcom/ruite/ad/banner/BannerADUtil;", "Lcom/ruite/ad/mrec/MrecByViewADUtil;", "mrecADUtil", "Lcom/ruite/ad/mrec/MrecByViewADUtil;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "noticeStringList", "Ljava/util/ArrayList;", "Landroid/animation/ObjectAnimator;", "objectAnimation", "Landroid/animation/ObjectAnimator;", "mUserIsRewardWaitReceiveResp", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "taskIconRunnable", "Ljava/lang/Runnable;", "interactiveTaskItem", "Lcom/novelah/net/response/InteractiveTask;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeFragment.kt\ncom/novelah/page/me/MeFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 BindingAdapter.kt\ncom/drake/brv/BindingAdapter\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,930:1\n257#2,2:931\n257#2,2:933\n257#2,2:935\n257#2,2:946\n257#2,2:948\n257#2,2:956\n257#2,2:958\n257#2,2:960\n257#2,2:962\n257#2,2:964\n257#2,2:966\n19#3,4:937\n19#3,4:941\n1#4:945\n243#5,6:950\n243#5,6:968\n1863#6,2:974\n*S KotlinDebug\n*F\n+ 1 MeFragment.kt\ncom/novelah/page/me/MeFragment\n*L\n155#1:931,2\n157#1:933,2\n159#1:935,2\n700#1:946,2\n701#1:948,2\n219#1:956,2\n231#1:958,2\n234#1:960,2\n240#1:962,2\n246#1:964,2\n251#1:966,2\n586#1:937,4\n592#1:941,4\n187#1:950,6\n213#1:968,6\n558#1:974,2\n*E\n"})
public final class MeFragment extends BaseRecyclerViewModelFragment<MeVM, FragmentMeBinding> {

    @Nullable
    private BannerADUtil bannerADUtil;

    @Nullable
    private InteractiveTask interactiveTaskItem;

    @Nullable
    private GetUserIsRewardWaitReceiveResp mUserIsRewardWaitReceiveResp;

    @Nullable
    private iIL.IL1Iii mVersionbadgeview;

    @Nullable
    private MrecByViewADUtil mrecADUtil;

    @Nullable
    private ObjectAnimator objectAnimation;

    @Nullable
    private UserInfo userInfo;
    private final long EXCHANGE = 10000000;

    @NotNull
    private final ArrayList<String> noticeStringList = new ArrayList<>();

    @NotNull
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    @NotNull
    private Runnable taskIconRunnable = new Runnable() { // from class: com.novelah.page.me.L丨lLLL
        @Override // java.lang.Runnable
        public final void run() {
            MeFragment.taskIconRunnable$lambda$0(this.f8954ill);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$36$lambda$35$lambda$34$lambda$33(AppLovinCmpError appLovinCmpError) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void logoutUser() {
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        TickerView tickerView;
        ImageView imageView2;
        ImageView imageView3;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        RelativeLayout relativeLayout;
        TextView textView7;
        RelativeLayout relativeLayout2;
        RelativeLayout relativeLayout3;
        CircleImageView circleImageView;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        try {
            this.userInfo = null;
            FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding != null && (linearLayout2 = fragmentMeBinding.f28552iIilII1) != null) {
                linearLayout2.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding2 != null && (linearLayout = fragmentMeBinding2.f28550i1) != null) {
                linearLayout.setVisibility(8);
            }
            FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding3 != null && (circleImageView = fragmentMeBinding3.f11478ill) != null) {
                FragmentActivity activity = getActivity();
                circleImageView.setImageDrawable(activity != null ? ContextCompat.getDrawable(activity, R$drawable.default_photo_night) : null);
            }
            FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding4 != null && (relativeLayout3 = fragmentMeBinding4.f11475iILilI) != null) {
                relativeLayout3.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding5 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding5 != null && (relativeLayout2 = fragmentMeBinding5.f11475iILilI) != null) {
                relativeLayout2.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding6 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding6 != null && (textView7 = fragmentMeBinding6.f11474iIl1il) != null) {
                textView7.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding7 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding7 != null && (relativeLayout = fragmentMeBinding7.f11475iILilI) != null) {
                relativeLayout.setBackgroundResource(R$drawable.bg_read_new);
            }
            FragmentMeBinding fragmentMeBinding8 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding8 != null && (textView6 = fragmentMeBinding8.f11474iIl1il) != null) {
                textView6.setText(R$string.benefits);
            }
            FragmentMeBinding fragmentMeBinding9 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding9 != null && (textView5 = fragmentMeBinding9.f11474iIl1il) != null) {
                textView5.setTextColor(Color.parseColor("#784D2A"));
            }
            FragmentMeBinding fragmentMeBinding10 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding10 != null && (textView4 = fragmentMeBinding10.f11483i11LL) != null) {
                textView4.setTextColor(Color.parseColor("#ffffff"));
            }
            FragmentMeBinding fragmentMeBinding11 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding11 != null && (textView3 = fragmentMeBinding11.f11483i11LL) != null) {
                textView3.setBackgroundResource(R$drawable.bg_home_get);
            }
            FragmentMeBinding fragmentMeBinding12 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding12 != null && (imageView3 = fragmentMeBinding12.f11469L11) != null) {
                imageView3.setImageResource(R$drawable.ic_vip);
            }
            FragmentMeBinding fragmentMeBinding13 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding13 != null && (imageView2 = fragmentMeBinding13.f28547LLL) != null) {
                imageView2.setVisibility(8);
            }
            FragmentMeBinding fragmentMeBinding14 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding14 != null && (tickerView = fragmentMeBinding14.f28543I1) != null) {
                tickerView.setText("0");
            }
            FragmentMeBinding fragmentMeBinding15 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding15 != null && (textView2 = fragmentMeBinding15.f28554l1Lll) != null) {
                textView2.setText("0");
            }
            FragmentMeBinding fragmentMeBinding16 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding16 != null && (textView = fragmentMeBinding16.f28555lL) != null) {
                textView.setText("0");
            }
            FragmentMeBinding fragmentMeBinding17 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding17 != null && (uicompTitleBarWhiteBgHomeBinding = fragmentMeBinding17.f11482i11i) != null && (imageView = uicompTitleBarWhiteBgHomeBinding.f12655LlIl) != null) {
                imageView.setImageResource(R$drawable.icon_notice);
            }
            com.example.mvvm.utils.Lil.m4430lLi1LL(App.INSTANCE.getInstance());
        } catch (Exception unused) {
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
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
        return R$layout.fragment_me;
    }

    private final void JuanBingOnClick(String code, GetMyPageMenuItemBean itemBean) {
        Context context;
        if (code == null || itemBean == null) {
            return;
        }
        int iHashCode = code.hashCode();
        if (iHashCode == -1452224451) {
            if (!code.equals(GoogleADConstant.MY_WITHDRAW) || (context = getContext()) == null) {
                return;
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, com.novelah.util.llliI.I1I(getContext()));
            return;
        }
        if (iHashCode == -1172106053) {
            if (code.equals(GoogleADConstant.MY_ENTERINVITECODE)) {
                Context context2 = getContext();
                safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(this, context2 != null ? H5Activity.INSTANCE.getIntent(context2, itemBean.getLinkurl(), itemBean.getMenutype()) : null);
                return;
            }
            return;
        }
        if (iHashCode == -117160281 && code.equals(GoogleADConstant.MY_POINTSRECORD)) {
            Context context3 = getContext();
            safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(this, context3 != null ? H5Activity.INSTANCE.getIntent(context3, itemBean.getLinkurl(), MainConstant.APP_H5_SHOURUMINGXI) : null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dealUserInfo(UserInfo userInfo) {
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        RelativeLayout relativeLayout;
        TextView textView5;
        RelativeLayout relativeLayout2;
        TextView textView6;
        Context context;
        FragmentMeBinding fragmentMeBinding;
        CircleImageView circleImageView;
        TickerView tickerView;
        TextView textView7;
        TextView textView8;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding;
        ImageView imageView3;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        TextView textView12;
        ImageView imageView4;
        ImageView imageView5;
        TextView textView13;
        TextView textView14;
        TextView textView15;
        RelativeLayout relativeLayout3;
        TextView textView16;
        ImageView imageView6;
        ImageView imageView7;
        TextView textView17;
        TextView textView18;
        TextView textView19;
        RelativeLayout relativeLayout4;
        TextView textView20;
        TextView textView21;
        RelativeLayout relativeLayout5;
        TextView textView22;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        String restrictstate;
        String isshowrestrictpage;
        if (userInfo != null && (restrictstate = userInfo.getRestrictstate()) != null) {
            if (!Intrinsics.areEqual(restrictstate, "-1") && !Intrinsics.areEqual(restrictstate, "0")) {
                restrictstate = null;
            }
            if (restrictstate != null && (isshowrestrictpage = userInfo.getIsshowrestrictpage()) != null) {
                if (!Intrinsics.areEqual(isshowrestrictpage, "1")) {
                    isshowrestrictpage = null;
                }
                if (isshowrestrictpage != null) {
                    Context context2 = getContext();
                    if (context2 != null) {
                        LoginUtil.INSTANCE.logout(context2);
                    }
                    ((MeVM) getMViewModel()).getVmUserInfo().setValue(null);
                    return;
                }
            }
        }
        FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding2 != null && (linearLayout2 = fragmentMeBinding2.f28552iIilII1) != null) {
            linearLayout2.setVisibility(8);
        }
        FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding3 != null && (linearLayout = fragmentMeBinding3.f28550i1) != null) {
            linearLayout.setVisibility(0);
        }
        FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding4 != null && (textView22 = fragmentMeBinding4.f28546LI11) != null) {
            textView22.setText(userInfo.getNickname());
        }
        if (userInfo.getWhetherShow() == 1) {
            FragmentMeBinding fragmentMeBinding5 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding5 != null && (relativeLayout5 = fragmentMeBinding5.f11475iILilI) != null) {
                relativeLayout5.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding6 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding6 != null && (textView21 = fragmentMeBinding6.f11474iIl1il) != null) {
                textView21.setVisibility(0);
            }
            if (getContext() != null) {
                if (userInfo.getMaturity() == 0) {
                    FragmentMeBinding fragmentMeBinding7 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding7 != null && (textView20 = fragmentMeBinding7.f11474iIl1il) != null) {
                        String effectiveTime = userInfo.getEffectiveTime();
                        Context context3 = getContext();
                        textView20.setText(effectiveTime + " " + (context3 != null ? context3.getString(R$string.expired1) : null));
                    }
                    FragmentMeBinding fragmentMeBinding8 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding8 != null && (relativeLayout4 = fragmentMeBinding8.f11475iILilI) != null) {
                        relativeLayout4.setBackgroundResource(R$drawable.bg_read_new2);
                    }
                    FragmentMeBinding fragmentMeBinding9 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding9 != null && (textView19 = fragmentMeBinding9.f11474iIl1il) != null) {
                        textView19.setTextColor(Color.parseColor("#5B554F"));
                    }
                    FragmentMeBinding fragmentMeBinding10 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding10 != null && (textView18 = fragmentMeBinding10.f11483i11LL) != null) {
                        textView18.setTextColor(Color.parseColor("#ffffff"));
                    }
                    FragmentMeBinding fragmentMeBinding11 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding11 != null && (textView17 = fragmentMeBinding11.f11483i11LL) != null) {
                        textView17.setBackgroundResource(R$drawable.bg_home_get2);
                    }
                    FragmentMeBinding fragmentMeBinding12 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding12 != null && (imageView7 = fragmentMeBinding12.f11469L11) != null) {
                        imageView7.setImageResource(R$drawable.ic_vip_grey);
                    }
                    FragmentMeBinding fragmentMeBinding13 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding13 != null && (imageView6 = fragmentMeBinding13.f28547LLL) != null) {
                        imageView6.setVisibility(8);
                    }
                } else {
                    FragmentMeBinding fragmentMeBinding14 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding14 != null && (textView16 = fragmentMeBinding14.f11474iIl1il) != null) {
                        String effectiveTime2 = userInfo.getEffectiveTime();
                        Context context4 = getContext();
                        textView16.setText(effectiveTime2 + " " + (context4 != null ? context4.getString(R$string.due) : null));
                    }
                    FragmentMeBinding fragmentMeBinding15 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding15 != null && (relativeLayout3 = fragmentMeBinding15.f11475iILilI) != null) {
                        relativeLayout3.setBackgroundResource(R$drawable.bg_read_new);
                    }
                    FragmentMeBinding fragmentMeBinding16 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding16 != null && (textView15 = fragmentMeBinding16.f11474iIl1il) != null) {
                        textView15.setTextColor(Color.parseColor("#784D2A"));
                    }
                    FragmentMeBinding fragmentMeBinding17 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding17 != null && (textView14 = fragmentMeBinding17.f11483i11LL) != null) {
                        textView14.setTextColor(Color.parseColor("#ffffff"));
                    }
                    FragmentMeBinding fragmentMeBinding18 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding18 != null && (textView13 = fragmentMeBinding18.f11483i11LL) != null) {
                        textView13.setBackgroundResource(R$drawable.bg_home_get);
                    }
                    FragmentMeBinding fragmentMeBinding19 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding19 != null && (imageView5 = fragmentMeBinding19.f11469L11) != null) {
                        imageView5.setImageResource(R$drawable.ic_vip);
                    }
                    FragmentMeBinding fragmentMeBinding20 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding20 != null && (imageView4 = fragmentMeBinding20.f28547LLL) != null) {
                        imageView4.setVisibility(0);
                    }
                }
            }
        } else {
            FragmentMeBinding fragmentMeBinding21 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding21 != null && (relativeLayout2 = fragmentMeBinding21.f11475iILilI) != null) {
                relativeLayout2.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding22 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding22 != null && (textView5 = fragmentMeBinding22.f11474iIl1il) != null) {
                textView5.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding23 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding23 != null && (relativeLayout = fragmentMeBinding23.f11475iILilI) != null) {
                relativeLayout.setBackgroundResource(R$drawable.bg_read_new);
            }
            FragmentMeBinding fragmentMeBinding24 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding24 != null && (textView4 = fragmentMeBinding24.f11474iIl1il) != null) {
                textView4.setText(R$string.benefits);
            }
            FragmentMeBinding fragmentMeBinding25 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding25 != null && (textView3 = fragmentMeBinding25.f11474iIl1il) != null) {
                textView3.setTextColor(Color.parseColor("#784D2A"));
            }
            FragmentMeBinding fragmentMeBinding26 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding26 != null && (textView2 = fragmentMeBinding26.f11483i11LL) != null) {
                textView2.setTextColor(Color.parseColor("#ffffff"));
            }
            FragmentMeBinding fragmentMeBinding27 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding27 != null && (textView = fragmentMeBinding27.f11483i11LL) != null) {
                textView.setBackgroundResource(R$drawable.bg_home_get);
            }
            FragmentMeBinding fragmentMeBinding28 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding28 != null && (imageView2 = fragmentMeBinding28.f11469L11) != null) {
                imageView2.setImageResource(R$drawable.ic_vip);
            }
            FragmentMeBinding fragmentMeBinding29 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding29 != null && (imageView = fragmentMeBinding29.f28547LLL) != null) {
                imageView.setVisibility(8);
            }
        }
        if (TextUtils.isEmpty(userInfo.getSex())) {
            FragmentMeBinding fragmentMeBinding30 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding30 != null && (textView6 = fragmentMeBinding30.f28546LI11) != null) {
                textView6.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        } else {
            String sex = userInfo.getSex();
            if (Intrinsics.areEqual(sex, "1")) {
                FragmentMeBinding fragmentMeBinding31 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding31 != null && (textView12 = fragmentMeBinding31.f28546LI11) != null) {
                    Context context5 = getContext();
                    textView12.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, context5 != null ? ContextCompat.getDrawable(context5, R$drawable.icon_man) : null, (Drawable) null);
                }
            } else if (Intrinsics.areEqual(sex, "2")) {
                FragmentMeBinding fragmentMeBinding32 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding32 != null && (textView11 = fragmentMeBinding32.f28546LI11) != null) {
                    Context context6 = getContext();
                    textView11.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, context6 != null ? ContextCompat.getDrawable(context6, R$drawable.icon_woman) : null, (Drawable) null);
                }
            } else {
                FragmentMeBinding fragmentMeBinding33 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding33 != null && (textView10 = fragmentMeBinding33.f28546LI11) != null) {
                    textView10.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
        }
        FragmentMeBinding fragmentMeBinding34 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding34 != null && (textView9 = fragmentMeBinding34.f28544I1IILIIL) != null) {
            textView9.setText(getString(R$string.invitation_code) + "  " + userInfo.getGgc());
        }
        if (userInfo.getBalancegold() != null) {
            try {
                Long lValueOf = Long.valueOf(userInfo.getBalancegold());
                long j = SPUtils.getLong(MainConstant.WALLETCOUNT2, 0L);
                if (lValueOf == null || lValueOf.longValue() != j) {
                    MMKVUtils.INSTANCE.getLong(MainConstant.WALLETCOUNT2, 0L);
                }
            } catch (Exception unused) {
            }
        }
        FragmentMeBinding fragmentMeBinding35 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding35 != null && (uicompTitleBarWhiteBgHomeBinding = fragmentMeBinding35.f11482i11i) != null && (imageView3 = uicompTitleBarWhiteBgHomeBinding.f12655LlIl) != null) {
            imageView3.setImageResource(Intrinsics.areEqual(userInfo.getIsreddot(), "0") ? R$drawable.icon_notice : R$drawable.icon_notice_red_dot);
        }
        FragmentMeBinding fragmentMeBinding36 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding36 != null && (textView8 = fragmentMeBinding36.f28555lL) != null) {
            textView8.setText(userInfo.getTotalGoldCustom());
        }
        FragmentMeBinding fragmentMeBinding37 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding37 != null && (textView7 = fragmentMeBinding37.f28554l1Lll) != null) {
            textView7.setText(userInfo.getTodayGoldCustom());
        }
        FragmentMeBinding fragmentMeBinding38 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding38 != null && (tickerView = fragmentMeBinding38.f28543I1) != null) {
            tickerView.setText(userInfo.getBalanceGoldCustom());
        }
        String photo = userInfo.getPhoto();
        if (photo != null) {
            String str = photo.length() > 0 ? photo : null;
            if (str != null && (context = getContext()) != null && (fragmentMeBinding = (FragmentMeBinding) getBinding()) != null && (circleImageView = fragmentMeBinding.f11478ill) != null) {
                ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(str).m14001il()).Lil(R$drawable.default_photo_night)).m139951(R$drawable.default_photo_night)).m4194iLI(circleImageView);
            }
        }
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        mMKVUtils.putString(MainConstant.WECHAT_BUSINESS, userInfo.getWechatBusiness());
        mMKVUtils.putString(MainConstant.WHATSAPP_BUSINESS, userInfo.getWhatsAppBusiness());
        mMKVUtils.putString(MainConstant.FACEBOOKKEFU, userInfo.getFacebookkefu());
        mMKVUtils.putString(MainConstant.PHONE_NUMBER, userInfo.getMobile());
        mMKVUtils.putString("country", userInfo.getCountry());
    }

    private final Integer getWeightConfigId(List<InteractiveTask> inviteShareConfigs) {
        ArrayList arrayList = new ArrayList();
        int size = inviteShareConfigs.size();
        for (int i = 0; i < size; i++) {
            InteractiveTask interactiveTask = inviteShareConfigs.get(i);
            if (interactiveTask.getWeight() > 0) {
                int weight = interactiveTask.getWeight();
                for (int i2 = 0; i2 < weight; i2++) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        Collections.shuffle(arrayList);
        return (Integer) arrayList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initView$lambda$1(MeFragment meFragment, PageRefreshLayout onRefresh) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        ((MeVM) meFragment.getMViewModel()).getMenuBeans();
        ((MeVM) meFragment.getMViewModel()).getNoticePage();
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() > 0) {
            ((MeVM) meFragment.getMViewModel()).getUserInfo();
        }
        ((MeVM) meFragment.getMViewModel()).getShortHis();
        ((MeVM) meFragment.getMViewModel()).checkVersion();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22(final MeFragment meFragment, final BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(ShortVideoPlay.class.getModifiers());
        final int i = R$layout.item_his_video_me_layout;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.me.MeFragment$initView$lambda$22$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(ShortVideoPlay.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.me.MeFragment$initView$lambda$22$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.me.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.initView$lambda$22$lambda$19(this.f8928ill, setup, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(new int[]{R$id.rl_item}, new Function2() { // from class: com.novelah.page.me.Lil
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MeFragment.initView$lambda$22$lambda$21(this.f8947ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22$lambda$19(MeFragment meFragment, BindingAdapter bindingAdapter, BindingAdapter.BindingViewHolder onBind) {
        Intrinsics.checkNotNullParameter(onBind, "$this$onBind");
        ShortVideoPlay shortVideoPlay = (ShortVideoPlay) onBind.getModel();
        ((IiL) ((IiL) ((IiL) com.bumptech.glide.ILil.I11li1(onBind.getContext()).m4203ILl(shortVideoPlay.getPhoto()).m14001il()).Lil(R$drawable.ic_book_list_default)).m139951(R$drawable.ic_book_list_default)).m4194iLI((ImageView) onBind.findView(R$id.iv_book));
        ((AppCompatTextView) onBind.findView(R$id.tv_num)).setText(meFragment.getString(R$string.key4_fd, String.valueOf(shortVideoPlay.getEpisodesNo())));
        onBind.findView(R$id.view_line).setVisibility(onBind.getModelPosition() != bindingAdapter.getModelCount() - 1 ? 8 : 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$22$lambda$21(MeFragment meFragment, BindingAdapter.BindingViewHolder onClick, int i) {
        Intrinsics.checkNotNullParameter(onClick, "$this$onClick");
        FragmentActivity activity = meFragment.getActivity();
        if (activity != null) {
            ShortVideoPlay shortVideoPlay = (ShortVideoPlay) onClick.getModel();
            if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                VideoActivity.Companion.open$default(VideoActivity.INSTANCE, activity, shortVideoPlay.getPlayletId(), false, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$36(final MeFragment meFragment, BindingAdapter setup, RecyclerView it) {
        Intrinsics.checkNotNullParameter(setup, "$this$setup");
        Intrinsics.checkNotNullParameter(it, "it");
        setup.setDebounceClickInterval(1000L);
        boolean zIsInterface = Modifier.isInterface(GetMyPageMenuItemBean.class.getModifiers());
        final int i = R$layout.item_menu_list;
        if (zIsInterface) {
            setup.getInterfacePool().put(Reflection.typeOf(GetMyPageMenuItemBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.me.MeFragment$initView$lambda$36$$inlined$addType$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            setup.getTypePool().put(Reflection.typeOf(GetMyPageMenuItemBean.class), new Function2<Object, Integer, Integer>() { // from class: com.novelah.page.me.MeFragment$initView$lambda$36$$inlined$addType$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i2) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(i);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
        setup.onBind(new Function1() { // from class: com.novelah.page.me.iIi1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.initView$lambda$36$lambda$29(this.f8957ill, (BindingAdapter.BindingViewHolder) obj);
            }
        });
        setup.onClick(R$id.rl_mune_item, new Function2() { // from class: com.novelah.page.me.iIlLiL
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MeFragment.initView$lambda$36$lambda$35(this.f8958ill, (BindingAdapter.BindingViewHolder) obj, ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$36$lambda$29(com.novelah.page.me.MeFragment r13, com.drake.brv.BindingAdapter.BindingViewHolder r14) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeFragment.initView$lambda$36$lambda$29(com.novelah.page.me.MeFragment, com.drake.brv.BindingAdapter$BindingViewHolder):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit initView$lambda$36$lambda$35(com.novelah.page.me.MeFragment r2, com.drake.brv.BindingAdapter.BindingViewHolder r3, int r4) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.MeFragment.initView$lambda$36$lambda$35(com.novelah.page.me.MeFragment, com.drake.brv.BindingAdapter$BindingViewHolder, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$39(MeFragment meFragment, int i) {
        FragmentActivity activity;
        App.Companion companion = App.INSTANCE;
        companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("me_notice"));
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() == 0) {
            ILLIi.ILil(meFragment.getActivity(), R$string.please_login);
            return;
        }
        FragmentActivity activity2 = meFragment.getActivity();
        if (activity2 == null || !LoginUtil.INSTANCE.isLogin(activity2) || (activity = meFragment.getActivity()) == null) {
            return;
        }
        MessageAndNoticeActivity.Companion.open$default(MessageAndNoticeActivity.INSTANCE, activity, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$48(MeFragment meFragment, List list) {
        FragmentMeBinding fragmentMeBinding;
        RecyclerView recyclerView;
        if (list != null && (fragmentMeBinding = (FragmentMeBinding) meFragment.getBinding()) != null && (recyclerView = fragmentMeBinding.f11476iiIIi11) != null) {
            RecyclerUtilsKt.setModels(recyclerView, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$55$lambda$49(MeFragment meFragment, CheckVersionRes checkVersionRes) {
        iIL.IL1Iii iL1Iii;
        if (checkVersionRes == null) {
            return Unit.INSTANCE;
        }
        try {
            if (Float.parseFloat(checkVersionRes.getCode()) > Float.parseFloat(AppUtils.INSTANCE.appVersionName(meFragment.getContext())) && (iL1Iii = meFragment.mVersionbadgeview) != null) {
                iL1Iii.IL1Iii(-1);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$51(MeFragment meFragment, UserInfo userInfo) {
        RecyclerView recyclerView;
        BindingAdapter bindingAdapter;
        if (userInfo != null) {
            try {
                meFragment.dealUserInfo(userInfo);
                meFragment.userInfo = userInfo;
                FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) meFragment.getBinding();
                if (fragmentMeBinding != null && (recyclerView = fragmentMeBinding.f11476iiIIi11) != null && (bindingAdapter = RecyclerUtilsKt.getBindingAdapter(recyclerView)) != null) {
                    bindingAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$53(MeFragment meFragment, List list) {
        LinearLayout linearLayout;
        VerticalTextview verticalTextview;
        VerticalTextview verticalTextview2;
        LinearLayout linearLayout2;
        try {
            meFragment.noticeStringList.clear();
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                meFragment.noticeStringList.add(((NoticePageListRes) it.next()).getTitle());
            }
            if (meFragment.noticeStringList.isEmpty()) {
                FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) meFragment.getBinding();
                if (fragmentMeBinding != null && (linearLayout = fragmentMeBinding.f11477ili11) != null) {
                    linearLayout.setVisibility(8);
                }
            } else {
                FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) meFragment.getBinding();
                if (fragmentMeBinding2 != null && (linearLayout2 = fragmentMeBinding2.f11477ili11) != null) {
                    linearLayout2.setVisibility(0);
                }
                FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) meFragment.getBinding();
                if (fragmentMeBinding3 != null && (verticalTextview2 = fragmentMeBinding3.f28548LiL1) != null) {
                    verticalTextview2.setTextList(meFragment.noticeStringList);
                }
                FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) meFragment.getBinding();
                if (fragmentMeBinding4 != null && (verticalTextview = fragmentMeBinding4.f28548LiL1) != null) {
                    verticalTextview.m8903iILLL1();
                }
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$55$lambda$54(MeFragment meFragment, GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp) {
        try {
            meFragment.mUserIsRewardWaitReceiveResp = getUserIsRewardWaitReceiveResp;
            if (getUserIsRewardWaitReceiveResp != null) {
                meFragment.showTaskIcon(getUserIsRewardWaitReceiveResp);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showTaskIcon(GetUserIsRewardWaitReceiveResp response) {
        ImageView imageView;
        LinearLayout linearLayout;
        ImageView imageView2;
        ImageView imageView3;
        LinearLayout linearLayout2;
        ImageView imageView4;
        ImageView imageView5;
        ImageView imageView6;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        ImageView imageView12;
        LinearLayout linearLayout3;
        ImageView imageView13;
        ImageView imageView14;
        LinearLayout linearLayout4;
        ImageView imageView15;
        ImageView imageView16;
        LinearLayout linearLayout5;
        ImageView imageView17;
        this.mHandler.removeCallbacks(this.taskIconRunnable);
        Integer numValueOf = null;
        if (response == null) {
            this.interactiveTaskItem = null;
            FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding != null && (imageView17 = fragmentMeBinding.f11466IIiI) != null) {
                imageView17.setVisibility(4);
            }
            FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding2 != null && (linearLayout5 = fragmentMeBinding2.f11465I1L11L) != null) {
                linearLayout5.setVisibility(8);
            }
            FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding3 == null || (imageView16 = fragmentMeBinding3.f11471LlIl) == null) {
                return;
            }
            imageView16.setVisibility(4);
            return;
        }
        if (isDetached() || getActivity() == null) {
            return;
        }
        try {
            if (MainConstant.INSTANCE.getCloseIconShowMe()) {
                this.interactiveTaskItem = null;
                FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding4 != null && (imageView15 = fragmentMeBinding4.f11466IIiI) != null) {
                    imageView15.setVisibility(4);
                }
                FragmentMeBinding fragmentMeBinding5 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding5 != null && (linearLayout4 = fragmentMeBinding5.f11465I1L11L) != null) {
                    linearLayout4.setVisibility(8);
                }
                FragmentMeBinding fragmentMeBinding6 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding6 == null || (imageView14 = fragmentMeBinding6.f11471LlIl) == null) {
                    return;
                }
                imageView14.setVisibility(4);
                return;
            }
            if (response.getSuspensionList() == null || response.getSuspensionList().isEmpty()) {
                FragmentMeBinding fragmentMeBinding7 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding7 != null && (imageView2 = fragmentMeBinding7.f11466IIiI) != null) {
                    imageView2.setVisibility(4);
                }
                FragmentMeBinding fragmentMeBinding8 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding8 != null && (linearLayout = fragmentMeBinding8.f11465I1L11L) != null) {
                    linearLayout.setVisibility(8);
                }
                FragmentMeBinding fragmentMeBinding9 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding9 == null || (imageView = fragmentMeBinding9.f11471LlIl) == null) {
                    return;
                }
                imageView.setVisibility(8);
                return;
            }
            Integer weightConfigId = getWeightConfigId(response.getSuspensionList());
            Intrinsics.checkNotNull(weightConfigId);
            int iIntValue = weightConfigId.intValue();
            if (iIntValue >= response.getSuspensionList().size()) {
                FragmentMeBinding fragmentMeBinding10 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding10 != null && (imageView4 = fragmentMeBinding10.f11466IIiI) != null) {
                    imageView4.setVisibility(4);
                }
                FragmentMeBinding fragmentMeBinding11 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding11 != null && (linearLayout2 = fragmentMeBinding11.f11465I1L11L) != null) {
                    linearLayout2.setVisibility(8);
                }
                FragmentMeBinding fragmentMeBinding12 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding12 == null || (imageView3 = fragmentMeBinding12.f11471LlIl) == null) {
                    return;
                }
                imageView3.setVisibility(8);
                return;
            }
            InteractiveTask interactiveTask = response.getSuspensionList().get(iIntValue);
            this.interactiveTaskItem = interactiveTask;
            if (Intrinsics.areEqual("39", interactiveTask.getType())) {
                return;
            }
            FragmentMeBinding fragmentMeBinding13 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding13 != null && (imageView13 = fragmentMeBinding13.f11466IIiI) != null) {
                imageView13.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding14 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding14 != null && (linearLayout3 = fragmentMeBinding14.f11465I1L11L) != null) {
                linearLayout3.setVisibility(8);
            }
            FragmentMeBinding fragmentMeBinding15 = (FragmentMeBinding) getBinding();
            if (fragmentMeBinding15 != null && (imageView12 = fragmentMeBinding15.f11471LlIl) != null) {
                imageView12.setVisibility(0);
            }
            if (interactiveTask.isGif() == 0) {
                FragmentMeBinding fragmentMeBinding16 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding16 != null && (imageView11 = fragmentMeBinding16.f11466IIiI) != null) {
                    ((IiL) com.bumptech.glide.ILil.I11L(this).m4203ILl(interactiveTask.getImageUrl()).m14001il()).m4194iLI(imageView11);
                }
                if (this.objectAnimation != null) {
                    FragmentMeBinding fragmentMeBinding17 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding17 != null && (imageView9 = fragmentMeBinding17.f11466IIiI) != null) {
                        FragmentMeBinding fragmentMeBinding18 = (FragmentMeBinding) getBinding();
                        Intrinsics.checkNotNull((fragmentMeBinding18 == null || (imageView10 = fragmentMeBinding18.f11466IIiI) == null) ? null : Integer.valueOf(imageView10.getWidth()));
                        imageView9.setPivotX(r2.intValue() / 2);
                    }
                    FragmentMeBinding fragmentMeBinding19 = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding19 != null && (imageView7 = fragmentMeBinding19.f11466IIiI) != null) {
                        FragmentMeBinding fragmentMeBinding20 = (FragmentMeBinding) getBinding();
                        if (fragmentMeBinding20 != null && (imageView8 = fragmentMeBinding20.f11466IIiI) != null) {
                            numValueOf = Integer.valueOf(imageView8.getHeight());
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        imageView7.setPivotY(numValueOf.intValue());
                    }
                    ObjectAnimator objectAnimator = this.objectAnimation;
                    Intrinsics.checkNotNull(objectAnimator);
                    objectAnimator.start();
                }
            } else {
                FragmentMeBinding fragmentMeBinding21 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding21 != null && (imageView6 = fragmentMeBinding21.f11466IIiI) != null) {
                    com.bumptech.glide.ILil.I11L(this).m4204IL().m4202l1L(interactiveTask.getImageUrl()).m4194iLI(imageView6);
                }
                FragmentMeBinding fragmentMeBinding22 = (FragmentMeBinding) getBinding();
                if (fragmentMeBinding22 != null && (imageView5 = fragmentMeBinding22.f11466IIiI) != null) {
                    imageView5.setRotation(0.0f);
                }
                ObjectAnimator objectAnimator2 = this.objectAnimation;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
            }
            if (response.getSuspensionList().size() > 1) {
                this.mHandler.postDelayed(this.taskIconRunnable, 10000L);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void taskIconRunnable$lambda$0(MeFragment meFragment) {
        meFragment.showTaskIcon(meFragment.mUserIsRewardWaitReceiveResp);
    }

    @Nullable
    public final iIL.IL1Iii getMVersionbadgeview() {
        return this.mVersionbadgeview;
    }

    @Nullable
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @Override // com.example.mvvm.base.BaseViewModelFragment
    @NotNull
    public Class<MeVM> getViewModelClass() {
        return MeVM.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void lazyInitData() {
        initAd(GoogleADConstant.MY_INFORMATION_TOP);
        initMrecAd(GoogleADConstant.MY_INFORMATION_MREC);
        ((MeVM) getMViewModel()).checkVersion();
    }

    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.onDestroy();
        }
        MrecByViewADUtil mrecByViewADUtil = this.mrecADUtil;
        if (mrecByViewADUtil != null) {
            mrecByViewADUtil.onDestroy();
        }
        super.onDestroy();
    }

    public final void setMVersionbadgeview(@Nullable iIL.IL1Iii iL1Iii) {
        this.mVersionbadgeview = iL1Iii;
    }

    public final void setUserInfo(@Nullable UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ MeVM access$getMViewModel(MeFragment meFragment) {
        return (MeVM) meFragment.getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAd(String adPositionCode) {
        LinearLayout linearLayout;
        try {
            if (ADUtil.isShowAdViewByCode(adPositionCode)) {
                AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
                if (this.bannerADUtil == null) {
                    FragmentActivity activity = getActivity();
                    FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding != null) {
                        linearLayout = fragmentMeBinding.f11473iI1iI;
                    } else {
                        linearLayout = null;
                    }
                    this.bannerADUtil = new BannerADUtil(activity, linearLayout);
                }
                BannerADUtil bannerADUtil = this.bannerADUtil;
                if (bannerADUtil != null) {
                    bannerADUtil.initBannerAd(adPositionCode, adListPositionResponse);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAnmin() {
        ImageView imageView;
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding != null) {
            imageView = fragmentMeBinding.f11466IIiI;
        } else {
            imageView = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 8.0f, -20.0f, 6.0f, -6.0f, 0.0f, 1.0f, 0.0f);
        this.objectAnimation = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(1500L);
        ObjectAnimator objectAnimator = this.objectAnimation;
        Intrinsics.checkNotNull(objectAnimator);
        objectAnimator.setRepeatCount(-1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initMrecAd(String adPositionCode) {
        LinearLayout linearLayout;
        try {
            if (ADUtil.isShowAdViewByCode(adPositionCode)) {
                AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
                if (this.mrecADUtil == null) {
                    FragmentActivity activity = getActivity();
                    FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
                    if (fragmentMeBinding != null) {
                        linearLayout = fragmentMeBinding.f11481li11;
                    } else {
                        linearLayout = null;
                    }
                    this.mrecADUtil = new MrecByViewADUtil(activity, linearLayout);
                }
                MrecByViewADUtil mrecByViewADUtil = this.mrecADUtil;
                if (mrecByViewADUtil != null) {
                    mrecByViewADUtil.initMrecAd(adPositionCode, adListPositionResponse);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$11(MeFragment meFragment, View view) {
        Context context = meFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            VipOfferDialog.INSTANCE.setComeFrom(PurchaseConstant.NOVEL_DETAIL_TIP);
            SubscribeActivity.INSTANCE.open(context);
            AdJustUtil.postEvent$default(AdJustUtil.INSTANCE, AdJustUtil.ME_CLICK_VIP, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(MeFragment meFragment, View view) {
        Context context = meFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            MessageAndNoticeActivity.Companion.open$default(MessageAndNoticeActivity.INSTANCE, context, 0, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$16(MeFragment meFragment, View view) {
        if (meFragment.getContext() != null) {
            SettingActivity.Companion companion = SettingActivity.INSTANCE;
            Context contextRequireContext = meFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion.open(contextRequireContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$18(MeFragment meFragment, View view) {
        FragmentActivity activity = meFragment.getActivity();
        if (activity != null) {
            ViewHistoryActivity.INSTANCE.open(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MeFragment meFragment, View view) {
        FragmentActivity activity = meFragment.getActivity();
        if (activity != null) {
            LoginUtil.INSTANCE.isLogin(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$41(MeFragment meFragment, View view) {
        Context context = meFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            if (meFragment.interactiveTaskItem != null) {
                try {
                    Context context2 = meFragment.getContext();
                    InteractiveTask interactiveTask = meFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask);
                    String type = interactiveTask.getType();
                    InteractiveTask interactiveTask2 = meFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask2);
                    String jumpUrl = interactiveTask2.getJumpUrl();
                    InteractiveTask interactiveTask3 = meFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask3);
                    com.novelah.util.llliI.m8553L11I(context2, type, jumpUrl, interactiveTask3.getExtra());
                    EventUtils eventUtils = EventUtils.INSTANCE;
                    InteractiveTask interactiveTask4 = meFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask4);
                    String type2 = interactiveTask4.getType();
                    InteractiveTask interactiveTask5 = meFragment.interactiveTaskItem;
                    Intrinsics.checkNotNull(interactiveTask5);
                    eventUtils.postJumpEvent(type2, interactiveTask5.getTaskId(), "Me_xuanfu_task");
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            com.novelah.util.llliI.m8552IiL(meFragment.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$42(MeFragment meFragment, View view) {
        LinearLayout linearLayout;
        ImageView imageView;
        ImageView imageView2;
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) meFragment.getBinding();
        if (fragmentMeBinding != null && (imageView2 = fragmentMeBinding.f11471LlIl) != null) {
            imageView2.setVisibility(4);
        }
        FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) meFragment.getBinding();
        if (fragmentMeBinding2 != null && (imageView = fragmentMeBinding2.f11466IIiI) != null) {
            imageView.setVisibility(4);
        }
        FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) meFragment.getBinding();
        if (fragmentMeBinding3 != null && (linearLayout = fragmentMeBinding3.f11465I1L11L) != null) {
            linearLayout.setVisibility(8);
        }
        MainConstant.INSTANCE.setCloseIconShowMe(true);
        meFragment.showTaskIcon(meFragment.mUserIsRewardWaitReceiveResp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(MeFragment meFragment, View view) {
        Intent intent;
        Context context = meFragment.getContext();
        if (context != null && LoginUtil.INSTANCE.isLogin(context)) {
            Context context2 = meFragment.getContext();
            if (context2 != null) {
                intent = H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI), MainConstant.APP_H5_SHOURUMINGXI);
            } else {
                intent = null;
            }
            safedk_Fragment_startActivity_d519b2d71bdac81b1d20f350086c68e6(meFragment, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(MeFragment meFragment, View view) {
        UserInfo userInfo;
        FragmentActivity activity;
        if (!AbstractC3169il.I1I(view.getId()) && (userInfo = meFragment.userInfo) != null && (activity = meFragment.getActivity()) != null) {
            UserInfoActivity.INSTANCE.open(activity, userInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$55$lambda$46(MeFragment meFragment, List list) {
        TextView textView;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        TextView textView2;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) meFragment.getBinding();
            if (fragmentMeBinding != null && (recyclerView3 = fragmentMeBinding.f11468I) != null) {
                recyclerView3.setVisibility(0);
            }
            FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) meFragment.getBinding();
            if (fragmentMeBinding2 != null && (textView2 = fragmentMeBinding2.f11479lIIiIlL) != null) {
                textView2.setVisibility(8);
            }
        } else {
            FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) meFragment.getBinding();
            if (fragmentMeBinding3 != null && (recyclerView = fragmentMeBinding3.f11468I) != null) {
                recyclerView.setVisibility(8);
            }
            FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) meFragment.getBinding();
            if (fragmentMeBinding4 != null && (textView = fragmentMeBinding4.f11479lIIiIlL) != null) {
                textView.setVisibility(0);
            }
        }
        FragmentMeBinding fragmentMeBinding5 = (FragmentMeBinding) meFragment.getBinding();
        if (fragmentMeBinding5 != null && (recyclerView2 = fragmentMeBinding5.f11468I) != null) {
            RecyclerUtilsKt.setModels(recyclerView2, list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public PageRefreshLayout getPageRefreshLayout() {
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding != null) {
            return fragmentMeBinding.f11472LlLiLL;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment
    @Nullable
    public RecyclerView getRecycleView() {
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding != null) {
            return fragmentMeBinding.f11476iiIIi11;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment
    public void initView() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        VerticalTextview verticalTextview;
        VerticalTextview verticalTextview2;
        VerticalTextview verticalTextview3;
        VerticalTextview verticalTextview4;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerViewLinear$default;
        RecyclerView recyclerView3;
        RecyclerView recyclerViewLinear$default2;
        ImageView imageView4;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding2;
        ImageView imageView5;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding3;
        ImageView imageView6;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding4;
        ImageView imageView7;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding5;
        ImageView imageView8;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding6;
        ImageView imageView9;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding7;
        ImageView imageView10;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding8;
        View view;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding9;
        TextView textView;
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBinding10;
        TextView textView2;
        RelativeLayout relativeLayout;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        TextView textView3;
        PageRefreshLayout pageRefreshLayout;
        PageRefreshLayout pageRefreshLayout2;
        PageRefreshLayout pageRefreshLayout3;
        PageRefreshLayout pageRefreshLayout4;
        PageRefreshLayout pageRefreshLayout5;
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding != null && (pageRefreshLayout5 = fragmentMeBinding.f11472LlLiLL) != null) {
            pageRefreshLayout5.setLoadingLayout(R$layout.loading_view_night);
        }
        FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding2 != null && (pageRefreshLayout4 = fragmentMeBinding2.f11472LlLiLL) != null) {
            pageRefreshLayout4.setEmptyLayout(R$layout.empty_view_night);
        }
        FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding3 != null && (pageRefreshLayout3 = fragmentMeBinding3.f11472LlLiLL) != null) {
            pageRefreshLayout3.setErrorLayout(R$layout.error_view_night);
        }
        initAnmin();
        FragmentMeBinding fragmentMeBinding4 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding4 != null && (pageRefreshLayout2 = fragmentMeBinding4.f11472LlLiLL) != null) {
            pageRefreshLayout2.onRefresh(new Function1() { // from class: com.novelah.page.me.lI丨II
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MeFragment.initView$lambda$1(this.f8968ill, (PageRefreshLayout) obj);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding5 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding5 != null && (pageRefreshLayout = fragmentMeBinding5.f11472LlLiLL) != null) {
            pageRefreshLayout.setEnableLoadMore(false);
        }
        FragmentMeBinding fragmentMeBinding6 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding6 != null && (textView3 = fragmentMeBinding6.f28553ill1LI1l) != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.I丨iL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$3(this.f8939ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding7 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding7 != null && (linearLayout2 = fragmentMeBinding7.f28551iI) != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.L丨1丨1丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$6(this.f8953ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding8 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding8 != null && (linearLayout = fragmentMeBinding8.f11470LIl) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.丨il
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$9(this.f8975ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding9 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding9 != null && (relativeLayout = fragmentMeBinding9.f11475iILilI) != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.ILL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$11(this.f8933ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding10 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding10 != null && (uicompTitleBarWhiteBgHomeBinding10 = fragmentMeBinding10.f11482i11i) != null && (textView2 = uicompTitleBarWhiteBgHomeBinding10.f12653ILLIi) != null) {
            textView2.setText(R$string.tab_me);
        }
        FragmentMeBinding fragmentMeBinding11 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding11 != null && (uicompTitleBarWhiteBgHomeBinding9 = fragmentMeBinding11.f11482i11i) != null && (textView = uicompTitleBarWhiteBgHomeBinding9.f12653ILLIi) != null) {
            textView.setTextColor(ContextCompat.getColor(requireContext(), 2131100263));
        }
        FragmentMeBinding fragmentMeBinding12 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding12 != null && (uicompTitleBarWhiteBgHomeBinding8 = fragmentMeBinding12.f11482i11i) != null && (view = uicompTitleBarWhiteBgHomeBinding8.f12660) != null) {
            view.setVisibility(8);
        }
        FragmentMeBinding fragmentMeBinding13 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding13 != null && (uicompTitleBarWhiteBgHomeBinding7 = fragmentMeBinding13.f11482i11i) != null && (imageView10 = uicompTitleBarWhiteBgHomeBinding7.f12654L11) != null) {
            imageView10.setImageResource(R$drawable.icon_setting);
        }
        FragmentMeBinding fragmentMeBinding14 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding14 != null && (uicompTitleBarWhiteBgHomeBinding6 = fragmentMeBinding14.f11482i11i) != null && (imageView9 = uicompTitleBarWhiteBgHomeBinding6.f12654L11) != null) {
            imageView9.setVisibility(0);
        }
        FragmentMeBinding fragmentMeBinding15 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding15 != null && (uicompTitleBarWhiteBgHomeBinding5 = fragmentMeBinding15.f11482i11i) != null && (imageView8 = uicompTitleBarWhiteBgHomeBinding5.f12655LlIl) != null) {
            imageView8.setImageResource(R$drawable.icon_notice);
        }
        FragmentMeBinding fragmentMeBinding16 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding16 != null && (uicompTitleBarWhiteBgHomeBinding4 = fragmentMeBinding16.f11482i11i) != null && (imageView7 = uicompTitleBarWhiteBgHomeBinding4.f12655LlIl) != null) {
            imageView7.setVisibility(0);
        }
        FragmentMeBinding fragmentMeBinding17 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding17 != null && (uicompTitleBarWhiteBgHomeBinding3 = fragmentMeBinding17.f11482i11i) != null && (imageView6 = uicompTitleBarWhiteBgHomeBinding3.f12655LlIl) != null) {
            imageView6.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.Ll丨1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$14(this.f8952ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding18 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding18 != null && (uicompTitleBarWhiteBgHomeBinding2 = fragmentMeBinding18.f11482i11i) != null && (imageView5 = uicompTitleBarWhiteBgHomeBinding2.f12654L11) != null) {
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.lIi丨I
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$16(this.f8967ill, view2);
                }
            });
        }
        QBadgeView qBadgeView = new QBadgeView(getActivity());
        FragmentMeBinding fragmentMeBinding19 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding19 != null && (uicompTitleBarWhiteBgHomeBinding = fragmentMeBinding19.f11482i11i) != null) {
            imageView = uicompTitleBarWhiteBgHomeBinding.f12654L11;
        } else {
            imageView = null;
        }
        this.mVersionbadgeview = qBadgeView.Ilil(imageView).ILil(5.0f, 2.0f, true).IL1Iii(0);
        FragmentMeBinding fragmentMeBinding20 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding20 != null && (imageView4 = fragmentMeBinding20.f11480lliiI1) != null) {
            imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.IL丨丨l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$18(this.f8936ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding21 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding21 != null && (recyclerView3 = fragmentMeBinding21.f11468I) != null && (recyclerViewLinear$default2 = RecyclerUtilsKt.linear$default(recyclerView3, 0, false, false, false, 14, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default2, new Function2() { // from class: com.novelah.page.me.LlLI1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MeFragment.initView$lambda$22(this.f8950ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding22 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding22 != null && (recyclerView2 = fragmentMeBinding22.f11476iiIIi11) != null && (recyclerViewLinear$default = RecyclerUtilsKt.linear$default(recyclerView2, 0, false, false, false, 15, null)) != null) {
            RecyclerUtilsKt.setup(recyclerViewLinear$default, new Function2() { // from class: com.novelah.page.me.ll丨L1ii
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MeFragment.initView$lambda$36(this.f8971ill, (BindingAdapter) obj, (RecyclerView) obj2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding23 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding23 != null && (recyclerView = fragmentMeBinding23.f11476iiIIi11) != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        FragmentMeBinding fragmentMeBinding24 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding24 != null && (verticalTextview4 = fragmentMeBinding24.f28548LiL1) != null) {
            verticalTextview4.m8904lLi1LL(16.0f, 0, -823515);
        }
        FragmentMeBinding fragmentMeBinding25 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding25 != null && (verticalTextview3 = fragmentMeBinding25.f28548LiL1) != null) {
            verticalTextview3.setTextStillTime(3000L);
        }
        FragmentMeBinding fragmentMeBinding26 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding26 != null && (verticalTextview2 = fragmentMeBinding26.f28548LiL1) != null) {
            verticalTextview2.setAnimTime(400L);
        }
        FragmentMeBinding fragmentMeBinding27 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding27 != null && (verticalTextview = fragmentMeBinding27.f28548LiL1) != null) {
            verticalTextview.setOnItemClickListener(new VerticalTextview.I1I() { // from class: com.novelah.page.me.I丨L
                @Override // com.paradoxie.autoscrolltextview.VerticalTextview.I1I
                public final void IL1Iii(int i) {
                    MeFragment.initView$lambda$39(this.f27894IL1Iii, i);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding28 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding28 != null && (imageView3 = fragmentMeBinding28.f11466IIiI) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.l丨Li1LL
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$41(this.f8972ill, view2);
                }
            });
        }
        FragmentMeBinding fragmentMeBinding29 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding29 != null && (imageView2 = fragmentMeBinding29.f11471LlIl) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.iI丨LLL1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MeFragment.initView$lambda$42(this.f8959ill, view2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseRecyclerViewModelFragment, com.example.mvvm.base.BaseViewModelFragment
    public void observe() {
        super.observe();
        MeVM meVM = (MeVM) getMViewModel();
        meVM.getMyReadHistoryBeanList().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.I11li1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$46(this.f8927ill, (List) obj);
            }
        }));
        meVM.getVmMenuBeans().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.丨lL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$48(this.f8976ill, (List) obj);
            }
        }));
        meVM.getVmVersionInfo().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.I11L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$49(this.f8926ill, (CheckVersionRes) obj);
            }
        }));
        meVM.getVmUserInfo().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.llliI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$51(this.f8970ill, (UserInfo) obj);
            }
        }));
        meVM.getVmNoticeList().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.丨l丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$53(this.f8977ill, (List) obj);
            }
        }));
        meVM.getVmGetUserIsRewardWaitReceiveResp().observe(getViewLifecycleOwner(), new MeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.丨丨丨1丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MeFragment.observe$lambda$55$lambda$54(this.f8978ill, (GetUserIsRewardWaitReceiveResp) obj);
            }
        }));
        Bus bus = Bus.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, Object.class).mo15763IL(viewLifecycleOwner, new Observer() { // from class: com.novelah.page.me.MeFragment$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
                Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
                if (strM4426IL.length() == 0) {
                    return;
                }
                MeFragment.access$getMViewModel(this.this$0).getUserInfo();
            }
        });
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, Object.class).mo15763IL(viewLifecycleOwner2, new Observer() { // from class: com.novelah.page.me.MeFragment$observe$$inlined$observe$2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.logoutUser();
                MeFragment.access$getMViewModel(this.this$0).getMenuBeans();
                MeFragment.access$getMViewModel(this.this$0).getNoticePage();
                String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
                Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
                if (strM4426IL.length() != 0) {
                    MeFragment.access$getMViewModel(this.this$0).getUserInfo();
                }
                MeFragment.access$getMViewModel(this.this$0).getShortHis();
                MeFragment.access$getMViewModel(this.this$0).checkVersion();
                this.this$0.mUserIsRewardWaitReceiveResp = null;
                MeFragment meFragment = this.this$0;
                meFragment.showTaskIcon(meFragment.mUserIsRewardWaitReceiveResp);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        VerticalTextview verticalTextview;
        super.onPause();
        FragmentMeBinding fragmentMeBinding = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding != null && (verticalTextview = fragmentMeBinding.f28548LiL1) != null) {
            verticalTextview.m8902IiL();
        }
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(false);
        }
        MrecByViewADUtil mrecByViewADUtil = this.mrecADUtil;
        if (mrecByViewADUtil != null) {
            mrecByViewADUtil.setAutoRefreshEnabled(false);
        }
        this.mHandler.removeCallbacks(this.taskIconRunnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        LinearLayout linearLayout;
        ImageView imageView;
        FragmentMeBinding fragmentMeBinding;
        VerticalTextview verticalTextview;
        super.onResume();
        ArrayList<String> arrayList = this.noticeStringList;
        if (arrayList != null && arrayList.size() > 0 && (fragmentMeBinding = (FragmentMeBinding) getBinding()) != null && (verticalTextview = fragmentMeBinding.f28548LiL1) != null) {
            verticalTextview.m8903iILLL1();
        }
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(true);
        }
        MrecByViewADUtil mrecByViewADUtil = this.mrecADUtil;
        if (mrecByViewADUtil != null) {
            mrecByViewADUtil.setAutoRefreshEnabled(true);
        }
        ((MeVM) getMViewModel()).getMenuBeans();
        ((MeVM) getMViewModel()).getNoticePage();
        ((MeVM) getMViewModel()).getShortHis();
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() > 0) {
            ((MeVM) getMViewModel()).getUserInfo();
            GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp = this.mUserIsRewardWaitReceiveResp;
            if (getUserIsRewardWaitReceiveResp == null) {
                ((MeVM) getMViewModel()).getUserIsRewardWaitReceive("me");
                return;
            }
            Intrinsics.checkNotNull(getUserIsRewardWaitReceiveResp);
            if (getUserIsRewardWaitReceiveResp.getSuspensionList() != null) {
                GetUserIsRewardWaitReceiveResp getUserIsRewardWaitReceiveResp2 = this.mUserIsRewardWaitReceiveResp;
                Intrinsics.checkNotNull(getUserIsRewardWaitReceiveResp2);
                if (!getUserIsRewardWaitReceiveResp2.getSuspensionList().isEmpty()) {
                    this.mHandler.removeCallbacks(this.taskIconRunnable);
                    this.mHandler.postDelayed(this.taskIconRunnable, 10000L);
                    return;
                }
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator = this.objectAnimation;
        if (objectAnimator != null) {
            Intrinsics.checkNotNull(objectAnimator);
            objectAnimator.cancel();
        }
        FragmentMeBinding fragmentMeBinding2 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding2 != null && (imageView = fragmentMeBinding2.f11466IIiI) != null) {
            imageView.setVisibility(4);
        }
        FragmentMeBinding fragmentMeBinding3 = (FragmentMeBinding) getBinding();
        if (fragmentMeBinding3 != null && (linearLayout = fragmentMeBinding3.f11465I1L11L) != null) {
            linearLayout.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
