package com.novelah.net;

import com.applovin.sdk.AppLovinEventTypes;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.novelah.net.request.AdEventRequest;
import com.novelah.net.request.AdListPosition;
import com.novelah.net.request.AdRewardCallbackReq;
import com.novelah.net.request.AdVideoCallbackReq;
import com.novelah.net.request.AddAppFindVisitRecordReq;
import com.novelah.net.request.AddCollectReq;
import com.novelah.net.request.AddCommentReq;
import com.novelah.net.request.AddEffectiveReadingReq;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.AgreePrivacyUpdateReq;
import com.novelah.net.request.AppPopupReq;
import com.novelah.net.request.BatchDeleteAuthorReadRecordReq;
import com.novelah.net.request.BatchDeleteNovelReadRecordReq;
import com.novelah.net.request.BatchDeletePlayletReadRecordReq;
import com.novelah.net.request.BookReviewSwitchReq;
import com.novelah.net.request.BuyPointDataReq;
import com.novelah.net.request.CardOverTurnRequest;
import com.novelah.net.request.ChangeTaskCardUserReq;
import com.novelah.net.request.ChapterDownloadListReq;
import com.novelah.net.request.ChapterDownloadReq;
import com.novelah.net.request.ChatAccessReq;
import com.novelah.net.request.CheckVersionReq;
import com.novelah.net.request.CheckVesionAppsoRequest;
import com.novelah.net.request.CollectionMediaHistoryListReq;
import com.novelah.net.request.CommentListReq;
import com.novelah.net.request.CommentZanReq;
import com.novelah.net.request.CountAllTaskCardReq;
import com.novelah.net.request.CouponRewardsMessageReq;
import com.novelah.net.request.DailyTaskBillionPointsClockInReq;
import com.novelah.net.request.DailyTaskBillionPointsDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsGiveUpReq;
import com.novelah.net.request.DailyTaskBillionPointsHistoryDetailListReq;
import com.novelah.net.request.DailyTaskBillionPointsHistoryJoinListReq;
import com.novelah.net.request.DailyTaskBillionPointsInvestPointListReq;
import com.novelah.net.request.DailyTaskBillionPointsJoinReq;
import com.novelah.net.request.DailyTaskBillionPointsLastDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsMyDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsReviveReq;
import com.novelah.net.request.DailyTaskBillionPointsScrollInfoReq;
import com.novelah.net.request.DailyTaskBillionPointsTaskDetailReq;
import com.novelah.net.request.DailyTaskReservationAddReq;
import com.novelah.net.request.DailyTaskReservationDetailReq;
import com.novelah.net.request.DailyTaskReservationReceiveRewardReq;
import com.novelah.net.request.DailyTaskReservationScrollInfoReq;
import com.novelah.net.request.DelBookRack;
import com.novelah.net.request.DeleteCommentReq;
import com.novelah.net.request.DeleteParagraphCommentReq;
import com.novelah.net.request.DeliveryAttributionReq;
import com.novelah.net.request.DescriptionEventReq;
import com.novelah.net.request.DetailShortSeriesReq;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.EarnPointAdRewardReq;
import com.novelah.net.request.EditUserPhotoOSSReq;
import com.novelah.net.request.EditUserinfoDetailedReq;
import com.novelah.net.request.EffectivelyWatchedRecordReq;
import com.novelah.net.request.EmailIsItRegisteredReq;
import com.novelah.net.request.EmailLoginReq;
import com.novelah.net.request.EmailRegisterByCheckCodeReq;
import com.novelah.net.request.EmailResetPasswordReq;
import com.novelah.net.request.EmailSentCheckCodeReq;
import com.novelah.net.request.EmptyMessageReq;
import com.novelah.net.request.FBCheckRequest;
import com.novelah.net.request.FBGoogleLoginReq;
import com.novelah.net.request.FacebookGoogleBindleReq;
import com.novelah.net.request.FbFailRequest;
import com.novelah.net.request.FollowAuthorReq;
import com.novelah.net.request.GetAdResourceReq;
import com.novelah.net.request.GetAppTaskStateReq;
import com.novelah.net.request.GetArticleShareUrlRequest;
import com.novelah.net.request.GetAticleShareInfoReq;
import com.novelah.net.request.GetAuthonHomePageInfoReq;
import com.novelah.net.request.GetAuthonNovelListReq;
import com.novelah.net.request.GetBookTypeTopListReq;
import com.novelah.net.request.GetConfiguration;
import com.novelah.net.request.GetEarnPointsRewardReq;
import com.novelah.net.request.GetFindHotCommendListReq;
import com.novelah.net.request.GetFindInitInformationReq;
import com.novelah.net.request.GetFindNewestNovelListReq;
import com.novelah.net.request.GetFindRecommendAuthorListReq;
import com.novelah.net.request.GetHomePageFloatInfoReq;
import com.novelah.net.request.GetHomePageTaskInfoReq;
import com.novelah.net.request.GetHomePageTaskListReq;
import com.novelah.net.request.GetLackCardNameListReq;
import com.novelah.net.request.GetLanguageListReq;
import com.novelah.net.request.GetLastReadReq;
import com.novelah.net.request.GetMyApprenticeNumRequest;
import com.novelah.net.request.GetMyInfo;
import com.novelah.net.request.GetMyPageMenuReq;
import com.novelah.net.request.GetMyReadHistoryReq;
import com.novelah.net.request.GetNovelCatalogListReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.GetNovelParagraphCommentListReq;
import com.novelah.net.request.GetNovelParagraphCommentTopTabInfoReq;
import com.novelah.net.request.GetNovelRelatedPlayletsReq;
import com.novelah.net.request.GetNovelShareUrlReq;
import com.novelah.net.request.GetOwnWallTaskInfoReq;
import com.novelah.net.request.GetPlayIntegrityNonceRequest;
import com.novelah.net.request.GetPlayletFavoritesRackReq;
import com.novelah.net.request.GetPlayletShareUrlReq;
import com.novelah.net.request.GetShowChatConfigtReq;
import com.novelah.net.request.GetTaskCardContentReq;
import com.novelah.net.request.GetTopRatedShortReq;
import com.novelah.net.request.GetUserCorrectionRewardConfigReq;
import com.novelah.net.request.GetUserFavoriteAuthorsReq;
import com.novelah.net.request.GetUserFavoriteNovelsReq;
import com.novelah.net.request.GetUserFirstTaskInfoReq;
import com.novelah.net.request.GetUserIsRewardWaitReceiveReq;
import com.novelah.net.request.GetUserParagraphCorrectionListReq;
import com.novelah.net.request.GetWapPageMenu;
import com.novelah.net.request.GiveBubbleRewardsReq;
import com.novelah.net.request.GoogleDecryAndVerRequest;
import com.novelah.net.request.GuessULikeReq;
import com.novelah.net.request.HomeNovelPlayLetsReq;
import com.novelah.net.request.HomeRankingListReq;
import com.novelah.net.request.HomepageCouponPopupReq;
import com.novelah.net.request.InsertHandInIntegralWallReq;
import com.novelah.net.request.IssueCardRequest;
import com.novelah.net.request.LastTimeShortSeriesReq;
import com.novelah.net.request.LikeNovelsReq;
import com.novelah.net.request.LikePlayletsReq;
import com.novelah.net.request.ListShortPlaysHistoryReq;
import com.novelah.net.request.LuckyAdRewardAmountReq;
import com.novelah.net.request.MessageDotRedReq;
import com.novelah.net.request.MessageListReq;
import com.novelah.net.request.MulRewardConfigReceiveReq;
import com.novelah.net.request.NewShortSeriesReq;
import com.novelah.net.request.NoticePageListReq;
import com.novelah.net.request.NovelRankingListReq;
import com.novelah.net.request.NovelRankingMemberReq;
import com.novelah.net.request.OpenScreenShowTimeRequest;
import com.novelah.net.request.PangelAdConfigReq;
import com.novelah.net.request.ParagraphCommentZanStateReq;
import com.novelah.net.request.PlayLetZanLikeReq;
import com.novelah.net.request.PointsRatioReq;
import com.novelah.net.request.PopularShortSeriesReq;
import com.novelah.net.request.PreloadPlayletInfoReq;
import com.novelah.net.request.QueryBubbleReq;
import com.novelah.net.request.QueryCommentNumReq;
import com.novelah.net.request.QueryCountryByReq;
import com.novelah.net.request.QueryDetectionErrorCorrectionReq;
import com.novelah.net.request.QueryEarnPointTaskListReq;
import com.novelah.net.request.QueryHeChengTaskDetailReq;
import com.novelah.net.request.QueryNovelDetailCommentsReq;
import com.novelah.net.request.QueryNovelTagReq;
import com.novelah.net.request.QueryPrivacyUpdateReq;
import com.novelah.net.request.QuerySubscriptionReq;
import com.novelah.net.request.QueryTaskCardListReq;
import com.novelah.net.request.QueryTaskCardNumRequest;
import com.novelah.net.request.QueryTaskCardRecordGiveReq;
import com.novelah.net.request.QueryTaskCardRecordReceivedReq;
import com.novelah.net.request.QueryUserCommentStatusReq;
import com.novelah.net.request.RandomPlayletListReq;
import com.novelah.net.request.RandomPlayletReq;
import com.novelah.net.request.ReadCurrentChapterReq;
import com.novelah.net.request.ReadPageAdFreeReq;
import com.novelah.net.request.ReceiveEarnPointRewardReq;
import com.novelah.net.request.RecommendReq;
import com.novelah.net.request.RecommendedListBottomReq;
import com.novelah.net.request.RecordingReq;
import com.novelah.net.request.RemoveCollectReq;
import com.novelah.net.request.RemoveMyFollowAuthorReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.request.ReportAllReq;
import com.novelah.net.request.RewardConfigurationReq;
import com.novelah.net.request.SaveAdDataRequest;
import com.novelah.net.request.SaveAdMobAdvertisingValueReq;
import com.novelah.net.request.SaveAndroidRunEnvironmentRequest;
import com.novelah.net.request.SaveBookRewardReq;
import com.novelah.net.request.SaveChannelOriginalInfoRequest;
import com.novelah.net.request.SaveChapterQuestionAnswerReq;
import com.novelah.net.request.SaveChapterQuestionDoubleReq;
import com.novelah.net.request.SaveDaBfFlowNumRequest;
import com.novelah.net.request.SaveIncentiveVideoRewardRequest;
import com.novelah.net.request.SaveInterGrityErrorRequest;
import com.novelah.net.request.SaveLoginExceptionReq;
import com.novelah.net.request.SaveMaxAdvertisingValueReq;
import com.novelah.net.request.SaveNovelCommentReq;
import com.novelah.net.request.SaveNovelShareRecordReq;
import com.novelah.net.request.SaveNovelTranslateScoreReq;
import com.novelah.net.request.SaveOfferwallOperateInfoReq;
import com.novelah.net.request.SavePangelAdvertisingValueReq;
import com.novelah.net.request.SaveReadRecordReq;
import com.novelah.net.request.SaveShareInfoReq;
import com.novelah.net.request.SaveTopOnAdvertisingValueReq;
import com.novelah.net.request.SaveUserNovelLanguageReq;
import com.novelah.net.request.SaveUserParagraphCorrectionReq;
import com.novelah.net.request.SaveUserVoteCorrectionReq;
import com.novelah.net.request.SaveUserVoteOriginalReq;
import com.novelah.net.request.SaveWatchHistoryReq;
import com.novelah.net.request.SaveWatchResolutionReq;
import com.novelah.net.request.SendParagraphCommentReq;
import com.novelah.net.request.ShowOpenScreenAdvRequest;
import com.novelah.net.request.SignInListRequest;
import com.novelah.net.request.SignInSuccessfullyRequest;
import com.novelah.net.request.SubscribeCouponsReq;
import com.novelah.net.request.SubscriptionSwitchReq;
import com.novelah.net.request.SynthesisCardRequest;
import com.novelah.net.request.TopSearchedNovelsReq;
import com.novelah.net.request.UnlockShortSeriesReq;
import com.novelah.net.request.UpdateMessageReadReq;
import com.novelah.net.request.UpdateNoticeIsReadReq;
import com.novelah.net.request.UpdateUserGooglePushTokenReq;
import com.novelah.net.request.VoteCooldownStartReq;
import com.novelah.net.request.VotePopupInfoReq;
import com.novelah.net.request.VoteSubmitReq;
import com.novelah.net.request.getNovelCommendListWithMeReq;
import com.novelah.net.response.AnswerResponse;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.net.response.Author;
import com.novelah.net.response.AuthorContent;
import com.novelah.net.response.AuthorFollow;
import com.novelah.net.response.AvailableCountry;
import com.novelah.net.response.BookTagResp;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChapterListResp;
import com.novelah.net.response.ChatAccessResp;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.CheckVesionAppsoResp;
import com.novelah.net.response.CommentListResp;
import com.novelah.net.response.ConsumeCouponResponse;
import com.novelah.net.response.CountAllTaskCardResp;
import com.novelah.net.response.CouponRewardsMessageResp;
import com.novelah.net.response.DailyTaskBillionPointsClockInResp;
import com.novelah.net.response.DailyTaskBillionPointsDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsHistoryDetailListResp;
import com.novelah.net.response.DailyTaskBillionPointsHistoryJoinListResp;
import com.novelah.net.response.DailyTaskBillionPointsInvestPointListResp;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsMyDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.net.response.DailyTaskBillionPointsScrollInfoResp;
import com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp;
import com.novelah.net.response.DailyTaskReservationDetailResp;
import com.novelah.net.response.DailyTaskReservationReceiveRewardResp;
import com.novelah.net.response.DailyTaskReservationScrollInfoResp;
import com.novelah.net.response.DescriptionEventResp;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.EditUserPhotoOSSResp;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.net.response.GetArticleShareUrlResponse;
import com.novelah.net.response.GetBookTypeTopListResp;
import com.novelah.net.response.GetConfigurationBean;
import com.novelah.net.response.GetEarnPointsRewardResp;
import com.novelah.net.response.GetFindInitInformationResp;
import com.novelah.net.response.GetFindNewestNovelListResp;
import com.novelah.net.response.GetFindRecommendAuthorListResp;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetHomePageTaskInfoResp;
import com.novelah.net.response.GetHomePageTaskListResp;
import com.novelah.net.response.GetLackCardNameListResp;
import com.novelah.net.response.GetLanguageListResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetMyApprenticeNumResponse;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.net.response.GetNovelCatalogListResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetNovelParagraphCommentListResp;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
import com.novelah.net.response.GetNovelRelatedPlayletsResp;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.net.response.GetOwnWallTaskInfoResp;
import com.novelah.net.response.GetPlayIntegrityNonceResponse;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.net.response.GetShowChatConfigResp;
import com.novelah.net.response.GetTaskCardContentResp;
import com.novelah.net.response.GetUserCorrectionRewardConfigResp;
import com.novelah.net.response.GetUserFavoriteAuthorsResp;
import com.novelah.net.response.GetUserFavoriteNovelsResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.GetUserIsRewardWaitReceiveResp;
import com.novelah.net.response.GetUserParagraphCorrectionListResp;
import com.novelah.net.response.GuessLikeNovelsRespParent;
import com.novelah.net.response.GuessLikeResp;
import com.novelah.net.response.HomeRankingListResp;
import com.novelah.net.response.HomepageCouponPopupResp;
import com.novelah.net.response.HotComment;
import com.novelah.net.response.LuckyAdRewardAmountResp;
import com.novelah.net.response.MessageDotRedResp;
import com.novelah.net.response.MessageListResponse;
import com.novelah.net.response.MyReadHistoryBean;
import com.novelah.net.response.NoticePageListRes;
import com.novelah.net.response.NoticePageListResponse;
import com.novelah.net.response.NovelCommentListWithMeResp;
import com.novelah.net.response.NovelDetailCommentsResp;
import com.novelah.net.response.NovelRankingListResp;
import com.novelah.net.response.NovelRankingMemberResp;
import com.novelah.net.response.OpenScreenAdvResponse;
import com.novelah.net.response.PangelAdConfigResp;
import com.novelah.net.response.PlayletInfo;
import com.novelah.net.response.PointsConfiguration;
import com.novelah.net.response.PointsRatioResp;
import com.novelah.net.response.QueryBubbleResp;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import com.novelah.net.response.QueryHeChengTaskDetailResp;
import com.novelah.net.response.QueryPrivacyUpdateRes;
import com.novelah.net.response.QueryTaskCardListResp;
import com.novelah.net.response.QueryTaskCardNumResponse;
import com.novelah.net.response.QueryTaskCardRecordReceivedResp;
import com.novelah.net.response.RandomPlayletListResp;
import com.novelah.net.response.ReadPageAdFreeResp;
import com.novelah.net.response.ReceiveEarnPointRewardResp;
import com.novelah.net.response.RecommendPageResp;
import com.novelah.net.response.RecommendedListBottomResp;
import com.novelah.net.response.ResponseForChapterBean;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.SignInListResponse;
import com.novelah.net.response.SignInSuccessfullyResponse;
import com.novelah.net.response.SubscribeCouponsResp;
import com.novelah.net.response.SynthesisCardResp;
import com.novelah.net.response.TopSearchedNovelsResp;
import com.novelah.net.response.UploadCommentResp;
import com.novelah.net.response.VotePopupInfoResp;
import com.novelah.net.response.VoteResponse;
import com.novelah.page.myComment.entity.DeleteBookCommentRequest;
import com.novelah.page.myComment.entity.DeleteNovelParagraphCommentRequest;
import com.novelah.page.myComment.entity.GetMyChapterCommendsReq;
import com.novelah.page.myComment.entity.GetMyNovelCommendListReq;
import com.novelah.page.myComment.entity.MyChapterComment;
import com.novelah.page.myComment.entity.MyNovelComment;
import com.novelah.page.myComment.entity.UpdateCommendZanRequest;
import com.novelah.page.myComment.entity.UpdateNovelParagraphCommentZanStateRequest;
import com.novelah.page.pay.entity.CheckInAppPurchaseRequest;
import com.novelah.page.pay.entity.ConsumeCouponRequest;
import com.novelah.page.pay.entity.ReportAppPurchaseRequest;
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
import com.novelah.page.search.entity.DelHistoryRequest;
import com.novelah.page.search.entity.QueryHistoryRequest;
import com.novelah.page.search.entity.QueryHistoryResponse;
import com.novelah.page.search.entity.QueryNovelTagRequest;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.novelah.page.search.entity.QuerySearchRequest;
import com.novelah.page.search.entity.QuerySearchResponse;
import com.novelah.page.task.net.ChatAccessRequest;
import com.novelah.page.task.net.ChatAccessResponse;
import com.novelah.page.task.net.ClosePopupOperateRequest;
import com.novelah.page.task.net.ConfirmOptinListResponse;
import com.novelah.page.task.net.ConfirmOptinRequest;
import com.novelah.page.task.net.FindBannerListRequest;
import com.novelah.page.task.net.FindBannerListResponse;
import com.novelah.page.task.net.GetAppPopupListRequest;
import com.novelah.page.task.net.GetAppTaskStateRequest;
import com.novelah.page.task.net.GetIncentiveGoldReq;
import com.novelah.page.task.net.GetIncentiveGoldResp;
import com.novelah.page.task.net.IsJoinReadChallengeTaskReq;
import com.novelah.page.task.net.IsJoinReadChallengeTaskResp;
import com.novelah.page.task.net.JoinReadChallengeReq;
import com.novelah.page.task.net.JoinReadChallengeResp;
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
import com.ruite.ad.AdListPositionResponse;
import com.ruite.ad.GetAdResourceResponse;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.brandsafety.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000¼\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\b\u0001\u0010\t\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\n2\b\b\u0001\u0010\u000f\u001a\u00020\u0011H§@¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000b0\n2\b\b\u0001\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\b\b\u0001\u0010\u001a\u001a\u00020\u001bH§@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010\u001f\u001a\u00020 H§@¢\u0006\u0002\u0010!J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\n2\b\b\u0001\u0010$\u001a\u00020%H§@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\n2\b\b\u0001\u0010)\u001a\u00020*H§@¢\u0006\u0002\u0010+J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010-\u001a\u00020.H§@¢\u0006\u0002\u0010/J\u001e\u00100\u001a\b\u0012\u0004\u0012\u0002010\n2\b\b\u0001\u00102\u001a\u000203H§@¢\u0006\u0002\u00104J\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002010\n2\b\b\u0001\u00106\u001a\u000207H§@¢\u0006\u0002\u00108J$\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\n2\b\b\u0001\u0010:\u001a\u00020;H§@¢\u0006\u0002\u0010<J$\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u000b0\n2\b\b\u0001\u0010:\u001a\u00020?H§@¢\u0006\u0002\u0010@J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\n2\b\b\u0001\u0010:\u001a\u00020CH§@¢\u0006\u0002\u0010DJ$\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0\u000b0\n2\b\b\u0001\u0010$\u001a\u00020GH§@¢\u0006\u0002\u0010HJ\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010J\u001a\u00020KH§@¢\u0006\u0002\u0010LJ\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010J\u001a\u00020NH§@¢\u0006\u0002\u0010OJ$\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u000b0\n2\b\b\u0001\u0010R\u001a\u00020SH§@¢\u0006\u0002\u0010TJ\u001e\u0010U\u001a\b\u0012\u0004\u0012\u0002010\n2\b\b\u0001\u00102\u001a\u00020VH§@¢\u0006\u0002\u0010WJ\u001e\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010Y\u001a\u00020ZH§@¢\u0006\u0002\u0010[J\u001e\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0001\u0010\\\u001a\u00020]H§@¢\u0006\u0002\u0010^J\u001e\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010`\u001a\u00020aH§@¢\u0006\u0002\u0010bJ\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010d\u001a\u00020eH§@¢\u0006\u0002\u0010fJ\u001e\u0010g\u001a\b\u0012\u0004\u0012\u00020h0\n2\b\b\u0001\u0010:\u001a\u00020iH§@¢\u0006\u0002\u0010jJ\u001e\u0010k\u001a\b\u0012\u0004\u0012\u00020l0\n2\b\b\u0001\u0010:\u001a\u00020mH§@¢\u0006\u0002\u0010nJ\u001e\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010:\u001a\u00020pH§@¢\u0006\u0002\u0010qJ$\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0\u000b0\n2\b\b\u0001\u0010:\u001a\u00020tH§@¢\u0006\u0002\u0010uJ\u001e\u0010v\u001a\b\u0012\u0004\u0012\u00020w0\n2\b\b\u0001\u0010:\u001a\u00020xH§@¢\u0006\u0002\u0010yJ\u001e\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\b\b\u0001\u0010:\u001a\u00020{H§@¢\u0006\u0002\u0010|J\u001f\u0010}\u001a\b\u0012\u0004\u0012\u00020~0\n2\b\b\u0001\u0010:\u001a\u00020\u007fH§@¢\u0006\u0003\u0010\u0080\u0001J\"\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0083\u0001H§@¢\u0006\u0003\u0010\u0084\u0001J\"\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0087\u0001H§@¢\u0006\u0003\u0010\u0088\u0001J(\u0010\u0089\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008a\u00010\u000b0\n2\t\b\u0001\u0010:\u001a\u00030\u008b\u0001H§@¢\u0006\u0003\u0010\u008c\u0001J\"\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u008f\u0001H§@¢\u0006\u0003\u0010\u0090\u0001J\"\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0093\u0001H§@¢\u0006\u0003\u0010\u0094\u0001J\"\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0097\u0001H§@¢\u0006\u0003\u0010\u0098\u0001J\"\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009b\u0001H§@¢\u0006\u0003\u0010\u009c\u0001J)\u0010\u009d\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u00010\n2\t\b\u0001\u0010:\u001a\u00030 \u0001H§@¢\u0006\u0003\u0010¡\u0001J!\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030£\u0001H§@¢\u0006\u0003\u0010¤\u0001J!\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030¦\u0001H§@¢\u0006\u0003\u0010§\u0001J\"\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030©\u00010\n2\t\b\u0001\u0010:\u001a\u00030ª\u0001H§@¢\u0006\u0003\u0010«\u0001J\"\u0010¬\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00010\n2\t\b\u0001\u0010:\u001a\u00030®\u0001H§@¢\u0006\u0003\u0010¯\u0001J!\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030±\u0001H§@¢\u0006\u0003\u0010²\u0001J!\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030´\u0001H§@¢\u0006\u0003\u0010µ\u0001J!\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030·\u0001H§@¢\u0006\u0003\u0010¸\u0001J\"\u0010¹\u0001\u001a\t\u0012\u0005\u0012\u00030º\u00010\n2\t\b\u0001\u0010:\u001a\u00030»\u0001H§@¢\u0006\u0003\u0010¼\u0001J\"\u0010½\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010\n2\t\b\u0001\u0010:\u001a\u00030¿\u0001H§@¢\u0006\u0003\u0010À\u0001J\"\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030Â\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ã\u0001H§@¢\u0006\u0003\u0010Ä\u0001J\"\u0010Å\u0001\u001a\t\u0012\u0005\u0012\u00030Æ\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ç\u0001H§@¢\u0006\u0003\u0010È\u0001J\"\u0010É\u0001\u001a\t\u0012\u0005\u0012\u00030Ê\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ë\u0001H§@¢\u0006\u0003\u0010Ì\u0001J!\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Î\u0001H§@¢\u0006\u0003\u0010Ï\u0001J\"\u0010Ð\u0001\u001a\t\u0012\u0005\u0012\u00030Ñ\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ò\u0001H§@¢\u0006\u0003\u0010Ó\u0001J\"\u0010Ô\u0001\u001a\t\u0012\u0005\u0012\u00030Õ\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ö\u0001H§@¢\u0006\u0003\u0010×\u0001J\"\u0010Ø\u0001\u001a\t\u0012\u0005\u0012\u00030Ù\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ú\u0001H§@¢\u0006\u0003\u0010Û\u0001J!\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ý\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\"\u0010ß\u0001\u001a\t\u0012\u0005\u0012\u00030à\u00010\n2\t\b\u0001\u0010:\u001a\u00030á\u0001H§@¢\u0006\u0003\u0010â\u0001J\"\u0010ã\u0001\u001a\t\u0012\u0005\u0012\u00030ä\u00010\n2\t\b\u0001\u0010:\u001a\u00030å\u0001H§@¢\u0006\u0003\u0010æ\u0001J\"\u0010ç\u0001\u001a\t\u0012\u0005\u0012\u00030è\u00010\n2\t\b\u0001\u0010:\u001a\u00030é\u0001H§@¢\u0006\u0003\u0010ê\u0001J'\u0010ë\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030ì\u00010\u009e\u00010\n2\b\b\u0001\u0010:\u001a\u00020?H§@¢\u0006\u0002\u0010@J!\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030î\u0001H§@¢\u0006\u0003\u0010ï\u0001J)\u0010ð\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030ñ\u00010\u009e\u00010\n2\t\b\u0001\u0010:\u001a\u00030ò\u0001H§@¢\u0006\u0003\u0010ó\u0001J!\u0010ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030õ\u0001H§@¢\u0006\u0003\u0010ö\u0001J!\u0010÷\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030ø\u0001H§@¢\u0006\u0003\u0010ù\u0001J!\u0010ú\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030û\u0001H§@¢\u0006\u0003\u0010ü\u0001J!\u0010ý\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030þ\u0001H§@¢\u0006\u0003\u0010ÿ\u0001J\"\u0010\u0080\u0002\u001a\t\u0012\u0005\u0012\u00030\u0081\u00020\n2\t\b\u0001\u0010:\u001a\u00030\u0082\u0002H§@¢\u0006\u0003\u0010\u0083\u0002J\"\u0010\u0084\u0002\u001a\t\u0012\u0005\u0012\u00030\u0085\u00020\n2\t\b\u0001\u0010:\u001a\u00030\u0086\u0002H§@¢\u0006\u0003\u0010\u0087\u0002J\u001c\u0010\u0088\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010:\u001a\u00030\u008a\u0002H§@¢\u0006\u0003\u0010\u008b\u0002J!\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u008d\u0002H§@¢\u0006\u0003\u0010\u008e\u0002J!\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0090\u0002H§@¢\u0006\u0003\u0010\u0091\u0002J\"\u0010\u0092\u0002\u001a\t\u0012\u0005\u0012\u00030\u0093\u00020\n2\t\b\u0001\u0010:\u001a\u00030\u0094\u0002H§@¢\u0006\u0003\u0010\u0095\u0002J\"\u0010\u0096\u0002\u001a\t\u0012\u0005\u0012\u00030\u0097\u00020\n2\t\b\u0001\u0010:\u001a\u00030\u0098\u0002H§@¢\u0006\u0003\u0010\u0099\u0002J!\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009b\u0002H§@¢\u0006\u0003\u0010\u009c\u0002J!\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009e\u0002H§@¢\u0006\u0003\u0010\u009f\u0002J!\u0010 \u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¡\u0002H§@¢\u0006\u0003\u0010¢\u0002J\"\u0010£\u0002\u001a\t\u0012\u0005\u0012\u00030¤\u00020\n2\t\b\u0001\u0010:\u001a\u00030¥\u0002H§@¢\u0006\u0003\u0010¦\u0002J\"\u0010§\u0002\u001a\t\u0012\u0005\u0012\u00030¨\u00020\n2\t\b\u0001\u0010:\u001a\u00030©\u0002H§@¢\u0006\u0003\u0010ª\u0002J!\u0010«\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¬\u0002H§@¢\u0006\u0003\u0010\u00ad\u0002J!\u0010®\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¯\u0002H§@¢\u0006\u0003\u0010°\u0002J!\u0010±\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030²\u0002H§@¢\u0006\u0003\u0010³\u0002J!\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030µ\u0002H§@¢\u0006\u0003\u0010¶\u0002J\u001c\u0010·\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010:\u001a\u00030¸\u0002H§@¢\u0006\u0003\u0010¹\u0002J\u001c\u0010º\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010:\u001a\u00030»\u0002H§@¢\u0006\u0003\u0010¼\u0002J\"\u0010½\u0002\u001a\t\u0012\u0005\u0012\u00030¾\u00020\n2\t\b\u0001\u0010:\u001a\u00030¿\u0002H§@¢\u0006\u0003\u0010À\u0002J\"\u0010Á\u0002\u001a\t\u0012\u0005\u0012\u00030Â\u00020\n2\t\b\u0001\u0010:\u001a\u00030Ã\u0002H§@¢\u0006\u0003\u0010Ä\u0002J!\u0010Å\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030Æ\u0002H§@¢\u0006\u0003\u0010Ç\u0002J!\u0010È\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030É\u0002H§@¢\u0006\u0003\u0010Ê\u0002J!\u0010Ë\u0002\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ì\u0002H§@¢\u0006\u0003\u0010Í\u0002J!\u0010Î\u0002\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ï\u0002H§@¢\u0006\u0003\u0010Ð\u0002J\"\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030Ò\u00020\n2\t\b\u0001\u0010:\u001a\u00030Ó\u0002H§@¢\u0006\u0003\u0010Ô\u0002J\u001c\u0010Õ\u0002\u001a\u00030\u0089\u00022\t\b\u0001\u0010:\u001a\u00030Ö\u0002H§@¢\u0006\u0003\u0010×\u0002J\"\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u00020\n2\t\b\u0001\u0010:\u001a\u00030Ú\u0002H§@¢\u0006\u0003\u0010Û\u0002J\"\u0010Ü\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u00020\n2\t\b\u0001\u0010:\u001a\u00030Ý\u0002H§@¢\u0006\u0003\u0010Þ\u0002J(\u0010ß\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030à\u00020\u000b0\n2\t\b\u0001\u0010:\u001a\u00030á\u0002H§@¢\u0006\u0003\u0010â\u0002J\"\u0010ã\u0002\u001a\t\u0012\u0005\u0012\u00030ä\u00020\n2\t\b\u0001\u0010:\u001a\u00030å\u0002H§@¢\u0006\u0003\u0010æ\u0002J!\u0010ç\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030è\u0002H§@¢\u0006\u0003\u0010é\u0002J!\u0010ê\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ë\u0002H§@¢\u0006\u0003\u0010ì\u0002J!\u0010í\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030î\u0002H§@¢\u0006\u0003\u0010ï\u0002J\"\u0010ð\u0002\u001a\t\u0012\u0005\u0012\u00030ñ\u00020\n2\t\b\u0001\u0010:\u001a\u00030ò\u0002H§@¢\u0006\u0003\u0010ó\u0002J!\u0010ô\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030õ\u0002H§@¢\u0006\u0003\u0010ö\u0002J\"\u0010÷\u0002\u001a\t\u0012\u0005\u0012\u00030ø\u00020\n2\t\b\u0001\u0010:\u001a\u00030ù\u0002H§@¢\u0006\u0003\u0010ú\u0002J\"\u0010û\u0002\u001a\t\u0012\u0005\u0012\u00030ü\u00020\n2\t\b\u0001\u0010:\u001a\u00030ý\u0002H§@¢\u0006\u0003\u0010þ\u0002J\"\u0010ÿ\u0002\u001a\t\u0012\u0005\u0012\u00030\u0080\u00030\n2\t\b\u0001\u0010:\u001a\u00030\u0081\u0003H§@¢\u0006\u0003\u0010\u0082\u0003J!\u0010\u0083\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0084\u0003H§@¢\u0006\u0003\u0010\u0085\u0003J!\u0010\u0086\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0087\u0003H§@¢\u0006\u0003\u0010\u0088\u0003J)\u0010\u0089\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008a\u00030\u009e\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u008b\u0003H§@¢\u0006\u0003\u0010\u008c\u0003J!\u0010\u008d\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u008e\u0003H§@¢\u0006\u0003\u0010\u008f\u0003J\"\u0010\u0090\u0003\u001a\t\u0012\u0005\u0012\u00030\u0091\u00030\n2\t\b\u0001\u0010:\u001a\u00030\u0092\u0003H§@¢\u0006\u0003\u0010\u0093\u0003J\"\u0010\u0094\u0003\u001a\t\u0012\u0005\u0012\u00030\u0095\u00030\n2\t\b\u0001\u0010:\u001a\u00030\u0096\u0003H§@¢\u0006\u0003\u0010\u0097\u0003J\"\u0010\u0098\u0003\u001a\t\u0012\u0005\u0012\u00030\u0099\u00030\n2\t\b\u0001\u0010:\u001a\u00030\u009a\u0003H§@¢\u0006\u0003\u0010\u009b\u0003J!\u0010\u009c\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009d\u0003H§@¢\u0006\u0003\u0010\u009e\u0003J\"\u0010\u009f\u0003\u001a\t\u0012\u0005\u0012\u00030 \u00030\n2\t\b\u0001\u0010:\u001a\u00030¡\u0003H§@¢\u0006\u0003\u0010¢\u0003J!\u0010£\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¤\u0003H§@¢\u0006\u0003\u0010¥\u0003J!\u0010¦\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030§\u0003H§@¢\u0006\u0003\u0010¨\u0003J\"\u0010©\u0003\u001a\t\u0012\u0005\u0012\u00030ª\u00030\n2\t\b\u0001\u0010:\u001a\u00030«\u0003H§@¢\u0006\u0003\u0010¬\u0003J\"\u0010\u00ad\u0003\u001a\t\u0012\u0005\u0012\u00030®\u00030\n2\t\b\u0001\u0010:\u001a\u00030¯\u0003H§@¢\u0006\u0003\u0010°\u0003J!\u0010±\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030²\u0003H§@¢\u0006\u0003\u0010³\u0003J!\u0010´\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030µ\u0003H§@¢\u0006\u0003\u0010¶\u0003J'\u0010·\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0\u000b0\n2\t\b\u0001\u0010:\u001a\u00030¸\u0003H§@¢\u0006\u0003\u0010¹\u0003J\"\u0010º\u0003\u001a\t\u0012\u0005\u0012\u00030»\u00030\n2\t\b\u0001\u0010:\u001a\u00030¼\u0003H§@¢\u0006\u0003\u0010½\u0003J\"\u0010¾\u0003\u001a\t\u0012\u0005\u0012\u00030¿\u00030\n2\t\b\u0001\u0010:\u001a\u00030À\u0003H§@¢\u0006\u0003\u0010Á\u0003J\"\u0010Â\u0003\u001a\t\u0012\u0005\u0012\u00030Ã\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ä\u0003H§@¢\u0006\u0003\u0010Å\u0003J\"\u0010Æ\u0003\u001a\t\u0012\u0005\u0012\u00030Ç\u00030\n2\t\b\u0001\u0010:\u001a\u00030È\u0003H§@¢\u0006\u0003\u0010É\u0003J\"\u0010Ê\u0003\u001a\t\u0012\u0005\u0012\u00030Ë\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ì\u0003H§@¢\u0006\u0003\u0010Í\u0003J\"\u0010Î\u0003\u001a\t\u0012\u0005\u0012\u00030Ï\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ð\u0003H§@¢\u0006\u0003\u0010Ñ\u0003J\"\u0010Ò\u0003\u001a\t\u0012\u0005\u0012\u00030Ó\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ô\u0003H§@¢\u0006\u0003\u0010Õ\u0003J\"\u0010Ö\u0003\u001a\t\u0012\u0005\u0012\u00030×\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ø\u0003H§@¢\u0006\u0003\u0010Ù\u0003J\"\u0010Ú\u0003\u001a\t\u0012\u0005\u0012\u00030Û\u00030\n2\t\b\u0001\u0010:\u001a\u00030Ü\u0003H§@¢\u0006\u0003\u0010Ý\u0003J\"\u0010ð\u0002\u001a\t\u0012\u0005\u0012\u00030ñ\u00020\n2\t\b\u0001\u0010:\u001a\u00030Þ\u0003H§@¢\u0006\u0003\u0010ß\u0003J!\u0010à\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030á\u0003H§@¢\u0006\u0003\u0010â\u0003J!\u0010ã\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ä\u0003H§@¢\u0006\u0003\u0010å\u0003J\"\u0010æ\u0003\u001a\t\u0012\u0005\u0012\u00030ç\u00030\n2\t\b\u0001\u0010:\u001a\u00030è\u0003H§@¢\u0006\u0003\u0010é\u0003J\"\u0010ê\u0003\u001a\t\u0012\u0005\u0012\u00030ë\u00030\n2\t\b\u0001\u0010:\u001a\u00030ì\u0003H§@¢\u0006\u0003\u0010í\u0003J)\u0010î\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030ï\u00030\u009e\u00010\n2\t\b\u0001\u0010:\u001a\u00030ð\u0003H§@¢\u0006\u0003\u0010ñ\u0003J\"\u0010ò\u0003\u001a\t\u0012\u0005\u0012\u00030ó\u00030\n2\t\b\u0001\u0010:\u001a\u00030ô\u0003H§@¢\u0006\u0003\u0010õ\u0003J\"\u0010ö\u0003\u001a\t\u0012\u0005\u0012\u00030÷\u00030\n2\t\b\u0001\u0010:\u001a\u00030ø\u0003H§@¢\u0006\u0003\u0010ù\u0003J\"\u0010ú\u0003\u001a\t\u0012\u0005\u0012\u00030û\u00030\n2\t\b\u0001\u0010:\u001a\u00030ü\u0003H§@¢\u0006\u0003\u0010ý\u0003J\"\u0010þ\u0003\u001a\t\u0012\u0005\u0012\u00030ÿ\u00030\n2\t\b\u0001\u0010:\u001a\u00030\u0080\u0004H§@¢\u0006\u0003\u0010\u0081\u0004J\"\u0010\u0082\u0004\u001a\t\u0012\u0005\u0012\u00030\u0083\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u0084\u0004H§@¢\u0006\u0003\u0010\u0085\u0004J!\u0010\u0086\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0087\u0004H§@¢\u0006\u0003\u0010\u0088\u0004J!\u0010\u0089\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u008a\u0004H§@¢\u0006\u0003\u0010\u008b\u0004J\"\u0010\u008c\u0004\u001a\t\u0012\u0005\u0012\u00030\u008d\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u008e\u0004H§@¢\u0006\u0003\u0010\u008f\u0004J\"\u0010\u0090\u0004\u001a\t\u0012\u0005\u0012\u00030\u0091\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u0092\u0004H§@¢\u0006\u0003\u0010\u0093\u0004J\"\u0010\u0094\u0004\u001a\t\u0012\u0005\u0012\u00030\u0095\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u0096\u0004H§@¢\u0006\u0003\u0010\u0097\u0004J\"\u0010\u0098\u0004\u001a\t\u0012\u0005\u0012\u00030\u0099\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u009a\u0004H§@¢\u0006\u0003\u0010\u009b\u0004J\"\u0010\u009c\u0004\u001a\t\u0012\u0005\u0012\u00030\u0099\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u009d\u0004H§@¢\u0006\u0003\u0010\u009e\u0004J\"\u0010\u009f\u0004\u001a\t\u0012\u0005\u0012\u00030 \u00040\n2\t\b\u0001\u0010:\u001a\u00030¡\u0004H§@¢\u0006\u0003\u0010¢\u0004J!\u0010£\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¤\u0004H§@¢\u0006\u0003\u0010¥\u0004J\"\u0010¦\u0004\u001a\t\u0012\u0005\u0012\u00030§\u00040\n2\t\b\u0001\u0010:\u001a\u00030¨\u0004H§@¢\u0006\u0003\u0010©\u0004J\"\u0010ª\u0004\u001a\t\u0012\u0005\u0012\u00030«\u00040\n2\t\b\u0001\u0010:\u001a\u00030¬\u0004H§@¢\u0006\u0003\u0010\u00ad\u0004J!\u0010®\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030¯\u0004H§@¢\u0006\u0003\u0010°\u0004J!\u0010±\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030²\u0004H§@¢\u0006\u0003\u0010³\u0004J\"\u0010´\u0004\u001a\t\u0012\u0005\u0012\u00030Ê\u00010\n2\t\b\u0001\u0010:\u001a\u00030µ\u0004H§@¢\u0006\u0003\u0010¶\u0004J\"\u0010·\u0004\u001a\t\u0012\u0005\u0012\u00030¸\u00040\n2\t\b\u0001\u0010:\u001a\u00030¹\u0004H§@¢\u0006\u0003\u0010º\u0004J!\u0010»\u0004\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030¼\u0004H§@¢\u0006\u0003\u0010½\u0004J\"\u0010¾\u0004\u001a\t\u0012\u0005\u0012\u00030¿\u00040\n2\t\b\u0001\u0010:\u001a\u00030À\u0004H§@¢\u0006\u0003\u0010Á\u0004J\"\u0010Â\u0004\u001a\t\u0012\u0005\u0012\u00030Ã\u00040\n2\t\b\u0001\u0010:\u001a\u00030Ä\u0004H§@¢\u0006\u0003\u0010Å\u0004J\"\u0010Æ\u0004\u001a\t\u0012\u0005\u0012\u00030Ç\u00040\n2\t\b\u0001\u0010:\u001a\u00030È\u0004H§@¢\u0006\u0003\u0010É\u0004J!\u0010Ê\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ë\u0004H§@¢\u0006\u0003\u0010Ì\u0004J\"\u0010Í\u0004\u001a\t\u0012\u0005\u0012\u00030Î\u00040\n2\t\b\u0001\u0010:\u001a\u00030Ï\u0004H§@¢\u0006\u0003\u0010Ð\u0004J\"\u0010Ñ\u0004\u001a\t\u0012\u0005\u0012\u00030Ò\u00040\n2\t\b\u0001\u0010:\u001a\u00030Ó\u0004H§@¢\u0006\u0003\u0010Ô\u0004J\"\u0010Õ\u0004\u001a\t\u0012\u0005\u0012\u00030Ö\u00040\n2\t\b\u0001\u0010:\u001a\u00030×\u0004H§@¢\u0006\u0003\u0010Ø\u0004J$\u0010Ù\u0004\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Ú\u00040\n2\t\b\u0001\u0010:\u001a\u00030Û\u0004H§@¢\u0006\u0003\u0010Ü\u0004J$\u0010Ý\u0004\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Þ\u00040\n2\t\b\u0001\u0010:\u001a\u00030ß\u0004H§@¢\u0006\u0003\u0010à\u0004J\"\u0010á\u0004\u001a\t\u0012\u0005\u0012\u00030â\u00040\n2\t\b\u0001\u0010:\u001a\u00030ã\u0004H§@¢\u0006\u0003\u0010ä\u0004J\"\u0010å\u0004\u001a\t\u0012\u0005\u0012\u00030æ\u00040\n2\t\b\u0001\u0010:\u001a\u00030ç\u0004H§@¢\u0006\u0003\u0010è\u0004J\"\u0010é\u0004\u001a\t\u0012\u0005\u0012\u00030ê\u00040\n2\t\b\u0001\u0010:\u001a\u00030ë\u0004H§@¢\u0006\u0003\u0010ì\u0004J\"\u0010í\u0004\u001a\t\u0012\u0005\u0012\u00030î\u00040\n2\t\b\u0001\u0010:\u001a\u00030ï\u0004H§@¢\u0006\u0003\u0010ð\u0004J!\u0010ñ\u0004\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030ò\u0004H§@¢\u0006\u0003\u0010ó\u0004J!\u0010ô\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030õ\u0004H§@¢\u0006\u0003\u0010ö\u0004J\"\u0010÷\u0004\u001a\t\u0012\u0005\u0012\u00030ø\u00040\n2\t\b\u0001\u0010:\u001a\u00030ù\u0004H§@¢\u0006\u0003\u0010ú\u0004J!\u0010û\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ü\u0004H§@¢\u0006\u0003\u0010ý\u0004J\"\u0010þ\u0004\u001a\t\u0012\u0005\u0012\u00030ÿ\u00040\n2\t\b\u0001\u0010:\u001a\u00030\u0080\u0005H§@¢\u0006\u0003\u0010\u0081\u0005J\"\u0010\u0082\u0005\u001a\t\u0012\u0005\u0012\u00030\u0083\u00050\n2\t\b\u0001\u0010:\u001a\u00030\u0084\u0005H§@¢\u0006\u0003\u0010\u0085\u0005J\"\u0010\u0086\u0005\u001a\t\u0012\u0005\u0012\u00030\u0087\u00050\n2\t\b\u0001\u0010:\u001a\u00030\u0088\u0005H§@¢\u0006\u0003\u0010\u0089\u0005J\"\u0010\u008a\u0005\u001a\t\u0012\u0005\u0012\u00030\u008b\u00050\n2\t\b\u0001\u0010:\u001a\u00030\u008c\u0005H§@¢\u0006\u0003\u0010\u008d\u0005J)\u0010\u008e\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008f\u00050\u009e\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0090\u0005H§@¢\u0006\u0003\u0010\u0091\u0005J!\u0010\u0092\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0093\u0005H§@¢\u0006\u0003\u0010\u0094\u0005J!\u0010\u0095\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0096\u0005H§@¢\u0006\u0003\u0010\u0097\u0005J!\u0010\u0098\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0099\u0005H§@¢\u0006\u0003\u0010\u009a\u0005J!\u0010\u009b\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009c\u0005H§@¢\u0006\u0003\u0010\u009d\u0005J!\u0010\u009e\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u009f\u0005H§@¢\u0006\u0003\u0010 \u0005J\"\u0010¡\u0005\u001a\t\u0012\u0005\u0012\u00030¢\u00050\n2\t\b\u0001\u0010:\u001a\u00030£\u0005H§@¢\u0006\u0003\u0010¤\u0005J\"\u0010¥\u0005\u001a\t\u0012\u0005\u0012\u00030¦\u00050\n2\t\b\u0001\u0010:\u001a\u00030§\u0005H§@¢\u0006\u0003\u0010¨\u0005J\"\u0010©\u0005\u001a\t\u0012\u0005\u0012\u00030¦\u00050\n2\t\b\u0001\u0010:\u001a\u00030ª\u0005H§@¢\u0006\u0003\u0010«\u0005J\"\u0010¬\u0005\u001a\t\u0012\u0005\u0012\u00030¦\u00050\n2\t\b\u0001\u0010:\u001a\u00030\u00ad\u0005H§@¢\u0006\u0003\u0010®\u0005J\"\u0010¯\u0005\u001a\t\u0012\u0005\u0012\u00030°\u00050\n2\t\b\u0001\u0010:\u001a\u00030±\u0005H§@¢\u0006\u0003\u0010²\u0005J\"\u0010³\u0005\u001a\t\u0012\u0005\u0012\u00030´\u00050\n2\t\b\u0001\u0010:\u001a\u00030µ\u0005H§@¢\u0006\u0003\u0010¶\u0005J!\u0010·\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030¸\u0005H§@¢\u0006\u0003\u0010¹\u0005J\"\u0010º\u0005\u001a\t\u0012\u0005\u0012\u00030¦\u00050\n2\t\b\u0001\u0010:\u001a\u00030»\u0005H§@¢\u0006\u0003\u0010¼\u0005J\"\u0010½\u0005\u001a\t\u0012\u0005\u0012\u00030¾\u00050\n2\t\b\u0001\u0010:\u001a\u00030¿\u0005H§@¢\u0006\u0003\u0010À\u0005J\"\u0010Á\u0005\u001a\t\u0012\u0005\u0012\u00030Â\u00050\n2\t\b\u0001\u0010:\u001a\u00030Ã\u0005H§@¢\u0006\u0003\u0010Ä\u0005J\"\u0010ê\u0003\u001a\t\u0012\u0005\u0012\u00030Å\u00050\n2\t\b\u0001\u0010:\u001a\u00030Æ\u0005H§@¢\u0006\u0003\u0010Ç\u0005J!\u0010È\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030É\u0005H§@¢\u0006\u0003\u0010Ê\u0005J!\u0010Ë\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ì\u0005H§@¢\u0006\u0003\u0010Í\u0005J!\u0010Î\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ï\u0005H§@¢\u0006\u0003\u0010Ð\u0005J\"\u0010Ñ\u0005\u001a\t\u0012\u0005\u0012\u00030¦\u00050\n2\t\b\u0001\u0010:\u001a\u00030Ò\u0005H§@¢\u0006\u0003\u0010Ó\u0005J\"\u0010Ô\u0005\u001a\t\u0012\u0005\u0012\u00030Õ\u00050\n2\t\b\u0001\u0010:\u001a\u00030Ö\u0005H§@¢\u0006\u0003\u0010×\u0005J\"\u0010Ø\u0005\u001a\t\u0012\u0005\u0012\u00030Ù\u00050\n2\t\b\u0001\u0010:\u001a\u00030Ú\u0005H§@¢\u0006\u0003\u0010Û\u0005J\"\u0010Ü\u0005\u001a\t\u0012\u0005\u0012\u00030º\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ý\u0005H§@¢\u0006\u0003\u0010Þ\u0005J\"\u0010ß\u0005\u001a\t\u0012\u0005\u0012\u00030à\u00050\n2\t\b\u0001\u0010:\u001a\u00030á\u0005H§@¢\u0006\u0003\u0010â\u0005J\"\u0010ã\u0005\u001a\t\u0012\u0005\u0012\u00030ä\u00050\n2\t\b\u0001\u0010:\u001a\u00030å\u0005H§@¢\u0006\u0003\u0010æ\u0005J\"\u0010ç\u0005\u001a\t\u0012\u0005\u0012\u00030ä\u00050\n2\t\b\u0001\u0010:\u001a\u00030è\u0005H§@¢\u0006\u0003\u0010é\u0005J!\u0010ê\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030ë\u0005H§@¢\u0006\u0003\u0010ì\u0005J\"\u0010í\u0005\u001a\t\u0012\u0005\u0012\u00030¾\u00050\n2\t\b\u0001\u0010:\u001a\u00030î\u0005H§@¢\u0006\u0003\u0010ï\u0005J\"\u0010ð\u0005\u001a\t\u0012\u0005\u0012\u00030ñ\u00050\n2\t\b\u0001\u0010:\u001a\u00030ò\u0005H§@¢\u0006\u0003\u0010ó\u0005J!\u0010ô\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030õ\u0005H§@¢\u0006\u0003\u0010ö\u0005J!\u0010÷\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030ø\u0005H§@¢\u0006\u0003\u0010ù\u0005J\"\u0010ú\u0005\u001a\t\u0012\u0005\u0012\u00030û\u00050\n2\t\b\u0001\u0010:\u001a\u00030ü\u0005H§@¢\u0006\u0003\u0010ý\u0005J!\u0010þ\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ÿ\u0005H§@¢\u0006\u0003\u0010\u0080\u0006J!\u0010\u0081\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0082\u0006H§@¢\u0006\u0003\u0010\u0083\u0006J!\u0010\u0084\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0085\u0006H§@¢\u0006\u0003\u0010\u0086\u0006J!\u0010\u0087\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0088\u0006H§@¢\u0006\u0003\u0010\u0089\u0006J\"\u0010\u008a\u0006\u001a\t\u0012\u0005\u0012\u00030\u008b\u00060\n2\t\b\u0001\u0010:\u001a\u00030\u008c\u0006H§@¢\u0006\u0003\u0010\u008d\u0006J\"\u0010\u008e\u0006\u001a\t\u0012\u0005\u0012\u00030\u008f\u00060\n2\t\b\u0001\u0010:\u001a\u00030\u0090\u0006H§@¢\u0006\u0003\u0010\u0091\u0006J!\u0010\u0092\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0093\u0006H§@¢\u0006\u0003\u0010\u0094\u0006J!\u0010\u0095\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0096\u0006H§@¢\u0006\u0003\u0010\u0097\u0006J!\u0010\u0098\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0099\u0006H§@¢\u0006\u0003\u0010\u009a\u0006J\"\u0010\u009b\u0006\u001a\t\u0012\u0005\u0012\u00030\u009c\u00060\n2\t\b\u0001\u0010:\u001a\u00030\u009d\u0006H§@¢\u0006\u0003\u0010\u009e\u0006J!\u0010\u009f\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030 \u0006H§@¢\u0006\u0003\u0010¡\u0006J'\u0010¢\u0006\u001a\u000e\u0012\n\u0012\b0£\u0006R\u00030\u0093\u00020\n2\t\b\u0001\u0010:\u001a\u00030¤\u0006H§@¢\u0006\u0003\u0010¥\u0006J!\u0010¦\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030§\u0006H§@¢\u0006\u0003\u0010¨\u0006J!\u0010©\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ª\u0006H§@¢\u0006\u0003\u0010«\u0006J\"\u0010¬\u0006\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00060\n2\t\b\u0001\u0010:\u001a\u00030®\u0006H§@¢\u0006\u0003\u0010¯\u0006J\"\u0010°\u0006\u001a\t\u0012\u0005\u0012\u00030´\u00050\n2\t\b\u0001\u0010:\u001a\u00030±\u0006H§@¢\u0006\u0003\u0010²\u0006J!\u0010³\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010J\u001a\u00030´\u0006H§@¢\u0006\u0003\u0010µ\u0006J!\u0010¶\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010J\u001a\u00030·\u0006H§@¢\u0006\u0003\u0010¸\u0006J!\u0010¹\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010J\u001a\u00030º\u0006H§@¢\u0006\u0003\u0010»\u0006J#\u0010¼\u0006\u001a\t\u0012\u0005\u0012\u00030½\u00060\n2\n\b\u0001\u0010¾\u0006\u001a\u00030¿\u0006H§@¢\u0006\u0003\u0010À\u0006J#\u0010Á\u0006\u001a\t\u0012\u0005\u0012\u00030Â\u00060\n2\n\b\u0001\u0010Ã\u0006\u001a\u00030Ä\u0006H§@¢\u0006\u0003\u0010Å\u0006J\"\u0010Æ\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\n\b\u0001\u0010Ç\u0006\u001a\u00030È\u0006H§@¢\u0006\u0003\u0010É\u0006J\"\u0010Ê\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\n\b\u0001\u0010Ë\u0006\u001a\u00030Ì\u0006H§@¢\u0006\u0003\u0010Í\u0006J!\u0010Î\u0006\u001a\b\u0012\u0004\u0012\u00020\u001e0\n2\t\b\u0001\u0010:\u001a\u00030Ï\u0006H§@¢\u0006\u0003\u0010Ð\u0006J\"\u0010Ñ\u0006\u001a\t\u0012\u0005\u0012\u00030Ò\u00060\n2\t\b\u0001\u0010:\u001a\u00030Ó\u0006H§@¢\u0006\u0003\u0010Ô\u0006J\"\u0010Õ\u0006\u001a\t\u0012\u0005\u0012\u00030Ö\u00060\n2\t\b\u0001\u0010:\u001a\u00030×\u0006H§@¢\u0006\u0003\u0010Ø\u0006J!\u0010Ù\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030Ú\u0006H§@¢\u0006\u0003\u0010Û\u0006J\"\u0010Ü\u0006\u001a\t\u0012\u0005\u0012\u00030Ý\u00060\n2\t\b\u0001\u0010:\u001a\u00030Þ\u0006H§@¢\u0006\u0003\u0010ß\u0006J\"\u0010à\u0006\u001a\t\u0012\u0005\u0012\u00030Ý\u00060\n2\t\b\u0001\u0010:\u001a\u00030á\u0006H§@¢\u0006\u0003\u0010â\u0006J\"\u0010ã\u0006\u001a\t\u0012\u0005\u0012\u00030ä\u00060\n2\t\b\u0001\u0010:\u001a\u00030å\u0006H§@¢\u0006\u0003\u0010æ\u0006J\"\u0010ç\u0006\u001a\t\u0012\u0005\u0012\u00030è\u00060\n2\t\b\u0001\u0010:\u001a\u00030é\u0006H§@¢\u0006\u0003\u0010ê\u0006J!\u0010ë\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030ì\u0006H§@¢\u0006\u0003\u0010í\u0006J\"\u0010î\u0006\u001a\t\u0012\u0005\u0012\u00030ï\u00060\n2\t\b\u0001\u0010:\u001a\u00030ð\u0006H§@¢\u0006\u0003\u0010ñ\u0006J\"\u0010ò\u0006\u001a\t\u0012\u0005\u0012\u00030ó\u00060\n2\t\b\u0001\u0010:\u001a\u00030ô\u0006H§@¢\u0006\u0003\u0010õ\u0006J\"\u0010ö\u0006\u001a\t\u0012\u0005\u0012\u00030÷\u00060\n2\t\b\u0001\u0010:\u001a\u00030ø\u0006H§@¢\u0006\u0003\u0010ù\u0006J\"\u0010ú\u0006\u001a\t\u0012\u0005\u0012\u00030û\u00060\n2\t\b\u0001\u0010:\u001a\u00030ü\u0006H§@¢\u0006\u0003\u0010ý\u0006J\"\u0010þ\u0006\u001a\t\u0012\u0005\u0012\u00030ÿ\u00060\n2\t\b\u0001\u0010:\u001a\u00030\u0080\u0007H§@¢\u0006\u0003\u0010\u0081\u0007J\"\u0010\u0082\u0007\u001a\t\u0012\u0005\u0012\u00030\u0083\u00070\n2\t\b\u0001\u0010:\u001a\u00030\u0084\u0007H§@¢\u0006\u0003\u0010\u0085\u0007J!\u0010\u0086\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0087\u0007H§@¢\u0006\u0003\u0010\u0088\u0007J\"\u0010\u0089\u0007\u001a\t\u0012\u0005\u0012\u00030\u008a\u00070\n2\t\b\u0001\u0010:\u001a\u00030\u008b\u0007H§@¢\u0006\u0003\u0010\u008c\u0007J\"\u0010\u008d\u0007\u001a\t\u0012\u0005\u0012\u00030\u008e\u00070\n2\t\b\u0001\u0010:\u001a\u00030\u008f\u0007H§@¢\u0006\u0003\u0010\u0090\u0007J\"\u0010\u0091\u0007\u001a\t\u0012\u0005\u0012\u00030\u0092\u00070\n2\t\b\u0001\u0010:\u001a\u00030\u0093\u0007H§@¢\u0006\u0003\u0010\u0094\u0007J\"\u0010\u0095\u0007\u001a\t\u0012\u0005\u0012\u00030Ê\u00010\n2\t\b\u0001\u0010:\u001a\u00030\u0096\u0007H§@¢\u0006\u0003\u0010\u0097\u0007¨\u0006\u0098\u0007"}, d2 = {"Lcom/novelah/net/ApiService;", "", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "Lretrofit2/Call;", "Lokhttp3/ResponseBody;", "request", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "homePageTaskLog", "getConfiguration", "Lcom/example/mvvm/baseNet/BaseResponse;", "", "Lcom/novelah/net/response/GetConfigurationBean;", "Lcom/novelah/net/request/GetConfiguration;", "(Lcom/novelah/net/request/GetConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWapPageMenu", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "Lcom/novelah/net/request/GetWapPageMenu;", "(Lcom/novelah/net/request/GetWapPageMenu;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdListPosition", "Lcom/ruite/ad/AdListPositionResponse;", "adListPosition", "Lcom/novelah/net/request/AdListPosition;", "(Lcom/novelah/net/request/AdListPosition;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookRack", "Lcom/novelah/net/response/GetUserFavoriteNovelsResp;", "bookRack", "Lcom/novelah/net/request/GetUserFavoriteNovelsReq;", "(Lcom/novelah/net/request/GetUserFavoriteNovelsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBookRack", "", "delBookRack", "Lcom/novelah/net/request/DelBookRack;", "(Lcom/novelah/net/request/DelBookRack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthorFollow", "Lcom/novelah/net/response/GetUserFavoriteAuthorsResp;", "authorFollow", "Lcom/novelah/net/request/GetUserFavoriteAuthorsReq;", "(Lcom/novelah/net/request/GetUserFavoriteAuthorsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCountry", "Lcom/novelah/net/response/AvailableCountry;", "QueryCountryByReq", "Lcom/novelah/net/request/QueryCountryByReq;", "(Lcom/novelah/net/request/QueryCountryByReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadLoginException", FileUploadManager.l, "Lcom/novelah/net/request/SaveLoginExceptionReq;", "(Lcom/novelah/net/request/SaveLoginExceptionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facebookGoogleLogin", "Lcom/example/mvvm/baseNet/UserInfo;", AppLovinEventTypes.USER_LOGGED_IN, "Lcom/novelah/net/request/FBGoogleLoginReq;", "(Lcom/novelah/net/request/FBGoogleLoginReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyInfo", "info", "Lcom/novelah/net/request/GetMyInfo;", "(Lcom/novelah/net/request/GetMyInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMenuBeans", "req", "Lcom/novelah/net/request/GetMyPageMenuReq;", "(Lcom/novelah/net/request/GetMyPageMenuReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNoticePageList", "Lcom/novelah/net/response/NoticePageListRes;", "Lcom/novelah/net/request/NoticePageListReq;", "(Lcom/novelah/net/request/NoticePageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkVersion", "Lcom/novelah/net/response/CheckVersionRes;", "Lcom/novelah/net/request/CheckVersionReq;", "(Lcom/novelah/net/request/CheckVersionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getViewAuthorHistory", "Lcom/novelah/net/response/AuthorFollow;", "Lcom/novelah/net/request/CollectionMediaHistoryListReq;", "(Lcom/novelah/net/request/CollectionMediaHistoryListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "followAuthor", "followAuthorReq", "Lcom/novelah/net/request/FollowAuthorReq;", "(Lcom/novelah/net/request/FollowAuthorReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeMyFollowAuthor", "Lcom/novelah/net/request/RemoveMyFollowAuthorReq;", "(Lcom/novelah/net/request/RemoveMyFollowAuthorReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyReadHistory", "Lcom/novelah/net/response/MyReadHistoryBean;", "getMyReadHistoryReq", "Lcom/novelah/net/request/GetMyReadHistoryReq;", "(Lcom/novelah/net/request/GetMyReadHistoryReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailLogin", "Lcom/novelah/net/request/EmailLoginReq;", "(Lcom/novelah/net/request/EmailLoginReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailSentCheckCode", "sendCode", "Lcom/novelah/net/request/EmailSentCheckCodeReq;", "(Lcom/novelah/net/request/EmailSentCheckCodeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailRegisterByCheckCode", "Lcom/novelah/net/request/EmailRegisterByCheckCodeReq;", "(Lcom/novelah/net/request/EmailRegisterByCheckCodeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkIsEmailRegister", "emailIsItRegisteredReq", "Lcom/novelah/net/request/EmailIsItRegisteredReq;", "(Lcom/novelah/net/request/EmailIsItRegisteredReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emailResetPassword", "emailResetPasswordReq", "Lcom/novelah/net/request/EmailResetPasswordReq;", "(Lcom/novelah/net/request/EmailResetPasswordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveChannelOriginalInfo", "Lcom/novelah/net/response/SaveChannelOriginalInfoRes;", "Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;", "(Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguageList", "Lcom/novelah/net/response/GetLanguageListResp;", "Lcom/novelah/net/request/GetLanguageListReq;", "(Lcom/novelah/net/request/GetLanguageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNovelLanguage", "Lcom/novelah/net/request/SaveUserNovelLanguageReq;", "(Lcom/novelah/net/request/SaveUserNovelLanguageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppPopList", "Lcom/novelah/net/response/AppPopupResponse;", "Lcom/novelah/net/request/AppPopupReq;", "(Lcom/novelah/net/request/AppPopupReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryPrivacyUpdate", "Lcom/novelah/net/response/QueryPrivacyUpdateRes;", "Lcom/novelah/net/request/QueryPrivacyUpdateReq;", "(Lcom/novelah/net/request/QueryPrivacyUpdateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agreePrivacyUpdate", "Lcom/novelah/net/request/AgreePrivacyUpdateReq;", "(Lcom/novelah/net/request/AgreePrivacyUpdateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastRead", "Lcom/novelah/net/response/GetLastReadResp;", "Lcom/novelah/net/request/GetLastReadReq;", "(Lcom/novelah/net/request/GetLastReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelDetailInfoReq", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "Lcom/novelah/net/request/GetNovelDetailInfoReq;", "(Lcom/novelah/net/request/GetNovelDetailInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCouponRewardsMessage", "Lcom/novelah/net/response/CouponRewardsMessageResp;", "Lcom/novelah/net/request/CouponRewardsMessageReq;", "(Lcom/novelah/net/request/CouponRewardsMessageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelCatalogList", "Lcom/novelah/net/response/GetNovelCatalogListResp;", "Lcom/novelah/net/request/GetNovelCatalogListReq;", "(Lcom/novelah/net/request/GetNovelCatalogListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookTypeTopList", "Lcom/novelah/net/response/GetBookTypeTopListResp;", "Lcom/novelah/net/request/GetBookTypeTopListReq;", "(Lcom/novelah/net/request/GetBookTypeTopListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendList", "Lcom/novelah/net/response/RecommendPageResp;", "Lcom/novelah/net/request/RecommendReq;", "(Lcom/novelah/net/request/RecommendReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePageFloatInfo", "Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "Lcom/novelah/net/request/GetHomePageFloatInfoReq;", "(Lcom/novelah/net/request/GetHomePageFloatInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFirstTaskInfo", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "Lcom/novelah/net/request/GetUserFirstTaskInfoReq;", "(Lcom/novelah/net/request/GetUserFirstTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyCommentList", "", "Lcom/novelah/page/myComment/entity/MyNovelComment;", "Lcom/novelah/page/myComment/entity/GetMyNovelCommendListReq;", "(Lcom/novelah/page/myComment/entity/GetMyNovelCommendListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCollect", "Lcom/novelah/net/request/AddCollectReq;", "(Lcom/novelah/net/request/AddCollectReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeCollect", "Lcom/novelah/net/request/RemoveCollectReq;", "(Lcom/novelah/net/request/RemoveCollectReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guessULike", "Lcom/novelah/net/response/GuessLikeResp;", "Lcom/novelah/net/request/GuessULikeReq;", "(Lcom/novelah/net/request/GuessULikeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "novelDetailCommentsList", "Lcom/novelah/net/response/NovelDetailCommentsResp;", "Lcom/novelah/net/request/QueryNovelDetailCommentsReq;", "(Lcom/novelah/net/request/QueryNovelDetailCommentsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCommendZan", "Lcom/novelah/page/myComment/entity/UpdateCommendZanRequest;", "(Lcom/novelah/page/myComment/entity/UpdateCommendZanRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBookComment", "Lcom/novelah/page/myComment/entity/DeleteBookCommentRequest;", "(Lcom/novelah/page/myComment/entity/DeleteBookCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteNovelParagraphComment", "Lcom/novelah/page/myComment/entity/DeleteNovelParagraphCommentRequest;", "(Lcom/novelah/page/myComment/entity/DeleteNovelParagraphCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelShareUrl", "Lcom/novelah/net/response/GetNovelShareUrlResp;", "Lcom/novelah/net/request/GetNovelShareUrlReq;", "(Lcom/novelah/net/request/GetNovelShareUrlReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryNovelTagList", "Lcom/novelah/net/response/BookTagResp;", "Lcom/novelah/net/request/QueryNovelTagReq;", "(Lcom/novelah/net/request/QueryNovelTagReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNovelCommend", "Lcom/novelah/net/response/UploadCommentResp;", "Lcom/novelah/net/request/SaveNovelCommentReq;", "(Lcom/novelah/net/request/SaveNovelCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRewardConfiguration", "Lcom/novelah/net/response/PointsConfiguration;", "Lcom/novelah/net/request/RewardConfigurationReq;", "(Lcom/novelah/net/request/RewardConfigurationReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBuyPointData", "Lcom/novelah/net/response/BuyPointResponse;", "Lcom/novelah/net/request/BuyPointDataReq;", "(Lcom/novelah/net/request/BuyPointDataReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBookReward", "Lcom/novelah/net/request/SaveBookRewardReq;", "(Lcom/novelah/net/request/SaveBookRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthonHomePageInfo", "Lcom/novelah/net/response/Author;", "Lcom/novelah/net/request/GetAuthonHomePageInfoReq;", "(Lcom/novelah/net/request/GetAuthonHomePageInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthonNovelList", "Lcom/novelah/net/response/AuthorContent;", "Lcom/novelah/net/request/GetAuthonNovelListReq;", "(Lcom/novelah/net/request/GetAuthonNovelListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelCommentsWithMe", "Lcom/novelah/net/response/NovelCommentListWithMeResp;", "Lcom/novelah/net/request/getNovelCommendListWithMeReq;", "(Lcom/novelah/net/request/getNovelCommendListWithMeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delHistory", "Lcom/novelah/page/search/entity/DelHistoryRequest;", "(Lcom/novelah/page/search/entity/DelHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryHistory", "Lcom/novelah/page/search/entity/QueryHistoryResponse;", "Lcom/novelah/page/search/entity/QueryHistoryRequest;", "(Lcom/novelah/page/search/entity/QueryHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryDefaultNovel", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "Lcom/novelah/page/search/entity/QueryNovelTagRequest;", "(Lcom/novelah/page/search/entity/QueryNovelTagRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySearch", "Lcom/novelah/page/search/entity/QuerySearchResponse;", "Lcom/novelah/page/search/entity/QuerySearchRequest;", "(Lcom/novelah/page/search/entity/QuerySearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNoticeList", "Lcom/novelah/net/response/NoticePageListResponse;", "updateNoticeRead", "Lcom/novelah/net/request/UpdateNoticeIsReadReq;", "(Lcom/novelah/net/request/UpdateNoticeIsReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessageList", "Lcom/novelah/net/response/MessageListResponse;", "Lcom/novelah/net/request/MessageListReq;", "(Lcom/novelah/net/request/MessageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessageRead", "Lcom/novelah/net/request/UpdateMessageReadReq;", "(Lcom/novelah/net/request/UpdateMessageReadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emptyMessage", "Lcom/novelah/net/request/EmptyMessageReq;", "(Lcom/novelah/net/request/EmptyMessageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facebookGoogleBindle", "Lcom/novelah/net/request/FacebookGoogleBindleReq;", "(Lcom/novelah/net/request/FacebookGoogleBindleReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "editUserInfo", "Lcom/novelah/net/request/EditUserinfoDetailedReq;", "(Lcom/novelah/net/request/EditUserinfoDetailedReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "editUserPhotoOSS", "Lcom/novelah/net/response/EditUserPhotoOSSResp;", "Lcom/novelah/net/request/EditUserPhotoOSSReq;", "(Lcom/novelah/net/request/EditUserPhotoOSSReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDownloadChapterList", "Lcom/novelah/net/response/ChapterListResp;", "Lcom/novelah/net/request/ChapterDownloadListReq;", "(Lcom/novelah/net/request/ChapterDownloadListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadChapter", "Lcom/novelah/net/response/ResponseForChapterBean;", "Lcom/novelah/net/request/ChapterDownloadReq;", "(Lcom/novelah/net/request/ChapterDownloadReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscriptionSwitch", "Lcom/novelah/net/request/SubscriptionSwitchReq;", "(Lcom/novelah/net/request/SubscriptionSwitchReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commentSwitch", "Lcom/novelah/net/request/BookReviewSwitchReq;", "(Lcom/novelah/net/request/BookReviewSwitchReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelParagraphCommentTopTabInfo", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "Lcom/novelah/net/request/GetNovelParagraphCommentTopTabInfoReq;", "(Lcom/novelah/net/request/GetNovelParagraphCommentTopTabInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getParagraphComment", "Lcom/novelah/net/response/GetNovelParagraphCommentListResp;", "Lcom/novelah/net/request/GetNovelParagraphCommentListReq;", "(Lcom/novelah/net/request/GetNovelParagraphCommentListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zanParagraphComment", "Lcom/novelah/net/request/ParagraphCommentZanStateReq;", "(Lcom/novelah/net/request/ParagraphCommentZanStateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteParagraphComment", "Lcom/novelah/net/request/DeleteParagraphCommentReq;", "(Lcom/novelah/net/request/DeleteParagraphCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendParagraphComment", "Lcom/novelah/net/request/SendParagraphCommentReq;", "(Lcom/novelah/net/request/SendParagraphCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserCorrectionRewardConfig", "Lcom/novelah/net/response/GetUserCorrectionRewardConfigResp;", "Lcom/novelah/net/request/GetUserCorrectionRewardConfigReq;", "(Lcom/novelah/net/request/GetUserCorrectionRewardConfigReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserParagraphCorrectionList", "Lcom/novelah/net/response/GetUserParagraphCorrectionListResp;", "Lcom/novelah/net/request/GetUserParagraphCorrectionListReq;", "(Lcom/novelah/net/request/GetUserParagraphCorrectionListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryDetectionErrorCorrection", "Lcom/novelah/net/request/QueryDetectionErrorCorrectionReq;", "(Lcom/novelah/net/request/QueryDetectionErrorCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserParagraphCorrection", "Lcom/novelah/net/request/SaveUserParagraphCorrectionReq;", "(Lcom/novelah/net/request/SaveUserParagraphCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReadRecord", "Lcom/novelah/net/request/SaveReadRecordReq;", "(Lcom/novelah/net/request/SaveReadRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addEffectiveReading", "Lcom/novelah/net/request/AddEffectiveReadingReq;", "(Lcom/novelah/net/request/AddEffectiveReadingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCurrentChapter", "Lcom/novelah/net/request/ReadCurrentChapterReq;", "(Lcom/novelah/net/request/ReadCurrentChapterReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adVideoCallback", "Lcom/novelah/net/request/AdVideoCallbackReq;", "(Lcom/novelah/net/request/AdVideoCallbackReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommendedListBottom", "Lcom/novelah/net/response/RecommendedListBottomResp;", "Lcom/novelah/net/request/RecommendedListBottomReq;", "(Lcom/novelah/net/request/RecommendedListBottomReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveChapterQuestionAnswer", "Lcom/novelah/net/response/AnswerResponse;", "Lcom/novelah/net/request/SaveChapterQuestionAnswerReq;", "(Lcom/novelah/net/request/SaveChapterQuestionAnswerReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveChapterQuestionDouble", "Lcom/novelah/net/request/SaveChapterQuestionDoubleReq;", "(Lcom/novelah/net/request/SaveChapterQuestionDoubleReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNovelTranslateScore", "Lcom/novelah/net/request/SaveNovelTranslateScoreReq;", "(Lcom/novelah/net/request/SaveNovelTranslateScoreReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInAppPurchase", "Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;", "(Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkInAppPurchaseFailure", "Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;", "(Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeCoupon", "Lcom/novelah/net/response/ConsumeCouponResponse;", "Lcom/novelah/page/pay/entity/ConsumeCouponRequest;", "(Lcom/novelah/page/pay/entity/ConsumeCouponRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doReading", "Lcom/novelah/net/request/DoReadingReq;", "(Lcom/novelah/net/request/DoReadingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserVoteOriginal", "Lcom/novelah/net/response/VoteResponse;", "Lcom/novelah/net/request/SaveUserVoteOriginalReq;", "(Lcom/novelah/net/request/SaveUserVoteOriginalReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserVoteCorrection", "Lcom/novelah/net/request/SaveUserVoteCorrectionReq;", "(Lcom/novelah/net/request/SaveUserVoteCorrectionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAticleShareInfo", "Lcom/novelah/net/response/GetShareInfoResponse;", "Lcom/novelah/net/request/GetAticleShareInfoReq;", "(Lcom/novelah/net/request/GetAticleShareInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getArticleShareUrl", "Lcom/novelah/net/response/GetArticleShareUrlResponse;", "Lcom/novelah/net/request/GetArticleShareUrlRequest;", "(Lcom/novelah/net/request/GetArticleShareUrlRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveShareInfo", "Lcom/novelah/net/request/SaveShareInfoReq;", "(Lcom/novelah/net/request/SaveShareInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fbCheck", "Lcom/novelah/net/request/FBCheckRequest;", "(Lcom/novelah/net/request/FBCheckRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fbCheckFail", "Lcom/novelah/net/request/FbFailRequest;", "(Lcom/novelah/net/request/FbFailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppTaskState", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "Lcom/novelah/net/request/GetAppTaskStateReq;", "(Lcom/novelah/net/request/GetAppTaskStateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveIncentiveVideoReward", "Lcom/novelah/net/request/SaveIncentiveVideoRewardRequest;", "(Lcom/novelah/net/request/SaveIncentiveVideoRewardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchUnlockOption", "Lcom/novelah/page/read/entity/BatchUnlockOptionResponse;", "Lcom/novelah/page/read/entity/BatchUnlockOptionRequest;", "(Lcom/novelah/page/read/entity/BatchUnlockOptionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchUnlockConfirm", "Lcom/novelah/page/read/entity/BatchUnlockConfirmResponse;", "Lcom/novelah/page/read/entity/BatchUnlockConfirmRequest;", "(Lcom/novelah/page/read/entity/BatchUnlockConfirmRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdResource", "Lcom/ruite/ad/GetAdResourceResponse;", "Lcom/novelah/net/request/GetAdResourceReq;", "(Lcom/novelah/net/request/GetAdResourceReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveDaBfFlowNum", "Lcom/novelah/net/request/SaveDaBfFlowNumRequest;", "(Lcom/novelah/net/request/SaveDaBfFlowNumRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exposureAd", "Lcom/novelah/net/request/AdEventRequest;", "(Lcom/novelah/net/request/AdEventRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChapterComments", "Lcom/novelah/page/myComment/entity/MyChapterComment;", "Lcom/novelah/page/myComment/entity/GetMyChapterCommendsReq;", "(Lcom/novelah/page/myComment/entity/GetMyChapterCommendsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateNovelParagraphCommentZanState", "Lcom/novelah/page/myComment/entity/UpdateNovelParagraphCommentZanStateRequest;", "(Lcom/novelah/page/myComment/entity/UpdateNovelParagraphCommentZanStateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messageDotRedReq", "Lcom/novelah/net/response/MessageDotRedResp;", "Lcom/novelah/net/request/MessageDotRedReq;", "(Lcom/novelah/net/request/MessageDotRedReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "homepageCouponPopupReq", "Lcom/novelah/net/response/HomepageCouponPopupResp;", "Lcom/novelah/net/request/HomepageCouponPopupReq;", "(Lcom/novelah/net/request/HomepageCouponPopupReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openScreenShowTime", "Lcom/novelah/net/response/OpenScreenAdvResponse;", "Lcom/novelah/net/request/OpenScreenShowTimeRequest;", "(Lcom/novelah/net/request/OpenScreenShowTimeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showOpenScreenAdv", "Lcom/novelah/net/request/ShowOpenScreenAdvRequest;", "(Lcom/novelah/net/request/ShowOpenScreenAdvRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayIntegrityNonce", "Lcom/novelah/net/response/GetPlayIntegrityNonceResponse;", "Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;", "(Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveInterGrityError", "Lcom/novelah/net/request/SaveInterGrityErrorRequest;", "(Lcom/novelah/net/request/SaveInterGrityErrorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "googleDecryAndVer", "Lcom/novelah/net/request/GoogleDecryAndVerRequest;", "(Lcom/novelah/net/request/GoogleDecryAndVerRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLackCardNameList", "Lcom/novelah/net/response/GetLackCardNameListResp;", "Lcom/novelah/net/request/GetLackCardNameListReq;", "(Lcom/novelah/net/request/GetLackCardNameListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindInitInformation", "Lcom/novelah/net/response/GetFindInitInformationResp;", "Lcom/novelah/net/request/GetFindInitInformationReq;", "(Lcom/novelah/net/request/GetFindInitInformationReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAppFindVisitRecord", "Lcom/novelah/net/request/AddAppFindVisitRecordReq;", "(Lcom/novelah/net/request/AddAppFindVisitRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePopupOperate", "Lcom/novelah/page/task/net/ClosePopupOperateRequest;", "(Lcom/novelah/page/task/net/ClosePopupOperateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppPopupList", "Lcom/novelah/page/task/net/GetAppPopupListRequest;", "(Lcom/novelah/page/task/net/GetAppPopupListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSignInList", "Lcom/novelah/net/response/SignInListResponse;", "Lcom/novelah/net/request/SignInListRequest;", "(Lcom/novelah/net/request/SignInListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskCenterBoxList", "Lcom/novelah/page/task/net/TaskCenterBoxListResponse;", "Lcom/novelah/page/task/net/TaskCenterBoxListRequest;", "(Lcom/novelah/page/task/net/TaskCenterBoxListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryShiWanTopDetail", "Lcom/novelah/page/task/net/QueryShiWanTopDetailResponse;", "Lcom/novelah/page/task/net/QueryShiWanTopDetailRequest;", "(Lcom/novelah/page/task/net/QueryShiWanTopDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryShiWanList", "Lcom/novelah/page/task/net/QueryShiWanListResponse;", "Lcom/novelah/page/task/net/QueryShiWanListRequest;", "(Lcom/novelah/page/task/net/QueryShiWanListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUserMyNewTaskWap", "Lcom/novelah/page/task/net/QueryUserMyNewTaskWapResponse;", "Lcom/novelah/page/task/net/QueryUserMyNewTaskWapRequest;", "(Lcom/novelah/page/task/net/QueryUserMyNewTaskWapRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryXianShiTaskWap", "Lcom/novelah/page/task/net/QueryXianShiTaskWapResponse;", "Lcom/novelah/page/task/net/QueryXianShiTaskWapRequest;", "(Lcom/novelah/page/task/net/QueryXianShiTaskWapRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUserMyDailyTaskWap", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapResponse;", "Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapRequest;", "(Lcom/novelah/page/task/net/QueryUserMyDailyTaskWapRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "Lcom/novelah/net/response/SignInSuccessfullyResponse;", "Lcom/novelah/net/request/SignInSuccessfullyRequest;", "(Lcom/novelah/net/request/SignInSuccessfullyRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getIncentiveGold", "Lcom/novelah/page/task/net/GetIncentiveGoldResp;", "Lcom/novelah/page/task/net/GetIncentiveGoldReq;", "(Lcom/novelah/page/task/net/GetIncentiveGoldReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/novelah/page/task/net/GetAppTaskStateRequest;", "(Lcom/novelah/page/task/net/GetAppTaskStateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userReceiveShiWanPaiHangBaoXiang", "Lcom/novelah/page/task/net/UserReceiveShiWanPaiHangBaoXiangRequest;", "(Lcom/novelah/page/task/net/UserReceiveShiWanPaiHangBaoXiangRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReceiveReward", "Lcom/novelah/page/task/net/SaveReceiveRewardRequest;", "(Lcom/novelah/page/task/net/SaveReceiveRewardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmOptin", "Lcom/novelah/page/task/net/ConfirmOptinListResponse;", "Lcom/novelah/page/task/net/ConfirmOptinRequest;", "(Lcom/novelah/page/task/net/ConfirmOptinRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatAccess", "Lcom/novelah/page/task/net/ChatAccessResponse;", "Lcom/novelah/page/task/net/ChatAccessRequest;", "(Lcom/novelah/page/task/net/ChatAccessRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHotComment", "Lcom/novelah/net/response/HotComment;", "Lcom/novelah/net/request/GetFindHotCommendListReq;", "(Lcom/novelah/net/request/GetFindHotCommendListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindRecommendAuthor", "Lcom/novelah/net/response/GetFindRecommendAuthorListResp;", "Lcom/novelah/net/request/GetFindRecommendAuthorListReq;", "(Lcom/novelah/net/request/GetFindRecommendAuthorListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindNewestNovelList", "Lcom/novelah/net/response/GetFindNewestNovelListResp;", "Lcom/novelah/net/request/GetFindNewestNovelListReq;", "(Lcom/novelah/net/request/GetFindNewestNovelListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryHeChengTaskDetail", "Lcom/novelah/net/response/QueryHeChengTaskDetailResp;", "Lcom/novelah/net/request/QueryHeChengTaskDetailReq;", "(Lcom/novelah/net/request/QueryHeChengTaskDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countAllTaskCard", "Lcom/novelah/net/response/CountAllTaskCardResp;", "Lcom/novelah/net/request/CountAllTaskCardReq;", "(Lcom/novelah/net/request/CountAllTaskCardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardList", "Lcom/novelah/net/response/QueryTaskCardListResp;", "Lcom/novelah/net/request/QueryTaskCardListReq;", "(Lcom/novelah/net/request/QueryTaskCardListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeTaskCardUser", "Lcom/novelah/net/request/ChangeTaskCardUserReq;", "(Lcom/novelah/net/request/ChangeTaskCardUserReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardOverTurn", "Lcom/novelah/net/request/CardOverTurnRequest;", "(Lcom/novelah/net/request/CardOverTurnRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskCardContent", "Lcom/novelah/net/response/GetTaskCardContentResp;", "Lcom/novelah/net/request/GetTaskCardContentReq;", "(Lcom/novelah/net/request/GetTaskCardContentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesisCard", "Lcom/novelah/net/response/SynthesisCardResp;", "Lcom/novelah/net/request/SynthesisCardRequest;", "(Lcom/novelah/net/request/SynthesisCardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "descriptionEvent", "Lcom/novelah/net/response/DescriptionEventResp;", "Lcom/novelah/net/request/DescriptionEventReq;", "(Lcom/novelah/net/request/DescriptionEventReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardRecordGive", "Lcom/novelah/net/response/QueryTaskCardRecordReceivedResp;", "Lcom/novelah/net/request/QueryTaskCardRecordGiveReq;", "(Lcom/novelah/net/request/QueryTaskCardRecordGiveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardRecordReceive", "Lcom/novelah/net/request/QueryTaskCardRecordReceivedReq;", "(Lcom/novelah/net/request/QueryTaskCardRecordReceivedReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReadRewardReq", "Lcom/novelah/page/read/entity/SaveReadRewardResp;", "Lcom/novelah/page/read/entity/SaveReadRewardReq;", "(Lcom/novelah/page/read/entity/SaveReadRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bookReviewSwitchRequest", "Lcom/novelah/page/read/entity/BookReviewSwitchRequest;", "(Lcom/novelah/page/read/entity/BookReviewSwitchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryReadRewardReq", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "Lcom/novelah/page/read/entity/QueryReadRewardReq;", "(Lcom/novelah/page/read/entity/QueryReadRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryParagraphInformationRequest", "Lcom/novelah/page/read/entity/QueryParagraphInformationResponse;", "Lcom/novelah/page/read/entity/QueryParagraphInformationRequest;", "(Lcom/novelah/page/read/entity/QueryParagraphInformationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addEffectiveReadingRequest", "Lcom/novelah/page/read/entity/AddEffectiveReadingRequest;", "(Lcom/novelah/page/read/entity/AddEffectiveReadingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "byCardClassInfoRequest", "Lcom/novelah/page/read/dialog/BuyCardClassInfoRequest;", "(Lcom/novelah/page/read/dialog/BuyCardClassInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCardClassInfo", "Lcom/novelah/page/read/entity/QueryCardClassInfoReq;", "(Lcom/novelah/page/read/entity/QueryCardClassInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryShiWanMultipleDetailRequest", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailResponse;", "Lcom/novelah/page/task/net/QueryShiWanMultipleDetailRequest;", "(Lcom/novelah/page/task/net/QueryShiWanMultipleDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveShiWanMultipleBoxRequest", "Lcom/novelah/page/task/net/ReceiveShiWanMultipleBoxRequest;", "(Lcom/novelah/page/task/net/ReceiveShiWanMultipleBoxRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gtMyApprenticeNumRequest", "Lcom/novelah/net/response/GetMyApprenticeNumResponse;", "Lcom/novelah/net/request/GetMyApprenticeNumRequest;", "(Lcom/novelah/net/request/GetMyApprenticeNumRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIsRewardWaitReceive", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "Lcom/novelah/net/request/GetUserIsRewardWaitReceiveReq;", "(Lcom/novelah/net/request/GetUserIsRewardWaitReceiveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryReadChallengeDetailReq", "Lcom/novelah/page/task/net/QueryReadChallengeDetailResp;", "Lcom/novelah/page/task/net/QueryReadChallengeDetailReq;", "(Lcom/novelah/page/task/net/QueryReadChallengeDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userReceiveReadChallengeBoxReq", "Lcom/novelah/page/task/net/UserReceiveReadChallengeBoxReq;", "(Lcom/novelah/page/task/net/UserReceiveReadChallengeBoxReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isJoinReadChallengeTask", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskResp;", "Lcom/novelah/page/task/net/IsJoinReadChallengeTaskReq;", "(Lcom/novelah/page/task/net/IsJoinReadChallengeTaskReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinReadChallenge", "Lcom/novelah/page/task/net/JoinReadChallengeResp;", "Lcom/novelah/page/task/net/JoinReadChallengeReq;", "(Lcom/novelah/page/task/net/JoinReadChallengeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveReadChallengeTaskTime", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeResp;", "Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeReq;", "(Lcom/novelah/page/task/net/SaveReadChallengeTaskTimeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardNumRequest", "Lcom/novelah/net/response/QueryTaskCardNumResponse;", "Lcom/novelah/net/request/QueryTaskCardNumRequest;", "(Lcom/novelah/net/request/QueryTaskCardNumRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "issueCardRequest", "Lcom/novelah/page/read/entity/IssueCardItem;", "Lcom/novelah/net/request/IssueCardRequest;", "(Lcom/novelah/net/request/IssueCardRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkVesionAppso", "Lcom/novelah/net/response/CheckVesionAppsoResp;", "Lcom/novelah/net/request/CheckVesionAppsoRequest;", "(Lcom/novelah/net/request/CheckVesionAppsoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "topSearchedNovels", "Lcom/novelah/net/response/TopSearchedNovelsResp;", "Lcom/novelah/net/request/TopSearchedNovelsReq;", "(Lcom/novelah/net/request/TopSearchedNovelsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "novelRankingMember", "Lcom/novelah/net/response/NovelRankingMemberResp;", "Lcom/novelah/net/request/NovelRankingMemberReq;", "(Lcom/novelah/net/request/NovelRankingMemberReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "novelRankingList", "Lcom/novelah/net/response/NovelRankingListResp;", "Lcom/novelah/net/request/NovelRankingListReq;", "(Lcom/novelah/net/request/NovelRankingListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAdvertisingValue", "Lcom/novelah/net/request/SaveAdDataRequest;", "(Lcom/novelah/net/request/SaveAdDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportAll", "Lcom/novelah/net/request/ReportAllReq;", "(Lcom/novelah/net/request/ReportAllReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryBubble", "Lcom/novelah/net/response/QueryBubbleResp;", "Lcom/novelah/net/request/QueryBubbleReq;", "(Lcom/novelah/net/request/QueryBubbleReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "giveBubbleRewards", "Lcom/novelah/net/request/GiveBubbleRewardsReq;", "(Lcom/novelah/net/request/GiveBubbleRewardsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pointsRatio", "Lcom/novelah/net/response/PointsRatioResp;", "Lcom/novelah/net/request/PointsRatioReq;", "(Lcom/novelah/net/request/PointsRatioReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePageTaskList", "Lcom/novelah/net/response/GetHomePageTaskListResp;", "Lcom/novelah/net/request/GetHomePageTaskListReq;", "(Lcom/novelah/net/request/GetHomePageTaskListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "luckyAdRewardAmount", "Lcom/novelah/net/response/LuckyAdRewardAmountResp;", "Lcom/novelah/net/request/LuckyAdRewardAmountReq;", "(Lcom/novelah/net/request/LuckyAdRewardAmountReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHomePageTaskInfo", "Lcom/novelah/net/response/GetHomePageTaskInfoResp;", "Lcom/novelah/net/request/GetHomePageTaskInfoReq;", "(Lcom/novelah/net/request/GetHomePageTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOwnWallTaskInfo", "Lcom/novelah/net/response/GetOwnWallTaskInfoResp;", "Lcom/novelah/net/request/GetOwnWallTaskInfoReq;", "(Lcom/novelah/net/request/GetOwnWallTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertHandInIntegralWall", "Lcom/novelah/net/request/InsertHandInIntegralWallReq;", "(Lcom/novelah/net/request/InsertHandInIntegralWallReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserGooglePushToken", "Lcom/novelah/net/request/UpdateUserGooglePushTokenReq;", "(Lcom/novelah/net/request/UpdateUserGooglePushTokenReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAndroidRunEnvironment", "Lcom/novelah/net/request/SaveAndroidRunEnvironmentRequest;", "(Lcom/novelah/net/request/SaveAndroidRunEnvironmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOfferwallOperateInfo", "Lcom/novelah/net/request/SaveOfferwallOperateInfoReq;", "(Lcom/novelah/net/request/SaveOfferwallOperateInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recording", "Lcom/novelah/net/request/RecordingReq;", "(Lcom/novelah/net/request/RecordingReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findBannerList", "Lcom/novelah/page/task/net/FindBannerListResponse;", "Lcom/novelah/page/task/net/FindBannerListRequest;", "(Lcom/novelah/page/task/net/FindBannerListRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopRatedShort", "Lcom/novelah/net/response/ShortVideoListResp;", "Lcom/novelah/net/request/GetTopRatedShortReq;", "(Lcom/novelah/net/request/GetTopRatedShortReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newShortSeries", "Lcom/novelah/net/request/NewShortSeriesReq;", "(Lcom/novelah/net/request/NewShortSeriesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "popularShortSeries", "Lcom/novelah/net/request/PopularShortSeriesReq;", "(Lcom/novelah/net/request/PopularShortSeriesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detailShortSeries", "Lcom/novelah/net/response/DetailShortSeriesResp;", "Lcom/novelah/net/request/DetailShortSeriesReq;", "(Lcom/novelah/net/request/DetailShortSeriesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unlockShortSeries", "Lcom/novelah/net/response/PlayletInfo;", "Lcom/novelah/net/request/UnlockShortSeriesReq;", "(Lcom/novelah/net/request/UnlockShortSeriesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWatchHistory", "Lcom/novelah/net/request/SaveWatchHistoryReq;", "(Lcom/novelah/net/request/SaveWatchHistoryReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listShortPlaysHistory", "Lcom/novelah/net/request/ListShortPlaysHistoryReq;", "(Lcom/novelah/net/request/ListShortPlaysHistoryReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastTimeShortSeries", "Lcom/novelah/net/response/ShortVideoPlay;", "Lcom/novelah/net/request/LastTimeShortSeriesReq;", "(Lcom/novelah/net/request/LastTimeShortSeriesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getShowChatConfig", "Lcom/novelah/net/response/GetShowChatConfigResp;", "Lcom/novelah/net/request/GetShowChatConfigtReq;", "(Lcom/novelah/net/request/GetShowChatConfigtReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/novelah/net/response/ChatAccessResp;", "Lcom/novelah/net/request/ChatAccessReq;", "(Lcom/novelah/net/request/ChatAccessReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addPlayletFavorites", "Lcom/novelah/net/request/AddPlayletFavoritesReq;", "(Lcom/novelah/net/request/AddPlayletFavoritesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removePlayletFavorites", "Lcom/novelah/net/request/RemovePlayletFavoritesReq;", "(Lcom/novelah/net/request/RemovePlayletFavoritesReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playLetZanLike", "Lcom/novelah/net/request/PlayLetZanLikeReq;", "(Lcom/novelah/net/request/PlayLetZanLikeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayletFavorites", "Lcom/novelah/net/request/GetPlayletFavoritesRackReq;", "(Lcom/novelah/net/request/GetPlayletFavoritesRackReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPageAdFree", "Lcom/novelah/net/response/ReadPageAdFreeResp;", "Lcom/novelah/net/request/ReadPageAdFreeReq;", "(Lcom/novelah/net/request/ReadPageAdFreeReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryEarnPointTaskList", "Lcom/novelah/net/response/QueryEarnPointTaskListResp;", "Lcom/novelah/net/request/QueryEarnPointTaskListReq;", "(Lcom/novelah/net/request/QueryEarnPointTaskListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayletShareUrl", "Lcom/novelah/net/request/GetPlayletShareUrlReq;", "(Lcom/novelah/net/request/GetPlayletShareUrlReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEarnPointsReward", "Lcom/novelah/net/response/GetEarnPointsRewardResp;", "Lcom/novelah/net/request/GetEarnPointsRewardReq;", "(Lcom/novelah/net/request/GetEarnPointsRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveEarnPointReward", "Lcom/novelah/net/response/ReceiveEarnPointRewardResp;", "Lcom/novelah/net/request/ReceiveEarnPointRewardReq;", "(Lcom/novelah/net/request/ReceiveEarnPointRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "earnPointAdReward", "Lcom/novelah/net/request/EarnPointAdRewardReq;", "(Lcom/novelah/net/request/EarnPointAdRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "likePlaylets", "Lcom/novelah/net/request/LikePlayletsReq;", "(Lcom/novelah/net/request/LikePlayletsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "randomPlaylet", "Lcom/novelah/net/request/RandomPlayletReq;", "(Lcom/novelah/net/request/RandomPlayletReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guessLikeNovels", "Lcom/novelah/net/response/GuessLikeNovelsRespParent;", "Lcom/novelah/net/request/HomeNovelPlayLetsReq;", "(Lcom/novelah/net/request/HomeNovelPlayLetsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "likeNovels", "Lcom/novelah/net/request/LikeNovelsReq;", "(Lcom/novelah/net/request/LikeNovelsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNovelShareRecord", "Lcom/novelah/net/request/SaveNovelShareRecordReq;", "(Lcom/novelah/net/request/SaveNovelShareRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeCoupons", "Lcom/novelah/net/response/SubscribeCouponsResp;", "Lcom/novelah/net/request/SubscribeCouponsReq;", "(Lcom/novelah/net/request/SubscribeCouponsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAdMobAdvertisingValue", "Lcom/novelah/net/request/SaveAdMobAdvertisingValueReq;", "(Lcom/novelah/net/request/SaveAdMobAdvertisingValueReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveMaxAdvertisingValue", "Lcom/novelah/net/request/SaveMaxAdvertisingValueReq;", "(Lcom/novelah/net/request/SaveMaxAdvertisingValueReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePangelAdvertisingValue", "Lcom/novelah/net/request/SavePangelAdvertisingValueReq;", "(Lcom/novelah/net/request/SavePangelAdvertisingValueReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTopOnAdvertisingValue", "Lcom/novelah/net/request/SaveTopOnAdvertisingValueReq;", "(Lcom/novelah/net/request/SaveTopOnAdvertisingValueReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "homeRankingList", "Lcom/novelah/net/response/HomeRankingListResp;", "Lcom/novelah/net/request/HomeRankingListReq;", "(Lcom/novelah/net/request/HomeRankingListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "randomPlayletList", "Lcom/novelah/net/response/RandomPlayletListResp;", "Lcom/novelah/net/request/RandomPlayletListReq;", "(Lcom/novelah/net/request/RandomPlayletListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWatchResolution", "Lcom/novelah/net/request/SaveWatchResolutionReq;", "(Lcom/novelah/net/request/SaveWatchResolutionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "effectivelyWatchedRecord", "Lcom/novelah/net/request/EffectivelyWatchedRecordReq;", "(Lcom/novelah/net/request/EffectivelyWatchedRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adRewardCallback", "Lcom/novelah/net/request/AdRewardCallbackReq;", "(Lcom/novelah/net/request/AdRewardCallbackReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commentList", "Lcom/novelah/net/response/CommentListResp;", "Lcom/novelah/net/request/CommentListReq;", "(Lcom/novelah/net/request/CommentListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addComment", "Lcom/novelah/net/request/AddCommentReq;", "(Lcom/novelah/net/request/AddCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryUserCommentStatus", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp$ForbiddenInfo;", "Lcom/novelah/net/request/QueryUserCommentStatusReq;", "(Lcom/novelah/net/request/QueryUserCommentStatusReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commentZan", "Lcom/novelah/net/request/CommentZanReq;", "(Lcom/novelah/net/request/CommentZanReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteComment", "Lcom/novelah/net/request/DeleteCommentReq;", "(Lcom/novelah/net/request/DeleteCommentReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCommentNum", "Lcom/novelah/net/response/QueryCommentNumResp;", "Lcom/novelah/net/request/QueryCommentNumReq;", "(Lcom/novelah/net/request/QueryCommentNumReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preloadPlayletInfo", "Lcom/novelah/net/request/PreloadPlayletInfoReq;", "(Lcom/novelah/net/request/PreloadPlayletInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchDeletePlayletReadRecord", "Lcom/novelah/net/request/BatchDeletePlayletReadRecordReq;", "(Lcom/novelah/net/request/BatchDeletePlayletReadRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchDeleteNovelReadRecord", "Lcom/novelah/net/request/BatchDeleteNovelReadRecordReq;", "(Lcom/novelah/net/request/BatchDeleteNovelReadRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchDeleteAuthorReadRecord", "Lcom/novelah/net/request/BatchDeleteAuthorReadRecordReq;", "(Lcom/novelah/net/request/BatchDeleteAuthorReadRecordReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pangelAdConfig", "Lcom/novelah/net/response/PangelAdConfigResp;", "pangelAdConfigReq", "Lcom/novelah/net/request/PangelAdConfigReq;", "(Lcom/novelah/net/request/PangelAdConfigReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "votePopupInfo", "Lcom/novelah/net/response/VotePopupInfoResp;", "votePopupInfoReq", "Lcom/novelah/net/request/VotePopupInfoReq;", "(Lcom/novelah/net/request/VotePopupInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voteSubmit", "voteSubmitReq", "Lcom/novelah/net/request/VoteSubmitReq;", "(Lcom/novelah/net/request/VoteSubmitReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voteCooldownStart", "voteCooldownStartReq", "Lcom/novelah/net/request/VoteCooldownStartReq;", "(Lcom/novelah/net/request/VoteCooldownStartReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliveryAttribution", "Lcom/novelah/net/request/DeliveryAttributionReq;", "(Lcom/novelah/net/request/DeliveryAttributionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskReservationScrollInfo", "Lcom/novelah/net/response/DailyTaskReservationScrollInfoResp;", "Lcom/novelah/net/request/DailyTaskReservationScrollInfoReq;", "(Lcom/novelah/net/request/DailyTaskReservationScrollInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskReservationDetail", "Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "Lcom/novelah/net/request/DailyTaskReservationDetailReq;", "(Lcom/novelah/net/request/DailyTaskReservationDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskReservationAdd", "Lcom/novelah/net/request/DailyTaskReservationAddReq;", "(Lcom/novelah/net/request/DailyTaskReservationAddReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskReservationReceiveReward", "Lcom/novelah/net/response/DailyTaskReservationReceiveRewardResp;", "Lcom/novelah/net/request/DailyTaskReservationReceiveRewardReq;", "(Lcom/novelah/net/request/DailyTaskReservationReceiveRewardReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mulRewardConfigReceive", "Lcom/novelah/net/request/MulRewardConfigReceiveReq;", "(Lcom/novelah/net/request/MulRewardConfigReceiveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsDetail", "Lcom/novelah/net/response/DailyTaskBillionPointsDetailResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsDetailReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsInvestPointList", "Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsInvestPointListReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsInvestPointListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsJoin", "Lcom/novelah/net/request/DailyTaskBillionPointsJoinReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsJoinReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsScrollInfo", "Lcom/novelah/net/response/DailyTaskBillionPointsScrollInfoResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsScrollInfoReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsScrollInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsTaskDetail", "Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsTaskDetailReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsTaskDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsClockIn", "Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsClockInReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsClockInReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsMyDetail", "Lcom/novelah/net/response/DailyTaskBillionPointsMyDetailResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsMyDetailReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsMyDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsRevive", "Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsReviveReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsReviveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsLastDetail", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsLastDetailReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsLastDetailReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsGiveUp", "Lcom/novelah/net/request/DailyTaskBillionPointsGiveUpReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsGiveUpReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsHistoryDetailList", "Lcom/novelah/net/response/DailyTaskBillionPointsHistoryDetailListResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsHistoryDetailListReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsHistoryDetailListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dailyTaskBillionPointsHistoryJoinList", "Lcom/novelah/net/response/DailyTaskBillionPointsHistoryJoinListResp;", "Lcom/novelah/net/request/DailyTaskBillionPointsHistoryJoinListReq;", "(Lcom/novelah/net/request/DailyTaskBillionPointsHistoryJoinListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNovelRelatedPlaylets", "Lcom/novelah/net/response/GetNovelRelatedPlayletsResp;", "Lcom/novelah/net/request/GetNovelRelatedPlayletsReq;", "(Lcom/novelah/net/request/GetNovelRelatedPlayletsReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "querySubscription", "Lcom/novelah/net/request/QuerySubscriptionReq;", "(Lcom/novelah/net/request/QuerySubscriptionReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ApiService {
    @POST(m.O)
    @Nullable
    Object adRewardCallback(@Body @NotNull AdRewardCallbackReq adRewardCallbackReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object adVideoCallback(@Body @NotNull AdVideoCallbackReq adVideoCallbackReq, @NotNull Continuation<? super ResponseForChapterBean> continuation);

    @POST(m.O)
    @Nullable
    Object addAppFindVisitRecord(@Body @NotNull AddAppFindVisitRecordReq addAppFindVisitRecordReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object addCollect(@Body @NotNull AddCollectReq addCollectReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object addComment(@Body @NotNull AddCommentReq addCommentReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object addEffectiveReading(@Body @NotNull AddEffectiveReadingReq addEffectiveReadingReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object addEffectiveReadingRequest(@Body @NotNull AddEffectiveReadingRequest addEffectiveReadingRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object addPlayletFavorites(@Body @NotNull AddPlayletFavoritesReq addPlayletFavoritesReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object agreePrivacyUpdate(@Body @NotNull AgreePrivacyUpdateReq agreePrivacyUpdateReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object batchDeleteAuthorReadRecord(@Body @NotNull BatchDeleteAuthorReadRecordReq batchDeleteAuthorReadRecordReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object batchDeleteNovelReadRecord(@Body @NotNull BatchDeleteNovelReadRecordReq batchDeleteNovelReadRecordReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object batchDeletePlayletReadRecord(@Body @NotNull BatchDeletePlayletReadRecordReq batchDeletePlayletReadRecordReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object batchUnlockConfirm(@Body @NotNull BatchUnlockConfirmRequest batchUnlockConfirmRequest, @NotNull Continuation<? super BaseResponse<BatchUnlockConfirmResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object batchUnlockOption(@Body @NotNull BatchUnlockOptionRequest batchUnlockOptionRequest, @NotNull Continuation<? super BaseResponse<BatchUnlockOptionResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object bookReviewSwitchRequest(@Body @NotNull BookReviewSwitchRequest bookReviewSwitchRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object byCardClassInfoRequest(@Body @NotNull BuyCardClassInfoRequest buyCardClassInfoRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object cardOverTurn(@Body @NotNull CardOverTurnRequest cardOverTurnRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object changeTaskCardUser(@Body @NotNull ChangeTaskCardUserReq changeTaskCardUserReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object chatAccess(@Body @NotNull ChatAccessReq chatAccessReq, @NotNull Continuation<? super BaseResponse<ChatAccessResp>> continuation);

    @POST(m.O)
    @Nullable
    Object chatAccess(@Body @NotNull ChatAccessRequest chatAccessRequest, @NotNull Continuation<? super BaseResponse<ChatAccessResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object checkInAppPurchase(@Body @NotNull CheckInAppPurchaseRequest checkInAppPurchaseRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object checkInAppPurchaseFailure(@Body @NotNull ReportAppPurchaseRequest reportAppPurchaseRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object checkIsEmailRegister(@Body @NotNull EmailIsItRegisteredReq emailIsItRegisteredReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object checkVersion(@Body @NotNull CheckVersionReq checkVersionReq, @NotNull Continuation<? super BaseResponse<CheckVersionRes>> continuation);

    @POST(m.O)
    @Nullable
    Object checkVesionAppso(@Body @NotNull CheckVesionAppsoRequest checkVesionAppsoRequest, @NotNull Continuation<? super BaseResponse<CheckVesionAppsoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object closePopupOperate(@Body @NotNull ClosePopupOperateRequest closePopupOperateRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object commentList(@Body @NotNull CommentListReq commentListReq, @NotNull Continuation<? super BaseResponse<CommentListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object commentSwitch(@Body @NotNull BookReviewSwitchReq bookReviewSwitchReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object commentZan(@Body @NotNull CommentZanReq commentZanReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object confirmOptin(@Body @NotNull ConfirmOptinRequest confirmOptinRequest, @NotNull Continuation<? super BaseResponse<ConfirmOptinListResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object consumeCoupon(@Body @NotNull ConsumeCouponRequest consumeCouponRequest, @NotNull Continuation<? super BaseResponse<ConsumeCouponResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object countAllTaskCard(@Body @NotNull CountAllTaskCardReq countAllTaskCardReq, @NotNull Continuation<? super BaseResponse<CountAllTaskCardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsClockIn(@Body @NotNull DailyTaskBillionPointsClockInReq dailyTaskBillionPointsClockInReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsClockInResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsDetail(@Body @NotNull DailyTaskBillionPointsDetailReq dailyTaskBillionPointsDetailReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsGiveUp(@Body @NotNull DailyTaskBillionPointsGiveUpReq dailyTaskBillionPointsGiveUpReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsHistoryDetailList(@Body @NotNull DailyTaskBillionPointsHistoryDetailListReq dailyTaskBillionPointsHistoryDetailListReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsHistoryDetailListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsHistoryJoinList(@Body @NotNull DailyTaskBillionPointsHistoryJoinListReq dailyTaskBillionPointsHistoryJoinListReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsHistoryJoinListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsInvestPointList(@Body @NotNull DailyTaskBillionPointsInvestPointListReq dailyTaskBillionPointsInvestPointListReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsInvestPointListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsJoin(@Body @NotNull DailyTaskBillionPointsJoinReq dailyTaskBillionPointsJoinReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsLastDetail(@Body @NotNull DailyTaskBillionPointsLastDetailReq dailyTaskBillionPointsLastDetailReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsLastDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsMyDetail(@Body @NotNull DailyTaskBillionPointsMyDetailReq dailyTaskBillionPointsMyDetailReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsMyDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsRevive(@Body @NotNull DailyTaskBillionPointsReviveReq dailyTaskBillionPointsReviveReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsReviveResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsScrollInfo(@Body @NotNull DailyTaskBillionPointsScrollInfoReq dailyTaskBillionPointsScrollInfoReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsScrollInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskBillionPointsTaskDetail(@Body @NotNull DailyTaskBillionPointsTaskDetailReq dailyTaskBillionPointsTaskDetailReq, @NotNull Continuation<? super BaseResponse<DailyTaskBillionPointsTaskDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskReservationAdd(@Body @NotNull DailyTaskReservationAddReq dailyTaskReservationAddReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskReservationDetail(@Body @NotNull DailyTaskReservationDetailReq dailyTaskReservationDetailReq, @NotNull Continuation<? super BaseResponse<DailyTaskReservationDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskReservationReceiveReward(@Body @NotNull DailyTaskReservationReceiveRewardReq dailyTaskReservationReceiveRewardReq, @NotNull Continuation<? super BaseResponse<DailyTaskReservationReceiveRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object dailyTaskReservationScrollInfo(@Body @NotNull DailyTaskReservationScrollInfoReq dailyTaskReservationScrollInfoReq, @NotNull Continuation<? super BaseResponse<DailyTaskReservationScrollInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object delHistory(@Body @NotNull DelHistoryRequest delHistoryRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object deleteBookComment(@Body @NotNull DeleteBookCommentRequest deleteBookCommentRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object deleteBookRack(@Body @NotNull DelBookRack delBookRack, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object deleteComment(@Body @NotNull DeleteCommentReq deleteCommentReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object deleteNovelParagraphComment(@Body @NotNull DeleteNovelParagraphCommentRequest deleteNovelParagraphCommentRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object deleteParagraphComment(@Body @NotNull DeleteParagraphCommentReq deleteParagraphCommentReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object deliveryAttribution(@Body @NotNull DeliveryAttributionReq deliveryAttributionReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object descriptionEvent(@Body @NotNull DescriptionEventReq descriptionEventReq, @NotNull Continuation<? super BaseResponse<DescriptionEventResp>> continuation);

    @POST(m.O)
    @Nullable
    Object detailShortSeries(@Body @NotNull DetailShortSeriesReq detailShortSeriesReq, @NotNull Continuation<? super BaseResponse<DetailShortSeriesResp>> continuation);

    @POST("api/v2/ad/device")
    @Nullable
    Object device(@Body @Nullable RequestBody requestBody, @NotNull Continuation<? super Call<ResponseBody>> continuation);

    @POST(m.O)
    @Nullable
    Object doReading(@Body @NotNull DoReadingReq doReadingReq, @NotNull Continuation<? super ResponseForChapterBean> continuation);

    @POST(m.O)
    @Nullable
    Object downloadChapter(@Body @NotNull ChapterDownloadReq chapterDownloadReq, @NotNull Continuation<? super ResponseForChapterBean> continuation);

    @POST(m.O)
    @Nullable
    Object earnPointAdReward(@Body @NotNull EarnPointAdRewardReq earnPointAdRewardReq, @NotNull Continuation<? super BaseResponse<ReceiveEarnPointRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object editUserInfo(@Body @NotNull EditUserinfoDetailedReq editUserinfoDetailedReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object editUserPhotoOSS(@Body @NotNull EditUserPhotoOSSReq editUserPhotoOSSReq, @NotNull Continuation<? super BaseResponse<EditUserPhotoOSSResp>> continuation);

    @POST(m.O)
    @Nullable
    Object effectivelyWatchedRecord(@Body @NotNull EffectivelyWatchedRecordReq effectivelyWatchedRecordReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object emailLogin(@Body @NotNull EmailLoginReq emailLoginReq, @NotNull Continuation<? super BaseResponse<UserInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object emailRegisterByCheckCode(@Body @NotNull EmailRegisterByCheckCodeReq emailRegisterByCheckCodeReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object emailResetPassword(@Body @NotNull EmailResetPasswordReq emailResetPasswordReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object emailSentCheckCode(@Body @NotNull EmailSentCheckCodeReq emailSentCheckCodeReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object emptyMessage(@Body @NotNull EmptyMessageReq emptyMessageReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object exposureAd(@Body @NotNull AdEventRequest adEventRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object facebookGoogleBindle(@Body @NotNull FacebookGoogleBindleReq facebookGoogleBindleReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object facebookGoogleLogin(@Body @NotNull FBGoogleLoginReq fBGoogleLoginReq, @NotNull Continuation<? super BaseResponse<UserInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object fbCheck(@Body @NotNull FBCheckRequest fBCheckRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object fbCheckFail(@Body @NotNull FbFailRequest fbFailRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object findBannerList(@Body @NotNull FindBannerListRequest findBannerListRequest, @NotNull Continuation<? super BaseResponse<FindBannerListResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object followAuthor(@Body @NotNull FollowAuthorReq followAuthorReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object getAdListPosition(@Body @NotNull AdListPosition adListPosition, @NotNull Continuation<? super BaseResponse<List<AdListPositionResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getAdResource(@Body @NotNull GetAdResourceReq getAdResourceReq, @NotNull Continuation<? super BaseResponse<GetAdResourceResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getAppPopList(@Body @NotNull AppPopupReq appPopupReq, @NotNull Continuation<? super BaseResponse<List<AppPopupResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getAppPopupList(@Body @NotNull GetAppPopupListRequest getAppPopupListRequest, @NotNull Continuation<? super BaseResponse<List<AppPopupResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getAppTaskState(@Body @NotNull GetAppTaskStateReq getAppTaskStateReq, @NotNull Continuation<? super BaseResponse<GetAppTaskStateResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getAppTaskState(@Body @NotNull GetAppTaskStateRequest getAppTaskStateRequest, @NotNull Continuation<? super BaseResponse<GetAppTaskStateResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getArticleShareUrl(@Body @NotNull GetArticleShareUrlRequest getArticleShareUrlRequest, @NotNull Continuation<? super BaseResponse<GetArticleShareUrlResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getAticleShareInfo(@Body @NotNull GetAticleShareInfoReq getAticleShareInfoReq, @NotNull Continuation<? super BaseResponse<List<GetShareInfoResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getAuthonHomePageInfo(@Body @NotNull GetAuthonHomePageInfoReq getAuthonHomePageInfoReq, @NotNull Continuation<? super BaseResponse<Author>> continuation);

    @POST(m.O)
    @Nullable
    Object getAuthonNovelList(@Body @NotNull GetAuthonNovelListReq getAuthonNovelListReq, @NotNull Continuation<? super BaseResponse<AuthorContent>> continuation);

    @POST(m.O)
    @Nullable
    Object getAuthorFollow(@Body @NotNull GetUserFavoriteAuthorsReq getUserFavoriteAuthorsReq, @NotNull Continuation<? super BaseResponse<GetUserFavoriteAuthorsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getBookRack(@Body @NotNull GetUserFavoriteNovelsReq getUserFavoriteNovelsReq, @NotNull Continuation<? super BaseResponse<GetUserFavoriteNovelsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getBookTypeTopList(@Body @NotNull GetBookTypeTopListReq getBookTypeTopListReq, @NotNull Continuation<? super BaseResponse<GetBookTypeTopListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getBuyPointData(@Body @NotNull BuyPointDataReq buyPointDataReq, @NotNull Continuation<? super BaseResponse<BuyPointResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getChapterComments(@Body @NotNull GetMyChapterCommendsReq getMyChapterCommendsReq, @NotNull Continuation<? super BaseResponse<List<MyChapterComment>>> continuation);

    @POST(m.O)
    @Nullable
    Object getConfiguration(@Body @NotNull GetConfiguration getConfiguration, @NotNull Continuation<? super BaseResponse<List<GetConfigurationBean>>> continuation);

    @POST(m.O)
    @Nullable
    Object getCouponRewardsMessage(@Body @NotNull CouponRewardsMessageReq couponRewardsMessageReq, @NotNull Continuation<? super BaseResponse<CouponRewardsMessageResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getDownloadChapterList(@Body @NotNull ChapterDownloadListReq chapterDownloadListReq, @NotNull Continuation<? super BaseResponse<ChapterListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getEarnPointsReward(@Body @NotNull GetEarnPointsRewardReq getEarnPointsRewardReq, @NotNull Continuation<? super BaseResponse<GetEarnPointsRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getFindInitInformation(@Body @NotNull GetFindInitInformationReq getFindInitInformationReq, @NotNull Continuation<? super BaseResponse<GetFindInitInformationResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getFindNewestNovelList(@Body @NotNull GetFindNewestNovelListReq getFindNewestNovelListReq, @NotNull Continuation<? super BaseResponse<GetFindNewestNovelListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getFindRecommendAuthor(@Body @NotNull GetFindRecommendAuthorListReq getFindRecommendAuthorListReq, @NotNull Continuation<? super BaseResponse<GetFindRecommendAuthorListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getHomePageFloatInfo(@Body @NotNull GetHomePageFloatInfoReq getHomePageFloatInfoReq, @NotNull Continuation<? super BaseResponse<GetHomePageFloatInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getHomePageTaskInfo(@Body @NotNull GetHomePageTaskInfoReq getHomePageTaskInfoReq, @NotNull Continuation<? super BaseResponse<GetHomePageTaskInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getHomePageTaskList(@Body @NotNull GetHomePageTaskListReq getHomePageTaskListReq, @NotNull Continuation<? super BaseResponse<GetHomePageTaskListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getHotComment(@Body @NotNull GetFindHotCommendListReq getFindHotCommendListReq, @NotNull Continuation<? super BaseResponse<List<HotComment>>> continuation);

    @POST(m.O)
    @Nullable
    Object getIncentiveGold(@Body @NotNull GetIncentiveGoldReq getIncentiveGoldReq, @NotNull Continuation<? super BaseResponse<GetIncentiveGoldResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getLackCardNameList(@Body @NotNull GetLackCardNameListReq getLackCardNameListReq, @NotNull Continuation<? super BaseResponse<GetLackCardNameListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getLanguageList(@Body @NotNull GetLanguageListReq getLanguageListReq, @NotNull Continuation<? super BaseResponse<GetLanguageListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getLastRead(@Body @NotNull GetLastReadReq getLastReadReq, @NotNull Continuation<? super BaseResponse<GetLastReadResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getMenuBeans(@Body @NotNull GetMyPageMenuReq getMyPageMenuReq, @NotNull Continuation<? super BaseResponse<List<GetMyPageMenuItemBean>>> continuation);

    @POST(m.O)
    @Nullable
    Object getMessageList(@Body @NotNull MessageListReq messageListReq, @NotNull Continuation<? super BaseResponse<List<MessageListResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getMyCommentList(@Body @NotNull GetMyNovelCommendListReq getMyNovelCommendListReq, @NotNull Continuation<? super BaseResponse<List<MyNovelComment>>> continuation);

    @POST(m.O)
    @Nullable
    Object getMyInfo(@Body @NotNull GetMyInfo getMyInfo, @NotNull Continuation<? super BaseResponse<UserInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object getMyReadHistory(@Body @NotNull GetMyReadHistoryReq getMyReadHistoryReq, @NotNull Continuation<? super BaseResponse<List<MyReadHistoryBean>>> continuation);

    @POST(m.O)
    @Nullable
    Object getNoticeList(@Body @NotNull NoticePageListReq noticePageListReq, @NotNull Continuation<? super BaseResponse<List<NoticePageListResponse>>> continuation);

    @POST(m.O)
    @Nullable
    Object getNoticePageList(@Body @NotNull NoticePageListReq noticePageListReq, @NotNull Continuation<? super BaseResponse<List<NoticePageListRes>>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelCatalogList(@Body @NotNull GetNovelCatalogListReq getNovelCatalogListReq, @NotNull Continuation<? super BaseResponse<List<GetNovelCatalogListResp>>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelCommentsWithMe(@Body @NotNull getNovelCommendListWithMeReq getnovelcommendlistwithmereq, @NotNull Continuation<? super BaseResponse<NovelCommentListWithMeResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelDetailInfoReq(@Body @NotNull GetNovelDetailInfoReq getNovelDetailInfoReq, @NotNull Continuation<? super BaseResponse<GetNovelDetailInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelParagraphCommentTopTabInfo(@Body @NotNull GetNovelParagraphCommentTopTabInfoReq getNovelParagraphCommentTopTabInfoReq, @NotNull Continuation<? super BaseResponse<GetNovelParagraphCommentTopTabInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelRelatedPlaylets(@Body @NotNull GetNovelRelatedPlayletsReq getNovelRelatedPlayletsReq, @NotNull Continuation<? super BaseResponse<GetNovelRelatedPlayletsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getNovelShareUrl(@Body @NotNull GetNovelShareUrlReq getNovelShareUrlReq, @NotNull Continuation<? super BaseResponse<GetNovelShareUrlResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getOwnWallTaskInfo(@Body @NotNull GetOwnWallTaskInfoReq getOwnWallTaskInfoReq, @NotNull Continuation<? super BaseResponse<List<GetOwnWallTaskInfoResp>>> continuation);

    @POST(m.O)
    @Nullable
    Object getParagraphComment(@Body @NotNull GetNovelParagraphCommentListReq getNovelParagraphCommentListReq, @NotNull Continuation<? super BaseResponse<GetNovelParagraphCommentListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getPlayIntegrityNonce(@Body @NotNull GetPlayIntegrityNonceRequest getPlayIntegrityNonceRequest, @NotNull Continuation<? super BaseResponse<GetPlayIntegrityNonceResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getPlayletFavorites(@Body @NotNull GetPlayletFavoritesRackReq getPlayletFavoritesRackReq, @NotNull Continuation<? super BaseResponse<ShortVideoListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getPlayletShareUrl(@Body @NotNull GetPlayletShareUrlReq getPlayletShareUrlReq, @NotNull Continuation<? super BaseResponse<GetNovelShareUrlResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getRecommendList(@Body @NotNull RecommendReq recommendReq, @NotNull Continuation<? super BaseResponse<RecommendPageResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getRewardConfiguration(@Body @NotNull RewardConfigurationReq rewardConfigurationReq, @NotNull Continuation<? super BaseResponse<PointsConfiguration>> continuation);

    @POST(m.O)
    @Nullable
    Object getShowChatConfig(@Body @NotNull GetShowChatConfigtReq getShowChatConfigtReq, @NotNull Continuation<? super BaseResponse<GetShowChatConfigResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getSignInList(@Body @NotNull SignInListRequest signInListRequest, @NotNull Continuation<? super BaseResponse<SignInListResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getTaskCardContent(@Body @NotNull GetTaskCardContentReq getTaskCardContentReq, @NotNull Continuation<? super BaseResponse<GetTaskCardContentResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getTaskCenterBoxList(@Body @NotNull TaskCenterBoxListRequest taskCenterBoxListRequest, @NotNull Continuation<? super BaseResponse<TaskCenterBoxListResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object getTopRatedShort(@Body @NotNull GetTopRatedShortReq getTopRatedShortReq, @NotNull Continuation<? super BaseResponse<ShortVideoListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getUserCorrectionRewardConfig(@Body @NotNull GetUserCorrectionRewardConfigReq getUserCorrectionRewardConfigReq, @NotNull Continuation<? super BaseResponse<GetUserCorrectionRewardConfigResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getUserFirstTaskInfo(@Body @NotNull GetUserFirstTaskInfoReq getUserFirstTaskInfoReq, @NotNull Continuation<? super BaseResponse<GetUserFirstTaskInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getUserIsRewardWaitReceive(@Body @NotNull GetUserIsRewardWaitReceiveReq getUserIsRewardWaitReceiveReq, @NotNull Continuation<? super BaseResponse<GetUserIsRewardWaitReceiveResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getUserParagraphCorrectionList(@Body @NotNull GetUserParagraphCorrectionListReq getUserParagraphCorrectionListReq, @NotNull Continuation<? super BaseResponse<GetUserParagraphCorrectionListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object getViewAuthorHistory(@Body @NotNull CollectionMediaHistoryListReq collectionMediaHistoryListReq, @NotNull Continuation<? super BaseResponse<List<AuthorFollow>>> continuation);

    @POST(m.O)
    @Nullable
    Object getWapPageMenu(@Body @NotNull GetWapPageMenu getWapPageMenu, @NotNull Continuation<? super BaseResponse<List<GetMyPageMenuItemBean>>> continuation);

    @POST(m.O)
    @Nullable
    Object giveBubbleRewards(@Body @NotNull GiveBubbleRewardsReq giveBubbleRewardsReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object googleDecryAndVer(@Body @NotNull GoogleDecryAndVerRequest googleDecryAndVerRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object gtMyApprenticeNumRequest(@Body @NotNull GetMyApprenticeNumRequest getMyApprenticeNumRequest, @NotNull Continuation<? super BaseResponse<GetMyApprenticeNumResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object guessLikeNovels(@Body @NotNull HomeNovelPlayLetsReq homeNovelPlayLetsReq, @NotNull Continuation<? super BaseResponse<GuessLikeNovelsRespParent>> continuation);

    @POST(m.O)
    @Nullable
    Object guessULike(@Body @NotNull GuessULikeReq guessULikeReq, @NotNull Continuation<? super BaseResponse<GuessLikeResp>> continuation);

    @POST("event/novalOperateLog")
    @Nullable
    Object homePageTaskLog(@Body @Nullable RequestBody requestBody, @NotNull Continuation<? super Call<ResponseBody>> continuation);

    @POST(m.O)
    @Nullable
    Object homeRankingList(@Body @NotNull HomeRankingListReq homeRankingListReq, @NotNull Continuation<? super BaseResponse<HomeRankingListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object homepageCouponPopupReq(@Body @NotNull HomepageCouponPopupReq homepageCouponPopupReq, @NotNull Continuation<? super BaseResponse<HomepageCouponPopupResp>> continuation);

    @POST(m.O)
    @Nullable
    Object insertHandInIntegralWall(@Body @NotNull InsertHandInIntegralWallReq insertHandInIntegralWallReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object isJoinReadChallengeTask(@Body @NotNull IsJoinReadChallengeTaskReq isJoinReadChallengeTaskReq, @NotNull Continuation<? super BaseResponse<IsJoinReadChallengeTaskResp>> continuation);

    @POST(m.O)
    @Nullable
    Object issueCardRequest(@Body @NotNull IssueCardRequest issueCardRequest, @NotNull Continuation<? super BaseResponse<IssueCardItem>> continuation);

    @POST(m.O)
    @Nullable
    Object joinReadChallenge(@Body @NotNull JoinReadChallengeReq joinReadChallengeReq, @NotNull Continuation<? super BaseResponse<JoinReadChallengeResp>> continuation);

    @POST(m.O)
    @Nullable
    Object lastTimeShortSeries(@Body @NotNull LastTimeShortSeriesReq lastTimeShortSeriesReq, @NotNull Continuation<? super BaseResponse<ShortVideoPlay>> continuation);

    @POST(m.O)
    @Nullable
    Object likeNovels(@Body @NotNull LikeNovelsReq likeNovelsReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object likePlaylets(@Body @NotNull LikePlayletsReq likePlayletsReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object listShortPlaysHistory(@Body @NotNull ListShortPlaysHistoryReq listShortPlaysHistoryReq, @NotNull Continuation<? super BaseResponse<ShortVideoListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object luckyAdRewardAmount(@Body @NotNull LuckyAdRewardAmountReq luckyAdRewardAmountReq, @NotNull Continuation<? super BaseResponse<LuckyAdRewardAmountResp>> continuation);

    @POST(m.O)
    @Nullable
    Object messageDotRedReq(@Body @NotNull MessageDotRedReq messageDotRedReq, @NotNull Continuation<? super BaseResponse<MessageDotRedResp>> continuation);

    @POST(m.O)
    @Nullable
    Object mulRewardConfigReceive(@Body @NotNull MulRewardConfigReceiveReq mulRewardConfigReceiveReq, @NotNull Continuation<? super BaseResponse<DailyTaskReservationReceiveRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object newShortSeries(@Body @NotNull NewShortSeriesReq newShortSeriesReq, @NotNull Continuation<? super BaseResponse<ShortVideoListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object novelDetailCommentsList(@Body @NotNull QueryNovelDetailCommentsReq queryNovelDetailCommentsReq, @NotNull Continuation<? super BaseResponse<NovelDetailCommentsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object novelRankingList(@Body @NotNull NovelRankingListReq novelRankingListReq, @NotNull Continuation<? super BaseResponse<NovelRankingListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object novelRankingMember(@Body @NotNull NovelRankingMemberReq novelRankingMemberReq, @NotNull Continuation<? super BaseResponse<NovelRankingMemberResp>> continuation);

    @POST(m.O)
    @Nullable
    Object openScreenShowTime(@Body @NotNull OpenScreenShowTimeRequest openScreenShowTimeRequest, @NotNull Continuation<? super BaseResponse<OpenScreenAdvResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object pangelAdConfig(@Body @NotNull PangelAdConfigReq pangelAdConfigReq, @NotNull Continuation<? super BaseResponse<PangelAdConfigResp>> continuation);

    @POST(m.O)
    @Nullable
    Object playLetZanLike(@Body @NotNull PlayLetZanLikeReq playLetZanLikeReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object pointsRatio(@Body @NotNull PointsRatioReq pointsRatioReq, @NotNull Continuation<? super BaseResponse<PointsRatioResp>> continuation);

    @POST(m.O)
    @Nullable
    Object popularShortSeries(@Body @NotNull PopularShortSeriesReq popularShortSeriesReq, @NotNull Continuation<? super BaseResponse<ShortVideoListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object preloadPlayletInfo(@Body @NotNull PreloadPlayletInfoReq preloadPlayletInfoReq, @NotNull Continuation<? super BaseResponse<PlayletInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object queryBubble(@Body @NotNull QueryBubbleReq queryBubbleReq, @NotNull Continuation<? super BaseResponse<QueryBubbleResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryCardClassInfo(@Body @NotNull QueryCardClassInfoReq queryCardClassInfoReq, @NotNull Continuation<? super BaseResponse<BuyPointResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryCommentNum(@Body @NotNull QueryCommentNumReq queryCommentNumReq, @NotNull Continuation<? super BaseResponse<QueryCommentNumResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryCountry(@Body @NotNull QueryCountryByReq queryCountryByReq, @NotNull Continuation<? super BaseResponse<AvailableCountry>> continuation);

    @POST(m.O)
    @Nullable
    Object queryDefaultNovel(@Body @NotNull QueryNovelTagRequest queryNovelTagRequest, @NotNull Continuation<? super BaseResponse<QueryNovelTagResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryDetectionErrorCorrection(@Body @NotNull QueryDetectionErrorCorrectionReq queryDetectionErrorCorrectionReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object queryEarnPointTaskList(@Body @NotNull QueryEarnPointTaskListReq queryEarnPointTaskListReq, @NotNull Continuation<? super BaseResponse<QueryEarnPointTaskListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryHeChengTaskDetail(@Body @NotNull QueryHeChengTaskDetailReq queryHeChengTaskDetailReq, @NotNull Continuation<? super BaseResponse<QueryHeChengTaskDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryHistory(@Body @NotNull QueryHistoryRequest queryHistoryRequest, @NotNull Continuation<? super BaseResponse<QueryHistoryResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryNovelTagList(@Body @NotNull QueryNovelTagReq queryNovelTagReq, @NotNull Continuation<? super BaseResponse<BookTagResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryParagraphInformationRequest(@Body @NotNull QueryParagraphInformationRequest queryParagraphInformationRequest, @NotNull Continuation<? super BaseResponse<QueryParagraphInformationResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryPrivacyUpdate(@Body @NotNull QueryPrivacyUpdateReq queryPrivacyUpdateReq, @NotNull Continuation<? super BaseResponse<QueryPrivacyUpdateRes>> continuation);

    @POST(m.O)
    @Nullable
    Object queryReadChallengeDetailReq(@Body @NotNull QueryReadChallengeDetailReq queryReadChallengeDetailReq, @NotNull Continuation<? super BaseResponse<QueryReadChallengeDetailResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryReadRewardReq(@Body @NotNull QueryReadRewardReq queryReadRewardReq, @NotNull Continuation<? super BaseResponse<QueryReadRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object querySearch(@Body @NotNull QuerySearchRequest querySearchRequest, @NotNull Continuation<? super BaseResponse<QuerySearchResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryShiWanList(@Body @NotNull QueryShiWanListRequest queryShiWanListRequest, @NotNull Continuation<? super BaseResponse<QueryShiWanListResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryShiWanMultipleDetailRequest(@Body @NotNull QueryShiWanMultipleDetailRequest queryShiWanMultipleDetailRequest, @NotNull Continuation<? super BaseResponse<QueryShiWanMultipleDetailResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryShiWanTopDetail(@Body @NotNull QueryShiWanTopDetailRequest queryShiWanTopDetailRequest, @NotNull Continuation<? super BaseResponse<QueryShiWanTopDetailResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object querySubscription(@Body @NotNull QuerySubscriptionReq querySubscriptionReq, @NotNull Continuation<? super BaseResponse<BuyPointResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryTaskCardList(@Body @NotNull QueryTaskCardListReq queryTaskCardListReq, @NotNull Continuation<? super BaseResponse<QueryTaskCardListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryTaskCardNumRequest(@Body @NotNull QueryTaskCardNumRequest queryTaskCardNumRequest, @NotNull Continuation<? super BaseResponse<QueryTaskCardNumResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryTaskCardRecordGive(@Body @NotNull QueryTaskCardRecordGiveReq queryTaskCardRecordGiveReq, @NotNull Continuation<? super BaseResponse<QueryTaskCardRecordReceivedResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryTaskCardRecordReceive(@Body @NotNull QueryTaskCardRecordReceivedReq queryTaskCardRecordReceivedReq, @NotNull Continuation<? super BaseResponse<QueryTaskCardRecordReceivedResp>> continuation);

    @POST(m.O)
    @Nullable
    Object queryUserCommentStatus(@Body @NotNull QueryUserCommentStatusReq queryUserCommentStatusReq, @NotNull Continuation<? super BaseResponse<GetNovelParagraphCommentTopTabInfoResp.ForbiddenInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object queryUserMyDailyTaskWap(@Body @NotNull QueryUserMyDailyTaskWapRequest queryUserMyDailyTaskWapRequest, @NotNull Continuation<? super BaseResponse<QueryUserMyDailyTaskWapResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryUserMyNewTaskWap(@Body @NotNull QueryUserMyNewTaskWapRequest queryUserMyNewTaskWapRequest, @NotNull Continuation<? super BaseResponse<QueryUserMyNewTaskWapResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object queryXianShiTaskWap(@Body @NotNull QueryXianShiTaskWapRequest queryXianShiTaskWapRequest, @NotNull Continuation<? super BaseResponse<QueryXianShiTaskWapResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object randomPlaylet(@Body @NotNull RandomPlayletReq randomPlayletReq, @NotNull Continuation<? super BaseResponse<ShortVideoPlay>> continuation);

    @POST(m.O)
    @Nullable
    Object randomPlayletList(@Body @NotNull RandomPlayletListReq randomPlayletListReq, @NotNull Continuation<? super BaseResponse<RandomPlayletListResp>> continuation);

    @POST(m.O)
    @Nullable
    Object readCurrentChapter(@Body @NotNull ReadCurrentChapterReq readCurrentChapterReq, @NotNull Continuation<? super ResponseForChapterBean> continuation);

    @POST(m.O)
    @Nullable
    Object readPageAdFree(@Body @NotNull ReadPageAdFreeReq readPageAdFreeReq, @NotNull Continuation<? super BaseResponse<ReadPageAdFreeResp>> continuation);

    @POST(m.O)
    @Nullable
    Object receiveEarnPointReward(@Body @NotNull ReceiveEarnPointRewardReq receiveEarnPointRewardReq, @NotNull Continuation<? super BaseResponse<ReceiveEarnPointRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object receiveShiWanMultipleBoxRequest(@Body @NotNull ReceiveShiWanMultipleBoxRequest receiveShiWanMultipleBoxRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object recommendedListBottom(@Body @NotNull RecommendedListBottomReq recommendedListBottomReq, @NotNull Continuation<? super BaseResponse<RecommendedListBottomResp>> continuation);

    @POST(m.O)
    @Nullable
    Object recording(@Body @NotNull RecordingReq recordingReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object removeCollect(@Body @NotNull RemoveCollectReq removeCollectReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object removeMyFollowAuthor(@Body @NotNull RemoveMyFollowAuthorReq removeMyFollowAuthorReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object removePlayletFavorites(@Body @NotNull RemovePlayletFavoritesReq removePlayletFavoritesReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object reportAll(@Body @NotNull ReportAllReq reportAllReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveAdMobAdvertisingValue(@Body @NotNull SaveAdMobAdvertisingValueReq saveAdMobAdvertisingValueReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveAdvertisingValue(@Body @NotNull SaveAdDataRequest saveAdDataRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object saveAndroidRunEnvironment(@Body @NotNull SaveAndroidRunEnvironmentRequest saveAndroidRunEnvironmentRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveBookReward(@Body @NotNull SaveBookRewardReq saveBookRewardReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object saveChannelOriginalInfo(@Body @NotNull SaveChannelOriginalInfoRequest saveChannelOriginalInfoRequest, @NotNull Continuation<? super BaseResponse<SaveChannelOriginalInfoRes>> continuation);

    @POST(m.O)
    @Nullable
    Object saveChapterQuestionAnswer(@Body @NotNull SaveChapterQuestionAnswerReq saveChapterQuestionAnswerReq, @NotNull Continuation<? super BaseResponse<AnswerResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object saveChapterQuestionDouble(@Body @NotNull SaveChapterQuestionDoubleReq saveChapterQuestionDoubleReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveDaBfFlowNum(@Body @NotNull SaveDaBfFlowNumRequest saveDaBfFlowNumRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveIncentiveVideoReward(@Body @NotNull SaveIncentiveVideoRewardRequest saveIncentiveVideoRewardRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveInterGrityError(@Body @NotNull SaveInterGrityErrorRequest saveInterGrityErrorRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveMaxAdvertisingValue(@Body @NotNull SaveMaxAdvertisingValueReq saveMaxAdvertisingValueReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveNovelCommend(@Body @NotNull SaveNovelCommentReq saveNovelCommentReq, @NotNull Continuation<? super BaseResponse<UploadCommentResp>> continuation);

    @POST(m.O)
    @Nullable
    Object saveNovelLanguage(@Body @NotNull SaveUserNovelLanguageReq saveUserNovelLanguageReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object saveNovelShareRecord(@Body @NotNull SaveNovelShareRecordReq saveNovelShareRecordReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object saveNovelTranslateScore(@Body @NotNull SaveNovelTranslateScoreReq saveNovelTranslateScoreReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveOfferwallOperateInfo(@Body @NotNull SaveOfferwallOperateInfoReq saveOfferwallOperateInfoReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object savePangelAdvertisingValue(@Body @NotNull SavePangelAdvertisingValueReq savePangelAdvertisingValueReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveReadChallengeTaskTime(@Body @NotNull SaveReadChallengeTaskTimeReq saveReadChallengeTaskTimeReq, @NotNull Continuation<? super BaseResponse<SaveReadChallengeTaskTimeResp>> continuation);

    @POST(m.O)
    @Nullable
    Object saveReadRecord(@Body @NotNull SaveReadRecordReq saveReadRecordReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveReadRewardReq(@Body @NotNull SaveReadRewardReq saveReadRewardReq, @NotNull Continuation<? super BaseResponse<SaveReadRewardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object saveReceiveReward(@Body @NotNull SaveReceiveRewardRequest saveReceiveRewardRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveShareInfo(@Body @NotNull SaveShareInfoReq saveShareInfoReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveTopOnAdvertisingValue(@Body @NotNull SaveTopOnAdvertisingValueReq saveTopOnAdvertisingValueReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveUserParagraphCorrection(@Body @NotNull SaveUserParagraphCorrectionReq saveUserParagraphCorrectionReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object saveUserVoteCorrection(@Body @NotNull SaveUserVoteCorrectionReq saveUserVoteCorrectionReq, @NotNull Continuation<? super BaseResponse<VoteResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object saveUserVoteOriginal(@Body @NotNull SaveUserVoteOriginalReq saveUserVoteOriginalReq, @NotNull Continuation<? super BaseResponse<VoteResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object saveWatchHistory(@Body @NotNull SaveWatchHistoryReq saveWatchHistoryReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object saveWatchResolution(@Body @NotNull SaveWatchResolutionReq saveWatchResolutionReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object sendParagraphComment(@Body @NotNull SendParagraphCommentReq sendParagraphCommentReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object showOpenScreenAdv(@Body @NotNull ShowOpenScreenAdvRequest showOpenScreenAdvRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object signIn(@Body @NotNull SignInSuccessfullyRequest signInSuccessfullyRequest, @NotNull Continuation<? super BaseResponse<SignInSuccessfullyResponse>> continuation);

    @POST(m.O)
    @Nullable
    Object subscribeCoupons(@Body @NotNull SubscribeCouponsReq subscribeCouponsReq, @NotNull Continuation<? super BaseResponse<SubscribeCouponsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object subscriptionSwitch(@Body @NotNull SubscriptionSwitchReq subscriptionSwitchReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object synthesisCard(@Body @NotNull SynthesisCardRequest synthesisCardRequest, @NotNull Continuation<? super BaseResponse<SynthesisCardResp>> continuation);

    @POST(m.O)
    @Nullable
    Object topSearchedNovels(@Body @NotNull TopSearchedNovelsReq topSearchedNovelsReq, @NotNull Continuation<? super BaseResponse<TopSearchedNovelsResp>> continuation);

    @POST(m.O)
    @Nullable
    Object unlockShortSeries(@Body @NotNull UnlockShortSeriesReq unlockShortSeriesReq, @NotNull Continuation<? super BaseResponse<PlayletInfo>> continuation);

    @POST(m.O)
    @Nullable
    Object updateCommendZan(@Body @NotNull UpdateCommendZanRequest updateCommendZanRequest, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object updateMessageRead(@Body @NotNull UpdateMessageReadReq updateMessageReadReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object updateNoticeRead(@Body @NotNull UpdateNoticeIsReadReq updateNoticeIsReadReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object updateNovelParagraphCommentZanState(@Body @NotNull UpdateNovelParagraphCommentZanStateRequest updateNovelParagraphCommentZanStateRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object updateUserGooglePushToken(@Body @NotNull UpdateUserGooglePushTokenReq updateUserGooglePushTokenReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object uploadLoginException(@Body @NotNull SaveLoginExceptionReq saveLoginExceptionReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object userReceiveReadChallengeBoxReq(@Body @NotNull UserReceiveReadChallengeBoxReq userReceiveReadChallengeBoxReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object userReceiveShiWanPaiHangBaoXiang(@Body @NotNull UserReceiveShiWanPaiHangBaoXiangRequest userReceiveShiWanPaiHangBaoXiangRequest, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @POST(m.O)
    @Nullable
    Object voteCooldownStart(@Body @NotNull VoteCooldownStartReq voteCooldownStartReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object votePopupInfo(@Body @NotNull VotePopupInfoReq votePopupInfoReq, @NotNull Continuation<? super BaseResponse<VotePopupInfoResp>> continuation);

    @POST(m.O)
    @Nullable
    Object voteSubmit(@Body @NotNull VoteSubmitReq voteSubmitReq, @NotNull Continuation<? super BaseResponse<String>> continuation);

    @POST(m.O)
    @Nullable
    Object zanParagraphComment(@Body @NotNull ParagraphCommentZanStateReq paragraphCommentZanStateReq, @NotNull Continuation<? super BaseResponse<Object>> continuation);
}
