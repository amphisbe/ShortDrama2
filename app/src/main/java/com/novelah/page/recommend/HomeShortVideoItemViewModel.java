package com.novelah.page.recommend;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.EffectivelyWatchedRecordReq;
import com.novelah.net.request.PlayLetZanLikeReq;
import com.novelah.net.request.QueryCommentNumReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.request.SaveWatchHistoryReq;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.net.response.QueryCommentNumResp;
import com.novelah.page.video.VideoRepository;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0015J\u0016\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 J\u0016\u0010!\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006#"}, d2 = {"Lcom/novelah/page/recommend/HomeShortVideoItemViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "videoRepository", "Lcom/novelah/page/video/VideoRepository;", "getVideoRepository", "()Lcom/novelah/page/video/VideoRepository;", "videoRepository$delegate", "Lkotlin/Lazy;", "vmQueryShortPlay", "Landroidx/lifecycle/MutableLiveData;", "", "getVmQueryShortPlay", "()Landroidx/lifecycle/MutableLiveData;", "vmQueryCommentNumResp", "Lcom/novelah/net/response/QueryCommentNumResp;", "getVmQueryCommentNumResp", "initData", "", "videoID", "", "playNo", "saveWatchHistoryReq", "detailShortSeriesResp", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "effectivelyWatchedRecord", "addMyCollect", "playletId", "removePlayletFavorites", "playLetZanLike", "playletZan", "", "queryCommentNum", "playletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeShortVideoItemViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: videoRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.recommend.iI1i丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeShortVideoItemViewModel.videoRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<Boolean> vmQueryShortPlay = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryCommentNumResp> vmQueryCommentNumResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$addMyCollect$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$effectivelyWatchedRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$effectivelyWatchedRecord$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29991 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$effectivelyWatchedRecord$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/example/mvvm/baseNet/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$effectivelyWatchedRecord$1$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06551 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
            final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06551(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C06551> continuation) {
                super(1, continuation);
                this.$detailShortSeriesResp = guessLikeNovelsResp;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06551(this.$detailShortSeriesResp, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
                return ((C06551) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EffectivelyWatchedRecordReq effectivelyWatchedRecordReq = new EffectivelyWatchedRecordReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getPlayletEpisodesId());
                this.label = 1;
                Object objEffectivelyWatchedRecord = apiService.effectivelyWatchedRecord(effectivelyWatchedRecordReq, this);
                if (objEffectivelyWatchedRecord == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objEffectivelyWatchedRecord;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29991(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C29991> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = guessLikeNovelsResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeShortVideoItemViewModel.this.new C29991(this.$detailShortSeriesResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29991) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(HomeShortVideoItemViewModel.this, null, new C06551(this.$detailShortSeriesResp, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$initData$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30001 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30001(Continuation<? super C30001> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeShortVideoItemViewModel.this.new C30001(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30001) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeShortVideoItemViewModel.this.setDataState(DataState.Loading);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$playLetZanLike$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$playLetZanLike$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30021 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        final /* synthetic */ int $playletZan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30021(long j, int i, Continuation<? super C30021> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletZan = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30021(this.$playletId, this.$playletZan, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30021) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$queryCommentNum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$queryCommentNum$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30041 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ HomeShortVideoItemViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30041(long j, long j2, HomeShortVideoItemViewModel homeShortVideoItemViewModel, Continuation<? super C30041> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.this$0 = homeShortVideoItemViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30041(this.$playletId, this.$playletEpisodesId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30041) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$removePlayletFavorites$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30051 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30051(long j, Continuation<? super C30051> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30051(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30051) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$saveWatchHistoryReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$saveWatchHistoryReq$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30061 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$saveWatchHistoryReq$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$saveWatchHistoryReq$1$1", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06561 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
            final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
            int label;
            final /* synthetic */ HomeShortVideoItemViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06561(HomeShortVideoItemViewModel homeShortVideoItemViewModel, GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C06561> continuation) {
                super(1, continuation);
                this.this$0 = homeShortVideoItemViewModel;
                this.$detailShortSeriesResp = guessLikeNovelsResp;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06561(this.this$0, this.$detailShortSeriesResp, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C06561) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SaveWatchHistoryReq saveWatchHistoryReq = new SaveWatchHistoryReq(this.$detailShortSeriesResp.getPlayletId(), this.$detailShortSeriesResp.getThirdPlayletId(), this.$detailShortSeriesResp.getPlayletEpisodesId(), this.$detailShortSeriesResp.getFromChannel());
                this.label = 1;
                Object objSaveWatchHistory = videoRepository.saveWatchHistory(saveWatchHistoryReq, this);
                if (objSaveWatchHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objSaveWatchHistory;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30061(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C30061> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = guessLikeNovelsResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeShortVideoItemViewModel.this.new C30061(this.$detailShortSeriesResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30061) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeShortVideoItemViewModel homeShortVideoItemViewModel = HomeShortVideoItemViewModel.this;
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(homeShortVideoItemViewModel, null, new C06561(homeShortVideoItemViewModel, this.$detailShortSeriesResp, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$addMyCollect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$addMyCollect$2", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$initData$2", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30012 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30012(Continuation<? super C30012> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeShortVideoItemViewModel.this.new C30012(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30012) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeShortVideoItemViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeShortVideoItemViewModel$playLetZanLike$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeShortVideoItemViewModel$playLetZanLike$2", f = "HomeShortVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30032 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30032(Continuation<? super C30032> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30032(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30032) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public final VideoRepository getVideoRepository() {
        return (VideoRepository) this.videoRepository.getValue();
    }

    public static /* synthetic */ void initData$default(HomeShortVideoItemViewModel homeShortVideoItemViewModel, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        homeShortVideoItemViewModel.initData(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoRepository videoRepository_delegate$lambda$0() {
        return new VideoRepository();
    }

    public final void addMyCollect(long playletId) {
        launch(new AnonymousClass1(playletId, null), new AnonymousClass2(null));
    }

    public final void effectivelyWatchedRecord(@NotNull GuessLikeNovelsResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        BaseViewModel.launch$default(this, new C29991(detailShortSeriesResp, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<QueryCommentNumResp> getVmQueryCommentNumResp() {
        return this.vmQueryCommentNumResp;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmQueryShortPlay() {
        return this.vmQueryShortPlay;
    }

    public final void initData(long videoID, long playNo) {
        launch(new C30001(null), new C30012(null));
    }

    public final void playLetZanLike(long playletId, int playletZan) {
        launch(new C30021(playletId, playletZan, null), new C30032(null));
    }

    public final void queryCommentNum(long playletId, long playletEpisodesId) {
        BaseViewModel.launch$default(this, new C30041(playletId, playletEpisodesId, this, null), null, 2, null);
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C30051(playletId, null), null, 2, null);
    }

    public final void saveWatchHistoryReq(@NotNull GuessLikeNovelsResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        BaseViewModel.launch$default(this, new C30061(detailShortSeriesResp, null), null, 2, null);
    }
}
