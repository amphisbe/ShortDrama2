package com.novelah.page.follow;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.google.android.gms.common.internal.ImagesContract;
import com.novelah.net.request.DelBookRack;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.GetUserFavoriteNovelsReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetUserFavoriteNovelsResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.novelDetail.NovelDetailRepository;
import com.novelah.page.splash.SplashRepository;
import com.novelah.util.AbstractC3165ILl;
import iLl.IL;
import iLl.IiL;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020/J\u000e\u00101\u001a\u00020/2\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020/2\u0006\u00102\u001a\u000203J\u000e\u00105\u001a\u00020/2\u0006\u00102\u001a\u000206J\u0014\u00105\u001a\u00020/2\f\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001eR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001eR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001eR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u000e\u0010,\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020'X\u0082D¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/novelah/page/follow/BookRackViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookRackRepository", "Lcom/novelah/page/follow/BookRackRepository;", "getBookRackRepository", "()Lcom/novelah/page/follow/BookRackRepository;", "bookRackRepository$delegate", "Lkotlin/Lazy;", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "novelDetailRepository", "Lcom/novelah/page/novelDetail/NovelDetailRepository;", "getNovelDetailRepository", "()Lcom/novelah/page/novelDetail/NovelDetailRepository;", "novelDetailRepository$delegate", "vmNovelList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/NovelBean;", "getVmNovelList", "()Landroidx/lifecycle/MutableLiveData;", "vmReadingChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmReadingChapterBean", "setVmReadingChapterBean", "(Landroidx/lifecycle/MutableLiveData;)V", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "setVmNovelDetailInfoResp", "vmReadingNovelBean", "getVmReadingNovelBean", "setVmReadingNovelBean", "vmTotalCount", "", "getVmTotalCount", "vmShowSelectState", "", "getVmShowSelectState", "pageIndex", "pageSize", "initData", "", "loadMore", "getNovelInfo", "novelId", "", "doReading", "delBookRack", "", "novelIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookRackViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookRackRepository$delegate, reason: from kotlin metadata */
    private final Lazy bookRackRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.IIi丨丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookRackViewModel.bookRackRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.l丨liiI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookRackViewModel.splashRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: novelDetailRepository$delegate, reason: from kotlin metadata */
    private final Lazy novelDetailRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.LLL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookRackViewModel.novelDetailRepository_delegate$lambda$2();
        }
    });
    private final MutableLiveData<List<NovelBean>> vmNovelList = new MutableLiveData<>();
    private MutableLiveData<ChapterBean> vmReadingChapterBean = new MutableLiveData<>();
    private MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();
    private MutableLiveData<NovelBean> vmReadingNovelBean = new MutableLiveData<>();
    private final MutableLiveData<Integer> vmTotalCount = new MutableLiveData<>();
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$delBookRack$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$delBookRack$1", f = "BookRackViewModel.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new AnonymousClass1(this.$novelId, continuation);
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
                BookRackRepository bookRackRepository = BookRackViewModel.this.getBookRackRepository();
                DelBookRack delBookRack = new DelBookRack(this.$novelId, null, 2, null);
                this.label = 1;
                if (bookRackRepository.delBookRack(delBookRack, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$delBookRack$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$delBookRack$2", f = "BookRackViewModel.kt", i = {}, l = {196, 197}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $novelIdList;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$delBookRack$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$delBookRack$2$1", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<Long> $novelIdList;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<Long> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$novelIdList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$novelIdList, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator<T> it = this.$novelIdList.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        IL.m10291IL().IL1Iii(jLongValue);
                        IiL.m10293IiL().I1I(jLongValue);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<Long> list, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$novelIdList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new AnonymousClass2(this.$novelIdList, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L50
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L3b
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                com.novelah.page.follow.BookRackViewModel r11 = com.novelah.page.follow.BookRackViewModel.this
                com.novelah.page.follow.BookRackRepository r11 = com.novelah.page.follow.BookRackViewModel.access$getBookRackRepository(r11)
                com.novelah.net.request.DelBookRack r4 = new com.novelah.net.request.DelBookRack
                java.util.List<java.lang.Long> r7 = r10.$novelIdList
                r8 = 1
                r9 = 0
                r5 = 0
                r4.<init>(r5, r7, r8, r9)
                r10.label = r3
                java.lang.Object r11 = r11.delBookRack(r4, r10)
                if (r11 != r0) goto L3b
                goto L4f
            L3b:
                kotlinx.coroutines.CoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getIO()
                com.novelah.page.follow.BookRackViewModel$delBookRack$2$1 r1 = new com.novelah.page.follow.BookRackViewModel$delBookRack$2$1
                java.util.List<java.lang.Long> r3 = r10.$novelIdList
                r4 = 0
                r1.<init>(r3, r4)
                r10.label = r2
                java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10)
                if (r11 != r0) goto L50
            L4f:
                return r0
            L50:
                com.novelah.page.follow.BookRackViewModel r11 = com.novelah.page.follow.BookRackViewModel.this
                androidx.lifecycle.MutableLiveData r11 = r11.getVmShowSelectState()
                r0 = 0
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                r11.setValue(r0)
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.follow.BookRackViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$doReading$1", f = "BookRackViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27101 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27101(String str, Continuation<? super C27101> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new C27101(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27101) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NovelDetailRepository novelDetailRepository = BookRackViewModel.this.getNovelDetailRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, "");
                this.label = 1;
                obj = novelDetailRepository.doReading(doReadingReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            if (chapterBean != null) {
                BookRackViewModel.this.getVmReadingChapterBean().setValue(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$getNovelInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$getNovelInfo$1", f = "BookRackViewModel.kt", i = {1}, l = {140, 145}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    public static final class C27121 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27121(String str, Continuation<? super C27121> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new C27121(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27121) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BookRackViewModel bookRackViewModel;
            GetNovelDetailInfoResp getNovelDetailInfoResp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        getNovelDetailInfoResp = (GetNovelDetailInfoResp) this.L$1;
                        bookRackViewModel = (BookRackViewModel) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        bookRackViewModel.getVmNovelDetailInfoResp().setValue(getNovelDetailInfoResp);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SplashRepository splashRepository = BookRackViewModel.this.getSplashRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.label = 1;
                obj = splashRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            GetNovelDetailInfoResp getNovelDetailInfoResp2 = (GetNovelDetailInfoResp) obj;
            if (getNovelDetailInfoResp2 != null) {
                bookRackViewModel = BookRackViewModel.this;
                Deferred deferredAsync$default = BaseViewModel.async$default(bookRackViewModel, null, new BookRackViewModel$getNovelInfo$1$1$1(getNovelDetailInfoResp2, null), 1, null);
                this.L$0 = bookRackViewModel;
                this.L$1 = getNovelDetailInfoResp2;
                this.label = 2;
                if (deferredAsync$default.await(this) != coroutine_suspended) {
                    getNovelDetailInfoResp = getNovelDetailInfoResp2;
                    bookRackViewModel.getVmNovelDetailInfoResp().setValue(getNovelDetailInfoResp);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$initData$1", f = "BookRackViewModel.kt", i = {1}, l = {49, 60}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C27141 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C27141(Continuation<? super C27141> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new C27141(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27141) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
        
            if (r9 == r0) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L28
                if (r1 != r3) goto L20
                java.lang.Object r1 = r8.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r8.L$1
                com.novelah.page.follow.BookRackViewModel r2 = (com.novelah.page.follow.BookRackViewModel) r2
                java.lang.Object r6 = r8.L$0
                com.novelah.net.response.GetUserFavoriteNovelsResp r6 = (com.novelah.net.response.GetUserFavoriteNovelsResp) r6
                kotlin.ResultKt.throwOnFailure(r9)
                goto L69
            L20:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L28:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L50
            L2c:
                kotlin.ResultKt.throwOnFailure(r9)
                com.novelah.page.follow.BookRackViewModel r9 = com.novelah.page.follow.BookRackViewModel.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.Loading
                r9.setDataState(r1)
                com.novelah.page.follow.BookRackViewModel r9 = com.novelah.page.follow.BookRackViewModel.this
                com.novelah.page.follow.BookRackRepository r9 = com.novelah.page.follow.BookRackViewModel.access$getBookRackRepository(r9)
                com.novelah.net.request.GetUserFavoriteNovelsReq r1 = new com.novelah.net.request.GetUserFavoriteNovelsReq
                com.novelah.page.follow.BookRackViewModel r6 = com.novelah.page.follow.BookRackViewModel.this
                int r6 = com.novelah.page.follow.BookRackViewModel.access$getPageIndex$p(r6)
                r1.<init>(r6, r2, r3, r5)
                r8.label = r4
                java.lang.Object r9 = r9.getBookRack(r1, r8)
                if (r9 != r0) goto L50
                goto L8c
            L50:
                com.novelah.net.response.GetUserFavoriteNovelsResp r9 = (com.novelah.net.response.GetUserFavoriteNovelsResp) r9
                com.novelah.page.follow.BookRackViewModel r1 = com.novelah.page.follow.BookRackViewModel.this
                r1.setRefreshState(r2)
                if (r9 == 0) goto Lb9
                com.novelah.page.follow.BookRackViewModel r1 = com.novelah.page.follow.BookRackViewModel.this
                java.util.List r2 = r9.getArticleFavoritesList()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
                r6 = r2
                r2 = r1
                r1 = r6
                r6 = r9
            L69:
                boolean r9 = r1.hasNext()
                if (r9 == 0) goto L8d
                java.lang.Object r9 = r1.next()
                com.novelah.net.response.NovelBean r9 = (com.novelah.net.response.NovelBean) r9
                com.novelah.page.follow.BookRackViewModel$initData$1$1$1$1 r7 = new com.novelah.page.follow.BookRackViewModel$initData$1$1$1$1
                r7.<init>(r9, r5)
                kotlinx.coroutines.Deferred r9 = com.example.mvvm.base.BaseViewModel.async$default(r2, r5, r7, r4, r5)
                r8.L$0 = r6
                r8.L$1 = r2
                r8.L$2 = r1
                r8.label = r3
                java.lang.Object r9 = r9.await(r8)
                if (r9 != r0) goto L69
            L8c:
                return r0
            L8d:
                com.novelah.page.follow.BookRackViewModel$initData$1$1$2 r9 = new com.novelah.page.follow.BookRackViewModel$initData$1$1$2
                r9.<init>(r6, r5)
                com.example.mvvm.base.BaseViewModel.async$default(r2, r5, r9, r4, r5)
                androidx.lifecycle.MutableLiveData r9 = r2.getVmNovelList()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.List r1 = r6.getArticleFavoritesList()
                java.util.Collection r1 = (java.util.Collection) r1
                r0.addAll(r1)
                r9.setValue(r0)
                androidx.lifecycle.MutableLiveData r9 = r2.getVmTotalCount()
                int r0 = r6.getTotalCount()
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                r9.setValue(r0)
            Lb9:
                com.novelah.page.follow.BookRackViewModel r9 = com.novelah.page.follow.BookRackViewModel.this
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.ShowContent
                r9.setDataState(r0)
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.follow.BookRackViewModel.C27141.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$loadMore$1", f = "BookRackViewModel.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27161 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27161(Continuation<? super C27161> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookRackViewModel.this.new C27161(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27161) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookRackViewModel.this.loadMoreStart();
                BookRackRepository bookRackRepository = BookRackViewModel.this.getBookRackRepository();
                GetUserFavoriteNovelsReq getUserFavoriteNovelsReq = new GetUserFavoriteNovelsReq(BookRackViewModel.this.pageIndex, 0, 2, null);
                this.label = 1;
                obj = bookRackRepository.getBookRack(getUserFavoriteNovelsReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetUserFavoriteNovelsResp getUserFavoriteNovelsResp = (GetUserFavoriteNovelsResp) obj;
            List<NovelBean> value = BookRackViewModel.this.getVmNovelList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            value.addAll(getUserFavoriteNovelsResp.getArticleFavoritesList());
            BookRackViewModel.this.getVmNovelList().setValue(value);
            BookRackViewModel.this.getVmTotalCount().setValue(Boxing.boxInt(getUserFavoriteNovelsResp.getTotalCount()));
            BookRackViewModel bookRackViewModel = BookRackViewModel.this;
            if (getUserFavoriteNovelsResp.getArticleFavoritesList().size() >= BookRackViewModel.this.pageSize) {
                z = true;
            }
            bookRackViewModel.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    public final void delBookRack(long novelId) {
        BaseViewModel.launch$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new C27141(null), new C27152(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$delBookRack$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$delBookRack$3", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookRackViewModel.this.new AnonymousClass3(continuation);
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
                BookRackViewModel.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$doReading$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$doReading$2", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27112 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27112(Continuation<? super C27112> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27112) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$getNovelInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$getNovelInfo$2", f = "BookRackViewModel.kt", i = {0}, l = {158}, m = "invokeSuspend", n = {ImagesContract.LOCAL}, s = {"L$0"})
    public static final class C27132 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        int label;
        final /* synthetic */ BookRackViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27132(String str, BookRackViewModel bookRackViewModel, Continuation<? super C27132> continuation) {
            super(2, continuation);
            this.$novelId = str;
            this.this$0 = bookRackViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27132(this.$novelId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27132) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NovelBean novelBean;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    novelBean = (NovelBean) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                NovelBean novelBeanI1I = IL.m10291IL().I1I(Long.parseLong(this.$novelId));
                if (novelBeanI1I == null) {
                    return Unit.INSTANCE;
                }
                Deferred deferredAsync$default = BaseViewModel.async$default(this.this$0, null, new BookRackViewModel$getNovelInfo$2$chapterBeanList$1(novelBeanI1I, null), 1, null);
                this.L$0 = novelBeanI1I;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                novelBean = novelBeanI1I;
                obj = objAwait;
            }
            List list = (List) obj;
            if (AbstractC3165ILl.IL1Iii(list)) {
                return Unit.INSTANCE;
            }
            com.novelah.util.IiL.ILil().I1I("chapterBeans", list);
            this.this$0.getVmReadingNovelBean().setValue(novelBean);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$initData$2", f = "BookRackViewModel.kt", i = {1}, l = {80, 97}, m = "invokeSuspend", n = {"novelBeanList"}, s = {"L$0"})
    public static final class C27152 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C27152(Continuation<? super C27152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookRackViewModel.this.new C27152(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27152) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:7:0x001b, B:24:0x007f, B:26:0x0085, B:29:0x00a3, B:31:0x00d6, B:13:0x002a, B:19:0x0052, B:21:0x005f, B:23:0x0062, B:16:0x003e), top: B:36:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d6 A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:7:0x001b, B:24:0x007f, B:26:0x0085, B:29:0x00a3, B:31:0x00d6, B:13:0x002a, B:19:0x0052, B:21:0x005f, B:23:0x0062, B:16:0x003e), top: B:36:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.follow.BookRackViewModel.C27152.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.BookRackViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.BookRackViewModel$loadMore$2", f = "BookRackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27172 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27172(Continuation<? super C27172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookRackViewModel.this.new C27172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27172) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BookRackViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookRackRepository bookRackRepository_delegate$lambda$0() {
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
    public static final NovelDetailRepository novelDetailRepository_delegate$lambda$2() {
        return new NovelDetailRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$1() {
        return new SplashRepository();
    }

    public final void delBookRack(List<Long> novelIdList) {
        Intrinsics.checkNotNullParameter(novelIdList, "novelIdList");
        launch(new AnonymousClass2(novelIdList, null), new AnonymousClass3(null));
    }

    public final void doReading(String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new C27101(novelId, null), new C27112(null));
    }

    public final void getNovelInfo(String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new C27121(novelId, null), new C27132(novelId, this, null));
    }

    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    public final MutableLiveData<List<NovelBean>> getVmNovelList() {
        return this.vmNovelList;
    }

    public final MutableLiveData<ChapterBean> getVmReadingChapterBean() {
        return this.vmReadingChapterBean;
    }

    public final MutableLiveData<NovelBean> getVmReadingNovelBean() {
        return this.vmReadingNovelBean;
    }

    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    public final MutableLiveData<Integer> getVmTotalCount() {
        return this.vmTotalCount;
    }

    public final void loadMore() {
        this.pageIndex++;
        launch(new C27161(null), new C27172(null));
    }

    public final void setVmNovelDetailInfoResp(MutableLiveData<GetNovelDetailInfoResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmNovelDetailInfoResp = mutableLiveData;
    }

    public final void setVmReadingChapterBean(MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmReadingChapterBean = mutableLiveData;
    }

    public final void setVmReadingNovelBean(MutableLiveData<NovelBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmReadingNovelBean = mutableLiveData;
    }
}
