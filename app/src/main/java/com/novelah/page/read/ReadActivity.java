package com.novelah.page.read;

import LlIILI.IL1Iii;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.applovin.sdk.AppLovinEventTypes;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.core.BasePopupView;
import com.novelah.App;
import com.novelah.busEvent.AddOrReduceParagraphCorrectionNumByCommentBean;
import com.novelah.busEvent.AddParagraphCorrectionNumBean;
import com.novelah.busEvent.PayEvent;
import com.novelah.dialog.RewardTaskDialog;
import com.novelah.ext.ConvertExtKt;
import com.novelah.key.BusKeyKt;
import com.novelah.key.EarnPointTaskPosition;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.J2KCallBack;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.IssueCardRequest;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.Paragraph;
import com.novelah.net.response.ReadPageAdFreeResp;
import com.novelah.page.download.DownloadActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.FontSettingMenu;
import com.novelah.page.read.LlLLL;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.read.commentAndErrorDialog.CommentAndErrorDialog;
import com.novelah.page.read.dialog.GetCardNovelDialog;
import com.novelah.page.read.dialog.GetVip2Dialog;
import com.novelah.page.read.entity.AddEffectiveReadingRequest;
import com.novelah.page.read.entity.BookReviewSwitchRequest;
import com.novelah.page.read.entity.IssueCardItem;
import com.novelah.page.read.entity.QueryParagraphInformationRequest;
import com.novelah.page.read.entity.QueryParagraphInformationResponse;
import com.novelah.page.read.entity.QueryReadRewardReq;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.read.entity.QueryReadRewardTaskInfo;
import com.novelah.page.read.entity.SaveReadRewardReq;
import com.novelah.page.read.entity.SaveReadRewardResp;
import com.novelah.page.read.errorRewarded.ErrorRewardedActivity;
import com.novelah.page.read.iILLL1;
import com.novelah.page.read.view.DepthPageTransformer;
import com.novelah.page.read.view.LinearCenterSmoothScroller;
import com.novelah.page.splash.SplashActivity;
import com.novelah.page.subscribe.SubscribeActivity;
import com.novelah.page.task.net.IsJoinReadChallengeTaskReq;
import com.novelah.page.task.net.IsJoinReadChallengeTaskResp;
import com.novelah.page.task.net.SaveReadChallengeTaskTimeReq;
import com.novelah.page.task.net.SaveReadChallengeTaskTimeResp;
import com.novelah.storyon.R$anim;
import com.novelah.storyon.R$color;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityReadBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3165ILl;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.AbstractC3170LLlI1;
import com.novelah.util.EventUtils;
import com.novelah.util.GlobalUtil;
import com.novelah.util.IIiI;
import com.novelah.util.ILLIi;
import com.novelah.util.IiL;
import com.novelah.util.L111;
import com.novelah.util.L11I;
import com.novelah.util.LoginUtil;
import com.novelah.widget.CircularProgressBar;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.dialog.AdLoadingDialog;
import com.novelah.widget.dialog.AdRewardLoadingDialog;
import com.novelah.widget.dialog.AddToCollectDialog;
import com.novelah.widget.dialog.ContinueOrderDialog;
import com.novelah.widget.dialog.FreeADSuccessDialog;
import com.novelah.widget.dialog.ReportDialog;
import com.ruite.ad.ADUtil;
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.banner.BannerADUtil;
import com.ruite.ad.event.BannerLoadAdEvent;
import com.ruite.ad.mrec.MrecAdByOneUtil;
import com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.reward.RewardInterface;
import com.ruite.ad.utils.ReadUtils;
import com.ruite.ad.utils.SPUtils;
import com.ruite.ad.utils.ScreenUtils;
import com.ruite.easyad.interstitial.VideoAdForWebUtil;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.q0.b;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.zhy.adapter.recyclerview.MultiItemTypeAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import iLl.IL;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Random;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ¢\u00022\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004£\u0002¢\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010\u0013J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b1\u0010\u0013J\u001f\u00104\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u0017H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0005J\u0017\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010H\u0002¢\u0006\u0004\b:\u0010\u0013J\u0017\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010 J7\u0010B\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020\u0010H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0005J\u0017\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00062\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bM\u0010LJ\u0017\u0010O\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u0017H\u0002¢\u0006\u0004\bO\u0010 J\u0017\u0010P\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bP\u0010 J\u001f\u0010S\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00102\u0006\u0010R\u001a\u00020\u0017H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010\u0005J!\u0010X\u001a\u00020\u00062\b\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010N\u001a\u00020IH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010\u0005J\u0017\u0010[\u001a\u00020\u00172\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b]\u0010\u0005J\u0017\u0010^\u001a\u00020\u00062\u0006\u0010N\u001a\u00020IH\u0002¢\u0006\u0004\b^\u0010LJ\u000f\u0010_\u001a\u00020\u0017H\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010c\u001a\u00020\u00062\b\u0010b\u001a\u0004\u0018\u00010aH\u0014¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0006H\u0014¢\u0006\u0004\be\u0010\u0005J\u0015\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00020fH\u0014¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\u0010¢\u0006\u0004\bi\u0010#J\u000f\u0010j\u001a\u00020\u0006H\u0016¢\u0006\u0004\bj\u0010\u0005J\u0015\u0010m\u001a\u00020\u00062\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u0006H\u0014¢\u0006\u0004\bo\u0010\u0005J\u000f\u0010p\u001a\u00020\u0006H\u0014¢\u0006\u0004\bp\u0010\u0005J\r\u0010q\u001a\u00020\u0006¢\u0006\u0004\bq\u0010\u0005J\r\u0010r\u001a\u00020\u0006¢\u0006\u0004\br\u0010\u0005J\u0015\u0010t\u001a\u00020\u00062\u0006\u0010s\u001a\u00020\u0010¢\u0006\u0004\bt\u0010\u0013J\r\u0010u\u001a\u00020\u0006¢\u0006\u0004\bu\u0010\u0005J\u0017\u0010w\u001a\u00020\u00062\b\u0010v\u001a\u0004\u0018\u00010I¢\u0006\u0004\bw\u0010LJ\u000f\u0010x\u001a\u00020\u0006H\u0004¢\u0006\u0004\bx\u0010\u0005J\u0015\u0010y\u001a\u00020\u00062\u0006\u0010y\u001a\u00020\u0010¢\u0006\u0004\by\u0010\u0013J\u001d\u0010{\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u00172\u0006\u0010;\u001a\u00020\u0017¢\u0006\u0004\b{\u00105J\r\u0010|\u001a\u00020\u0006¢\u0006\u0004\b|\u0010\u0005J,\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010}\u001a\u00020\u00172\u0006\u0010~\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\u007fH\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u0005J\u0011\u0010\u0083\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0083\u0001\u0010\u0005J\u0011\u0010\u0084\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0084\u0001\u0010\u0005J\u0011\u0010\u0085\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0085\u0001\u0010\u0005J\u0011\u0010\u0086\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0086\u0001\u0010\u0005J\u0017\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u0017¢\u0006\u0005\b\u0087\u0001\u0010 J\u000f\u0010\u0088\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0088\u0001\u0010\u0005R\u001a\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0017\u0010\u008c\u0001\u001a\u00020\u00178\u0002X\u0082D¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008d\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008d\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0092\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008d\u0001R\u001a\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R4\u0010\u009a\u0001\u001a\r \u0099\u0001*\u0005\u0018\u00010\u0098\u00010\u0098\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u008d\u0001R\u001f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001f\u0010¥\u0001\u001a\n\u0012\u0005\u0012\u00030¢\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¤\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001e\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010¤\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R%\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0018\u0010\u008d\u0001\u001a\u0005\b°\u0001\u0010`\"\u0005\b±\u0001\u0010 R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010²\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010·\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010·\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010·\u0001R#\u0010¼\u0001\u001a\f\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R,\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Å\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010\u008d\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010\u008d\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010\u008d\u0001R\u0019\u0010È\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010\u008d\u0001R\u0019\u0010É\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u008d\u0001R\u0017\u0010Ê\u0001\u001a\u00020\u00178\u0002X\u0082D¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008d\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010\u0092\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010\u0092\u0001R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R!\u0010Ð\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ï\u00010¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010¤\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010×\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010\u008d\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010\u008d\u0001R\u0019\u0010Ù\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u008d\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010\u008d\u0001R\u0019\u0010Û\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010\u0092\u0001R\u0019\u0010Ü\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010\u008d\u0001R\u0019\u0010Ý\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010\u0092\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010\u008d\u0001R'\u0010ß\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bß\u0001\u0010\u008d\u0001\u001a\u0005\bà\u0001\u0010`\"\u0005\bá\u0001\u0010 R\u0019\u0010â\u0001\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R(\u0010W\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bW\u0010í\u0001\u001a\u0005\bW\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R(\u0010ñ\u0001\u001a\u00020k8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bñ\u0001\u0010ã\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0005\bô\u0001\u0010nR\u0018\u0010ö\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0019\u0010ø\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010\u0092\u0001R\u0019\u0010ù\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010\u0092\u0001R\u0019\u0010ú\u0001\u001a\u0004\u0018\u00010I8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010Î\u0001R'\u0010û\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bû\u0001\u0010\u0092\u0001\u001a\u0005\bü\u0001\u0010#\"\u0005\bý\u0001\u0010\u0013R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u001c\u0010\u0082\u0002\u001a\u0005\u0018\u00010\u0081\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001a\u0010]\u001a\u0005\u0018\u00010\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010\u0085\u0002R\u001c\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0086\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0019\u0010\u0089\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0092\u0001R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0017\u0010\u008c\u0002\u001a\u00020\u00108\u0002X\u0082D¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u0092\u0001R\u0019\u0010\u008d\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u0092\u0001R\u0018\u0010\u008f\u0002\u001a\u00030\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u0019\u0010\u0091\u0002\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0001R\u001c\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0092\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0002\u0010\u0094\u0002RO\u0010\u0097\u0002\u001a(\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0095\u0002j\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u0001`\u0096\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0002\u0010\u0098\u0002\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002\"\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0014\u0010\u009f\u0002\u001a\u00020\u00008F¢\u0006\b\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002R\u0013\u0010¡\u0002\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\b \u0002\u0010`¨\u0006¤\u0002"}, d2 = {"Lcom/novelah/page/read/ReadActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/read/ReadViewModel;", "Lcom/novelah/storyon/databinding/ActivityReadBinding;", "<init>", "()V", "", "queryChapterQuestionAnswer", "queryChapterQuestionAnswer2", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "data", "doBiz", "(Lcom/novelah/page/read/entity/QueryReadRewardResp;)V", "saveReadReward", "postTask", "createRewardInterface", "", "showDialog", "removeAd", "(Z)V", "removeAdVideo", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "", b.b0, "smoothMoveToPosition", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "Lcom/novelah/page/read/丨li1Ii1i;", "txtPage", "alertToast", "(Lcom/novelah/page/read/丨li1Ii1i;)V", "showHorizontalNativeAd", "(I)V", "showInterAd", "checkShowAddBookDialog", "()Z", "showErrorVote", "hideReadMenu", "initMenuAnim", "showSystemBar", "hideSystemBar", "changeNightAndDaySetting", "resetWhenChangeOrientation", "registerReceiver", "initWidgetBg", "initTopMenu", "isDayStyle", "initFavorites", "isAutoScroll", "refreshMenuItem", "goChapterPos", "pagePos", "skipToChapterAndPage", "(II)V", "initReadLongPressPop", "updateReadLongPressPop", MainConstant.ARTICLEREPORT, "start", "loadBook", "chapterPos", "showIcon", m.a, "addData", "pos", "skip", "addLoading", "preLoad", "(ZZIZZ)V", "prePage", "nextPage", "unKeepScreenOn", "clearSelect", "rewardError", "", "adPositionCode", "initRewardAdUtil", "(Ljava/lang/String;)V", "initAd", "type", "lockChapter", "findRecentPage", "save", "actionType", "postSaveReadRecord", "(ZI)V", "recordReadTime", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;", "isJoinReadChallengeTaskResp", "recordMinutes", "(Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;Ljava/lang/String;)V", "initAnima", "getRandomNumber", "(Ljava/lang/String;)I", "countDownTimer", "countDownTimerAnswer", "getLayoutRes", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "observe", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "isFreeAdTime", "onStart", "", "novelId", "showAddToCollectDialog", "(J)V", "initView", "initData", "changeParentStyle", "changeReadRewardStyle", "hideStatusBar", "toggleMenu", "dayAndNightUI", CmcdData.STREAMING_FORMAT_SS, "testAnimation", "initListener", "keepScreenOn", "phagraphIndex", "autoClickPos", "getUserInfo", "requestCode", "resultCode", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onResume", "onPause", "onStop", "onDestroy", "saveLastChapterReadPosition", "clear", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mMenuLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mRequestCode", "I", "comingChapterId", "animationStartPosition", "accumulatedPoints", "singleAnimationFinish", "Z", "noNeedCircular", "readSeconds", "", "progress", "F", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "valueAnimator", "Landroid/animation/ValueAnimator;", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "setValueAnimator", "(Landroid/animation/ValueAnimator;)V", "currentActionChapterPos", "", "Lcom/novelah/net/response/ChapterBean;", "mChapters", "Ljava/util/List;", "mConvertChapters", "Lcom/novelah/net/response/NovelBean;", "mBook", "Lcom/novelah/net/response/NovelBean;", "txtPageList", "Lcom/novelah/page/read/VerticalBookPageAdapter;", "pagerAdapter", "Lcom/novelah/page/read/VerticalBookPageAdapter;", "Lcom/novelah/page/read/BookViewPagerAdapter;", "pagerAdapterHorizontal", "Lcom/novelah/page/read/BookViewPagerAdapter;", "getPosition", "setPosition", "LiLl/I丨L;", "mBookService", "LiLl/I丨L;", "Landroid/view/animation/Animation;", "mTopInAnim", "Landroid/view/animation/Animation;", "mTopOutAnim", "mBottomInAnim", "mBottomOutAnim", "Lcom/novelah/page/read/MyCommonAdapter;", "chapterBeanCommonAdapter", "Lcom/novelah/page/read/MyCommonAdapter;", "Lcom/ruite/ad/reward/RewardInterface;", "rewardInterface", "Lcom/ruite/ad/reward/RewardInterface;", "getRewardInterface", "()Lcom/ruite/ad/reward/RewardInterface;", "setRewardInterface", "(Lcom/ruite/ad/reward/RewardInterface;)V", "recordScrollNumber", "recordScrollNumberHorizontal", "recordScrollNumberHorizontalInter", "randomNumberVertical", "randomNumberHorizontal", "randomNumber", "isFromVoteRecord", "isFromCorrectionRecord", "recordParagraphId", "Ljava/lang/String;", "Lcom/novelah/page/read/L丨lLLL$ILil;", "longPressMenuItems", "Lcom/novelah/page/read/L丨lLLL;", "longPressMenu", "Lcom/novelah/page/read/L丨lLLL;", "Lcom/novelah/page/read/L丨lLLL$I1I;", "longPressMenuListener", "Lcom/novelah/page/read/L丨lLLL$I1I;", "selectParagraphIndex", "oldPosition", "newState", "lastPosition", "isLongPress", "longPressChapter", "mShouldScroll", "mToPosition", TypedValues.TransitionType.S_FROM, "getFrom", "setFrom", "enterTime", "J", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Lcom/ruite/ad/banner/BannerADUtil;", "bannerADUtil", "Lcom/ruite/ad/banner/BannerADUtil;", "Lcom/novelah/page/read/EmptyView;", "ev", "Lcom/novelah/page/read/EmptyView;", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;", "()Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;", "setJoinReadChallengeTaskResp", "(Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;)V", "lastTime", "getLastTime", "()J", "setLastTime", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Runnable;", "loadAd", "autoOpenDialog", "hotCommentId", "showHighLight", "getShowHighLight", "setShowHighLight", "Landroid/animation/ObjectAnimator;", "objectAnimation", "Landroid/animation/ObjectAnimator;", "Lcom/novelah/page/read/view/LinearCenterSmoothScroller;", "scroller", "Lcom/novelah/page/read/view/LinearCenterSmoothScroller;", "Landroid/os/CountDownTimer;", "Landroid/os/CountDownTimer;", "Lkotlinx/coroutines/Job;", "countDownJob", "Lkotlinx/coroutines/Job;", "showSupportTip", "readRewardResp", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "canShowGuide", a.r.v, "Landroid/content/BroadcastReceiver;", "mReceiver", "Landroid/content/BroadcastReceiver;", "isAlive", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeResp;", "saveReadChallengeTaskTimeResp", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeResp;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "record", "Ljava/util/HashMap;", "getRecord", "()Ljava/util/HashMap;", "setRecord", "(Ljava/util/HashMap;)V", "getInstance", "()Lcom/novelah/page/read/ReadActivity;", "instance", "getTxtPagePosition", "txtPagePosition", "Companion", "XPOPLifeCallBack", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadActivity extends BaseViewModelActivity<ReadViewModel, ActivityReadBinding> {
    private static int chapterPos;
    private static int clickBuyPointChapter;
    private static int clickPage;
    private static int correctionState;
    private static int flag;
    private static IssueCardItem issueCardItem;
    private static boolean openAd;
    private static int questionId;
    private static BuyPointResponse server;
    private static boolean showGuide;
    private int accumulatedPoints;
    private int animationStartPosition;
    private boolean autoOpenDialog;
    private BannerADUtil bannerADUtil;
    private final boolean canShowGuide;
    private MyCommonAdapter<ChapterBean> chapterBeanCommonAdapter;
    private int comingChapterId;
    private Job countDownJob;
    private CountDownTimer countDownTimer;
    private int currentActionChapterPos;
    private EmptyView ev;
    private int from;
    private final String hotCommentId;
    private boolean isAlive;
    private boolean isFromCorrectionRecord;
    private boolean isFromVoteRecord;
    private IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp;
    private boolean isLongPress;
    private int lastPosition;
    private boolean load;
    private boolean loadAd;
    private int longPressChapter;
    private LlLLL longPressMenu;
    private LlLLL.I1I longPressMenuListener;
    private NovelBean mBook;
    private IL mBookService;
    private Animation mBottomInAnim;
    private Animation mBottomOutAnim;
    private LinearLayoutManager mMenuLayoutManager;
    private boolean mShouldScroll;
    private int mToPosition;
    private Animation mTopInAnim;
    private Animation mTopOutAnim;
    private int newState;
    private boolean noNeedCircular;
    private ObjectAnimator objectAnimation;
    private int oldPosition;
    private VerticalBookPageAdapter pagerAdapter;
    private BookViewPagerAdapter pagerAdapterHorizontal;
    private int position;
    private float progress;
    private final int randomNumber;
    private int randomNumberHorizontal;
    private int randomNumberVertical;
    private QueryReadRewardResp readRewardResp;
    private String recordParagraphId;
    private int recordScrollNumber;
    private int recordScrollNumberHorizontal;
    private int recordScrollNumberHorizontalInter;
    private RewardInterface rewardInterface;
    private SaveReadChallengeTaskTimeResp saveReadChallengeTaskTimeResp;
    private LinearCenterSmoothScroller scroller;
    private int selectParagraphIndex;
    private boolean showSupportTip;
    private boolean singleAnimationFinish;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = ReadActivity.class.getSimpleName();
    private static boolean loadBannerStatus = true;
    private final int mRequestCode = 12;
    private int readSeconds = 30;
    private ValueAnimator valueAnimator = ValueAnimator.ofFloat(0.0f, 100.0f);
    private final List<ChapterBean> mChapters = new ArrayList();
    private final List<ChapterBean> mConvertChapters = new ArrayList();
    private final List<li1Ii1i> txtPageList = new ArrayList();
    private final List<LlLLL.ILil> longPressMenuItems = new ArrayList();
    private long enterTime = System.currentTimeMillis();
    private final Handler handler = new Handler();
    private long lastTime = System.currentTimeMillis();
    private final Runnable runnable = new Runnable() { // from class: com.novelah.page.read.ReadActivity$runnable$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (SPUtils.getInt(MainConstant.APP_CONFIG_NOVEL_READ_POPUP_SHARE_INTERVAL_MINUTE, 0) != 0 && !TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL()) && this.this$0.mBook != null && !this.this$0.isFinishing() && !this.this$0.isDestroyed() && !App.INSTANCE.getShowShare() && !GlobalUtil.INSTANCE.hasOpenDialog()) {
                    if (!((ActivityReadBinding) this.this$0.getBinding()).f28320lL.isDrawerOpen(8388611)) {
                        ReadActivity readActivity = this.this$0;
                        NovelBean novelBean = readActivity.mBook;
                        Long lValueOf = novelBean != null ? Long.valueOf(novelBean.getNovelId()) : null;
                        StringBuilder sb = new StringBuilder();
                        sb.append(lValueOf);
                        com.novelah.widget.dialog.Ll1.I1I(readActivity, sb.toString(), true);
                    }
                    Handler handler = this.this$0.handler;
                    if (handler != null) {
                        handler.postDelayed(this, r0 * 60000);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };
    private boolean showHighLight = true;
    private final BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.novelah.page.read.ReadActivity$mReceiver$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (this.this$0.isAlive) {
                if (!Intrinsics.areEqual("android.intent.action.BATTERY_CHANGED", intent.getAction())) {
                    if (Intrinsics.areEqual("android.intent.action.TIME_TICK", intent.getAction())) {
                        try {
                            if (this.this$0.txtPageList.size() > this.this$0.getPosition()) {
                                li1Ii1i li1ii1i = (li1Ii1i) this.this$0.txtPageList.get(this.this$0.getPosition());
                                if (this.this$0.isLongPress) {
                                    return;
                                }
                                if (li1ii1i == null || ((i = li1ii1i.f9642LlIl) != 2 && i != 7)) {
                                    if (ReadUtils.isHorizontal()) {
                                        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Invalid_System_UI).I1I("");
                                    }
                                    if (ReadUtils.isVertical()) {
                                        ((ActivityReadBinding) this.this$0.getBinding()).f10393ill.invalidate();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0);
                try {
                    if (this.this$0.txtPageList.size() > this.this$0.getPosition()) {
                        li1Ii1i li1ii1i2 = (li1Ii1i) this.this$0.txtPageList.get(this.this$0.getPosition());
                        if (this.this$0.isLongPress) {
                            return;
                        }
                        if (li1ii1i2 == null || ((i2 = li1ii1i2.f9642LlIl) != 2 && i2 != 7)) {
                            if (LL1IL.ILil().f9284L111 != intExtra) {
                                LL1IL.ILil().f9284L111 = intExtra;
                                if (ReadUtils.isHorizontal()) {
                                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Invalid_System_UI).I1I("");
                                }
                            }
                            if (ReadUtils.isVertical()) {
                                ((ActivityReadBinding) this.this$0.getBinding()).f10393ill.invalidate();
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    };
    private HashMap<Integer, Integer> record = new HashMap<>();

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0010\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010BJ;\u0010C\u001a\u0004\u0018\u00010D2\u0006\u00109\u001a\u00020:2\u0010\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010EJ\u0018\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010?J,\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\b\u0010F\u001a\u0004\u0018\u00010?2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u0005JS\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0010\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u001a2\b\u0010K\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010LR\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u000fR\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001e¨\u0006M"}, d2 = {"Lcom/novelah/page/read/ReadActivity$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "correctionState", "", "getCorrectionState", "()I", "setCorrectionState", "(I)V", "chapterPos", "getChapterPos", "setChapterPos", "flag", "getFlag", "setFlag", "questionId", "getQuestionId", "setQuestionId", "showGuide", "", "getShowGuide", "()Z", "setShowGuide", "(Z)V", "openAd", "getOpenAd", "setOpenAd", "clickBuyPointChapter", "getClickBuyPointChapter", "setClickBuyPointChapter", "clickPage", "getClickPage", "setClickPage", "issueCardItem", "Lcom/novelah/page/read/entity/IssueCardItem;", "getIssueCardItem", "()Lcom/novelah/page/read/entity/IssueCardItem;", "setIssueCardItem", "(Lcom/novelah/page/read/entity/IssueCardItem;)V", "server", "Lcom/novelah/net/response/BuyPointResponse;", "getServer", "()Lcom/novelah/net/response/BuyPointResponse;", "setServer", "(Lcom/novelah/net/response/BuyPointResponse;)V", "loadBannerStatus", "getLoadBannerStatus", "setLoadBannerStatus", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "pramaChapterListData", "", "Lcom/novelah/net/response/ChapterBean;", "pramaNovelBean", "Lcom/novelah/net/response/NovelBean;", "pramaHistoryChapterId", "", "(Landroid/content/Context;Ljava/util/List;Lcom/novelah/net/response/NovelBean;Ljava/lang/Long;)V", "getIntent", "Landroid/content/Intent;", "(Landroid/content/Context;Ljava/util/List;Lcom/novelah/net/response/NovelBean;Ljava/lang/Long;)Landroid/content/Intent;", "novelBean", "fromWhere", ShareConstants.FEED_SOURCE_PARAM, "isFromCorrectionRecord", "isFromVoteRecord", "paragraphId", "(Landroid/content/Context;Ljava/util/List;Lcom/novelah/net/response/NovelBean;Ljava/lang/Long;ZZLjava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(Context context, List<? extends ChapterBean> pramaChapterListData, NovelBean pramaNovelBean, Long pramaHistoryChapterId) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (CollectionUtils.isEmpty(pramaChapterListData) || pramaNovelBean == null) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ReadActivity.class);
            IiL.ILil().I1I("chapterBeans", pramaChapterListData);
            intent.putExtra("novelBean", pramaNovelBean);
            pramaNovelBean.setHistoryChapterId(pramaHistoryChapterId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        private Companion() {
        }

        public final Intent getIntent(Context context, List<? extends ChapterBean> pramaChapterListData, NovelBean pramaNovelBean, Long pramaHistoryChapterId) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (CollectionUtils.isEmpty(pramaChapterListData) || pramaNovelBean == null) {
                return null;
            }
            Intent intent = new Intent(context, (Class<?>) ReadActivity.class);
            IiL.ILil().I1I("chapterBeans", pramaChapterListData);
            intent.putExtra("novelBean", pramaNovelBean);
            pramaNovelBean.setHistoryChapterId(pramaHistoryChapterId);
            return intent;
        }

        public final int getChapterPos() {
            return ReadActivity.chapterPos;
        }

        public final int getClickBuyPointChapter() {
            return ReadActivity.clickBuyPointChapter;
        }

        public final int getClickPage() {
            return ReadActivity.clickPage;
        }

        public final int getCorrectionState() {
            return ReadActivity.correctionState;
        }

        public final int getFlag() {
            return ReadActivity.flag;
        }

        public final IssueCardItem getIssueCardItem() {
            return ReadActivity.issueCardItem;
        }

        public final boolean getLoadBannerStatus() {
            return ReadActivity.loadBannerStatus;
        }

        public final boolean getOpenAd() {
            return ReadActivity.openAd;
        }

        public final int getQuestionId() {
            return ReadActivity.questionId;
        }

        public final BuyPointResponse getServer() {
            return ReadActivity.server;
        }

        public final boolean getShowGuide() {
            return ReadActivity.showGuide;
        }

        public final String getTAG() {
            return ReadActivity.TAG;
        }

        public final void setChapterPos(int i) {
            ReadActivity.chapterPos = i;
        }

        public final void setClickBuyPointChapter(int i) {
            ReadActivity.clickBuyPointChapter = i;
        }

        public final void setClickPage(int i) {
            ReadActivity.clickPage = i;
        }

        public final void setCorrectionState(int i) {
            ReadActivity.correctionState = i;
        }

        public final void setFlag(int i) {
            ReadActivity.flag = i;
        }

        public final void setIssueCardItem(IssueCardItem issueCardItem) {
            ReadActivity.issueCardItem = issueCardItem;
        }

        public final void setLoadBannerStatus(boolean z) {
            ReadActivity.loadBannerStatus = z;
        }

        public final void setOpenAd(boolean z) {
            ReadActivity.openAd = z;
        }

        public final void setQuestionId(int i) {
            ReadActivity.questionId = i;
        }

        public final void setServer(BuyPointResponse buyPointResponse) {
            ReadActivity.server = buyPointResponse;
        }

        public final void setShowGuide(boolean z) {
            ReadActivity.showGuide = z;
        }

        public final void open(Context context, NovelBean novelBean) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (novelBean == null) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ReadActivity.class);
            intent.putExtra("novelBean", novelBean);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        public final void open(Context context, NovelBean novelBean, String fromWhere, String source) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (novelBean == null) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ReadActivity.class);
            intent.putExtra("novelBean", novelBean);
            intent.putExtra("fromWhere", fromWhere);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, source);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        public final void open(Context context, List<? extends ChapterBean> pramaChapterListData, NovelBean pramaNovelBean, Long pramaHistoryChapterId, boolean isFromCorrectionRecord, boolean isFromVoteRecord, String paragraphId) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (CollectionUtils.isEmpty(pramaChapterListData) || pramaNovelBean == null) {
                return;
            }
            IiL.ILil().I1I("chapterBeans", pramaChapterListData);
            Intent intent = new Intent(context, (Class<?>) ReadActivity.class);
            pramaNovelBean.setHistoryChapterId(pramaHistoryChapterId);
            intent.putExtra("novelBean", pramaNovelBean);
            intent.putExtra("isFromCorrectionRecord", isFromCorrectionRecord);
            intent.putExtra("isFromVoteRecord", isFromVoteRecord);
            intent.putExtra("paragraphId", paragraphId);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/read/ReadActivity$XPOPLifeCallBack;", "Li丨I1丨II/I丨L;", "<init>", "()V", "Lcom/lxj/xpopup/core/BasePopupView;", "popupView", "", "onShow", "(Lcom/lxj/xpopup/core/BasePopupView;)V", "onDismiss", "beforeShow", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class XPOPLifeCallBack extends p131iI1II.IL {
        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void beforeShow(BasePopupView popupView) {
            Intrinsics.checkNotNullParameter(popupView, "popupView");
            super.beforeShow(popupView);
        }

        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void onDismiss(BasePopupView popupView) {
            Intrinsics.checkNotNullParameter(popupView, "popupView");
            super.onDismiss(popupView);
            GlobalUtil.INSTANCE.removeShowingDialogCount();
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Hide_System_Bar).I1I("");
        }

        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void onShow(BasePopupView popupView) {
            Intrinsics.checkNotNullParameter(popupView, "popupView");
            super.onShow(popupView);
            GlobalUtil.INSTANCE.addShowingDialogCount();
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.ReadActivity$initListener$8, reason: invalid class name */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/novelah/page/read/ReadActivity$initListener$8", "Lcom/zhy/adapter/recyclerview/MultiItemTypeAdapter$I1I;", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "onItemClick", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "i", "", "onItemLongClick", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)Z", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass8 implements MultiItemTypeAdapter.I1I {
        @Override // com.zhy.adapter.recyclerview.MultiItemTypeAdapter.I1I
        public boolean onItemLongClick(View view, RecyclerView.ViewHolder viewHolder, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            return false;
        }

        public AnonymousClass8() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onItemClick$lambda$0(ReadActivity readActivity) {
            if (LoginUtil.INSTANCE.isLogin(readActivity)) {
                SubscribeActivity.INSTANCE.open(readActivity);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.zhy.adapter.recyclerview.MultiItemTypeAdapter.I1I
        public void onItemClick(View view, RecyclerView.ViewHolder viewHolder, int index) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            if (L111.IL1Iii()) {
                ReadActivity.this.skipToChapterAndPage(index, 0);
            } else {
                try {
                    ChapterBean chapterBeanM10294IL = iLl.IiL.m10293IiL().m10294IL(((ChapterBean) ReadActivity.this.mConvertChapters.get(index)).getNovelChapterId());
                    if (chapterBeanM10294IL != null && !TextUtils.isEmpty(chapterBeanM10294IL.getFullContent()) && Intrinsics.areEqual("true", chapterBeanM10294IL.getFullContent())) {
                        int i = chapterBeanM10294IL.downloadType;
                        if (i != 1 && i != 0) {
                            String string = SPUtils.getString(MainConstant.KEY_VIPTIME, "");
                            if (TextUtils.isEmpty(string)) {
                                ReadActivity.this.skipToChapterAndPage(index, 0);
                                return;
                            }
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Intrinsics.checkNotNull(string);
                                if (jCurrentTimeMillis > Long.parseLong(string)) {
                                    IL1Iii.C0067IL1Iii c0067IL1IiiM2538IiL = new IL1Iii.C0067IL1Iii(ReadActivity.this).Ilil(Boolean.FALSE).m2545lLi1LL(false).m2538IiL(Boolean.TRUE);
                                    final ReadActivity readActivity = ReadActivity.this;
                                    c0067IL1IiiM2538IiL.ILil(new GetVip2Dialog(readActivity, new GetVip2Dialog.IL1Iii() { // from class: com.novelah.page.read.Li1丨IL1
                                        @Override // com.novelah.page.read.dialog.GetVip2Dialog.IL1Iii
                                        public final void ok() {
                                            ReadActivity.AnonymousClass8.onItemClick$lambda$0(readActivity);
                                        }
                                    })).show();
                                } else {
                                    ReadActivity.this.skipToChapterAndPage(index, 0);
                                    Unit unit = Unit.INSTANCE;
                                }
                            } catch (Exception unused) {
                                ReadActivity.this.skipToChapterAndPage(index, 0);
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        ReadActivity.this.skipToChapterAndPage(index, 0);
                        return;
                    }
                    ReadActivity.this.skipToChapterAndPage(index, 0);
                    Unit unit3 = Unit.INSTANCE;
                } catch (Exception e) {
                    e.printStackTrace();
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            ((ActivityReadBinding) ReadActivity.this.getBinding()).f28320lL.closeDrawer(8388611);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.ReadActivity$recordMinutes$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/read/ReadActivity$recordMinutes$1", "Lcom/novelah/net/J2KCallBackWithT;", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeResp;", "backT", "", "any", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C29271 implements J2KCallBackWithT<SaveReadChallengeTaskTimeResp> {
        public C29271() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void backT$lambda$1(ReadActivity readActivity, View view) {
            p2691lIii.IL1Iii.IL1Iii("TASKCENTER_SCROLL_POSITION").I1I(5);
            com.novelah.util.llliI.m8552IiL(readActivity);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.novelah.net.J2KCallBackWithT
        public void backT(SaveReadChallengeTaskTimeResp any) {
            ObjectAnimator objectAnimator;
            if (any == null || ReadActivity.this.isFinishing() || ReadActivity.this.isDestroyed()) {
                return;
            }
            ReadActivity.this.saveReadChallengeTaskTimeResp = any;
            if (any.isExpire) {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10382I.setVisibility(8);
                ObjectAnimator objectAnimator2 = ReadActivity.this.objectAnimation;
                if (objectAnimator2 != null) {
                    objectAnimator2.cancel();
                }
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10381ILLIi.setVisibility(8);
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10399li11.setImageResource(ReadSettingUtil.INSTANCE.isDay() ? R$drawable.icon_coins2 : R$drawable.icon_coins2_night);
                return;
            }
            if (any.isShowFlash && !AbstractC3165ILl.IL1Iii(any.curCompleteReadTime)) {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10382I.setVisibility(0);
                TextView textView = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10395iILiiLl;
                ReadActivity readActivity = ReadActivity.this;
                List<Integer> list = any.curCompleteReadTime;
                Integer num = list.get(list.size() - 1);
                StringBuilder sb = new StringBuilder();
                sb.append(num);
                textView.setText(readActivity.getString(R$string.Completed_reading_minutes_challenge, sb.toString()));
                Handler handler = ReadActivity.this.handler;
                if (handler != null) {
                    final ReadActivity readActivity2 = ReadActivity.this;
                    handler.postDelayed(new Runnable() { // from class: com.novelah.page.read.IIi1II
                        @Override // java.lang.Runnable
                        public final void run() {
                            ReadActivity.C29271.backT$lambda$0(readActivity2);
                        }
                    }, 4000L);
                }
            }
            if (!any.isExistBox) {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10381ILLIi.setVisibility(8);
                return;
            }
            ((ActivityReadBinding) ReadActivity.this.getBinding()).f10381ILLIi.setVisibility(0);
            if (ReadActivity.this.objectAnimation == null) {
                ReadActivity.this.initAnima();
            }
            if (!TextUtils.isEmpty(any.rewrdGold) && !Intrinsics.areEqual("0", any.rewrdGold) && (objectAnimator = ReadActivity.this.objectAnimation) != null) {
                objectAnimator.start();
            }
            ImageView imageView = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10381ILLIi;
            final ReadActivity readActivity3 = ReadActivity.this;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReadActivity.C29271.backT$lambda$1(readActivity3, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void backT$lambda$0(ReadActivity readActivity) {
            if (!readActivity.isFinishing() && !readActivity.isDestroyed()) {
                ((ActivityReadBinding) readActivity.getBinding()).f10382I.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.ReadActivity$saveReadReward$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/novelah/page/read/ReadActivity$saveReadReward$2", "Lcom/novelah/net/J2KCallBackWithT;", "Lcom/novelah/page/read/entity/SaveReadRewardResp;", "backT", "", "data", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C29292 implements J2KCallBackWithT<SaveReadRewardResp> {
        public C29292() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit backT$lambda$1(CoroutineScope it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit backT$lambda$2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.novelah.net.J2KCallBackWithT
        public void backT(SaveReadRewardResp data) {
            if (data == null) {
                ReadActivity.this.getValueAnimator().cancel();
                ReadActivity.this.singleAnimationFinish = true;
                return;
            }
            if (data.getExistTask() == 1) {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f28314Liil1L1l.setVisibility(0);
                QueryReadRewardTaskInfo taskInfo = data.getTaskInfo();
                if (taskInfo != null) {
                    ReadActivity readActivity = ReadActivity.this;
                    if (taskInfo.isCompleted() != 1 && data.getRewardGold() > 0) {
                        readActivity.testAnimation("+" + data.getRewardGold());
                    }
                    if (taskInfo.getRewardInfo() != null) {
                        ((ActivityReadBinding) readActivity.getBinding()).f104001.setText(readActivity.getString(R$string.key1_finovel));
                        ((ActivityReadBinding) readActivity.getBinding()).f28304I1.setVisibility(4);
                    } else if (taskInfo.isCompleted() == 1) {
                        readActivity.noNeedCircular = true;
                        ((ActivityReadBinding) readActivity.getBinding()).f10380IIiI.setProgressBarColor(readActivity.getResources().getColor(2131101226));
                        ((ActivityReadBinding) readActivity.getBinding()).f28304I1.setVisibility(4);
                        ((ActivityReadBinding) readActivity.getBinding()).f104001.setText("");
                    } else {
                        readActivity.noNeedCircular = false;
                        ((ActivityReadBinding) readActivity.getBinding()).f28304I1.setVisibility(0);
                        ((ActivityReadBinding) readActivity.getBinding()).f28304I1.setMax(taskInfo.getCurPartRewardGold());
                        ((ActivityReadBinding) readActivity.getBinding()).f28304I1.setProgress(taskInfo.getCurPartTotalGold() < 0 ? 0 : taskInfo.getCurPartTotalGold());
                        ((ActivityReadBinding) readActivity.getBinding()).f104001.setText(String.valueOf(taskInfo.getCurPartRewardGold() < 0 ? 0 : taskInfo.getCurPartRewardGold()));
                    }
                }
            } else {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f28314Liil1L1l.setVisibility(4);
            }
            if (data.getInterstitialPlay() == 1 && ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_CHAPTER_INSERT) && !ReadActivity.this.isFreeAdTime()) {
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f28310LIlLi.setVisibility(0);
                Job job = ReadActivity.this.countDownJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                ReadActivity readActivity2 = ReadActivity.this;
                Function1 function1 = new Function1() { // from class: com.novelah.page.read.L1li1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReadActivity.C29292.backT$lambda$1((CoroutineScope) obj);
                    }
                };
                Function1 function12 = new Function1() { // from class: com.novelah.page.read.IL11L丨
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReadActivity.C29292.backT$lambda$2((String) obj);
                    }
                };
                final ReadActivity readActivity3 = ReadActivity.this;
                readActivity2.countDownJob = ConvertExtKt.countDownByLife(readActivity2, 3, function1, function12, new Function0() { // from class: com.novelah.page.read.Li1l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReadActivity.C29292.backT$lambda$3(readActivity3);
                    }
                });
            }
            if (data.getHighestReward() == 1) {
                ReadActivity.this.noNeedCircular = true;
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10380IIiI.setProgressBarColor(ReadActivity.this.getResources().getColor(2131101226));
            } else {
                ReadActivity.this.noNeedCircular = false;
            }
            ((ActivityReadBinding) ReadActivity.this.getBinding()).f10380IIiI.setProgress(0.0f);
            lI11lLL.IL1Iii();
            ReadActivity.this.getValueAnimator().start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit backT$lambda$3(ReadActivity readActivity) {
            Job job = readActivity.countDownJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            ((ActivityReadBinding) readActivity.getBinding()).f28310LIlLi.setVisibility(8);
            if (!com.example.mvvm.utils.Lil.Ilil()) {
                AdLoadingDialog.INSTANCE.showDialong(readActivity, false, GoogleADConstant.NOVEL_CHAPTER_INSERT, ReadSettingUtil.INSTANCE.isDay(), (16 & 16) != 0 ? 0L : 0L, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSelect() {
        this.isLongPress = false;
        LlLLL llLLL = this.longPressMenu;
        if (llLLL != null && llLLL.f9323L1l && llLLL != null) {
            llLLL.m7919il();
        }
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).I1I("");
    }

    private final void createRewardInterface() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$31(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initListener$lambda$36(View view, DragEvent dragEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onResume$lambda$54(ReadActivity readActivity) {
        readActivity.showSupportTip = false;
        Job job = readActivity.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ((ActivityReadBinding) readActivity.getBinding()).f28310LIlLi.setVisibility(8);
        if (!com.example.mvvm.utils.Lil.Ilil()) {
            AdLoadingDialog.INSTANCE.showDialong(readActivity, false, GoogleADConstant.NOVEL_CHAPTER_INSERT, ReadSettingUtil.INSTANCE.isDay(), (16 & 16) != 0 ? 0L : 0L, null);
        }
        return Unit.INSTANCE;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    private final void smoothMoveToPosition(RecyclerView mRecyclerView, int position) {
        try {
            int childLayoutPosition = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(0));
            int childLayoutPosition2 = mRecyclerView.getChildLayoutPosition(mRecyclerView.getChildAt(mRecyclerView.getChildCount() - 1));
            if (position < childLayoutPosition) {
                mRecyclerView.scrollToPosition(position);
                return;
            }
            if (position > childLayoutPosition2) {
                mRecyclerView.scrollToPosition(position);
                this.mToPosition = position;
                this.mShouldScroll = true;
            } else {
                int i = position - childLayoutPosition;
                if (i < 0 || i >= mRecyclerView.getChildCount()) {
                    return;
                }
                mRecyclerView.smoothScrollBy(0, mRecyclerView.getChildAt(i).getTop());
            }
        } catch (Exception unused) {
        }
    }

    private final void unKeepScreenOn() {
        keepScreenOn(false);
    }

    public final ReadActivity getInstance() {
        return this;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_read;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void alertToast(li1Ii1i txtPage) {
        int i;
        List listEmptyList;
        try {
            if (txtPage.f9648ill != 0 || (i = txtPage.f9640L11) <= -1 || i >= this.mConvertChapters.size() || this.mConvertChapters.get(i) == null || TextUtils.isEmpty(this.mConvertChapters.get(i).getFullContent()) || !Intrinsics.areEqual(this.mConvertChapters.get(i).getFullContent(), "true") || TextUtils.isEmpty(this.mConvertChapters.get(i).getContent())) {
                return;
            }
            List<Paragraph> paragraphList = this.mConvertChapters.get(i).getParagraphList();
            Intrinsics.checkNotNullExpressionValue(paragraphList, "getParagraphList(...)");
            if (paragraphList.isEmpty() || this.mConvertChapters.get(i).getShowAutoPay() != 1 || TextUtils.isEmpty(this.mConvertChapters.get(i).getShowTipByVipPay())) {
                return;
            }
            String showTipByVipPay = this.mConvertChapters.get(i).getShowTipByVipPay();
            Intrinsics.checkNotNull(showTipByVipPay);
            List<String> listSplit = new Regex("\\|").split(showTipByVipPay, 0);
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
            if (strArr.length > 1 && Intrinsics.areEqual("1", strArr[0])) {
                ILLIi.Ilil(this, strArr[1]);
            }
            this.mConvertChapters.get(i).setShowAutoPay(0);
            this.mConvertChapters.get(i).setShowTipByVipPay("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void articleReport() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC0675.ILil(MainConstant.APP_H5_ARTICLE_REPORT_PAGE));
        sb.append("type=1");
        sb.append("&novelId=" + this.mConvertChapters.get(this.longPressChapter).getNovelId());
        sb.append("&novelChapterId=" + this.mConvertChapters.get(this.longPressChapter).getNovelChapterId());
        int i = this.selectParagraphIndex;
        if (i != -1 && this.mConvertChapters.get(this.longPressChapter).getParagraphList() != null && this.mConvertChapters.get(this.longPressChapter).getParagraphList().size() > i) {
            sb.append("&paragraphId=" + this.mConvertChapters.get(this.longPressChapter).getParagraphList().get(i).getParagraphId());
        }
        sb.append("&correctionId=0&");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, H5Activity.INSTANCE.getIntent(getInstance(), sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void changeNightAndDaySetting() {
        ReadSettingUtil.INSTANCE.setFontSize(MMKVUtils.INSTANCE.getInt("font_size", 20));
        initWidgetBg();
        dayAndNightUI();
        initReadLongPressPop();
        changeParentStyle();
        LL1IL.ILil().I1I(this);
        LL1IL.ILil().m7909lLi1LL();
        LL1IL.ILil().IL1Iii();
        changeParentStyle();
        changeReadRewardStyle();
        LL1IL.ILil().I1I(this);
        LL1IL.ILil().m7909lLi1LL();
        LL1IL.ILil().IL1Iii();
        VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
        if (verticalBookPageAdapter != null) {
            verticalBookPageAdapter.notifyDataSetChanged();
        }
        BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
        if (bookViewPagerAdapter != null) {
            bookViewPagerAdapter.notifyDataSetChanged();
        }
        BackGroundView backGroundView = ((ActivityReadBinding) getBinding()).f10393ill;
        if (backGroundView != null) {
            backGroundView.invalidate();
        }
    }

    private final boolean checkShowAddBookDialog() {
        int i;
        NovelBean novelBean = this.mBook;
        if (novelBean != null) {
            Intrinsics.checkNotNull(novelBean);
            if (Intrinsics.areEqual(novelBean.getNovelCollect(), "1")) {
                return false;
            }
        }
        List<ChapterBean> list = this.mConvertChapters;
        return (list == null || list.size() == 0 || (i = chapterPos) < 0 || i >= this.mConvertChapters.size() || this.mConvertChapters.get(chapterPos) == null || this.mConvertChapters.get(chapterPos).getIsCollect() == 1 || Math.abs((double) (chapterPos - this.comingChapterId)) < ((double) SPUtils.getInt(MainConstant.app_config_guide_add_bookshelf, 3))) ? false : true;
    }

    private final void countDownTimer() {
        AdRewardLoadingDialog.INSTANCE.showDialong(this, GoogleADConstant.NOVEL_CHAPTER_POINT_MISS, ReadSettingUtil.INSTANCE.isDay(), new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.read.丨1
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                ReadActivity.countDownTimer$lambda$55(this.f28135IL1Iii, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void countDownTimer$lambda$55(ReadActivity readActivity, boolean z) {
        if (z) {
            readActivity.lockChapter(1);
        }
    }

    private final void countDownTimerAnswer(String type) {
        if (Intrinsics.areEqual(p168lilIL.I1I.f17239IL, type)) {
            flag = 2;
        } else if (Intrinsics.areEqual(p168lilIL.I1I.f31384Ilil, type)) {
            flag = 4;
        } else if (Intrinsics.areEqual(p168lilIL.I1I.f17240lLi1LL, type)) {
            flag = 3;
        }
        AdRewardLoadingDialog.INSTANCE.showDialong(this, GoogleADConstant.NOVEL_CHAPTER_POINT_MISS, ReadSettingUtil.INSTANCE.isDay(), new AdRewardLoadingDialog.RewardAdDismiss() { // from class: com.novelah.page.read.iIilII1
            @Override // com.novelah.widget.dialog.AdRewardLoadingDialog.RewardAdDismiss
            public final void dismissAd(boolean z) {
                ReadActivity.countDownTimerAnswer$lambda$56(this.f28058IL1Iii, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void countDownTimerAnswer$lambda$56(final ReadActivity readActivity, boolean z) {
        int i = flag;
        if (i == 2) {
            if (z) {
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Double_Reward_Event).I1I(0);
            }
        } else {
            if (i != 3) {
                if (i == 4 && z) {
                    p2691lIii.IL1Iii.IL1Iii(BusKeyKt.AnswerReLifeEvent).I1I(new p168lilIL.ILil(questionId));
                    return;
                }
                return;
            }
            if (z) {
                try {
                    readActivity.showLoading(false);
                    JavaToKotlinNet.INSTANCE.issueCardRequest(new IssueCardRequest("readNovel"), new J2KCallBackWithT<IssueCardItem>() { // from class: com.novelah.page.read.ReadActivity$countDownTimerAnswer$1$1
                        @Override // com.novelah.net.J2KCallBackWithT
                        public void backT(IssueCardItem any) {
                            this.this$0.dismissLoading();
                            ReadActivity.INSTANCE.setIssueCardItem(any);
                            this.this$0.removeAdVideo(true);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void doBiz(QueryReadRewardResp data) {
        if (data == null) {
            return;
        }
        boolean z = data.getAdvertising() != 1;
        this.loadAd = z;
        openAd = z;
        if (!z) {
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.BannerLoadAdEvent, BannerLoadAdEvent.class).I1I(new BannerLoadAdEvent());
        }
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() == 0) {
            ((ActivityReadBinding) getBinding()).f28314Liil1L1l.setVisibility(0);
            ((ActivityReadBinding) getBinding()).f104001.setText(getString(R$string.key18_finovel));
        } else {
            ((ActivityReadBinding) getBinding()).f10382I.setVisibility(8);
            if (data.getExistTask() == 1) {
                ((ActivityReadBinding) getBinding()).f28314Liil1L1l.setVisibility(0);
                QueryReadRewardTaskInfo taskInfo = data.getTaskInfo();
                if (taskInfo != null) {
                    if (taskInfo.getRewardInfo() != null) {
                        ((ActivityReadBinding) getBinding()).f104001.setText(getString(R$string.key1_finovel));
                        ((ActivityReadBinding) getBinding()).f28304I1.setVisibility(4);
                    } else if (taskInfo.isCompleted() == 1) {
                        this.noNeedCircular = true;
                        ((ActivityReadBinding) getBinding()).f10380IIiI.setProgressBarColor(getResources().getColor(2131101226));
                        ((ActivityReadBinding) getBinding()).f28304I1.setVisibility(4);
                        ((ActivityReadBinding) getBinding()).f104001.setText("");
                    } else {
                        this.noNeedCircular = false;
                        ((ActivityReadBinding) getBinding()).f28304I1.setVisibility(0);
                        ((ActivityReadBinding) getBinding()).f28304I1.setMax(taskInfo.getCurPartRewardGold());
                        ((ActivityReadBinding) getBinding()).f28304I1.setProgress(taskInfo.getCurPartTotalGold() < 0 ? 0 : taskInfo.getCurPartTotalGold());
                        ((ActivityReadBinding) getBinding()).f104001.setText(String.valueOf(taskInfo.getCurPartRewardGold() < 0 ? 0 : taskInfo.getCurPartRewardGold()));
                    }
                }
            } else {
                ((ActivityReadBinding) getBinding()).f28314Liil1L1l.setVisibility(4);
            }
        }
        if (data.getHighestReward() == 1) {
            this.noNeedCircular = true;
            ((ActivityReadBinding) getBinding()).f10380IIiI.setProgressBarColor(getResources().getColor(2131101226));
        } else {
            this.noNeedCircular = false;
        }
        this.readSeconds = data.getReadSeconds();
        this.valueAnimator.setDuration(data.getReadSeconds() * 1000);
        this.accumulatedPoints = data.getAccumulatedPoints();
        lI11lLL.IL1Iii();
        this.valueAnimator.start();
    }

    private final void findRecentPage(int position) {
        if (position >= 0) {
            try {
                if (position < this.txtPageList.size()) {
                    li1Ii1i li1ii1i = this.txtPageList.get(position);
                    if (li1ii1i.f9642LlIl != 0) {
                        findRecentPage(position - 1);
                        return;
                    }
                    NovelBean novelBean = this.mBook;
                    if (novelBean != null) {
                        novelBean.paragraphId = ((TxtLine) li1ii1i.f28146l1Lll.get(r0.size() - 1)).getParagraphId();
                    }
                    NovelBean novelBean2 = this.mBook;
                    if (novelBean2 != null) {
                        novelBean2.setLastReadPosition(this.txtPageList.get(position).f9648ill);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initAd(String adPositionCode) {
        Job job = this.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        try {
            if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
                ((ActivityReadBinding) getBinding()).f28316iI.setVisibility(8);
                return;
            }
            ViewGroup.LayoutParams layoutParams = ((ActivityReadBinding) getBinding()).f28311LL.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = getResources().getDimensionPixelOffset(2131165723);
            AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
            if (this.bannerADUtil == null) {
                this.bannerADUtil = new BannerADUtil(this, ((ActivityReadBinding) getBinding()).f28316iI, false);
            }
            BannerADUtil bannerADUtil = this.bannerADUtil;
            if (bannerADUtil != null) {
                bannerADUtil.initBannerAd(adPositionCode, adListPositionResponse);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initFavorites(boolean isDayStyle) {
        if (isDayStyle) {
            ImageView imageView = ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12616IIiI;
            NovelBean novelBean = this.mBook;
            imageView.setImageDrawable(ContextCompat.getDrawable(this, Intrinsics.areEqual(novelBean != null ? novelBean.getNovelCollect() : null, "1") ? R$drawable.icon_favorites_ok_b : R$drawable.icon_favorites_b));
        } else {
            ImageView imageView2 = ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12616IIiI;
            NovelBean novelBean2 = this.mBook;
            imageView2.setImageDrawable(ContextCompat.getDrawable(this, Intrinsics.areEqual(novelBean2 != null ? novelBean2.getNovelCollect() : null, "1") ? R$drawable.icon_favorites_ok_h : R$drawable.icon_favorites_h));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$32(ReadActivity readActivity, View view) {
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(readActivity, H5Activity.INSTANCE.getIntent(readActivity.getInstance(), AbstractC0675.ILil(MainConstant.APP_H5_ERROR_INSTRUCTIONS_PAGE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$33(ReadActivity readActivity, View view) {
        ReadSettingUtil.INSTANCE.setThemeStyle(!r2.isDay());
        readActivity.changeNightAndDaySetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initListener$lambda$34(ReadActivity readActivity, View view) {
        MyCommonAdapter<ChapterBean> myCommonAdapter = readActivity.chapterBeanCommonAdapter;
        LinearLayoutManager linearLayoutManager = null;
        if (myCommonAdapter != null) {
            Intrinsics.checkNotNull(myCommonAdapter != null ? Boolean.valueOf(myCommonAdapter.isAscendingOrder()) : null);
            myCommonAdapter.setAscendingOrder(!r1.booleanValue());
        }
        LinearLayoutManager linearLayoutManager2 = readActivity.mMenuLayoutManager;
        if (linearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMenuLayoutManager");
            linearLayoutManager2 = null;
        }
        MyCommonAdapter<ChapterBean> myCommonAdapter2 = readActivity.chapterBeanCommonAdapter;
        Intrinsics.checkNotNull(myCommonAdapter2 != null ? Boolean.valueOf(myCommonAdapter2.isAscendingOrder()) : null);
        linearLayoutManager2.setReverseLayout(!r2.booleanValue());
        RecyclerView recyclerView = ((ActivityReadBinding) readActivity.getBinding()).f10402i11i;
        LinearLayoutManager linearLayoutManager3 = readActivity.mMenuLayoutManager;
        if (linearLayoutManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMenuLayoutManager");
        } else {
            linearLayoutManager = linearLayoutManager3;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        readActivity.refreshMenuItem(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$35(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(8);
        if (ReadUtils.isVertical()) {
            SPUtils.putBoolean("showGuideKeyNew", false);
        } else {
            SPUtils.putBoolean("showGuideKey", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$38(ReadActivity readActivity, View view) {
        NovelBean novelBean = readActivity.mBook;
        if (novelBean != null) {
            Intrinsics.checkNotNull(novelBean);
            long novelId = novelBean.getNovelId();
            StringBuilder sb = new StringBuilder();
            sb.append(novelId);
            if (TextUtils.isEmpty(sb.toString())) {
                return;
            }
            readActivity.hideReadMenu();
            try {
                ChapterBean chapterBean = readActivity.mConvertChapters.get(chapterPos);
                IL1Iii.C0067IL1Iii c0067IL1IiiM2545lLi1LL = new IL1Iii.C0067IL1Iii(readActivity).m2545lLi1LL(false);
                NovelBean novelBean2 = readActivity.mBook;
                Intrinsics.checkNotNull(novelBean2);
                long novelId2 = novelBean2.getNovelId();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(novelId2);
                String string = sb2.toString();
                long novelChapterId = chapterBean.getNovelChapterId();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(novelChapterId);
                c0067IL1IiiM2545lLi1LL.ILil(new ReportDialog(readActivity, novelBean2, string, sb3.toString(), "read", chapterBean.evaluateNum)).show();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$47(ReadActivity readActivity, View view) {
        if (!LoginUtil.INSTANCE.isLogin(readActivity)) {
            readActivity.from = 1;
            return;
        }
        if (readActivity.noNeedCircular) {
            ILLIi.ILil(readActivity, R$string.key28_finovel);
        }
        RewardTaskDialog.Companion.open$default(RewardTaskDialog.INSTANCE, readActivity, "richang_read_earn", EarnPointTaskPosition.NOVEL_PAGE, false, 8, null);
    }

    private final void initMenuAnim() {
        if (this.mTopInAnim != null) {
            return;
        }
        this.mTopInAnim = AnimationUtils.loadAnimation(this, 2130772065);
        this.mTopOutAnim = AnimationUtils.loadAnimation(this, 2130772066);
        this.mBottomInAnim = AnimationUtils.loadAnimation(this, R$anim.slide_bottom_in);
        this.mBottomOutAnim = AnimationUtils.loadAnimation(this, R$anim.slide_bottom_out);
    }

    private final void initReadLongPressPop() {
        boolean zIsDay = ReadSettingUtil.INSTANCE.isDay();
        this.longPressMenuItems.clear();
        this.longPressMenuItems.add(new LlLLL.ILil(getString(R$string.complaint), zIsDay ? R$drawable.icon_complaint_white : R$drawable.icon_complaint_white_night));
        LlLLL llLLL = new LlLLL(this);
        this.longPressMenu = llLLL;
        llLLL.Lil(true);
        LlLLL llLLL2 = this.longPressMenu;
        if (llLLL2 != null) {
            llLLL2.m7910ILl(false);
        }
        this.longPressMenuListener = new LlLLL.I1I() { // from class: com.novelah.page.read.ReadActivity.initReadLongPressPop.1
            public void onDismiss() {
            }

            @Override // com.novelah.page.read.LlLLL.I1I
            public boolean showPopupList(View adapterView, View contextView, int contextPosition) {
                Intrinsics.checkNotNullParameter(adapterView, "adapterView");
                Intrinsics.checkNotNullParameter(contextView, "contextView");
                return true;
            }

            @Override // com.novelah.page.read.LlLLL.I1I
            public void onPopupListClick(View contextView, int contextPosition, int position) {
                Intrinsics.checkNotNullParameter(contextView, "contextView");
                if (CollectionUtils.isEmpty(ReadActivity.this.longPressMenuItems)) {
                    ReadActivity.this.clearSelect();
                    return;
                }
                if (ReadActivity.this.longPressMenuItems.size() > 2) {
                    if (position == 0) {
                        IL1Iii.C0067IL1Iii c0067IL1IiiM2545lLi1LL = new IL1Iii.C0067IL1Iii(ReadActivity.this.getInstance()).m2539Ll1(true).m2542lIiI(Boolean.FALSE).m2545lLi1LL(false);
                        ReadActivity readActivity = ReadActivity.this;
                        c0067IL1IiiM2545lLi1LL.ILil(new CommentAndErrorDialog((FragmentActivity) readActivity, readActivity.selectParagraphIndex, (ChapterBean) ReadActivity.this.mConvertChapters.get(ReadActivity.this.longPressChapter), true)).show();
                    } else if (position == 1) {
                        ReadActivity.this.rewardError();
                    } else if (position == 2 && LoginUtil.INSTANCE.isLogin(ReadActivity.this)) {
                        ReadActivity.this.articleReport();
                    }
                } else if (position == 0) {
                    IL1Iii.C0067IL1Iii c0067IL1IiiM2542lIiI = new IL1Iii.C0067IL1Iii(ReadActivity.this.getInstance()).m2545lLi1LL(false).m2539Ll1(true).m2542lIiI(Boolean.FALSE);
                    ReadActivity readActivity2 = ReadActivity.this;
                    c0067IL1IiiM2542lIiI.ILil(new CommentAndErrorDialog((FragmentActivity) readActivity2, readActivity2.selectParagraphIndex, (ChapterBean) ReadActivity.this.mConvertChapters.get(ReadActivity.this.longPressChapter), true)).show();
                } else if (position == 1 && LoginUtil.INSTANCE.isLogin(ReadActivity.this)) {
                    ReadActivity.this.articleReport();
                }
                ReadActivity.this.clearSelect();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$25(ReadActivity readActivity, View view) {
        LlLLL llLLL = readActivity.longPressMenu;
        if (llLLL == null || !llLLL.f9323L1l) {
            readActivity.toggleMenu(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$27(ReadActivity readActivity, View view) {
        NovelDetailActivity.Companion companion = NovelDetailActivity.INSTANCE;
        NovelBean novelBean = readActivity.mBook;
        Long lValueOf = novelBean != null ? Long.valueOf(novelBean.getNovelId()) : null;
        StringBuilder sb = new StringBuilder();
        sb.append(lValueOf);
        companion.open(readActivity, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$28(ReadActivity readActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        readActivity.progress = ((Float) animatedValue).floatValue();
        ((ActivityReadBinding) readActivity.getBinding()).f10380IIiI.setProgress(readActivity.progress);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initWidgetBg() {
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        if (readSettingUtil.isDay()) {
            ((ActivityReadBinding) getBinding()).f28304I1.setProgressDrawable(ContextCompat.getDrawable(this, R$drawable.task_progressbar_day));
            MyCommonAdapter<ChapterBean> myCommonAdapter = this.chapterBeanCommonAdapter;
            if (myCommonAdapter != null) {
                myCommonAdapter.setDay(true);
            }
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12610L11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_night_b));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12621lliiI1.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.ic_more_black_new));
            initFavorites(true);
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12611LlIl.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_catalog_b));
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12614.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_more));
            ((ActivityReadBinding) getBinding()).f28307L1iI1.setBackgroundResource(2131100058);
            ((ActivityReadBinding) getBinding()).f28305I1IILIIL.setBackgroundResource(2131100058);
            ((ActivityReadBinding) getBinding()).f10391iiIIi11.setBackgroundResource(2131100058);
            ((ActivityReadBinding) getBinding()).f28306ILI1Ll.setTextColor(ContextCompat.getColor(this, 2131099727));
            ((ActivityReadBinding) getBinding()).f10389iI1LI.setTextColor(ContextCompat.getColor(this, 2131099728));
            ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_flashback_b));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f28792LLL.setImageResource(R$drawable.icon_share_b);
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12615I1L11L.setBackgroundColor(ContextCompat.getColor(this, R$color.colore0e0e0));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12617L11.setImageResource(R$drawable.ic_read_download);
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12618LlIl.setImageResource(R$drawable.icon_error_rewarded_tip);
            ((ActivityReadBinding) getBinding()).f28309LII.setVisibility(8);
            showIcon(chapterPos);
            EmptyView emptyView = this.ev;
            if (emptyView != null) {
                emptyView.setBg(false);
            }
        } else {
            ((ActivityReadBinding) getBinding()).f28304I1.setProgressDrawable(ContextCompat.getDrawable(this, R$drawable.task_progressbar_night));
            MyCommonAdapter<ChapterBean> myCommonAdapter2 = this.chapterBeanCommonAdapter;
            if (myCommonAdapter2 != null) {
                myCommonAdapter2.setDay(false);
            }
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12610L11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_daytime));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12621lliiI1.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.ic_more_black_new_night));
            initFavorites(false);
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12611LlIl.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_catalog_h));
            ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12614.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_more_night));
            ((ActivityReadBinding) getBinding()).f28307L1iI1.setBackgroundResource(2131099727);
            ((ActivityReadBinding) getBinding()).f28305I1IILIIL.setBackgroundResource(2131099727);
            ((ActivityReadBinding) getBinding()).f10391iiIIi11.setBackgroundResource(2131099884);
            ((ActivityReadBinding) getBinding()).f28306ILI1Ll.setTextColor(ContextCompat.getColor(this, 2131100012));
            ((ActivityReadBinding) getBinding()).f10389iI1LI.setTextColor(ContextCompat.getColor(this, 2131100012));
            ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_flashback_h));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f28792LLL.setImageResource(R$drawable.icon_share_h);
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12615I1L11L.setBackgroundColor(ContextCompat.getColor(this, 2131099727));
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12617L11.setImageResource(R$drawable.ic_read_download_grey);
            ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12618LlIl.setImageResource(R$drawable.icon_error_rewarded_tip_night);
            ((ActivityReadBinding) getBinding()).f28309LII.setVisibility(0);
            showIcon(chapterPos);
            EmptyView emptyView2 = this.ev;
            if (emptyView2 != null) {
                emptyView2.setBg(true);
            }
        }
        ((ActivityReadBinding) getBinding()).f10404.setBackgroundColor(readSettingUtil.bgColorId());
        ((ActivityReadBinding) getBinding()).f10383L11.setBackgroundColor(readSettingUtil.bgColorId());
        MyCommonAdapter<ChapterBean> myCommonAdapter3 = this.chapterBeanCommonAdapter;
        if (myCommonAdapter3 != null) {
            myCommonAdapter3.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadBook(final boolean start) {
        EmptyView emptyView = this.ev;
        if (emptyView != null) {
            emptyView.m7890IL();
        }
        iILLL1.llliI().m8030ill(this.mBook, this.mConvertChapters, chapterPos, new iILLL1.IL() { // from class: com.novelah.page.read.丨IillIi
            @Override // com.novelah.page.read.iILLL1.IL
            public final void IL1Iii(List list) {
                ReadActivity.loadBook$lambda$51(this.f28137IL1Iii, start, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void loadBook$lambda$51(final ReadActivity readActivity, boolean z, List list) {
        final int iM80431;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            ((ActivityReadBinding) readActivity.getBinding()).f10387iI1iI.setVisibility(0);
            EmptyView emptyView = readActivity.ev;
            if (emptyView != null) {
                emptyView.I1I();
            }
            LlLLL llLLL = readActivity.longPressMenu;
            if (llLLL == null || !llLLL.f9323L1l) {
                readActivity.toggleMenu(true);
                return;
            }
            return;
        }
        EmptyView emptyView2 = readActivity.ev;
        if (emptyView2 != null) {
            emptyView2.ILil();
        }
        ((ActivityReadBinding) readActivity.getBinding()).f10387iI1iI.setVisibility(8);
        NovelBean novelBeanI1I = null;
        ((ActivityReadBinding) readActivity.getBinding()).f10404.setOnTouchListener(null);
        readActivity.showIcon(chapterPos);
        readActivity.txtPageList.clear();
        readActivity.txtPageList.addAll(list2);
        readActivity.queryChapterQuestionAnswer();
        VerticalBookPageAdapter verticalBookPageAdapter = readActivity.pagerAdapter;
        if (verticalBookPageAdapter != null) {
            verticalBookPageAdapter.notifyDataSetChanged();
        }
        BookViewPagerAdapter bookViewPagerAdapter = readActivity.pagerAdapterHorizontal;
        if (bookViewPagerAdapter != null) {
            bookViewPagerAdapter.notifyDataSetChanged();
        }
        if (TextUtils.isEmpty(readActivity.recordParagraphId)) {
            NovelBean novelBean = readActivity.mBook;
            if (novelBean != null) {
                long novelId = novelBean.getNovelId();
                IL il2 = readActivity.mBookService;
                if (il2 != null) {
                    novelBeanI1I = il2.I1I(novelId);
                }
            }
            if (novelBeanI1I != null) {
                int lastReadPosition = novelBeanI1I.getLastReadPosition();
                int i = novelBeanI1I.paragraphId;
                if (i != -1) {
                    iM80431 = iILLL1.llliI().LL1IL(readActivity.txtPageList, i);
                    ((ActivityReadBinding) readActivity.getBinding()).f10404.scrollToPosition(iM80431);
                    ((ActivityReadBinding) readActivity.getBinding()).f10393ill.I1I(readActivity.mBook, iILLL1.llliI().m8039lL(readActivity.txtPageList.get(iM80431).f9640L11), readActivity.txtPageList.get(iM80431));
                    ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(iILLL1.llliI().LL1IL(readActivity.txtPageList, i), false);
                    chapterPos = readActivity.txtPageList.get(iM80431).f9640L11;
                } else {
                    iM80431 = iILLL1.llliI().m80431(readActivity.txtPageList, chapterPos, lastReadPosition);
                    ((ActivityReadBinding) readActivity.getBinding()).f10404.scrollToPosition(iM80431);
                    ((ActivityReadBinding) readActivity.getBinding()).f10393ill.I1I(readActivity.mBook, iILLL1.llliI().m8039lL(readActivity.txtPageList.get(iM80431).f9640L11), readActivity.txtPageList.get(iM80431));
                    ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(iM80431, false);
                    chapterPos = readActivity.txtPageList.get(iM80431).f9640L11;
                }
            } else {
                iM80431 = 0;
            }
        } else {
            final String str = z ? readActivity.recordParagraphId : "0";
            int iLL1IL = iILLL1.llliI().LL1IL(readActivity.txtPageList, AbstractC3170LLlI1.IL1Iii(str));
            ((ActivityReadBinding) readActivity.getBinding()).f10404.scrollToPosition(iLL1IL);
            ((ActivityReadBinding) readActivity.getBinding()).f10393ill.I1I(readActivity.mBook, iILLL1.llliI().m8039lL(readActivity.txtPageList.get(iLL1IL).f9640L11), readActivity.txtPageList.get(iLL1IL));
            ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(iILLL1.llliI().LL1IL(readActivity.txtPageList, AbstractC3170LLlI1.IL1Iii(str)), false);
            chapterPos = readActivity.txtPageList.get(iLL1IL).f9640L11;
            if (z) {
                ((ActivityReadBinding) readActivity.getBinding()).f10404.postDelayed(new Runnable() { // from class: com.novelah.page.read.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReadActivity.loadBook$lambda$51$lambda$49(str, readActivity);
                    }
                }, 500L);
            }
            iM80431 = iLL1IL;
        }
        if (SPUtils.getBoolean(MainConstant.SHOW_CONTENT_ERROR_REWARDED_RULE_TIP, false)) {
            ((ActivityReadBinding) readActivity.getBinding()).f10404.postDelayed(new Runnable() { // from class: com.novelah.page.read.l1Lll
                @Override // java.lang.Runnable
                public final void run() {
                    ReadActivity.loadBook$lambda$51$lambda$50(iM80431, readActivity);
                }
            }, 500L);
            readActivity.saveLastChapterReadPosition(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBook$lambda$51$lambda$49(String str, ReadActivity readActivity) {
        int iIndexOf;
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Go_High_Light_Event).I1I(Integer.valueOf(AbstractC3170LLlI1.IL1Iii(str)));
        if (!readActivity.autoOpenDialog || readActivity.hotCommentId == null || readActivity.mConvertChapters.isEmpty()) {
            return;
        }
        int size = readActivity.mConvertChapters.size();
        int i = chapterPos;
        if (size >= i + 1) {
            Iterator<Paragraph> it = readActivity.mConvertChapters.get(i).getParagraphList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                Paragraph next = it.next();
                int paragraphId = next.getParagraphId();
                StringBuilder sb = new StringBuilder();
                sb.append(paragraphId);
                if (Intrinsics.areEqual(sb.toString(), readActivity.recordParagraphId)) {
                    iIndexOf = readActivity.mConvertChapters.get(chapterPos).getParagraphList().indexOf(next);
                    break;
                }
            }
            if (iIndexOf > -1) {
                new IL1Iii.C0067IL1Iii(readActivity.getInstance()).m2542lIiI(Boolean.FALSE).m2545lLi1LL(false).ILil(new CommentAndErrorDialog(readActivity, iIndexOf, readActivity.mConvertChapters.get(chapterPos), readActivity.hotCommentId)).show();
                readActivity.autoOpenDialog = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBook$lambda$51$lambda$50(int i, ReadActivity readActivity) {
        li1Ii1i li1ii1i;
        if (i != 0 || readActivity.txtPageList.size() <= 0 || SPUtils.getBoolean("showGuideKeyNew", true) || SPUtils.getBoolean(MainConstant.SHOW_CONTENT_CORRECTION, false) || (li1ii1i = readActivity.txtPageList.get(i)) == null || !li1ii1i.LlLI1()) {
            return;
        }
        LIl.LlLI1.ILil().m2028IiL(readActivity.txtPageList.get(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$11(final ReadActivity readActivity, PayEvent payEvent) {
        Intrinsics.checkNotNullParameter(payEvent, "payEvent");
        if (payEvent.getState() != 1) {
            if (payEvent.getShowToast()) {
                ILLIi.m8522lLi1LL(readActivity, R$string.purchase_fail);
                return;
            }
            return;
        }
        readActivity.loadAd = false;
        openAd = false;
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.BannerLoadAdEvent, BannerLoadAdEvent.class).I1I(new BannerLoadAdEvent());
        iILLL1.llliI().m8036li11(clickBuyPointChapter).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity$observe$12$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public void onNext(TxtChapter o) {
                Intrinsics.checkNotNullParameter(o, "o");
                try {
                    if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                        iILLL1 iilll1LlliI = iILLL1.llliI();
                        ReadActivity.Companion companion = ReadActivity.INSTANCE;
                        iilll1LlliI.m8031lIiI(companion.getClickBuyPointChapter());
                        this.this$0.txtPageList.clear();
                        List list = this.this$0.txtPageList;
                        List listM7960il = o.m7960il();
                        Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                        list.addAll(listM7960il);
                        VerticalBookPageAdapter verticalBookPageAdapter = this.this$0.pagerAdapter;
                        if (verticalBookPageAdapter != null) {
                            verticalBookPageAdapter.notifyDataSetChanged();
                        }
                        BookViewPagerAdapter bookViewPagerAdapter = this.this$0.pagerAdapterHorizontal;
                        if (bookViewPagerAdapter != null) {
                            bookViewPagerAdapter.notifyDataSetChanged();
                        }
                        ((ActivityReadBinding) this.this$0.getBinding()).f10404.scrollToPosition(iILLL1.llliI().m80431(this.this$0.txtPageList, companion.getClickBuyPointChapter(), companion.getClickPage()));
                        ((ActivityReadBinding) this.this$0.getBinding()).f10383L11.setCurrentItem(iILLL1.llliI().m80431(this.this$0.txtPageList, companion.getClickBuyPointChapter(), companion.getClickPage()), false);
                        ReadActivity readActivity2 = this.this$0;
                        readActivity2.alertToast((li1Ii1i) readActivity2.txtPageList.get(0));
                    }
                } catch (Exception unused) {
                }
            }
        });
        if (payEvent.getShowToast()) {
            ILLIi.m8522lLi1LL(readActivity, R$string.purchase_success);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$12(final ReadActivity readActivity, Object obj) {
        final int i = chapterPos;
        iILLL1.llliI().LLL(readActivity, chapterPos).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity$observe$13$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public void onNext(TxtChapter o) {
                Intrinsics.checkNotNullParameter(o, "o");
                try {
                    EmptyView emptyView = this.this$0.ev;
                    if (emptyView != null) {
                        emptyView.ILil();
                    }
                    ((ActivityReadBinding) this.this$0.getBinding()).f10387iI1iI.setVisibility(8);
                    ((ActivityReadBinding) this.this$0.getBinding()).f10404.setOnTouchListener(null);
                    EmptyView emptyView2 = this.this$0.ev;
                    if (emptyView2 != null) {
                        emptyView2.ILil();
                    }
                    this.this$0.txtPageList.clear();
                    List list = this.this$0.txtPageList;
                    List listM7960il = o.m7960il();
                    Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                    list.addAll(listM7960il);
                    VerticalBookPageAdapter verticalBookPageAdapter = this.this$0.pagerAdapter;
                    if (verticalBookPageAdapter != null) {
                        verticalBookPageAdapter.notifyDataSetChanged();
                    }
                    BookViewPagerAdapter bookViewPagerAdapter = this.this$0.pagerAdapterHorizontal;
                    if (bookViewPagerAdapter != null) {
                        bookViewPagerAdapter.notifyDataSetChanged();
                    }
                    ReadActivity readActivity2 = this.this$0;
                    readActivity2.setPosition(((ActivityReadBinding) readActivity2.getBinding()).f10383L11.getCurrentItem());
                    this.this$0.showIcon(ReadActivity.INSTANCE.getChapterPos());
                    iILLL1.llliI().m8029iI1iI(i);
                } catch (Exception unused) {
                    iILLL1.llliI().m8029iI1iI(i);
                } catch (Throwable th) {
                    iILLL1.llliI().m8029iI1iI(i);
                    throw th;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$13(ReadActivity readActivity, Object obj) {
        if (TextUtils.isEmpty(H5Activity.INSTANCE.getFrom())) {
            new IL1Iii.C0067IL1Iii(readActivity).iIi1(new XPOPLifeCallBack()).ILil(new ContinueOrderDialog(readActivity)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$14(ReadActivity readActivity, p168lilIL.IL1Iii lockChapterEvent) {
        Intrinsics.checkNotNullParameter(lockChapterEvent, "lockChapterEvent");
        if (((ActivityReadBinding) readActivity.getBinding()).f28320lL != null) {
            ((ActivityReadBinding) readActivity.getBinding()).f28320lL.closeDrawer(8388611);
        }
        iILLL1.llliI();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$15(ReadActivity readActivity, Object obj) {
        try {
            if (readActivity.position + 1 < readActivity.txtPageList.size()) {
                ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(readActivity.position + 1);
                RecyclerView bookViewPager = ((ActivityReadBinding) readActivity.getBinding()).f10404;
                Intrinsics.checkNotNullExpressionValue(bookViewPager, "bookViewPager");
                readActivity.smoothMoveToPosition(bookViewPager, readActivity.position + 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$16(ReadActivity readActivity, p168lilIL.I1I o) {
        Intrinsics.checkNotNullParameter(o, "o");
        try {
            if (!readActivity.isFinishing() && !readActivity.isDestroyed()) {
                if (TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL())) {
                    LoginUtil.INSTANCE.isLogin(readActivity);
                    readActivity.from = 1;
                } else {
                    if (Intrinsics.areEqual(p168lilIL.I1I.f31383I1I, o.f31385IL1Iii)) {
                        readActivity.countDownTimer();
                        return;
                    }
                    if (Intrinsics.areEqual(p168lilIL.I1I.f17239IL, o.f31385IL1Iii) || Intrinsics.areEqual(p168lilIL.I1I.f31384Ilil, o.f31385IL1Iii) || Intrinsics.areEqual(p168lilIL.I1I.f17240lLi1LL, o.f31385IL1Iii)) {
                        String from = o.f31385IL1Iii;
                        Intrinsics.checkNotNullExpressionValue(from, "from");
                        readActivity.countDownTimerAnswer(from);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$17(ReadActivity readActivity, p168lilIL.I1I requestRewardAdEvent) {
        Intrinsics.checkNotNullParameter(requestRewardAdEvent, "requestRewardAdEvent");
        try {
            if (readActivity.loadAd && requestRewardAdEvent.f31386ILil == 1) {
                readActivity.initRewardAdUtil(GoogleADConstant.NOVEL_CHAPTER_POINT_MISS);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$19(ReadActivity readActivity, int i) {
        List<ChapterBean> list = readActivity.mConvertChapters;
        if (list == null || list.size() <= i) {
            return;
        }
        readActivity.mConvertChapters.get(i).isUnLock = 1;
        readActivity.mChapters.get(i).isUnLock = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$2(ReadActivity readActivity, AddParagraphCorrectionNumBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        try {
            ChapterBean chapterBean = bean.getmChapterBean();
            if (chapterBean == null || chapterBean.getNovelChapterId() != readActivity.mConvertChapters.get(readActivity.longPressChapter).getNovelChapterId()) {
                return;
            }
            ChapterBean chapterBean2 = readActivity.mConvertChapters.get(readActivity.longPressChapter);
            if (chapterBean2.getParagraphList().size() <= bean.getSelectIndex() || bean.getSelectIndex() < 0) {
                return;
            }
            int correctionNum = chapterBean2.getParagraphList().get(bean.getSelectIndex()).getCorrectionNum();
            if (!bean.add) {
                correctionNum++;
            }
            readActivity.mConvertChapters.get(readActivity.longPressChapter).getParagraphList().get(bean.getSelectIndex()).setCorrectionNum(correctionNum);
            for (li1Ii1i li1ii1i : readActivity.txtPageList) {
                if (li1ii1i.f9642LlIl == 0) {
                    int size = li1ii1i.Lil().size();
                    for (int i = 0; i < size; i++) {
                        int selectIndex = bean.getSelectIndex();
                        Integer num = (Integer) li1ii1i.Lil().get(i);
                        if (num != null && selectIndex == num.intValue()) {
                            if (bean.clear == 1) {
                                li1ii1i.m8101il().set(i, 0);
                            } else {
                                li1ii1i.m8101il().set(i, Integer.valueOf(correctionNum));
                            }
                        }
                    }
                }
            }
            VerticalBookPageAdapter verticalBookPageAdapter = readActivity.pagerAdapter;
            if (verticalBookPageAdapter != null) {
                verticalBookPageAdapter.notifyDataSetChanged();
            }
            BookViewPagerAdapter bookViewPagerAdapter = readActivity.pagerAdapterHorizontal;
            if (bookViewPagerAdapter != null) {
                bookViewPagerAdapter.notifyDataSetChanged();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$3(ReadActivity readActivity, AddOrReduceParagraphCorrectionNumByCommentBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        try {
            ChapterBean chapterBean = bean.getmChapterBean();
            if (chapterBean == null || chapterBean.getNovelChapterId() != readActivity.mConvertChapters.get(readActivity.currentActionChapterPos).getNovelChapterId()) {
                return;
            }
            ChapterBean chapterBean2 = readActivity.mConvertChapters.get(readActivity.currentActionChapterPos);
            if (chapterBean2.getParagraphList().size() <= bean.getSelectIndex() || bean.getSelectIndex() < 0) {
                return;
            }
            int correctionNum = chapterBean2.getParagraphList().get(bean.getSelectIndex()).getCorrectionNum();
            if (bean.add) {
                correctionNum++;
            } else if (correctionNum > 0) {
                correctionNum--;
            }
            readActivity.mConvertChapters.get(readActivity.currentActionChapterPos).getParagraphList().get(bean.getSelectIndex()).setCorrectionNum(correctionNum);
            for (li1Ii1i li1ii1i : readActivity.txtPageList) {
                if (li1ii1i.f9642LlIl == 0) {
                    int size = li1ii1i.Lil().size();
                    for (int i = 0; i < size; i++) {
                        int selectIndex = bean.getSelectIndex();
                        Integer num = (Integer) li1ii1i.Lil().get(i);
                        if (num != null && selectIndex == num.intValue()) {
                            li1ii1i.m8101il().set(i, Integer.valueOf(correctionNum));
                        }
                    }
                }
            }
            VerticalBookPageAdapter verticalBookPageAdapter = readActivity.pagerAdapter;
            if (verticalBookPageAdapter != null) {
                verticalBookPageAdapter.notifyDataSetChanged();
            }
            BookViewPagerAdapter bookViewPagerAdapter = readActivity.pagerAdapterHorizontal;
            if (bookViewPagerAdapter != null) {
                bookViewPagerAdapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$4(ReadActivity readActivity, l11IL.ILil subscribeEvent) {
        Intrinsics.checkNotNullParameter(subscribeEvent, "subscribeEvent");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$5(ReadActivity readActivity, Object obj) {
        if (GlobalUtil.INSTANCE.hasOpenDialog()) {
            return;
        }
        readActivity.hideSystemBar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$8(ReadActivity readActivity, Object obj) {
        LlLLL llLLL = readActivity.longPressMenu;
        if (llLLL != null && llLLL.f9323L1l && llLLL != null) {
            llLLL.m7919il();
        }
        readActivity.hideReadMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$9(ReadActivity readActivity, Object obj) {
        NovelBean novelBean = readActivity.mBook;
        if (novelBean != null) {
            if (novelBean == null || novelBean.getNovelId() != 0) {
                readActivity.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResume$lambda$52(CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResume$lambda$53(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postSaveReadRecord(boolean save, int actionType) {
        IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp;
        try {
            String str = "";
            if (this.txtPageList.get(this.position).f9648ill + 1 == iILLL1.llliI().m8039lL(chapterPos).m7960il().size() && this.txtPageList.get(this.position).f9648ill != 0) {
                str = "2";
            } else if (save || this.txtPageList.get(this.position).f9648ill == 0) {
                str = "1";
            }
            String str2 = str;
            if (!this.isFromCorrectionRecord && !this.isFromVoteRecord && !TextUtils.isEmpty(str2)) {
                JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
                NovelBean novelBean = this.mBook;
                Long lValueOf = novelBean != null ? Long.valueOf(novelBean.getNovelId()) : null;
                StringBuilder sb = new StringBuilder();
                sb.append(lValueOf);
                String string = sb.toString();
                long novelChapterId = this.mChapters.get(chapterPos).getNovelChapterId();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(novelChapterId);
                String string2 = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(actionType);
                javaToKotlinNet.saveReadRecord(string, string2, str2, sb3.toString(), null);
                if (this.mChapters.get(chapterPos).isReaded == 0) {
                    this.mChapters.get(chapterPos).isReaded = 1;
                    this.mConvertChapters.get(chapterPos).isReaded = 1;
                    iLl.IiL.m10293IiL().m10295L11I(this.mChapters.get(chapterPos));
                }
                if (4 == actionType || 2 == actionType || (isJoinReadChallengeTaskResp = this.isJoinReadChallengeTaskResp) == null || isJoinReadChallengeTaskResp == null || !isJoinReadChallengeTaskResp.isJoin) {
                    return;
                }
                recordMinutes(isJoinReadChallengeTaskResp, "reading");
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void postTask() {
        if (SPUtils.getInt(MainConstant.APP_CONFIG_NOVEL_READ_POPUP_SHARE_INTERVAL_MINUTE, 0) == 0 || TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL()) || App.INSTANCE.getShowShare() || ((ActivityReadBinding) getBinding()).f10389iI1LI == null) {
            return;
        }
        this.enterTime = System.currentTimeMillis();
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.runnable);
        }
        Handler handler2 = this.handler;
        if (handler2 != null) {
            handler2.postDelayed(this.runnable, r0 * 60000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preLoad(final boolean pre, final boolean addData, int pos, final boolean skip, final boolean addLoading) {
        int i = pre ? pos + 1 : pos - 1;
        if (this.mChapters.size() <= i || i < 0 || pre || this.mChapters.get(i).getVip() != 1 || this.mChapters.get(i).isUnLock == 1) {
            iILLL1.llliI().m8042LLlI1(pos).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity.preLoad.1
                @Override // com.novelah.page.read.LIll, io.reactivex.Observer
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    ReadActivity.this.load = false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.Observer
                public void onNext(TxtChapter txtChapter) {
                    Intrinsics.checkNotNullParameter(txtChapter, "txtChapter");
                    if (ReadActivity.this.isDestroyed() || ReadActivity.this.isFinishing()) {
                        return;
                    }
                    ReadActivity.this.load = false;
                    if (addData) {
                        if (pre) {
                            for (li1Ii1i li1ii1i : ReadActivity.this.txtPageList) {
                                if (li1ii1i.f9640L11 == txtChapter.f28037ILil && li1ii1i.f9642LlIl == 0) {
                                    return;
                                }
                            }
                            if (skip) {
                                if (addLoading && ReadUtils.isHorizontal()) {
                                    ReadActivity.this.txtPageList.remove(0);
                                }
                                List list = ReadActivity.this.txtPageList;
                                List listM7960il = txtChapter.m7960il();
                                Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                                list.addAll(0, listM7960il);
                                VerticalBookPageAdapter verticalBookPageAdapter = ReadActivity.this.pagerAdapter;
                                if (verticalBookPageAdapter != null) {
                                    verticalBookPageAdapter.notifyDataSetChanged();
                                }
                                BookViewPagerAdapter bookViewPagerAdapter = ReadActivity.this.pagerAdapterHorizontal;
                                if (bookViewPagerAdapter != null) {
                                    bookViewPagerAdapter.notifyDataSetChanged();
                                }
                                if (ReadUtils.isVertical()) {
                                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10404.scrollToPosition(txtChapter.m7960il().size());
                                    return;
                                } else {
                                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(txtChapter.m7960il().size() - 1, false);
                                    return;
                                }
                            }
                            return;
                        }
                        for (li1Ii1i li1ii1i2 : ReadActivity.this.txtPageList) {
                            if (li1ii1i2.f9640L11 == txtChapter.f28037ILil && li1ii1i2.f9642LlIl == 0) {
                                return;
                            }
                        }
                        if (skip) {
                            if (addLoading && ReadUtils.isHorizontal() && ReadActivity.this.txtPageList.size() - 1 >= 0) {
                                ReadActivity.this.txtPageList.remove(ReadActivity.this.txtPageList.size() - 1);
                            }
                            int size = ReadActivity.this.txtPageList.size();
                            List list2 = ReadActivity.this.txtPageList;
                            List listM7960il2 = txtChapter.m7960il();
                            Intrinsics.checkNotNullExpressionValue(listM7960il2, "getTxtPageList(...)");
                            list2.addAll(listM7960il2);
                            VerticalBookPageAdapter verticalBookPageAdapter2 = ReadActivity.this.pagerAdapter;
                            if (verticalBookPageAdapter2 != null) {
                                verticalBookPageAdapter2.notifyDataSetChanged();
                            }
                            BookViewPagerAdapter bookViewPagerAdapter2 = ReadActivity.this.pagerAdapterHorizontal;
                            if (bookViewPagerAdapter2 != null) {
                                bookViewPagerAdapter2.notifyDataSetChanged();
                            }
                            if (ReadUtils.isVertical()) {
                                return;
                            }
                            try {
                                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(size - 1, false);
                                if (addLoading) {
                                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(size, false);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            });
        }
    }

    private final void queryChapterQuestionAnswer() {
        QueryReadRewardResp queryReadRewardResp = this.readRewardResp;
        if (queryReadRewardResp != null) {
            doBiz(queryReadRewardResp);
        } else {
            JavaToKotlinNet.INSTANCE.queryReadRewardReq(new QueryReadRewardReq(EventUtils.NOVEL), new J2KCallBackWithT<QueryReadRewardResp>() { // from class: com.novelah.page.read.ReadActivity.queryChapterQuestionAnswer.1
                @Override // com.novelah.net.J2KCallBackWithT
                public void backT(QueryReadRewardResp data) {
                    if (data == null) {
                        return;
                    }
                    ReadActivity.this.readRewardResp = data;
                    ReadActivity.this.doBiz(data);
                }
            });
        }
    }

    private final void queryChapterQuestionAnswer2() {
        if (this.readRewardResp != null) {
            return;
        }
        JavaToKotlinNet.INSTANCE.queryReadRewardReq(new QueryReadRewardReq(EventUtils.NOVEL), new J2KCallBackWithT<QueryReadRewardResp>() { // from class: com.novelah.page.read.ReadActivity.queryChapterQuestionAnswer2.1
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(QueryReadRewardResp data) {
                if (data == null) {
                    return;
                }
                ReadActivity.this.readRewardResp = data;
                ReadActivity.this.loadAd = data.getAdvertising() != 1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordMinutes(IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp, String type) {
        SaveReadChallengeTaskTimeResp saveReadChallengeTaskTimeResp = this.saveReadChallengeTaskTimeResp;
        if ((saveReadChallengeTaskTimeResp == null || saveReadChallengeTaskTimeResp == null || !saveReadChallengeTaskTimeResp.isExpire) && isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp.isJoin) {
            JavaToKotlinNet.INSTANCE.saveReadChallengeTaskTime(new SaveReadChallengeTaskTimeReq(isJoinReadChallengeTaskResp.taskId, isJoinReadChallengeTaskResp.readingMemberId, type), new C29271());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshMenuItem(boolean isAutoScroll) {
        MyCommonAdapter<ChapterBean> myCommonAdapter = this.chapterBeanCommonAdapter;
        Boolean boolValueOf = myCommonAdapter != null ? Boolean.valueOf(myCommonAdapter.isAscendingOrder()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            MyCommonAdapter<ChapterBean> myCommonAdapter2 = this.chapterBeanCommonAdapter;
            if (myCommonAdapter2 != null) {
                myCommonAdapter2.setSelectPosition(chapterPos);
            }
            if (ReadSettingUtil.INSTANCE.isDay()) {
                ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_flashback_b));
            } else {
                ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_flashback_h));
            }
        } else {
            MyCommonAdapter<ChapterBean> myCommonAdapter3 = this.chapterBeanCommonAdapter;
            if (myCommonAdapter3 != null) {
                myCommonAdapter3.setSelectPosition(chapterPos);
            }
            if (ReadSettingUtil.INSTANCE.isDay()) {
                ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_ascending_b));
            } else {
                ((ActivityReadBinding) getBinding()).f10392ili11.setImageDrawable(ContextCompat.getDrawable(this, R$drawable.icon_ascending_h));
            }
        }
        MyCommonAdapter<ChapterBean> myCommonAdapter4 = this.chapterBeanCommonAdapter;
        if (myCommonAdapter4 != null) {
            myCommonAdapter4.notifyDataSetChanged();
        }
        if (!isAutoScroll) {
            RecyclerView.LayoutManager layoutManager = ((ActivityReadBinding) getBinding()).f10402i11i.getLayoutManager();
            if (layoutManager != null) {
                MyCommonAdapter<ChapterBean> myCommonAdapter5 = this.chapterBeanCommonAdapter;
                Boolean boolValueOf2 = myCommonAdapter5 != null ? Boolean.valueOf(myCommonAdapter5.isAscendingOrder()) : null;
                Intrinsics.checkNotNull(boolValueOf2);
                layoutManager.scrollToPosition(boolValueOf2.booleanValue() ? 0 : this.mConvertChapters.size() - 1);
                return;
            }
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = ((ActivityReadBinding) getBinding()).f10402i11i.getLayoutManager();
        if (layoutManager2 != null) {
            MyCommonAdapter<ChapterBean> myCommonAdapter6 = this.chapterBeanCommonAdapter;
            Integer numValueOf = myCommonAdapter6 != null ? Integer.valueOf(myCommonAdapter6.getSelectPosition()) : null;
            Intrinsics.checkNotNull(numValueOf);
            layoutManager2.scrollToPosition(numValueOf.intValue());
        }
        LinearCenterSmoothScroller linearCenterSmoothScroller = this.scroller;
        if (linearCenterSmoothScroller != null) {
            MyCommonAdapter<ChapterBean> myCommonAdapter7 = this.chapterBeanCommonAdapter;
            Integer numValueOf2 = myCommonAdapter7 != null ? Integer.valueOf(myCommonAdapter7.getSelectPosition()) : null;
            Intrinsics.checkNotNull(numValueOf2);
            linearCenterSmoothScroller.setTargetPosition(numValueOf2.intValue());
        }
        RecyclerView.LayoutManager layoutManager3 = ((ActivityReadBinding) getBinding()).f10402i11i.getLayoutManager();
        if (layoutManager3 != null) {
            layoutManager3.startSmoothScroll(this.scroller);
        }
    }

    private final void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        registerReceiver(this.mReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void removeAd(final boolean showDialog) {
        int i;
        li1Ii1i li1ii1i;
        int i2;
        int i3;
        boolean z;
        if (this.position >= this.txtPageList.size() || (i = this.position) < 0 || (li1ii1i = this.txtPageList.get(i)) == null) {
            return;
        }
        int i4 = li1ii1i.f9642LlIl;
        if (i4 == 2 || i4 == 7) {
            i2 = li1ii1i.f9644iI1iI;
            i3 = li1ii1i.f9636I1L11L;
            z = true;
        } else {
            i2 = li1ii1i.f9640L11;
            i3 = li1ii1i.f9648ill;
            z = false;
        }
        final int i5 = i2;
        final int i6 = i3;
        final boolean z2 = z;
        ListIterator<li1Ii1i> listIterator = this.txtPageList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().f9642LlIl == 2 || li1ii1i.f9642LlIl == 7) {
                listIterator.remove();
            }
        }
        VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
        if (verticalBookPageAdapter != null) {
            verticalBookPageAdapter.notifyDataSetChanged();
        }
        BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
        if (bookViewPagerAdapter != null) {
            bookViewPagerAdapter.notifyDataSetChanged();
        }
        if (((ActivityReadBinding) getBinding()).f10383L11 != null) {
            ((ActivityReadBinding) getBinding()).f10383L11.postDelayed(new Runnable() { // from class: com.novelah.page.read.丨丨丨丨
                @Override // java.lang.Runnable
                public final void run() {
                    ReadActivity.removeAd$lambda$22(this.f9660ill, i5, i6, showDialog, z2);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void removeAdVideo(final boolean showDialog) {
        int i;
        int i2;
        boolean z;
        li1Ii1i li1ii1i = this.txtPageList.get(this.position);
        if (li1ii1i == null) {
            return;
        }
        if (li1ii1i.f9642LlIl == 6) {
            i = li1ii1i.f9644iI1iI;
            i2 = li1ii1i.f9636I1L11L;
            z = true;
        } else {
            i = li1ii1i.f9640L11;
            i2 = li1ii1i.f9648ill;
            z = false;
        }
        final int i3 = i2;
        final int i4 = i;
        final boolean z2 = z;
        ListIterator<li1Ii1i> listIterator = this.txtPageList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().f9642LlIl == 6) {
                listIterator.remove();
            }
        }
        VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
        if (verticalBookPageAdapter != null) {
            verticalBookPageAdapter.notifyDataSetChanged();
        }
        BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
        if (bookViewPagerAdapter != null) {
            bookViewPagerAdapter.notifyDataSetChanged();
        }
        if (((ActivityReadBinding) getBinding()).f10383L11 != null) {
            ((ActivityReadBinding) getBinding()).f10383L11.postDelayed(new Runnable() { // from class: com.novelah.page.read.iil1丨
                @Override // java.lang.Runnable
                public final void run() {
                    ReadActivity.removeAdVideo$lambda$23(this.f9501ill, i4, i3, showDialog, z2);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rewardError() {
        if (LoginUtil.INSTANCE.isLogin(this)) {
            JavaToKotlinNet.INSTANCE.getDetectionErrorCorrection(new J2KCallBack() { // from class: com.novelah.page.read.ReadActivity.rewardError.1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.novelah.net.J2KCallBack
                public void backT(Object any) {
                    if (any != null) {
                        ErrorRewardedActivity.Companion companion = ErrorRewardedActivity.INSTANCE;
                        ReadActivity readActivity = ReadActivity.this;
                        companion.open(readActivity, readActivity.selectParagraphIndex, (ChapterBean) ReadActivity.this.mConvertChapters.get(ReadActivity.this.longPressChapter));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showErrorVote(int position) {
        li1Ii1i li1ii1i;
        int iI11L;
        if (CollectionUtils.isEmpty(this.mConvertChapters)) {
            return;
        }
        try {
            if (this.mConvertChapters.get(chapterPos).getCorrectionState() == 0) {
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (com.novelah.widget.dialog.Ll1.f29009IL1Iii) {
            return;
        }
        try {
            if ((SPUtils.getInt(MainConstant.APP_CONFIG_NOVEL_READ_POPUP_SHARE_INTERVAL_MINUTE, 0) == 0 || TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL()) || System.currentTimeMillis() - this.enterTime < r0 * 60000) && (iI11L = iILLL1.llliI().I11L((li1ii1i = this.txtPageList.get(position)))) != -1 && li1ii1i.f9642LlIl == 0) {
                autoClickPos(iI11L, chapterPos);
                if (ReadUtils.isVertical()) {
                    ((ActivityReadBinding) getBinding()).f10404.scrollToPosition(position);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showHorizontalNativeAd(int position) {
        if (this.recordScrollNumberHorizontal < this.randomNumberHorizontal) {
            showInterAd(position);
            return;
        }
        if (!openAd || isFreeAdTime()) {
            showInterAd(position);
            return;
        }
        int i = position + 1;
        if (i >= this.txtPageList.size()) {
            showInterAd(position);
            return;
        }
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_UNITE_NATIVE)) {
            if (NativeMoPubAdByOneUtil.getInstance().getNativeAds(this, GoogleADConstant.NOVEL_UNITE_NATIVE) == null) {
                showInterAd(position);
                return;
            }
            if (this.recordScrollNumberHorizontalInter + 1 >= this.randomNumber) {
                this.recordScrollNumberHorizontalInter = 0;
            }
            if (this.txtPageList.get(i).f9642LlIl != 2) {
                List<li1Ii1i> list = this.txtPageList;
                li1Ii1i li1ii1iILil = li1Ii1i.ILil(null, chapterPos, list.get(position).f9648ill, this.txtPageList.get(position).f9652);
                Intrinsics.checkNotNullExpressionValue(li1ii1iILil, "createAdPage(...)");
                list.add(i, li1ii1iILil);
                BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
                if (bookViewPagerAdapter != null) {
                    bookViewPagerAdapter.notifyDataSetChanged();
                }
                VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
                if (verticalBookPageAdapter != null) {
                    verticalBookPageAdapter.notifyDataSetChanged();
                }
            }
            this.recordScrollNumberHorizontal = 0;
            this.randomNumberHorizontal = getRandomNumber(GoogleADConstant.NOVEL_UNITE_NATIVE);
            return;
        }
        if (MrecAdByOneUtil.getInstance().getMrecAds(this, GoogleADConstant.NOVEL_UNITE_MREC) == null) {
            showInterAd(position);
            return;
        }
        if (this.recordScrollNumberHorizontalInter + 1 >= this.randomNumber) {
            this.recordScrollNumberHorizontalInter = 0;
        }
        if (this.txtPageList.get(i).f9642LlIl != 7) {
            List<li1Ii1i> list2 = this.txtPageList;
            li1Ii1i li1ii1iM8094IiL = li1Ii1i.m8094IiL(null, chapterPos, list2.get(position).f9648ill, this.txtPageList.get(position).f9652);
            Intrinsics.checkNotNullExpressionValue(li1ii1iM8094IiL, "createMrecAdPage(...)");
            list2.add(i, li1ii1iM8094IiL);
            BookViewPagerAdapter bookViewPagerAdapter2 = this.pagerAdapterHorizontal;
            if (bookViewPagerAdapter2 != null) {
                bookViewPagerAdapter2.notifyDataSetChanged();
            }
            VerticalBookPageAdapter verticalBookPageAdapter2 = this.pagerAdapter;
            if (verticalBookPageAdapter2 != null) {
                verticalBookPageAdapter2.notifyDataSetChanged();
            }
        }
        this.recordScrollNumberHorizontal = 0;
        this.randomNumberHorizontal = getRandomNumber(GoogleADConstant.NOVEL_UNITE_MREC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showIcon(int chapterPos2) {
        if (CollectionUtils.isEmpty(this.mConvertChapters)) {
            return;
        }
        try {
            if (this.mConvertChapters.get(chapterPos2).getCorrectionState() == 1) {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12618LlIl.setVisibility(0);
            } else {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12618LlIl.setVisibility(8);
            }
            if (this.mConvertChapters.get(chapterPos2).allowDownload == 1) {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12617L11.setVisibility(0);
            } else {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12617L11.setVisibility(8);
            }
            if (ReadSettingUtil.INSTANCE.isDay()) {
                if (this.mConvertChapters.get(chapterPos2).commentSwitch == 1) {
                    ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12622.setImageResource(R$drawable.ic_open_comment);
                    return;
                } else {
                    ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12622.setImageResource(R$drawable.ic_close_comment);
                    return;
                }
            }
            if (this.mConvertChapters.get(chapterPos2).commentSwitch == 1) {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12622.setImageResource(R$drawable.ic_open_comment_night);
            } else {
                ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12622.setImageResource(R$drawable.ic_close_comment_night);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void updateReadLongPressPop() {
        boolean zIsDay = ReadSettingUtil.INSTANCE.isDay();
        this.longPressMenuItems.clear();
        this.longPressMenuItems.add(new LlLLL.ILil(getString(R$string.complaint), zIsDay ? R$drawable.icon_complaint_white : R$drawable.icon_complaint_white_night));
    }

    public final void autoClickPos(int phagraphIndex, int chapterPos2) {
        if (CollectionUtils.isEmpty(this.mConvertChapters)) {
            return;
        }
        new IL1Iii.C0067IL1Iii(getInstance()).m2542lIiI(Boolean.FALSE).m2539Ll1(true).m2545lLi1LL(false).ILil(new CommentAndErrorDialog(this, phagraphIndex, this.mConvertChapters.get(chapterPos2))).show();
    }

    public final void clear() {
        HashMap<Integer, Integer> map = this.record;
        if (map != null) {
            map.clear();
        }
    }

    public final void dayAndNightUI() {
        if (ReadSettingUtil.INSTANCE.isDay()) {
            LL1IL.ILil().f9285LIll = R$drawable.icon_check_start;
            LL1IL.ILil().f9291ill = R$drawable.icon_check_end;
            LL1IL.ILil().f9281IIi = LL1IL.ILil().f9292l1IIi1;
            LL1IL.ILil().f9303LLlI1.setColor(LL1IL.ILil().f9302);
        } else {
            LL1IL.ILil().f9285LIll = R$drawable.icon_check_start_day_night;
            LL1IL.ILil().f9291ill = R$drawable.icon_check_end_night;
            LL1IL.ILil().f9281IIi = LL1IL.ILil().f9287L1l;
            LL1IL.ILil().f9303LLlI1.setColor(LL1IL.ILil().f9298iILLl);
        }
        LL1IL.ILil().I1I(this);
    }

    public final int getFrom() {
        return this.from;
    }

    public final long getLastTime() {
        return this.lastTime;
    }

    public final int getPosition() {
        return this.position;
    }

    public final HashMap<Integer, Integer> getRecord() {
        return this.record;
    }

    public final RewardInterface getRewardInterface() {
        return this.rewardInterface;
    }

    public final boolean getShowHighLight() {
        return this.showHighLight;
    }

    public final int getTxtPagePosition() {
        return this.txtPageList.get(this.position).f9648ill;
    }

    public final void getUserInfo() {
        JavaToKotlinNet.INSTANCE.getMyInfo(new J2KCallBack() { // from class: com.novelah.page.read.ReadActivity.getUserInfo.1
            @Override // com.novelah.net.J2KCallBack
            public void backT(Object any) {
                if (any != null && (any instanceof UserInfo)) {
                    UserInfo userInfo = (UserInfo) any;
                    try {
                        int size = ReadActivity.this.mConvertChapters.size();
                        for (int i = 0; i < size; i++) {
                            ChapterBean chapterBean = (ChapterBean) ReadActivity.this.mConvertChapters.get(i);
                            Intrinsics.checkNotNull(userInfo.getBalancegold());
                            chapterBean.setBalanceGold(Integer.parseInt(r3));
                        }
                        VerticalBookPageAdapter verticalBookPageAdapter = ReadActivity.this.pagerAdapter;
                        if (verticalBookPageAdapter != null) {
                            verticalBookPageAdapter.notifyDataSetChanged();
                        }
                        BookViewPagerAdapter bookViewPagerAdapter = ReadActivity.this.pagerAdapterHorizontal;
                        if (bookViewPagerAdapter != null) {
                            bookViewPagerAdapter.notifyDataSetChanged();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    public final ValueAnimator getValueAnimator() {
        return this.valueAnimator;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public Class<ReadViewModel> getViewModelClass() {
        return ReadViewModel.class;
    }

    /* JADX INFO: renamed from: isJoinReadChallengeTaskResp, reason: from getter */
    public final IsJoinReadChallengeTaskResp getIsJoinReadChallengeTaskResp() {
        return this.isJoinReadChallengeTaskResp;
    }

    public final void keepScreenOn(boolean keepScreenOn) {
        if (keepScreenOn) {
            getWindow().addFlags(128);
        } else {
            getWindow().clearFlags(128);
        }
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.CHAPTER_BOTTOM_AD_FREE_SUCC, Boolean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.ReadActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Boolean) t).getClass();
                this.this$0.getMViewModel().readPageAdFree();
            }
        });
        getMViewModel().getVmReadPageAdFreeResp().observe(this, new ReadActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.read.lL
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadActivity.observe$lambda$1(this.f9511ill, (ReadPageAdFreeResp) obj);
            }
        }));
        p2691lIii.IL1Iii.ILil(BusKeyKt.Add_Paragraph_Correction_Num, AddParagraphCorrectionNumBean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.iI丨1LI
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$2(this.f28060IL1Iii, (AddParagraphCorrectionNumBean) obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Add_OrReduce_Paragraph_Correction_Num, AddOrReduceParagraphCorrectionNumByCommentBean.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.i丨ILiiLl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$3(this.f28080IL1Iii, (AddOrReduceParagraphCorrectionNumByCommentBean) obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Subscribe_Event, l11IL.ILil.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.ILI1Ll
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity readActivity = this.f27984IL1Iii;
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
                ReadActivity.observe$lambda$4(readActivity, null);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Hide_System_Bar).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.l丨
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$5(this.f28090IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Login_Success).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.丨1丨iIl
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$6(this.f28136IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Refresh_Book).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.LII
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f27994IL1Iii.loadBook(false);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Clear_High_Light).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.LIlLi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$8(this.f27995IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Remove_Read_Activity).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.lI1I1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$9(this.f28081IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.BannerLoadAdEvent).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.li
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$10(this.f28087IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.I1IILIIL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$11(this.f27979IL1Iii, (PayEvent) obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Reload_Book).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.ill1LI1l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$12(this.f28075IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Show_Order_Continue_Dialog).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.lIIiIlL丨
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$13(this.f28082IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.LOCK_CHAPTER_EVENT, p168lilIL.IL1Iii.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.丨i1丨1丨LL
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity readActivity = this.f28139IL1Iii;
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
                ReadActivity.observe$lambda$14(readActivity, null);
            }
        });
        p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Continue_Read).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.iIl1il丨
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$15(this.f28059IL1Iii, obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.RewardEvent, p168lilIL.I1I.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.LI11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$16(this.f27993IL1Iii, (p168lilIL.I1I) obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.RequestRewardAdEvent, p168lilIL.I1I.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.LiL1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$17(this.f28011IL1Iii, (p168lilIL.I1I) obj);
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.SELECT_FONT_COLOR, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.Liil1L1l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f28012IL1Iii.changeNightAndDaySetting();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.LockChapterStateChange, Integer.TYPE).mo15763IL(this, new Observer() { // from class: com.novelah.page.read.i丨1I1I1l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ReadActivity.observe$lambda$19(this.f28079IL1Iii, ((Integer) obj).intValue());
            }
        });
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.valueAnimator.cancel();
        ObjectAnimator objectAnimator = this.objectAnimation;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        unregisterReceiver(this.mReceiver);
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.runnable);
        }
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.onDestroy();
        }
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        dismissLoading();
        iILLL1.llliI().m8017I1L11L(null);
        iILLL1.llliI().f28067Lil = null;
        NativeMoPubAdByOneUtil.getInstance().destroy(GoogleADConstant.NOVEL_UNITE_NATIVE);
        super.onDestroy();
    }

    public final void saveLastChapterReadPosition(int actionType) {
        List<li1Ii1i> list;
        int i;
        if (this.isFromCorrectionRecord || this.isFromVoteRecord || (list = this.txtPageList) == null || list.size() == 0) {
            return;
        }
        try {
            NovelBean novelBean = this.mBook;
            if (novelBean != null) {
                Intrinsics.checkNotNull(novelBean);
                long novelId = novelBean.getNovelId();
                StringBuilder sb = new StringBuilder();
                sb.append(novelId);
                if (!TextUtils.isEmpty(sb.toString()) && chapterPos != -1 && (i = this.position) != -1) {
                    findRecentPage(i);
                    ChapterBean chapterBean = this.mChapters.get(chapterPos);
                    NovelBean novelBean2 = this.mBook;
                    Intrinsics.checkNotNull(novelBean2);
                    novelBean2.setHisttoryChapterNum(chapterBean.getChapterNo());
                    NovelBean novelBean3 = this.mBook;
                    Intrinsics.checkNotNull(novelBean3);
                    novelBean3.setHistoryChapterId(chapterBean.getNovelChapterId());
                    IL.m10291IL().Ilil(this.mBook);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        postSaveReadRecord(true, actionType);
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public final void setJoinReadChallengeTaskResp(IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp) {
        this.isJoinReadChallengeTaskResp = isJoinReadChallengeTaskResp;
    }

    public final void setLastTime(long j) {
        this.lastTime = j;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRecord(HashMap<Integer, Integer> map) {
        this.record = map;
    }

    public final void setRewardInterface(RewardInterface rewardInterface) {
        this.rewardInterface = rewardInterface;
    }

    public final void setShowHighLight(boolean z) {
        this.showHighLight = z;
    }

    public final void setValueAnimator(ValueAnimator valueAnimator) {
        this.valueAnimator = valueAnimator;
    }

    public final void showAddToCollectDialog(long novelId) {
        IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(getInstance());
        Boolean bool = Boolean.FALSE;
        c0067IL1Iii.Ilil(bool).m2545lLi1LL(false).m2538IiL(Boolean.TRUE).m2537IL(bool).ILil(new AddToCollectDialog(this, novelId, new AddToCollectDialog.IL1Iii() { // from class: com.novelah.page.read.ReadActivity.showAddToCollectDialog.1
            public void cancel() {
            }

            @Override // com.novelah.widget.dialog.AddToCollectDialog.IL1Iii
            public void ok() {
                SplashActivity.Companion companion = SplashActivity.INSTANCE;
                if (companion.getOpenRead() || !HomeActivity.INSTANCE.isOpen()) {
                    companion.setOpenRead(false);
                    HomeActivity.INSTANCE.open(ReadActivity.this);
                }
                ReadActivity.this.finish();
            }
        })).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRandomNumber(String adPositionCode) {
        if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
            return 0;
        }
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(adPositionCode);
        Random random = new Random();
        String nummin = adListPositionResponse.getNummin();
        Intrinsics.checkNotNullExpressionValue(nummin, "getNummin(...)");
        int i = Integer.parseInt(nummin);
        String nummax = adListPositionResponse.getNummax();
        Intrinsics.checkNotNullExpressionValue(nummax, "getNummax(...)");
        int i2 = Integer.parseInt(nummax);
        if (i2 == 0) {
            return 0;
        }
        if (i == i2) {
            return i2;
        }
        return random.nextInt((int) Math.abs(i2 - i)) + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean hideReadMenu() {
        boolean z;
        if (((ActivityReadBinding) getBinding()).f28307L1iI1.getVisibility() == 0) {
            toggleMenu(true);
            z = true;
        } else {
            z = false;
        }
        if (((ActivityReadBinding) getBinding()).f28319l1Lll.getVisibility() == 0) {
            ((ActivityReadBinding) getBinding()).f28319l1Lll.setVisibility(8);
            ((ActivityReadBinding) getBinding()).f28319l1Lll.startAnimation(this.mBottomOutAnim);
            return true;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void hideSystemBar() {
        if (((ActivityReadBinding) getBinding()).f28307L1iI1.getVisibility() != 0) {
            IIiI.I1I(this);
            IIiI.ILil(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initAnima() {
        if (((ActivityReadBinding) getBinding()).f10381ILLIi != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((ActivityReadBinding) getBinding()).f10381ILLIi, "rotation", 0.0f, 8.0f, -20.0f, 6.0f, -6.0f, 0.0f, 1.0f, 0.0f);
            this.objectAnimation = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initListener$lambda$37(ReadActivity readActivity, View view) {
        readActivity.hideReadMenu();
        ((ActivityReadBinding) readActivity.getBinding()).f28320lL.openDrawer(8388611);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$39(final ReadActivity readActivity, View view) {
        String novelCollect;
        readActivity.hideReadMenu();
        NovelBean novelBean = readActivity.mBook;
        Long lValueOf = null;
        if (novelBean != null) {
            novelCollect = novelBean.getNovelCollect();
        } else {
            novelCollect = null;
        }
        if (Intrinsics.areEqual(novelCollect, "1")) {
            return;
        }
        JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
        NovelBean novelBean2 = readActivity.mBook;
        if (novelBean2 != null) {
            lValueOf = Long.valueOf(novelBean2.getNovelId());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lValueOf);
        javaToKotlinNet.addToCollect(sb.toString(), new J2KCallBack() { // from class: com.novelah.page.read.ReadActivity$initListener$11$1
            @Override // com.novelah.net.J2KCallBack
            public void backT(Object any) {
                if (any == JavaToKotlinNet.ServiceFail) {
                    return;
                }
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Refresh_Book_Rack).I1I("");
                ReadActivity readActivity2 = this.this$0;
                ILLIi.I1I(readActivity2, readActivity2.getResources().getString(R$string.addToMyCollectSuccess));
                NovelBean novelBean3 = this.this$0.mBook;
                if (novelBean3 != null) {
                    novelBean3.setNovelCollect("1");
                }
                this.this$0.initFavorites(ReadSettingUtil.INSTANCE.isDay());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$41(ReadActivity readActivity, View view) {
        NovelBean novelBean;
        if (!AbstractC3169il.I1I(view.getId()) && readActivity.mBook != null && LoginUtil.INSTANCE.isLogin(readActivity) && (novelBean = readActivity.mBook) != null) {
            DownloadActivity.INSTANCE.open(readActivity, novelBean.getNovelId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$43(ReadActivity readActivity, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                int i = 1;
                if (readActivity.mConvertChapters.get(chapterPos).commentSwitch == 1) {
                    ILLIi.Ilil(readActivity, readActivity.getString(R$string.hidden_comment));
                    i = 0;
                } else {
                    ILLIi.Ilil(readActivity, readActivity.getString(R$string.displayed_comment));
                }
                NovelBean novelBean = readActivity.mBook;
                if (novelBean != null) {
                    JavaToKotlinNet.INSTANCE.bookReviewSwitchRequest(new BookReviewSwitchRequest(novelBean.getNovelId(), i), new J2KCallBackWithT<Object>() { // from class: com.novelah.page.read.ReadActivity$initListener$13$1$1
                        @Override // com.novelah.net.J2KCallBackWithT
                        public void backT(Object any) {
                        }
                    });
                }
                Iterator<ChapterBean> it = readActivity.mConvertChapters.iterator();
                while (it.hasNext()) {
                    it.next().commentSwitch = i;
                }
                readActivity.showIcon(chapterPos);
                VerticalBookPageAdapter verticalBookPageAdapter = readActivity.pagerAdapter;
                if (verticalBookPageAdapter != null) {
                    verticalBookPageAdapter.notifyDataSetChanged();
                }
                BookViewPagerAdapter bookViewPagerAdapter = readActivity.pagerAdapterHorizontal;
                if (bookViewPagerAdapter != null) {
                    bookViewPagerAdapter.notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$44(ReadActivity readActivity, View view) {
        if (readActivity.checkShowAddBookDialog()) {
            NovelBean novelBean = readActivity.mBook;
            if (novelBean != null) {
                Intrinsics.checkNotNull(novelBean);
                readActivity.showAddToCollectDialog(novelBean.getNovelId());
                return;
            }
            return;
        }
        SplashActivity.Companion companion = SplashActivity.INSTANCE;
        if (companion.getOpenRead() || !HomeActivity.INSTANCE.isOpen()) {
            companion.setOpenRead(false);
            HomeActivity.INSTANCE.open(readActivity);
        }
        readActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initListener$lambda$45(ReadActivity readActivity, View view) {
        ((ActivityReadBinding) readActivity.getBinding()).f28319l1Lll.Lil();
        ((ActivityReadBinding) readActivity.getBinding()).f28319l1Lll.setVisibility(0);
        ((ActivityReadBinding) readActivity.getBinding()).f28319l1Lll.startAnimation(readActivity.mBottomInAnim);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$46(ReadActivity readActivity, View view) {
        NovelBean novelBean;
        Long lValueOf;
        if (AbstractC3169il.I1I(view.getId()) || (novelBean = readActivity.mBook) == null) {
            return;
        }
        if (novelBean != null) {
            lValueOf = Long.valueOf(novelBean.getNovelId());
        } else {
            lValueOf = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(lValueOf);
        com.novelah.widget.dialog.Ll1.I1I(readActivity, sb.toString(), false);
    }

    private final void initRewardAdUtil(String adPositionCode) {
        if (!ADUtil.isShowAdViewByCode(adPositionCode)) {
            return;
        }
        RewardAdUtil.getInstance().loadRewardAd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initTopMenu() {
        ((ActivityReadBinding) getBinding()).f28307L1iI1.setPadding(0, Ll11.IiL.m2422l(this), 0, 0);
        ((ActivityReadBinding) getBinding()).f28307L1iI1.getLayoutParams().height = getResources().getDimensionPixelSize(2131165723) + Ll11.IiL.m2422l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$26(ReadActivity readActivity) {
        IIiI.I1I(readActivity);
        IIiI.ILil(readActivity);
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        if (readSettingUtil.getBrightProgress() != 0) {
            L11I.IL1Iii(readActivity, readSettingUtil.getBrightProgress());
        }
        readActivity.loadBook(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$29(ReadActivity readActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        Job job = readActivity.countDownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        readActivity.showSupportTip = true;
        SubscribeActivity.INSTANCE.open(readActivity);
    }

    private final void lockChapter(int type) {
        iILLL1.llliI().m8040l(clickBuyPointChapter, type).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity.lockChapter.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.Observer
            public void onNext(TxtChapter o) {
                Intrinsics.checkNotNullParameter(o, "o");
                try {
                    iILLL1 iilll1LlliI = iILLL1.llliI();
                    Companion companion = ReadActivity.INSTANCE;
                    iilll1LlliI.m8031lIiI(companion.getClickBuyPointChapter());
                    ReadActivity.this.txtPageList.clear();
                    List list = ReadActivity.this.txtPageList;
                    List listM7960il = o.m7960il();
                    Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                    list.addAll(listM7960il);
                    VerticalBookPageAdapter verticalBookPageAdapter = ReadActivity.this.pagerAdapter;
                    if (verticalBookPageAdapter != null) {
                        verticalBookPageAdapter.notifyDataSetChanged();
                    }
                    BookViewPagerAdapter bookViewPagerAdapter = ReadActivity.this.pagerAdapterHorizontal;
                    if (bookViewPagerAdapter != null) {
                        bookViewPagerAdapter.notifyDataSetChanged();
                    }
                    if (ReadUtils.isVertical()) {
                        ((ActivityReadBinding) ReadActivity.this.getBinding()).f10404.scrollToPosition(iILLL1.llliI().m80431(ReadActivity.this.txtPageList, companion.getClickBuyPointChapter(), 0));
                    } else {
                        ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(iILLL1.llliI().m80431(ReadActivity.this.txtPageList, companion.getClickBuyPointChapter(), 0), false);
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void nextPage() {
        if (!AbstractC3169il.IL1Iii()) {
            LlLLL llLLL = this.longPressMenu;
            if (llLLL != null && llLLL.f9323L1l) {
                clearSelect();
                return;
            }
            li1Ii1i li1ii1i = this.txtPageList.get(this.position);
            if (li1ii1i != null && li1ii1i.f9642LlIl != 1) {
                if (this.position == this.txtPageList.size() - 1) {
                    if (chapterPos + 1 < this.mConvertChapters.size()) {
                        TxtChapter txtChapterM8023L111 = iILLL1.llliI().m8023L111(chapterPos + 1);
                        if (txtChapterM8023L111 != null) {
                            Iterator<li1Ii1i> it = this.txtPageList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    li1Ii1i next = it.next();
                                    if (next.f9640L11 == txtChapterM8023L111.f28037ILil && next.f9642LlIl == 0) {
                                        break;
                                    }
                                } else {
                                    List<li1Ii1i> list = this.txtPageList;
                                    List listM7960il = txtChapterM8023L111.m7960il();
                                    Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                                    list.addAll(listM7960il);
                                    break;
                                }
                            }
                            VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
                            if (verticalBookPageAdapter != null) {
                                verticalBookPageAdapter.notifyDataSetChanged();
                            }
                            BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
                            if (bookViewPagerAdapter != null) {
                                bookViewPagerAdapter.notifyDataSetChanged();
                            }
                            ViewPager2 viewPager2 = ((ActivityReadBinding) getBinding()).f10383L11;
                            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
                            return;
                        }
                        preLoad(false, true, chapterPos + 1, true, false);
                        return;
                    }
                    return;
                }
                ViewPager2 viewPager22 = ((ActivityReadBinding) getBinding()).f10383L11;
                viewPager22.setCurrentItem(viewPager22.getCurrentItem() + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$1(ReadActivity readActivity, ReadPageAdFreeResp readPageAdFreeResp) {
        MMKVUtils.INSTANCE.putLong(SpKeyConstantKt.CHAPTER_BOTTOM_AD_FREE_ENDTIME, Long.valueOf(System.currentTimeMillis() + ((long) (readPageAdFreeResp.getFreeMinutes() * 60000))));
        readActivity.removeAd(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void observe$lambda$10(ReadActivity readActivity, Object obj) {
        ((ActivityReadBinding) readActivity.getBinding()).f28316iI.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = ((ActivityReadBinding) readActivity.getBinding()).f28311LL.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = 0;
        loadBannerStatus = false;
        iILLL1.llliI().LLL(readActivity, chapterPos).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ReadActivity$observe$11$1(readActivity, chapterPos));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$6(ReadActivity readActivity, Object obj) {
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() > 0) {
            readActivity.loadBook(false);
        }
        readActivity.from = 0;
        readActivity.postTask();
        readActivity.readRewardResp = null;
        readActivity.queryChapterQuestionAnswer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void prePage() {
        if (!AbstractC3169il.IL1Iii()) {
            LlLLL llLLL = this.longPressMenu;
            if (llLLL != null && llLLL.f9323L1l) {
                clearSelect();
                return;
            }
            li1Ii1i li1ii1i = this.txtPageList.get(this.position);
            if (li1ii1i != null && li1ii1i.f9642LlIl != 1) {
                if (this.position == 0) {
                    if (chapterPos - 1 >= 0) {
                        TxtChapter txtChapterM8023L111 = iILLL1.llliI().m8023L111(chapterPos - 1);
                        if (txtChapterM8023L111 != null) {
                            Iterator<li1Ii1i> it = this.txtPageList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    li1Ii1i next = it.next();
                                    if (next.f9640L11 == txtChapterM8023L111.f28037ILil && next.f9642LlIl == 0) {
                                        break;
                                    }
                                } else {
                                    List<li1Ii1i> list = this.txtPageList;
                                    List listM7960il = txtChapterM8023L111.m7960il();
                                    Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                                    list.addAll(0, listM7960il);
                                    break;
                                }
                            }
                            VerticalBookPageAdapter verticalBookPageAdapter = this.pagerAdapter;
                            if (verticalBookPageAdapter != null) {
                                verticalBookPageAdapter.notifyDataSetChanged();
                            }
                            BookViewPagerAdapter bookViewPagerAdapter = this.pagerAdapterHorizontal;
                            if (bookViewPagerAdapter != null) {
                                bookViewPagerAdapter.notifyDataSetChanged();
                            }
                            ((ActivityReadBinding) getBinding()).f10383L11.setCurrentItem(txtChapterM8023L111.m7960il().size(), false);
                            ((ActivityReadBinding) getBinding()).f10383L11.setCurrentItem(txtChapterM8023L111.m7960il().size() - 1, true);
                            return;
                        }
                        preLoad(true, true, chapterPos - 1, true, false);
                    }
                } else if (!ReadUtils.isVertical()) {
                    ((ActivityReadBinding) getBinding()).f10383L11.setCurrentItem(this.position - 1);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordReadTime() {
        IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp;
        if (System.currentTimeMillis() - this.lastTime >= 10000 && (isJoinReadChallengeTaskResp = this.isJoinReadChallengeTaskResp) != null && isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp.isJoin) {
            recordMinutes(isJoinReadChallengeTaskResp, "reading");
            this.lastTime = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void removeAd$lambda$22(ReadActivity readActivity, int i, int i2, boolean z, boolean z2) {
        int iM8032lIII = iILLL1.llliI().m8032lIII(readActivity.txtPageList, i) + i2;
        int i3 = iM8032lIII + 1;
        if (i3 < readActivity.txtPageList.size() && z) {
            ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(i3, true);
        } else {
            ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(iM8032lIII, false);
        }
        if (iM8032lIII >= 0 && iM8032lIII < readActivity.txtPageList.size()) {
            if (z2) {
                if (i3 < readActivity.txtPageList.size()) {
                    RecyclerView bookViewPager = ((ActivityReadBinding) readActivity.getBinding()).f10404;
                    Intrinsics.checkNotNullExpressionValue(bookViewPager, "bookViewPager");
                    readActivity.smoothMoveToPosition(bookViewPager, i3);
                }
            } else {
                RecyclerView bookViewPager2 = ((ActivityReadBinding) readActivity.getBinding()).f10404;
                Intrinsics.checkNotNullExpressionValue(bookViewPager2, "bookViewPager");
                readActivity.smoothMoveToPosition(bookViewPager2, iM8032lIII);
            }
        }
        if (z) {
            new IL1Iii.C0067IL1Iii(readActivity).ILil(new FreeADSuccessDialog(readActivity, SPUtils.getInt(MainConstant.app_config_free_advert_minute, 0))).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void removeAdVideo$lambda$23(ReadActivity readActivity, int i, int i2, boolean z, boolean z2) {
        int iM8032lIII = iILLL1.llliI().m8032lIII(readActivity.txtPageList, i) + i2;
        int i3 = iM8032lIII + 1;
        if (i3 < readActivity.txtPageList.size() && z) {
            ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(i3, true);
        } else {
            ((ActivityReadBinding) readActivity.getBinding()).f10383L11.setCurrentItem(iM8032lIII, false);
        }
        if (iM8032lIII >= 0 && iM8032lIII < readActivity.txtPageList.size()) {
            if (z2) {
                if (i3 < readActivity.txtPageList.size()) {
                    RecyclerView bookViewPager = ((ActivityReadBinding) readActivity.getBinding()).f10404;
                    Intrinsics.checkNotNullExpressionValue(bookViewPager, "bookViewPager");
                    readActivity.smoothMoveToPosition(bookViewPager, i3);
                }
            } else {
                RecyclerView bookViewPager2 = ((ActivityReadBinding) readActivity.getBinding()).f10404;
                Intrinsics.checkNotNullExpressionValue(bookViewPager2, "bookViewPager");
                readActivity.smoothMoveToPosition(bookViewPager2, iM8032lIII);
            }
        }
        if (z && issueCardItem != null) {
            IL1Iii.C0067IL1Iii c0067IL1Iii = new IL1Iii.C0067IL1Iii(readActivity);
            Boolean bool = Boolean.FALSE;
            c0067IL1Iii.m2537IL(bool).Ilil(bool).ILil(new GetCardNovelDialog(readActivity, issueCardItem)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void resetWhenChangeOrientation() {
        if (ReadUtils.isVertical()) {
            ((ActivityReadBinding) getBinding()).f10393ill.setVisibility(0);
            ((ActivityReadBinding) getBinding()).f10404.setVisibility(0);
            ((ActivityReadBinding) getBinding()).f10383L11.setVisibility(8);
            ((ActivityReadBinding) getBinding()).f10396lIIiIlL.setVisibility(0);
            ((ActivityReadBinding) getBinding()).f28311LL.setVisibility(8);
            return;
        }
        ((ActivityReadBinding) getBinding()).f10393ill.setVisibility(8);
        ((ActivityReadBinding) getBinding()).f10404.setVisibility(8);
        ((ActivityReadBinding) getBinding()).f10383L11.setVisibility(0);
        ((ActivityReadBinding) getBinding()).f10396lIIiIlL.setVisibility(8);
        ((ActivityReadBinding) getBinding()).f28311LL.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveReadReward() {
        int i;
        QueryReadRewardTaskInfo taskInfo;
        String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
        Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
        if (strM4426IL.length() != 0 && this.mBook != null && !CollectionUtils.isEmpty(this.mChapters) && (i = chapterPos) >= 0 && i <= this.mChapters.size()) {
            this.valueAnimator.cancel();
            int taskId = 0;
            this.singleAnimationFinish = false;
            QueryReadRewardResp queryReadRewardResp = this.readRewardResp;
            if (queryReadRewardResp != null && (taskInfo = queryReadRewardResp.getTaskInfo()) != null) {
                taskId = taskInfo.getTaskId();
            }
            int i2 = taskId;
            NovelBean novelBean = this.mBook;
            Intrinsics.checkNotNull(novelBean);
            JavaToKotlinNet.INSTANCE.saveReadRewardReq(new SaveReadRewardReq(novelBean.getNovelId(), this.mChapters.get(chapterPos).getNovelChapterId(), i2), new C29292());
        }
    }

    private final void showInterAd(int position) {
        showErrorVote(position);
    }

    private final void showSystemBar() {
        IIiI.Ilil(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void skipToChapterAndPage(final int goChapterPos, final int pagePos) {
        int iM8028LlLLL = iILLL1.llliI().m8028LlLLL(this.txtPageList, goChapterPos, pagePos);
        if (iM8028LlLLL == -1) {
            iILLL1.llliI().m8042LLlI1(goChapterPos).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity.skipToChapterAndPage.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.Observer
                public void onNext(TxtChapter o) {
                    Intrinsics.checkNotNullParameter(o, "o");
                    try {
                        if (!ReadActivity.this.isDestroyed() && !ReadActivity.this.isFinishing() && o.m7960il() != null && o.m7960il().size() != 0) {
                            EmptyView emptyView = ReadActivity.this.ev;
                            if (emptyView != null) {
                                emptyView.ILil();
                            }
                            ((ActivityReadBinding) ReadActivity.this.getBinding()).f10387iI1iI.setVisibility(8);
                            ((ActivityReadBinding) ReadActivity.this.getBinding()).f10404.setOnTouchListener(null);
                            ReadActivity.this.txtPageList.clear();
                            List list = ReadActivity.this.txtPageList;
                            List listM7960il = o.m7960il();
                            Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                            list.addAll(listM7960il);
                            VerticalBookPageAdapter verticalBookPageAdapter = ReadActivity.this.pagerAdapter;
                            if (verticalBookPageAdapter != null) {
                                verticalBookPageAdapter.notifyDataSetChanged();
                            }
                            BookViewPagerAdapter bookViewPagerAdapter = ReadActivity.this.pagerAdapterHorizontal;
                            if (bookViewPagerAdapter != null) {
                                bookViewPagerAdapter.notifyDataSetChanged();
                            }
                            int iM80431 = iILLL1.llliI().m80431(ReadActivity.this.txtPageList, goChapterPos, pagePos);
                            if (ReadUtils.isVertical()) {
                                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10404.scrollToPosition(iM80431);
                            } else {
                                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(iM80431, false);
                            }
                            ReadActivity.INSTANCE.setChapterPos(goChapterPos);
                            ReadActivity readActivity = ReadActivity.this;
                            readActivity.alertToast((li1Ii1i) readActivity.txtPageList.get(0));
                            ((ActivityReadBinding) ReadActivity.this.getBinding()).f10393ill.I1I(ReadActivity.this.mBook, iILLL1.llliI().m8039lL(((li1Ii1i) ReadActivity.this.txtPageList.get(iM80431)).f9640L11), (li1Ii1i) ReadActivity.this.txtPageList.get(iM80431));
                            ReadActivity.this.saveLastChapterReadPosition(3);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            return;
        }
        try {
            this.position = iM8028LlLLL;
            ((ActivityReadBinding) getBinding()).f10404.scrollToPosition(iM8028LlLLL);
            ((ActivityReadBinding) getBinding()).f10383L11.setCurrentItem(iM8028LlLLL);
            ((ActivityReadBinding) getBinding()).f10393ill.I1I(this.mBook, iILLL1.llliI().m8039lL(this.txtPageList.get(iM8028LlLLL).f9640L11), this.txtPageList.get(iM8028LlLLL));
            saveLastChapterReadPosition(3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        chapterPos = goChapterPos;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void testAnimation$lambda$30(ReadActivity readActivity, String str, Animation animation) {
        ((ActivityReadBinding) readActivity.getBinding()).f10394i1I1I1l.setText(str);
        ((ActivityReadBinding) readActivity.getBinding()).f10394i1I1I1l.startAnimation(animation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void changeParentStyle() {
        RelativeLayout relativeLayout = ((ActivityReadBinding) getBinding()).f10390iILilI;
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        relativeLayout.setBackgroundColor(readSettingUtil.bgColorId());
        ((ActivityReadBinding) getBinding()).f104011iIl.setBackgroundColor(readSettingUtil.bgColorId());
        ((ActivityReadBinding) getBinding()).f10397l.setBackgroundColor(readSettingUtil.bgColorId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void changeReadRewardStyle() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        CircularProgressBar circularProgressBar = ((ActivityReadBinding) getBinding()).f10380IIiI;
        Resources resources = getResources();
        ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
        if (readSettingUtil.isDay()) {
            i = 2131099956;
        } else {
            i = 2131099900;
        }
        circularProgressBar.setBackgroundProgressBarColor(resources.getColor(i));
        CircularProgressBar circularProgressBar2 = ((ActivityReadBinding) getBinding()).f10380IIiI;
        Resources resources2 = getResources();
        int i8 = 2131099944;
        if (readSettingUtil.isDay()) {
            i2 = 2131099944;
        } else {
            i2 = 2131099946;
        }
        circularProgressBar2.setProgressBarColor(resources2.getColor(i2));
        IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp = this.isJoinReadChallengeTaskResp;
        if (isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp.isJoin) {
            ImageView imageView = ((ActivityReadBinding) getBinding()).f10399li11;
            if (readSettingUtil.isDay()) {
                i7 = R$drawable.ic_shandian;
            } else {
                i7 = R$drawable.ic_shandian_night;
            }
            imageView.setImageResource(i7);
        } else {
            ImageView imageView2 = ((ActivityReadBinding) getBinding()).f10399li11;
            if (readSettingUtil.isDay()) {
                i3 = R$drawable.icon_coins2;
            } else {
                i3 = R$drawable.icon_coins2_night;
            }
            imageView2.setImageResource(i3);
        }
        ImageView imageView3 = ((ActivityReadBinding) getBinding()).f10381ILLIi;
        if (readSettingUtil.isDay()) {
            i4 = R$drawable.ic_box_lingqu;
        } else {
            i4 = R$drawable.ic_box_lingqu_night;
        }
        imageView3.setImageResource(i4);
        RelativeLayout relativeLayout = ((ActivityReadBinding) getBinding()).f10384LIl;
        if (readSettingUtil.isDay()) {
            i5 = R$drawable.bg_fff1cb;
        } else {
            i5 = R$drawable.bg_635d4e;
        }
        relativeLayout.setBackgroundResource(i5);
        TextView textView = ((ActivityReadBinding) getBinding()).f104001;
        Resources resources3 = getResources();
        if (readSettingUtil.isDay()) {
            i6 = R$color.color_AC4400;
        } else {
            i6 = 2131099940;
        }
        textView.setTextColor(resources3.getColor(i6));
        TextView textView2 = ((ActivityReadBinding) getBinding()).f10394i1I1I1l;
        Resources resources4 = getResources();
        if (!readSettingUtil.isDay()) {
            i8 = 2131099940;
        }
        textView2.setTextColor(resources4.getColor(i8));
        if (this.noNeedCircular) {
            ((ActivityReadBinding) getBinding()).f10380IIiI.setProgressBarColor(getResources().getColor(2131101226));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initListener() {
        ((ActivityReadBinding) getBinding()).f10391iiIIi11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iIlL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$31(view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12618LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.L11丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$32(this.f9274ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12613lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.LlIl丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$33(this.f9309ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f10392ili11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.IIi丨丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$34(this.f9265ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f10379I1L11L.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.l丨liiI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$35(view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28320lL.setOnDragListener(new View.OnDragListener() { // from class: com.novelah.page.read.LLL
            @Override // android.view.View.OnDragListener
            public final boolean onDrag(View view, DragEvent dragEvent) {
                return ReadActivity.initListener$lambda$36(view, dragEvent);
            }
        });
        ((ActivityReadBinding) getBinding()).f28320lL.setDrawerListener(new DrawerLayout.SimpleDrawerListener() { // from class: com.novelah.page.read.ReadActivity.initListener.7
            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                super.onDrawerClosed(drawerView);
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerOpened(View drawerView) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                ReadActivity.this.refreshMenuItem(true);
                super.onDrawerOpened(drawerView);
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerSlide(View drawerView, float slideOffset) {
                Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                super.onDrawerSlide(drawerView, slideOffset);
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerStateChanged(int newState) {
                super.onDrawerStateChanged(newState);
            }
        });
        MyCommonAdapter<ChapterBean> myCommonAdapter = this.chapterBeanCommonAdapter;
        if (myCommonAdapter != null) {
            myCommonAdapter.setOnItemClickListener(new AnonymousClass8());
        }
        ((ActivityReadBinding) getBinding()).f10386LlLiLL.f28791LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iI1i丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$37(this.f9477ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12621lliiI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.I1L丨11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$38(this.f9263ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12616IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.ILL丨Ii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$39(this.f9269ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12617L11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.l丨丨i11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$41(this.f9514ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12622.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨ILI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$43(this.f9629ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f12619iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.lLIL1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$44(this.f9512ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f10386LlLiLL.f12609IIiI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iI1L1丨Ll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$45(this.f9476ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28318ill1LI1l.f28792LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iLiLI丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$46(this.f9496ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28314Liil1L1l.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.丨ili丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadActivity.initListener$lambda$47(this.f9634ill, view);
            }
        });
        ((ActivityReadBinding) getBinding()).f28319l1Lll.llliI(this, new FontSettingMenu.IL() { // from class: com.novelah.page.read.ReadActivity.initListener.18
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.novelah.page.read.FontSettingMenu.IL
            public void changeOrientation() {
                if (ReadActivity.this.getPosition() >= ReadActivity.this.txtPageList.size()) {
                    return;
                }
                ReadActivity.this.resetWhenChangeOrientation();
                ReadActivity.this.saveLastChapterReadPosition(5);
                if (!ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_UNITE_NATIVE) && !ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_UNITE_MREC)) {
                    ReadActivity.this.removeAd(false);
                }
                if (ReadActivity.this.mBook != null && ReadActivity.this.mBookService != null) {
                    IL il2 = ReadActivity.this.mBookService;
                    Intrinsics.checkNotNull(il2);
                    NovelBean novelBean = ReadActivity.this.mBook;
                    Intrinsics.checkNotNull(novelBean);
                    int iLL1IL = iILLL1.llliI().LL1IL(ReadActivity.this.txtPageList, il2.I1I(novelBean.getNovelId()).paragraphId);
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10404.scrollToPosition(iLL1IL);
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.setCurrentItem(iLL1IL, false);
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10393ill.I1I(ReadActivity.this.mBook, iILLL1.llliI().m8023L111(((li1Ii1i) ReadActivity.this.txtPageList.get(iLL1IL)).f9640L11), (li1Ii1i) ReadActivity.this.txtPageList.get(iLL1IL));
                }
                if (!SPUtils.getBoolean("showGuideKey", true)) {
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10379I1L11L.setVisibility(8);
                    return;
                }
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10379I1L11L.setVisibility(0);
                if (ReadUtils.isVertical()) {
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10388iIl1il.setVisibility(8);
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f28308LI11.setVisibility(0);
                } else {
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f10388iIl1il.setVisibility(0);
                    ((ActivityReadBinding) ReadActivity.this.getBinding()).f28308LI11.setVisibility(8);
                }
            }

            @Override // com.novelah.page.read.FontSettingMenu.IL
            public void onTextSizeChange() {
                Companion companion = ReadActivity.INSTANCE;
                final int chapterPos2 = companion.getChapterPos();
                Observable observableObserveOn = iILLL1.llliI().LLL(ReadActivity.this, companion.getChapterPos()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                final ReadActivity readActivity = ReadActivity.this;
                observableObserveOn.subscribe(new LIll() { // from class: com.novelah.page.read.ReadActivity$initListener$18$onTextSizeChange$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // io.reactivex.Observer
                    public void onNext(TxtChapter o) {
                        Intrinsics.checkNotNullParameter(o, "o");
                        try {
                            EmptyView emptyView = readActivity.ev;
                            if (emptyView != null) {
                                emptyView.ILil();
                            }
                            ((ActivityReadBinding) readActivity.getBinding()).f10387iI1iI.setVisibility(8);
                            readActivity.txtPageList.clear();
                            List list = readActivity.txtPageList;
                            List listM7960il = o.m7960il();
                            Intrinsics.checkNotNullExpressionValue(listM7960il, "getTxtPageList(...)");
                            list.addAll(listM7960il);
                            VerticalBookPageAdapter verticalBookPageAdapter = readActivity.pagerAdapter;
                            if (verticalBookPageAdapter != null) {
                                verticalBookPageAdapter.notifyDataSetChanged();
                            }
                            BookViewPagerAdapter bookViewPagerAdapter = readActivity.pagerAdapterHorizontal;
                            if (bookViewPagerAdapter != null) {
                                bookViewPagerAdapter.notifyDataSetChanged();
                            }
                            ReadActivity readActivity2 = readActivity;
                            readActivity2.setPosition(((ActivityReadBinding) readActivity2.getBinding()).f10383L11.getCurrentItem());
                            readActivity.showIcon(ReadActivity.INSTANCE.getChapterPos());
                            iILLL1.llliI().m8029iI1iI(chapterPos2);
                        } catch (Exception unused) {
                            iILLL1.llliI().m8029iI1iI(chapterPos2);
                        } catch (Throwable th) {
                            iILLL1.llliI().m8029iI1iI(chapterPos2);
                            throw th;
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        View view;
        String photo;
        String name;
        Long lValueOf;
        Long lValueOf2;
        this.mBookService = IL.m10291IL();
        this.mBook = (NovelBean) getIntent().getSerializableExtra("novelBean");
        boolean z = false;
        this.isFromCorrectionRecord = getIntent().getBooleanExtra("isFromCorrectionRecord", false);
        this.isFromVoteRecord = getIntent().getBooleanExtra("isFromVoteRecord", false);
        this.recordParagraphId = getIntent().getStringExtra("paragraphId");
        List list = (List) IiL.ILil().IL1Iii("chapterBeans");
        if (list != null && !list.isEmpty()) {
            this.mChapters.addAll(list);
            this.mConvertChapters.addAll(this.mChapters);
        }
        int size = this.mChapters.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            NovelBean novelBean = this.mBook;
            if (novelBean != null) {
                long novelChapterId = this.mChapters.get(i).getNovelChapterId();
                Long historyChapterId = novelBean.getHistoryChapterId();
                if (historyChapterId != null && novelChapterId == historyChapterId.longValue()) {
                    NovelBean novelBean2 = this.mBook;
                    if (novelBean2 != null) {
                        novelBean2.setHisttoryChapterIndex(i);
                    }
                    NovelBean novelBean3 = this.mBook;
                    if (novelBean3 != null) {
                        novelBean3.setHisttoryChapterNum(this.mChapters.get(i).getChapterNo());
                    }
                    chapterPos = i;
                    this.comingChapterId = i;
                }
            }
            i++;
        }
        NovelBean novelBean4 = this.mBook;
        if (novelBean4 != null) {
            novelBean4.setChapterTotalNum(this.mChapters.size());
        }
        List<li1Ii1i> list2 = this.txtPageList;
        li1Ii1i li1ii1iM8095iILLL1 = li1Ii1i.m8095iILLL1();
        Intrinsics.checkNotNullExpressionValue(li1ii1iM8095iILLL1, "createLoadingPage(...)");
        list2.add(li1ii1iM8095iILLL1);
        this.ev = new EmptyView(this, new View.OnClickListener() { // from class: com.novelah.page.read.LI丨l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReadActivity.initView$lambda$25(this.f9278ill, view2);
            }
        });
        FrameLayout frameLayout = ((ActivityReadBinding) getBinding()).f10387iI1iI;
        EmptyView emptyView = this.ev;
        Long lValueOf3 = null;
        if (emptyView != null) {
            view = emptyView.getView();
        } else {
            view = null;
        }
        frameLayout.addView(view, -1);
        loadBannerStatus = true;
        createRewardInterface();
        boolean zIsOpenPlacementAd = ADUtil.isOpenPlacementAd();
        openAd = zIsOpenPlacementAd;
        if (zIsOpenPlacementAd) {
            if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_UNITE_NATIVE)) {
                NativeMoPubAdByOneUtil.getInstance().getNativeAds(this, GoogleADConstant.NOVEL_UNITE_NATIVE);
                this.randomNumberVertical = getRandomNumber(GoogleADConstant.NOVEL_UNITE_NATIVE);
                this.randomNumberHorizontal = getRandomNumber(GoogleADConstant.NOVEL_UNITE_NATIVE);
            } else {
                MrecAdByOneUtil.getInstance().getMrecAds(getApplicationContext(), GoogleADConstant.NOVEL_UNITE_MREC);
                this.randomNumberVertical = getRandomNumber(GoogleADConstant.NOVEL_UNITE_MREC);
                this.randomNumberHorizontal = getRandomNumber(GoogleADConstant.NOVEL_UNITE_MREC);
            }
        }
        flag = 0;
        Ll11.IiL.m2419iILilI(this).m2424ILl(true).m2440ili11(2131099727).LL1IL();
        CircularProgressBar circularProgressBar = ((ActivityReadBinding) getBinding()).f10380IIiI;
        if (circularProgressBar != null) {
            circularProgressBar.setProgressMax(100.0f);
        }
        LL ll2 = new LL() { // from class: com.novelah.page.read.ReadActivity$initView$touchAdapter$1
            @Override // com.novelah.page.read.IL1iLI
            public void center() {
                LlLLL llLLL = this.this$0.longPressMenu;
                if (llLLL == null || !llLLL.f9323L1l) {
                    this.this$0.toggleMenu(true);
                } else {
                    this.this$0.clearSelect();
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void onLongPress(final boolean bl, final float x, final float y, int selectParagraphIndex, int chapterPos2) {
                this.this$0.isLongPress = true;
                LlLLL llLLL = this.this$0.longPressMenu;
                if (llLLL != null) {
                    llLLL.m7919il();
                }
                this.this$0.selectParagraphIndex = selectParagraphIndex;
                this.this$0.longPressChapter = chapterPos2;
                this.this$0.currentActionChapterPos = chapterPos2;
                if (selectParagraphIndex != -1) {
                    try {
                        if (((ChapterBean) this.this$0.mConvertChapters.get(this.this$0.longPressChapter)).getParagraphList() == null || ((ChapterBean) this.this$0.mConvertChapters.get(this.this$0.longPressChapter)).getParagraphList().size() <= selectParagraphIndex) {
                            return;
                        }
                        int paragraphId = ((ChapterBean) this.this$0.mConvertChapters.get(this.this$0.longPressChapter)).getParagraphList().get(selectParagraphIndex).getParagraphId();
                        StringBuilder sb = new StringBuilder();
                        sb.append(paragraphId);
                        QueryParagraphInformationRequest queryParagraphInformationRequest = new QueryParagraphInformationRequest(sb.toString());
                        JavaToKotlinNet javaToKotlinNet = JavaToKotlinNet.INSTANCE;
                        final ReadActivity readActivity = this.this$0;
                        javaToKotlinNet.queryParagraphInformationRequest(queryParagraphInformationRequest, new J2KCallBackWithT<QueryParagraphInformationResponse>() { // from class: com.novelah.page.read.ReadActivity$initView$touchAdapter$1$onLongPress$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.novelah.net.J2KCallBackWithT
                            public void backT(QueryParagraphInformationResponse data) {
                                int i2 = R$drawable.icon_complaint_white_night;
                                int i3 = R$drawable.icon_longpress_comment_night;
                                if (data == null) {
                                    LlLLL llLLL2 = readActivity.longPressMenu;
                                    if (llLLL2 != null) {
                                        llLLL2.m7919il();
                                    }
                                    readActivity.longPressMenuItems.clear();
                                    List list3 = readActivity.longPressMenuItems;
                                    String string = readActivity.getString(R$string.comment);
                                    ReadSettingUtil readSettingUtil = ReadSettingUtil.INSTANCE;
                                    if (readSettingUtil.isDay()) {
                                        i3 = 2131232165;
                                    }
                                    list3.add(new LlLLL.ILil(string, i3));
                                    List list4 = readActivity.longPressMenuItems;
                                    String string2 = readActivity.getString(R$string.complaint);
                                    if (readSettingUtil.isDay()) {
                                        i2 = 2131232087;
                                    }
                                    list4.add(new LlLLL.ILil(string2, i2));
                                    LlLLL llLLL3 = readActivity.longPressMenu;
                                    if (llLLL3 != null) {
                                        llLLL3.m7917llL1ii(((ActivityReadBinding) readActivity.getBinding()).f28320lL, 0, x, y, readActivity.longPressMenuItems, readActivity.longPressMenuListener, bl);
                                        return;
                                    }
                                    return;
                                }
                                LlLLL llLLL4 = readActivity.longPressMenu;
                                if (llLLL4 != null) {
                                    llLLL4.m7919il();
                                }
                                readActivity.longPressMenuItems.clear();
                                List list5 = readActivity.longPressMenuItems;
                                String string3 = readActivity.getString(R$string.comment);
                                ReadSettingUtil readSettingUtil2 = ReadSettingUtil.INSTANCE;
                                if (readSettingUtil2.isDay()) {
                                    i3 = 2131232165;
                                }
                                list5.add(new LlLLL.ILil(string3, i3));
                                if (((ChapterBean) readActivity.mConvertChapters.get(readActivity.longPressChapter)).getCorrectionState() != 0 && data.allowCorrection == 1) {
                                    readActivity.longPressMenuItems.add(new LlLLL.ILil(readActivity.getString(R$string.error_correction), readSettingUtil2.isDay() ? R$drawable.icon_error_correction_white : R$drawable.icon_error_correction_white_night));
                                }
                                List list6 = readActivity.longPressMenuItems;
                                String string4 = readActivity.getString(R$string.complaint);
                                if (readSettingUtil2.isDay()) {
                                    i2 = 2131232087;
                                }
                                list6.add(new LlLLL.ILil(string4, i2));
                                LlLLL llLLL5 = readActivity.longPressMenu;
                                if (llLLL5 != null) {
                                    llLLL5.m7917llL1ii(((ActivityReadBinding) readActivity.getBinding()).f28320lL, 0, x, y, readActivity.longPressMenuItems, readActivity.longPressMenuListener, bl);
                                }
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.novelah.page.read.IL1iLI
            public void onTouchClearCursor() {
                this.this$0.clearSelect();
            }

            @Override // com.novelah.page.read.LL, com.novelah.page.read.IL1iLI
            public void nextPage() {
                super.nextPage();
                if (!this.this$0.hideReadMenu()) {
                    if (this.this$0.getPosition() >= this.this$0.txtPageList.size() || ((li1Ii1i) this.this$0.txtPageList.get(this.this$0.getPosition())).f9642LlIl == 0) {
                        this.this$0.nextPage();
                    }
                }
            }

            @Override // com.novelah.page.read.LL, com.novelah.page.read.IL1iLI
            public void onIconClick(int pos, int chapterPos2) {
                super.onIconClick(pos, chapterPos2);
                this.this$0.clearSelect();
                this.this$0.autoClickPos(pos, chapterPos2);
                this.this$0.currentActionChapterPos = chapterPos2;
            }

            @Override // com.novelah.page.read.IL1iLI
            public boolean onTouch() {
                if (!ReadUtils.isVertical() || this.this$0.newState == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.novelah.page.read.LL, com.novelah.page.read.IL1iLI
            public void prePage() {
                super.prePage();
                if (!this.this$0.hideReadMenu()) {
                    if (this.this$0.getPosition() >= this.this$0.txtPageList.size() || ((li1Ii1i) this.this$0.txtPageList.get(this.this$0.getPosition())).f9642LlIl == 0) {
                        this.this$0.prePage();
                    }
                }
            }
        };
        this.pagerAdapter = new VerticalBookPageAdapter(this.txtPageList, this.mBook, ll2);
        this.pagerAdapterHorizontal = new BookViewPagerAdapter(this, this.txtPageList, this.mBook, ll2);
        ((ActivityReadBinding) getBinding()).f10383L11.setPageTransformer(new DepthPageTransformer());
        ((ActivityReadBinding) getBinding()).f10404.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.novelah.page.read.ReadActivity.initView.2
            private boolean clear;
            private LinearLayoutManager linearManager;
            private int scrollOldPosition;

            public final boolean getClear() {
                return this.clear;
            }

            public final LinearLayoutManager getLinearManager() {
                return this.linearManager;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                boolean z2 = layoutManager instanceof LinearLayoutManager;
                if (z2) {
                    int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                    if (((ActivityReadBinding) ReadActivity.this.getBinding()).f10393ill != null && iFindLastVisibleItemPosition >= 0 && iFindLastVisibleItemPosition < ReadActivity.this.txtPageList.size()) {
                        li1Ii1i li1ii1i = (li1Ii1i) ReadActivity.this.txtPageList.get(iFindLastVisibleItemPosition);
                        ((ActivityReadBinding) ReadActivity.this.getBinding()).f10393ill.I1I(ReadActivity.this.mBook, iILLL1.llliI().m8039lL(li1ii1i.f9640L11), li1ii1i);
                    }
                }
                ReadActivity.this.newState = newState;
                if (newState != 0) {
                    if (this.clear) {
                        return;
                    }
                    this.clear = true;
                    ReadActivity.this.clearSelect();
                    return;
                }
                this.clear = false;
                if (z2) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition2 = linearLayoutManager.findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition2 < 0) {
                        return;
                    }
                    ReadActivity.this.setPosition(iFindLastVisibleItemPosition2);
                    if (ReadActivity.this.getPosition() >= ReadActivity.this.txtPageList.size()) {
                        return;
                    }
                    if (ReadActivity.this.animationStartPosition == 0) {
                        ReadActivity readActivity = ReadActivity.this;
                        readActivity.animationStartPosition = readActivity.getPosition();
                    }
                    ReadActivity.this.recordReadTime();
                    if (((ActivityReadBinding) ReadActivity.this.getBinding()).f10380IIiI.getProgress() >= 100.0f && ReadActivity.this.singleAnimationFinish) {
                        ReadActivity.this.saveReadReward();
                    }
                    li1Ii1i li1ii1i2 = (li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition());
                    int i2 = li1ii1i2.f9642LlIl != 1 ? ((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition())).f9640L11 : 0;
                    Companion companion = ReadActivity.INSTANCE;
                    if (i2 < companion.getChapterPos()) {
                        int i3 = i2 - 1;
                        if (i3 >= 0) {
                            ReadActivity.this.preLoad(true, iFindFirstVisibleItemPosition == 0, i3, false, false);
                        }
                        int i4 = i2 + 1;
                        if (i4 < ReadActivity.this.mConvertChapters.size() && ReadActivity.this.getPosition() == 0) {
                            ReadActivity readActivity2 = ReadActivity.this;
                            readActivity2.preLoad(true, readActivity2.getPosition() == ReadActivity.this.txtPageList.size() - 1, i4, ReadActivity.this.getPosition() == ReadActivity.this.txtPageList.size() - 1, false);
                        }
                    } else if (i2 > companion.getChapterPos() || ReadActivity.this.getPosition() == ReadActivity.this.txtPageList.size() - 1) {
                        int i5 = i2 + 1;
                        if (i5 < ReadActivity.this.mConvertChapters.size()) {
                            ReadActivity readActivity3 = ReadActivity.this;
                            readActivity3.preLoad(false, readActivity3.getPosition() == ReadActivity.this.txtPageList.size() - 1, i5, ReadActivity.this.getPosition() == ReadActivity.this.txtPageList.size() - 1, false);
                        }
                        int i6 = i2 - 1;
                        if (i6 >= 0 && ReadActivity.this.getPosition() == 0) {
                            ReadActivity readActivity4 = ReadActivity.this;
                            readActivity4.preLoad(true, readActivity4.getPosition() == 0, i6, true, false);
                        }
                    } else {
                        int i7 = i2 - 1;
                        if (i7 >= 0 && iFindFirstVisibleItemPosition == 0) {
                            ReadActivity.this.preLoad(true, iFindFirstVisibleItemPosition == 0, i7, true, false);
                        }
                        int i8 = i2 + 1;
                        if (i8 < ReadActivity.this.mConvertChapters.size() && ReadActivity.this.getPosition() == 0) {
                            ReadActivity readActivity5 = ReadActivity.this;
                            readActivity5.preLoad(true, readActivity5.getPosition() == ReadActivity.this.txtPageList.size() - 1, i8, ReadActivity.this.getPosition() == ReadActivity.this.txtPageList.size() - 1, false);
                        }
                    }
                    companion.setChapterPos(i2);
                    ReadActivity.this.showIcon(companion.getChapterPos());
                    if (li1ii1i2.f9642LlIl == 0) {
                        ReadActivity.this.lastPosition = iFindLastVisibleItemPosition2;
                        if (ReadActivity.this.oldPosition != ReadActivity.this.getPosition()) {
                            ReadActivity.this.postSaveReadRecord(false, 1);
                        }
                        if (System.currentTimeMillis() - SPUtils.getLong(MainConstant.FREE_AD_TIME, 0L) >= SPUtils.getInt(MainConstant.app_config_free_advert_minute, 0) * 60000 && ReadActivity.this.oldPosition < ReadActivity.this.getPosition()) {
                            if (ReadActivity.this.recordScrollNumber < ReadActivity.this.randomNumberVertical) {
                                ReadActivity readActivity6 = ReadActivity.this;
                                readActivity6.showErrorVote(readActivity6.getPosition() != 0 ? ReadActivity.this.getPosition() - 1 : 0);
                            } else if (!companion.getOpenAd() || ReadActivity.this.isFreeAdTime()) {
                                ReadActivity readActivity7 = ReadActivity.this;
                                readActivity7.showErrorVote(readActivity7.getPosition() != 0 ? ReadActivity.this.getPosition() - 1 : 0);
                            } else if (ReadActivity.this.getPosition() + 1 >= ReadActivity.this.txtPageList.size()) {
                                ReadActivity readActivity8 = ReadActivity.this;
                                readActivity8.showErrorVote(readActivity8.getPosition() != 0 ? ReadActivity.this.getPosition() - 1 : 0);
                            } else if (ADUtil.isShowAdViewByCode(GoogleADConstant.NOVEL_UNITE_NATIVE)) {
                                if (NativeMoPubAdByOneUtil.getInstance().getNativeAds(ReadActivity.this, GoogleADConstant.NOVEL_UNITE_NATIVE) != null) {
                                    if (((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition() + 1)).f9642LlIl != 2) {
                                        List list3 = ReadActivity.this.txtPageList;
                                        int position = ReadActivity.this.getPosition() + 1;
                                        li1Ii1i li1ii1iILil = li1Ii1i.ILil(null, companion.getChapterPos(), ((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition())).f9648ill, ((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition())).f9652);
                                        Intrinsics.checkNotNullExpressionValue(li1ii1iILil, "createAdPage(...)");
                                        list3.add(position, li1ii1iILil);
                                        VerticalBookPageAdapter verticalBookPageAdapter = ReadActivity.this.pagerAdapter;
                                        if (verticalBookPageAdapter != null) {
                                            verticalBookPageAdapter.notifyDataSetChanged();
                                        }
                                        BookViewPagerAdapter bookViewPagerAdapter = ReadActivity.this.pagerAdapterHorizontal;
                                        if (bookViewPagerAdapter != null) {
                                            bookViewPagerAdapter.notifyDataSetChanged();
                                        }
                                    }
                                    ReadActivity.this.recordScrollNumber = 0;
                                    ReadActivity readActivity9 = ReadActivity.this;
                                    readActivity9.randomNumberVertical = readActivity9.getRandomNumber(GoogleADConstant.NOVEL_UNITE_NATIVE);
                                } else {
                                    ReadActivity readActivity10 = ReadActivity.this;
                                    readActivity10.showErrorVote(readActivity10.getPosition() != 0 ? ReadActivity.this.getPosition() - 1 : 0);
                                }
                            } else if (MrecAdByOneUtil.getInstance().getMrecAds(ReadActivity.this, GoogleADConstant.NOVEL_UNITE_MREC) != null) {
                                if (((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition() + 1)).f9642LlIl != 7) {
                                    List list4 = ReadActivity.this.txtPageList;
                                    int position2 = ReadActivity.this.getPosition() + 1;
                                    li1Ii1i li1ii1iM8094IiL = li1Ii1i.m8094IiL(null, companion.getChapterPos(), ((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition())).f9648ill, ((li1Ii1i) ReadActivity.this.txtPageList.get(ReadActivity.this.getPosition())).f9652);
                                    Intrinsics.checkNotNullExpressionValue(li1ii1iM8094IiL, "createMrecAdPage(...)");
                                    list4.add(position2, li1ii1iM8094IiL);
                                    VerticalBookPageAdapter verticalBookPageAdapter2 = ReadActivity.this.pagerAdapter;
                                    if (verticalBookPageAdapter2 != null) {
                                        verticalBookPageAdapter2.notifyDataSetChanged();
                                    }
                                    BookViewPagerAdapter bookViewPagerAdapter2 = ReadActivity.this.pagerAdapterHorizontal;
                                    if (bookViewPagerAdapter2 != null) {
                                        bookViewPagerAdapter2.notifyDataSetChanged();
                                    }
                                }
                                ReadActivity.this.recordScrollNumber = 0;
                                ReadActivity readActivity11 = ReadActivity.this;
                                readActivity11.randomNumberVertical = readActivity11.getRandomNumber(GoogleADConstant.NOVEL_UNITE_MREC);
                            } else {
                                ReadActivity readActivity12 = ReadActivity.this;
                                readActivity12.showErrorVote(readActivity12.getPosition() != 0 ? ReadActivity.this.getPosition() - 1 : 0);
                            }
                        }
                        try {
                            if (ReadActivity.this.getRecord() != null) {
                                HashMap<Integer, Integer> record = ReadActivity.this.getRecord();
                                Intrinsics.checkNotNull(record);
                                if (record.get(Integer.valueOf(i2)) == null) {
                                    Integer numValueOf = Integer.valueOf(i2);
                                    HashMap<Integer, Integer> record2 = ReadActivity.this.getRecord();
                                    Intrinsics.checkNotNull(record2);
                                    record2.put(numValueOf, 0);
                                }
                                HashMap<Integer, Integer> record3 = ReadActivity.this.getRecord();
                                Intrinsics.checkNotNull(record3);
                                Integer num = record3.get(Integer.valueOf(i2));
                                Intrinsics.checkNotNull(num);
                                int iIntValue = num.intValue();
                                if (ReadActivity.this.oldPosition < ReadActivity.this.getPosition()) {
                                    int i9 = iIntValue + 1;
                                    Integer numValueOf2 = Integer.valueOf(i2);
                                    Integer numValueOf3 = Integer.valueOf(i9);
                                    HashMap<Integer, Integer> record4 = ReadActivity.this.getRecord();
                                    Intrinsics.checkNotNull(record4);
                                    record4.put(numValueOf2, numValueOf3);
                                    if (!CollectionUtils.isEmpty(ReadActivity.this.mConvertChapters) && i2 < ReadActivity.this.mConvertChapters.size()) {
                                        ChapterBean chapterBean = (ChapterBean) ReadActivity.this.mConvertChapters.get(i2);
                                        if (chapterBean.sendRequest && (li1ii1i2.f9637IIiI || i9 >= SPUtils.getInt(MainConstant.READ_PAGE, 8))) {
                                            chapterBean.sendRequest = false;
                                            NovelBean novelBean5 = ReadActivity.this.mBook;
                                            Long lValueOf4 = novelBean5 != null ? Long.valueOf(novelBean5.getNovelId()) : null;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(lValueOf4);
                                            String string = sb.toString();
                                            long novelChapterId2 = chapterBean.getNovelChapterId();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(novelChapterId2);
                                            JavaToKotlinNet.INSTANCE.addEffectiveReadingRequest(new AddEffectiveReadingRequest(string, sb2.toString(), i9));
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        ReadActivity readActivity13 = ReadActivity.this;
                        readActivity13.oldPosition = readActivity13.getPosition();
                        ReadActivity.this.alertToast(li1ii1i2);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                try {
                    if (this.linearManager == null) {
                        this.linearManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    }
                    LinearLayoutManager linearLayoutManager = this.linearManager;
                    Intrinsics.checkNotNull(linearLayoutManager);
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    li1Ii1i li1ii1i = (li1Ii1i) ReadActivity.this.txtPageList.get(iFindLastVisibleItemPosition);
                    if (dy > 0) {
                        if (li1ii1i.f9642LlIl == 0) {
                            if (iFindLastVisibleItemPosition > this.scrollOldPosition && System.currentTimeMillis() - SPUtils.getLong(MainConstant.FREE_AD_TIME, 0L) >= SPUtils.getInt(MainConstant.app_config_free_advert_minute, 0) * 60000) {
                                ReadActivity.this.recordScrollNumber++;
                            }
                            this.scrollOldPosition = iFindLastVisibleItemPosition;
                            return;
                        }
                        return;
                    }
                    if (li1ii1i.f9642LlIl == 0) {
                        if (iFindLastVisibleItemPosition < this.scrollOldPosition && ReadActivity.this.recordScrollNumber != 0) {
                            ReadActivity.this.recordScrollNumber--;
                        }
                        this.scrollOldPosition = iFindLastVisibleItemPosition;
                    }
                } catch (Exception unused) {
                }
            }

            public final void setClear(boolean z2) {
                this.clear = z2;
            }

            public final void setLinearManager(LinearLayoutManager linearLayoutManager) {
                this.linearManager = linearLayoutManager;
            }
        });
        ((ActivityReadBinding) getBinding()).f10404.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((ActivityReadBinding) getBinding()).f10383L11.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.novelah.page.read.ReadActivity.initView.3
            private boolean isScrolled;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                if (state != 0) {
                    if (state == 1) {
                        this.isScrolled = false;
                        return;
                    } else {
                        if (state != 2) {
                            return;
                        }
                        this.isScrolled = true;
                        return;
                    }
                }
                int currentItem = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.getCurrentItem();
                RecyclerView.Adapter adapter = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.getAdapter();
                Intrinsics.checkNotNull(adapter);
                if (currentItem == adapter.getItemCount() - 1 && !this.isScrolled) {
                    ReadActivity.this.nextPage();
                } else if (((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.getCurrentItem() == 0 && !this.isScrolled) {
                    ReadActivity.this.prePage();
                }
                this.isScrolled = true;
            }

            /* JADX INFO: renamed from: isScrolled, reason: from getter */
            public final boolean getIsScrolled() {
                return this.isScrolled;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                boolean z2 = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.getLayoutDirection() == 1;
                int width = ((ActivityReadBinding) ReadActivity.this.getBinding()).f10383L11.getWidth();
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f28311LL.setTranslationX(z2 ? positionOffsetPixels - width : width - positionOffsetPixels);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:89:0x029d  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x02a8  */
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onPageSelected(int r13) {
                /*
                    Method dump skipped, instruction units count: 711
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.ReadActivity.AnonymousClass3.onPageSelected(int):void");
            }

            public final void setScrolled(boolean z2) {
                this.isScrolled = z2;
            }
        });
        ((ActivityReadBinding) getBinding()).f10404.setAdapter(this.pagerAdapter);
        ((ActivityReadBinding) getBinding()).f10383L11.setAdapter(this.pagerAdapterHorizontal);
        this.mMenuLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = ((ActivityReadBinding) getBinding()).f10402i11i;
        LinearLayoutManager linearLayoutManager = this.mMenuLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMenuLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        ((ActivityReadBinding) getBinding()).f28320lL.setDrawerLockMode(1);
        ((ActivityReadBinding) getBinding()).f28320lL.setFocusableInTouchMode(false);
        if (SPUtils.getBoolean("showGuideKeyNew", true)) {
            ((ActivityReadBinding) getBinding()).f10379I1L11L.setVisibility(0);
            if (ReadUtils.isVertical()) {
                ((ActivityReadBinding) getBinding()).f10388iIl1il.setVisibility(8);
                ((ActivityReadBinding) getBinding()).f28308LI11.setVisibility(0);
            } else {
                ((ActivityReadBinding) getBinding()).f10388iIl1il.setVisibility(0);
                ((ActivityReadBinding) getBinding()).f28308LI11.setVisibility(8);
            }
        } else {
            ((ActivityReadBinding) getBinding()).f10379I1L11L.setVisibility(8);
        }
        int screenWidth = ScreenUtils.getScreenWidth(this);
        if (screenWidth > 0) {
            ViewGroup.LayoutParams layoutParams = ((ActivityReadBinding) getBinding()).f10391iiIIi11.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
            DrawerLayout.LayoutParams layoutParams2 = (DrawerLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = (screenWidth * 8) / 10;
            ((ActivityReadBinding) getBinding()).f10391iiIIi11.setLayoutParams(layoutParams2);
        }
        this.chapterBeanCommonAdapter = new MyCommonAdapter<ChapterBean>(this.mConvertChapters) { // from class: com.novelah.page.read.ReadActivity.initView.4
            @Override // com.novelah.page.read.MyCommonAdapter
            public void convert(ViewHolder holder, ChapterBean chapterBean, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(chapterBean, "chapterBean");
                TextView textView = (TextView) holder.getView(R$id.tv_chaptername);
                if (this.selectPosition == position) {
                    textView.setTextSize(0, ReadActivity.this.getResources().getDimensionPixelOffset(2131165506));
                } else {
                    textView.setTextSize(0, ReadActivity.this.getResources().getDimensionPixelOffset(2131165462));
                }
                holder.m9284iILLL1(R$id.v_line_book, false);
                int i2 = 2131100012;
                if (isDay()) {
                    if (this.selectPosition == position) {
                        i2 = 2131099875;
                    } else if (chapterBean.isReaded != 1 && iLl.IiL.m10293IiL().m10297lLi1LL(chapterBean.getNovelChapterId()) == null) {
                        i2 = 2131101199;
                    }
                    holder.m9285lLi1LL(R$id.tv_chaptername, i2);
                    holder.m9284iILLL1(R$id.iv_lock, true);
                    if (iLl.IiL.m10293IiL().Ilil(chapterBean.getNovelChapterId()) != null) {
                        holder.I1I(R$id.iv_lock, R$drawable.ic_select);
                    } else {
                        holder.m9284iILLL1(R$id.iv_lock, false);
                    }
                } else {
                    if (this.selectPosition == position) {
                        i2 = 2131100018;
                    } else if (chapterBean.isReaded == 1 || iLl.IiL.m10293IiL().m10297lLi1LL(chapterBean.getNovelChapterId()) != null) {
                        i2 = 2131100232;
                    }
                    holder.m9285lLi1LL(R$id.tv_chaptername, i2);
                    holder.m9284iILLL1(R$id.iv_lock, true);
                    if (iLl.IiL.m10293IiL().Ilil(chapterBean.getNovelChapterId()) != null) {
                        holder.I1I(R$id.iv_lock, R$drawable.ic_select_black);
                    } else {
                        holder.m9284iILLL1(R$id.iv_lock, false);
                    }
                }
                holder.Ilil(R$id.tv_chaptername, chapterBean.getChapterTitle());
            }
        };
        Context context = ((ActivityReadBinding) getBinding()).f10402i11i.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.scroller = new LinearCenterSmoothScroller(context);
        initReadLongPressPop();
        initWidgetBg();
        initTopMenu();
        ((ActivityReadBinding) getBinding()).f10402i11i.setAdapter(this.chapterBeanCommonAdapter);
        changeParentStyle();
        changeReadRewardStyle();
        initListener();
        registerReceiver();
        LL1IL.ILil().I1I(this);
        iILLL1.llliI().m8017I1L11L(this);
        queryChapterQuestionAnswer2();
        ((ActivityReadBinding) getBinding()).f10404.post(new Runnable() { // from class: com.novelah.page.read.iI
            @Override // java.lang.Runnable
            public final void run() {
                ReadActivity.initView$lambda$26(this.f9475ill);
            }
        });
        resetWhenChangeOrientation();
        ((ActivityReadBinding) getBinding()).f28313LiL1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReadActivity.initView$lambda$27(this.f9310ill, view2);
            }
        });
        com.bumptech.glide.L11I l11iLlliI = com.bumptech.glide.ILil.llliI(this);
        NovelBean novelBean5 = this.mBook;
        if (novelBean5 != null) {
            photo = novelBean5.getPhoto();
        } else {
            photo = null;
        }
        ((com.bumptech.glide.IiL) ((com.bumptech.glide.IiL) l11iLlliI.m4203ILl(photo).m139951(R$drawable.ic_book_list_default)).Lil(R$drawable.ic_book_list_default)).m4194iLI(((ActivityReadBinding) getBinding()).f28317iIilII1);
        RoundImageView roundImageView = ((ActivityReadBinding) getBinding()).f28317iIilII1;
        NovelBean novelBean6 = this.mBook;
        if (novelBean6 != null && novelBean6.contractOnlyOne == 1) {
            z = true;
        }
        roundImageView.m8599iILLL1(z);
        TextView textView = ((ActivityReadBinding) getBinding()).f10389iI1LI;
        NovelBean novelBean7 = this.mBook;
        if (novelBean7 != null) {
            name = novelBean7.getName();
        } else {
            name = null;
        }
        textView.setText(name);
        postTask();
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.page.read.I丨
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ReadActivity.initView$lambda$28(this.f9272ill, valueAnimator);
            }
        });
        this.valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.novelah.page.read.ReadActivity.initView.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ReadActivity.this.singleAnimationFinish = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ReadActivity readActivity = ReadActivity.this;
                readActivity.animationStartPosition = readActivity.getPosition();
                ReadActivity.this.singleAnimationFinish = false;
            }
        });
        initAd(GoogleADConstant.NOVEL_CHAPTER_PAGE_BOTTOM);
        String stringExtra = getIntent().getStringExtra("fromWhere");
        String stringExtra2 = getIntent().getStringExtra(ShareConstants.FEED_SOURCE_PARAM);
        if (!TextUtils.isEmpty(stringExtra)) {
            FirebaseAnalytics fireBaseInstance = App.INSTANCE.getFireBaseInstance();
            NovelBean novelBean8 = this.mBook;
            if (novelBean8 != null) {
                lValueOf = Long.valueOf(novelBean8.novelId);
            } else {
                lValueOf = null;
            }
            fireBaseInstance.IL1Iii(stringExtra + "_read_" + lValueOf, new Bundle());
            EventUtils eventUtils = EventUtils.INSTANCE;
            NovelBean novelBean9 = this.mBook;
            if (novelBean9 != null) {
                lValueOf2 = Long.valueOf(novelBean9.novelId);
            } else {
                lValueOf2 = null;
            }
            String str = stringExtra + "_read_" + lValueOf2;
            NovelBean novelBean10 = this.mBook;
            if (novelBean10 != null) {
                lValueOf3 = Long.valueOf(novelBean10.novelId);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(lValueOf3);
            EventUtils.sendEvent$default(eventUtils, "show", str, sb.toString(), stringExtra2, 0, 16, null);
        }
        p254lL.ILil.Ilil().m16440Ll1(getApplicationContext(), App.INSTANCE.getHandler());
        ((ActivityReadBinding) getBinding()).f28310LIlLi.setClickListener(new View.OnClickListener() { // from class: com.novelah.page.read.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReadActivity.initView$lambda$29(this.f9497ill, view2);
            }
        });
    }

    public final boolean isFreeAdTime() {
        if (System.currentTimeMillis() < MMKVUtils.INSTANCE.getLong(SpKeyConstantKt.CHAPTER_BOTTOM_AD_FREE_ENDTIME, 0L)) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.mRequestCode) {
            getUserInfo();
            return;
        }
        if (requestCode == 13) {
            String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
            Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
            if (strM4426IL.length() > 0) {
                loadBook(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (((ActivityReadBinding) getBinding()).f28319l1Lll.getVisibility() == 0) {
            hideReadMenu();
            return;
        }
        if (checkShowAddBookDialog()) {
            NovelBean novelBean = this.mBook;
            if (novelBean != null) {
                Intrinsics.checkNotNull(novelBean);
                showAddToCollectDialog(novelBean.getNovelId());
                return;
            }
            return;
        }
        SplashActivity.Companion companion = SplashActivity.INSTANCE;
        if (companion.getOpenRead() || !HomeActivity.INSTANCE.isOpen()) {
            companion.setOpenRead(false);
            HomeActivity.INSTANCE.open(this);
        }
        super.onBackPressed();
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        getWindow().addFlags(8192);
        super.onCreate(savedInstanceState);
        VideoAdForWebUtil.getInstance().loadJuanBingAd(GoogleADConstant.NOVEL_CHAPTER_INSERT);
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!this.valueAnimator.isPaused()) {
            this.valueAnimator.pause();
        }
        saveLastChapterReadPosition(2);
        IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp = this.isJoinReadChallengeTaskResp;
        if (isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp != null && isJoinReadChallengeTaskResp.isJoin) {
            recordMinutes(isJoinReadChallengeTaskResp, "end");
        }
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(false);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.isAlive = true;
        if (this.showSupportTip) {
            Job job = this.countDownJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.countDownJob = ConvertExtKt.countDownByLife(this, 3, new Function1() { // from class: com.novelah.page.read.iI丨Li丨lI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadActivity.onResume$lambda$52((CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.novelah.page.read.丨i1丨1i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadActivity.onResume$lambda$53((String) obj);
                }
            }, new Function0() { // from class: com.novelah.page.read.L1iI1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReadActivity.onResume$lambda$54(this.f9276ill);
                }
            });
        }
        if (this.valueAnimator.isPaused()) {
            this.valueAnimator.resume();
        }
        hideSystemBar();
        if (showGuide && this.position == 0 && this.txtPageList.size() > 0) {
            LIl.LlLI1.ILil().m2028IiL(this.txtPageList.get(this.position));
        }
        BannerADUtil bannerADUtil = this.bannerADUtil;
        if (bannerADUtil != null) {
            bannerADUtil.setAutoRefreshEnabled(true);
        }
        JavaToKotlinNet.INSTANCE.isJoinReadChallengeTask(new IsJoinReadChallengeTaskReq(), new J2KCallBackWithT<IsJoinReadChallengeTaskResp>() { // from class: com.novelah.page.read.ReadActivity.onResume.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(IsJoinReadChallengeTaskResp any) {
                if (any == null || ReadActivity.this.isFinishing() || ReadActivity.this.isDestroyed()) {
                    return;
                }
                ReadActivity.this.setJoinReadChallengeTaskResp(any);
                IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp = ReadActivity.this.getIsJoinReadChallengeTaskResp();
                if (isJoinReadChallengeTaskResp == null || !isJoinReadChallengeTaskResp.isJoin) {
                    return;
                }
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10399li11.setImageResource(ReadSettingUtil.INSTANCE.isDay() ? R$drawable.ic_shandian : R$drawable.ic_shandian_night);
                ReadActivity readActivity = ReadActivity.this;
                readActivity.recordMinutes(readActivity.getIsJoinReadChallengeTaskResp(), "begin");
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.isAlive = false;
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            dismissLoading();
        }
    }

    public final void testAnimation(final String s) {
        final Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R$anim.move_top_dismiss);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.novelah.page.read.ReadActivity.testAnimation.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10394i1I1I1l.setVisibility(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((ActivityReadBinding) ReadActivity.this.getBinding()).f10394i1I1I1l.setVisibility(0);
            }
        });
        runOnUiThread(new Runnable() { // from class: com.novelah.page.read.ili丨11
            @Override // java.lang.Runnable
            public final void run() {
                ReadActivity.testAnimation$lambda$30(this.f9504ill, s, animationLoadAnimation);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void toggleMenu(boolean hideStatusBar) {
        initMenuAnim();
        if (((ActivityReadBinding) getBinding()).f28307L1iI1.getVisibility() == 0) {
            ((ActivityReadBinding) getBinding()).f28307L1iI1.startAnimation(this.mTopOutAnim);
            ((ActivityReadBinding) getBinding()).f28305I1IILIIL.startAnimation(this.mBottomOutAnim);
            ((ActivityReadBinding) getBinding()).f28307L1iI1.setVisibility(8);
            ((ActivityReadBinding) getBinding()).f28305I1IILIIL.setVisibility(8);
            if (hideStatusBar) {
                hideSystemBar();
            }
            if (((ActivityReadBinding) getBinding()).f28319l1Lll.getVisibility() == 0) {
                ((ActivityReadBinding) getBinding()).f28319l1Lll.setVisibility(8);
                ((ActivityReadBinding) getBinding()).f28319l1Lll.startAnimation(this.mBottomOutAnim);
                return;
            }
            return;
        }
        ((ActivityReadBinding) getBinding()).f28307L1iI1.setVisibility(0);
        ((ActivityReadBinding) getBinding()).f28305I1IILIIL.setVisibility(0);
        ((ActivityReadBinding) getBinding()).f28307L1iI1.startAnimation(this.mTopInAnim);
        ((ActivityReadBinding) getBinding()).f28305I1IILIIL.startAnimation(this.mBottomInAnim);
        showSystemBar();
    }
}
