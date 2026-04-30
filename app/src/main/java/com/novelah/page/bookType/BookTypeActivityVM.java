package com.novelah.page.bookType;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.RecommendReq;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.RecommendPageResp;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001a0%j\b\u0012\u0004\u0012\u00020\u001a`&J&\u0010'\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001a0%j\b\u0012\u0004\u0012\u00020\u001a`&R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001c¨\u0006("}, d2 = {"Lcom/novelah/page/bookType/BookTypeActivityVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookTagRepository", "Lcom/novelah/page/bookType/BookTypeRepository;", "getBookTagRepository", "()Lcom/novelah/page/bookType/BookTypeRepository;", "bookTagRepository$delegate", "Lkotlin/Lazy;", "vmBookResp", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/NovelBean;", "getVmBookResp", "()Landroidx/lifecycle/MutableLiveData;", "page", "", "getPage", "()I", "setPage", "(I)V", "pageSize", "getPageSize", "setPageSize", "recentlyList", "", "getRecentlyList", "()Ljava/lang/String;", "correctionList", "getCorrectionList", "limitFreeList", "getLimitFreeList", "initData", "", "recommendCode", "novelIdArray", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "loadMore", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookTypeActivityVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookTagRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookTagRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookType.L丨1丨1丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookTypeActivityVM.bookTagRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<NovelBean>> vmBookResp = new MutableLiveData<>(new ArrayList());
    private int page = 1;
    private int pageSize = 10;

    @NotNull
    private final String recentlyList = "recentlyList";

    @NotNull
    private final String correctionList = "correctionList";

    @NotNull
    private final String limitFreeList = "limitFreeList";

    /* JADX INFO: renamed from: com.novelah.page.bookType.BookTypeActivityVM$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookType.BookTypeActivityVM$initData$1", f = "BookTypeActivityVM.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nBookTypeActivityVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookTypeActivityVM.kt\ncom/novelah/page/bookType/BookTypeActivityVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<String> $novelIdArray;
        final /* synthetic */ String $recommendCode;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, ArrayList<String> arrayList, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$recommendCode = str;
            this.$novelIdArray = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookTypeActivityVM.this.new AnonymousClass1(this.$recommendCode, this.$novelIdArray, continuation);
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
                BookTypeActivityVM.this.setPage(1);
                BookTypeActivityVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                BookTypeRepository bookTagRepository = BookTypeActivityVM.this.getBookTagRepository();
                RecommendReq recommendReq = new RecommendReq(this.$recommendCode, String.valueOf(BookTypeActivityVM.this.getPage()), String.valueOf(BookTypeActivityVM.this.getPageSize()), this.$novelIdArray);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object recommendList = bookTagRepository.getRecommendList(recommendReq, this);
                if (recommendList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = recommendList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            BookTypeActivityVM.this.setRefreshState(false);
            String str = this.$recommendCode;
            if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getRecentlyList())) {
                ((RecommendPageResp) objectRef2.element).getRecentlyList().size();
                MutableLiveData<List<NovelBean>> vmBookResp = BookTypeActivityVM.this.getVmBookResp();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(((RecommendPageResp) objectRef2.element).getRecentlyList());
                vmBookResp.setValue(arrayList);
            } else if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getCorrectionList())) {
                ((RecommendPageResp) objectRef2.element).getCorrectionList().size();
                MutableLiveData<List<NovelBean>> vmBookResp2 = BookTypeActivityVM.this.getVmBookResp();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(((RecommendPageResp) objectRef2.element).getCorrectionList());
                vmBookResp2.setValue(arrayList2);
            } else if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getLimitFreeList())) {
                ((RecommendPageResp) objectRef2.element).getLimitFreeList().size();
                MutableLiveData<List<NovelBean>> vmBookResp3 = BookTypeActivityVM.this.getVmBookResp();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(((RecommendPageResp) objectRef2.element).getLimitFreeList());
                vmBookResp3.setValue(arrayList3);
            }
            if (BookTypeActivityVM.this.getVmBookResp().getValue() != null && (!r9.isEmpty())) {
                BookTypeActivityVM.this.setDataState(DataState.ShowContent);
            } else {
                BookTypeActivityVM.this.setDataState(DataState.Empty);
            }
            BookTypeActivityVM.this.getVmBookResp().postValue(BookTypeActivityVM.this.getVmBookResp().getValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookType.BookTypeActivityVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookType.BookTypeActivityVM$loadMore$1", f = "BookTypeActivityVM.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26921 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<String> $novelIdArray;
        final /* synthetic */ String $recommendCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26921(String str, ArrayList<String> arrayList, Continuation<? super C26921> continuation) {
            super(1, continuation);
            this.$recommendCode = str;
            this.$novelIdArray = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookTypeActivityVM.this.new C26921(this.$recommendCode, this.$novelIdArray, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26921) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int size;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                BookTypeActivityVM.this.loadMoreStart();
                BookTypeActivityVM bookTypeActivityVM = BookTypeActivityVM.this;
                bookTypeActivityVM.setPage(bookTypeActivityVM.getPage() + 1);
                BookTypeRepository bookTagRepository = BookTypeActivityVM.this.getBookTagRepository();
                RecommendReq recommendReq = new RecommendReq(this.$recommendCode, String.valueOf(BookTypeActivityVM.this.getPage()), String.valueOf(BookTypeActivityVM.this.getPageSize()), this.$novelIdArray);
                this.label = 1;
                obj = bookTagRepository.getRecommendList(recommendReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecommendPageResp recommendPageResp = (RecommendPageResp) obj;
            String str = this.$recommendCode;
            if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getRecentlyList())) {
                size = recommendPageResp.getRecentlyList().size();
                List<NovelBean> value = BookTypeActivityVM.this.getVmBookResp().getValue();
                if (value != null) {
                    Boxing.boxBoolean(value.addAll(recommendPageResp.getRecentlyList()));
                }
            } else if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getCorrectionList())) {
                size = recommendPageResp.getCorrectionList().size();
                List<NovelBean> value2 = BookTypeActivityVM.this.getVmBookResp().getValue();
                if (value2 != null) {
                    Boxing.boxBoolean(value2.addAll(recommendPageResp.getCorrectionList()));
                }
            } else if (Intrinsics.areEqual(str, BookTypeActivityVM.this.getLimitFreeList())) {
                size = recommendPageResp.getLimitFreeList().size();
                List<NovelBean> value3 = BookTypeActivityVM.this.getVmBookResp().getValue();
                if (value3 != null) {
                    Boxing.boxBoolean(value3.addAll(recommendPageResp.getLimitFreeList()));
                }
            } else {
                size = 0;
            }
            BookTypeActivityVM.this.getVmBookResp().postValue(BookTypeActivityVM.this.getVmBookResp().getValue());
            BookTypeActivityVM bookTypeActivityVM2 = BookTypeActivityVM.this;
            if (size < bookTypeActivityVM2.getPageSize()) {
                z = false;
            }
            bookTypeActivityVM2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookType.BookTypeActivityVM$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookType.BookTypeActivityVM$initData$2", f = "BookTypeActivityVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookTypeActivityVM.this.new AnonymousClass2(continuation);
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
                BookTypeActivityVM.this.setDataState(DataState.Error);
                BookTypeActivityVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookType.BookTypeActivityVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookType.BookTypeActivityVM$loadMore$2", f = "BookTypeActivityVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26932 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26932(Continuation<? super C26932> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookTypeActivityVM.this.new C26932(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26932) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BookTypeActivityVM.this.setPage(r2.getPage() - 1);
                BookTypeActivityVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookTypeRepository bookTagRepository_delegate$lambda$0() {
        return new BookTypeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookTypeRepository getBookTagRepository() {
        return (BookTypeRepository) this.bookTagRepository.getValue();
    }

    @NotNull
    public final String getCorrectionList() {
        return this.correctionList;
    }

    @NotNull
    public final String getLimitFreeList() {
        return this.limitFreeList;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getRecentlyList() {
        return this.recentlyList;
    }

    @NotNull
    public final MutableLiveData<List<NovelBean>> getVmBookResp() {
        return this.vmBookResp;
    }

    public final void initData(@NotNull String recommendCode, @NotNull ArrayList<String> novelIdArray) {
        Intrinsics.checkNotNullParameter(recommendCode, "recommendCode");
        Intrinsics.checkNotNullParameter(novelIdArray, "novelIdArray");
        launch(new AnonymousClass1(recommendCode, novelIdArray, null), new AnonymousClass2(null));
    }

    public final void loadMore(@NotNull String recommendCode, @NotNull ArrayList<String> novelIdArray) {
        Intrinsics.checkNotNullParameter(recommendCode, "recommendCode");
        Intrinsics.checkNotNullParameter(novelIdArray, "novelIdArray");
        launch(new C26921(recommendCode, novelIdArray, null), new C26932(null));
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }
}
