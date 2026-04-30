package com.novelah.page.videoInfo;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddPlayletFavoritesReq;
import com.novelah.net.request.DetailShortSeriesReq;
import com.novelah.net.request.PopularShortSeriesReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.response.DetailShortSeriesResp;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.VideoInfoPageResp;
import com.novelah.page.video.VideoRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/novelah/page/videoInfo/VideoInfoViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "videoRepository", "Lcom/novelah/page/video/VideoRepository;", "getVideoRepository", "()Lcom/novelah/page/video/VideoRepository;", "videoRepository$delegate", "Lkotlin/Lazy;", "vmDetailShortSeriesResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/DetailShortSeriesResp;", "getVmDetailShortSeriesResp", "()Landroidx/lifecycle/MutableLiveData;", "setVmDetailShortSeriesResp", "(Landroidx/lifecycle/MutableLiveData;)V", "vmLoadMoreShortVideoList", "", "Lcom/novelah/net/response/VideoInfoPageResp;", "getVmLoadMoreShortVideoList", "vmShortVideoList", "getVmShortVideoList", "pageIndex", "", "initData", "", "playletId", "", "playNo", "loadMore", "addMyCollect", "removePlayletFavorites", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoInfoViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: videoRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.videoInfo.iIlLiL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VideoInfoViewModel.videoRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private MutableLiveData<DetailShortSeriesResp> vmDetailShortSeriesResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<VideoInfoPageResp>> vmLoadMoreShortVideoList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<VideoInfoPageResp>> vmShortVideoList = new MutableLiveData<>();
    private int pageIndex = 1;

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$addMyCollect$1", f = "VideoInfoViewModel.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$initData$1", f = "VideoInfoViewModel.kt", i = {0}, l = {40}, m = "invokeSuspend", n = {"detailShortSeriesReq"}, s = {"L$0"})
    public static final class C31391 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playNo;
        final /* synthetic */ long $playletId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31391(long j, long j2, Continuation<? super C31391> continuation) {
            super(1, continuation);
            this.$playletId = j;
            this.$playNo = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoInfoViewModel.this.new C31391(this.$playletId, this.$playNo, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31391) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoInfoViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                VideoRepository videoRepository = VideoInfoViewModel.this.getVideoRepository();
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
                VideoInfoViewModel videoInfoViewModel = VideoInfoViewModel.this;
                if (j > 0 && j <= ((DetailShortSeriesResp) r8).getList().size()) {
                    ((DetailShortSeriesResp) objectRef2.element).setLastReadEpisodesNo((int) j);
                    T t2 = objectRef2.element;
                    ((DetailShortSeriesResp) t2).setLastReadPlayletEpisodesId(((DetailShortSeriesResp) t2).getList().get((int) (j - 1)).getPlayletEpisodesId());
                }
                videoInfoViewModel.getVmDetailShortSeriesResp().setValue(objectRef2.element);
                videoInfoViewModel.setDataState(DataState.ShowContent);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$initData$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$initData$3", f = "VideoInfoViewModel.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"shortVideoList"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nVideoInfoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoInfoViewModel.kt\ncom/novelah/page/videoInfo/VideoInfoViewModel$initData$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1557#2:127\n1628#2,3:128\n*S KotlinDebug\n*F\n+ 1 VideoInfoViewModel.kt\ncom/novelah/page/videoInfo/VideoInfoViewModel$initData$3\n*L\n64#1:127\n64#1:128,3\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoInfoViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoInfoViewModel.this.pageIndex = 1;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = new ArrayList();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                PopularShortSeriesReq popularShortSeriesReq = new PopularShortSeriesReq(VideoInfoViewModel.this.pageIndex);
                this.L$0 = objectRef2;
                this.label = 1;
                Object objPopularShortSeries = apiService.popularShortSeries(popularShortSeriesReq, this);
                if (objPopularShortSeries == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                obj = objPopularShortSeries;
            }
            ShortVideoListResp shortVideoListResp = (ShortVideoListResp) ((BaseResponse) obj).getResponseData();
            if (shortVideoListResp != null) {
                VideoInfoViewModel videoInfoViewModel = VideoInfoViewModel.this;
                if (!shortVideoListResp.getShortSeriesList().isEmpty()) {
                    ((List) objectRef.element).add(new VideoInfoPageResp(VideoInfoPageResp.INSTANCE.getLIKE_SHORT_LIST(), null, null, 6, null));
                    List<ShortVideoPlay> shortSeriesList = shortVideoListResp.getShortSeriesList();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(shortSeriesList, 10));
                    Iterator<T> it = shortSeriesList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boxing.boxBoolean(((List) objectRef.element).add(new VideoInfoPageResp(VideoInfoPageResp.INSTANCE.getSHORT_VIDEO(), (ShortVideoPlay) it.next(), null, 4, null))));
                    }
                    videoInfoViewModel.getVmShortVideoList().setValue(objectRef.element);
                }
            }
            VideoInfoViewModel videoInfoViewModel2 = VideoInfoViewModel.this;
            if (((List) objectRef.element).size() < 10) {
                z = false;
            }
            videoInfoViewModel2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$loadMore$1", f = "VideoInfoViewModel.kt", i = {0}, l = {86}, m = "invokeSuspend", n = {"shortVideoList"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nVideoInfoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoInfoViewModel.kt\ncom/novelah/page/videoInfo/VideoInfoViewModel$loadMore$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1557#2:127\n1628#2,3:128\n*S KotlinDebug\n*F\n+ 1 VideoInfoViewModel.kt\ncom/novelah/page/videoInfo/VideoInfoViewModel$loadMore$1\n*L\n90#1:127\n90#1:128,3\n*E\n"})
    public static final class C31411 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C31411(Continuation<? super C31411> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoInfoViewModel.this.new C31411(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31411) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoInfoViewModel.this.pageIndex++;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = new ArrayList();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                PopularShortSeriesReq popularShortSeriesReq = new PopularShortSeriesReq(VideoInfoViewModel.this.pageIndex);
                this.L$0 = objectRef2;
                this.label = 1;
                Object objPopularShortSeries = apiService.popularShortSeries(popularShortSeriesReq, this);
                if (objPopularShortSeries == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                obj = objPopularShortSeries;
            }
            ShortVideoListResp shortVideoListResp = (ShortVideoListResp) ((BaseResponse) obj).getResponseData();
            if (shortVideoListResp != null) {
                VideoInfoViewModel videoInfoViewModel = VideoInfoViewModel.this;
                if (!shortVideoListResp.getShortSeriesList().isEmpty()) {
                    List<ShortVideoPlay> shortSeriesList = shortVideoListResp.getShortSeriesList();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(shortSeriesList, 10));
                    Iterator<T> it = shortSeriesList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boxing.boxBoolean(((List) objectRef.element).add(new VideoInfoPageResp(VideoInfoPageResp.INSTANCE.getSHORT_VIDEO(), (ShortVideoPlay) it.next(), null, 4, null))));
                    }
                    videoInfoViewModel.getVmLoadMoreShortVideoList().setValue(objectRef.element);
                }
            }
            VideoInfoViewModel videoInfoViewModel2 = VideoInfoViewModel.this;
            if (((List) objectRef.element).size() < 10) {
                z = false;
            }
            videoInfoViewModel2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$removePlayletFavorites$1", f = "VideoInfoViewModel.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31431 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31431(long j, Continuation<? super C31431> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C31431(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31431) create(continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$addMyCollect$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$addMyCollect$2", f = "VideoInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$initData$2", f = "VideoInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31402 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31402(Continuation<? super C31402> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoInfoViewModel.this.new C31402(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31402) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoInfoViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$initData$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$initData$4", f = "VideoInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoInfoViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoInfoViewModel.this.setLoadMoreStatus(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.videoInfo.VideoInfoViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.videoInfo.VideoInfoViewModel$loadMore$2", f = "VideoInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31422 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31422(Continuation<? super C31422> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoInfoViewModel.this.new C31422(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31422) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoInfoViewModel.this.pageIndex--;
                VideoInfoViewModel.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoRepository getVideoRepository() {
        return (VideoRepository) this.videoRepository.getValue();
    }

    public static /* synthetic */ void initData$default(VideoInfoViewModel videoInfoViewModel, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        videoInfoViewModel.initData(j, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoRepository videoRepository_delegate$lambda$0() {
        return new VideoRepository();
    }

    public final void addMyCollect(long playletId) {
        launch(new AnonymousClass1(playletId, null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<DetailShortSeriesResp> getVmDetailShortSeriesResp() {
        return this.vmDetailShortSeriesResp;
    }

    @NotNull
    public final MutableLiveData<List<VideoInfoPageResp>> getVmLoadMoreShortVideoList() {
        return this.vmLoadMoreShortVideoList;
    }

    @NotNull
    public final MutableLiveData<List<VideoInfoPageResp>> getVmShortVideoList() {
        return this.vmShortVideoList;
    }

    public final void initData(long playletId, long playNo) {
        launch(new C31391(playletId, playNo, null), new C31402(null));
        launch(new AnonymousClass3(null), new AnonymousClass4(null));
    }

    public final void loadMore() {
        launch(new C31411(null), new C31422(null));
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C31431(playletId, null), null, 2, null);
    }

    public final void setVmDetailShortSeriesResp(@NotNull MutableLiveData<DetailShortSeriesResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmDetailShortSeriesResp = mutableLiveData;
    }
}
