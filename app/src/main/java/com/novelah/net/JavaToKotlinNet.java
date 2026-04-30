package com.novelah.net;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.utils.Lil;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.gms.cast.MediaError;
import com.google.api.FieldBehaviorProto;
import com.novelah.net.request.AdEventRequest;
import com.novelah.net.request.AdVideoCallbackReq;
import com.novelah.net.request.AgreePrivacyUpdateReq;
import com.novelah.net.request.CardOverTurnRequest;
import com.novelah.net.request.ChangeTaskCardUserReq;
import com.novelah.net.request.CheckVesionAppsoRequest;
import com.novelah.net.request.DailyTaskBillionPointsReviveReq;
import com.novelah.net.request.DescriptionEventReq;
import com.novelah.net.request.FBCheckRequest;
import com.novelah.net.request.FBGoogleLoginReq;
import com.novelah.net.request.FbFailRequest;
import com.novelah.net.request.GetAdResourceReq;
import com.novelah.net.request.GetAppTaskStateReq;
import com.novelah.net.request.GetArticleShareUrlRequest;
import com.novelah.net.request.GetAticleShareInfoReq;
import com.novelah.net.request.GetLackCardNameListReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.GetTaskCardContentReq;
import com.novelah.net.request.GetWapPageMenu;
import com.novelah.net.request.IssueCardRequest;
import com.novelah.net.request.LuckyAdRewardAmountReq;
import com.novelah.net.request.MessageDotRedReq;
import com.novelah.net.request.OpenScreenShowTimeRequest;
import com.novelah.net.request.QueryEarnPointTaskListReq;
import com.novelah.net.request.ReadCurrentChapterReq;
import com.novelah.net.request.RecommendedListBottomReq;
import com.novelah.net.request.RewardConfigurationReq;
import com.novelah.net.request.SaveChannelOriginalInfoRequest;
import com.novelah.net.request.SaveChapterQuestionAnswerReq;
import com.novelah.net.request.SaveChapterQuestionDoubleReq;
import com.novelah.net.request.SaveDaBfFlowNumRequest;
import com.novelah.net.request.SaveIncentiveVideoRewardRequest;
import com.novelah.net.request.SaveLoginExceptionReq;
import com.novelah.net.request.SaveNovelTranslateScoreReq;
import com.novelah.net.request.SaveShareInfoReq;
import com.novelah.net.request.ShowOpenScreenAdvRequest;
import com.novelah.net.request.SignInListRequest;
import com.novelah.net.request.SignInSuccessfullyRequest;
import com.novelah.net.request.SubscribeCouponsReq;
import com.novelah.net.request.SynthesisCardRequest;
import com.novelah.net.request.UpdateUserGooglePushTokenReq;
import com.novelah.net.response.AnswerResponse;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.CheckVesionAppsoResp;
import com.novelah.net.response.ConsumeCouponResponse;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.net.response.DescriptionEventResp;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.net.response.GetArticleShareUrlResponse;
import com.novelah.net.response.GetLackCardNameListResp;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.net.response.GetTaskCardContentResp;
import com.novelah.net.response.LuckyAdRewardAmountResp;
import com.novelah.net.response.MessageDotRedResp;
import com.novelah.net.response.OpenScreenAdvResponse;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.net.response.RecommendedListBottomResp;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.net.response.SignInListResponse;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.net.response.SubscribeCouponsResp;
import com.novelah.net.response.SynthesisCardResp;
import com.novelah.net.response.UploadCommentResp;
import com.novelah.page.pay.entity.ConsumeCouponRequest;
import com.novelah.page.read.dialog.BuyCardClassInfoRequest;
import com.novelah.page.read.entity.AddEffectiveReadingRequest;
import com.novelah.page.read.entity.BatchUnlockConfirmRequest;
import com.novelah.page.read.entity.BatchUnlockConfirmResponse;
import com.novelah.page.read.entity.BatchUnlockOptionRequest;
import com.novelah.page.read.entity.BatchUnlockOptionResponse;
import com.novelah.page.read.entity.BookReviewSwitchRequest;
import com.novelah.page.read.entity.IssueCardItem;
import com.novelah.page.read.entity.QueryCardClassInfoReq;
import com.novelah.page.read.entity.QueryParagraphInformationRequest;
import com.novelah.page.read.entity.QueryParagraphInformationResponse;
import com.novelah.page.read.entity.QueryReadRewardReq;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.read.entity.SaveReadRewardReq;
import com.novelah.page.read.entity.SaveReadRewardResp;
import com.novelah.page.task.net.ChatAccessRequest;
import com.novelah.page.task.net.ChatAccessResponse;
import com.novelah.page.task.net.ClosePopupOperateRequest;
import com.novelah.page.task.net.ConfirmOptinListResponse;
import com.novelah.page.task.net.ConfirmOptinRequest;
import com.novelah.page.task.net.GetAppPopupListRequest;
import com.novelah.page.task.net.GetAppTaskStateRequest;
import com.novelah.page.task.net.GetIncentiveGoldReq;
import com.novelah.page.task.net.GetIncentiveGoldResp;
import com.novelah.page.task.net.IsJoinReadChallengeTaskReq;
import com.novelah.page.task.net.IsJoinReadChallengeTaskResp;
import com.novelah.page.task.net.JoinReadChallengeReq;
import com.novelah.page.task.net.QueryReadChallengeDetailReq;
import com.novelah.page.task.net.QueryReadChallengeDetailResp;
import com.novelah.page.task.net.QueryShiWanListRequest;
import com.novelah.page.task.net.QueryShiWanListResponse;
import com.novelah.page.task.net.QueryShiWanMultipleDetailRequest;
import com.novelah.page.task.net.QueryShiWanMultipleDetailResponse;
import com.novelah.page.task.net.QueryShiWanTopDetailRequest;
import com.novelah.page.task.net.QueryShiWanTopDetailResponse;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapRequest;
import com.novelah.page.task.net.QueryUserMyDailyTaskWapResponse;
import com.novelah.page.task.net.QueryUserMyNewTaskWapRequest;
import com.novelah.page.task.net.QueryUserMyNewTaskWapResponse;
import com.novelah.page.task.net.QueryXianShiTaskWapRequest;
import com.novelah.page.task.net.QueryXianShiTaskWapResponse;
import com.novelah.page.task.net.ReceiveShiWanMultipleBoxRequest;
import com.novelah.page.task.net.SaveReadChallengeTaskTimeReq;
import com.novelah.page.task.net.SaveReadChallengeTaskTimeResp;
import com.novelah.page.task.net.SaveReceiveRewardRequest;
import com.novelah.page.task.net.TaskCenterBoxListRequest;
import com.novelah.page.task.net.TaskCenterBoxListResponse;
import com.novelah.page.task.net.UserReceiveReadChallengeBoxReq;
import com.novelah.page.task.net.UserReceiveShiWanPaiHangBaoXiangRequest;
import com.ruite.ad.GetAdResourceResponse;
import com.smartdigimkt.b0.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000ü\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ&\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ.\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\nJ \u0010 \u001a\u00020\u00072\u0006\u0010\b\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nJ,\u0010\"\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020#0\u0010J0\u0010$\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010&\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ0\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ(\u0010+\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020/2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u0010J\u001e\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u0002032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010\u0010J\u001e\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u0002062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0010J\u001e\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020:2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010\u0010J\u001e\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020>2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010\u0010J\u0018\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020B2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020E2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020H2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010\u0010J$\u0010J\u001a\u00020\u00072\u0006\u0010G\u001a\u00020K2\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L\u0018\u00010\u0010J\u001e\u0010N\u001a\u00020\u00072\u0006\u0010G\u001a\u00020O2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u0010J\u0018\u0010Q\u001a\u00020\u00072\u0006\u0010G\u001a\u00020R2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010S\u001a\u00020\u00072\u0006\u0010G\u001a\u00020T2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010U\u001a\u00020\u00072\u0006\u0010G\u001a\u00020V2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010W\u001a\u00020\u00072\u0006\u0010G\u001a\u00020X2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010\u0010J\u001e\u0010Z\u001a\u00020\u00072\u0006\u0010G\u001a\u00020[2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\u0010J\u0018\u0010]\u001a\u00020\u00072\u0006\u0010G\u001a\u00020^2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010_\u001a\u00020\u00072\u0006\u0010G\u001a\u00020`2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010a\u001a\u00020\u00072\u0006\u0010G\u001a\u00020b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020c\u0018\u00010\u0010J\u001e\u0010d\u001a\u00020\u00072\u0006\u0010G\u001a\u00020e2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010\u0010J$\u0010g\u001a\u00020\u00072\u0006\u0010G\u001a\u00020h2\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0L\u0018\u00010\u0010J\u001e\u0010j\u001a\u00020\u00072\u0006\u0010G\u001a\u00020k2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020l\u0018\u00010\u0010J\u0018\u0010m\u001a\u00020\u00072\u0006\u0010G\u001a\u00020n2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010o\u001a\u00020\u00072\u0006\u0010G\u001a\u00020p2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010q\u001a\u00020\u00072\u0006\u0010G\u001a\u00020r2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020s\u0018\u00010\u0010J\u001e\u0010t\u001a\u00020\u00072\u0006\u0010G\u001a\u00020u2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020v\u0018\u00010\u0010J\u000e\u0010w\u001a\u00020\u00072\u0006\u0010G\u001a\u00020xJ\u000e\u0010y\u001a\u00020\u00072\u0006\u0010G\u001a\u00020zJ\u001e\u0010{\u001a\u00020\u00072\u0006\u0010G\u001a\u00020|2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020}\u0018\u00010\u0010J\u000e\u0010~\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u007fJ!\u0010\u0080\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030\u0081\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u00010\u0010J\u0010\u0010\u0083\u0001\u001a\u00020\u00072\u0007\u0010\u0084\u0001\u001a\u00020\u0005J\u001e\u0010\u0085\u0001\u001a\u00020\u00072\u0015\u0010\t\u001a\u0011\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010L\u0018\u00010\u0010J\u0018\u0010\u0087\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0088\u0001\u0018\u00010\u0010J\u0018\u0010\u0089\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0010J\u0018\u0010\u008b\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010\u0010J\u0018\u0010\u008d\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010\u0010J\u0018\u0010\u008f\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u0010J\u0018\u0010\u0091\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010\u0010J\u0018\u0010\u0093\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010\u0010J\"\u0010\u0095\u0001\u001a\u00020\u00072\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u0098\u0001\u0018\u00010\u0010J\u0018\u0010\u0099\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010\u0010J\u0018\u0010\u009b\u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030\u009c\u0001\u0018\u00010\u0010J\u0016\u0010Z\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010\u0010J \u0010\u009d\u0001\u001a\u00020\u00072\u0007\u0010\u009e\u0001\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010J \u0010\u009f\u0001\u001a\u00020\u00072\u0007\u0010\u009e\u0001\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010J\u0018\u0010 \u0001\u001a\u00020\u00072\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030¡\u0001\u0018\u00010\u0010J*\u0010¢\u0001\u001a\u00020\u00072\u0007\u0010£\u0001\u001a\u00020\u00052\u0007\u0010¤\u0001\u001a\u00020\u00052\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010\u0010J\u0019\u0010¦\u0001\u001a\u00020\u00072\b\u0010¦\u0001\u001a\u00030§\u00012\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010¨\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030©\u00012\u0006\u0010\t\u001a\u00020\nJ!\u0010ª\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030«\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030¬\u0001\u0018\u00010\u0010J!\u0010\u00ad\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030®\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030¯\u0001\u0018\u00010\u0010J!\u0010°\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030±\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030²\u0001\u0018\u00010\u0010J#\u0010³\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030´\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010µ\u0001\u0018\u00010\u0010J\"\u0010¶\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030·\u00012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0010J#\u0010¸\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030¹\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010º\u0001\u0018\u00010\u0010J#\u0010»\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030¼\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010½\u0001\u0018\u00010\u0010J\u0010\u0010¾\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030¿\u0001J \u0010À\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Á\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010J \u0010Â\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ã\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010J!\u0010Ä\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Å\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030Æ\u0001\u0018\u00010\u0010J \u0010Ç\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030È\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010J!\u0010É\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ê\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030Ë\u0001\u0018\u00010\u0010J \u0010Ì\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Í\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010J#\u0010Î\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ï\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ð\u0001\u0018\u00010\u0010J \u0010Ñ\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ò\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010J#\u0010Ó\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ô\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Õ\u0001\u0018\u00010\u0010J#\u0010Ö\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030×\u00012\u0011\u0010\t\u001a\r\u0012\u0007\u0012\u0005\u0018\u00010Ø\u0001\u0018\u00010\u0010J!\u0010Ù\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ú\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030Û\u0001\u0018\u00010\u0010J!\u0010Ü\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030Ý\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030Þ\u0001\u0018\u00010\u0010J\u0018\u0010ß\u0001\u001a\u00020\u00072\u0007\u0010à\u0001\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010á\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030â\u0001J!\u0010ã\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030ä\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030å\u0001\u0018\u00010\u0010J!\u0010æ\u0001\u001a\u00020\u00072\u0007\u0010G\u001a\u00030ç\u00012\u000f\u0010\t\u001a\u000b\u0012\u0005\u0012\u00030è\u0001\u0018\u00010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006é\u0001"}, d2 = {"Lcom/novelah/net/JavaToKotlinNet;", "", "<init>", "()V", JavaToKotlinNet.ServiceFail, "", "getNovelShareUrlReq", "", "novelId", "callback", "Lcom/novelah/net/J2KCallBack;", "saveNovelComment", "message", "novelScore", "getBuyPointData", "participate", "Lcom/novelah/net/J2KCallBackWithT;", "Lcom/novelah/net/response/BuyPointResponse;", "saveBookRewards", "integrals", "", "getMyInfo", "deleteBookComment", "messageId", "articleId", "deleteNovelParagraphComment", "chapterId", "paragraphId", "commentId", "addToCollect", "openSub", "openStatus", "commentSwitch", "", "getNovelParagraphCommentTopTabInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "sendParagraphComment", "content", "getDetectionErrorCorrection", "saveReadRecord", "novelChapterId", "recordType", "actionType", "addEffectiveReading", "pageNumber", "readCurrentChapter", "readCurrentChapterReq", "Lcom/novelah/net/request/ReadCurrentChapterReq;", "Lcom/novelah/net/response/ChapterBean;", "adVideoCallback", "adVideoCallbackReq", "Lcom/novelah/net/request/AdVideoCallbackReq;", "recommendedListBottom", "recommendedListBottomReq", "Lcom/novelah/net/request/RecommendedListBottomReq;", "Lcom/novelah/net/response/RecommendedListBottomResp;", "rewardConfiguration", "rewardConfigReq", "Lcom/novelah/net/request/RewardConfigurationReq;", "Lcom/novelah/net/response/PointsConfiguration;", "saveChapterQuestionAnswer", "saveChapterQuestionAnswerReq", "Lcom/novelah/net/request/SaveChapterQuestionAnswerReq;", "Lcom/novelah/net/response/AnswerResponse;", "saveChapterQuestionDouble", "saveChapterQuestionDoubleReq", "Lcom/novelah/net/request/SaveChapterQuestionDoubleReq;", "saveNovelTranslateScore", "saveNovelTranslateScoreReq", "Lcom/novelah/net/request/SaveNovelTranslateScoreReq;", "consumeCoupon", "req", "Lcom/novelah/page/pay/entity/ConsumeCouponRequest;", "Lcom/novelah/net/response/ConsumeCouponResponse;", "getAticleShareInfo", "Lcom/novelah/net/request/GetAticleShareInfoReq;", "", "Lcom/novelah/net/response/GetShareInfoResponse;", "getArticleShareUrl", "Lcom/novelah/net/request/GetArticleShareUrlRequest;", "Lcom/novelah/net/response/GetArticleShareUrlResponse;", "saveShareInfo", "Lcom/novelah/net/request/SaveShareInfoReq;", "fbCheck", "Lcom/novelah/net/request/FBCheckRequest;", "fbCheckFail", "Lcom/novelah/net/request/FbFailRequest;", "getNovelDetailInfo", "Lcom/novelah/net/request/GetNovelDetailInfoReq;", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getAppTaskState", "Lcom/novelah/net/request/GetAppTaskStateReq;", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "saveIncentiveVideoReward", "Lcom/novelah/net/request/SaveIncentiveVideoRewardRequest;", "saveChannelOriginalInfo", "Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;", "batchUnlockOption", "Lcom/novelah/page/read/entity/BatchUnlockOptionRequest;", "Lcom/novelah/page/read/entity/BatchUnlockOptionResponse;", "batchUnlockConfirm", "Lcom/novelah/page/read/entity/BatchUnlockConfirmRequest;", "Lcom/novelah/page/read/entity/BatchUnlockConfirmResponse;", "getWapPageMenu", "Lcom/novelah/net/request/GetWapPageMenu;", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "getAdResource", "Lcom/novelah/net/request/GetAdResourceReq;", "Lcom/ruite/ad/GetAdResourceResponse;", "saveDaBfFlowNum", "Lcom/novelah/net/request/SaveDaBfFlowNumRequest;", "exposureAd", "Lcom/novelah/net/request/AdEventRequest;", "messageDotRedReq", "Lcom/novelah/net/request/MessageDotRedReq;", "Lcom/novelah/net/response/MessageDotRedResp;", "facebookGoogleLogin", "Lcom/novelah/net/request/FBGoogleLoginReq;", "Lcom/example/mvvm/baseNet/UserInfo;", "uploadLoginException", "Lcom/novelah/net/request/SaveLoginExceptionReq;", "agreePrivacyUpdate", "Lcom/novelah/net/request/AgreePrivacyUpdateReq;", "openScreenShowTime", "Lcom/novelah/net/request/OpenScreenShowTimeRequest;", "Lcom/novelah/net/response/OpenScreenAdvResponse;", "showOpenScreenAdv", "Lcom/novelah/net/request/ShowOpenScreenAdvRequest;", "getLackCardNameList", "Lcom/novelah/net/request/GetLackCardNameListReq;", "Lcom/novelah/net/response/GetLackCardNameListResp;", "closePopupOperate", "popid", "getAppPopupList", "Lcom/novelah/net/response/AppPopupResponse;", "getSignInList", "Lcom/novelah/net/response/SignInListResponse;", "getTaskCenterBoxList", "Lcom/novelah/page/task/net/TaskCenterBoxListResponse;", "queryShiWanTopDetail", "Lcom/novelah/page/task/net/QueryShiWanTopDetailResponse;", "queryShiWanList", "Lcom/novelah/page/task/net/QueryShiWanListResponse;", "queryUserMyNewTaskWap", "Lcom/novelah/page/task/net/QueryUserMyNewTaskWapResponse;", "queryXianShiTaskWap", "Lcom/novelah/page/task/net/QueryXianShiTaskWapResponse;", "queryUserMyDailyTaskWap", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse;", "queryEarnPointTaskList", "queryEarnPointTaskListReq", "Lcom/novelah/net/request/QueryEarnPointTaskListReq;", "Lcom/novelah/net/response/QueryEarnPointTaskListResp;", "signIn", "Lcom/novelah/net/response/SignInSuccessfullyResponse;", "getIncentiveGold", "Lcom/novelah/page/task/net/GetIncentiveGoldResp;", "userReceiveShiWanPaiHangBaoXiang", "id", "saveReceiveReward", "confirmOptin", "Lcom/novelah/page/task/net/ConfirmOptinListResponse;", "chatAccess", "showPosition", "chatType", "Lcom/novelah/page/task/net/ChatAccessResponse;", "changeTaskCardUserReq", "Lcom/novelah/net/request/ChangeTaskCardUserReq;", "cardOverTurn", "Lcom/novelah/net/request/CardOverTurnRequest;", "getTaskCardContent", "Lcom/novelah/net/request/GetTaskCardContentReq;", "Lcom/novelah/net/response/GetTaskCardContentResp;", "synthesisCard", "Lcom/novelah/net/request/SynthesisCardRequest;", "Lcom/novelah/net/response/SynthesisCardResp;", "descriptionEvent", "Lcom/novelah/net/request/DescriptionEventReq;", "Lcom/novelah/net/response/DescriptionEventResp;", "saveReadRewardReq", "Lcom/novelah/page/read/entity/SaveReadRewardReq;", "Lcom/novelah/page/read/entity/SaveReadRewardResp;", "bookReviewSwitchRequest", "Lcom/novelah/page/read/entity/BookReviewSwitchRequest;", "queryReadRewardReq", "Lcom/novelah/page/read/entity/QueryReadRewardReq;", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "queryParagraphInformationRequest", "Lcom/novelah/page/read/entity/QueryParagraphInformationRequest;", "Lcom/novelah/page/read/entity/QueryParagraphInformationResponse;", "addEffectiveReadingRequest", "Lcom/novelah/page/read/entity/AddEffectiveReadingRequest;", "byCardClassInfoRequest", "Lcom/novelah/page/read/dialog/BuyCardClassInfoRequest;", "queryCardClassInfo", "Lcom/novelah/page/read/entity/QueryCardClassInfoReq;", "queryShiWanMultipleDetailRequest", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailRequest;", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailResponse;", "receiveShiWanMultipleBoxRequest", "Lcom/novelah/page/task/net/ReceiveShiWanMultipleBoxRequest;", "queryReadChallengeDetailReq", "Lcom/novelah/page/task/net/QueryReadChallengeDetailReq;", "Lcom/novelah/page/task/net/QueryReadChallengeDetailResp;", "userReceiveReadChallengeBoxReq", "Lcom/novelah/page/task/net/UserReceiveReadChallengeBoxReq;", "isJoinReadChallengeTask", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskReq;", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;", "joinReadChallenge", "Lcom/novelah/page/task/net/JoinReadChallengeReq;", "saveReadChallengeTaskTime", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeReq;", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeResp;", "issueCardRequest", "Lcom/novelah/net/request/IssueCardRequest;", "Lcom/novelah/page/read/entity/IssueCardItem;", "checkVesionAppso", "Lcom/novelah/net/request/CheckVesionAppsoRequest;", "Lcom/novelah/net/response/CheckVesionAppsoResp;", "luckyAdRewardAmount", "Lcom/novelah/net/request/LuckyAdRewardAmountReq;", "Lcom/novelah/net/response/LuckyAdRewardAmountResp;", "saveOfferTaskDoing", "taskId", "updateUserGooglePushToken", "Lcom/novelah/net/request/UpdateUserGooglePushTokenReq;", "subscribeCoupons", "Lcom/novelah/net/request/SubscribeCouponsReq;", "Lcom/novelah/net/response/SubscribeCouponsResp;", "dailyTaskBillionPointsRevive", "Lcom/novelah/net/request/DailyTaskBillionPointsReviveReq;", "Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JavaToKotlinNet {
    public static final JavaToKotlinNet INSTANCE = new JavaToKotlinNet();
    public static final String ServiceFail = "ServiceFail";

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$adVideoCallback$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$adVideoCallback$1", f = "JavaToKotlinNet.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdVideoCallbackReq $adVideoCallbackReq;
        final /* synthetic */ J2KCallBackWithT<ChapterBean> $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(J2KCallBackWithT<ChapterBean> j2KCallBackWithT, AdVideoCallbackReq adVideoCallbackReq, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$adVideoCallbackReq = adVideoCallbackReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$adVideoCallbackReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$adVideoCallback$1$bean$1 javaToKotlinNet$adVideoCallback$1$bean$1 = new JavaToKotlinNet$adVideoCallback$1$bean$1(this.$adVideoCallbackReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$adVideoCallback$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            J2KCallBackWithT<ChapterBean> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$addEffectiveReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$addEffectiveReading$1", f = "JavaToKotlinNet.kt", i = {}, l = {MediaError.DetailedErrorCode.SMOOTH_NO_MEDIA_DATA}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $novelId;
        final /* synthetic */ int $pageNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25461(J2KCallBack j2KCallBack, String str, String str2, int i, Continuation<? super C25461> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
            this.$chapterId = str2;
            this.$pageNumber = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25461(this.$callback, this.$novelId, this.$chapterId, this.$pageNumber, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$addEffectiveReading$1$bean$1 javaToKotlinNet$addEffectiveReading$1$bean$1 = new JavaToKotlinNet$addEffectiveReading$1$bean$1(this.$novelId, this.$chapterId, this.$pageNumber, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$addEffectiveReading$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$addEffectiveReadingRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$addEffectiveReadingRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1367}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AddEffectiveReadingRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25471(AddEffectiveReadingRequest addEffectiveReadingRequest, Continuation<? super C25471> continuation) {
            super(2, continuation);
            this.$req = addEffectiveReadingRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25471(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$addEffectiveReadingRequest$1$bean$1 javaToKotlinNet$addEffectiveReadingRequest$1$bean$1 = new JavaToKotlinNet$addEffectiveReadingRequest$1$bean$1(this.$req, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, javaToKotlinNet$addEffectiveReadingRequest$1$bean$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$addToCollect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$addToCollect$1", f = "JavaToKotlinNet.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25481(J2KCallBack j2KCallBack, String str, Continuation<? super C25481> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25481(this.$callback, this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$addToCollect$1$bean$1 javaToKotlinNet$addToCollect$1$bean$1 = new JavaToKotlinNet$addToCollect$1$bean$1(this.$novelId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$addToCollect$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$agreePrivacyUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$agreePrivacyUpdate$1", f = "JavaToKotlinNet.kt", i = {}, l = {844}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgreePrivacyUpdateReq $req;
        int label;

        /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$agreePrivacyUpdate$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$agreePrivacyUpdate$1$1", f = "JavaToKotlinNet.kt", i = {}, l = {846}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AgreePrivacyUpdateReq $req;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06251(AgreePrivacyUpdateReq agreePrivacyUpdateReq, Continuation<? super C06251> continuation) {
                super(2, continuation);
                this.$req = agreePrivacyUpdateReq;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06251(this.$req, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = ApiEngine.INSTANCE.getApiService();
                        AgreePrivacyUpdateReq agreePrivacyUpdateReq = this.$req;
                        this.label = 1;
                        obj = apiService.agreePrivacyUpdate(agreePrivacyUpdateReq, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    ((BaseResponse) obj).getResponseData();
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25491(AgreePrivacyUpdateReq agreePrivacyUpdateReq, Continuation<? super C25491> continuation) {
            super(2, continuation);
            this.$req = agreePrivacyUpdateReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25491(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06251 c06251 = new C06251(this.$req, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06251, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$batchUnlockConfirm$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$batchUnlockConfirm$1", f = "JavaToKotlinNet.kt", i = {}, l = {692}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<BatchUnlockConfirmResponse> $callback;
        final /* synthetic */ BatchUnlockConfirmRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25501(J2KCallBackWithT<BatchUnlockConfirmResponse> j2KCallBackWithT, BatchUnlockConfirmRequest batchUnlockConfirmRequest, Continuation<? super C25501> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = batchUnlockConfirmRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25501(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$batchUnlockConfirm$1$bean$1 javaToKotlinNet$batchUnlockConfirm$1$bean$1 = new JavaToKotlinNet$batchUnlockConfirm$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$batchUnlockConfirm$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BatchUnlockConfirmResponse batchUnlockConfirmResponse = (BatchUnlockConfirmResponse) obj;
            J2KCallBackWithT<BatchUnlockConfirmResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(batchUnlockConfirmResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$batchUnlockOption$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$batchUnlockOption$1", f = "JavaToKotlinNet.kt", i = {}, l = {673}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<BatchUnlockOptionResponse> $callback;
        final /* synthetic */ BatchUnlockOptionRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25511(J2KCallBackWithT<BatchUnlockOptionResponse> j2KCallBackWithT, BatchUnlockOptionRequest batchUnlockOptionRequest, Continuation<? super C25511> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = batchUnlockOptionRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25511(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$batchUnlockOption$1$bean$1 javaToKotlinNet$batchUnlockOption$1$bean$1 = new JavaToKotlinNet$batchUnlockOption$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$batchUnlockOption$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BatchUnlockOptionResponse batchUnlockOptionResponse = (BatchUnlockOptionResponse) obj;
            J2KCallBackWithT<BatchUnlockOptionResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(batchUnlockOptionResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$bookReviewSwitchRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$bookReviewSwitchRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1317}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<Object> $callback;
        final /* synthetic */ BookReviewSwitchRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25521(J2KCallBackWithT<Object> j2KCallBackWithT, BookReviewSwitchRequest bookReviewSwitchRequest, Continuation<? super C25521> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = bookReviewSwitchRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25521(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$bookReviewSwitchRequest$1$bean$1 javaToKotlinNet$bookReviewSwitchRequest$1$bean$1 = new JavaToKotlinNet$bookReviewSwitchRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$bookReviewSwitchRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBackWithT<Object> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$byCardClassInfoRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$byCardClassInfoRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1383}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<String> $callback;
        final /* synthetic */ BuyCardClassInfoRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25531(J2KCallBackWithT<String> j2KCallBackWithT, BuyCardClassInfoRequest buyCardClassInfoRequest, Continuation<? super C25531> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = buyCardClassInfoRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25531(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$byCardClassInfoRequest$1$bean$1 javaToKotlinNet$byCardClassInfoRequest$1$bean$1 = new JavaToKotlinNet$byCardClassInfoRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$byCardClassInfoRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            J2KCallBackWithT<String> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$cardOverTurn$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$cardOverTurn$1", f = "JavaToKotlinNet.kt", i = {}, l = {1228}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ CardOverTurnRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25541(J2KCallBack j2KCallBack, CardOverTurnRequest cardOverTurnRequest, Continuation<? super C25541> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = cardOverTurnRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25541(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$cardOverTurn$1$bean$1 javaToKotlinNet$cardOverTurn$1$bean$1 = new JavaToKotlinNet$cardOverTurn$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$cardOverTurn$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$changeTaskCardUserReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$changeTaskCardUserReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {1207}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ ChangeTaskCardUserReq $changeTaskCardUserReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25551(J2KCallBack j2KCallBack, ChangeTaskCardUserReq changeTaskCardUserReq, Continuation<? super C25551> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$changeTaskCardUserReq = changeTaskCardUserReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25551(this.$callback, this.$changeTaskCardUserReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$changeTaskCardUserReq$1$bean$1 javaToKotlinNet$changeTaskCardUserReq$1$bean$1 = new JavaToKotlinNet$changeTaskCardUserReq$1$bean$1(this.$changeTaskCardUserReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$changeTaskCardUserReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$chatAccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$chatAccess$1", f = "JavaToKotlinNet.kt", i = {}, l = {1189}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<ChatAccessResponse> $callback;
        final /* synthetic */ ChatAccessRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25561(J2KCallBackWithT<ChatAccessResponse> j2KCallBackWithT, ChatAccessRequest chatAccessRequest, Continuation<? super C25561> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = chatAccessRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25561(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$chatAccess$1$bean$1 javaToKotlinNet$chatAccess$1$bean$1 = new JavaToKotlinNet$chatAccess$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$chatAccess$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChatAccessResponse chatAccessResponse = (ChatAccessResponse) obj;
            J2KCallBackWithT<ChatAccessResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(chatAccessResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$checkVesionAppso$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$checkVesionAppso$1", f = "JavaToKotlinNet.kt", i = {}, l = {1556}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<CheckVesionAppsoResp> $callback;
        final /* synthetic */ CheckVesionAppsoRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25571(J2KCallBackWithT<CheckVesionAppsoResp> j2KCallBackWithT, CheckVesionAppsoRequest checkVesionAppsoRequest, Continuation<? super C25571> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = checkVesionAppsoRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25571(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$checkVesionAppso$1$bean$1 javaToKotlinNet$checkVesionAppso$1$bean$1 = new JavaToKotlinNet$checkVesionAppso$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$checkVesionAppso$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CheckVesionAppsoResp checkVesionAppsoResp = (CheckVesionAppsoResp) obj;
            J2KCallBackWithT<CheckVesionAppsoResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(checkVesionAppsoResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$closePopupOperate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$closePopupOperate$1", f = "JavaToKotlinNet.kt", i = {}, l = {909}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ClosePopupOperateRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25581(ClosePopupOperateRequest closePopupOperateRequest, Continuation<? super C25581> continuation) {
            super(2, continuation);
            this.$req = closePopupOperateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25581(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$closePopupOperate$1$bean$1 javaToKotlinNet$closePopupOperate$1$bean$1 = new JavaToKotlinNet$closePopupOperate$1$bean$1(this.$req, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, javaToKotlinNet$closePopupOperate$1$bean$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$commentSwitch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$commentSwitch$1", f = "JavaToKotlinNet.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ long $novelId;
        final /* synthetic */ int $openStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25591(J2KCallBack j2KCallBack, long j, int i, Continuation<? super C25591> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = j;
            this.$openStatus = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25591(this.$callback, this.$novelId, this.$openStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$commentSwitch$1$bean$1 javaToKotlinNet$commentSwitch$1$bean$1 = new JavaToKotlinNet$commentSwitch$1$bean$1(this.$novelId, this.$openStatus, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$commentSwitch$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$confirmOptin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$confirmOptin$1", f = "JavaToKotlinNet.kt", i = {}, l = {1171}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<ConfirmOptinListResponse> $callback;
        final /* synthetic */ ConfirmOptinRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25601(J2KCallBackWithT<ConfirmOptinListResponse> j2KCallBackWithT, ConfirmOptinRequest confirmOptinRequest, Continuation<? super C25601> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = confirmOptinRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25601(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$confirmOptin$1$bean$1 javaToKotlinNet$confirmOptin$1$bean$1 = new JavaToKotlinNet$confirmOptin$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$confirmOptin$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ConfirmOptinListResponse confirmOptinListResponse = (ConfirmOptinListResponse) obj;
            J2KCallBackWithT<ConfirmOptinListResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(confirmOptinListResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$consumeCoupon$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$consumeCoupon$1", f = "JavaToKotlinNet.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<ConsumeCouponResponse> $callback;
        final /* synthetic */ ConsumeCouponRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25611(J2KCallBackWithT<ConsumeCouponResponse> j2KCallBackWithT, ConsumeCouponRequest consumeCouponRequest, Continuation<? super C25611> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = consumeCouponRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25611(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$consumeCoupon$1$bean$1 javaToKotlinNet$consumeCoupon$1$bean$1 = new JavaToKotlinNet$consumeCoupon$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$consumeCoupon$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ConsumeCouponResponse consumeCouponResponse = (ConsumeCouponResponse) obj;
            J2KCallBackWithT<ConsumeCouponResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(consumeCouponResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$dailyTaskBillionPointsRevive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$dailyTaskBillionPointsRevive$1", f = "JavaToKotlinNet.kt", i = {}, l = {1651}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<DailyTaskBillionPointsReviveResp> $callback;
        final /* synthetic */ DailyTaskBillionPointsReviveReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25621(J2KCallBackWithT<DailyTaskBillionPointsReviveResp> j2KCallBackWithT, DailyTaskBillionPointsReviveReq dailyTaskBillionPointsReviveReq, Continuation<? super C25621> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = dailyTaskBillionPointsReviveReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25621(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$dailyTaskBillionPointsRevive$1$bean$1 javaToKotlinNet$dailyTaskBillionPointsRevive$1$bean$1 = new JavaToKotlinNet$dailyTaskBillionPointsRevive$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$dailyTaskBillionPointsRevive$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            DailyTaskBillionPointsReviveResp dailyTaskBillionPointsReviveResp = (DailyTaskBillionPointsReviveResp) obj;
            J2KCallBackWithT<DailyTaskBillionPointsReviveResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(dailyTaskBillionPointsReviveResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$deleteBookComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$deleteBookComment$1", f = "JavaToKotlinNet.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $articleId;
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25631(J2KCallBack j2KCallBack, String str, String str2, Continuation<? super C25631> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$messageId = str;
            this.$articleId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25631(this.$callback, this.$messageId, this.$articleId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$deleteBookComment$1$bean$1 javaToKotlinNet$deleteBookComment$1$bean$1 = new JavaToKotlinNet$deleteBookComment$1$bean$1(this.$messageId, this.$articleId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$deleteBookComment$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((Boolean) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$deleteNovelParagraphComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$deleteNovelParagraphComment$1", f = "JavaToKotlinNet.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $commentId;
        final /* synthetic */ String $novelId;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25641(J2KCallBack j2KCallBack, String str, String str2, String str3, String str4, Continuation<? super C25641> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
            this.$chapterId = str2;
            this.$paragraphId = str3;
            this.$commentId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25641(this.$callback, this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$deleteNovelParagraphComment$1$bean$1 javaToKotlinNet$deleteNovelParagraphComment$1$bean$1 = new JavaToKotlinNet$deleteNovelParagraphComment$1$bean$1(this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$deleteNovelParagraphComment$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((Boolean) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$descriptionEvent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$descriptionEvent$1", f = "JavaToKotlinNet.kt", i = {}, l = {1283}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<DescriptionEventResp> $callback;
        final /* synthetic */ DescriptionEventReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25651(J2KCallBackWithT<DescriptionEventResp> j2KCallBackWithT, DescriptionEventReq descriptionEventReq, Continuation<? super C25651> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = descriptionEventReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25651(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$descriptionEvent$1$bean$1 javaToKotlinNet$descriptionEvent$1$bean$1 = new JavaToKotlinNet$descriptionEvent$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$descriptionEvent$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            DescriptionEventResp descriptionEventResp = (DescriptionEventResp) obj;
            J2KCallBackWithT<DescriptionEventResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(descriptionEventResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$exposureAd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$exposureAd$1", f = "JavaToKotlinNet.kt", i = {}, l = {771}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ AdEventRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25661(J2KCallBack j2KCallBack, AdEventRequest adEventRequest, Continuation<? super C25661> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = adEventRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25661(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$exposureAd$1$bean$1 javaToKotlinNet$exposureAd$1$bean$1 = new JavaToKotlinNet$exposureAd$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$exposureAd$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$facebookGoogleLogin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$facebookGoogleLogin$1", f = "JavaToKotlinNet.kt", i = {}, l = {810}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<UserInfo> $callback;
        final /* synthetic */ FBGoogleLoginReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25671(J2KCallBackWithT<UserInfo> j2KCallBackWithT, FBGoogleLoginReq fBGoogleLoginReq, Continuation<? super C25671> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = fBGoogleLoginReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25671(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$facebookGoogleLogin$1$bean$1 javaToKotlinNet$facebookGoogleLogin$1$bean$1 = new JavaToKotlinNet$facebookGoogleLogin$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$facebookGoogleLogin$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            UserInfo userInfo = (UserInfo) obj;
            J2KCallBackWithT<UserInfo> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(userInfo);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$fbCheck$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$fbCheck$1", f = "JavaToKotlinNet.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ FBCheckRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25681(J2KCallBack j2KCallBack, FBCheckRequest fBCheckRequest, Continuation<? super C25681> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = fBCheckRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25681(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$fbCheck$1$bean$1 javaToKotlinNet$fbCheck$1$bean$1 = new JavaToKotlinNet$fbCheck$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$fbCheck$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$fbCheckFail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$fbCheckFail$1", f = "JavaToKotlinNet.kt", i = {}, l = {578}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ FbFailRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25691(J2KCallBack j2KCallBack, FbFailRequest fbFailRequest, Continuation<? super C25691> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = fbFailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25691(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$fbCheckFail$1$bean$1 javaToKotlinNet$fbCheckFail$1$bean$1 = new JavaToKotlinNet$fbCheckFail$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$fbCheckFail$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getAdResource$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAdResource$1", f = "JavaToKotlinNet.kt", i = {}, l = {731}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetAdResourceResponse> $callback;
        final /* synthetic */ GetAdResourceReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25701(J2KCallBackWithT<GetAdResourceResponse> j2KCallBackWithT, GetAdResourceReq getAdResourceReq, Continuation<? super C25701> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getAdResourceReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25701(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getAdResource$1$bean$1 javaToKotlinNet$getAdResource$1$bean$1 = new JavaToKotlinNet$getAdResource$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getAdResource$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetAdResourceResponse getAdResourceResponse = (GetAdResourceResponse) obj;
            J2KCallBackWithT<GetAdResourceResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getAdResourceResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getAppPopupList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAppPopupList$1", f = "JavaToKotlinNet.kt", i = {}, l = {926}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<List<AppPopupResponse>> $callback;
        final /* synthetic */ GetAppPopupListRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25711(J2KCallBackWithT<List<AppPopupResponse>> j2KCallBackWithT, GetAppPopupListRequest getAppPopupListRequest, Continuation<? super C25711> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getAppPopupListRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25711(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getAppPopupList$1$bean$1 javaToKotlinNet$getAppPopupList$1$bean$1 = new JavaToKotlinNet$getAppPopupList$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getAppPopupList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<AppPopupResponse> list = (List) obj;
            J2KCallBackWithT<List<AppPopupResponse>> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(list);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getAppTaskState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAppTaskState$1", f = "JavaToKotlinNet.kt", i = {}, l = {616}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetAppTaskStateResponse> $callback;
        final /* synthetic */ GetAppTaskStateReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25721(J2KCallBackWithT<GetAppTaskStateResponse> j2KCallBackWithT, GetAppTaskStateReq getAppTaskStateReq, Continuation<? super C25721> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getAppTaskStateReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25721(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getAppTaskState$1$bean$1 javaToKotlinNet$getAppTaskState$1$bean$1 = new JavaToKotlinNet$getAppTaskState$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getAppTaskState$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetAppTaskStateResponse getAppTaskStateResponse = (GetAppTaskStateResponse) obj;
            J2KCallBackWithT<GetAppTaskStateResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getAppTaskStateResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getAppTaskState$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAppTaskState$2", f = "JavaToKotlinNet.kt", i = {}, l = {1118}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetAppTaskStateResponse> $callback;
        final /* synthetic */ GetAppTaskStateRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(J2KCallBackWithT<GetAppTaskStateResponse> j2KCallBackWithT, GetAppTaskStateRequest getAppTaskStateRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getAppTaskStateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getAppTaskState$2$bean$1 javaToKotlinNet$getAppTaskState$2$bean$1 = new JavaToKotlinNet$getAppTaskState$2$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getAppTaskState$2$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetAppTaskStateResponse getAppTaskStateResponse = (GetAppTaskStateResponse) obj;
            J2KCallBackWithT<GetAppTaskStateResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getAppTaskStateResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getArticleShareUrl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getArticleShareUrl$1", f = "JavaToKotlinNet.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetArticleShareUrlResponse> $callback;
        final /* synthetic */ GetArticleShareUrlRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25731(J2KCallBackWithT<GetArticleShareUrlResponse> j2KCallBackWithT, GetArticleShareUrlRequest getArticleShareUrlRequest, Continuation<? super C25731> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getArticleShareUrlRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25731(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getArticleShareUrl$1$bean$1 javaToKotlinNet$getArticleShareUrl$1$bean$1 = new JavaToKotlinNet$getArticleShareUrl$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getArticleShareUrl$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetArticleShareUrlResponse getArticleShareUrlResponse = (GetArticleShareUrlResponse) obj;
            J2KCallBackWithT<GetArticleShareUrlResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getArticleShareUrlResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getAticleShareInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAticleShareInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {502}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<List<GetShareInfoResponse>> $callback;
        final /* synthetic */ GetAticleShareInfoReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25741(J2KCallBackWithT<List<GetShareInfoResponse>> j2KCallBackWithT, GetAticleShareInfoReq getAticleShareInfoReq, Continuation<? super C25741> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getAticleShareInfoReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25741(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getAticleShareInfo$1$bean$1 javaToKotlinNet$getAticleShareInfo$1$bean$1 = new JavaToKotlinNet$getAticleShareInfo$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getAticleShareInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<GetShareInfoResponse> list = (List) obj;
            J2KCallBackWithT<List<GetShareInfoResponse>> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(list);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getBuyPointData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getBuyPointData$1", f = "JavaToKotlinNet.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<BuyPointResponse> $callback;
        final /* synthetic */ String $participate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25751(J2KCallBackWithT<BuyPointResponse> j2KCallBackWithT, String str, Continuation<? super C25751> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$participate = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25751(this.$callback, this.$participate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getBuyPointData$1$bean$1 javaToKotlinNet$getBuyPointData$1$bean$1 = new JavaToKotlinNet$getBuyPointData$1$bean$1(this.$participate, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getBuyPointData$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((BuyPointResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getDetectionErrorCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getDetectionErrorCorrection$1", f = "JavaToKotlinNet.kt", i = {}, l = {a.a1}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25761(J2KCallBack j2KCallBack, Continuation<? super C25761> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25761(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getDetectionErrorCorrection$1$bean$1 javaToKotlinNet$getDetectionErrorCorrection$1$bean$1 = new JavaToKotlinNet$getDetectionErrorCorrection$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getDetectionErrorCorrection$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getIncentiveGold$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getIncentiveGold$1", f = "JavaToKotlinNet.kt", i = {}, l = {1103}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetIncentiveGoldResp> $callback;
        final /* synthetic */ GetIncentiveGoldReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25771(J2KCallBackWithT<GetIncentiveGoldResp> j2KCallBackWithT, GetIncentiveGoldReq getIncentiveGoldReq, Continuation<? super C25771> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getIncentiveGoldReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25771(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getIncentiveGold$1$bean$1 javaToKotlinNet$getIncentiveGold$1$bean$1 = new JavaToKotlinNet$getIncentiveGold$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getIncentiveGold$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetIncentiveGoldResp getIncentiveGoldResp = (GetIncentiveGoldResp) obj;
            J2KCallBackWithT<GetIncentiveGoldResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getIncentiveGoldResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getLackCardNameList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getLackCardNameList$1", f = "JavaToKotlinNet.kt", i = {}, l = {891}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetLackCardNameListResp> $callback;
        final /* synthetic */ GetLackCardNameListReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25781(J2KCallBackWithT<GetLackCardNameListResp> j2KCallBackWithT, GetLackCardNameListReq getLackCardNameListReq, Continuation<? super C25781> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getLackCardNameListReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25781(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getLackCardNameList$1$bean$1 javaToKotlinNet$getLackCardNameList$1$bean$1 = new JavaToKotlinNet$getLackCardNameList$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getLackCardNameList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetLackCardNameListResp getLackCardNameListResp = (GetLackCardNameListResp) obj;
            J2KCallBackWithT<GetLackCardNameListResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getLackCardNameListResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getMyInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getMyInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25791(J2KCallBack j2KCallBack, Continuation<? super C25791> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25791(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getMyInfo$1$bean$1 javaToKotlinNet$getMyInfo$1$bean$1 = new JavaToKotlinNet$getMyInfo$1$bean$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getMyInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((UserInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getNovelDetailInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getNovelDetailInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {597}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetNovelDetailInfoResp> $callback;
        final /* synthetic */ GetNovelDetailInfoReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25801(J2KCallBackWithT<GetNovelDetailInfoResp> j2KCallBackWithT, GetNovelDetailInfoReq getNovelDetailInfoReq, Continuation<? super C25801> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getNovelDetailInfoReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25801(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getNovelDetailInfo$1$bean$1 javaToKotlinNet$getNovelDetailInfo$1$bean$1 = new JavaToKotlinNet$getNovelDetailInfo$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getNovelDetailInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetNovelDetailInfoResp getNovelDetailInfoResp = (GetNovelDetailInfoResp) obj;
            J2KCallBackWithT<GetNovelDetailInfoResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getNovelDetailInfoResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetNovelParagraphCommentTopTabInfoResp> $callback;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $novelId;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25811(J2KCallBackWithT<GetNovelParagraphCommentTopTabInfoResp> j2KCallBackWithT, String str, String str2, String str3, Continuation<? super C25811> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$novelId = str;
            this.$chapterId = str2;
            this.$paragraphId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25811(this.$callback, this.$novelId, this.$chapterId, this.$paragraphId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1 javaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1 = new JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1(this.$novelId, this.$chapterId, this.$paragraphId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((GetNovelParagraphCommentTopTabInfoResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getNovelShareUrlReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getNovelShareUrlReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25821(J2KCallBack j2KCallBack, String str, Continuation<? super C25821> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25821(this.$callback, this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getNovelShareUrlReq$1$bean$1 javaToKotlinNet$getNovelShareUrlReq$1$bean$1 = new JavaToKotlinNet$getNovelShareUrlReq$1$bean$1(this.$novelId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getNovelShareUrlReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((GetNovelShareUrlResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getSignInList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getSignInList$1", f = "JavaToKotlinNet.kt", i = {}, l = {944}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SignInListResponse> $callback;
        final /* synthetic */ SignInListRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25831(J2KCallBackWithT<SignInListResponse> j2KCallBackWithT, SignInListRequest signInListRequest, Continuation<? super C25831> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = signInListRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25831(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getSignInList$1$bean$1 javaToKotlinNet$getSignInList$1$bean$1 = new JavaToKotlinNet$getSignInList$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getSignInList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SignInListResponse signInListResponse = (SignInListResponse) obj;
            J2KCallBackWithT<SignInListResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(signInListResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getTaskCardContent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getTaskCardContent$1", f = "JavaToKotlinNet.kt", i = {}, l = {1249}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<GetTaskCardContentResp> $callback;
        final /* synthetic */ GetTaskCardContentReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25841(J2KCallBackWithT<GetTaskCardContentResp> j2KCallBackWithT, GetTaskCardContentReq getTaskCardContentReq, Continuation<? super C25841> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getTaskCardContentReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25841(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getTaskCardContent$1$bean$1 javaToKotlinNet$getTaskCardContent$1$bean$1 = new JavaToKotlinNet$getTaskCardContent$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getTaskCardContent$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetTaskCardContentResp getTaskCardContentResp = (GetTaskCardContentResp) obj;
            J2KCallBackWithT<GetTaskCardContentResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(getTaskCardContentResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getTaskCenterBoxList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getTaskCenterBoxList$1", f = "JavaToKotlinNet.kt", i = {}, l = {962}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<TaskCenterBoxListResponse> $callback;
        final /* synthetic */ TaskCenterBoxListRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25851(J2KCallBackWithT<TaskCenterBoxListResponse> j2KCallBackWithT, TaskCenterBoxListRequest taskCenterBoxListRequest, Continuation<? super C25851> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = taskCenterBoxListRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25851(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getTaskCenterBoxList$1$bean$1 javaToKotlinNet$getTaskCenterBoxList$1$bean$1 = new JavaToKotlinNet$getTaskCenterBoxList$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getTaskCenterBoxList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            TaskCenterBoxListResponse taskCenterBoxListResponse = (TaskCenterBoxListResponse) obj;
            J2KCallBackWithT<TaskCenterBoxListResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(taskCenterBoxListResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$getWapPageMenu$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getWapPageMenu$1", f = "JavaToKotlinNet.kt", i = {}, l = {712}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<List<GetMyPageMenuItemBean>> $callback;
        final /* synthetic */ GetWapPageMenu $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25861(J2KCallBackWithT<List<GetMyPageMenuItemBean>> j2KCallBackWithT, GetWapPageMenu getWapPageMenu, Continuation<? super C25861> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = getWapPageMenu;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25861(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$getWapPageMenu$1$bean$1 javaToKotlinNet$getWapPageMenu$1$bean$1 = new JavaToKotlinNet$getWapPageMenu$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$getWapPageMenu$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<GetMyPageMenuItemBean> list = (List) obj;
            J2KCallBackWithT<List<GetMyPageMenuItemBean>> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(list);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$isJoinReadChallengeTask$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$isJoinReadChallengeTask$1", f = "JavaToKotlinNet.kt", i = {}, l = {1487}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<IsJoinReadChallengeTaskResp> $callback;
        final /* synthetic */ IsJoinReadChallengeTaskReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25871(J2KCallBackWithT<IsJoinReadChallengeTaskResp> j2KCallBackWithT, IsJoinReadChallengeTaskReq isJoinReadChallengeTaskReq, Continuation<? super C25871> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = isJoinReadChallengeTaskReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25871(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$isJoinReadChallengeTask$1$bean$1 javaToKotlinNet$isJoinReadChallengeTask$1$bean$1 = new JavaToKotlinNet$isJoinReadChallengeTask$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$isJoinReadChallengeTask$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IsJoinReadChallengeTaskResp isJoinReadChallengeTaskResp = (IsJoinReadChallengeTaskResp) obj;
            J2KCallBackWithT<IsJoinReadChallengeTaskResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(isJoinReadChallengeTaskResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$issueCardRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$issueCardRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1539}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<IssueCardItem> $callback;
        final /* synthetic */ IssueCardRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25881(J2KCallBackWithT<IssueCardItem> j2KCallBackWithT, IssueCardRequest issueCardRequest, Continuation<? super C25881> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = issueCardRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25881(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$issueCardRequest$1$bean$1 javaToKotlinNet$issueCardRequest$1$bean$1 = new JavaToKotlinNet$issueCardRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$issueCardRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IssueCardItem issueCardItem = (IssueCardItem) obj;
            J2KCallBackWithT<IssueCardItem> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(issueCardItem);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$joinReadChallenge$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$joinReadChallenge$1", f = "JavaToKotlinNet.kt", i = {}, l = {1504}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<String> $callback;
        final /* synthetic */ JoinReadChallengeReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25891(J2KCallBackWithT<String> j2KCallBackWithT, JoinReadChallengeReq joinReadChallengeReq, Continuation<? super C25891> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = joinReadChallengeReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25891(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$joinReadChallenge$1$bean$1 javaToKotlinNet$joinReadChallenge$1$bean$1 = new JavaToKotlinNet$joinReadChallenge$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$joinReadChallenge$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            J2KCallBackWithT<String> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$luckyAdRewardAmount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$luckyAdRewardAmount$1", f = "JavaToKotlinNet.kt", i = {}, l = {1577}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<LuckyAdRewardAmountResp> $callback;
        final /* synthetic */ LuckyAdRewardAmountReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25901(J2KCallBackWithT<LuckyAdRewardAmountResp> j2KCallBackWithT, LuckyAdRewardAmountReq luckyAdRewardAmountReq, Continuation<? super C25901> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = luckyAdRewardAmountReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25901(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$luckyAdRewardAmount$1$bean$1 javaToKotlinNet$luckyAdRewardAmount$1$bean$1 = new JavaToKotlinNet$luckyAdRewardAmount$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$luckyAdRewardAmount$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LuckyAdRewardAmountResp luckyAdRewardAmountResp = (LuckyAdRewardAmountResp) obj;
            J2KCallBackWithT<LuckyAdRewardAmountResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(luckyAdRewardAmountResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$messageDotRedReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$messageDotRedReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {791}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<MessageDotRedResp> $callback;
        final /* synthetic */ MessageDotRedReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25911(J2KCallBackWithT<MessageDotRedResp> j2KCallBackWithT, MessageDotRedReq messageDotRedReq, Continuation<? super C25911> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = messageDotRedReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25911(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$messageDotRedReq$1$bean$1 javaToKotlinNet$messageDotRedReq$1$bean$1 = new JavaToKotlinNet$messageDotRedReq$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$messageDotRedReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MessageDotRedResp messageDotRedResp = (MessageDotRedResp) obj;
            J2KCallBackWithT<MessageDotRedResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(messageDotRedResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$openScreenShowTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$openScreenShowTime$1", f = "JavaToKotlinNet.kt", i = {}, l = {860}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<OpenScreenAdvResponse> $callback;
        final /* synthetic */ OpenScreenShowTimeRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25921(J2KCallBackWithT<OpenScreenAdvResponse> j2KCallBackWithT, OpenScreenShowTimeRequest openScreenShowTimeRequest, Continuation<? super C25921> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = openScreenShowTimeRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25921(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$openScreenShowTime$1$bean$1 javaToKotlinNet$openScreenShowTime$1$bean$1 = new JavaToKotlinNet$openScreenShowTime$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$openScreenShowTime$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            OpenScreenAdvResponse openScreenAdvResponse = (OpenScreenAdvResponse) obj;
            J2KCallBackWithT<OpenScreenAdvResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(openScreenAdvResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$openSub$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$openSub$1", f = "JavaToKotlinNet.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $novelId;
        final /* synthetic */ int $openStatus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25931(J2KCallBack j2KCallBack, String str, int i, Continuation<? super C25931> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
            this.$openStatus = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25931(this.$callback, this.$novelId, this.$openStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$openSub$1$bean$1 javaToKotlinNet$openSub$1$bean$1 = new JavaToKotlinNet$openSub$1$bean$1(this.$novelId, this.$openStatus, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$openSub$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryCardClassInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryCardClassInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {1401}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<BuyPointResponse> $callback;
        final /* synthetic */ QueryCardClassInfoReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25941(J2KCallBackWithT<BuyPointResponse> j2KCallBackWithT, QueryCardClassInfoReq queryCardClassInfoReq, Continuation<? super C25941> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryCardClassInfoReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25941(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryCardClassInfo$1$bean$1 javaToKotlinNet$queryCardClassInfo$1$bean$1 = new JavaToKotlinNet$queryCardClassInfo$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryCardClassInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BuyPointResponse buyPointResponse = (BuyPointResponse) obj;
            J2KCallBackWithT<BuyPointResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(buyPointResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryEarnPointTaskList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryEarnPointTaskList$1", f = "JavaToKotlinNet.kt", i = {}, l = {1070}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryEarnPointTaskListResp> $callback;
        final /* synthetic */ QueryEarnPointTaskListReq $queryEarnPointTaskListReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25951(J2KCallBackWithT<QueryEarnPointTaskListResp> j2KCallBackWithT, QueryEarnPointTaskListReq queryEarnPointTaskListReq, Continuation<? super C25951> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$queryEarnPointTaskListReq = queryEarnPointTaskListReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25951(this.$callback, this.$queryEarnPointTaskListReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryEarnPointTaskList$1$bean$1 javaToKotlinNet$queryEarnPointTaskList$1$bean$1 = new JavaToKotlinNet$queryEarnPointTaskList$1$bean$1(this.$queryEarnPointTaskListReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryEarnPointTaskList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryEarnPointTaskListResp queryEarnPointTaskListResp = (QueryEarnPointTaskListResp) obj;
            J2KCallBackWithT<QueryEarnPointTaskListResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryEarnPointTaskListResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryParagraphInformationRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryParagraphInformationRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1351}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryParagraphInformationResponse> $callback;
        final /* synthetic */ QueryParagraphInformationRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25961(J2KCallBackWithT<QueryParagraphInformationResponse> j2KCallBackWithT, QueryParagraphInformationRequest queryParagraphInformationRequest, Continuation<? super C25961> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryParagraphInformationRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25961(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryParagraphInformationRequest$1$bean$1 javaToKotlinNet$queryParagraphInformationRequest$1$bean$1 = new JavaToKotlinNet$queryParagraphInformationRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryParagraphInformationRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryParagraphInformationResponse queryParagraphInformationResponse = (QueryParagraphInformationResponse) obj;
            J2KCallBackWithT<QueryParagraphInformationResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryParagraphInformationResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryReadChallengeDetailReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryReadChallengeDetailReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {1452}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryReadChallengeDetailResp> $callback;
        final /* synthetic */ QueryReadChallengeDetailReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25971(J2KCallBackWithT<QueryReadChallengeDetailResp> j2KCallBackWithT, QueryReadChallengeDetailReq queryReadChallengeDetailReq, Continuation<? super C25971> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryReadChallengeDetailReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25971(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryReadChallengeDetailReq$1$bean$1 javaToKotlinNet$queryReadChallengeDetailReq$1$bean$1 = new JavaToKotlinNet$queryReadChallengeDetailReq$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryReadChallengeDetailReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryReadChallengeDetailResp queryReadChallengeDetailResp = (QueryReadChallengeDetailResp) obj;
            J2KCallBackWithT<QueryReadChallengeDetailResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryReadChallengeDetailResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryReadRewardReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryReadRewardReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {1334}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryReadRewardResp> $callback;
        final /* synthetic */ QueryReadRewardReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25981(J2KCallBackWithT<QueryReadRewardResp> j2KCallBackWithT, QueryReadRewardReq queryReadRewardReq, Continuation<? super C25981> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryReadRewardReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25981(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryReadRewardReq$1$bean$1 javaToKotlinNet$queryReadRewardReq$1$bean$1 = new JavaToKotlinNet$queryReadRewardReq$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryReadRewardReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryReadRewardResp queryReadRewardResp = (QueryReadRewardResp) obj;
            J2KCallBackWithT<QueryReadRewardResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryReadRewardResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryShiWanList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryShiWanList$1", f = "JavaToKotlinNet.kt", i = {}, l = {998}, m = "invokeSuspend", n = {}, s = {})
    public static final class C25991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryShiWanListResponse> $callback;
        final /* synthetic */ QueryShiWanListRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C25991(J2KCallBackWithT<QueryShiWanListResponse> j2KCallBackWithT, QueryShiWanListRequest queryShiWanListRequest, Continuation<? super C25991> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryShiWanListRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C25991(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C25991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryShiWanList$1$bean$1 javaToKotlinNet$queryShiWanList$1$bean$1 = new JavaToKotlinNet$queryShiWanList$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryShiWanList$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryShiWanListResponse queryShiWanListResponse = (QueryShiWanListResponse) obj;
            J2KCallBackWithT<QueryShiWanListResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryShiWanListResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryShiWanMultipleDetailRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryShiWanMultipleDetailRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1418}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryShiWanMultipleDetailResponse> $callback;
        final /* synthetic */ QueryShiWanMultipleDetailRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26001(J2KCallBackWithT<QueryShiWanMultipleDetailResponse> j2KCallBackWithT, QueryShiWanMultipleDetailRequest queryShiWanMultipleDetailRequest, Continuation<? super C26001> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryShiWanMultipleDetailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26001(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryShiWanMultipleDetailRequest$1$bean$1 javaToKotlinNet$queryShiWanMultipleDetailRequest$1$bean$1 = new JavaToKotlinNet$queryShiWanMultipleDetailRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryShiWanMultipleDetailRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryShiWanMultipleDetailResponse queryShiWanMultipleDetailResponse = (QueryShiWanMultipleDetailResponse) obj;
            J2KCallBackWithT<QueryShiWanMultipleDetailResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryShiWanMultipleDetailResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryShiWanTopDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryShiWanTopDetail$1", f = "JavaToKotlinNet.kt", i = {}, l = {980}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryShiWanTopDetailResponse> $callback;
        final /* synthetic */ QueryShiWanTopDetailRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26011(J2KCallBackWithT<QueryShiWanTopDetailResponse> j2KCallBackWithT, QueryShiWanTopDetailRequest queryShiWanTopDetailRequest, Continuation<? super C26011> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryShiWanTopDetailRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26011(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryShiWanTopDetail$1$bean$1 javaToKotlinNet$queryShiWanTopDetail$1$bean$1 = new JavaToKotlinNet$queryShiWanTopDetail$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryShiWanTopDetail$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryShiWanTopDetailResponse queryShiWanTopDetailResponse = (QueryShiWanTopDetailResponse) obj;
            J2KCallBackWithT<QueryShiWanTopDetailResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryShiWanTopDetailResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryUserMyDailyTaskWap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryUserMyDailyTaskWap$1", f = "JavaToKotlinNet.kt", i = {}, l = {FieldBehaviorProto.FIELD_BEHAVIOR_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryUserMyDailyTaskWapResponse> $callback;
        final /* synthetic */ QueryUserMyDailyTaskWapRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26021(J2KCallBackWithT<QueryUserMyDailyTaskWapResponse> j2KCallBackWithT, QueryUserMyDailyTaskWapRequest queryUserMyDailyTaskWapRequest, Continuation<? super C26021> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryUserMyDailyTaskWapRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26021(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryUserMyDailyTaskWap$1$bean$1 javaToKotlinNet$queryUserMyDailyTaskWap$1$bean$1 = new JavaToKotlinNet$queryUserMyDailyTaskWap$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryUserMyDailyTaskWap$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryUserMyDailyTaskWapResponse queryUserMyDailyTaskWapResponse = (QueryUserMyDailyTaskWapResponse) obj;
            J2KCallBackWithT<QueryUserMyDailyTaskWapResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryUserMyDailyTaskWapResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryUserMyNewTaskWap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryUserMyNewTaskWap$1", f = "JavaToKotlinNet.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryUserMyNewTaskWapResponse> $callback;
        final /* synthetic */ QueryUserMyNewTaskWapRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26031(J2KCallBackWithT<QueryUserMyNewTaskWapResponse> j2KCallBackWithT, QueryUserMyNewTaskWapRequest queryUserMyNewTaskWapRequest, Continuation<? super C26031> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryUserMyNewTaskWapRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26031(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryUserMyNewTaskWap$1$bean$1 javaToKotlinNet$queryUserMyNewTaskWap$1$bean$1 = new JavaToKotlinNet$queryUserMyNewTaskWap$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryUserMyNewTaskWap$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryUserMyNewTaskWapResponse queryUserMyNewTaskWapResponse = (QueryUserMyNewTaskWapResponse) obj;
            J2KCallBackWithT<QueryUserMyNewTaskWapResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryUserMyNewTaskWapResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$queryXianShiTaskWap$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$queryXianShiTaskWap$1", f = "JavaToKotlinNet.kt", i = {}, l = {AnalyticsListener.EVENT_DRM_KEYS_REMOVED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<QueryXianShiTaskWapResponse> $callback;
        final /* synthetic */ QueryXianShiTaskWapRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26041(J2KCallBackWithT<QueryXianShiTaskWapResponse> j2KCallBackWithT, QueryXianShiTaskWapRequest queryXianShiTaskWapRequest, Continuation<? super C26041> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = queryXianShiTaskWapRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26041(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$queryXianShiTaskWap$1$bean$1 javaToKotlinNet$queryXianShiTaskWap$1$bean$1 = new JavaToKotlinNet$queryXianShiTaskWap$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$queryXianShiTaskWap$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryXianShiTaskWapResponse queryXianShiTaskWapResponse = (QueryXianShiTaskWapResponse) obj;
            J2KCallBackWithT<QueryXianShiTaskWapResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(queryXianShiTaskWapResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$readCurrentChapter$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$readCurrentChapter$1", f = "JavaToKotlinNet.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<ChapterBean> $callback;
        final /* synthetic */ ReadCurrentChapterReq $readCurrentChapterReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26051(J2KCallBackWithT<ChapterBean> j2KCallBackWithT, ReadCurrentChapterReq readCurrentChapterReq, Continuation<? super C26051> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$readCurrentChapterReq = readCurrentChapterReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26051(this.$callback, this.$readCurrentChapterReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$readCurrentChapter$1$bean$1 javaToKotlinNet$readCurrentChapter$1$bean$1 = new JavaToKotlinNet$readCurrentChapter$1$bean$1(this.$readCurrentChapterReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$readCurrentChapter$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            J2KCallBackWithT<ChapterBean> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$receiveShiWanMultipleBoxRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$receiveShiWanMultipleBoxRequest$1", f = "JavaToKotlinNet.kt", i = {}, l = {1435}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<String> $callback;
        final /* synthetic */ ReceiveShiWanMultipleBoxRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26061(J2KCallBackWithT<String> j2KCallBackWithT, ReceiveShiWanMultipleBoxRequest receiveShiWanMultipleBoxRequest, Continuation<? super C26061> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = receiveShiWanMultipleBoxRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26061(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$receiveShiWanMultipleBoxRequest$1$bean$1 javaToKotlinNet$receiveShiWanMultipleBoxRequest$1$bean$1 = new JavaToKotlinNet$receiveShiWanMultipleBoxRequest$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$receiveShiWanMultipleBoxRequest$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            J2KCallBackWithT<String> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$recommendedListBottom$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$recommendedListBottom$1", f = "JavaToKotlinNet.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<RecommendedListBottomResp> $callback;
        final /* synthetic */ RecommendedListBottomReq $recommendedListBottomReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26071(J2KCallBackWithT<RecommendedListBottomResp> j2KCallBackWithT, RecommendedListBottomReq recommendedListBottomReq, Continuation<? super C26071> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$recommendedListBottomReq = recommendedListBottomReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26071(this.$callback, this.$recommendedListBottomReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$recommendedListBottom$1$bean$1 javaToKotlinNet$recommendedListBottom$1$bean$1 = new JavaToKotlinNet$recommendedListBottom$1$bean$1(this.$recommendedListBottomReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$recommendedListBottom$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecommendedListBottomResp recommendedListBottomResp = (RecommendedListBottomResp) obj;
            J2KCallBackWithT<RecommendedListBottomResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(recommendedListBottomResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$rewardConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$rewardConfiguration$1", f = "JavaToKotlinNet.kt", i = {}, l = {TTAdConstant.IMAGE_LIST_CODE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<PointsConfiguration> $callback;
        final /* synthetic */ RewardConfigurationReq $rewardConfigReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26081(J2KCallBackWithT<PointsConfiguration> j2KCallBackWithT, RewardConfigurationReq rewardConfigurationReq, Continuation<? super C26081> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$rewardConfigReq = rewardConfigurationReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26081(this.$callback, this.$rewardConfigReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$rewardConfiguration$1$bean$1 javaToKotlinNet$rewardConfiguration$1$bean$1 = new JavaToKotlinNet$rewardConfiguration$1$bean$1(this.$rewardConfigReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$rewardConfiguration$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PointsConfiguration pointsConfiguration = (PointsConfiguration) obj;
            J2KCallBackWithT<PointsConfiguration> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(pointsConfiguration);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveBookRewards$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveBookRewards$1", f = "JavaToKotlinNet.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ int $integrals;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26091(J2KCallBack j2KCallBack, int i, String str, Continuation<? super C26091> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$integrals = i;
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26091(this.$callback, this.$integrals, this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveBookRewards$1$bean$1 javaToKotlinNet$saveBookRewards$1$bean$1 = new JavaToKotlinNet$saveBookRewards$1$bean$1(this.$integrals, this.$novelId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveBookRewards$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveChannelOriginalInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveChannelOriginalInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {654}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveChannelOriginalInfoRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26101(J2KCallBack j2KCallBack, SaveChannelOriginalInfoRequest saveChannelOriginalInfoRequest, Continuation<? super C26101> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = saveChannelOriginalInfoRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26101(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveChannelOriginalInfo$1$bean$1 javaToKotlinNet$saveChannelOriginalInfo$1$bean$1 = new JavaToKotlinNet$saveChannelOriginalInfo$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveChannelOriginalInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SaveChannelOriginalInfoRes saveChannelOriginalInfoRes = (SaveChannelOriginalInfoRes) obj;
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(saveChannelOriginalInfoRes);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveChapterQuestionAnswer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveChapterQuestionAnswer$1", f = "JavaToKotlinNet.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<AnswerResponse> $callback;
        final /* synthetic */ SaveChapterQuestionAnswerReq $saveChapterQuestionAnswerReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26111(J2KCallBackWithT<AnswerResponse> j2KCallBackWithT, SaveChapterQuestionAnswerReq saveChapterQuestionAnswerReq, Continuation<? super C26111> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$saveChapterQuestionAnswerReq = saveChapterQuestionAnswerReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26111(this.$callback, this.$saveChapterQuestionAnswerReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveChapterQuestionAnswer$1$bean$1 javaToKotlinNet$saveChapterQuestionAnswer$1$bean$1 = new JavaToKotlinNet$saveChapterQuestionAnswer$1$bean$1(this.$saveChapterQuestionAnswerReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveChapterQuestionAnswer$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AnswerResponse answerResponse = (AnswerResponse) obj;
            J2KCallBackWithT<AnswerResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(answerResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveChapterQuestionDouble$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveChapterQuestionDouble$1", f = "JavaToKotlinNet.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveChapterQuestionDoubleReq $saveChapterQuestionDoubleReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26121(J2KCallBack j2KCallBack, SaveChapterQuestionDoubleReq saveChapterQuestionDoubleReq, Continuation<? super C26121> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$saveChapterQuestionDoubleReq = saveChapterQuestionDoubleReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26121(this.$callback, this.$saveChapterQuestionDoubleReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveChapterQuestionDouble$1$bean$1 javaToKotlinNet$saveChapterQuestionDouble$1$bean$1 = new JavaToKotlinNet$saveChapterQuestionDouble$1$bean$1(this.$saveChapterQuestionDoubleReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveChapterQuestionDouble$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveDaBfFlowNum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveDaBfFlowNum$1", f = "JavaToKotlinNet.kt", i = {}, l = {751}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveDaBfFlowNumRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26131(J2KCallBack j2KCallBack, SaveDaBfFlowNumRequest saveDaBfFlowNumRequest, Continuation<? super C26131> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = saveDaBfFlowNumRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26131(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveDaBfFlowNum$1$bean$1 javaToKotlinNet$saveDaBfFlowNum$1$bean$1 = new JavaToKotlinNet$saveDaBfFlowNum$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveDaBfFlowNum$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveIncentiveVideoReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveIncentiveVideoReward$1", f = "JavaToKotlinNet.kt", i = {}, l = {635}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveIncentiveVideoRewardRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26141(J2KCallBack j2KCallBack, SaveIncentiveVideoRewardRequest saveIncentiveVideoRewardRequest, Continuation<? super C26141> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = saveIncentiveVideoRewardRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26141(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveIncentiveVideoReward$1$bean$1 javaToKotlinNet$saveIncentiveVideoReward$1$bean$1 = new JavaToKotlinNet$saveIncentiveVideoReward$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveIncentiveVideoReward$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveNovelComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveNovelComment$1", f = "JavaToKotlinNet.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $message;
        final /* synthetic */ String $novelId;
        final /* synthetic */ String $novelScore;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26151(J2KCallBack j2KCallBack, String str, String str2, String str3, Continuation<? super C26151> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
            this.$message = str2;
            this.$novelScore = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26151(this.$callback, this.$novelId, this.$message, this.$novelScore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveNovelComment$1$bean$1 javaToKotlinNet$saveNovelComment$1$bean$1 = new JavaToKotlinNet$saveNovelComment$1$bean$1(this.$novelId, this.$message, this.$novelScore, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveNovelComment$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT((UploadCommentResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveNovelTranslateScore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveNovelTranslateScore$1", f = "JavaToKotlinNet.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveNovelTranslateScoreReq $saveNovelTranslateScoreReq;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26161(J2KCallBack j2KCallBack, SaveNovelTranslateScoreReq saveNovelTranslateScoreReq, Continuation<? super C26161> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$saveNovelTranslateScoreReq = saveNovelTranslateScoreReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26161(this.$callback, this.$saveNovelTranslateScoreReq, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveNovelTranslateScore$1$bean$1 javaToKotlinNet$saveNovelTranslateScore$1$bean$1 = new JavaToKotlinNet$saveNovelTranslateScore$1$bean$1(this.$saveNovelTranslateScoreReq, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveNovelTranslateScore$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveOfferTaskDoing$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveOfferTaskDoing$1", f = "JavaToKotlinNet.kt", i = {}, l = {1598}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26171(J2KCallBack j2KCallBack, String str, Continuation<? super C26171> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26171(this.$callback, this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveOfferTaskDoing$1$bean$1 javaToKotlinNet$saveOfferTaskDoing$1$bean$1 = new JavaToKotlinNet$saveOfferTaskDoing$1$bean$1(this.$taskId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveOfferTaskDoing$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callback.backT(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveReadChallengeTaskTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveReadChallengeTaskTime$1", f = "JavaToKotlinNet.kt", i = {}, l = {1522}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SaveReadChallengeTaskTimeResp> $callback;
        final /* synthetic */ SaveReadChallengeTaskTimeReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26181(J2KCallBackWithT<SaveReadChallengeTaskTimeResp> j2KCallBackWithT, SaveReadChallengeTaskTimeReq saveReadChallengeTaskTimeReq, Continuation<? super C26181> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = saveReadChallengeTaskTimeReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26181(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveReadChallengeTaskTime$1$bean$1 javaToKotlinNet$saveReadChallengeTaskTime$1$bean$1 = new JavaToKotlinNet$saveReadChallengeTaskTime$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveReadChallengeTaskTime$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SaveReadChallengeTaskTimeResp saveReadChallengeTaskTimeResp = (SaveReadChallengeTaskTimeResp) obj;
            J2KCallBackWithT<SaveReadChallengeTaskTimeResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(saveReadChallengeTaskTimeResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveReadRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveReadRecord$1", f = "JavaToKotlinNet.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $actionType;
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $novelChapterId;
        final /* synthetic */ String $novelId;
        final /* synthetic */ String $recordType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26191(J2KCallBack j2KCallBack, String str, String str2, String str3, String str4, Continuation<? super C26191> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = str;
            this.$novelChapterId = str2;
            this.$recordType = str3;
            this.$actionType = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26191(this.$callback, this.$novelId, this.$novelChapterId, this.$recordType, this.$actionType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveReadRecord$1$bean$1 javaToKotlinNet$saveReadRecord$1$bean$1 = new JavaToKotlinNet$saveReadRecord$1$bean$1(this.$novelId, this.$novelChapterId, this.$recordType, this.$actionType, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveReadRecord$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveReadRewardReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveReadRewardReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {1300}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SaveReadRewardResp> $callback;
        final /* synthetic */ SaveReadRewardReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26201(J2KCallBackWithT<SaveReadRewardResp> j2KCallBackWithT, SaveReadRewardReq saveReadRewardReq, Continuation<? super C26201> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = saveReadRewardReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26201(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveReadRewardReq$1$bean$1 javaToKotlinNet$saveReadRewardReq$1$bean$1 = new JavaToKotlinNet$saveReadRewardReq$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveReadRewardReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SaveReadRewardResp saveReadRewardResp = (SaveReadRewardResp) obj;
            J2KCallBackWithT<SaveReadRewardResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(saveReadRewardResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveReceiveReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveReceiveReward$1", f = "JavaToKotlinNet.kt", i = {}, l = {1154}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<Object> $callback;
        final /* synthetic */ SaveReceiveRewardRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26211(J2KCallBackWithT<Object> j2KCallBackWithT, SaveReceiveRewardRequest saveReceiveRewardRequest, Continuation<? super C26211> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = saveReceiveRewardRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26211(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveReceiveReward$1$bean$1 javaToKotlinNet$saveReceiveReward$1$bean$1 = new JavaToKotlinNet$saveReceiveReward$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveReceiveReward$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBackWithT<Object> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$saveShareInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$saveShareInfo$1", f = "JavaToKotlinNet.kt", i = {}, l = {540}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ SaveShareInfoReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26221(J2KCallBack j2KCallBack, SaveShareInfoReq saveShareInfoReq, Continuation<? super C26221> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$req = saveShareInfoReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26221(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$saveShareInfo$1$bean$1 javaToKotlinNet$saveShareInfo$1$bean$1 = new JavaToKotlinNet$saveShareInfo$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$saveShareInfo$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$sendParagraphComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$sendParagraphComment$1", f = "JavaToKotlinNet.kt", i = {}, l = {SubsamplingScaleImageView.ORIENTATION_270}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBack $callback;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $content;
        final /* synthetic */ long $novelId;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26231(J2KCallBack j2KCallBack, long j, String str, String str2, String str3, Continuation<? super C26231> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBack;
            this.$novelId = j;
            this.$chapterId = str;
            this.$paragraphId = str2;
            this.$content = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26231(this.$callback, this.$novelId, this.$chapterId, this.$paragraphId, this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$sendParagraphComment$1$bean$1 javaToKotlinNet$sendParagraphComment$1$bean$1 = new JavaToKotlinNet$sendParagraphComment$1$bean$1(this.$novelId, this.$chapterId, this.$paragraphId, this.$content, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$sendParagraphComment$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBack j2KCallBack = this.$callback;
            if (j2KCallBack != null) {
                j2KCallBack.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$showOpenScreenAdv$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$showOpenScreenAdv$1", f = "JavaToKotlinNet.kt", i = {}, l = {876}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShowOpenScreenAdvRequest $req;
        int label;

        /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$showOpenScreenAdv$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$showOpenScreenAdv$1$1", f = "JavaToKotlinNet.kt", i = {}, l = {878}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ShowOpenScreenAdvRequest $req;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06261(ShowOpenScreenAdvRequest showOpenScreenAdvRequest, Continuation<? super C06261> continuation) {
                super(2, continuation);
                this.$req = showOpenScreenAdvRequest;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06261(this.$req, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = ApiEngine.INSTANCE.getApiService();
                        ShowOpenScreenAdvRequest showOpenScreenAdvRequest = this.$req;
                        this.label = 1;
                        obj = apiService.showOpenScreenAdv(showOpenScreenAdvRequest, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    ((BaseResponse) obj).getResponseData();
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26241(ShowOpenScreenAdvRequest showOpenScreenAdvRequest, Continuation<? super C26241> continuation) {
            super(2, continuation);
            this.$req = showOpenScreenAdvRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26241(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06261 c06261 = new C06261(this.$req, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06261, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$signIn$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$signIn$1", f = "JavaToKotlinNet.kt", i = {}, l = {1088}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SignInSuccessfullyResponse> $callback;
        final /* synthetic */ SignInSuccessfullyRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26251(J2KCallBackWithT<SignInSuccessfullyResponse> j2KCallBackWithT, SignInSuccessfullyRequest signInSuccessfullyRequest, Continuation<? super C26251> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = signInSuccessfullyRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26251(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$signIn$1$bean$1 javaToKotlinNet$signIn$1$bean$1 = new JavaToKotlinNet$signIn$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$signIn$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SignInSuccessfullyResponse signInSuccessfullyResponse = (SignInSuccessfullyResponse) obj;
            J2KCallBackWithT<SignInSuccessfullyResponse> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(signInSuccessfullyResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$subscribeCoupons$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$subscribeCoupons$1", f = "JavaToKotlinNet.kt", i = {}, l = {1632}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SubscribeCouponsResp> $callback;
        final /* synthetic */ SubscribeCouponsReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26261(J2KCallBackWithT<SubscribeCouponsResp> j2KCallBackWithT, SubscribeCouponsReq subscribeCouponsReq, Continuation<? super C26261> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = subscribeCouponsReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26261(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$subscribeCoupons$1$bean$1 javaToKotlinNet$subscribeCoupons$1$bean$1 = new JavaToKotlinNet$subscribeCoupons$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$subscribeCoupons$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SubscribeCouponsResp subscribeCouponsResp = (SubscribeCouponsResp) obj;
            J2KCallBackWithT<SubscribeCouponsResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(subscribeCouponsResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$synthesisCard$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$synthesisCard$1", f = "JavaToKotlinNet.kt", i = {}, l = {1266}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<SynthesisCardResp> $callback;
        final /* synthetic */ SynthesisCardRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26271(J2KCallBackWithT<SynthesisCardResp> j2KCallBackWithT, SynthesisCardRequest synthesisCardRequest, Continuation<? super C26271> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = synthesisCardRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26271(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$synthesisCard$1$bean$1 javaToKotlinNet$synthesisCard$1$bean$1 = new JavaToKotlinNet$synthesisCard$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$synthesisCard$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SynthesisCardResp synthesisCardResp = (SynthesisCardResp) obj;
            J2KCallBackWithT<SynthesisCardResp> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(synthesisCardResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$updateUserGooglePushToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$updateUserGooglePushToken$1", f = "JavaToKotlinNet.kt", i = {}, l = {1616}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UpdateUserGooglePushTokenReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26281(UpdateUserGooglePushTokenReq updateUserGooglePushTokenReq, Continuation<? super C26281> continuation) {
            super(2, continuation);
            this.$req = updateUserGooglePushTokenReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26281(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$updateUserGooglePushToken$1$bean$1 javaToKotlinNet$updateUserGooglePushToken$1$bean$1 = new JavaToKotlinNet$updateUserGooglePushToken$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$updateUserGooglePushToken$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$uploadLoginException$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$uploadLoginException$1", f = "JavaToKotlinNet.kt", i = {}, l = {830}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SaveLoginExceptionReq $req;
        int label;

        /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$uploadLoginException$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$uploadLoginException$1$1", f = "JavaToKotlinNet.kt", i = {}, l = {833}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ SaveLoginExceptionReq $req;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06271(SaveLoginExceptionReq saveLoginExceptionReq, Continuation<? super C06271> continuation) {
                super(2, continuation);
                this.$req = saveLoginExceptionReq;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06271(this.$req, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        ApiService apiService = ApiEngine.INSTANCE.getApiService();
                        SaveLoginExceptionReq saveLoginExceptionReq = this.$req;
                        this.label = 1;
                        if (apiService.uploadLoginException(saveLoginExceptionReq, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26291(SaveLoginExceptionReq saveLoginExceptionReq, Continuation<? super C26291> continuation) {
            super(2, continuation);
            this.$req = saveLoginExceptionReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26291(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06271 c06271 = new C06271(this.$req, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06271, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$userReceiveReadChallengeBoxReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$userReceiveReadChallengeBoxReq$1", f = "JavaToKotlinNet.kt", i = {}, l = {1469}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<Object> $callback;
        final /* synthetic */ UserReceiveReadChallengeBoxReq $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26301(J2KCallBackWithT<Object> j2KCallBackWithT, UserReceiveReadChallengeBoxReq userReceiveReadChallengeBoxReq, Continuation<? super C26301> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = userReceiveReadChallengeBoxReq;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26301(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$userReceiveReadChallengeBoxReq$1$bean$1 javaToKotlinNet$userReceiveReadChallengeBoxReq$1$bean$1 = new JavaToKotlinNet$userReceiveReadChallengeBoxReq$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$userReceiveReadChallengeBoxReq$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            J2KCallBackWithT<Object> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.net.JavaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1", f = "JavaToKotlinNet.kt", i = {}, l = {1136}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ J2KCallBackWithT<Object> $callback;
        final /* synthetic */ UserReceiveShiWanPaiHangBaoXiangRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26311(J2KCallBackWithT<Object> j2KCallBackWithT, UserReceiveShiWanPaiHangBaoXiangRequest userReceiveShiWanPaiHangBaoXiangRequest, Continuation<? super C26311> continuation) {
            super(2, continuation);
            this.$callback = j2KCallBackWithT;
            this.$req = userReceiveShiWanPaiHangBaoXiangRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26311(this.$callback, this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C26311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                JavaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1$bean$1 javaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1$bean$1 = new JavaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1$bean$1(this.$req, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, javaToKotlinNet$userReceiveShiWanPaiHangBaoXiang$1$bean$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            J2KCallBackWithT<Object> j2KCallBackWithT = this.$callback;
            if (j2KCallBackWithT != null) {
                j2KCallBackWithT.backT(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void getAppTaskState(GetAppTaskStateReq req, J2KCallBackWithT<GetAppTaskStateResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25721(callback, req, null), 3, null);
    }

    public final void adVideoCallback(AdVideoCallbackReq adVideoCallbackReq, J2KCallBackWithT<ChapterBean> callback) {
        Intrinsics.checkNotNullParameter(adVideoCallbackReq, "adVideoCallbackReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(callback, adVideoCallbackReq, null), 3, null);
    }

    public final void addEffectiveReading(String novelId, String chapterId, int pageNumber, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25461(callback, novelId, chapterId, pageNumber, null), 3, null);
    }

    public final void addEffectiveReadingRequest(AddEffectiveReadingRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25471(req, null), 3, null);
    }

    public final void addToCollect(String novelId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25481(callback, novelId, null), 3, null);
    }

    public final void agreePrivacyUpdate(AgreePrivacyUpdateReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25491(req, null), 3, null);
    }

    public final void batchUnlockConfirm(BatchUnlockConfirmRequest req, J2KCallBackWithT<BatchUnlockConfirmResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25501(callback, req, null), 3, null);
    }

    public final void batchUnlockOption(BatchUnlockOptionRequest req, J2KCallBackWithT<BatchUnlockOptionResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25511(callback, req, null), 3, null);
    }

    public final void bookReviewSwitchRequest(BookReviewSwitchRequest req, J2KCallBackWithT<Object> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25521(callback, req, null), 3, null);
    }

    public final void byCardClassInfoRequest(BuyCardClassInfoRequest req, J2KCallBackWithT<String> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25531(callback, req, null), 3, null);
    }

    public final void cardOverTurn(CardOverTurnRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25541(callback, req, null), 3, null);
    }

    public final void changeTaskCardUserReq(ChangeTaskCardUserReq changeTaskCardUserReq, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(changeTaskCardUserReq, "changeTaskCardUserReq");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25551(callback, changeTaskCardUserReq, null), 3, null);
    }

    public final void chatAccess(String showPosition, String chatType, J2KCallBackWithT<ChatAccessResponse> callback) {
        Intrinsics.checkNotNullParameter(showPosition, "showPosition");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25561(callback, new ChatAccessRequest(showPosition, chatType), null), 3, null);
    }

    public final void checkVesionAppso(CheckVesionAppsoRequest req, J2KCallBackWithT<CheckVesionAppsoResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25571(callback, req, null), 3, null);
    }

    public final void closePopupOperate(String popid) {
        Intrinsics.checkNotNullParameter(popid, "popid");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25581(new ClosePopupOperateRequest(popid), null), 3, null);
    }

    public final void confirmOptin(J2KCallBackWithT<ConfirmOptinListResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25601(callback, new ConfirmOptinRequest(), null), 3, null);
    }

    public final void consumeCoupon(ConsumeCouponRequest req, J2KCallBackWithT<ConsumeCouponResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25611(callback, req, null), 3, null);
    }

    public final void dailyTaskBillionPointsRevive(DailyTaskBillionPointsReviveReq req, J2KCallBackWithT<DailyTaskBillionPointsReviveResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25621(callback, req, null), 3, null);
    }

    public final void deleteBookComment(String messageId, String articleId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25631(callback, messageId, articleId, null), 3, null);
    }

    public final void deleteNovelParagraphComment(String novelId, String chapterId, String paragraphId, String commentId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25641(callback, novelId, chapterId, paragraphId, commentId, null), 3, null);
    }

    public final void descriptionEvent(DescriptionEventReq req, J2KCallBackWithT<DescriptionEventResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25651(callback, req, null), 3, null);
    }

    public final void exposureAd(AdEventRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25661(callback, req, null), 3, null);
    }

    public final void facebookGoogleLogin(FBGoogleLoginReq req, J2KCallBackWithT<UserInfo> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25671(callback, req, null), 3, null);
    }

    public final void fbCheck(FBCheckRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25681(callback, req, null), 3, null);
    }

    public final void fbCheckFail(FbFailRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25691(callback, req, null), 3, null);
    }

    public final void getAdResource(GetAdResourceReq req, J2KCallBackWithT<GetAdResourceResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25701(callback, req, null), 3, null);
    }

    public final void getAppPopupList(J2KCallBackWithT<List<AppPopupResponse>> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25711(callback, new GetAppPopupListRequest(), null), 3, null);
    }

    public final void getAppTaskState(J2KCallBackWithT<GetAppTaskStateResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(callback, new GetAppTaskStateRequest(), null), 3, null);
    }

    public final void getArticleShareUrl(GetArticleShareUrlRequest req, J2KCallBackWithT<GetArticleShareUrlResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25731(callback, req, null), 3, null);
    }

    public final void getAticleShareInfo(GetAticleShareInfoReq req, J2KCallBackWithT<List<GetShareInfoResponse>> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25741(callback, req, null), 3, null);
    }

    public final void getBuyPointData(String participate, J2KCallBackWithT<BuyPointResponse> callback) {
        Intrinsics.checkNotNullParameter(participate, "participate");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25751(callback, participate, null), 3, null);
    }

    public final void getDetectionErrorCorrection(J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25761(callback, null), 3, null);
    }

    public final void getIncentiveGold(J2KCallBackWithT<GetIncentiveGoldResp> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25771(callback, new GetIncentiveGoldReq(), null), 3, null);
    }

    public final void getLackCardNameList(GetLackCardNameListReq req, J2KCallBackWithT<GetLackCardNameListResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25781(callback, req, null), 3, null);
    }

    public final void getMyInfo(J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25791(callback, null), 3, null);
    }

    public final void getNovelDetailInfo(GetNovelDetailInfoReq req, J2KCallBackWithT<GetNovelDetailInfoResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25801(callback, req, null), 3, null);
    }

    public final void getNovelParagraphCommentTopTabInfo(String novelId, String chapterId, String paragraphId, J2KCallBackWithT<GetNovelParagraphCommentTopTabInfoResp> callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25811(callback, novelId, chapterId, paragraphId, null), 3, null);
    }

    public final void getNovelShareUrlReq(String novelId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25821(callback, novelId, null), 3, null);
    }

    public final void getSignInList(J2KCallBackWithT<SignInListResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25831(callback, new SignInListRequest(), null), 3, null);
    }

    public final void getTaskCardContent(GetTaskCardContentReq req, J2KCallBackWithT<GetTaskCardContentResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25841(callback, req, null), 3, null);
    }

    public final void getTaskCenterBoxList(J2KCallBackWithT<TaskCenterBoxListResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25851(callback, new TaskCenterBoxListRequest(), null), 3, null);
    }

    public final void getWapPageMenu(GetWapPageMenu req, J2KCallBackWithT<List<GetMyPageMenuItemBean>> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25861(callback, req, null), 3, null);
    }

    public final void isJoinReadChallengeTask(IsJoinReadChallengeTaskReq req, J2KCallBackWithT<IsJoinReadChallengeTaskResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25871(callback, req, null), 3, null);
    }

    public final void issueCardRequest(IssueCardRequest req, J2KCallBackWithT<IssueCardItem> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25881(callback, req, null), 3, null);
    }

    public final void joinReadChallenge(JoinReadChallengeReq req, J2KCallBackWithT<String> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25891(callback, req, null), 3, null);
    }

    public final void luckyAdRewardAmount(LuckyAdRewardAmountReq req, J2KCallBackWithT<LuckyAdRewardAmountResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25901(callback, req, null), 3, null);
    }

    public final void messageDotRedReq(MessageDotRedReq req, J2KCallBackWithT<MessageDotRedResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25911(callback, req, null), 3, null);
    }

    public final void openScreenShowTime(OpenScreenShowTimeRequest req, J2KCallBackWithT<OpenScreenAdvResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25921(callback, req, null), 3, null);
    }

    public final void openSub(String novelId, int openStatus, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25931(callback, novelId, openStatus, null), 3, null);
    }

    public final void queryCardClassInfo(QueryCardClassInfoReq req, J2KCallBackWithT<BuyPointResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25941(callback, req, null), 3, null);
    }

    public final void queryEarnPointTaskList(QueryEarnPointTaskListReq queryEarnPointTaskListReq, J2KCallBackWithT<QueryEarnPointTaskListResp> callback) {
        Intrinsics.checkNotNullParameter(queryEarnPointTaskListReq, "queryEarnPointTaskListReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25951(callback, queryEarnPointTaskListReq, null), 3, null);
    }

    public final void queryParagraphInformationRequest(QueryParagraphInformationRequest req, J2KCallBackWithT<QueryParagraphInformationResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25961(callback, req, null), 3, null);
    }

    public final void queryReadChallengeDetailReq(QueryReadChallengeDetailReq req, J2KCallBackWithT<QueryReadChallengeDetailResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25971(callback, req, null), 3, null);
    }

    public final void queryReadRewardReq(QueryReadRewardReq req, J2KCallBackWithT<QueryReadRewardResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25981(callback, req, null), 3, null);
    }

    public final void queryShiWanList(J2KCallBackWithT<QueryShiWanListResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25991(callback, new QueryShiWanListRequest(), null), 3, null);
    }

    public final void queryShiWanMultipleDetailRequest(QueryShiWanMultipleDetailRequest req, J2KCallBackWithT<QueryShiWanMultipleDetailResponse> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26001(callback, req, null), 3, null);
    }

    public final void queryShiWanTopDetail(J2KCallBackWithT<QueryShiWanTopDetailResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26011(callback, new QueryShiWanTopDetailRequest(), null), 3, null);
    }

    public final void queryUserMyDailyTaskWap(J2KCallBackWithT<QueryUserMyDailyTaskWapResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26021(callback, new QueryUserMyDailyTaskWapRequest(), null), 3, null);
    }

    public final void queryUserMyNewTaskWap(J2KCallBackWithT<QueryUserMyNewTaskWapResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26031(callback, new QueryUserMyNewTaskWapRequest(), null), 3, null);
    }

    public final void queryXianShiTaskWap(J2KCallBackWithT<QueryXianShiTaskWapResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26041(callback, new QueryXianShiTaskWapRequest(), null), 3, null);
    }

    public final void readCurrentChapter(ReadCurrentChapterReq readCurrentChapterReq, J2KCallBackWithT<ChapterBean> callback) {
        Intrinsics.checkNotNullParameter(readCurrentChapterReq, "readCurrentChapterReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C26051(callback, readCurrentChapterReq, null), 3, null);
    }

    public final void receiveShiWanMultipleBoxRequest(ReceiveShiWanMultipleBoxRequest req, J2KCallBackWithT<String> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26061(callback, req, null), 3, null);
    }

    public final void recommendedListBottom(RecommendedListBottomReq recommendedListBottomReq, J2KCallBackWithT<RecommendedListBottomResp> callback) {
        Intrinsics.checkNotNullParameter(recommendedListBottomReq, "recommendedListBottomReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26071(callback, recommendedListBottomReq, null), 3, null);
    }

    public final void rewardConfiguration(RewardConfigurationReq rewardConfigReq, J2KCallBackWithT<PointsConfiguration> callback) {
        Intrinsics.checkNotNullParameter(rewardConfigReq, "rewardConfigReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26081(callback, rewardConfigReq, null), 3, null);
    }

    public final void saveBookRewards(int integrals, String novelId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26091(callback, integrals, novelId, null), 3, null);
    }

    public final void saveChannelOriginalInfo(SaveChannelOriginalInfoRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26101(callback, req, null), 3, null);
    }

    public final void saveChapterQuestionAnswer(SaveChapterQuestionAnswerReq saveChapterQuestionAnswerReq, J2KCallBackWithT<AnswerResponse> callback) {
        Intrinsics.checkNotNullParameter(saveChapterQuestionAnswerReq, "saveChapterQuestionAnswerReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26111(callback, saveChapterQuestionAnswerReq, null), 3, null);
    }

    public final void saveChapterQuestionDouble(SaveChapterQuestionDoubleReq saveChapterQuestionDoubleReq, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(saveChapterQuestionDoubleReq, "saveChapterQuestionDoubleReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26121(callback, saveChapterQuestionDoubleReq, null), 3, null);
    }

    public final void saveDaBfFlowNum(SaveDaBfFlowNumRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26131(callback, req, null), 3, null);
    }

    public final void saveIncentiveVideoReward(SaveIncentiveVideoRewardRequest req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26141(callback, req, null), 3, null);
    }

    public final void saveNovelComment(String novelId, String message, String novelScore, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(novelScore, "novelScore");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26151(callback, novelId, message, novelScore, null), 3, null);
    }

    public final void saveNovelTranslateScore(SaveNovelTranslateScoreReq saveNovelTranslateScoreReq, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(saveNovelTranslateScoreReq, "saveNovelTranslateScoreReq");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26161(callback, saveNovelTranslateScoreReq, null), 3, null);
    }

    public final void saveOfferTaskDoing(String taskId, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26171(callback, taskId, null), 3, null);
    }

    public final void saveReadChallengeTaskTime(SaveReadChallengeTaskTimeReq req, J2KCallBackWithT<SaveReadChallengeTaskTimeResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26181(callback, req, null), 3, null);
    }

    public final void saveReadRecord(String novelId, String novelChapterId, String recordType, String actionType, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26191(callback, novelId, novelChapterId, recordType, actionType, null), 3, null);
    }

    public final void saveReadRewardReq(SaveReadRewardReq req, J2KCallBackWithT<SaveReadRewardResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26201(callback, req, null), 3, null);
    }

    public final void saveReceiveReward(String id, J2KCallBackWithT<Object> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26211(callback, new SaveReceiveRewardRequest(id), null), 3, null);
    }

    public final void saveShareInfo(SaveShareInfoReq req, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26221(callback, req, null), 3, null);
    }

    public final void sendParagraphComment(long novelId, String chapterId, String paragraphId, String content, J2KCallBack callback) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(content, "content");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26231(callback, novelId, chapterId, paragraphId, content, null), 3, null);
    }

    public final void showOpenScreenAdv(ShowOpenScreenAdvRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26241(req, null), 3, null);
    }

    public final void signIn(J2KCallBackWithT<SignInSuccessfullyResponse> callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26251(callback, new SignInSuccessfullyRequest(Lil.m4426IL()), null), 3, null);
    }

    public final void subscribeCoupons(SubscribeCouponsReq req, J2KCallBackWithT<SubscribeCouponsResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26261(callback, req, null), 3, null);
    }

    public final void synthesisCard(SynthesisCardRequest req, J2KCallBackWithT<SynthesisCardResp> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26271(callback, req, null), 3, null);
    }

    public final void updateUserGooglePushToken(UpdateUserGooglePushTokenReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26281(req, null), 3, null);
    }

    public final void uploadLoginException(SaveLoginExceptionReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26291(req, null), 3, null);
    }

    public final void userReceiveReadChallengeBoxReq(UserReceiveReadChallengeBoxReq req, J2KCallBackWithT<Object> callback) {
        Intrinsics.checkNotNullParameter(req, "req");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26301(callback, req, null), 3, null);
    }

    public final void userReceiveShiWanPaiHangBaoXiang(String id, J2KCallBackWithT<Object> callback) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C26311(callback, new UserReceiveShiWanPaiHangBaoXiangRequest(id), null), 3, null);
    }

    private JavaToKotlinNet() {
    }

    public final void commentSwitch(long novelId, int openStatus, J2KCallBack callback) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C25591(callback, novelId, openStatus, null), 3, null);
    }
}
