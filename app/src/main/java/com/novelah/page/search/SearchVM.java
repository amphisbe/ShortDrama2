package com.novelah.page.search;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.net.response.TopSearchedNovelsResp;
import com.novelah.page.search.SearchRepository;
import com.novelah.page.search.entity.QueryHistoryResponse;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.novelah.page.search.entity.QuerySearchRequest;
import com.novelah.page.search.entity.QuerySearchResponse;
import com.smartdigimkt.o1.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020,J\u0006\u0010.\u001a\u00020,J\u000e\u0010/\u001a\u00020,2\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020,2\u0006\u00100\u001a\u000201J\u0006\u00103\u001a\u00020,R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR&\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\nR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\nR&\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'¨\u00064"}, d2 = {"Lcom/novelah/page/search/SearchVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "queryNovelTagResponse", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "getQueryNovelTagResponse", "()Landroidx/lifecycle/MutableLiveData;", "setQueryNovelTagResponse", "(Landroidx/lifecycle/MutableLiveData;)V", "queryHistoryResponse", "Lcom/novelah/page/search/entity/QueryHistoryResponse;", "getQueryHistoryResponse", "setQueryHistoryResponse", "querySearchResponse", "Lcom/novelah/page/search/entity/QuerySearchResponse;", "getQuerySearchResponse", "setQuerySearchResponse", "novelList", "", "Lcom/novelah/net/response/ShortVideoPlay;", "getNovelList", "setNovelList", b.z0, "", "getDelete", "setDelete", "vmEmpty", "getVmEmpty", "setVmEmpty", "vmListNovelBean", "getVmListNovelBean", "setVmListNovelBean", "pageIndex", "", "getPageIndex", "()I", "setPageIndex", "(I)V", "pageSize", "getPageSize", "setPageSize", "queryNovelTag", "", "queryHistory", "delHistory", "querySearch", "content", "", "querySearchLoadMore", "topSearchedNovels", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchVM extends BaseRecyclerViewModel {

    @NotNull
    private MutableLiveData<Boolean> delete;
    private int pageIndex;
    private int pageSize;

    @NotNull
    private MutableLiveData<Boolean> vmEmpty;

    @NotNull
    private MutableLiveData<List<ShortVideoPlay>> vmListNovelBean;

    @NotNull
    private MutableLiveData<QueryNovelTagResponse> queryNovelTagResponse = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<QueryHistoryResponse> queryHistoryResponse = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<QuerySearchResponse> querySearchResponse = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<List<ShortVideoPlay>> novelList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$delHistory$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$delHistory$1", f = "SearchVM.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new AnonymousClass1(continuation);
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
                SearchRepository.Companion companion = SearchRepository.INSTANCE;
                this.label = 1;
                if (companion.delHistory(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SearchVM.this.getDelete().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$queryHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$queryHistory$1", f = "SearchVM.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30331 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30331(Continuation<? super C30331> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new C30331(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30331) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SearchRepository.Companion companion = SearchRepository.INSTANCE;
                this.label = 1;
                obj = companion.queryHistory(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SearchVM.this.getQueryHistoryResponse().setValue((QueryHistoryResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$queryNovelTag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$queryNovelTag$1", f = "SearchVM.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30341 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30341(Continuation<? super C30341> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new C30341(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30341) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SearchRepository.Companion companion = SearchRepository.INSTANCE;
                this.label = 1;
                obj = companion.queryNovelTag(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SearchVM.this.getQueryNovelTagResponse().setValue((QueryNovelTagResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$querySearch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$querySearch$1", f = "SearchVM.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30351(String str, Continuation<? super C30351> continuation) {
            super(1, continuation);
            this.$content = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new C30351(this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30351) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            List<ShortVideoPlay> list;
            List<ShortVideoPlay> value;
            List<ShortVideoPlay> value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    mutableLiveData = (MutableLiveData) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SearchVM.this.setPageIndex(1);
                SearchVM.this.setDataState(DataState.Loading);
                QuerySearchRequest querySearchRequest = new QuerySearchRequest(this.$content, SearchVM.this.getPageIndex(), SearchVM.this.getPageSize());
                MutableLiveData<QuerySearchResponse> querySearchResponse = SearchVM.this.getQuerySearchResponse();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                this.L$0 = querySearchResponse;
                this.label = 1;
                obj = apiService.querySearch(querySearchRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = querySearchResponse;
            }
            mutableLiveData.setValue(((BaseResponse) obj).getResponseData());
            MutableLiveData<List<ShortVideoPlay>> novelList = SearchVM.this.getNovelList();
            QuerySearchResponse value3 = SearchVM.this.getQuerySearchResponse().getValue();
            List<ShortVideoPlay> value4 = null;
            if (value3 != null) {
                list = value3.contentList;
            } else {
                list = null;
            }
            novelList.setValue(list);
            if (SearchVM.this.getNovelList() != null && (value2 = SearchVM.this.getNovelList().getValue()) != null && (!value2.isEmpty())) {
                SearchVM.this.setDataState(DataState.ShowContent);
                SearchVM searchVM = SearchVM.this;
                MutableLiveData<List<ShortVideoPlay>> novelList2 = searchVM.getNovelList();
                if (novelList2 != null) {
                    value4 = novelList2.getValue();
                }
                Intrinsics.checkNotNull(value4);
                if (value4.size() < SearchVM.this.getPageSize()) {
                    z = false;
                }
                searchVM.setLoadMoreStatus(z);
                SearchVM.this.getVmEmpty().setValue(Boxing.boxBoolean(false));
            } else if (SearchVM.this.getVmListNovelBean().getValue() != null && ((value = SearchVM.this.getVmListNovelBean().getValue()) == null || !value.isEmpty())) {
                SearchVM.this.setDataState(DataState.ShowContent);
                SearchVM.this.getVmEmpty().setValue(Boxing.boxBoolean(true));
            } else {
                SearchVM.this.setDataState(DataState.Empty);
            }
            SearchVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$querySearchLoadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$querySearchLoadMore$1", f = "SearchVM.kt", i = {0}, l = {82}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSearchVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchVM.kt\ncom/novelah/page/search/SearchVM$querySearchLoadMore$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
    public static final class C30371 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30371(String str, Continuation<? super C30371> continuation) {
            super(1, continuation);
            this.$content = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new C30371(this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30371) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<ShortVideoPlay> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SearchVM.this.setPageIndex(SearchVM.this.getPageIndex() + 1);
                QuerySearchRequest querySearchRequest = new QuerySearchRequest(this.$content, SearchVM.this.getPageIndex(), SearchVM.this.getPageSize());
                objectRef = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                this.L$0 = objectRef;
                this.L$1 = objectRef;
                this.label = 1;
                obj = apiService.querySearch(querySearchRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
            }
            objectRef2.element = ((BaseResponse) obj).getResponseData();
            List<ShortVideoPlay> value = SearchVM.this.getNovelList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (!value.isEmpty()) {
                list = value;
            } else {
                list = null;
            }
            if (list != null) {
                SearchVM searchVM = SearchVM.this;
                List<ShortVideoPlay> contentList = ((QuerySearchResponse) objectRef.element).contentList;
                Intrinsics.checkNotNullExpressionValue(contentList, "contentList");
                value.addAll(contentList);
                searchVM.getNovelList().setValue(value);
                if (list.size() < searchVM.getPageSize()) {
                    z = false;
                }
                searchVM.setLoadMoreStatus(z);
            } else {
                SearchVM.this.setLoadMoreStatus(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$topSearchedNovels$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$topSearchedNovels$1", f = "SearchVM.kt", i = {0}, l = {102}, m = "invokeSuspend", n = {"resp"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSearchVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchVM.kt\ncom/novelah/page/search/SearchVM$topSearchedNovels$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
    public static final class C30391 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C30391(Continuation<? super C30391> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SearchVM.this.new C30391(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30391) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SearchRepository.Companion companion = SearchRepository.INSTANCE;
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object obj2 = companion.topSearchedNovels(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = obj2;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            List<ShortVideoPlay> contentList = ((TopSearchedNovelsResp) objectRef2.element).getContentList();
            if (contentList.isEmpty()) {
                contentList = null;
            }
            if (contentList != null) {
                SearchVM.this.getVmListNovelBean().setValue(((TopSearchedNovelsResp) objectRef2.element).getContentList());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$delHistory$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$delHistory$2", f = "SearchVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchVM.this.new AnonymousClass2(continuation);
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
                SearchVM.this.getDelete().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$querySearch$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$querySearch$2", f = "SearchVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30362 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30362(Continuation<? super C30362> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchVM.this.new C30362(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30362) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SearchVM.this.setRefreshState(false);
                SearchVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$querySearchLoadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$querySearchLoadMore$2", f = "SearchVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30382 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30382(Continuation<? super C30382> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SearchVM.this.new C30382(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30382) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SearchVM.this.setPageIndex(SearchVM.this.getPageIndex() - 1);
                SearchVM.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.search.SearchVM$topSearchedNovels$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.search.SearchVM$topSearchedNovels$2", f = "SearchVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30402 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30402(Continuation<? super C30402> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30402(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30402) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public final void delHistory() {
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<Boolean> getDelete() {
        return this.delete;
    }

    @NotNull
    public final MutableLiveData<List<ShortVideoPlay>> getNovelList() {
        return this.novelList;
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final MutableLiveData<QueryHistoryResponse> getQueryHistoryResponse() {
        return this.queryHistoryResponse;
    }

    @NotNull
    public final MutableLiveData<QueryNovelTagResponse> getQueryNovelTagResponse() {
        return this.queryNovelTagResponse;
    }

    @NotNull
    public final MutableLiveData<QuerySearchResponse> getQuerySearchResponse() {
        return this.querySearchResponse;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmEmpty() {
        return this.vmEmpty;
    }

    @NotNull
    public final MutableLiveData<List<ShortVideoPlay>> getVmListNovelBean() {
        return this.vmListNovelBean;
    }

    public final void queryHistory() {
        BaseViewModel.launch$default(this, new C30331(null), null, 2, null);
    }

    public final void queryNovelTag() {
        BaseViewModel.launch$default(this, new C30341(null), null, 2, null);
    }

    public final void querySearch(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        launch(new C30351(content, null), new C30362(null));
    }

    public final void querySearchLoadMore(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        launch(new C30371(content, null), new C30382(null));
    }

    public final void setDelete(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.delete = mutableLiveData;
    }

    public final void setNovelList(@NotNull MutableLiveData<List<ShortVideoPlay>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.novelList = mutableLiveData;
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void setQueryHistoryResponse(@NotNull MutableLiveData<QueryHistoryResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.queryHistoryResponse = mutableLiveData;
    }

    public final void setQueryNovelTagResponse(@NotNull MutableLiveData<QueryNovelTagResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.queryNovelTagResponse = mutableLiveData;
    }

    public final void setQuerySearchResponse(@NotNull MutableLiveData<QuerySearchResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.querySearchResponse = mutableLiveData;
    }

    public final void setVmEmpty(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmEmpty = mutableLiveData;
    }

    public final void setVmListNovelBean(@NotNull MutableLiveData<List<ShortVideoPlay>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmListNovelBean = mutableLiveData;
    }

    public final void topSearchedNovels() {
        launch(new C30391(null), new C30402(null));
    }

    public SearchVM() {
        Boolean bool = Boolean.FALSE;
        this.delete = new MutableLiveData<>(bool);
        this.vmEmpty = new MutableLiveData<>(bool);
        this.vmListNovelBean = new MutableLiveData<>();
        this.pageIndex = 1;
        this.pageSize = 10;
    }
}
