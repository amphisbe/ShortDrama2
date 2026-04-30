package com.novelah.page.history.read;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AddCollectReq;
import com.novelah.net.request.BatchDeleteNovelReadRecordReq;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.GetMyReadHistoryReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.MyReadHistoryBean;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u001fH\u0002J\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'J\u0016\u0010)\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'2\u0006\u0010*\u001a\u00020'J\u0014\u0010+\u001a\u00020\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082D¢\u0006\u0002\n\u0000R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0017¨\u0006."}, d2 = {"Lcom/novelah/page/history/read/ViewBookHistoryVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "viewBookHistoryRepository", "Lcom/novelah/page/history/read/ViewBookHistoryRepository;", "getViewBookHistoryRepository", "()Lcom/novelah/page/history/read/ViewBookHistoryRepository;", "viewBookHistoryRepository$delegate", "Lkotlin/Lazy;", "myReadHistoryBeanList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/MyReadHistoryBean;", "getMyReadHistoryBeanList", "()Landroidx/lifecycle/MutableLiveData;", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "vmChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmChapterBean", "setVmChapterBean", "(Landroidx/lifecycle/MutableLiveData;)V", "vmShowSelectState", "", "getVmShowSelectState", "pageIndex", "", "pageSize", "initData", "", "getMyReadHistory", "loadMore", "vmAddCollectSuccess", "getVmAddCollectSuccess", "setVmAddCollectSuccess", "addCollect", "novelId", "", "getNovelDetail", "doReading", "novelChapterId", "batchDeleteNovelReadRecord", "novelIdList", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewBookHistoryVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: viewBookHistoryRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewBookHistoryRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.history.read.ll丨L1ii
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ViewBookHistoryVM.viewBookHistoryRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<MyReadHistoryBean>> myReadHistoryBeanList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChapterBean> vmChapterBean = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 10;

    @NotNull
    private MutableLiveData<Boolean> vmAddCollectSuccess = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$addCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$addCollect$1", f = "ViewBookHistoryVM.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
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
            return ViewBookHistoryVM.this.new AnonymousClass1(this.$novelId, continuation);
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
                ViewBookHistoryRepository viewBookHistoryRepository = ViewBookHistoryVM.this.getViewBookHistoryRepository();
                AddCollectReq addCollectReq = new AddCollectReq(this.$novelId);
                this.label = 1;
                if (viewBookHistoryRepository.addCollect(addCollectReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ViewBookHistoryVM.this.getVmAddCollectSuccess().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$batchDeleteNovelReadRecord$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$batchDeleteNovelReadRecord$1", f = "ViewBookHistoryVM.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27661 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $novelIdList;
        int label;
        final /* synthetic */ ViewBookHistoryVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27661(List<Long> list, ViewBookHistoryVM viewBookHistoryVM, Continuation<? super C27661> continuation) {
            super(1, continuation);
            this.$novelIdList = list;
            this.this$0 = viewBookHistoryVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27661(this.$novelIdList, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27661) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BatchDeleteNovelReadRecordReq batchDeleteNovelReadRecordReq = new BatchDeleteNovelReadRecordReq(this.$novelIdList);
                this.label = 1;
                obj = apiService.batchDeleteNovelReadRecord(batchDeleteNovelReadRecordReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmShowSelectState().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$doReading$1", f = "ViewBookHistoryVM.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27671 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelChapterId;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27671(String str, String str2, Continuation<? super C27671> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$novelChapterId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27671(this.$novelId, this.$novelChapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27671) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ViewBookHistoryRepository viewBookHistoryRepository = ViewBookHistoryVM.this.getViewBookHistoryRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, this.$novelChapterId);
                this.label = 1;
                obj = viewBookHistoryRepository.doReading(doReadingReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            if (chapterBean != null) {
                ViewBookHistoryVM.this.getVmChapterBean().setValue(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$getMyReadHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$getMyReadHistory$1", f = "ViewBookHistoryVM.kt", i = {0}, l = {63}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nViewBookHistoryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBookHistoryVM.kt\ncom/novelah/page/history/read/ViewBookHistoryVM$getMyReadHistory$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final class C27681 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27681(Continuation<? super C27681> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27681(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27681) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v5, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<MyReadHistoryBean> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyReadHistoryReq getMyReadHistoryReq = new GetMyReadHistoryReq(ViewBookHistoryVM.this.pageIndex, ViewBookHistoryVM.this.pageSize);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object myReadHistory = apiService.getMyReadHistory(getMyReadHistoryReq, this);
                if (myReadHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = myReadHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            List<MyReadHistoryBean> value = ViewBookHistoryVM.this.getMyReadHistoryBeanList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (!value.isEmpty()) {
                list = value;
            } else {
                list = null;
            }
            if (list != null) {
                ViewBookHistoryVM viewBookHistoryVM = ViewBookHistoryVM.this;
                value.addAll((Collection) objectRef2.element);
                viewBookHistoryVM.getMyReadHistoryBeanList().setValue(value);
                if (((List) objectRef2.element).size() < viewBookHistoryVM.pageSize) {
                    z = false;
                }
                viewBookHistoryVM.setLoadMoreStatus(z);
            } else {
                ViewBookHistoryVM.this.setLoadMoreStatus(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$getNovelDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$getNovelDetail$1", f = "ViewBookHistoryVM.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C27701 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27701(String str, Continuation<? super C27701> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27701(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27701) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ViewBookHistoryRepository viewBookHistoryRepository = ViewBookHistoryVM.this.getViewBookHistoryRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelDetailInfoReq = viewBookHistoryRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (novelDetailInfoReq == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = novelDetailInfoReq;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetNovelDetailInfoResp) objectRef2.element) != null) {
                ViewBookHistoryVM.this.getVmNovelDetailInfoResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$initData$1", f = "ViewBookHistoryVM.kt", i = {0}, l = {38}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nViewBookHistoryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBookHistoryVM.kt\ncom/novelah/page/history/read/ViewBookHistoryVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final class C27711 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27711(Continuation<? super C27711> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27711(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27711) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ViewBookHistoryVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyReadHistoryReq getMyReadHistoryReq = new GetMyReadHistoryReq(ViewBookHistoryVM.this.pageIndex, ViewBookHistoryVM.this.pageSize);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object myReadHistory = apiService.getMyReadHistory(getMyReadHistoryReq, this);
                if (myReadHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = myReadHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            ViewBookHistoryVM.this.setRefreshState(false);
            T t = objectRef2.element;
            ViewBookHistoryVM viewBookHistoryVM = ViewBookHistoryVM.this;
            if (((List) t).isEmpty()) {
                viewBookHistoryVM.setDataState(DataState.Empty);
            } else {
                viewBookHistoryVM.setDataState(DataState.ShowContent);
            }
            MutableLiveData<List<MyReadHistoryBean>> myReadHistoryBeanList = viewBookHistoryVM.getMyReadHistoryBeanList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) objectRef2.element);
            myReadHistoryBeanList.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new C27711(null), new C27722(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$batchDeleteNovelReadRecord$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$batchDeleteNovelReadRecord$2", f = "ViewBookHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new AnonymousClass2(continuation);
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
                ViewBookHistoryVM.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$getMyReadHistory$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$getMyReadHistory$2", f = "ViewBookHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27692 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27692(Continuation<? super C27692> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27692(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27692) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewBookHistoryVM.this.pageIndex--;
                ViewBookHistoryVM.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.read.ViewBookHistoryVM$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.read.ViewBookHistoryVM$initData$2", f = "ViewBookHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27722 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27722(Continuation<? super C27722> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewBookHistoryVM.this.new C27722(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27722) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewBookHistoryVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void getMyReadHistory() {
        launch(new C27681(null), new C27692(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewBookHistoryRepository getViewBookHistoryRepository() {
        return (ViewBookHistoryRepository) this.viewBookHistoryRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewBookHistoryRepository viewBookHistoryRepository_delegate$lambda$0() {
        return new ViewBookHistoryRepository();
    }

    public final void addCollect(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        if (novelId.length() == 0 || Intrinsics.areEqual(novelId, AbstractJsonLexerKt.NULL)) {
            return;
        }
        BaseViewModel.launch$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void batchDeleteNovelReadRecord(@NotNull List<Long> novelIdList) {
        Intrinsics.checkNotNullParameter(novelIdList, "novelIdList");
        launch(new C27661(novelIdList, this, null), new AnonymousClass2(null));
    }

    public final void doReading(@NotNull String novelId, @NotNull String novelChapterId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        BaseViewModel.launchWithLoading$default(this, new C27671(novelId, novelChapterId, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<List<MyReadHistoryBean>> getMyReadHistoryBeanList() {
        return this.myReadHistoryBeanList;
    }

    public final void getNovelDetail(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launchWithLoading$default(this, new C27701(novelId, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmAddCollectSuccess() {
        return this.vmAddCollectSuccess;
    }

    @NotNull
    public final MutableLiveData<ChapterBean> getVmChapterBean() {
        return this.vmChapterBean;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    public final void loadMore() {
        this.pageIndex++;
        getMyReadHistory();
    }

    public final void setVmAddCollectSuccess(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmAddCollectSuccess = mutableLiveData;
    }

    public final void setVmChapterBean(@NotNull MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmChapterBean = mutableLiveData;
    }
}
