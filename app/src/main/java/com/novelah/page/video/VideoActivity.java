package com.novelah.page.video;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.OptIn;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.media3.common.util.UnstableApi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.example.mvvm.base.BaseStateLayoutModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.lxj.xpopup.enums.PopupPosition;
import com.novelah.App;
import com.novelah.busEvent.PayEvent;
import com.novelah.ext.ConvertExtKt;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.DetailShortSeriesRespKt;
import com.novelah.net.response.PlayletInfo;
import com.novelah.net.response.PlayletUrl;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.net.response.RandomPlayletListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.VotePopupInfoResp;
import com.novelah.net.response.VoteSubtitleInfo;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.page.video.adapter.RecyclerItemNormalHolder;
import com.novelah.page.video.adapter.VideoViewPageAdapter;
import com.novelah.page.video.dialog.SelectVodResolutionDialog;
import com.novelah.page.video.dialog.ShortListDialog;
import com.novelah.page.video.dialog.ShortListLandDialog;
import com.novelah.page.video.dialog.comment.PlayLetCommentDiaolg;
import com.novelah.page.video.orientation.ScreenOrientationManager;
import com.novelah.page.videoInfo.VideoInfoActivity;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityVideoLayoutBinding;
import com.novelah.util.AbstractC0676;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.util.NotificationUtil;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.llL1ii;
import com.novelah.util.xpopUp.PopupBuilder;
import com.novelah.util.xpopUp.PopupManager;
import com.novelah.widget.AdSupportCreationView;
import com.novelah.widget.dialog.AdLoadingDialog;
import com.novelah.widget.dialog.HomeReadVideoMoreDialog;
import com.novelah.widget.dialog.HomeReadVideoMoreLandDialog;
import com.novelah.widget.dialog.NotificationTipDialog;
import com.novelah.widget.floatVideoAward.FloatVideoAwardViewManager;
import com.novelah.widget.videodragview.DragControlView;
import com.ruite.ad.GoogleADConstant;
import com.ruite.easyad.interstitial.VideoAdForShortWebUtil;
import com.ruite.easyad.interstitial.VideoAdForWebUtil;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.q0.b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p248il1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u0007H\u0014J\b\u0010A\u001a\u00020>H\u0015J\u0012\u0010B\u001a\u00020>2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\u000e\u0010E\u001a\u00020>2\u0006\u0010F\u001a\u00020\u0019J\b\u0010G\u001a\u00020,H\u0016J\b\u0010H\u001a\u00020>H\u0014J\b\u0010I\u001a\u00020>H\u0016J\b\u0010J\u001a\u00020>H\u0002J\u0006\u0010K\u001a\u00020>J\b\u0010L\u001a\u00020>H\u0014J\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020NH\u0014J\n\u0010O\u001a\u0004\u0018\u00010PH\u0016J\b\u0010Q\u001a\u00020>H\u0014J\b\u0010R\u001a\u00020>H\u0014J-\u0010S\u001a\u00020>2\u0006\u0010T\u001a\u00020,2\u000e\u0010U\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0V2\u0006\u0010X\u001a\u00020YH\u0016¢\u0006\u0002\u0010ZJ\u0010\u0010[\u001a\u00020>2\u0006\u0010\\\u001a\u00020]H\u0016J\b\u0010^\u001a\u00020>H\u0002J\b\u0010_\u001a\u00020>H\u0014J\b\u0010`\u001a\u00020>H\u0016J\b\u0010a\u001a\u00020>H\u0002J\u0010\u0010b\u001a\u00020>2\u0006\u0010c\u001a\u00020,H\u0003J\b\u0010d\u001a\u00020>H\u0002J\b\u0010e\u001a\u00020>H\u0002J\u0010\u0010f\u001a\u00020>2\u0006\u0010g\u001a\u00020\rH\u0003J\b\u0010h\u001a\u00020>H\u0002J\u0010\u0010i\u001a\u00020>2\u0006\u0010j\u001a\u00020\nH\u0002J\u0010\u0010k\u001a\u00020>2\u0006\u0010l\u001a\u00020\u0007H\u0002J\b\u0010m\u001a\u00020>H\u0002J\b\u0010n\u001a\u00020>H\u0002J\b\u0010o\u001a\u00020>H\u0002J\b\u0010p\u001a\u00020>H\u0002J\b\u0010q\u001a\u00020>H\u0002J\u000e\u0010r\u001a\u00020\n2\u0006\u0010s\u001a\u00020WR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010<¨\u0006u"}, d2 = {"Lcom/novelah/page/video/VideoActivity;", "Lcom/example/mvvm/base/BaseStateLayoutModelActivity;", "Lcom/novelah/page/video/VideoViewModel;", "Lcom/novelah/storyon/databinding/ActivityVideoLayoutBinding;", "<init>", "()V", "isShowVoteDialog", "", "isShowViewSupportCreation", "setStateTime", "", "dataList", "", "Lcom/novelah/net/response/PlayletInfo;", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "viewPagerAdapter", "Lcom/novelah/page/video/adapter/VideoViewPageAdapter;", "getViewPagerAdapter", "()Lcom/novelah/page/video/adapter/VideoViewPageAdapter;", "setViewPagerAdapter", "(Lcom/novelah/page/video/adapter/VideoViewPageAdapter;)V", "mDetailShortSeriesResp", "Lcom/novelah/net/response/DetailShortSeriesResp;", "getMDetailShortSeriesResp", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "setMDetailShortSeriesResp", "(Lcom/novelah/net/response/DetailShortSeriesResp;)V", "mHandle", "Landroid/os/Handler;", "immersionRunnable", "Ljava/lang/Runnable;", "mNextShortVideoPlay", "Lcom/novelah/net/response/ShortVideoPlay;", "isGoNotificationSetting", "isShowDialog", "isBackPress", "episodeWatchedMap", "", "getEpisodeWatchedMap", "()Ljava/util/Set;", "episodeWatchedCount", "", "getEpisodeWatchedCount", "()I", "setEpisodeWatchedCount", "(I)V", "nextVotePopupInfoResp", "Lcom/novelah/net/response/VotePopupInfoResp;", "getNextVotePopupInfoResp", "()Lcom/novelah/net/response/VotePopupInfoResp;", "setNextVotePopupInfoResp", "(Lcom/novelah/net/response/VotePopupInfoResp;)V", "isOrientationChanging", "screenOrientationManager", "Lcom/novelah/page/video/orientation/ScreenOrientationManager;", "isLandscapeControlsVisible", "pendingOrientationChange", "Ljava/lang/Boolean;", "findBaseView", "", "isAppearanceLightStatusBars", "isJustPaddingBottom", "observe", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "notifyView", LandscapeVideoActivity.EXTRA_ITEM, "getLayoutRes", "initView", "onBackPressed", "backPress", "showBackAd", "initData", "getViewModelClass", "Ljava/lang/Class;", "getStateLayout", "Lcom/drake/statelayout/StateLayout;", "onPause", "onResume", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "applyPendingOrientationChange", "onDestroy", "finish", "unlockByAdVideo", "playPosition", b.b0, "notificationNextPlaylet", "openNextVideo", "startDownload", "playletInfo", "stopDownload", "onEpisodeWatched", "playletEpisodesId", "handleOrientationChange", "isLandscape", "enterLandscapeMode", "enterPortraitMode", "updateLandscapeSwitchButtonVisibility", "enterImmersiveMode", "exitImmersiveMode", "parseTimeToMillisWithFormatter", "timeString", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoActivity.kt\ncom/novelah/page/video/VideoActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1561:1\n19#2,4:1562\n19#2,4:1566\n19#2,4:1570\n19#2,4:1574\n19#2,4:1578\n19#2,4:1582\n19#2,4:1586\n19#2,4:1590\n19#2,4:1594\n19#2,4:1598\n19#2,4:1602\n19#2,4:1606\n19#2,4:1610\n19#2,4:1614\n19#2,4:1618\n19#2,4:1622\n10#2,2:1636\n10#2,2:1643\n10#2,2:1645\n1#3:1626\n360#4,7:1627\n295#4,2:1634\n1567#4:1638\n1598#4,4:1639\n295#4,2:1647\n*S KotlinDebug\n*F\n+ 1 VideoActivity.kt\ncom/novelah/page/video/VideoActivity\n*L\n206#1:1562,4\n224#1:1566,4\n230#1:1570,4\n234#1:1574,4\n266#1:1578,4\n274#1:1582,4\n291#1:1586,4\n300#1:1590,4\n311#1:1594,4\n516#1:1598,4\n526#1:1602,4\n534#1:1606,4\n547#1:1610,4\n585#1:1614,4\n592#1:1618,4\n601#1:1622,4\n1345#1:1636,2\n650#1:1643,2\n659#1:1645,2\n1161#1:1627,7\n1293#1:1634,2\n439#1:1638\n439#1:1639,4\n775#1:1647,2\n*E\n"})
public final class VideoActivity extends BaseStateLayoutModelActivity<VideoViewModel, ActivityVideoLayoutBinding> {
    private static boolean isChangeResolution;
    private static boolean isLastRead;
    private static long lastCurrentPosition;
    private static long voteLastShowTime;

    @Nullable
    private static VotePopupInfoResp votePopupInfoResp;
    private boolean isBackPress;
    private boolean isGoNotificationSetting;
    private boolean isOrientationChanging;
    private boolean isShowDialog;
    private boolean isShowViewSupportCreation;
    private boolean isShowVoteDialog;

    @Nullable
    private DetailShortSeriesResp mDetailShortSeriesResp;

    @Nullable
    private ShortVideoPlay mNextShortVideoPlay;

    @Nullable
    private VotePopupInfoResp nextVotePopupInfoResp;

    @Nullable
    private Boolean pendingOrientationChange;
    private ScreenOrientationManager screenOrientationManager;
    private long setStateTime;

    @Nullable
    private VideoViewPageAdapter viewPagerAdapter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isShowVoteToday = !Intrinsics.areEqual(llL1ii.ILil(), MMKVUtils.INSTANCE.getString(SpKeyConstantKt.VOTE_NOT_SHOW_TIME, ""));

    @NotNull
    private List<PlayletInfo> dataList = new ArrayList();

    @NotNull
    private Handler mHandle = new Handler(Looper.getMainLooper());

    @NotNull
    private Runnable immersionRunnable = new Runnable() { // from class: com.novelah.page.video.丨i1丨1丨LL
        @Override // java.lang.Runnable
        public final void run() {
            VideoActivity.immersionRunnable$lambda$0(this.f10082ill);
        }
    };

    @NotNull
    private final Set<Long> episodeWatchedMap = new LinkedHashSet();
    private int episodeWatchedCount = MMKVUtils.INSTANCE.getInt(AppConstant.WATCH_FOLLOW_THRESHOLD, 6);
    private boolean isLandscapeControlsVisible = true;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u0005J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nJ\u001e\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nJ\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u000e¨\u0006$"}, d2 = {"Lcom/novelah/page/video/VideoActivity$Companion;", "", "<init>", "()V", "isShowVoteToday", "", "()Z", "setShowVoteToday", "(Z)V", "voteLastShowTime", "", "getVoteLastShowTime", "()J", "setVoteLastShowTime", "(J)V", "isChangeResolution", "setChangeResolution", "votePopupInfoResp", "Lcom/novelah/net/response/VotePopupInfoResp;", "getVotePopupInfoResp", "()Lcom/novelah/net/response/VotePopupInfoResp;", "setVotePopupInfoResp", "(Lcom/novelah/net/response/VotePopupInfoResp;)V", "isLastRead", "setLastRead", "lastCurrentPosition", "getLastCurrentPosition", "setLastCurrentPosition", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "playId", "playNo", "getIntent", "Landroid/content/Intent;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @NotNull
        public final Intent getIntent(@NotNull Context context, long playId, long playNo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoActivity.class);
            intent.putExtra("playId", playId);
            intent.putExtra("playNo", playNo);
            return intent;
        }

        public final void open(@NotNull Context context, long playId, boolean isLastRead) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoActivity.class);
            intent.putExtra("playId", playId);
            intent.putExtra("isLastRead", isLastRead);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public static /* synthetic */ void open$default(Companion companion, Context context, long j, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            companion.open(context, j, z);
        }

        public final long getLastCurrentPosition() {
            return VideoActivity.lastCurrentPosition;
        }

        public final long getVoteLastShowTime() {
            return VideoActivity.voteLastShowTime;
        }

        @Nullable
        public final VotePopupInfoResp getVotePopupInfoResp() {
            return VideoActivity.votePopupInfoResp;
        }

        public final boolean isChangeResolution() {
            return VideoActivity.isChangeResolution;
        }

        public final boolean isLastRead() {
            return VideoActivity.isLastRead;
        }

        public final boolean isShowVoteToday() {
            return VideoActivity.isShowVoteToday;
        }

        public final void setChangeResolution(boolean z) {
            VideoActivity.isChangeResolution = z;
        }

        public final void setLastCurrentPosition(long j) {
            VideoActivity.lastCurrentPosition = j;
        }

        public final void setLastRead(boolean z) {
            VideoActivity.isLastRead = z;
        }

        public final void setShowVoteToday(boolean z) {
            VideoActivity.isShowVoteToday = z;
        }

        public final void setVoteLastShowTime(long j) {
            VideoActivity.voteLastShowTime = j;
        }

        public final void setVotePopupInfoResp(@Nullable VotePopupInfoResp votePopupInfoResp) {
            VideoActivity.votePopupInfoResp = votePopupInfoResp;
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context, long playId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoActivity.class);
            intent.putExtra("playId", playId);
            return intent;
        }

        public final void open(@NotNull Context context, long playId, long playNo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VideoActivity.class);
            intent.putExtra("playId", playId);
            intent.putExtra("playNo", playNo);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoActivity$initView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoActivity$initView$1", f = "VideoActivity.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.video.VideoActivity$initView$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.video.VideoActivity$initView$1$1", f = "VideoActivity.kt", i = {}, l = {694}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VideoActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06631(VideoActivity videoActivity, Continuation<? super C06631> continuation) {
                super(2, continuation);
                this.this$0 = videoActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06631(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    ScreenOrientationManager screenOrientationManager = this.this$0.screenOrientationManager;
                    if (screenOrientationManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                        screenOrientationManager = null;
                    }
                    StateFlow<Boolean> stateFlowIsLandscape = screenOrientationManager.isLandscape();
                    final VideoActivity videoActivity = this.this$0;
                    FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.novelah.page.video.VideoActivity.initView.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                            videoActivity.handleOrientationChange(z);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (stateFlowIsLandscape.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                throw new KotlinNothingValueException();
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoActivity videoActivity = VideoActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                C06631 c06631 = new C06631(videoActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(videoActivity, state, c06631, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleOrientationChange(boolean isLandscape) {
        this.isOrientationChanging = true;
        this.pendingOrientationChange = Boolean.valueOf(isLandscape);
        this.mHandle.postDelayed(new Runnable() { // from class: com.novelah.page.video.iIilII1
            @Override // java.lang.Runnable
            public final void run() {
                this.f10056ill.isOrientationChanging = false;
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$26(VideoActivity videoActivity, DetailShortSeriesResp detailShortSeriesResp) {
        videoActivity.mDetailShortSeriesResp = detailShortSeriesResp;
        VideoViewPageAdapter videoViewPageAdapter = videoActivity.viewPagerAdapter;
        if (videoViewPageAdapter != null) {
            videoViewPageAdapter.setDetailShortSeriesResp(detailShortSeriesResp);
        }
        DetailShortSeriesResp detailShortSeriesResp2 = videoActivity.mDetailShortSeriesResp;
        if (detailShortSeriesResp2 != null) {
            ScreenOrientationManager screenOrientationManager = videoActivity.screenOrientationManager;
            if (screenOrientationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager = null;
            }
            screenOrientationManager.setVideoSupportsLandscape(DetailShortSeriesRespKt.getSupportLandscape(detailShortSeriesResp2));
            ScreenOrientationManager screenOrientationManager2 = videoActivity.screenOrientationManager;
            if (screenOrientationManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager2 = null;
            }
            screenOrientationManager2.setSensorEnabled(DetailShortSeriesRespKt.getSupportLandscape(detailShortSeriesResp2));
            ScreenOrientationManager screenOrientationManager3 = videoActivity.screenOrientationManager;
            if (screenOrientationManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager3 = null;
            }
            if (screenOrientationManager3.isLandscape().getValue().booleanValue() && !DetailShortSeriesRespKt.getSupportLandscape(detailShortSeriesResp2)) {
                ScreenOrientationManager screenOrientationManager4 = videoActivity.screenOrientationManager;
                if (screenOrientationManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                    screenOrientationManager4 = null;
                }
                ScreenOrientationManager.switchToPortrait$default(screenOrientationManager4, false, 1, null);
            }
            videoActivity.notifyView(detailShortSeriesResp2);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28386Liil1L1l.setText(videoActivity.getString(R$string.select_episode) + " · " + videoActivity.getString(R$string.total_episode, String.valueOf(detailShortSeriesResp2.getPlayletSum())));
            videoActivity.dataList.clear();
            videoActivity.dataList.addAll(detailShortSeriesResp2.getList());
            VideoViewPageAdapter videoViewPageAdapter2 = videoActivity.viewPagerAdapter;
            if (videoViewPageAdapter2 != null) {
                videoViewPageAdapter2.notifyDataSetChanged();
            }
            List<PlayletInfo> list = videoActivity.dataList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((PlayletInfo) obj).getPlayletEpisodesId() == detailShortSeriesResp2.getLastReadPlayletEpisodesId()) {
                    i = i2;
                }
                arrayList.add(Unit.INSTANCE);
                i2 = i3;
            }
            if (videoActivity.dataList.size() > i) {
                if (videoActivity.dataList.get(i).isVip() == 0 || (videoActivity.dataList.get(i).isVip() == 1 && videoActivity.dataList.get(i).isUnlock() == 1)) {
                    if (((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getCurrentItem() != i || i <= 0) {
                        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.setCurrentItem(i, false);
                    } else {
                        videoActivity.playPosition(i);
                    }
                } else if (((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getCurrentItem() != i || i <= 0) {
                    ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.setCurrentItem(i, false);
                } else {
                    videoActivity.unlockByAdVideo();
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void findBaseView(boolean isAppearanceLightStatusBars, boolean isJustPaddingBottom) {
        super.findBaseView(isAppearanceLightStatusBars, true);
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, 2131101226));
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        insetsController.setAppearanceLightNavigationBars(false);
        insetsController.setAppearanceLightStatusBars(false);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_video_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyPendingOrientationChange() {
        Boolean bool = this.pendingOrientationChange;
        if (bool != null) {
            if (bool.booleanValue()) {
                enterLandscapeMode();
            } else {
                enterPortraitMode();
            }
            this.pendingOrientationChange = null;
        }
    }

    private final void enterImmersiveMode() {
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
    }

    private final void exitImmersiveMode() {
        new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView()).show(WindowInsetsCompat.Type.systemBars());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void immersionRunnable$lambda$0(VideoActivity videoActivity) {
        ScreenOrientationManager screenOrientationManager = videoActivity.screenOrientationManager;
        if (screenOrientationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager = null;
        }
        if (screenOrientationManager.isLandscape().getValue().booleanValue()) {
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28387i1.setVisibility(4);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28384LLL.setVisibility(4);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10556I.setVisibility(4);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10568i1I1I1l.setVisibility(4);
            return;
        }
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10566ili11.setVisibility(8);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10556I.setVisibility(4);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28384LLL.setVisibility(4);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28383LL.setVisibility(4);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28392lL.setVisibility(4);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10568i1I1I1l.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$50(VideoActivity videoActivity, View view) {
        ScreenOrientationManager screenOrientationManager = videoActivity.screenOrientationManager;
        if (screenOrientationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager = null;
        }
        if (!screenOrientationManager.isLandscape().getValue().booleanValue()) {
            videoActivity.backPress();
            return;
        }
        ScreenOrientationManager screenOrientationManager2 = videoActivity.screenOrientationManager;
        if (screenOrientationManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager2 = null;
        }
        ScreenOrientationManager.switchToPortrait$default(screenOrientationManager2, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$51(VideoActivity videoActivity, StateLayout onRefresh, Object obj) {
        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
        videoActivity.initData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void notificationNextPlaylet() {
        DetailShortSeriesResp detailShortSeriesResp = this.mDetailShortSeriesResp;
        if (detailShortSeriesResp == null || detailShortSeriesResp.getList().size() != ((ActivityVideoLayoutBinding) getBinding()).f10571l.getCurrentItem() + 1) {
            return;
        }
        NotificationUtil notificationUtil = NotificationUtil.INSTANCE;
        if (notificationUtil.isHasNotificationsPermission(this) && notificationUtil.isNotificationEnabled(this) && notificationUtil.isNotificationChannelEnabled(this, "PUSH_NOTIFY_ID")) {
            openNextVideo();
        } else {
            NotificationTipDialog.Companion.open$default(NotificationTipDialog.INSTANCE, this, 2, false, new NotificationTipDialog.DismissCallBack() { // from class: com.novelah.page.video.VideoActivity$notificationNextPlaylet$1$1
                @Override // com.novelah.widget.dialog.NotificationTipDialog.DismissCallBack
                public void clickDismiss() {
                    this.this$0.openNextVideo();
                }

                @Override // com.novelah.widget.dialog.NotificationTipDialog.DismissCallBack
                public void goSetting() {
                    this.this$0.isGoNotificationSetting = true;
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$16(VideoActivity videoActivity, VotePopupInfoResp votePopupInfoResp2) {
        if (votePopupInfoResp2 != null) {
            if (!votePopupInfoResp2.getCurrentVotes().isEmpty()) {
                for (VoteSubtitleInfo voteSubtitleInfo : votePopupInfoResp2.getCurrentVotes()) {
                    voteSubtitleInfo.setStartTimeMillis(videoActivity.parseTimeToMillisWithFormatter(voteSubtitleInfo.getStartTime()));
                    voteSubtitleInfo.setEndTimeMillis(videoActivity.parseTimeToMillisWithFormatter(voteSubtitleInfo.getEndTime()));
                }
            }
            videoActivity.nextVotePopupInfoResp = votePopupInfoResp2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$17(VideoActivity videoActivity, VotePopupInfoResp votePopupInfoResp2) {
        if (votePopupInfoResp2 != null) {
            if (!votePopupInfoResp2.getCurrentVotes().isEmpty()) {
                for (VoteSubtitleInfo voteSubtitleInfo : votePopupInfoResp2.getCurrentVotes()) {
                    voteSubtitleInfo.setStartTimeMillis(videoActivity.parseTimeToMillisWithFormatter(voteSubtitleInfo.getStartTime()));
                    voteSubtitleInfo.setEndTimeMillis(videoActivity.parseTimeToMillisWithFormatter(voteSubtitleInfo.getEndTime()));
                }
            }
            votePopupInfoResp = votePopupInfoResp2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$19(VideoActivity videoActivity, PlayletInfo playletInfo) {
        if (playletInfo != null) {
            videoActivity.startDownload(playletInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$21(VideoActivity videoActivity, ShortVideoPlay shortVideoPlay) {
        if (shortVideoPlay != null) {
            videoActivity.mNextShortVideoPlay = shortVideoPlay;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$33$lambda$23(QueryReadRewardResp queryReadRewardResp) {
        DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
        if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
            dragVideoControlView$app_StoryMorphOnlineRelease.setQueryReadRewardResp(queryReadRewardResp, EarnPointTaskPosition.VIDEO_PAGE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$30(VideoActivity videoActivity, PlayletInfo playletInfo) {
        int episodesNo;
        DetailShortSeriesResp detailShortSeriesResp = videoActivity.mDetailShortSeriesResp;
        if (detailShortSeriesResp != null && detailShortSeriesResp.getList().size() > playletInfo.getEpisodesNo() - 1) {
            detailShortSeriesResp.getList().get(episodesNo).setUnlock(playletInfo.isUnlock());
            detailShortSeriesResp.getList().get(episodesNo).setPlayletUrlList(playletInfo.getPlayletUrlList());
            videoActivity.dataList.get(episodesNo).setUnlock(playletInfo.isUnlock());
            videoActivity.dataList.get(episodesNo).setPlayletUrlList(playletInfo.getPlayletUrlList());
            detailShortSeriesResp.setLastReadEpisodesNo(playletInfo.getEpisodesNo());
            VideoViewPageAdapter videoViewPageAdapter = videoActivity.viewPagerAdapter;
            if (videoViewPageAdapter != null) {
                videoViewPageAdapter.notifyItemChanged(episodesNo);
            }
            if (((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getCurrentItem() == episodesNo) {
                videoActivity.playPosition(episodesNo);
            } else {
                ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.setCurrentItem(episodesNo, false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$32(VideoActivity videoActivity, QueryCommentNumResp queryCommentNumResp) {
        String string;
        if (queryCommentNumResp != null) {
            TextView textView = ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28391l1Lll;
            if (queryCommentNumResp.getCommentNum() > 0) {
                string = String.valueOf(queryCommentNumResp.getCommentNum());
            } else {
                string = videoActivity.getString(R$string.comment);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onEpisodeWatched(long playletEpisodesId) {
        DetailShortSeriesResp detailShortSeriesResp = this.mDetailShortSeriesResp;
        if (detailShortSeriesResp == null || detailShortSeriesResp.getPlayletCollect() == 1) {
            return;
        }
        this.episodeWatchedMap.add(Long.valueOf(playletEpisodesId));
        if (this.episodeWatchedMap.size() >= this.episodeWatchedCount) {
            detailShortSeriesResp.setPlayletCollect(1);
            ((VideoViewModel) getMViewModel()).addMyCollect(detailShortSeriesResp.getPlayletId());
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
            ((ActivityVideoLayoutBinding) getBinding()).f10557L11.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) getBinding()).f28379I1IILIIL.setText(getString(R$string.saved));
            ((ActivityVideoLayoutBinding) getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) getBinding()).f28390ill1LI1l.setText(getString(R$string.saved));
            ILLIi.I1I(this, getString(R$string.key14_fd));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openNextVideo() {
        ShortVideoPlay shortVideoPlay = this.mNextShortVideoPlay;
        if (shortVideoPlay != null) {
            if (Intrinsics.areEqual(shortVideoPlay.getFromChannel(), "fameink")) {
                Companion.open$default(INSTANCE, this, shortVideoPlay.getPlayletId(), false, 4, null);
            }
            finish();
        }
    }

    @OptIn(markerClass = {UnstableApi.class})
    private final void startDownload(PlayletInfo playletInfo) {
        PlayletUrl playletUrl;
        Object next;
        DetailShortSeriesResp detailShortSeriesResp = this.mDetailShortSeriesResp;
        String episodesUrl = "";
        if (detailShortSeriesResp != null && !playletInfo.getPlayletUrlList().isEmpty()) {
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            String episodesQuality = detailShortSeriesResp.getEpisodesQuality();
            if (episodesQuality == null) {
                episodesQuality = "720p";
            }
            String string = mMKVUtils.getString(SpKeyConstantKt.SHORT_RESOLUTION, episodesQuality);
            if (string.length() > 0) {
                Iterator<T> it = playletInfo.getPlayletUrlList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(string, ((PlayletUrl) next).getEpisodesQuality())) {
                            break;
                        }
                    }
                }
                playletUrl = (PlayletUrl) next;
            } else {
                playletUrl = null;
            }
            if ((playletUrl != null ? playletUrl.getEpisodesUrl() : null) != null) {
                episodesUrl = playletUrl.getEpisodesUrl();
            } else if (!playletInfo.getPlayletUrlList().isEmpty()) {
                episodesUrl = playletInfo.getPlayletUrlList().get(0).getEpisodesUrl();
            }
        }
        if (episodesUrl.length() != 0 && StringsKt.startsWith$default(episodesUrl, "https", false, 2, (Object) null)) {
            p125i.Lil.IL1Iii();
        }
    }

    private final void stopDownload() {
        PreloadManager.INSTANCE.stopAll();
    }

    private final void unlockByAdVideo() {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!LoginUtil.INSTANCE.isLogin(this) || (detailShortSeriesResp = this.mDetailShortSeriesResp) == null) {
            return;
        }
        AdLoadingDialog.INSTANCE.showDialong(this, true, GoogleADConstant.UNLOCK_SHORT_PLAY, false, detailShortSeriesResp.getPlayletId(), new AdLoadingDialog.AdDismiss() { // from class: com.novelah.page.video.VideoActivity$unlockByAdVideo$1$1
            @Override // com.novelah.widget.dialog.AdLoadingDialog.AdDismiss
            public void dismissAd(boolean isSuccess) {
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp != null) {
                    VideoActivity videoActivity = this.this$0;
                    Iterator<PlayletInfo> it = mDetailShortSeriesResp.getList().iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                            break;
                        }
                        PlayletInfo next = it.next();
                        if (next.isVip() == 1 && next.isUnlock() != 1) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i == -1 || i >= mDetailShortSeriesResp.getList().size()) {
                        return;
                    }
                    VideoActivity.access$getMViewModel(videoActivity).unlockShortSeries(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i), isSuccess);
                }
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        HomeActivity.Companion companion = HomeActivity.INSTANCE;
        if (!companion.isOpen()) {
            companion.open(this);
        }
        super.finish();
    }

    @NotNull
    public final List<PlayletInfo> getDataList() {
        return this.dataList;
    }

    public final int getEpisodeWatchedCount() {
        return this.episodeWatchedCount;
    }

    @NotNull
    public final Set<Long> getEpisodeWatchedMap() {
        return this.episodeWatchedMap;
    }

    @Nullable
    public final DetailShortSeriesResp getMDetailShortSeriesResp() {
        return this.mDetailShortSeriesResp;
    }

    @Nullable
    public final VotePopupInfoResp getNextVotePopupInfoResp() {
        return this.nextVotePopupInfoResp;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<VideoViewModel> getViewModelClass() {
        return VideoViewModel.class;
    }

    @Nullable
    public final VideoViewPageAdapter getViewPagerAdapter() {
        return this.viewPagerAdapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ScreenOrientationManager screenOrientationManager = new ScreenOrientationManager(this);
        this.screenOrientationManager = screenOrientationManager;
        screenOrientationManager.init(false);
        ScreenOrientationManager screenOrientationManager2 = null;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        ((ActivityVideoLayoutBinding) getBinding()).f10556I.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.ili丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$50(this.f10063ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1.setLoadingLayout(R$layout.loading_view_night);
        ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1.setEmptyLayout(R$layout.empty_view_night);
        ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1.setErrorLayout(R$layout.error_view_night);
        ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1.onRefresh(new Function2() { // from class: com.novelah.page.video.iI
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VideoActivity.initView$lambda$51(this.f10055ill, (StateLayout) obj, obj2);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1.setRetryIds(R$id.ll_empty_bg);
        RelativeLayout relativeLayout = ((ActivityVideoLayoutBinding) getBinding()).f10567ill;
        FloatVideoAwardViewManager floatVideoAwardViewManager = FloatVideoAwardViewManager.INSTANCE;
        floatVideoAwardViewManager.init(this);
        Intrinsics.checkNotNull(relativeLayout);
        floatVideoAwardViewManager.show(this, relativeLayout);
        lLi1LL.ILil(p087i1ii.ILil.class);
        p125i.Lil.ILil(p087i1ii.I1I.class);
        List<PlayletInfo> list = this.dataList;
        ScreenOrientationManager screenOrientationManager3 = this.screenOrientationManager;
        if (screenOrientationManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
        } else {
            screenOrientationManager2 = screenOrientationManager3;
        }
        this.viewPagerAdapter = new VideoViewPageAdapter(list, this, screenOrientationManager2);
        ((ActivityVideoLayoutBinding) getBinding()).f10571l.setOrientation(1);
        ((ActivityVideoLayoutBinding) getBinding()).f10571l.setAdapter(this.viewPagerAdapter);
        ((ActivityVideoLayoutBinding) getBinding()).f10571l.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.video.VideoActivity.initView.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                p236i1iIiI.I1I.iIilII1();
                VideoActivity.this.playPosition(position);
                ((ActivityVideoLayoutBinding) VideoActivity.this.getBinding()).f105751iIl.setVisibility(8);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f10553I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$54(this.f9975ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f105751iIl.setVisibility(8);
        ((ActivityVideoLayoutBinding) getBinding()).f105751iIl.setClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.I丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$55(this.f9957ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f28384LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$58(this.f10062ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f10555ILLIi.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.iI丨Li丨lI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$60(this.f10061ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f28383LL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.L1iI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$62(this.f9964ill, view);
            }
        });
        if (com.example.mvvm.utils.Lil.Ilil()) {
            ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setVisibility(8);
        } else {
            ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setVisibility(0);
        }
        ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$63(this.f10073ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f10559LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.l1Lll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$64(this.f10068ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f10560LlLiLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.I1IILIIL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$66(this.f9950ill, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f10558LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.LI丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.initView$lambda$68(this.f9966ill, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void notifyView(@NotNull final DetailShortSeriesResp item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TextView tvVideoTitle = ((ActivityVideoLayoutBinding) getBinding()).f28383LL;
        Intrinsics.checkNotNullExpressionValue(tvVideoTitle, "tvVideoTitle");
        ConvertExtKt.setEndIconText$default(tvVideoTitle, item.getPlayletName(), R$drawable.icon_right_arrow_white, 2, 10, 0, 16, null);
        ((ActivityVideoLayoutBinding) getBinding()).f105741.setText(item.getPlayletName());
        ((ActivityVideoLayoutBinding) getBinding()).f28385LiL1.setText(getString(R$string.key4_fd, String.valueOf(item.getLastReadEpisodesNo())));
        ImageView imageView = ((ActivityVideoLayoutBinding) getBinding()).f10557L11;
        if (item.getPlayletCollect() == 0) {
            imageView.setImageResource(R$drawable.icon_follow_no);
            ((ActivityVideoLayoutBinding) getBinding()).f28379I1IILIIL.setText(getString(R$string.save));
            ((ActivityVideoLayoutBinding) getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_no);
            ((ActivityVideoLayoutBinding) getBinding()).f28390ill1LI1l.setText(getString(R$string.save));
        } else {
            imageView.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) getBinding()).f28379I1IILIIL.setText(getString(R$string.saved));
            ((ActivityVideoLayoutBinding) getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) getBinding()).f28390ill1LI1l.setText(getString(R$string.saved));
        }
        ((ActivityVideoLayoutBinding) getBinding()).f10557L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.ill1LI1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.notifyView$lambda$48(item, this, view);
            }
        });
        ((ActivityVideoLayoutBinding) getBinding()).f28388iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.lIIiIlL丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoActivity.notifyView$lambda$49(this.f10069ill, item, view);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isOrientationChanging) {
            return;
        }
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager = null;
        }
        if (screenOrientationManager.isLandscape().getValue().booleanValue()) {
            ScreenOrientationManager screenOrientationManager2 = this.screenOrientationManager;
            if (screenOrientationManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager2 = null;
            }
            ScreenOrientationManager.switchToPortrait$default(screenOrientationManager2, false, 1, null);
            return;
        }
        if (p236i1iIiI.I1I.m16316lliiI1(this)) {
            return;
        }
        if (this.isBackPress) {
            super.onBackPressed();
        }
        backPress();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        PopupManager.INSTANCE.dismissAll();
        this.mHandle.post(new Runnable() { // from class: com.novelah.page.video.ILL丨Ii
            @Override // java.lang.Runnable
            public final void run() {
                this.f9955ill.applyPendingOrientationChange();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NotificationUtil.INSTANCE.getNotificationsPermission()) {
            if ((grantResults.length == 0) || grantResults[0] != 0) {
                openNextVideo();
            } else {
                openNextVideo();
            }
        }
    }

    public final long parseTimeToMillisWithFormatter(@NotNull String timeString) {
        Intrinsics.checkNotNullParameter(timeString, "timeString");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss,SSS");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            Date date = simpleDateFormat.parse(timeString);
            if (date != null) {
                return date.getTime();
            }
        } catch (Exception unused) {
        }
        return 0L;
    }

    public final void setDataList(@NotNull List<PlayletInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    public final void setEpisodeWatchedCount(int i) {
        this.episodeWatchedCount = i;
    }

    public final void setMDetailShortSeriesResp(@Nullable DetailShortSeriesResp detailShortSeriesResp) {
        this.mDetailShortSeriesResp = detailShortSeriesResp;
    }

    public final void setNextVotePopupInfoResp(@Nullable VotePopupInfoResp votePopupInfoResp2) {
        this.nextVotePopupInfoResp = votePopupInfoResp2;
    }

    public final void setViewPagerAdapter(@Nullable VideoViewPageAdapter videoViewPageAdapter) {
        this.viewPagerAdapter = videoViewPageAdapter;
    }

    public final void showBackAd() {
        AdLoadingDialog.INSTANCE.showDialong(this, false, GoogleADConstant.EXIT_SHORT_PLAY_DETAILS, false, (16 & 16) != 0 ? 0L : 0L, new AdLoadingDialog.AdDismiss() { // from class: com.novelah.page.video.VideoActivity.showBackAd.1
            @Override // com.novelah.widget.dialog.AdLoadingDialog.AdDismiss
            public void dismissAd(boolean isSuccess) {
                VideoActivity.this.finish();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ VideoViewModel access$getMViewModel(VideoActivity videoActivity) {
        return (VideoViewModel) videoActivity.getMViewModel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void backPress() {
        DetailShortSeriesResp detailShortSeriesResp;
        p236i1iIiI.I1I.iIilII1();
        if (!this.isBackPress) {
            this.isBackPress = true;
            if (((VideoViewModel) getMViewModel()).getVmRandomPlayletListResp().getValue() != null && (detailShortSeriesResp = this.mDetailShortSeriesResp) != null) {
                if (detailShortSeriesResp != null) {
                    RandomPlayletListResp value = ((VideoViewModel) getMViewModel()).getVmRandomPlayletListResp().getValue();
                    Intrinsics.checkNotNull(value);
                    RandomPlayletListResp randomPlayletListResp = value;
                    if (detailShortSeriesResp.getLastReadEpisodesNo() >= detailShortSeriesResp.getPlayletSum() / 2) {
                        if (randomPlayletListResp.getShortLikeSeriesList().isEmpty()) {
                            showBackAd();
                            return;
                        } else {
                            randomPlayletListResp.setShowTitle(randomPlayletListResp.getLikeTitle());
                            randomPlayletListResp.setShowShortSeriesList(randomPlayletListResp.getShortLikeSeriesList());
                        }
                    } else if (randomPlayletListResp.getShortSeriesList().isEmpty()) {
                        showBackAd();
                        return;
                    } else if (System.currentTimeMillis() - MMKVUtils.INSTANCE.getLong(AppConstant.PLAY_INTERVAL_TIME, 0L) < randomPlayletListResp.getIntervalTime() * 1000) {
                        showBackAd();
                        return;
                    } else {
                        randomPlayletListResp.setShowTitle(randomPlayletListResp.getTitle());
                        randomPlayletListResp.setShowShortSeriesList(randomPlayletListResp.getShortSeriesList());
                    }
                    if (!randomPlayletListResp.getShowShortSeriesList().isEmpty()) {
                        p236i1iIiI.I1I.m16315iI1iI();
                        ((ActivityVideoLayoutBinding) getBinding()).f10564iILilI.setRandomPlayletListResp(randomPlayletListResp);
                        return;
                    } else {
                        showBackAd();
                        return;
                    }
                }
                showBackAd();
                return;
            }
            showBackAd();
            return;
        }
        showBackAd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enterLandscapeMode() {
        ((ActivityVideoLayoutBinding) getBinding()).f10566ili11.setVisibility(8);
        ((ActivityVideoLayoutBinding) getBinding()).f10553I1L11L.setVisibility(8);
        ((ActivityVideoLayoutBinding) getBinding()).f28383LL.setVisibility(8);
        ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setVisibility(8);
        ((ActivityVideoLayoutBinding) getBinding()).f10567ill.setVisibility(4);
        ((ActivityVideoLayoutBinding) getBinding()).f10568i1I1I1l.setVisibility(4);
        ((ActivityVideoLayoutBinding) getBinding()).f28384LLL.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f10556I.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f28387i1.setVisibility(0);
        this.isLandscapeControlsVisible = true;
        if (p236i1iIiI.I1I.LLL().isPlaying()) {
            this.mHandle.removeCallbacks(this.immersionRunnable);
            this.mHandle.postDelayed(this.immersionRunnable, 3000L);
        }
        updateLandscapeSwitchButtonVisibility();
        enterImmersiveMode();
        ((ActivityVideoLayoutBinding) getBinding()).f10564iILilI.stopAll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enterPortraitMode() {
        ((ActivityVideoLayoutBinding) getBinding()).f10566ili11.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f10553I1L11L.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f28384LLL.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f10556I.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f28383LL.setVisibility(0);
        if (!com.example.mvvm.utils.Lil.Ilil()) {
            ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setVisibility(0);
        } else {
            ((ActivityVideoLayoutBinding) getBinding()).f28392lL.setVisibility(8);
        }
        ((ActivityVideoLayoutBinding) getBinding()).f10567ill.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f10568i1I1I1l.setVisibility(0);
        ((ActivityVideoLayoutBinding) getBinding()).f28387i1.setVisibility(8);
        this.isLandscapeControlsVisible = false;
        updateLandscapeSwitchButtonVisibility();
        if (p236i1iIiI.I1I.LLL().isPlaying()) {
            this.mHandle.removeCallbacks(this.immersionRunnable);
            this.mHandle.postDelayed(this.immersionRunnable, 3000L);
        }
        exitImmersiveMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$54(VideoActivity videoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.m8567IL(((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10553I1L11L.getId(), 600L) && (detailShortSeriesResp = videoActivity.mDetailShortSeriesResp) != null) {
            PopupBuilder.INSTANCE.Builder(videoActivity).IL1Iii(0).ILil(new ShortListDialog(videoActivity, detailShortSeriesResp)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$55(VideoActivity videoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        SubscribeActivity.INSTANCE.open(videoActivity);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f105751iIl.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$58(VideoActivity videoActivity, View view) {
        String episodesQuality;
        PlayletUrl playletUrl;
        Object next;
        int currentItem = ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getCurrentItem();
        if (videoActivity.dataList.size() > currentItem && videoActivity.dataList.get(currentItem).getPlayletUrlList().size() > 0) {
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            DetailShortSeriesResp detailShortSeriesResp = videoActivity.mDetailShortSeriesResp;
            if (detailShortSeriesResp == null || (episodesQuality = detailShortSeriesResp.getEpisodesQuality()) == null) {
                episodesQuality = "720p";
            }
            String string = mMKVUtils.getString(SpKeyConstantKt.SHORT_RESOLUTION, episodesQuality);
            if (string.length() > 0) {
                Iterator<T> it = videoActivity.dataList.get(currentItem).getPlayletUrlList().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((PlayletUrl) next).getEpisodesQuality(), string)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                playletUrl = (PlayletUrl) next;
            } else {
                playletUrl = (PlayletUrl) CollectionsKt.firstOrNull((List) videoActivity.dataList.get(currentItem).getPlayletUrlList());
            }
            PlayletUrl playletUrl2 = playletUrl;
            if (playletUrl2 == null) {
                CollectionsKt.firstOrNull((List) videoActivity.dataList.get(currentItem).getPlayletUrlList());
            }
            if (playletUrl2 != null) {
                SelectVodResolutionDialog.INSTANCE.open(videoActivity, videoActivity.dataList.get(currentItem).getPlayletUrlList(), playletUrl2, videoActivity.dataList.get(currentItem).getPlayletId(), videoActivity.dataList.get(currentItem).getPlayletEpisodesId(), new VideoActivity$initView$8$1$1(videoActivity, currentItem));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$60(VideoActivity videoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.I1I(view.getId()) && (detailShortSeriesResp = videoActivity.mDetailShortSeriesResp) != null) {
            PlayLetCommentDiaolg.INSTANCE.open(videoActivity, detailShortSeriesResp.getPlayletId(), detailShortSeriesResp.getLastReadPlayletEpisodesId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$62(VideoActivity videoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.I1I(view.getId()) && (detailShortSeriesResp = videoActivity.mDetailShortSeriesResp) != null) {
            VideoInfoActivity.INSTANCE.open(videoActivity, detailShortSeriesResp.getPlayletId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$63(VideoActivity videoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        SubscribeActivity.INSTANCE.open(videoActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$64(VideoActivity videoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10557L11.callOnClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$66(VideoActivity videoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.I1I(view.getId()) && (detailShortSeriesResp = videoActivity.mDetailShortSeriesResp) != null) {
            try {
                HomeReadVideoMoreLandDialog.INSTANCE.open(videoActivity, detailShortSeriesResp.getPlayletId(), detailShortSeriesResp.getLastReadPlayletEpisodesId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$68(VideoActivity videoActivity, View view) {
        DetailShortSeriesResp detailShortSeriesResp;
        if (!AbstractC3169il.m8567IL(view.getId(), 600L) && (detailShortSeriesResp = videoActivity.mDetailShortSeriesResp) != null) {
            PopupBuilder.INSTANCE.Builder(videoActivity).m2544llL1ii(PopupPosition.Right).m2540L11I(false).ILil(new ShortListLandDialog(videoActivity, detailShortSeriesResp)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void notifyView$lambda$48(DetailShortSeriesResp detailShortSeriesResp, VideoActivity videoActivity, View view) {
        if (detailShortSeriesResp.getPlayletCollect() == 0) {
            detailShortSeriesResp.setPlayletCollect(1);
            ((VideoViewModel) videoActivity.getMViewModel()).addMyCollect(detailShortSeriesResp.getPlayletId());
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10557L11.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28379I1IILIIL.setText(videoActivity.getString(R$string.saved));
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28390ill1LI1l.setText(videoActivity.getString(R$string.saved));
            ILLIi.I1I(videoActivity, videoActivity.getString(R$string.key5_dg));
            return;
        }
        detailShortSeriesResp.setPlayletCollect(0);
        ((VideoViewModel) videoActivity.getMViewModel()).removePlayletFavorites(detailShortSeriesResp.getPlayletId());
        Bus bus2 = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(detailShortSeriesResp.getPlayletId()));
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10557L11.setImageResource(R$drawable.icon_follow_no);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28379I1IILIIL.setText(videoActivity.getString(R$string.save));
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_no);
        ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f28390ill1LI1l.setText(videoActivity.getString(R$string.save));
        ILLIi.I1I(videoActivity, videoActivity.getString(R$string.key6_dg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyView$lambda$49(VideoActivity videoActivity, DetailShortSeriesResp detailShortSeriesResp, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                HomeReadVideoMoreDialog.INSTANCE.open(videoActivity, detailShortSeriesResp.getPlayletId(), detailShortSeriesResp.getLastReadPlayletEpisodesId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$22(VideoActivity videoActivity, PlayletInfo playletInfo) {
        if (playletInfo.isVip() == 1 && playletInfo.isUnlock() != 1) {
            if (videoActivity.isShowVoteDialog) {
                videoActivity.isShowViewSupportCreation = true;
                ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f105751iIl.setVisibility(8);
            } else {
                ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f105751iIl.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observe$lambda$33$lambda$28(VideoActivity videoActivity, PlayletInfo playletInfo) {
        if (playletInfo.isVip() != 0 && (playletInfo.isVip() != 1 || playletInfo.isUnlock() != 1)) {
            videoActivity.unlockByAdVideo();
        } else {
            DetailShortSeriesResp detailShortSeriesResp = videoActivity.mDetailShortSeriesResp;
            if (detailShortSeriesResp != null) {
                int episodesNo = playletInfo.getEpisodesNo() - 1;
                if (detailShortSeriesResp.getList().size() > episodesNo) {
                    detailShortSeriesResp.getList().get(episodesNo).setUnlock(playletInfo.isUnlock());
                    detailShortSeriesResp.getList().get(episodesNo).setPlayletUrlList(playletInfo.getPlayletUrlList());
                    videoActivity.dataList.get(episodesNo).setUnlock(playletInfo.isUnlock());
                    videoActivity.dataList.get(episodesNo).setPlayletUrlList(playletInfo.getPlayletUrlList());
                }
                detailShortSeriesResp.setLastReadEpisodesNo(playletInfo.getEpisodesNo());
                VideoViewPageAdapter videoViewPageAdapter = videoActivity.viewPagerAdapter;
                if (videoViewPageAdapter != null) {
                    videoViewPageAdapter.notifyItemChanged(episodesNo);
                }
                if (((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getCurrentItem() == episodesNo) {
                    videoActivity.playPosition(episodesNo);
                } else {
                    ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.setCurrentItem(episodesNo, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @OptIn(markerClass = {UnstableApi.class})
    public final void playPosition(final int position) {
        ((ActivityVideoLayoutBinding) getBinding()).f10565iiIIi11.updateLockedState(true);
        final DetailShortSeriesResp detailShortSeriesResp = this.mDetailShortSeriesResp;
        if (detailShortSeriesResp != null) {
            if (detailShortSeriesResp.getList().get(position).isVip() == 1 && detailShortSeriesResp.getList().get(position).isUnlock() != 1) {
                if (LoginUtil.INSTANCE.isLogin(this)) {
                    Iterator<PlayletInfo> it = detailShortSeriesResp.getList().iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            PlayletInfo next = it.next();
                            if (next.isVip() == 1 && next.isUnlock() != 1) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    ((VideoViewModel) getMViewModel()).queryShortSeries(detailShortSeriesResp, detailShortSeriesResp.getList().get(i));
                    return;
                }
                return;
            }
            ((ActivityVideoLayoutBinding) getBinding()).f10571l.postDelayed(new Runnable() { // from class: com.novelah.page.video.i1
                @Override // java.lang.Runnable
                public final void run() {
                    VideoActivity.playPosition$lambda$82$lambda$81(this.f10053ill, position, detailShortSeriesResp);
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void playPosition$lambda$82$lambda$81(VideoActivity videoActivity, int i, DetailShortSeriesResp detailShortSeriesResp) {
        View childAt = ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10571l.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            if (videoActivity.getIsFront()) {
                videoActivity.stopDownload();
                ((RecyclerItemNormalHolder) viewHolderFindViewHolderForAdapterPosition).getGsyVideoPlayer().startPlayLogic();
                DetailShortSeriesResp detailShortSeriesResp2 = videoActivity.mDetailShortSeriesResp;
                if (detailShortSeriesResp2 != null && detailShortSeriesResp2.getList().size() > i) {
                    ((ActivityVideoLayoutBinding) videoActivity.getBinding()).f10565iiIIi11.updateLockedState(false);
                    detailShortSeriesResp2.setLastReadEpisodesNo(detailShortSeriesResp2.getList().get(i).getEpisodesNo());
                    detailShortSeriesResp2.setLastReadPlayletEpisodesId(detailShortSeriesResp2.getList().get(i).getPlayletEpisodesId());
                    DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
                    if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
                        dragVideoControlView$app_StoryMorphOnlineRelease.setNowPlayItem(detailShortSeriesResp2);
                    }
                    videoActivity.notifyView(detailShortSeriesResp2);
                    ((VideoViewModel) videoActivity.getMViewModel()).saveLastRead(detailShortSeriesResp2, detailShortSeriesResp2.getList().get(i));
                    ((VideoViewModel) videoActivity.getMViewModel()).queryCommentNum(detailShortSeriesResp2.getPlayletId(), detailShortSeriesResp2.getLastReadPlayletEpisodesId());
                    videoActivity.onEpisodeWatched(detailShortSeriesResp2.getLastReadPlayletEpisodesId());
                    if (detailShortSeriesResp2.getShouldPopup()) {
                        VotePopupInfoResp votePopupInfoResp2 = videoActivity.nextVotePopupInfoResp;
                        if (votePopupInfoResp2 != null) {
                            votePopupInfoResp = votePopupInfoResp2;
                        }
                        VotePopupInfoResp votePopupInfoResp3 = votePopupInfoResp;
                        if ((votePopupInfoResp3 == null || votePopupInfoResp3 == null || detailShortSeriesResp2.getLastReadPlayletEpisodesId() != votePopupInfoResp3.getPlayletEpisodesId()) && !Intrinsics.areEqual(llL1ii.ILil(), MMKVUtils.INSTANCE.getString(SpKeyConstantKt.VOTE_NOT_SHOW_TIME, ""))) {
                            VideoViewModel.votePopupInfo$default((VideoViewModel) videoActivity.getMViewModel(), detailShortSeriesResp2, detailShortSeriesResp2.getList().get(i), false, 4, null);
                        }
                    }
                }
            } else {
                return;
            }
        }
        if (detailShortSeriesResp.getList().size() == i + 1 && videoActivity.mNextShortVideoPlay == null) {
            ((VideoViewModel) videoActivity.getMViewModel()).randomPlaylet(detailShortSeriesResp.getPlayletId(), detailShortSeriesResp.getList().get(i).getPlayletEpisodesId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void updateLandscapeSwitchButtonVisibility() {
        /*
            r5 = this;
            androidx.databinding.ViewDataBinding r0 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityVideoLayoutBinding r0 = (com.novelah.storyon.databinding.ActivityVideoLayoutBinding) r0
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f10571l
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            boolean r2 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            r3 = 0
            if (r2 == 0) goto L15
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            goto L16
        L15:
            r0 = r3
        L16:
            if (r0 == 0) goto L29
            androidx.databinding.ViewDataBinding r2 = r5.getBinding()
            com.novelah.storyon.databinding.ActivityVideoLayoutBinding r2 = (com.novelah.storyon.databinding.ActivityVideoLayoutBinding) r2
            androidx.viewpager2.widget.ViewPager2 r2 = r2.f10571l
            int r2 = r2.getCurrentItem()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r0.findViewHolderForAdapterPosition(r2)
            goto L2a
        L29:
            r0 = r3
        L2a:
            if (r0 == 0) goto L66
            boolean r2 = r0 instanceof com.novelah.page.video.adapter.RecyclerItemNormalHolder
            if (r2 == 0) goto L66
            com.novelah.net.response.DetailShortSeriesResp r2 = r5.mDetailShortSeriesResp
            if (r2 == 0) goto L3c
            boolean r2 = com.novelah.net.response.DetailShortSeriesRespKt.getSupportLandscape(r2)
            r4 = 1
            if (r2 != r4) goto L3c
            goto L3d
        L3c:
            r4 = r1
        L3d:
            com.novelah.page.video.orientation.ScreenOrientationManager r2 = r5.screenOrientationManager
            if (r2 != 0) goto L47
            java.lang.String r2 = "screenOrientationManager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L48
        L47:
            r3 = r2
        L48:
            kotlinx.coroutines.flow.StateFlow r2 = r3.isLandscape()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            com.novelah.page.video.adapter.RecyclerItemNormalHolder r0 = (com.novelah.page.video.adapter.RecyclerItemNormalHolder) r0
            android.widget.TextView r0 = r0.getTvLandscapeSwitch()
            if (r4 == 0) goto L61
            if (r2 != 0) goto L61
            goto L63
        L61:
            r1 = 8
        L63:
            r0.setVisibility(r1)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.VideoActivity.updateLandscapeSwitchButtonVisibility():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity
    @Nullable
    public StateLayout getStateLayout() {
        return ((ActivityVideoLayoutBinding) getBinding()).f28381L1iI1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        if (com.example.mvvm.utils.ILL.m4421IL(this)) {
            ILLIi.I1I(this, getString(R$string.currently_not_wifi));
        }
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() > 0) {
            ((VideoViewModel) getMViewModel()).getUserInfo(false);
        }
        long longExtra = getIntent().getLongExtra("playId", 0L);
        long longExtra2 = getIntent().getLongExtra("playNo", 0L);
        isLastRead = getIntent().getBooleanExtra("isLastRead", false);
        ((VideoViewModel) getMViewModel()).initData(longExtra, longExtra2);
        ((VideoViewModel) getMViewModel()).queryReadReward();
        ((VideoViewModel) getMViewModel()).randomPlayletList(longExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseStateLayoutModelActivity, com.example.mvvm.base.BaseViewModelActivity
    @OptIn(markerClass = {UnstableApi.class})
    public void observe() {
        super.observe();
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                if (SelfActivityManager.INSTANCE.getTopActivity() instanceof VideoActivity) {
                    if (iIntValue == 1) {
                        this.this$0.isShowDialog = false;
                        if (this.this$0.getIsFront()) {
                            p236i1iIiI.I1I.m16313I1L11L();
                            return;
                        }
                        return;
                    }
                    this.this$0.isShowDialog = true;
                    p236i1iIiI.I1I.m16315iI1iI();
                    if (((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10564iILilI.getVisibility() == 0) {
                        ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10564iILilI.stopAll();
                    }
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.APP_OPEN_AD_CLOSE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).intValue();
                if (((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10564iILilI.getVisibility() == 0) {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10564iILilI.playByAdClose();
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.GET_BOX_REFRESH_POINT, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                VideoActivity.access$getMViewModel(this.this$0).queryReadReward();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE_ACTIVITY, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                if (System.currentTimeMillis() - this.this$0.setStateTime < 50) {
                    return;
                }
                DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
                if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
                    dragVideoControlView$app_StoryMorphOnlineRelease.setState(iIntValue);
                }
                this.this$0.setStateTime = System.currentTimeMillis();
                if (iIntValue == 1) {
                    this.this$0.mHandle.postDelayed(this.this$0.immersionRunnable, 3000L);
                    return;
                }
                this.this$0.mHandle.removeCallbacks(this.this$0.immersionRunnable);
                ScreenOrientationManager screenOrientationManager = this.this$0.screenOrientationManager;
                if (screenOrientationManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                    screenOrientationManager = null;
                }
                if (screenOrientationManager.isLandscape().getValue().booleanValue()) {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28387i1.setVisibility(0);
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28384LLL.setVisibility(0);
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10556I.setVisibility(0);
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10568i1I1I1l.setVisibility(4);
                    return;
                }
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10566ili11.setVisibility(0);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10556I.setVisibility(0);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28384LLL.setVisibility(0);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28383LL.setVisibility(0);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10568i1I1I1l.setVisibility(0);
                if (com.example.mvvm.utils.Lil.Ilil()) {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28392lL.setVisibility(8);
                } else {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28392lL.setVisibility(0);
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHECK_NEXT_IS_VIP, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int i;
                int iIntValue = ((Number) t).intValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getList().size() <= (i = iIntValue + 1)) {
                    return;
                }
                VideoActivity.access$getMViewModel(this.this$0).checkShortSeriesIsvip(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i));
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHECK_NEXT_URL, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int i;
                int iIntValue = ((Number) t).intValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getList().size() <= (i = iIntValue + 1)) {
                    return;
                }
                VideoActivity.access$getMViewModel(this.this$0).preloadPlayletInfo(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i));
                if (!mDetailShortSeriesResp.getShouldPopup() || Intrinsics.areEqual(llL1ii.ILil(), MMKVUtils.INSTANCE.getString(SpKeyConstantKt.VOTE_NOT_SHOW_TIME, ""))) {
                    return;
                }
                VideoActivity.access$getMViewModel(this.this$0).votePopupInfo(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i), true);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.SAVE_WATCHED_RECORD, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).intValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp != null) {
                    VideoActivity.access$getMViewModel(this.this$0).effectivelyWatchedRecord(mDetailShortSeriesResp.getPlayletId(), mDetailShortSeriesResp.getLastReadPlayletEpisodesId());
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.PLAYLET_COMMENT_COUNT, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getPlayletId() != jLongValue) {
                    return;
                }
                VideoActivity.access$getMViewModel(this.this$0).queryCommentNum(mDetailShortSeriesResp.getPlayletId(), mDetailShortSeriesResp.getLastReadPlayletEpisodesId());
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VOTE_DIALOG_STATE, Boolean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                boolean zBooleanValue = ((Boolean) t).booleanValue();
                this.this$0.isShowVoteDialog = zBooleanValue;
                if (!zBooleanValue) {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10553I1L11L.setVisibility(0);
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10566ili11.setVisibility(0);
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10567ill.setVisibility(0);
                    View childAt = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getChildAt(0);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = ((RecyclerView) childAt).findViewHolderForAdapterPosition(((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem());
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        if (!this.this$0.getIsFront()) {
                            return;
                        }
                        Intrinsics.checkNotNull(viewHolderFindViewHolderForAdapterPosition, "null cannot be cast to non-null type com.novelah.page.video.adapter.RecyclerItemNormalHolder");
                        ((RecyclerItemNormalHolder) viewHolderFindViewHolderForAdapterPosition).getGsyVideoPlayer().getSeekBar().setVisibility(0);
                    }
                    if (this.this$0.isShowViewSupportCreation) {
                        this.this$0.isShowViewSupportCreation = false;
                        ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f105751iIl.setVisibility(0);
                        return;
                    }
                    return;
                }
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10553I1L11L.setVisibility(4);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10566ili11.setVisibility(4);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10567ill.setVisibility(4);
                View childAt2 = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getChildAt(0);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = ((RecyclerView) childAt2).findViewHolderForAdapterPosition(((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem());
                if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                    if (!this.this$0.getIsFront()) {
                        return;
                    }
                    Intrinsics.checkNotNull(viewHolderFindViewHolderForAdapterPosition2, "null cannot be cast to non-null type com.novelah.page.video.adapter.RecyclerItemNormalHolder");
                    ((RecyclerItemNormalHolder) viewHolderFindViewHolderForAdapterPosition2).getGsyVideoPlayer().getSeekBar().setVisibility(4);
                }
                AdSupportCreationView viewSupportCreation = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f105751iIl;
                Intrinsics.checkNotNullExpressionValue(viewSupportCreation, "viewSupportCreation");
                if (viewSupportCreation.getVisibility() == 0) {
                    this.this$0.isShowViewSupportCreation = true;
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f105751iIl.setVisibility(8);
                }
            }
        });
        VideoViewModel videoViewModel = (VideoViewModel) getMViewModel();
        videoViewModel.getVmNextVotePopupInfoResp().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.丨i1丨1i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$16(this.f10081ill, (VotePopupInfoResp) obj);
            }
        }));
        videoViewModel.getVmVotePopupInfoResp().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.iIl1il丨
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$17(this.f10057ill, (VotePopupInfoResp) obj);
            }
        }));
        videoViewModel.getVmPreloadPlayletInfo().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.LI11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$19(this.f9965ill, (PlayletInfo) obj);
            }
        }));
        videoViewModel.getVmNextShortVideoPlay().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.LiL1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$21(this.f9970ill, (ShortVideoPlay) obj);
            }
        }));
        videoViewModel.getVmCheckPlayletInfoIsVip().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.Liil1L1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$22(this.f9971ill, (PlayletInfo) obj);
            }
        }));
        videoViewModel.getVmQueryReadRewardResp().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.i丨1I1I1l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$23((QueryReadRewardResp) obj);
            }
        }));
        videoViewModel.getVmDetailShortSeriesResp().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.iI丨1LI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$26(this.f10059ill, (DetailShortSeriesResp) obj);
            }
        }));
        videoViewModel.getVmQueryPlayletInfo().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$28(this.f10080ill, (PlayletInfo) obj);
            }
        }));
        videoViewModel.getVmUnlockPlayletInfo().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.i丨ILiiLl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$30(this.f10067ill, (PlayletInfo) obj);
            }
        }));
        videoViewModel.getVmQueryCommentNumResp().observe(this, new VideoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.video.l丨丨i11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoActivity.observe$lambda$33$lambda$32(this.f10079ill, (QueryCommentNumResp) obj);
            }
        }));
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                PayEvent payEvent = (PayEvent) t;
                String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
                Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
                if (strM4426IL.length() > 0) {
                    VideoActivity.access$getMViewModel(this.this$0).getUserInfo(false);
                }
                if (payEvent.getState() == 1) {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28392lL.setVisibility(8);
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.NEXT_PAGE, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$11
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (this.this$0.getDataList().size() <= ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem() + 1) {
                    this.this$0.notificationNextPlaylet();
                } else {
                    ViewPager2 viewPager2 = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l;
                    viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.PLAY_BUTTON_SHORT, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || !LoginUtil.INSTANCE.isLogin(this.this$0)) {
                    return;
                }
                Iterator<PlayletInfo> it = mDetailShortSeriesResp.getList().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    PlayletInfo next = it.next();
                    if (next.isVip() == 1 && next.isUnlock() != 1) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i == -1 || i >= mDetailShortSeriesResp.getList().size()) {
                    return;
                }
                VideoActivity.access$getMViewModel(this.this$0).queryShortSeries(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i));
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.PLAY_SHORT, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                int iIntValue = ((Number) t).intValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getList().size() <= iIntValue) {
                    return;
                }
                int i = 0;
                if (mDetailShortSeriesResp.getList().get(iIntValue).isVip() == 1 && mDetailShortSeriesResp.getList().get(iIntValue).isUnlock() != 1) {
                    if (LoginUtil.INSTANCE.isLogin(this.this$0)) {
                        Iterator<PlayletInfo> it = mDetailShortSeriesResp.getList().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                break;
                            }
                            PlayletInfo next = it.next();
                            if (next.isVip() == 1 && next.isUnlock() != 1) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (i != -1 && iIntValue > i) {
                            ILLIi.ILil(this.this$0, R$string.key99_nl);
                            return;
                        } else {
                            if (i == -1 || i >= mDetailShortSeriesResp.getList().size()) {
                                return;
                            }
                            VideoActivity.access$getMViewModel(this.this$0).queryShortSeries(mDetailShortSeriesResp, mDetailShortSeriesResp.getList().get(i));
                            return;
                        }
                    }
                    return;
                }
                int i2 = iIntValue + 1;
                DetailShortSeriesResp mDetailShortSeriesResp2 = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp2 != null) {
                    mDetailShortSeriesResp2.setLastReadEpisodesNo(i2);
                }
                int currentItem = ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem();
                List<PlayletInfo> dataList = this.this$0.getDataList();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dataList, 10));
                int i3 = 0;
                for (T t2 : dataList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    if (((PlayletInfo) t2).getEpisodesNo() == i2) {
                        currentItem = i3;
                    }
                    arrayList.add(Unit.INSTANCE);
                    i3 = i4;
                }
                if (((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.getCurrentItem() == currentItem) {
                    this.this$0.playPosition(currentItem);
                } else {
                    ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10571l.setCurrentItem(currentItem, false);
                }
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, Object.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$14
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                VideoViewModel.initData$default(VideoActivity.access$getMViewModel(this.this$0), this.this$0.getIntent().getLongExtra("playId", 0L), 0L, 2, null);
                VideoActivity.access$getMViewModel(this.this$0).queryReadReward();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getPlayletId() != jLongValue) {
                    return;
                }
                DetailShortSeriesResp mDetailShortSeriesResp2 = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp2 != null) {
                    mDetailShortSeriesResp2.setPlayletCollect(1);
                }
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10557L11.setImageResource(R$drawable.icon_follow_yes);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28379I1IILIIL.setText(this.this$0.getString(R$string.saved));
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_yes);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28390ill1LI1l.setText(this.this$0.getString(R$string.saved));
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.VideoActivity$observe$$inlined$observe$16
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                long jLongValue = ((Number) t).longValue();
                DetailShortSeriesResp mDetailShortSeriesResp = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp == null || mDetailShortSeriesResp.getPlayletId() != jLongValue) {
                    return;
                }
                DetailShortSeriesResp mDetailShortSeriesResp2 = this.this$0.getMDetailShortSeriesResp();
                if (mDetailShortSeriesResp2 != null) {
                    mDetailShortSeriesResp2.setPlayletCollect(0);
                }
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10557L11.setImageResource(R$drawable.icon_follow_no);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28379I1IILIIL.setText(this.this$0.getString(R$string.save));
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f10559LlIl.setImageResource(R$drawable.icon_follow_no);
                ((ActivityVideoLayoutBinding) this.this$0.getBinding()).f28390ill1LI1l.setText(this.this$0.getString(R$string.save));
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AbstractC0676.Ilil(this, 0, null);
        p254lL.ILil.Ilil().m16440Ll1(this, App.INSTANCE.getHandler());
        VideoAdForShortWebUtil.getInstance().loadJuanBingAd(GoogleADConstant.UNLOCK_SHORT_PLAY);
        VideoAdForWebUtil.getInstance().loadJuanBingAd(GoogleADConstant.EXIT_SHORT_PLAY_DETAILS);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mHandle.removeCallbacks(this.immersionRunnable);
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager != null) {
            if (screenOrientationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager = null;
            }
            screenOrientationManager.release();
        }
        PopupManager.INSTANCE.dismissAll();
        if (!this.isBackPress) {
            p236i1iIiI.I1I.iIilII1();
        }
        stopDownload();
        votePopupInfoResp = null;
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        p236i1iIiI.I1I.m16315iI1iI();
        DragControlView dragVideoControlView$app_StoryMorphOnlineRelease = FloatVideoAwardViewManager.INSTANCE.getDragVideoControlView$app_StoryMorphOnlineRelease();
        if (dragVideoControlView$app_StoryMorphOnlineRelease != null) {
            dragVideoControlView$app_StoryMorphOnlineRelease.setState(2);
        }
        DetailShortSeriesResp detailShortSeriesResp = this.mDetailShortSeriesResp;
        if (detailShortSeriesResp != null) {
            MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
            mMKVUtils.putLong(SpKeyConstantKt.LAST_VIDEO_PLAYLETEPISODESID, Long.valueOf(detailShortSeriesResp.getLastReadPlayletEpisodesId()));
            mMKVUtils.putLong(SpKeyConstantKt.LAST_VIDEO_PROGRESS, Long.valueOf(lastCurrentPosition));
        }
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager != null) {
            if (screenOrientationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager = null;
            }
            screenOrientationManager.pause();
        }
        DetailShortSeriesResp detailShortSeriesResp2 = this.mDetailShortSeriesResp;
        if (detailShortSeriesResp2 != null) {
            if (!detailShortSeriesResp2.getShouldPopup()) {
                detailShortSeriesResp2 = null;
            }
            if (detailShortSeriesResp2 != null) {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new VideoActivity$onPause$3$1(detailShortSeriesResp2, null), 2, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        DetailShortSeriesResp detailShortSeriesResp;
        super.onResume();
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager != null) {
            if (screenOrientationManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                screenOrientationManager = null;
            }
            screenOrientationManager.resume();
        }
        if (((ActivityVideoLayoutBinding) getBinding()).f10564iILilI.getVisibility() == 0) {
            p236i1iIiI.I1I.m16315iI1iI();
        }
        if (this.isGoNotificationSetting) {
            this.isGoNotificationSetting = false;
            openNextVideo();
        }
        if (!this.isShowDialog && (detailShortSeriesResp = this.mDetailShortSeriesResp) != null) {
            PlayletInfo playletInfo = detailShortSeriesResp.getList().get(((ActivityVideoLayoutBinding) getBinding()).f10571l.getCurrentItem());
            if (playletInfo.isVip() != 1 || playletInfo.isUnlock() == 1) {
                p236i1iIiI.I1I.m16314ILLIi(false);
            }
        }
    }
}
