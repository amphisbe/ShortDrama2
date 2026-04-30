package com.novelah.page.bookCity.columnWork;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.novelah.net.request.GetLanguageListReq;
import com.novelah.net.request.GetNovelCatalogListReq;
import com.novelah.net.request.SaveUserNovelLanguageReq;
import com.novelah.net.response.GetLanguageListResp;
import com.novelah.net.response.GetNovelCatalogListResp;
import com.novelah.net.response.LanguageBean;
import com.novelah.page.bookCity.BookCityRepository;
import com.novelah.page.video.LandscapeVideoActivity;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010#R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006$"}, d2 = {"Lcom/novelah/page/bookCity/columnWork/ColumnWorkViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "Lkotlin/Lazy;", "vmCatalogList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GetNovelCatalogListResp;", "getVmCatalogList", "()Landroidx/lifecycle/MutableLiveData;", "languageBeans", "Lcom/novelah/net/response/LanguageBean;", "getLanguageBeans", "saveState", "", "getSaveState", "getCatalogList", "", "getLanguageList", "saveLanguageList", LandscapeVideoActivity.EXTRA_ITEM, "", "getLanguageListR", "Lcom/novelah/net/response/GetLanguageListResp;", "req", "Lcom/novelah/net/request/GetLanguageListReq;", "(Lcom/novelah/net/request/GetLanguageListReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLanguageListR", "Lcom/novelah/net/request/SaveUserNovelLanguageReq;", "(Lcom/novelah/net/request/SaveUserNovelLanguageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColumnWorkViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.columnWork.Lil
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ColumnWorkViewModel.bookCityRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<GetNovelCatalogListResp>> vmCatalogList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<LanguageBean>> languageBeans = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> saveState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getCatalogList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getCatalogList$1", f = "ColumnWorkViewModel.kt", i = {0}, l = {20}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nColumnWorkViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColumnWorkViewModel.kt\ncom/novelah/page/bookCity/columnWork/ColumnWorkViewModel$getCatalogList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ColumnWorkViewModel.this.new AnonymousClass1(continuation);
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
                BookCityRepository bookCityRepository = ColumnWorkViewModel.this.getBookCityRepository();
                GetNovelCatalogListReq getNovelCatalogListReq = new GetNovelCatalogListReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelCatalogList = bookCityRepository.getNovelCatalogList(getNovelCatalogListReq, this);
                if (novelCatalogList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = novelCatalogList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            MutableLiveData<List<GetNovelCatalogListResp>> vmCatalogList = ColumnWorkViewModel.this.getVmCatalogList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) objectRef2.element);
            vmCatalogList.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageList$1", f = "ColumnWorkViewModel.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nColumnWorkViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColumnWorkViewModel.kt\ncom/novelah/page/bookCity/columnWork/ColumnWorkViewModel$getLanguageList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
    public static final class C26681 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26681(Continuation<? super C26681> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ColumnWorkViewModel.this.new C26681(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26681) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ColumnWorkViewModel columnWorkViewModel = ColumnWorkViewModel.this;
                GetLanguageListReq getLanguageListReq = new GetLanguageListReq();
                this.label = 1;
                obj = columnWorkViewModel.getLanguageListR(getLanguageListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetLanguageListResp getLanguageListResp = (GetLanguageListResp) obj;
            if (getLanguageListResp != null) {
                MutableLiveData<List<LanguageBean>> languageBeans = ColumnWorkViewModel.this.getLanguageBeans();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(getLanguageListResp.getLanguageList());
                languageBeans.setValue(arrayList);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageListR$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel", f = "ColumnWorkViewModel.kt", i = {}, l = {47}, m = "getLanguageListR", n = {}, s = {})
    public static final class C26691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26691(Continuation<? super C26691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ColumnWorkViewModel.this.getLanguageListR(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageList$1", f = "ColumnWorkViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26701 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26701(String str, Continuation<? super C26701> continuation) {
            super(1, continuation);
            this.$item = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ColumnWorkViewModel.this.new C26701(this.$item, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26701) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ColumnWorkViewModel columnWorkViewModel = ColumnWorkViewModel.this;
                SaveUserNovelLanguageReq saveUserNovelLanguageReq = new SaveUserNovelLanguageReq(this.$item);
                this.label = 1;
                if (columnWorkViewModel.saveLanguageListR(saveUserNovelLanguageReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ColumnWorkViewModel.this.getSaveState().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageListR$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel", f = "ColumnWorkViewModel.kt", i = {}, l = {52}, m = "saveLanguageListR", n = {}, s = {})
    public static final class C26721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C26721(Continuation<? super C26721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ColumnWorkViewModel.this.saveLanguageListR(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageList$2", f = "ColumnWorkViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ColumnWorkViewModel.this.new AnonymousClass2(continuation);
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
                ColumnWorkViewModel.this.getLanguageBeans().setValue(new ArrayList());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageList$2", f = "ColumnWorkViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26712 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26712(Continuation<? super C26712> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ColumnWorkViewModel.this.new C26712(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26712) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ColumnWorkViewModel.this.getSaveState().setValue(Boxing.boxBoolean(false));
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getLanguageListR(com.novelah.net.request.GetLanguageListReq r5, kotlin.coroutines.Continuation<? super com.novelah.net.response.GetLanguageListResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.C26691
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageListR$1 r0 = (com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.C26691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageListR$1 r0 = new com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$getLanguageListR$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getLanguageList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.getLanguageListR(com.novelah.net.request.GetLanguageListReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveLanguageListR(com.novelah.net.request.SaveUserNovelLanguageReq r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.C26721
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageListR$1 r0 = (com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.C26721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageListR$1 r0 = new com.novelah.page.bookCity.columnWork.ColumnWorkViewModel$saveLanguageListR$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.saveNovelLanguage(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.bookCity.columnWork.ColumnWorkViewModel.saveLanguageListR(com.novelah.net.request.SaveUserNovelLanguageReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void getCatalogList() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<List<LanguageBean>> getLanguageBeans() {
        return this.languageBeans;
    }

    public final void getLanguageList() {
        launch(new C26681(null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<Boolean> getSaveState() {
        return this.saveState;
    }

    @NotNull
    public final MutableLiveData<List<GetNovelCatalogListResp>> getVmCatalogList() {
        return this.vmCatalogList;
    }

    public final void saveLanguageList(@NotNull String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        launch(new C26701(item, null), new C26712(null));
    }
}
