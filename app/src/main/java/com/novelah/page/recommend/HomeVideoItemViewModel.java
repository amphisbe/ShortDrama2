package com.novelah.page.recommend;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0015J\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/novelah/page/recommend/HomeVideoItemViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "videoRepository", "Lcom/novelah/page/video/VideoRepository;", "getVideoRepository", "()Lcom/novelah/page/video/VideoRepository;", "videoRepository$delegate", "Lkotlin/Lazy;", "vmQueryCommentNumResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/QueryCommentNumResp;", "getVmQueryCommentNumResp", "()Landroidx/lifecycle/MutableLiveData;", "saveWatchHistoryReq", "", "detailShortSeriesResp", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "initData", "videoID", "", "playNo", "effectivelyWatchedRecord", "addMyCollect", "playletId", "removePlayletFavorites", "playLetZanLike", "playletZan", "", "queryCommentNum", "playletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeVideoItemViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: videoRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.recommend.ill1LI1l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeVideoItemViewModel.videoRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<QueryCommentNumResp> vmQueryCommentNumResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$addMyCollect$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$effectivelyWatchedRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$effectivelyWatchedRecord$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30071 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$effectivelyWatchedRecord$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/example/mvvm/baseNet/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$effectivelyWatchedRecord$1$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06571 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
            final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06571(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C06571> continuation) {
                super(1, continuation);
                this.$detailShortSeriesResp = guessLikeNovelsResp;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06571(this.$detailShortSeriesResp, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
                return ((C06571) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        public C30071(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C30071> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = guessLikeNovelsResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeVideoItemViewModel.this.new C30071(this.$detailShortSeriesResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30071) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(HomeVideoItemViewModel.this, null, new C06571(this.$detailShortSeriesResp, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$initData$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30081 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30081(Continuation<? super C30081> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30081(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30081) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$playLetZanLike$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$playLetZanLike$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30101 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        final /* synthetic */ int $playletZan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30101(long j, int i, Continuation<? super C30101> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletZan = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30101(this.$playletId, this.$playletZan, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30101) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$queryCommentNum$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$queryCommentNum$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30121 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletEpisodesId;
        final /* synthetic */ long $playletId;
        int label;
        final /* synthetic */ HomeVideoItemViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30121(long j, long j2, HomeVideoItemViewModel homeVideoItemViewModel, Continuation<? super C30121> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playletEpisodesId = j2;
            this.this$0 = homeVideoItemViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30121(this.$playletId, this.$playletEpisodesId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30121) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$removePlayletFavorites$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30131 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30131(long j, Continuation<? super C30131> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30131(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30131) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$saveWatchHistoryReq$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$saveWatchHistoryReq$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30141 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$saveWatchHistoryReq$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$saveWatchHistoryReq$1$1", f = "HomeVideoItemViewModel.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06581 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
            final /* synthetic */ GuessLikeNovelsResp $detailShortSeriesResp;
            int label;
            final /* synthetic */ HomeVideoItemViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06581(HomeVideoItemViewModel homeVideoItemViewModel, GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C06581> continuation) {
                super(1, continuation);
                this.this$0 = homeVideoItemViewModel;
                this.$detailShortSeriesResp = guessLikeNovelsResp;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06581(this.this$0, this.$detailShortSeriesResp, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C06581) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        public C30141(GuessLikeNovelsResp guessLikeNovelsResp, Continuation<? super C30141> continuation) {
            super(1, continuation);
            this.$detailShortSeriesResp = guessLikeNovelsResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeVideoItemViewModel.this.new C30141(this.$detailShortSeriesResp, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30141) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeVideoItemViewModel homeVideoItemViewModel = HomeVideoItemViewModel.this;
                Deferred deferredAsyncByDispatchers$default = BaseViewModel.asyncByDispatchers$default(homeVideoItemViewModel, null, new C06581(homeVideoItemViewModel, this.$detailShortSeriesResp, null), 1, null);
                this.label = 1;
                if (deferredAsyncByDispatchers$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$addMyCollect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$addMyCollect$2", f = "HomeVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$initData$2", f = "HomeVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30092 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30092(Continuation<? super C30092> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30092) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeVideoItemViewModel$playLetZanLike$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeVideoItemViewModel$playLetZanLike$2", f = "HomeVideoItemViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30112 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30112(Continuation<? super C30112> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30112) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public static /* synthetic */ void initData$default(HomeVideoItemViewModel homeVideoItemViewModel, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        homeVideoItemViewModel.initData(j, j2);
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
        BaseViewModel.launch$default(this, new C30071(detailShortSeriesResp, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<QueryCommentNumResp> getVmQueryCommentNumResp() {
        return this.vmQueryCommentNumResp;
    }

    public final void initData(long videoID, long playNo) {
        launch(new C30081(null), new C30092(null));
    }

    public final void playLetZanLike(long playletId, int playletZan) {
        launch(new C30101(playletId, playletZan, null), new C30112(null));
    }

    public final void queryCommentNum(long playletId, long playletEpisodesId) {
        BaseViewModel.launch$default(this, new C30121(playletId, playletEpisodesId, this, null), null, 2, null);
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C30131(playletId, null), null, 2, null);
    }

    public final void saveWatchHistoryReq(@NotNull GuessLikeNovelsResp detailShortSeriesResp) {
        Intrinsics.checkNotNullParameter(detailShortSeriesResp, "detailShortSeriesResp");
        BaseViewModel.launch$default(this, new C30141(detailShortSeriesResp, null), null, 2, null);
    }
}
