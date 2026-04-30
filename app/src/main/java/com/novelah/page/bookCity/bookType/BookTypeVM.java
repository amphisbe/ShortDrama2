package com.novelah.page.bookCity.bookType;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.GetBookTypeTopListReq;
import com.novelah.net.response.GetBookTypeTopListResp;
import com.novelah.net.response.NovelBean;
import com.novelah.page.bookCity.BookCityRepository;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/novelah/page/bookCity/bookType/BookTypeVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "Lkotlin/Lazy;", "vmTopList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/NovelBean;", "getVmTopList", "()Landroidx/lifecycle/MutableLiveData;", "vmRecentlyList", "getVmRecentlyList", "pageIndex", "", "initData", "", "categoryId", "", "loadMore", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookTypeVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.bookType.I丨iL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookTypeVM.bookCityRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<NovelBean>> vmTopList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<NovelBean>> vmRecentlyList = new MutableLiveData<>();
    private int pageIndex = 1;

    /* JADX INFO: renamed from: com.novelah.page.bookCity.bookType.BookTypeVM$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.bookType.BookTypeVM$initData$1", f = "BookTypeVM.kt", i = {0}, l = {24}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nBookTypeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookTypeVM.kt\ncom/novelah/page/bookCity/bookType/BookTypeVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $categoryId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$categoryId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookTypeVM.this.new AnonymousClass1(this.$categoryId, continuation);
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
            List<NovelBean> recentlyList;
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
                BookTypeVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                BookCityRepository bookCityRepository = BookTypeVM.this.getBookCityRepository();
                GetBookTypeTopListReq getBookTypeTopListReq = new GetBookTypeTopListReq(this.$categoryId, BookTypeVM.this.pageIndex, null, 4, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object bookTypeTopList = bookCityRepository.getBookTypeTopList(getBookTypeTopListReq, this);
                if (bookTypeTopList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = bookTypeTopList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            GetBookTypeTopListResp getBookTypeTopListResp = (GetBookTypeTopListResp) objectRef2.element;
            if (getBookTypeTopListResp != null && (recentlyList = getBookTypeTopListResp.getRecentlyList()) != null) {
                BookTypeVM bookTypeVM = BookTypeVM.this;
                if (recentlyList.isEmpty()) {
                    bookTypeVM.setDataState(DataState.Empty);
                } else {
                    MutableLiveData<List<NovelBean>> vmRecentlyList = bookTypeVM.getVmRecentlyList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(((GetBookTypeTopListResp) objectRef2.element).getRecentlyList());
                    vmRecentlyList.setValue(arrayList);
                    bookTypeVM.setDataState(DataState.ShowContent);
                }
            }
            BookTypeVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.bookType.BookTypeVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.bookType.BookTypeVM$loadMore$1", f = "BookTypeVM.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    public static final class C26661 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $categoryId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26661(String str, Continuation<? super C26661> continuation) {
            super(1, continuation);
            this.$categoryId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookTypeVM.this.new C26661(this.$categoryId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26661) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Integer numBoxInt;
            List<NovelBean> recentlyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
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
                BookCityRepository bookCityRepository = BookTypeVM.this.getBookCityRepository();
                GetBookTypeTopListReq getBookTypeTopListReq = new GetBookTypeTopListReq(this.$categoryId, BookTypeVM.this.pageIndex, null, 4, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object bookTypeTopList = bookCityRepository.getBookTypeTopList(getBookTypeTopListReq, this);
                if (bookTypeTopList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = bookTypeTopList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetBookTypeTopListResp) objectRef2.element) != null) {
                BookTypeVM bookTypeVM = BookTypeVM.this;
                List<NovelBean> value = bookTypeVM.getVmRecentlyList().getValue();
                if (value == null) {
                    value = new ArrayList<>();
                }
                value.addAll(((GetBookTypeTopListResp) objectRef2.element).getRecentlyList());
                bookTypeVM.getVmRecentlyList().setValue(value);
            }
            BookTypeVM bookTypeVM2 = BookTypeVM.this;
            GetBookTypeTopListResp getBookTypeTopListResp = (GetBookTypeTopListResp) objectRef2.element;
            if (getBookTypeTopListResp != null && (recentlyList = getBookTypeTopListResp.getRecentlyList()) != null) {
                numBoxInt = Boxing.boxInt(recentlyList.size());
            } else {
                numBoxInt = null;
            }
            Intrinsics.checkNotNull(numBoxInt);
            if (numBoxInt.intValue() < 10) {
                z = false;
            }
            bookTypeVM2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.bookType.BookTypeVM$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.bookType.BookTypeVM$initData$2", f = "BookTypeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookTypeVM.this.new AnonymousClass2(continuation);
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
                BookTypeVM.this.setRefreshState(false);
                BookTypeVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.bookType.BookTypeVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.bookType.BookTypeVM$loadMore$2", f = "BookTypeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26672 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26672(Continuation<? super C26672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookTypeVM.this.new C26672(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26672) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BookTypeVM.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookCityRepository bookCityRepository_delegate$lambda$0() {
        return new BookCityRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookCityRepository getBookCityRepository() {
        return (BookCityRepository) this.bookCityRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<List<NovelBean>> getVmRecentlyList() {
        return this.vmRecentlyList;
    }

    @NotNull
    public final MutableLiveData<List<NovelBean>> getVmTopList() {
        return this.vmTopList;
    }

    public final void initData(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.pageIndex = 1;
        launch(new AnonymousClass1(categoryId, null), new AnonymousClass2(null));
    }

    public final void loadMore(@NotNull String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.pageIndex++;
        launch(new C26661(categoryId, null), new C26672(null));
    }
}
