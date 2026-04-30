package com.novelah.page.download;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.AddCollectReq;
import com.novelah.net.request.ChapterDownloadListReq;
import com.novelah.net.request.GetUserFavoriteNovelsReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.ChapterListResp;
import com.novelah.net.response.GetUserFavoriteNovelsResp;
import com.novelah.page.follow.BookRackRepository;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Deferred;
import org.greenrobot.osgi.service.application.ApplicationAdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u001c\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&J\u0006\u0010(\u001a\u00020!R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/novelah/page/download/DownloadViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "downloadRepository", "Lcom/novelah/page/download/DownloadRepository;", "getDownloadRepository", "()Lcom/novelah/page/download/DownloadRepository;", "downloadRepository$delegate", "Lkotlin/Lazy;", "bookRackRepository", "Lcom/novelah/page/follow/BookRackRepository;", "getBookRackRepository", "()Lcom/novelah/page/follow/BookRackRepository;", "bookRackRepository$delegate", ApplicationAdminPermission.LOCK_ACTION, "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "vmChapterListResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/ChapterListResp;", "getVmChapterListResp", "()Landroidx/lifecycle/MutableLiveData;", "vmDownloadBean", "Lcom/novelah/net/response/ChapterBean;", "getVmDownloadBean", "vmDownloadState", "Lcom/novelah/page/download/DownloadState;", "getVmDownloadState", "setVmDownloadState", "(Landroidx/lifecycle/MutableLiveData;)V", "getList", "", "novelId", "", "downloadFile", "selectedList", "", "Lcom/novelah/net/response/ChapterListResp$ChapterChild;", "cacheNovelList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: downloadRepository$delegate, reason: from kotlin metadata */
    private final Lazy downloadRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.download.IL丨丨l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DownloadViewModel.downloadRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: bookRackRepository$delegate, reason: from kotlin metadata */
    private final Lazy bookRackRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.download.Lil
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DownloadViewModel.bookRackRepository_delegate$lambda$1();
        }
    });
    private final ReentrantLock lock = new ReentrantLock();
    private final MutableLiveData<ChapterListResp> vmChapterListResp = new MutableLiveData<>();
    private final MutableLiveData<ChapterBean> vmDownloadBean = new MutableLiveData<>();
    private MutableLiveData<DownloadState> vmDownloadState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$cacheNovelList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$cacheNovelList$1", f = "DownloadViewModel.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return DownloadViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                BookRackRepository bookRackRepository = DownloadViewModel.this.getBookRackRepository();
                GetUserFavoriteNovelsReq getUserFavoriteNovelsReq = new GetUserFavoriteNovelsReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object bookRack = bookRackRepository.getBookRack(getUserFavoriteNovelsReq, this);
                if (bookRack == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = bookRack;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            Object obj2 = objectRef2.element;
            if (((GetUserFavoriteNovelsResp) obj2).getArticleFavoritesList().isEmpty()) {
                obj2 = null;
            }
            if (((GetUserFavoriteNovelsResp) obj2) != null) {
                BaseViewModel.async$default(DownloadViewModel.this, null, new DownloadViewModel$cacheNovelList$1$2$1(objectRef2, null), 1, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$downloadFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$downloadFile$1", f = "DownloadViewModel.kt", i = {1}, l = {71, 85}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$1"})
    public static final class C26961 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $novelId;
        final /* synthetic */ List<ChapterListResp.ChapterChild> $selectedList;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$downloadFile$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$downloadFile$1$1", f = "DownloadViewModel.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06311 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
            final /* synthetic */ long $novelId;
            int label;
            final /* synthetic */ DownloadViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06311(DownloadViewModel downloadViewModel, long j, Continuation<? super C06311> continuation) {
                super(1, continuation);
                this.this$0 = downloadViewModel;
                this.$novelId = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C06311(this.this$0, this.$novelId, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((C06311) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DownloadRepository downloadRepository = this.this$0.getDownloadRepository();
                AddCollectReq addCollectReq = new AddCollectReq(String.valueOf(this.$novelId));
                this.label = 1;
                Object objAddCollect = downloadRepository.addCollect(addCollectReq, this);
                if (objAddCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAddCollect;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26961(List<ChapterListResp.ChapterChild> list, long j, Continuation<? super C26961> continuation) {
            super(1, continuation);
            this.$selectedList = list;
            this.$novelId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return DownloadViewModel.this.new C26961(this.$selectedList, this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26961) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
        
            if (r9.await(r8) == r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x009a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0092 -> B:20:0x0093). Please report as a decompilation issue!!! */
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
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L30
                if (r1 == r3) goto L2c
                if (r1 != r2) goto L24
                java.lang.Object r1 = r8.L$3
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r5 = r8.L$2
                java.util.Iterator r5 = (java.util.Iterator) r5
                java.lang.Object r6 = r8.L$1
                java.util.Collection r6 = (java.util.Collection) r6
                java.lang.Object r7 = r8.L$0
                com.novelah.page.download.DownloadViewModel r7 = (com.novelah.page.download.DownloadViewModel) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L93
            L24:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L2c:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L54
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                com.novelah.page.download.DownloadViewModel r9 = com.novelah.page.download.DownloadViewModel.this
                androidx.lifecycle.MutableLiveData r9 = r9.getVmDownloadState()
                com.novelah.page.download.DownloadState r1 = com.novelah.page.download.DownloadState.Downloading
                r9.setValue(r1)
                com.novelah.page.download.DownloadViewModel r9 = com.novelah.page.download.DownloadViewModel.this
                com.novelah.page.download.DownloadViewModel$downloadFile$1$1 r1 = new com.novelah.page.download.DownloadViewModel$downloadFile$1$1
                long r5 = r8.$novelId
                r1.<init>(r9, r5, r4)
                kotlinx.coroutines.Deferred r9 = com.example.mvvm.base.BaseViewModel.async$default(r9, r4, r1, r3, r4)
                r8.label = r3
                java.lang.Object r9 = r9.await(r8)
                if (r9 != r0) goto L54
                goto L91
            L54:
                java.util.List<com.novelah.net.response.ChapterListResp$ChapterChild> r9 = r8.$selectedList
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                com.novelah.page.download.DownloadViewModel r1 = com.novelah.page.download.DownloadViewModel.this
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r6)
                r5.<init>(r6)
                java.util.Iterator r9 = r9.iterator()
                r7 = r1
                r1 = r5
                r5 = r9
            L6c:
                boolean r9 = r5.hasNext()
                if (r9 == 0) goto L9a
                java.lang.Object r9 = r5.next()
                com.novelah.net.response.ChapterListResp$ChapterChild r9 = (com.novelah.net.response.ChapterListResp.ChapterChild) r9
                com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1 r6 = new com.novelah.page.download.DownloadViewModel$downloadFile$1$2$1
                r6.<init>(r7, r9, r4)
                kotlinx.coroutines.Deferred r9 = com.example.mvvm.base.BaseViewModel.async$default(r7, r4, r6, r3, r4)
                r8.L$0 = r7
                r8.L$1 = r1
                r8.L$2 = r5
                r8.L$3 = r1
                r8.label = r2
                java.lang.Object r9 = r9.await(r8)
                if (r9 != r0) goto L92
            L91:
                return r0
            L92:
                r6 = r1
            L93:
                kotlin.Unit r9 = (kotlin.Unit) r9
                r1.add(r9)
                r1 = r6
                goto L6c
            L9a:
                java.util.List r1 = (java.util.List) r1
                com.novelah.page.download.DownloadViewModel r9 = com.novelah.page.download.DownloadViewModel.this
                androidx.lifecycle.MutableLiveData r9 = r9.getVmDownloadState()
                com.novelah.page.download.DownloadState r0 = com.novelah.page.download.DownloadState.Success
                r9.setValue(r0)
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.download.DownloadViewModel.C26961.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$getList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$getList$1", f = "DownloadViewModel.kt", i = {0, 1}, l = {42, 56}, m = "invokeSuspend", n = {"bean", "bean"}, s = {"L$0", "L$0"})
    public static final class C26971 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26971(long j, Continuation<? super C26971> continuation) {
            super(1, continuation);
            this.$novelId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return DownloadViewModel.this.new C26971(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26971) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            T t;
            DownloadViewModel downloadViewModel;
            Ref.ObjectRef objectRef3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        downloadViewModel = (DownloadViewModel) this.L$1;
                        objectRef3 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        downloadViewModel.setDataState(DataState.ShowContent);
                        downloadViewModel.getVmChapterListResp().setValue(objectRef3.element);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$1;
                objectRef2 = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
            } else {
                ResultKt.throwOnFailure(obj);
                DownloadViewModel.this.setDataState(DataState.Loading);
                objectRef = new Ref.ObjectRef();
                DownloadRepository downloadRepository = DownloadViewModel.this.getDownloadRepository();
                ChapterDownloadListReq chapterDownloadListReq = new ChapterDownloadListReq(this.$novelId);
                this.L$0 = objectRef;
                this.L$1 = objectRef;
                this.label = 1;
                Object downloadList = downloadRepository.getDownloadList(chapterDownloadListReq, this);
                if (downloadList != coroutine_suspended) {
                    objectRef2 = objectRef;
                    t = downloadList;
                }
                return coroutine_suspended;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            DownloadViewModel downloadViewModel2 = DownloadViewModel.this;
            ChapterListResp chapterListResp = (ChapterListResp) t2;
            if (chapterListResp.chapterMsg.isEmpty()) {
                downloadViewModel2.setDataState(DataState.Empty);
                return Unit.INSTANCE;
            }
            Deferred deferredAsync$default = BaseViewModel.async$default(downloadViewModel2, null, new DownloadViewModel$getList$1$1$1(chapterListResp, null), 1, null);
            this.L$0 = objectRef2;
            this.L$1 = downloadViewModel2;
            this.label = 2;
            if (deferredAsync$default.await(this) != coroutine_suspended) {
                downloadViewModel = downloadViewModel2;
                objectRef3 = objectRef2;
                downloadViewModel.setDataState(DataState.ShowContent);
                downloadViewModel.getVmChapterListResp().setValue(objectRef3.element);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$downloadFile$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$downloadFile$2", f = "DownloadViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadViewModel.this.new AnonymousClass2(continuation);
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
                DownloadViewModel.this.cancelAllJob();
                DownloadViewModel.this.getVmDownloadState().setValue(DownloadState.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.download.DownloadViewModel$getList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.download.DownloadViewModel$getList$2", f = "DownloadViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26982 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26982(Continuation<? super C26982> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadViewModel.this.new C26982(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26982) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DownloadViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookRackRepository bookRackRepository_delegate$lambda$1() {
        return new BookRackRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadRepository downloadRepository_delegate$lambda$0() {
        return new DownloadRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookRackRepository getBookRackRepository() {
        return (BookRackRepository) this.bookRackRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DownloadRepository getDownloadRepository() {
        return (DownloadRepository) this.downloadRepository.getValue();
    }

    public final void cacheNovelList() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    public final void downloadFile(long novelId, List<ChapterListResp.ChapterChild> selectedList) {
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        launch(new C26961(selectedList, novelId, null), new AnonymousClass2(null));
    }

    public final void getList(long novelId) {
        launch(new C26971(novelId, null), new C26982(null));
    }

    public final ReentrantLock getLock() {
        return this.lock;
    }

    public final MutableLiveData<ChapterListResp> getVmChapterListResp() {
        return this.vmChapterListResp;
    }

    public final MutableLiveData<ChapterBean> getVmDownloadBean() {
        return this.vmDownloadBean;
    }

    public final MutableLiveData<DownloadState> getVmDownloadState() {
        return this.vmDownloadState;
    }

    public final void setVmDownloadState(MutableLiveData<DownloadState> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmDownloadState = mutableLiveData;
    }
}
