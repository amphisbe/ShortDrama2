package com.novelah.page.home;

import I11li1.C1153il;
import LlIILI.IL1Iii;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.android.billingclient.api.ProductDetails;
import com.example.mvvm.base.ActivityPlusImpl;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.facebook.share.internal.ShareConstants;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.novelah.App;
import com.novelah.adapter.VP2Adapter;
import com.novelah.dialog.CardPopDialog;
import com.novelah.key.BusKeyKt;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetEarnPointsRewardResp;
import com.novelah.net.response.GetMyApprenticeNumResponse;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.QueryPrivacyUpdateRes;
import com.novelah.net.response.QueryTaskCardNumResponse;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.net.response.TaskInfo;
import com.novelah.page.bookCity.BookCityFragment;
import com.novelah.page.follow.TabFollow;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.inviteTask.InviteAndTaskFragment;
import com.novelah.page.me.MeFragment;
import com.novelah.page.recommend.HomeBookFragment;
import com.novelah.service.PushMessageResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityHomeBinding;
import com.novelah.util.AbstractC0676;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AdJustUtil;
import com.novelah.util.BaseRequestSendUtil;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.util.NotificationUtil;
import com.novelah.util.UserMessagingPlatformManager;
import com.novelah.util.llL1ii;
import com.novelah.widget.FloatAwardView;
import com.novelah.widget.badgeview.QBadgeView;
import com.novelah.widget.dialog.AppPopDialog;
import com.novelah.widget.dialog.I1IILIIL;
import com.novelah.widget.dialog.NotificationTipDialog;
import com.novelah.widget.dialog.PrivacyDialog;
import com.novelah.widget.dialog.PrivacyUpdateDialog;
import com.novelah.widget.dialog.TaskInfoListDialog;
import com.novelah.widget.floatVideoAward.FloatVideoAwardViewManager;
import com.ruite.ad.ADManage;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.utils.ADPlatformInitUtils;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lili.lLi1LL;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p271ILI.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\u0006*\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H\u0014¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0014¢\u0006\u0004\b3\u0010\u0005J\u0015\u00105\u001a\b\u0012\u0004\u0012\u00020\u000204H\u0014¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b7\u0010\u0019J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0005J\r\u00109\u001a\u00020\u0006¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u0006H\u0014¢\u0006\u0004\b:\u0010\u0005R\u0016\u0010;\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010E¨\u0006K"}, d2 = {"Lcom/novelah/page/home/HomeActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/home/HomeViewModel;", "Lcom/novelah/storyon/databinding/ActivityHomeBinding;", "<init>", "()V", "", "setStatusBarUI", "", "showPos", "tryShowNotificationDialog", "(I)V", "", "isHasNotification", "()Z", "initPurchaseSDK", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "bottomNavigationView", "viewIndex", "showNumber", "showBadgeView", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;II)V", "Landroid/content/Intent;", "intent", "getWakeUri", "(Landroid/content/Intent;)V", "dealIntent", "dealHomeDialog", "getPermission", "Lcom/novelah/net/response/CheckVersionRes;", "checkVersionResponse", "showVersionDialog", "(Lcom/novelah/net/response/CheckVersionRes;)V", "disableTooltip", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "isLight", "setNavigationView", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "isAppearanceLightStatusBars", "isJustPaddingBottom", "findBaseView", "(ZZ)V", "getLayoutRes", "()I", "initView", "initData", "onResume", "observe", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "onNewIntent", "onBackPressed", "requestPermission", "onDestroy", "inviteTaskValue", "I", "", "Landroidx/fragment/app/Fragment;", "fragments", "Ljava/util/List;", "", "mExitTime", "J", "showPrivacy", "Z", "LiIL/IL1Iii;", "mCountbadgeview", "LiIL/IL1Iii;", "isFollowSelectAll", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHomeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeActivity.kt\ncom/novelah/page/home/HomeActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,997:1\n19#2,4:998\n19#2,4:1002\n19#2,4:1006\n19#2,4:1010\n19#2,4:1014\n19#2,4:1018\n19#2,4:1022\n19#2,4:1026\n19#2,4:1030\n10#2,2:1038\n10#2,2:1040\n10#2,2:1042\n55#3,4:1034\n1863#4,2:1044\n1#5:1046\n*S KotlinDebug\n*F\n+ 1 HomeActivity.kt\ncom/novelah/page/home/HomeActivity\n*L\n481#1:998,4\n539#1:1002,4\n542#1:1006,4\n556#1:1010,4\n563#1:1014,4\n567#1:1018,4\n571#1:1022,4\n574#1:1026,4\n714#1:1030,4\n268#1:1038,2\n376#1:1040,2\n380#1:1042,2\n958#1:1034,4\n614#1:1044,2\n*E\n"})
public final class HomeActivity extends BaseViewModelActivity<HomeViewModel, ActivityHomeBinding> {

    @NotNull
    public static final String Tab_Book_City = "Tab_Book_City";

    @NotNull
    public static final String Tab_Flow = "Tab_Flow";

    @NotNull
    public static final String Tab_Invite = "Tab_Invite";

    @NotNull
    public static final String Tab_Invite_Task = "Tab_Invite_Task";

    @NotNull
    public static final String Tab_Me = "Tab_Me";

    @NotNull
    public static final String Tab_Short = "Tab_Short";

    @Nullable
    private static BuyPointResponse buyPointResponse;
    private static int currentPosition;
    private static boolean isOpen;
    private static int mFriendNum;
    private int inviteTaskValue;
    private boolean isFollowSelectAll;

    @Nullable
    private iIL.IL1Iii mCountbadgeview;
    private long mExitTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static String novelId = "";

    @NotNull
    private static String novelChapterId = "";

    @NotNull
    private static String source = "";

    @NotNull
    private static String cardClassId = "";

