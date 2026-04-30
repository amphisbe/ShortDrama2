package com.novelah.page.history.author;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.BatchDeleteAuthorReadRecordReq;
import com.novelah.net.request.CollectionMediaHistoryListReq;
import com.novelah.net.request.FollowAuthorReq;
import com.novelah.net.response.AuthorFollow;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0006\u0010\u001f\u001a\u00020\u001dJ\u0016\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014J\u0014\u0010#\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006%"}, d2 = {"Lcom/novelah/page/history/author/ViewAuthorHistoryVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "viewAuthorHistoryVM", "Lcom/novelah/page/history/author/ViewAuthorHistoryRepository;", "getViewAuthorHistoryVM", "()Lcom/novelah/page/history/author/ViewAuthorHistoryRepository;", "viewAuthorHistoryVM$delegate", "Lkotlin/Lazy;", "followList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/AuthorFollow;", "getFollowList", "()Landroidx/lifecycle/MutableLiveData;", "vmShowSelectState", "", "getVmShowSelectState", "page", "", "getPage", "()I", "setPage", "(I)V", "pageSize", "getPageSize", "setPageSize", "initData", "", "getAuthorList", "loadMore", "followAuthor", "authorId", "option", "batchDeleteAuthorReadRecord", "authorIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewAuthorHistoryVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: viewAuthorHistoryVM$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewAuthorHistoryVM = LazyKt.lazy(new Function0() { // from class: com.novelah.page.history.author.lIi丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ViewAuthorHistoryVM.viewAuthorHistoryVM_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<AuthorFollow>> followList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();
    private int page = 1;
    private int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$batchDeleteAuthorReadRecord$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$batchDeleteAuthorReadRecord$1", f = "ViewAuthorHistoryVM.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Integer> $authorIdList;
        int label;
        final /* synthetic */ ViewAuthorHistoryVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Integer> list, ViewAuthorHistoryVM viewAuthorHistoryVM, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$authorIdList = list;
            this.this$0 = viewAuthorHistoryVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$authorIdList, this.this$0, continuation);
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
                BatchDeleteAuthorReadRecordReq batchDeleteAuthorReadRecordReq = new BatchDeleteAuthorReadRecordReq(this.$authorIdList);
                this.label = 1;
                obj = apiService.batchDeleteAuthorReadRecord(batchDeleteAuthorReadRecordReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmShowSelectState().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$followAuthor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$followAuthor$1", f = "ViewAuthorHistoryVM.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27561 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $authorId;
        final /* synthetic */ int $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27561(int i, int i2, Continuation<? super C27561> continuation) {
            super(1, continuation);
            this.$authorId = i;
            this.$option = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new C27561(this.$authorId, this.$option, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27561) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ViewAuthorHistoryRepository viewAuthorHistoryVM = ViewAuthorHistoryVM.this.getViewAuthorHistoryVM();
                FollowAuthorReq followAuthorReq = new FollowAuthorReq(this.$authorId, this.$option);
                this.label = 1;
                if (viewAuthorHistoryVM.followAuthor(followAuthorReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$getAuthorList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$getAuthorList$1", f = "ViewAuthorHistoryVM.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nViewAuthorHistoryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAuthorHistoryVM.kt\ncom/novelah/page/history/author/ViewAuthorHistoryVM$getAuthorList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class C27581 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27581(Continuation<? super C27581> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new C27581(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27581) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                ViewAuthorHistoryVM.this.setPage(1);
                ViewAuthorHistoryVM.this.setDataState(DataState.Loading);
                ViewAuthorHistoryRepository viewAuthorHistoryVM = ViewAuthorHistoryVM.this.getViewAuthorHistoryVM();
                CollectionMediaHistoryListReq collectionMediaHistoryListReq = new CollectionMediaHistoryListReq();
                this.label = 1;
                obj = viewAuthorHistoryVM.getViewAuthorHistory(collectionMediaHistoryListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            if (list != null) {
                ViewAuthorHistoryVM viewAuthorHistoryVM2 = ViewAuthorHistoryVM.this;
                List list2 = list;
                if (!list2.isEmpty()) {
                    MutableLiveData<List<AuthorFollow>> followList = viewAuthorHistoryVM2.getFollowList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list2);
                    followList.setValue(arrayList);
                    viewAuthorHistoryVM2.setDataState(DataState.ShowContent);
                } else {
                    viewAuthorHistoryVM2.setDataState(DataState.Empty);
                }
            }
            ViewAuthorHistoryVM viewAuthorHistoryVM3 = ViewAuthorHistoryVM.this;
            if (list.size() < ViewAuthorHistoryVM.this.getPageSize()) {
                z = false;
            }
            viewAuthorHistoryVM3.setLoadMoreStatus(z);
            ViewAuthorHistoryVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$loadMore$1", f = "ViewAuthorHistoryVM.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nViewAuthorHistoryVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAuthorHistoryVM.kt\ncom/novelah/page/history/author/ViewAuthorHistoryVM$loadMore$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
    public static final class C27601 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27601(Continuation<? super C27601> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new C27601(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27601) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            List<AuthorFollow> list;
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
                ViewAuthorHistoryVM viewAuthorHistoryVM = ViewAuthorHistoryVM.this;
                viewAuthorHistoryVM.setPage(viewAuthorHistoryVM.getPage() + 1);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ViewAuthorHistoryRepository viewAuthorHistoryVM2 = ViewAuthorHistoryVM.this.getViewAuthorHistoryVM();
                CollectionMediaHistoryListReq collectionMediaHistoryListReq = new CollectionMediaHistoryListReq(ViewAuthorHistoryVM.this.getPage(), ViewAuthorHistoryVM.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object viewAuthorHistory = viewAuthorHistoryVM2.getViewAuthorHistory(collectionMediaHistoryListReq, this);
                if (viewAuthorHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = viewAuthorHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            List<AuthorFollow> value = ViewAuthorHistoryVM.this.getFollowList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (!value.isEmpty()) {
                list = value;
            } else {
                list = null;
            }
            if (list != null) {
                ViewAuthorHistoryVM viewAuthorHistoryVM3 = ViewAuthorHistoryVM.this;
                value.addAll((Collection) objectRef2.element);
                viewAuthorHistoryVM3.getFollowList().setValue(value);
                if (((List) objectRef2.element).size() < viewAuthorHistoryVM3.getPageSize()) {
                    z = false;
                }
                viewAuthorHistoryVM3.setLoadMoreStatus(z);
            } else {
                ViewAuthorHistoryVM.this.setLoadMoreStatus(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$batchDeleteAuthorReadRecord$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$batchDeleteAuthorReadRecord$2", f = "ViewAuthorHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new AnonymousClass2(continuation);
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
                ViewAuthorHistoryVM.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$followAuthor$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$followAuthor$2", f = "ViewAuthorHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27572 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27572(Continuation<? super C27572> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27572(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27572) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$getAuthorList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$getAuthorList$2", f = "ViewAuthorHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27592 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27592(Continuation<? super C27592> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new C27592(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27592) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewAuthorHistoryVM.this.setRefreshState(false);
                ViewAuthorHistoryVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.history.author.ViewAuthorHistoryVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.history.author.ViewAuthorHistoryVM$loadMore$2", f = "ViewAuthorHistoryVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27612 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27612(Continuation<? super C27612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ViewAuthorHistoryVM.this.new C27612(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27612) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ViewAuthorHistoryVM viewAuthorHistoryVM = ViewAuthorHistoryVM.this;
                viewAuthorHistoryVM.setPage(viewAuthorHistoryVM.getPage() - 1);
                ViewAuthorHistoryVM.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void getAuthorList() {
        launch(new C27581(null), new C27592(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewAuthorHistoryRepository getViewAuthorHistoryVM() {
        return (ViewAuthorHistoryRepository) this.viewAuthorHistoryVM.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewAuthorHistoryRepository viewAuthorHistoryVM_delegate$lambda$0() {
        return new ViewAuthorHistoryRepository();
    }

    public final void batchDeleteAuthorReadRecord(@NotNull List<Integer> authorIdList) {
        Intrinsics.checkNotNullParameter(authorIdList, "authorIdList");
        launch(new AnonymousClass1(authorIdList, this, null), new AnonymousClass2(null));
    }

    public final void followAuthor(int authorId, int option) {
        launch(new C27561(authorId, option, null), new C27572(null));
    }

    @NotNull
    public final MutableLiveData<List<AuthorFollow>> getFollowList() {
        return this.followList;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    public final void loadMore() {
        launch(new C27601(null), new C27612(null));
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void initData() {
        getAuthorList();
    }
}
