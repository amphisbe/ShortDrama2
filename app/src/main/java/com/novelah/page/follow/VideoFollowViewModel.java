package com.novelah.page.follow;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.request.GetPlayletFavoritesRackReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001b\u001a\u00020\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/novelah/page/follow/VideoFollowViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookRackRepository", "Lcom/novelah/page/follow/VideoFollowRepository;", "getBookRackRepository", "()Lcom/novelah/page/follow/VideoFollowRepository;", "bookRackRepository$delegate", "Lkotlin/Lazy;", "vmNovelList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/ShortVideoPlay;", "getVmNovelList", "()Landroidx/lifecycle/MutableLiveData;", "vmTotalCount", "", "getVmTotalCount", "vmShowSelectState", "", "getVmShowSelectState", "pageIndex", "pageSize", "initData", "", "loadMore", "removePlayletFavorites", "playletId", "", "playletIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VideoFollowViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookRackRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookRackRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.L1iI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VideoFollowViewModel.bookRackRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<ShortVideoPlay>> vmNovelList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Integer> vmTotalCount = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$initData$1", f = "VideoFollowViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoFollowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFollowViewModel.kt\ncom/novelah/page/follow/VideoFollowViewModel$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoFollowViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoFollowViewModel.this.setDataState(DataState.Loading);
                VideoFollowRepository bookRackRepository = VideoFollowViewModel.this.getBookRackRepository();
                GetPlayletFavoritesRackReq getPlayletFavoritesRackReq = new GetPlayletFavoritesRackReq(VideoFollowViewModel.this.pageIndex, 0, 2, null);
                this.label = 1;
                obj = bookRackRepository.getPlayletFavorites(getPlayletFavoritesRackReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ShortVideoListResp shortVideoListResp = (ShortVideoListResp) obj;
            VideoFollowViewModel.this.setRefreshState(false);
            if (shortVideoListResp != null) {
                VideoFollowViewModel videoFollowViewModel = VideoFollowViewModel.this;
                MutableLiveData<List<ShortVideoPlay>> vmNovelList = videoFollowViewModel.getVmNovelList();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(shortVideoListResp.getShortSeriesList());
                vmNovelList.setValue(arrayList);
                videoFollowViewModel.getVmTotalCount().setValue(Boxing.boxInt(shortVideoListResp.getTotalCount()));
            }
            VideoFollowViewModel.this.setDataState(DataState.ShowContent);
            VideoFollowViewModel videoFollowViewModel2 = VideoFollowViewModel.this;
            if (shortVideoListResp.getShortSeriesList().size() >= VideoFollowViewModel.this.pageSize) {
                z = true;
            }
            videoFollowViewModel2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$loadMore$1", f = "VideoFollowViewModel.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27221 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27221(Continuation<? super C27221> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoFollowViewModel.this.new C27221(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27221) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VideoFollowViewModel.this.loadMoreStart();
                VideoFollowRepository bookRackRepository = VideoFollowViewModel.this.getBookRackRepository();
                GetPlayletFavoritesRackReq getPlayletFavoritesRackReq = new GetPlayletFavoritesRackReq(VideoFollowViewModel.this.pageIndex, 0, 2, null);
                this.label = 1;
                obj = bookRackRepository.getPlayletFavorites(getPlayletFavoritesRackReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ShortVideoListResp shortVideoListResp = (ShortVideoListResp) obj;
            List<ShortVideoPlay> value = VideoFollowViewModel.this.getVmNovelList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            value.addAll(shortVideoListResp.getShortSeriesList());
            VideoFollowViewModel.this.getVmNovelList().setValue(value);
            VideoFollowViewModel.this.getVmTotalCount().setValue(Boxing.boxInt(shortVideoListResp.getTotalCount()));
            VideoFollowViewModel videoFollowViewModel = VideoFollowViewModel.this;
            if (shortVideoListResp.getShortSeriesList().size() >= VideoFollowViewModel.this.pageSize) {
                z = true;
            }
            videoFollowViewModel.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$1", f = "VideoFollowViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27241 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27241(long j, Continuation<? super C27241> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoFollowViewModel.this.new C27241(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27241) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoFollowRepository bookRackRepository = VideoFollowViewModel.this.getBookRackRepository();
                RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(this.$playletId, null, 2, null);
                this.label = 1;
                if (bookRackRepository.removePlayletFavorites(removePlayletFavoritesReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$2", f = "VideoFollowViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVideoFollowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFollowViewModel.kt\ncom/novelah/page/follow/VideoFollowViewModel$removePlayletFavorites$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,92:1\n1863#2:93\n1864#2:96\n10#3,2:94\n*S KotlinDebug\n*F\n+ 1 VideoFollowViewModel.kt\ncom/novelah/page/follow/VideoFollowViewModel$removePlayletFavorites$2\n*L\n81#1:93\n81#1:96\n82#1:94,2\n*E\n"})
    public static final class C27252 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $playletIdList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27252(List<Long> list, Continuation<? super C27252> continuation) {
            super(1, continuation);
            this.$playletIdList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return VideoFollowViewModel.this.new C27252(this.$playletIdList, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27252) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoFollowRepository bookRackRepository = VideoFollowViewModel.this.getBookRackRepository();
                RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(0L, this.$playletIdList);
                this.label = 1;
                if (bookRackRepository.removePlayletFavorites(removePlayletFavoritesReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterator<T> it = this.$playletIdList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Boxing.boxLong(jLongValue));
            }
            VideoFollowViewModel.this.getVmShowSelectState().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C27241(playletId, null), null, 2, null);
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$initData$2", f = "VideoFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoFollowViewModel.this.new AnonymousClass2(continuation);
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
                VideoFollowViewModel.this.setDataState(DataState.Error);
                VideoFollowViewModel.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$loadMore$2", f = "VideoFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27232 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27232(Continuation<? super C27232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoFollowViewModel.this.new C27232(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27232) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoFollowViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.VideoFollowViewModel$removePlayletFavorites$3", f = "VideoFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoFollowViewModel.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoFollowViewModel.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoFollowRepository bookRackRepository_delegate$lambda$0() {
        return new VideoFollowRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoFollowRepository getBookRackRepository() {
        return (VideoFollowRepository) this.bookRackRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<List<ShortVideoPlay>> getVmNovelList() {
        return this.vmNovelList;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    @NotNull
    public final MutableLiveData<Integer> getVmTotalCount() {
        return this.vmTotalCount;
    }

    public final void loadMore() {
        this.pageIndex++;
        launch(new C27221(null), new C27232(null));
    }

    public final void removePlayletFavorites(@NotNull List<Long> playletIdList) {
        Intrinsics.checkNotNullParameter(playletIdList, "playletIdList");
        launch(new C27252(playletIdList, null), new AnonymousClass3(null));
    }
}