    @NotNull
    private static String isShowRedHot = "";

    @NotNull
    private List<Fragment> fragments = new ArrayList();
    private boolean showPrivacy = true;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0016\u00103\u001a\u0002042\u0006\u00101\u001a\u0002022\u0006\u00105\u001a\u00020\u0005J\u0016\u00106\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00105\u001a\u00020\u0005J\u001e\u00107\u001a\u0002002\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005J\u0006\u0010;\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001a\u0010$\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001a\u0010'\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R\u001a\u0010*\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010\u0010R\u001a\u0010-\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 ¨\u0006<"}, d2 = {"Lcom/novelah/page/home/HomeActivity$Companion;", "", "<init>", "()V", HomeActivity.Tab_Book_City, "", HomeActivity.Tab_Short, HomeActivity.Tab_Invite, HomeActivity.Tab_Invite_Task, HomeActivity.Tab_Flow, HomeActivity.Tab_Me, "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "buyPointResponse", "Lcom/novelah/net/response/BuyPointResponse;", "getBuyPointResponse", "()Lcom/novelah/net/response/BuyPointResponse;", "setBuyPointResponse", "(Lcom/novelah/net/response/BuyPointResponse;)V", "isOpen", "", "()Z", "setOpen", "(Z)V", "novelId", "getNovelId", "()Ljava/lang/String;", "setNovelId", "(Ljava/lang/String;)V", "novelChapterId", "getNovelChapterId", "setNovelChapterId", ShareConstants.FEED_SOURCE_PARAM, "getSource", "setSource", "cardClassId", "getCardClassId", "setCardClassId", "mFriendNum", "getMFriendNum", "setMFriendNum", "isShowRedHot", "setShowRedHot", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getIntent", "Landroid/content/Intent;", "fragmentTag", "openWithTag", "sendEvent", "skuName", "title", "amountDes", "isHomeTab", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, @NotNull String fragmentTag) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            Intent intent = new Intent(context, (Class<?>) HomeActivity.class);
            intent.putExtra("fragmentTag", fragmentTag);
            return intent;
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) HomeActivity.class));
        }

        public final void openWithTag(@NotNull Context context, @NotNull String fragmentTag) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
            Intent intent = new Intent(context, (Class<?>) HomeActivity.class);
            intent.putExtra("fragmentTag", fragmentTag);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        public final void sendEvent(@NotNull String skuName, @NotNull String title, @NotNull String amountDes) {
            Intrinsics.checkNotNullParameter(skuName, "skuName");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(amountDes, "amountDes");
            if (SPUtils.getBoolean(MainConstant.KEY_DEEPLINK_FROM_FACEBOOK, false)) {
                try {
                    p254lL.ILil.Ilil().m16441L11I(skuName, new C1153il.iIi1() { // from class: com.novelah.page.home.HomeActivity$Companion$sendEvent$1
                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsError(String p0) {
                        }

                        @Override // I11li1.C1153il.iIi1
                        public void onSkuDetailsResponse(List<ProductDetails> p0) {
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public final void setCardClassId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HomeActivity.cardClassId = str;
        }

        public final void setNovelChapterId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HomeActivity.novelChapterId = str;
        }

        public final void setNovelId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HomeActivity.novelId = str;
        }

        public final void setShowRedHot(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HomeActivity.isShowRedHot = str;
        }

        public final void setSource(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HomeActivity.source = str;
        }

        @Nullable
        public final BuyPointResponse getBuyPointResponse() {
            return HomeActivity.buyPointResponse;
        }

        @NotNull
        public final String getCardClassId() {
            return HomeActivity.cardClassId;
        }

        public final int getCurrentPosition() {
            return HomeActivity.currentPosition;
        }

        public final int getMFriendNum() {
            return HomeActivity.mFriendNum;
        }

        @NotNull
        public final String getNovelChapterId() {
            return HomeActivity.novelChapterId;
        }

        @NotNull
        public final String getNovelId() {
            return HomeActivity.novelId;
        }

        @NotNull
        public final String getSource() {
            return HomeActivity.source;
        }

        public final boolean isHomeTab() {
            if (getCurrentPosition() == 1) {
                return true;
            }
            return false;
        }

        public final boolean isOpen() {
            return HomeActivity.isOpen;
        }

        @NotNull
        public final String isShowRedHot() {
            return HomeActivity.isShowRedHot;
        }

        public final void setBuyPointResponse(@Nullable BuyPointResponse buyPointResponse) {
            HomeActivity.buyPointResponse = buyPointResponse;
        }

        public final void setCurrentPosition(int i) {
            HomeActivity.currentPosition = i;
        }

        public final void setMFriendNum(int i) {
            HomeActivity.mFriendNum = i;
        }

        public final void setOpen(boolean z) {
            HomeActivity.isOpen = z;
        }
    }

    private final void disableTooltip(BottomNavigationView bottomNavigationView) {
        View childAt = bottomNavigationView.getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        if (childAt instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) childAt;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = viewGroup.getChildAt(i);
                childAt2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.novelah.page.home.Lil
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return HomeActivity.disableTooltip$lambda$44$lambda$43(view);
                    }
                });
                childAt2.setHapticFeedbackEnabled(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean disableTooltip$lambda$44$lambda$43(View view) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$40(boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
    }

    public static /* synthetic */ void tryShowNotificationDialog$default(HomeActivity homeActivity, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        homeActivity.tryShowNotificationDialog(i);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_home;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        AbstractC0676.Ilil(this, 0, null);
        setPageType("HomeActivity");
        isOpen = true;
        this.fragments.add(new BookCityFragment());
        this.fragments.add(new HomeBookFragment());
        this.fragments.add(new InviteAndTaskFragment());
        this.fragments.add(new TabFollow());
        this.fragments.add(new MeFragment());
        ((ActivityHomeBinding) getBinding()).f10313ill.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.novelah.page.home.lIi丨I
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return HomeActivity.initView$lambda$5(this.f27876IL1Iii, menuItem);
            }
        });
        ((ActivityHomeBinding) getBinding()).f10313ill.setItemIconSize(-1);
        BottomNavigationView bottomNavigationView = ((ActivityHomeBinding) getBinding()).f10313ill;
        Intrinsics.checkNotNullExpressionValue(bottomNavigationView, "bottomNavigationView");
        disableTooltip(bottomNavigationView);
        dealHomeDialog();
        ((ActivityHomeBinding) getBinding()).f10310iILilI.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.home.HomeActivity.initView.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                int i;
                boolean z;
                super.onPageSelected(position);
                Companion companion = HomeActivity.INSTANCE;
                companion.setCurrentPosition(position);
                RelativeLayout relativeLayout = ((ActivityHomeBinding) HomeActivity.this.getBinding()).f10316;
                if (companion.getCurrentPosition() == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                relativeLayout.setVisibility(i);
                ((ActivityHomeBinding) HomeActivity.this.getBinding()).f28282iIilII1.setVisibility(8);
                HomeActivity.this.isFollowSelectAll = false;
                ((ActivityHomeBinding) HomeActivity.this.getBinding()).f10313ill.getMenu().getItem(position).setChecked(true);
                FloatAwardView floatAwardView = ((ActivityHomeBinding) HomeActivity.this.getBinding()).f10307LlIl;
                if (position == 3) {
                    z = true;
                } else {
                    z = false;
                }
                floatAwardView.setShortVideoMenu$app_StoryMorphOnlineRelease(z);
                if (position != 0 && position != 1 && position != 2 && position != 4) {
                    GetEarnPointsRewardResp value = HomeActivity.access$getMViewModel(HomeActivity.this).getVmGetEarnPointsRewardResp().getValue();
                    if (value != null) {
                        HomeActivity homeActivity = HomeActivity.this;
                        if (value.getExistTask() == 1 && !Intrinsics.areEqual(MMKVUtils.INSTANCE.getString(SpKeyConstantKt.CLOSE_EARN_POINTS_REWARD, ""), llL1ii.ILil())) {
                            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(0);
                            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setData(value);
                            return;
                        } else {
                            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(8);
                            return;
                        }
                    }
                    ((ActivityHomeBinding) HomeActivity.this.getBinding()).f10307LlIl.setVisibility(8);
                    return;
                }
                ((ActivityHomeBinding) HomeActivity.this.getBinding()).f10307LlIl.setVisibility(8);
            }
        });
        ((ActivityHomeBinding) getBinding()).f10310iILilI.requestDisallowInterceptTouchEvent(true);
        ((ActivityHomeBinding) getBinding()).f10310iILilI.setUserInputEnabled(false);
        ((ActivityHomeBinding) getBinding()).f10310iILilI.setAdapter(new VP2Adapter(this, this.fragments));
        setActivityPlusListener(new ActivityPlusImpl() { // from class: com.novelah.page.home.HomeActivity.initView.4
            @Override // com.example.mvvm.base.ActivityPlusImpl, com.example.mvvm.base.ActivityPlusListener
            public void observeExtraKey(final BaseActivity<?> activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.OPEN_VOD_BY_URI, Object.class).mo15763IL(activity, new Observer() { // from class: com.novelah.page.home.HomeActivity$initView$4$observeExtraKey$$inlined$observe$1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(T t) {
                        if (activity.getIsFront()) {
                            App.INSTANCE.getInstance().openVodByUri(activity);
                        }
                    }
                });
            }
        });
        ((ActivityHomeBinding) getBinding()).f10305L11.IL1Iii(getResources().getDimensionPixelSize(2131165586), getResources().getDimensionPixelSize(2131165701), 0, 0);
        ((ActivityHomeBinding) getBinding()).f10307LlIl.setColseListen(new View.OnClickListener() { // from class: com.novelah.page.home.LlLI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.initView$lambda$6(this.f8863ill, view);
            }
        });
        setStatusBarUI();
        ((ActivityHomeBinding) getBinding()).f28282iIilII1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.home.ll丨L1ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.initView$lambda$7(view);
            }
        });
        ((ActivityHomeBinding) getBinding()).f10315li11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.home.lI丨lii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.initView$lambda$8(this.f8868ill, view);
            }
        });
        ((ActivityHomeBinding) getBinding()).f10303ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.home.iIi1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.initView$lambda$9(view);
            }
        });
        ((ActivityHomeBinding) getBinding()).f10313ill.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(1).getItemId());
    }

    private final void dealHomeDialog() {
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        if (mMKVUtils.getBoolean(MainConstant.SHOW_PRIVACY, true) && this.showPrivacy) {
            this.showPrivacy = false;
            PrivacyDialog.LlLI1(this);
        } else if (mMKVUtils.getBoolean(MainConstant.Guide_Select_Language, true)) {
            mMKVUtils.putBoolean(MainConstant.Guide_Select_Language, false);
        } else {
            getMViewModel().getHomeDialog();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void dealIntent(Intent intent) {
        String stringExtra = intent.getStringExtra("fragmentTag");
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1797523774:
                    if (stringExtra.equals(Tab_Me)) {
                        BottomNavigationView bottomNavigationView = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView != null) {
                            bottomNavigationView.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(4).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
                case -1004058441:
                    if (stringExtra.equals(Tab_Book_City)) {
                        BottomNavigationView bottomNavigationView2 = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView2 != null) {
                            bottomNavigationView2.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(0).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
                case -843692072:
                    if (stringExtra.equals(Tab_Flow)) {
                        BottomNavigationView bottomNavigationView3 = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView3 != null) {
                            bottomNavigationView3.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(3).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
                case -372763886:
                    if (stringExtra.equals(Tab_Short)) {
                        BottomNavigationView bottomNavigationView4 = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView4 != null) {
                            bottomNavigationView4.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(1).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
                case 1048671027:
                    if (stringExtra.equals(Tab_Invite)) {
                        this.inviteTaskValue = 0;
                        BottomNavigationView bottomNavigationView5 = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView5 != null) {
                            bottomNavigationView5.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(2).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
                case 1138226993:
                    if (stringExtra.equals(Tab_Invite_Task)) {
                        this.inviteTaskValue = 1;
                        BottomNavigationView bottomNavigationView6 = ((ActivityHomeBinding) getBinding()).f10313ill;
                        if (bottomNavigationView6 != null) {
                            bottomNavigationView6.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(2).getItemId());
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        BottomNavigationView bottomNavigationView7 = ((ActivityHomeBinding) getBinding()).f10313ill;
        if (bottomNavigationView7 != null) {
            bottomNavigationView7.setSelectedItemId(((ActivityHomeBinding) getBinding()).f10313ill.getMenu().getItem(0).getItemId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat findBaseView$lambda$3$lambda$2(HomeActivity homeActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ((ActivityHomeBinding) homeActivity.getBinding()).f28282iIilII1.setPadding(insets2.left, 0, insets2.right, insets2.bottom);
        return insets;
    }

    private final void getWakeUri(Intent intent) {
        Uri data;
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null && extras.containsKey("title") && extras.containsKey("body")) {
            PushMessageResponse pushMessageResponse = PushMessageResponse.getclazz(extras.getString("body"));
            Intrinsics.checkNotNullExpressionValue(pushMessageResponse, "getclazz(...)");
            String type = pushMessageResponse.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            int i = Integer.parseInt(type);
            try {
                if (i == 1 || i == 2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    com.novelah.util.llliI.m8553L11I(this, sb.toString(), pushMessageResponse.getUrl(), pushMessageResponse.getExtra());
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i);
                    com.novelah.util.llliI.m8553L11I(this, sb2.toString(), pushMessageResponse.getExtra(), pushMessageResponse.getExtra());
                }
            } catch (Exception unused) {
            }
        }
        if (intent.getData() == null || (data = intent.getData()) == null) {
            return;
        }
        AdJustUtil.INSTANCE.appWillOpenUrl(data, this);
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.contains$default((CharSequence) string, (CharSequence) "https://storymorph.pointsculture.com/privacy.html?", false, 2, (Object) null)) {
            String string2 = data.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (!StringsKt.contains$default((CharSequence) string2, (CharSequence) "https://storymorph.pointsculture.com/copyright.html?", false, 2, (Object) null)) {
                String string3 = data.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                if (!StringsKt.contains$default((CharSequence) string3, (CharSequence) StringsKt.replace$default("https://storymorph.pointsculture.com/privacy.html?", "?", "", false, 4, (Object) null), false, 2, (Object) null)) {
                    String string4 = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    if (!StringsKt.contains$default((CharSequence) string4, (CharSequence) StringsKt.replace$default("https://storymorph.pointsculture.com/copyright.html?", "?", "", false, 4, (Object) null), false, 2, (Object) null)) {
                        return;
                    }
                }
                LoginUtil.INSTANCE.isLogin(this);
                H5Activity.INSTANCE.open(this, data.toString(), "", true);
                return;
            }
        }
        LoginUtil.INSTANCE.isLogin(this);
        H5Activity.INSTANCE.open(this, data.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean initView$lambda$5(HomeActivity homeActivity, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ActivityHomeBinding) homeActivity.getBinding()).f10313ill.getSelectedItemId() == it.getItemId() && it.getItemId() != 2131362427) {
            return true;
        }
        if (((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.getOffscreenPageLimit() != 2) {
            ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setOffscreenPageLimit(2);
        }
        switch (it.getItemId()) {
            case R$id.item_bottom_discover /* 2131362424 */:
                currentPosition = 1;
                ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setCurrentItem(1, false);
                App.Companion companion = App.INSTANCE;
                companion.getFireBaseInstance().IL1Iii("Action", companion.getAnalyticsBundle("discover"));
                if (!MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.FIRST_OPEN_APP, true)) {
                    tryShowNotificationDialog$default(homeActivity, 0, 1, null);
                }
                break;
            case R$id.item_bottom_follow /* 2131362425 */:
                currentPosition = 3;
                ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setCurrentItem(3, false);
                App.Companion companion2 = App.INSTANCE;
                companion2.getFireBaseInstance().IL1Iii("Follow", companion2.getAnalyticsBundle("follow_top_bottom_invite"));
                break;
            case R$id.item_bottom_home /* 2131362426 */:
                currentPosition = 0;
                ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setCurrentItem(0, false);
                homeActivity.dealHomeDialog();
                App.Companion companion3 = App.INSTANCE;
                companion3.getFireBaseInstance().IL1Iii("Home", companion3.getAnalyticsBundle("bottom_home_icon"));
                if (!MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.FIRST_OPEN_APP, true)) {
                    tryShowNotificationDialog$default(homeActivity, 0, 1, null);
                }
                break;
            case R$id.item_bottom_invite /* 2131362427 */:
                App.Companion companion4 = App.INSTANCE;
                companion4.getFireBaseInstance().IL1Iii("Invite", companion4.getAnalyticsBundle("invite_top_bottom_invite"));
                if (!LoginUtil.INSTANCE.isLogin(homeActivity)) {
                    return false;
                }
                currentPosition = 2;
                ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setCurrentItem(2, false);
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.INVITE_AND_TASK, Integer.class).I1I(Integer.valueOf(homeActivity.inviteTaskValue));
                homeActivity.inviteTaskValue = 0;
                break;
                break;
            case R$id.item_bottom_me /* 2131362428 */:
                currentPosition = 4;
                ((ActivityHomeBinding) homeActivity.getBinding()).f10310iILilI.setCurrentItem(4, false);
                App.Companion companion5 = App.INSTANCE;
                companion5.getFireBaseInstance().IL1Iii("Action", companion5.getAnalyticsBundle("me"));
                homeActivity.tryShowNotificationDialog(3);
                break;
        }
        homeActivity.setStatusBarUI();
        return true;
    }

    private final boolean isHasNotification() {
        NotificationUtil notificationUtil = NotificationUtil.INSTANCE;
        return notificationUtil.isHasNotificationsPermission(this) && notificationUtil.isNotificationEnabled(this) && notificationUtil.isNotificationChannelEnabled(this, "PUSH_NOTIFY_ID");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$21(HomeViewModel homeViewModel, HomeActivity homeActivity, GetEarnPointsRewardResp getEarnPointsRewardResp) {
        if (getEarnPointsRewardResp == null || getEarnPointsRewardResp.getExistTask() != 1) {
            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(8);
        } else {
            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(0);
            ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setData(getEarnPointsRewardResp);
            int i = currentPosition;
            if (i == 0 || i == 1 || i == 2 || i == 4) {
                ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(8);
            }
            if (((ActivityHomeBinding) homeActivity.getBinding()).f28282iIilII1.getVisibility() == 0) {
                ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$22(SaveChannelOriginalInfoRes saveChannelOriginalInfoRes) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$24(final HomeActivity homeActivity, QueryTaskCardNumResponse queryTaskCardNumResponse) {
        IL1Iii.C0067IL1Iii c0067IL1IiiILL = new IL1Iii.C0067IL1Iii(homeActivity).ILL(false);
        Boolean bool = Boolean.FALSE;
        c0067IL1IiiILL.m2537IL(bool).Ilil(bool).ILil(new CardPopDialog(homeActivity, queryTaskCardNumResponse, new CardPopDialog.IL() { // from class: com.novelah.page.home.IL1Iii
            @Override // com.novelah.dialog.CardPopDialog.IL
            public final void IL1Iii() {
                HomeActivity.observe$lambda$36$lambda$24$lambda$23(this.f27874IL1Iii);
            }
        })).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$28(HomeViewModel homeViewModel, HomeActivity homeActivity, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppPopupResponse appPopupResponse = (AppPopupResponse) it.next();
                String popid = appPopupResponse.getPopid();
                if (popid != null && popid.length() != 0) {
                    long j = Long.parseLong(appPopupResponse.getBegintime());
                    long j2 = Long.parseLong(appPopupResponse.getEndtime());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
                    if (Intrinsics.areEqual(mMKVUtils.getString(MainConstant.appPopupID + appPopupResponse.getPopid(), appPopupResponse.getPopid()), appPopupResponse.getPopid())) {
                        if (jCurrentTimeMillis >= j && jCurrentTimeMillis <= j2) {
                            if (jCurrentTimeMillis - SPUtils.getLong(MainConstant.appPopupTime + appPopupResponse.getPopid(), 0L) < appPopupResponse.getPoprate() * 1000) {
                            }
                        }
                    }
                    new IL1Iii.C0067IL1Iii(homeActivity).Ilil(Boolean.TRUE).iIlLiL(Color.parseColor("#A6000000")).ILil(new AppPopDialog(homeActivity, appPopupResponse)).show();
                    mMKVUtils.putString(MainConstant.appPopupID + appPopupResponse.getPopid(), appPopupResponse.getPopid());
                    mMKVUtils.putLong(MainConstant.appPopupTime + appPopupResponse.getPopid(), Long.valueOf(jCurrentTimeMillis));
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$33(HomeActivity homeActivity, GetUserFirstTaskInfoResp getUserFirstTaskInfoResp) {
        List<TaskInfo> taskInfo;
        if (getUserFirstTaskInfoResp != null && (taskInfo = getUserFirstTaskInfoResp.getTaskInfo()) != null) {
            if (taskInfo.isEmpty()) {
                taskInfo = null;
            }
            if (taskInfo != null) {
                MMKVUtils.INSTANCE.putString(MainConstant.APP_TASK_DIALOG_SHOW_DATA, llL1ii.ILil());
                new IL1Iii.C0067IL1Iii(homeActivity).ILil(new TaskInfoListDialog(homeActivity, getUserFirstTaskInfoResp)).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$34(HomeActivity homeActivity, BuyPointResponse buyPointResponse2) {
        buyPointResponse = buyPointResponse2;
        homeActivity.initPurchaseSDK();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$36$lambda$35(HomeActivity homeActivity, GetMyApprenticeNumResponse getMyApprenticeNumResponse) {
        if (LoginUtil.INSTANCE.isLogin(homeActivity)) {
            try {
                mFriendNum = getMyApprenticeNumResponse.getTotalnum();
                isShowRedHot = getMyApprenticeNumResponse.getIsShowRedHot();
                if (getMyApprenticeNumResponse.getTotalnum() > 0) {
                    try {
                        BottomNavigationView bottomNavigationView = ((ActivityHomeBinding) homeActivity.getBinding()).f10313ill;
                        Intrinsics.checkNotNullExpressionValue(bottomNavigationView, "bottomNavigationView");
                        homeActivity.showBadgeView(bottomNavigationView, 2, getMyApprenticeNumResponse.getTotalnum());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (Intrinsics.areEqual(getMyApprenticeNumResponse.getIsShowRedHot(), "1")) {
                    BottomNavigationView bottomNavigationView2 = ((ActivityHomeBinding) homeActivity.getBinding()).f10313ill;
                    Intrinsics.checkNotNullExpressionValue(bottomNavigationView2, "bottomNavigationView");
                    homeActivity.showBadgeView(bottomNavigationView2, 2, -1);
                } else {
                    BottomNavigationView bottomNavigationView3 = ((ActivityHomeBinding) homeActivity.getBinding()).f10313ill;
                    Intrinsics.checkNotNullExpressionValue(bottomNavigationView3, "bottomNavigationView");
                    homeActivity.showBadgeView(bottomNavigationView3, 2, 0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else {
            BottomNavigationView bottomNavigationView4 = ((ActivityHomeBinding) homeActivity.getBinding()).f10313ill;
            Intrinsics.checkNotNullExpressionValue(bottomNavigationView4, "bottomNavigationView");
            homeActivity.showBadgeView(bottomNavigationView4, 2, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(HomeActivity homeActivity) {
        UserMessagingPlatformManager.INSTANCE.saveShowedGDPR();
        ADPlatformInitUtils.initAdMob(homeActivity, false, null);
        ADPlatformInitUtils.initApplovin(homeActivity, homeActivity.getString(R$string.applovin_key), false, new ADPlatformInitUtils.SdkInitListener() { // from class: com.novelah.page.home.I11li1
            @Override // com.ruite.ad.utils.ADPlatformInitUtils.SdkInitListener
            public final void onSdkInitialized() {
                HomeActivity.onCreate$lambda$1$lambda$0();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStatusBarUI() {
        int i = currentPosition;
        if (i == 1 || i == 0) {
            ((ActivityHomeBinding) getBinding()).f10306LIl.getLayoutParams().height = 0;
        } else {
            int iI1I = AbstractC0676.I1I(this);
            ViewGroup.LayoutParams layoutParams = ((ActivityHomeBinding) getBinding()).f10306LIl.getLayoutParams();
            if (iI1I == 0) {
                iI1I = getResources().getDimensionPixelOffset(2131165607);
            }
            layoutParams.height = iI1I;
        }
        if (currentPosition == 2) {
            ((ActivityHomeBinding) getBinding()).f10306LIl.setBackgroundColor(ContextCompat.getColor(this, 2131100058));
            setStatusBarState(true, ((ActivityHomeBinding) getBinding()).f10306LIl);
        } else {
            ((ActivityHomeBinding) getBinding()).f10306LIl.setBackgroundColor(ContextCompat.getColor(this, 2131099963));
            setStatusBarState(false, ((ActivityHomeBinding) getBinding()).f10306LIl);
        }
        setNavigationView(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showBadgeView(BottomNavigationView bottomNavigationView, int viewIndex, int showNumber) {
        if (this.mCountbadgeview == null) {
            this.mCountbadgeview = new QBadgeView(this).Ilil(((ActivityHomeBinding) getBinding()).f10309iI1iI).ILil(0.0f, 0.0f, true);
        }
        iIL.IL1Iii iL1Iii = this.mCountbadgeview;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(showNumber != 0 ? -1 : 0);
        }
    }

    private final void showVersionDialog(final CheckVersionRes checkVersionResponse) {
        final I1IILIIL i1iiliil = new I1IILIIL(this);
        i1iiliil.m8698L11I(checkVersionResponse.getName());
        String intro = checkVersionResponse.getIntro();
        String string = getResources().getString(2131951815);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual("1", checkVersionResponse.getImportant())) {
            string = getResources().getString(R$string.exit);
            i1iiliil.m8697IiL(false);
        }
        i1iiliil.Ilil().setText(intro);
        i1iiliil.I1I().setText(string);
        i1iiliil.m8700lLi1LL().setText(R$string.download_updates);
        i1iiliil.m8700lLi1LL().setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.home.丨lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.showVersionDialog$lambda$41(checkVersionResponse, this, view);
            }
        });
        i1iiliil.I1I().setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.home.I11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.showVersionDialog$lambda$42(checkVersionResponse, this, i1iiliil, view);
            }
        });
        i1iiliil.ILL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVersionDialog$lambda$41(CheckVersionRes checkVersionRes, HomeActivity homeActivity, View view) {
        AppUtils.INSTANCE.startBrowserGooglePlay(checkVersionRes.getUrl(), homeActivity);
        App.Companion companion = App.INSTANCE;
        companion.getFireBaseInstance().IL1Iii("Home", companion.getAnalyticsBundle("home_list_update_cancel"));
        companion.getFireBaseInstance().IL1Iii("Home", companion.getAnalyticsBundle("home_list_update"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showVersionDialog$lambda$42(CheckVersionRes checkVersionRes, HomeActivity homeActivity, I1IILIIL i1iiliil, View view) {
        if (!Intrinsics.areEqual("1", checkVersionRes.getImportant())) {
            i1iiliil.ILil();
            return;
        }
        LoginUtil.INSTANCE.logout(homeActivity);
        homeActivity.finish();
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<HomeViewModel> getViewModelClass() {
        return HomeViewModel.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeActivity.access$getMViewModel(this.this$0).getConfiguration();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FOLLOW_COUNT, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                ((ActivityHomeBinding) this.this$0.getBinding()).f10302IIiI.setColorFilter(ContextCompat.getColor(this.this$0, iIntValue > 0 ? 2131099798 : 2131099822));
                ((ActivityHomeBinding) this.this$0.getBinding()).f28280i1.setTextColor(ContextCompat.getColor(this.this$0, iIntValue > 0 ? 2131099798 : 2131099822));
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHANGE_SELECT_ALL_FOLLOW, Boolean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                this.this$0.isFollowSelectAll = ((Boolean) t).booleanValue();
                ((ActivityHomeBinding) this.this$0.getBinding()).f28279LLL.setImageResource(this.this$0.isFollowSelectAll ? R$drawable.icon_follow_select_yes : R$drawable.icon_follow_select_all_no);
                TextView textView = ((ActivityHomeBinding) this.this$0.getBinding()).f10312ili11;
                HomeActivity homeActivity = this.this$0;
                textView.setText(homeActivity.getString(homeActivity.isFollowSelectAll ? R$string.key17_fd : R$string.select_all));
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.SHOW_SELECT_DELETE_VIEW, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityHomeBinding) this.this$0.getBinding()).f28282iIilII1.setVisibility(0);
                ((ActivityHomeBinding) this.this$0.getBinding()).f10307LlIl.setVisibility(8);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.DISSHOW_SELECT_DELETE_VIEW, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityHomeBinding) this.this$0.getBinding()).f28282iIilII1.setVisibility(8);
                ((ActivityHomeBinding) this.this$0.getBinding()).f10307LlIl.setVisibility(0);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.HOME_DRAGCONTROLVIEW_SHOWSTATE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityHomeBinding) this.this$0.getBinding()).f10316.setVisibility(((Number) t).intValue());
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                HomeActivity.access$getMViewModel(this.this$0).getEarnPointsReward();
            }
        });
        final HomeViewModel mViewModel = getMViewModel();
        mViewModel.getVmGetEarnPointsRewardResp().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.I1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$21(mViewModel, this, (GetEarnPointsRewardResp) obj);
            }
        }));
        mViewModel.getVmSaveChannelOriginalInfoRes().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$22((SaveChannelOriginalInfoRes) obj);
            }
        }));
        mViewModel.getVmQueryTaskCardNumResponse().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.l丨Li1LL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$24(this.f8870ill, (QueryTaskCardNumResponse) obj);
            }
        }));
        mViewModel.getVmAppPopups().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.iI丨LLL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$28(mViewModel, this, (List) obj);
            }
        }));
        mViewModel.getVmUpdatePrivacyRes().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.I丨iL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$29(this.f8862ill, (QueryPrivacyUpdateRes) obj);
            }
        }));
        mViewModel.getVmCheckVersionRes().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$30(this.f8865ill, (CheckVersionRes) obj);
            }
        }));
        mViewModel.getVmUserFirstTaskInfoResp().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.丨il
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$33(this.f8871ill, (GetUserFirstTaskInfoResp) obj);
            }
        }));
        mViewModel.getVmBuyPointResponse().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.ILL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$34(this.f8860ill, (BuyPointResponse) obj);
            }
        }));
        mViewModel.getVmGetMyApprenticeNumResponse().observe(this, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.home.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeActivity.observe$lambda$36$lambda$35(this.f8864ill, (GetMyApprenticeNumResponse) obj);
            }
        }));
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHANG_TABLE_READNOVEL, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$observe$$inlined$observe$8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((ActivityHomeBinding) this.this$0.getBinding()).f10313ill.setSelectedItemId(((ActivityHomeBinding) this.this$0.getBinding()).f10313ill.getMenu().getItem(0).getItemId());
            }
        });
    }

    public final void requestPermission() {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add("android.permission.POST_NOTIFICATIONS");
        } else {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        p053LLLlI11.IL1Iii.IL1Iii(this).permissions(arrayList).request(new IL() { // from class: com.novelah.page.home.iIlLiL
            @Override // p271ILI.IL
            public final void IL1Iii(boolean z, List list, List list2) {
                HomeActivity.requestPermission$lambda$40(z, list, list2);
            }
        });
    }

    public static final /* synthetic */ HomeViewModel access$getMViewModel(HomeActivity homeActivity) {
        return homeActivity.getMViewModel();
    }

    private final void getPermission() {
        lLi1LL.m13184L11I(this);
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        if (mMKVUtils.getBoolean(SpKeyConstantKt.FIRST_OPEN_APP, true)) {
            mMKVUtils.putBoolean(SpKeyConstantKt.FIRST_OPEN_APP, false);
            if (!isHasNotification()) {
                mMKVUtils.putLong(SpKeyConstantKt.LAST_SHOW_NOTIFICATION_TIME, Long.valueOf(System.currentTimeMillis()));
                NotificationTipDialog.Companion.open$default(NotificationTipDialog.INSTANCE, this, 0, true, new NotificationTipDialog.DismissCallBack() { // from class: com.novelah.page.home.HomeActivity.getPermission.1
                    @Override // com.novelah.widget.dialog.NotificationTipDialog.DismissCallBack
                    public void clickDismiss() {
                        HomeActivity.this.requestPermission();
                    }

                    @Override // com.novelah.widget.dialog.NotificationTipDialog.DismissCallBack
                    public void goSetting() {
                        NotificationUtil notificationUtil = NotificationUtil.INSTANCE;
                        if (!notificationUtil.isHasNotificationsPermission(HomeActivity.this)) {
                            HomeActivity.this.requestPermission();
                            return;
                        }
                        if (!notificationUtil.isNotificationEnabled(HomeActivity.this)) {
                            notificationUtil.goToAppSettings(HomeActivity.this);
                        } else if (notificationUtil.isNotificationChannelEnabled(HomeActivity.this, "PUSH_NOTIFY_ID")) {
                            HomeActivity.this.requestPermission();
                        } else {
                            notificationUtil.goToAppNotificationChannel(HomeActivity.this, "PUSH_NOTIFY_ID");
                        }
                    }
                }, 2, null);
            } else {
                requestPermission();
            }
        }
    }

    private final void initPurchaseSDK() {
        p254lL.ILil.Ilil().m16440Ll1(getApplicationContext(), App.INSTANCE.getHandler());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$6(HomeActivity homeActivity, View view) {
        ((ActivityHomeBinding) homeActivity.getBinding()).f10307LlIl.setVisibility(8);
        MMKVUtils.INSTANCE.putString(SpKeyConstantKt.CLOSE_EARN_POINTS_REWARD, llL1ii.ILil());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$8(HomeActivity homeActivity, View view) {
        int i;
        int i2;
        if (AbstractC3169il.m8567IL(view.getId(), 300L)) {
            return;
        }
        homeActivity.isFollowSelectAll = !homeActivity.isFollowSelectAll;
        ImageView imageView = ((ActivityHomeBinding) homeActivity.getBinding()).f28279LLL;
        if (homeActivity.isFollowSelectAll) {
            i = R$drawable.icon_follow_select_yes;
        } else {
            i = R$drawable.icon_follow_select_all_no;
        }
        imageView.setImageResource(i);
        TextView textView = ((ActivityHomeBinding) homeActivity.getBinding()).f10312ili11;
        if (homeActivity.isFollowSelectAll) {
            i2 = R$string.key17_fd;
        } else {
            i2 = R$string.select_all;
        }
        textView.setText(homeActivity.getString(i2));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_ALL_FOLLOW, Boolean.class).I1I(Boolean.valueOf(homeActivity.isFollowSelectAll));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(View view) {
        if (AbstractC3169il.m8567IL(view.getId(), 300L)) {
            return;
        }
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.DELETE_SELECT_FOLLOW, String.class).I1I("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$36$lambda$24$lambda$23(HomeActivity homeActivity) {
        homeActivity.getMViewModel().getAppPopUps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$29(HomeActivity homeActivity, QueryPrivacyUpdateRes queryPrivacyUpdateRes) {
        PrivacyUpdateDialog.m8730lIiI(homeActivity, queryPrivacyUpdateRes.getTitle(), queryPrivacyUpdateRes.getContent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$36$lambda$30(HomeActivity homeActivity, CheckVersionRes checkVersionRes) {
        if (Intrinsics.areEqual(checkVersionRes.isShowWindow(), "1")) {
            Intrinsics.checkNotNull(checkVersionRes);
            homeActivity.showVersionDialog(checkVersionRes);
            return Unit.INSTANCE;
        }
        String rewardGold = checkVersionRes.getRewardGold();
        if (rewardGold != null && rewardGold.length() > 0) {
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1$lambda$0() {
        RewardAdUtil.getInstance().loadRewardAd();
    }

    private final void setNavigationView(boolean isLight) {
        int i;
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, 2131101226));
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        if (isLight) {
            i = 2131100058;
        } else {
            i = 2131099885;
        }
        if (ColorUtils.calculateLuminance(ContextCompat.getColor(this, i)) > 0.5d) {
            insetsController.setAppearanceLightNavigationBars(true);
        } else {
            insetsController.setAppearanceLightNavigationBars(false);
        }
    }

    private final void tryShowNotificationDialog(int showPos) {
        if (!isHasNotification()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - ((long) 604800000);
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            if (j > mMKVUtils.getLong(SpKeyConstantKt.LAST_SHOW_NOTIFICATION_TIME, 0L)) {
                mMKVUtils.putLong(SpKeyConstantKt.LAST_SHOW_NOTIFICATION_TIME, Long.valueOf(jCurrentTimeMillis));
                NotificationTipDialog.Companion.open$default(NotificationTipDialog.INSTANCE, this, showPos, false, null, 12, null);
            }
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        View viewFindViewById = findViewById(R$id.rl_edit_follow);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.novelah.page.home.ILil
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return HomeActivity.findBaseView$lambda$3$lambda$2(this.f27875IL1Iii, view, windowInsetsCompat);
                }
            });
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        getWakeUri(getIntent());
        getPermission();
        getMViewModel().initConfigIfNotExist();
        initPurchaseSDK();
        getMViewModel().checkPlayIntegrity();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil("INVITE_FRIEND_NUMBER", String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.home.HomeActivity$initData$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
                if (strM4426IL == null || strM4426IL.length() == 0) {
                    return;
                }
                HomeActivity.access$getMViewModel(this.this$0).gtMyApprenticeNumRequest();
            }
        });
        getMViewModel().saveAndroidRunEnvironment();
        BaseRequestSendUtil.INSTANCE.sendGoogleToken();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (System.currentTimeMillis() - this.mExitTime > 2000) {
            ILLIi.ILil(this, R$string.press_exit_again);
            this.mExitTime = System.currentTimeMillis();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ADManage.getInstance().setCurrentActivity(this);
        MainConstant.AD_LOADING_TIME = MMKVUtils.INSTANCE.getInt(MainConstant.AD_DELAY, 15) * 1000;
        UserMessagingPlatformManager.INSTANCE.initConsent(this, new Function0() { // from class: com.novelah.page.home.IL丨丨l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeActivity.onCreate$lambda$1(this.f8861ill);
            }
        });
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setNavigationBarColor(-1);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        p254lL.ILil.Ilil().m16438IL();
        ADManage.getInstance().setCurrentActivity(null);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        getWakeUri(intent);
        if (intent != null) {
            dealIntent(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int i;
        RelativeLayout relativeLayout;
        super.onResume();
        getMViewModel().getEarnPointsReward();
        RelativeLayout relativeLayout2 = ((ActivityHomeBinding) getBinding()).f10316;
        if (currentPosition == 1) {
            i = 0;
        } else {
            i = 8;
        }
        relativeLayout2.setVisibility(i);
        ActivityHomeBinding activityHomeBinding = (ActivityHomeBinding) getBinding();
        if (activityHomeBinding != null && (relativeLayout = activityHomeBinding.f10316) != null) {
            FloatVideoAwardViewManager floatVideoAwardViewManager = FloatVideoAwardViewManager.INSTANCE;
            floatVideoAwardViewManager.init(this);
            floatVideoAwardViewManager.show(this, relativeLayout);
        }
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        if (strM4426IL != null && strM4426IL.length() != 0) {
            getMViewModel().gtMyApprenticeNumRequest();
        }
    }
}
