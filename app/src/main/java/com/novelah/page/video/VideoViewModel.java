package com.novelah.page.video;

import androidx.lifecycle.MutableLiveData;
import androidx.mediarouter.media.MediaRouter;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.DetailShortSeriesReq;
import com.novelah.net.request.EffectivelyWatchedRecordReq;
import com.novelah.net.request.GetMyInfo;
import com.novelah.net.request.PlayLetZanLikeReq;
import com.novelah.net.request.PreloadPlayletInfoReq;
import com.novelah.net.request.QueryCommentNumReq;
import com.novelah.net.request.RandomPlayletListReq;
import com.novelah.net.request.RandomPlayletReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.request.SaveWatchHistoryReq;
import com.novelah.net.request.SaveWatchResolutionReq;
import com.novelah.net.request.UnlockShortSeriesReq;
import com.novelah.net.request.VotePopupInfoReq;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.PlayletInfo;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.net.response.RandomPlayletListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.VotePopupInfoResp;
import com.novelah.page.me.MeRepository;
import com.novelah.page.read.entity.QueryReadRewardReq;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u000206J\u0010\u00108\u001a\u0002042\b\b\u0002\u00109\u001a\u00020:J\u001e\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020:J\u0016\u0010?\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001aJ\u0016\u0010@\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001aJ\u0016\u0010A\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001aJ\u0016\u0010B\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001aJ\u000e\u0010C\u001a\u0002042\u0006\u00105\u001a\u000206J\u0016\u0010D\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010E\u001a\u00020FJ\u0006\u0010G\u001a\u000204J\u000e\u0010H\u001a\u0002042\u0006\u00105\u001a\u000206J\u001e\u0010I\u001a\u0002042\u0006\u0010J\u001a\u00020K2\u0006\u00105\u001a\u0002062\u0006\u0010L\u001a\u000206J\u0016\u0010M\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010L\u001a\u000206J\u000e\u0010N\u001a\u0002042\u0006\u00105\u001a\u000206J\u0016\u0010O\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010L\u001a\u000206J\u0016\u0010P\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010L\u001a\u000206J \u0010Q\u001a\u0002042\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u001a2\b\b\u0002\u0010R\u001a\u00020:R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0013R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0013R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0013R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0013R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0013¨\u0006S"}, d2 = {"Lcom/novelah/page/video/VideoViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "meRepository", "Lcom/novelah/page/me/MeRepository;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "videoRepository", "Lcom/novelah/page/video/VideoRepository;", "getVideoRepository", "()Lcom/novelah/page/video/VideoRepository;", "videoRepository$delegate", "vmDetailShortSeriesResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/DetailShortSeriesResp;", "getVmDetailShortSeriesResp", "()Landroidx/lifecycle/MutableLiveData;", "setVmDetailShortSeriesResp", "(Landroidx/lifecycle/MutableLiveData;)V", "vmUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "getVmUserInfo", "vmQueryPlayletInfo", "Lcom/novelah/net/response/PlayletInfo;", "getVmQueryPlayletInfo", "vmCheckPlayletInfoIsVip", "getVmCheckPlayletInfoIsVip", "vmUnlockPlayletInfo", "getVmUnlockPlayletInfo", "vmQueryReadRewardResp", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "getVmQueryReadRewardResp", "vmNextShortVideoPlay", "Lcom/novelah/net/response/ShortVideoPlay;", "getVmNextShortVideoPlay", "vmRandomPlayletListResp", "Lcom/novelah/net/response/RandomPlayletListResp;", "getVmRandomPlayletListResp", "vmQueryCommentNumResp", "Lcom/novelah/net/response/QueryCommentNumResp;", "getVmQueryCommentNumResp", "vmPreloadPlayletInfo", "getVmPreloadPlayletInfo", "vmVotePopupInfoResp", "Lcom/novelah/net/response/VotePopupInfoResp;", "getVmVotePopupInfoResp", "vmNextVotePopupInfoResp", "getVmNextVotePopupInfoResp", "initData", "", "playletId", "", "playNo", "getUserInfo", "isUnlock", "", "unlockShortSeries", "detailShortSeriesResp", "playletInfo", "isAdVideo", "queryShortSeries", "checkShortSeriesIsvip", "preloadPlayletInfo", "saveLastRead", "addMyCollect", "playLetZanLike", "playletZan", "", "queryReadReward", "removePlayletFavorites", "saveWatchResolution", "episodesQuality", "", "playletEpisodesId", "effectivelyWatchedRecord", "randomPlayletList", "randomPlaylet", "queryCommentNum", "votePopupInfo", "isLoadNext", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.video.l丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VideoViewModel.meRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: videoRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.video.丨1丨iIl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VideoViewModel.videoRepository_delegate$lambda$1();
        }
    });

    @NotNull
    private MutableLiveData<DetailShortSeriesResp> vmDetailShortSeriesResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<UserInfo> vmUserInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<PlayletInfo> vmQueryPlayletInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<PlayletInfo> vmCheckPlayletInfoIsVip = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<PlayletInfo> vmUnlockPlayletInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryReadRewardResp> vmQueryReadRewardResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<ShortVideoPlay> vmNextShortVideoPlay = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<RandomPlayletListResp> vmRandomPlayletListResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryCommentNumResp> vmQueryCommentNumResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<PlayletInfo> vmPreloadPlayletInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<VotePopupInfoResp> vmVotePopupInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<VotePopupInfoResp> vmNextVotePopupInfoResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$addMyCollect$1", f = "VideoViewModel.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                AddPlayletFavoritesReq addPlayletFavoritesReq = new AddPlayletFavoritesReq(this.$playletId);
                this.label = 1;
                obj = apiService.addPlayletFavorites(addPlayletFavoritesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$checkShortSeriesIsvip$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$checkShortSeriesIsvip$1", f = "VideoViewModel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30851 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30851(DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, Continuation<? super C30851> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = detailShortSeriesResp;
            this.$playletInfo = playletInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30851(this.$detailShortSeriesResp, this.$playletInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30851) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                UnlockShortSeriesReq unlockShortSeriesReq = new UnlockShortSeriesReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getThirdPlayletId(), this.$playletInfo.getPlayletEpisodesId(), UnlockShortSeriesReq.INSTANCE.getQUERYUNLOCK(), "fameink");
                this.label = 1;
                obj = videoRepository.unlockShortSeries(unlockShortSeriesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PlayletInfo playletInfo = (PlayletInfo) obj;
            playletInfo.setEpisodesNo(this.$playletInfo.getEpisodesNo());
            VideoViewModel.this.getVmCheckPlayletInfoIsVip().setValue(playletInfo);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$effectivelyWatchedRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$effectivelyWatchedRecord$1", f = "VideoViewModel.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30871 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$effectivelyWatchedRecord$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/example/mvvm/baseNet/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$effectivelyWatchedRecord$1$1", f = "VideoViewModel.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06651 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
            final /* synthetic */ long $playletEpisodesId;
            final /* synthetic */ long $playletId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06651(long j, long j2, Continuation<? super C06651> continuation) {
                super(1, continuation);
                this.$playletId = j;
                this.$playletEpisodesId = j2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06651(this.$playletId, this.$playletEpisodesId, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
                return ((C06651) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                EffectivelyWatchedRecordReq effectivelyWatchedRecordReq = new EffectivelyWatchedRecordReq(this.$playletId, this.$playletEpisodesId);
                this.label = 1;
                Object objEffectivelyWatchedRecord = apiService.effectivelyWatchedRecord(effectivelyWatchedRecordReq, this);
                if (objEffectivelyWatchedRecord == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objEffectivelyWatchedRecord;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30871(long j, long j2, Continuation<? super C30871> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30871(this.$playletId, this.$playletEpisodesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30871) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(VideoViewModel.this, null, new C06651(this.$playletId, this.$playletEpisodesId, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$getUserInfo$1", f = "VideoViewModel.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30881 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isUnlock;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30881(boolean z, Continuation<? super C30881> continuation) {
            super(1, continuation);
            this.$isUnlock = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30881(this.$isUnlock, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30881) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = VideoViewModel.this.getMeRepository();
                GetMyInfo getMyInfo = new GetMyInfo();
                this.label = 1;
                obj = meRepository.getMyInfo(getMyInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            UserInfo userInfo = (UserInfo) obj;
            if (this.$isUnlock) {
                VideoViewModel.this.getVmUserInfo().setValue(userInfo);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$initData$1", f = "VideoViewModel.kt", i = {0}, l = {65}, m = "invokeSuspend", n = {"detailShortSeriesReq"}, s = {"L$0"})
    public static final class C30901 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playNo;
        final /* synthetic */ long $playletId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30901(long j, long j2, Continuation<? super C30901> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playNo = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30901(this.$playletId, this.$playNo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30901) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                DetailShortSeriesReq detailShortSeriesReq = new DetailShortSeriesReq(this.$playletId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objDetailShortSeries = videoRepository.detailShortSeries(detailShortSeriesReq, this);
                if (objDetailShortSeries == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objDetailShortSeries;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((DetailShortSeriesResp) objectRef2.element) != null) {
                long j = this.$playNo;
                VideoViewModel videoViewModel = VideoViewModel.this;
                if (j > 0 && j <= ((DetailShortSeriesResp) r8).getList().size()) {
                    ((DetailShortSeriesResp) objectRef2.element).setLastReadEpisodesNo((int) j);
                    T t2 = objectRef2.element;
                    ((DetailShortSeriesResp) t2).setLastReadPlayletEpisodesId(((DetailShortSeriesResp) t2).getList().get((int) (j - 1)).getPlayletEpisodesId());
                }
                videoViewModel.getVmDetailShortSeriesResp().setValue(objectRef2.element);
                videoViewModel.setDataState(DataState.ShowContent);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$playLetZanLike$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$playLetZanLike$1", f = "VideoViewModel.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30921 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        final /* synthetic */ int $playletZan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30921(long j, int i, Continuation<? super C30921> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletZan = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30921(this.$playletId, this.$playletZan, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30921) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                PlayLetZanLikeReq playLetZanLikeReq = new PlayLetZanLikeReq(this.$playletId, this.$playletZan);
                this.label = 1;
                obj = apiService.playLetZanLike(playLetZanLikeReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$preloadPlayletInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$preloadPlayletInfo$1", f = "VideoViewModel.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30941 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30941(DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, Continuation<? super C30941> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = detailShortSeriesResp;
            this.$playletInfo = playletInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30941(this.$detailShortSeriesResp, this.$playletInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30941) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                PreloadPlayletInfoReq preloadPlayletInfoReq = new PreloadPlayletInfoReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getThirdPlayletId(), this.$playletInfo.getPlayletEpisodesId(), "fameink");
                this.label = 1;
                obj = videoRepository.preloadPlayletInfo(preloadPlayletInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            VideoViewModel.this.getVmPreloadPlayletInfo().setValue((PlayletInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$queryCommentNum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$queryCommentNum$1", f = "VideoViewModel.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30961 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ VideoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30961(long j, long j2, VideoViewModel videoViewModel, Continuation<? super C30961> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.this$0 = videoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30961(this.$playletId, this.$playletEpisodesId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30961) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                QueryCommentNumReq queryCommentNumReq = new QueryCommentNumReq(this.$playletId, this.$playletEpisodesId);
                this.label = 1;
                obj = apiService.queryCommentNum(queryCommentNumReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryCommentNumResp queryCommentNumResp = (QueryCommentNumResp) ((BaseResponse) obj).getResponseData();
            if (queryCommentNumResp != null) {
                this.this$0.getVmQueryCommentNumResp().setValue(queryCommentNumResp);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$queryReadReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$queryReadReward$1", f = "VideoViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30971 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30971(Continuation<? super C30971> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30971(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30971) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                QueryReadRewardReq queryReadRewardReq = new QueryReadRewardReq("playlet");
                this.label = 1;
                obj = apiService.queryReadRewardReq(queryReadRewardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            VideoViewModel.this.getVmQueryReadRewardResp().postValue((QueryReadRewardResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$queryShortSeries$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$queryShortSeries$1", f = "VideoViewModel.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$queryShortSeries$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,379:1\n10#2,2:380\n10#2,2:382\n*S KotlinDebug\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$queryShortSeries$1\n*L\n123#1:380,2\n135#1:382,2\n*E\n"})
    public static final class C30991 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30991(DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, Continuation<? super C30991> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = detailShortSeriesResp;
            this.$playletInfo = playletInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C30991(this.$detailShortSeriesResp, this.$playletInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30991) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                UnlockShortSeriesReq unlockShortSeriesReq = new UnlockShortSeriesReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getThirdPlayletId(), this.$playletInfo.getPlayletEpisodesId(), UnlockShortSeriesReq.INSTANCE.getQUERYUNLOCK(), "fameink");
                this.label = 1;
                obj = videoRepository.unlockShortSeries(unlockShortSeriesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PlayletInfo playletInfo = (PlayletInfo) obj;
            playletInfo.setEpisodesNo(this.$playletInfo.getEpisodesNo());
            VideoViewModel.this.getVmQueryPlayletInfo().setValue(playletInfo);
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$randomPlaylet$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$randomPlaylet$1", f = "VideoViewModel.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31011 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ VideoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31011(long j, long j2, VideoViewModel videoViewModel, Continuation<? super C31011> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.this$0 = videoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31011(this.$playletId, this.$playletEpisodesId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31011) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                RandomPlayletReq randomPlayletReq = new RandomPlayletReq(this.$playletId, this.$playletEpisodesId);
                this.label = 1;
                obj = apiService.randomPlaylet(randomPlayletReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmNextShortVideoPlay().postValue((ShortVideoPlay) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$randomPlayletList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$randomPlayletList$1", f = "VideoViewModel.kt", i = {}, l = {MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_ANOTHER_SELECTED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31031 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ VideoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31031(long j, VideoViewModel videoViewModel, Continuation<? super C31031> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.this$0 = videoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31031(this.$playletId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31031) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                RandomPlayletListReq randomPlayletListReq = new RandomPlayletListReq(this.$playletId, false, 2, null);
                this.label = 1;
                obj = apiService.randomPlayletList(randomPlayletListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmRandomPlayletListResp().setValue((RandomPlayletListResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$removePlayletFavorites$1", f = "VideoViewModel.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31051 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31051(long j, Continuation<? super C31051> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31051(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31051) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(this.$playletId, null, 2, null);
                this.label = 1;
                obj = apiService.removePlayletFavorites(removePlayletFavoritesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$saveLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$saveLastRead$1", f = "VideoViewModel.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31061 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$saveLastRead$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$saveLastRead$1$1", f = "VideoViewModel.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06661 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
            final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
            final /* synthetic */ PlayletInfo $playletInfo;
            int label;
            final /* synthetic */ VideoViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06661(VideoViewModel videoViewModel, DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, Continuation<? super C06661> continuation) {
                super(1, continuation);
                this.this$0 = videoViewModel;
                this.$detailShortSeriesResp = detailShortSeriesResp;
                this.$playletInfo = playletInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06661(this.this$0, this.$detailShortSeriesResp, this.$playletInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C06661) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VideoRepository videoRepository = this.this$0.getVideoRepository();
                SaveWatchHistoryReq saveWatchHistoryReq = new SaveWatchHistoryReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getThirdPlayletId(), this.$playletInfo.getPlayletEpisodesId(), "fameink");
                this.label = 1;
                Object objSaveWatchHistory = videoRepository.saveWatchHistory(saveWatchHistoryReq, this);
                if (objSaveWatchHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveWatchHistory;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31061(DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, Continuation<? super C31061> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = detailShortSeriesResp;
            this.$playletInfo = playletInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C31061(this.$detailShortSeriesResp, this.$playletInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31061) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoViewModel videoViewModel = VideoViewModel.this;
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(videoViewModel, null, new C06661(videoViewModel, this.$detailShortSeriesResp, this.$playletInfo, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$saveWatchResolution$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$saveWatchResolution$1", f = "VideoViewModel.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31071 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $episodesQuality;
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$saveWatchResolution$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$saveWatchResolution$1$1", f = "VideoViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06671 extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {
            final /* synthetic */ String $episodesQuality;
            final /* synthetic */ long $playletEpisodesId;
            final /* synthetic */ long $playletId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06671(String str, long j, long j2, Continuation<? super C06671> continuation) {
                super(1, continuation);
                this.$episodesQuality = str;
                this.$playletId = j;
                this.$playletEpisodesId = j2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06671(this.$episodesQuality, this.$playletId, this.$playletEpisodesId, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Object> continuation) {
                return invoke2((Continuation<Object>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Continuation<Object> continuation) {
                return ((C06671) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                    ApiService apiService = ApiEngine.INSTANCE.getApiService();
                    SaveWatchResolutionReq saveWatchResolutionReq = new SaveWatchResolutionReq(this.$episodesQuality, this.$playletId, this.$playletEpisodesId);
                    this.label = 1;
                    obj = apiService.saveWatchResolution(saveWatchResolutionReq, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return ((BaseResponse) obj).getResponseData();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31071(String str, long j, long j2, Continuation<? super C31071> continuation) {
            super(1, continuation);
            this.$episodesQuality = str;
            this.$playletId = j;
            this.$playletEpisodesId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C31071(this.$episodesQuality, this.$playletId, this.$playletEpisodesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31071) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(VideoViewModel.this, null, new C06671(this.$episodesQuality, this.$playletId, this.$playletEpisodesId, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$unlockShortSeries$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$unlockShortSeries$1", f = "VideoViewModel.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$unlockShortSeries$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,379:1\n10#2,2:380\n10#2,2:382\n*S KotlinDebug\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$unlockShortSeries$1\n*L\n100#1:380,2\n112#1:382,2\n*E\n"})
    public static final class C31081 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ DetailShortSeriesResp $detailShortSeriesResp;
        final /* synthetic */ boolean $isAdVideo;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31081(DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, boolean z, Continuation<? super C31081> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = detailShortSeriesResp;
            this.$playletInfo = playletInfo;
            this.$isAdVideo = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C31081(this.$detailShortSeriesResp, this.$playletInfo, this.$isAdVideo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31081) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String advideono;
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                long playletId = this.$detailShortSeriesResp.getPlayletId();
                long thirdPlayletId = this.$detailShortSeriesResp.getThirdPlayletId();
                long playletEpisodesId = this.$playletInfo.getPlayletEpisodesId();
                if (this.$isAdVideo) {
                    advideono = UnlockShortSeriesReq.INSTANCE.getADVIDEO();
                } else {
                    advideono = UnlockShortSeriesReq.INSTANCE.getADVIDEONO();
                }
                UnlockShortSeriesReq unlockShortSeriesReq = new UnlockShortSeriesReq(playletId, thirdPlayletId, playletEpisodesId, advideono, "fameink");
                this.label = 1;
                obj = videoRepository.unlockShortSeries(unlockShortSeriesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PlayletInfo playletInfo = (PlayletInfo) obj;
            playletInfo.setEpisodesNo(this.$playletInfo.getEpisodesNo());
            VideoViewModel.this.getVmUnlockPlayletInfo().setValue(playletInfo);
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$votePopupInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$votePopupInfo$1", f = "VideoViewModel.kt", i = {}, l = {365}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31101 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isLoadNext;
        final /* synthetic */ PlayletInfo $playletInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31101(PlayletInfo playletInfo, boolean z, Continuation<? super C31101> continuation) {
            super(1, continuation);
            this.$playletInfo = playletInfo;
            this.$isLoadNext = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoViewModel.this.new C31101(this.$playletInfo, this.$isLoadNext, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31101) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoRepository videoRepository = VideoViewModel.this.getVideoRepository();
                VotePopupInfoReq votePopupInfoReq = new VotePopupInfoReq(this.$playletInfo.getPlayletId(), this.$playletInfo.getPlayletEpisodesId());
                this.label = 1;
                obj = videoRepository.votePopupInfo(votePopupInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            VotePopupInfoResp votePopupInfoResp = (VotePopupInfoResp) obj;
            if (this.$isLoadNext) {
                VideoViewModel.this.getVmNextVotePopupInfoResp().setValue(votePopupInfoResp);
            } else {
                VideoViewModel.this.getVmVotePopupInfoResp().setValue(votePopupInfoResp);
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void getUserInfo$default(VideoViewModel videoViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        videoViewModel.getUserInfo(z);
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$addMyCollect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$addMyCollect$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$checkShortSeriesIsvip$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$checkShortSeriesIsvip$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30862 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30862(Continuation<? super C30862> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30862(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30862) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$getUserInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$getUserInfo$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30892 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isUnlock;
        int label;
        final /* synthetic */ VideoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30892(boolean z, VideoViewModel videoViewModel, Continuation<? super C30892> continuation) {
            super(2, continuation);
            this.$isUnlock = z;
            this.this$0 = videoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30892(this.$isUnlock, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30892) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isUnlock) {
                    this.this$0.getVmUserInfo().setValue(null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$initData$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30912 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30912(Continuation<? super C30912> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoViewModel.this.new C30912(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30912) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$playLetZanLike$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$playLetZanLike$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30932 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30932(Continuation<? super C30932> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30932(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30932) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$preloadPlayletInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$preloadPlayletInfo$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30952 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30952(Continuation<? super C30952> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30952(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30952) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$queryReadReward$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$queryReadReward$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30982 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30982(Continuation<? super C30982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoViewModel.this.new C30982(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30982) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoViewModel.this.getVmQueryReadRewardResp().postValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$queryShortSeries$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$queryShortSeries$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$queryShortSeries$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,379:1\n10#2,2:380\n*S KotlinDebug\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$queryShortSeries$2\n*L\n137#1:380,2\n*E\n"})
    public static final class C31002 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31002(Continuation<? super C31002> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C31002(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31002) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$randomPlaylet$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$randomPlaylet$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31022 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31022(Continuation<? super C31022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoViewModel.this.new C31022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31022) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoViewModel.this.getVmNextShortVideoPlay().postValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$randomPlayletList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$randomPlayletList$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31042 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31042(Continuation<? super C31042> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoViewModel.this.new C31042(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31042) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoViewModel.this.getVmRandomPlayletListResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$unlockShortSeries$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$unlockShortSeries$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$unlockShortSeries$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,379:1\n10#2,2:380\n*S KotlinDebug\n*F\n+ 1 VideoViewModel.kt\ncom/novelah/page/video/VideoViewModel$unlockShortSeries$2\n*L\n114#1:380,2\n*E\n"})
    public static final class C31092 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31092(Continuation<? super C31092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C31092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31092) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.VideoViewModel$votePopupInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.VideoViewModel$votePopupInfo$2", f = "VideoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31112 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31112(Continuation<? super C31112> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C31112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31112) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeRepository getMeRepository() {
        return (MeRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoRepository getVideoRepository() {
        return (VideoRepository) this.videoRepository.getValue();
    }

    public static /* synthetic */ void initData$default(VideoViewModel videoViewModel, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        videoViewModel.initData(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$0() {
        return new MeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoRepository videoRepository_delegate$lambda$1() {
        return new VideoRepository();
    }

    public static /* synthetic */ void votePopupInfo$default(VideoViewModel videoViewModel, DetailShortSeriesResp detailShortSeriesResp, PlayletInfo playletInfo, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        videoViewModel.votePopupInfo(detailShortSeriesResp, playletInfo, z);
    }

    public final void addMyCollect(long playletId) {
        launch(new AnonymousClass1(playletId, null), new AnonymousClass2(null));
    }

    public final void checkShortSeriesIsvip(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        launch(new C30851(detailShortSeriesResp, playletInfo, null), new C30862(null));
    }

    public final void effectivelyWatchedRecord(long playletId, long playletEpisodesId) {
        BaseViewModel.launch$default(this, new C30871(playletId, playletEpisodesId, null), null, 2, null);
    }

    public final void getUserInfo(boolean isUnlock) {
        launch(new C30881(isUnlock, null), new C30892(isUnlock, this, null));
    }

    @NotNull
    public final MutableLiveData<PlayletInfo> getVmCheckPlayletInfoIsVip() {
        return this.vmCheckPlayletInfoIsVip;
    }

    @NotNull
    public final MutableLiveData<DetailShortSeriesResp> getVmDetailShortSeriesResp() {
        return this.vmDetailShortSeriesResp;
    }

    @NotNull
    public final MutableLiveData<ShortVideoPlay> getVmNextShortVideoPlay() {
        return this.vmNextShortVideoPlay;
    }

    @NotNull
    public final MutableLiveData<VotePopupInfoResp> getVmNextVotePopupInfoResp() {
        return this.vmNextVotePopupInfoResp;
    }

    @NotNull
    public final MutableLiveData<PlayletInfo> getVmPreloadPlayletInfo() {
        return this.vmPreloadPlayletInfo;
    }

    @NotNull
    public final MutableLiveData<QueryCommentNumResp> getVmQueryCommentNumResp() {
        return this.vmQueryCommentNumResp;
    }

    @NotNull
    public final MutableLiveData<PlayletInfo> getVmQueryPlayletInfo() {
        return this.vmQueryPlayletInfo;
    }

    @NotNull
    public final MutableLiveData<QueryReadRewardResp> getVmQueryReadRewardResp() {
        return this.vmQueryReadRewardResp;
    }

    @NotNull
    public final MutableLiveData<RandomPlayletListResp> getVmRandomPlayletListResp() {
        return this.vmRandomPlayletListResp;
    }

    @NotNull
    public final MutableLiveData<PlayletInfo> getVmUnlockPlayletInfo() {
        return this.vmUnlockPlayletInfo;
    }

    @NotNull
    public final MutableLiveData<UserInfo> getVmUserInfo() {
        return this.vmUserInfo;
    }

    @NotNull
    public final MutableLiveData<VotePopupInfoResp> getVmVotePopupInfoResp() {
        return this.vmVotePopupInfoResp;
    }

    public final void initData(long playletId, long playNo) {
        launch(new C30901(playletId, playNo, null), new C30912(null));
    }

    public final void playLetZanLike(long playletId, int playletZan) {
        launch(new C30921(playletId, playletZan, null), new C30932(null));
    }

    public final void preloadPlayletInfo(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        launch(new C30941(detailShortSeriesResp, playletInfo, null), new C30952(null));
    }

    public final void queryCommentNum(long playletId, long playletEpisodesId) {
        BaseViewModel.launch$default(this, new C30961(playletId, playletEpisodesId, this, null), null, 2, null);
    }

    public final void queryReadReward() {
        launch(new C30971(null), new C30982(null));
    }

    public final void queryShortSeries(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        launch(new C30991(detailShortSeriesResp, playletInfo, null), new C31002(null));
    }

    public final void randomPlaylet(long playletId, long playletEpisodesId) {
        launch(new C31011(playletId, playletEpisodesId, this, null), new C31022(null));
    }

    public final void randomPlayletList(long playletId) {
        launch(new C31031(playletId, this, null), new C31042(null));
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C31051(playletId, null), null, 2, null);
    }

    public final void saveLastRead(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        BaseViewModel.launch$default(this, new C31061(detailShortSeriesResp, playletInfo, null), null, 2, null);
    }

    public final void saveWatchResolution(@NotNull String episodesQuality, long playletId, long playletEpisodesId) {
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        BaseViewModel.launch$default(this, new C31071(episodesQuality, playletId, playletEpisodesId, null), null, 2, null);
    }

    public final void setVmDetailShortSeriesResp(@NotNull MutableLiveData<DetailShortSeriesResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmDetailShortSeriesResp = mutableLiveData;
    }

    public final void unlockShortSeries(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo, boolean isAdVideo) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        launch(new C31081(detailShortSeriesResp, playletInfo, isAdVideo, null), new C31092(null));
    }

    public final void votePopupInfo(@NotNull DetailShortSeriesResp detailShortSeriesResp, @NotNull PlayletInfo playletInfo, boolean isLoadNext) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        Intrinsics.checkNotNullParameter(playletInfo, "playletInfo");
        String userId = AppUtils.INSTANCE.getUserId();
        if (userId == null || userId.length() == 0) {
            return;
        }
        launch(new C31101(playletInfo, isLoadNext, null), new C31112(null));
    }
}
