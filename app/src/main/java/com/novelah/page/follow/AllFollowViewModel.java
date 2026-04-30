package com.novelah.page.follow;

import androidx.lifecycle.MutableLiveData;
import androidx.media3.extractor.ts.TsExtractor;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.RemovePlayletFavoritesReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailRepository;
import com.novelah.page.splash.SplashRepository;
import com.novelah.util.AbstractC3165ILl;
import iLl.IL;
import iLl.IiL;
import java.util.List;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u0002002\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u0002002\u0006\u00105\u001a\u000206R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010#R \u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010#R \u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010#R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082D¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/novelah/page/follow/AllFollowViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "Lkotlin/Lazy;", "videoFollowRepository", "Lcom/novelah/page/follow/VideoFollowRepository;", "getVideoFollowRepository", "()Lcom/novelah/page/follow/VideoFollowRepository;", "videoFollowRepository$delegate", "bookRackRepository", "Lcom/novelah/page/follow/BookRackRepository;", "getBookRackRepository", "()Lcom/novelah/page/follow/BookRackRepository;", "bookRackRepository$delegate", "novelDetailRepository", "Lcom/novelah/page/novelDetail/NovelDetailRepository;", "getNovelDetailRepository", "()Lcom/novelah/page/novelDetail/NovelDetailRepository;", "novelDetailRepository$delegate", "vmDateList", "Landroidx/lifecycle/MutableLiveData;", "", "", "getVmDateList", "()Landroidx/lifecycle/MutableLiveData;", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "setVmNovelDetailInfoResp", "(Landroidx/lifecycle/MutableLiveData;)V", "vmReadingNovelBean", "Lcom/novelah/net/response/NovelBean;", "getVmReadingNovelBean", "setVmReadingNovelBean", "vmReadingChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmReadingChapterBean", "setVmReadingChapterBean", "pageIndex", "", "pageSize", "initData", "", "removePlayletFavorites", "playletId", "", "getNovelInfo", "novelId", "", "doReading", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AllFollowViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.ILL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AllFollowViewModel.splashRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: videoFollowRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy videoFollowRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.Ll丨1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AllFollowViewModel.videoFollowRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: bookRackRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookRackRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.lIi丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AllFollowViewModel.bookRackRepository_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: novelDetailRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy novelDetailRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.IL丨丨l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AllFollowViewModel.novelDetailRepository_delegate$lambda$3();
        }
    });

    @NotNull
    private final MutableLiveData<List<Object>> vmDateList = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<NovelBean> vmReadingNovelBean = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChapterBean> vmReadingChapterBean = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 6;

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$doReading$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$doReading$1", f = "AllFollowViewModel.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS_UHD}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AllFollowViewModel.this.new AnonymousClass1(this.$novelId, continuation);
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
                NovelDetailRepository novelDetailRepository = AllFollowViewModel.this.getNovelDetailRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, "");
                this.label = 1;
                obj = novelDetailRepository.doReading(doReadingReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            if (chapterBean != null) {
                AllFollowViewModel.this.getVmReadingChapterBean().setValue(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$getNovelInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$getNovelInfo$1", f = "AllFollowViewModel.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27011 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27011(String str, Continuation<? super C27011> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AllFollowViewModel.this.new C27011(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27011) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SplashRepository splashRepository = AllFollowViewModel.this.getSplashRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.label = 1;
                obj = splashRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetNovelDetailInfoResp getNovelDetailInfoResp = (GetNovelDetailInfoResp) obj;
            if (getNovelDetailInfoResp != null) {
                AllFollowViewModel.this.getVmNovelDetailInfoResp().setValue(getNovelDetailInfoResp);
                IiL.m10293IiL().m10298il(getNovelDetailInfoResp.getNovelInfo().novelId, getNovelDetailInfoResp.getChapterList());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$initData$1", f = "AllFollowViewModel.kt", i = {1}, l = {53, 66}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C27031 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C27031(Continuation<? super C27031> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AllFollowViewModel.this.new C27031(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27031) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 234
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.follow.AllFollowViewModel.C27031.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$removePlayletFavorites$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$removePlayletFavorites$1", f = "AllFollowViewModel.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27051 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $playletId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27051(long j, Continuation<? super C27051> continuation) {
            super(1, continuation);
            this.$playletId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AllFollowViewModel.this.new C27051(this.$playletId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27051) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                VideoFollowRepository videoFollowRepository = AllFollowViewModel.this.getVideoFollowRepository();
                RemovePlayletFavoritesReq removePlayletFavoritesReq = new RemovePlayletFavoritesReq(this.$playletId, null, 2, null);
                this.label = 1;
                if (videoFollowRepository.removePlayletFavorites(removePlayletFavoritesReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new C27031(null), new C27042(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$doReading$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$doReading$2", f = "AllFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$getNovelInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$getNovelInfo$2", f = "AllFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27022 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;
        final /* synthetic */ AllFollowViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27022(String str, AllFollowViewModel allFollowViewModel, Continuation<? super C27022> continuation) {
            super(2, continuation);
            this.$novelId = str;
            this.this$0 = allFollowViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27022(this.$novelId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27022) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NovelBean novelBeanI1I = IL.m10291IL().I1I(Long.parseLong(this.$novelId));
                if (novelBeanI1I == null) {
                    return Unit.INSTANCE;
                }
                List listM10296iILLL1 = IiL.m10293IiL().m10296iILLL1(novelBeanI1I.getNovelId());
                if (AbstractC3165ILl.IL1Iii(listM10296iILLL1)) {
                    return Unit.INSTANCE;
                }
                com.novelah.util.IiL.ILil().I1I("chapterBeans", listM10296iILLL1);
                this.this$0.getVmReadingNovelBean().setValue(novelBeanI1I);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AllFollowViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$initData$2", f = "AllFollowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27042 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27042(Continuation<? super C27042> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AllFollowViewModel.this.new C27042(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27042) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AllFollowViewModel.this.setDataState(DataState.Error);
                AllFollowViewModel.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookRackRepository bookRackRepository_delegate$lambda$2() {
        return new BookRackRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookRackRepository getBookRackRepository() {
        return (BookRackRepository) this.bookRackRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NovelDetailRepository getNovelDetailRepository() {
        return (NovelDetailRepository) this.novelDetailRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VideoFollowRepository getVideoFollowRepository() {
        return (VideoFollowRepository) this.videoFollowRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NovelDetailRepository novelDetailRepository_delegate$lambda$3() {
        return new NovelDetailRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$0() {
        return new SplashRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoFollowRepository videoFollowRepository_delegate$lambda$1() {
        return new VideoFollowRepository();
    }

    public final void doReading(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new AnonymousClass1(novelId, null), new AnonymousClass2(null));
    }

    public final void getNovelInfo(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new C27011(novelId, null), new C27022(novelId, this, null));
    }

    @NotNull
    public final MutableLiveData<List<Object>> getVmDateList() {
        return this.vmDateList;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    @NotNull
    public final MutableLiveData<ChapterBean> getVmReadingChapterBean() {
        return this.vmReadingChapterBean;
    }

    @NotNull
    public final MutableLiveData<NovelBean> getVmReadingNovelBean() {
        return this.vmReadingNovelBean;
    }

    public final void removePlayletFavorites(long playletId) {
        BaseViewModel.launch$default(this, new C27051(playletId, null), null, 2, null);
    }

    public final void setVmNovelDetailInfoResp(@NotNull MutableLiveData<GetNovelDetailInfoResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmNovelDetailInfoResp = mutableLiveData;
    }

    public final void setVmReadingChapterBean(@NotNull MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmReadingChapterBean = mutableLiveData;
    }

    public final void setVmReadingNovelBean(@NotNull MutableLiveData<NovelBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmReadingNovelBean = mutableLiveData;
    }
}
