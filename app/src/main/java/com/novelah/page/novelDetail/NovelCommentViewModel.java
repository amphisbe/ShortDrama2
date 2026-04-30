package com.novelah.page.novelDetail;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.FollowAuthorReq;
import com.novelah.net.request.getNovelCommendListWithMeReq;
import com.novelah.net.response.ArticleCommentResponse;
import com.novelah.net.response.NovelCommentListWithMeResp;
import com.novelah.page.author.AuthorRepository;
import com.novelah.page.myComment.entity.UpdateCommendZanRequest;
import com.novelah.page.myComment.fragment.book.MyBookCommentRepository;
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
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J4\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0016\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018J\u0016\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006$"}, d2 = {"Lcom/novelah/page/novelDetail/NovelCommentViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "authorRepository", "Lcom/novelah/page/author/AuthorRepository;", "getAuthorRepository", "()Lcom/novelah/page/author/AuthorRepository;", "authorRepository$delegate", "Lkotlin/Lazy;", "vmNovelCommentsWithMe", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/NovelCommentListWithMeResp;", "getVmNovelCommentsWithMe", "()Landroidx/lifecycle/MutableLiveData;", "setVmNovelCommentsWithMe", "(Landroidx/lifecycle/MutableLiveData;)V", "vmLoadMoreNovelCommentsList", "", "Lcom/novelah/net/response/ArticleCommentResponse;", "getVmLoadMoreNovelCommentsList", "initData", "", "novelId", "", "lastCommendTime", "pageSize", "", "pageIndex", "hotCommentId", "getCommentData", "zan", "commentId", "option", "followAuthor", "authonId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NovelCommentViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: authorRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authorRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.novelDetail.丨丨丨1丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NovelCommentViewModel.authorRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private MutableLiveData<NovelCommentListWithMeResp> vmNovelCommentsWithMe = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<ArticleCommentResponse>> vmLoadMoreNovelCommentsList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelCommentViewModel$followAuthor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelCommentViewModel$followAuthor$1", f = "NovelCommentViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $authonId;
        final /* synthetic */ int $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$authonId = i;
            this.$option = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelCommentViewModel.this.new AnonymousClass1(this.$authonId, this.$option, continuation);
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
                AuthorRepository authorRepository = NovelCommentViewModel.this.getAuthorRepository();
                FollowAuthorReq followAuthorReq = new FollowAuthorReq(this.$authonId, this.$option);
                this.label = 1;
                if (authorRepository.followAuthor(followAuthorReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelCommentViewModel$getCommentData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelCommentViewModel$getCommentData$1", f = "NovelCommentViewModel.kt", i = {0}, l = {68}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C28851 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hotCommentId;
        final /* synthetic */ String $lastCommendTime;
        final /* synthetic */ String $novelId;
        final /* synthetic */ int $pageIndex;
        final /* synthetic */ int $pageSize;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ NovelCommentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28851(String str, String str2, int i, int i2, String str3, NovelCommentViewModel novelCommentViewModel, Continuation<? super C28851> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$lastCommendTime = str2;
            this.$pageSize = i;
            this.$pageIndex = i2;
            this.$hotCommentId = str3;
            this.this$0 = novelCommentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28851(this.$novelId, this.$lastCommendTime, this.$pageSize, this.$pageIndex, this.$hotCommentId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v5, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            int size;
            List<ArticleCommentResponse> commendList;
            List<ArticleCommentResponse> commendList2;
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
                getNovelCommendListWithMeReq getnovelcommendlistwithmereq = new getNovelCommendListWithMeReq(this.$novelId, this.$lastCommendTime, this.$pageSize, this.$pageIndex, this.$hotCommentId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelCommentsWithMe = apiService.getNovelCommentsWithMe(getnovelcommendlistwithmereq, this);
                if (novelCommentsWithMe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = novelCommentsWithMe;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            if (((NovelCommentListWithMeResp) objectRef2.element) != null) {
                MutableLiveData<List<ArticleCommentResponse>> vmLoadMoreNovelCommentsList = this.this$0.getVmLoadMoreNovelCommentsList();
                NovelCommentListWithMeResp novelCommentListWithMeResp = (NovelCommentListWithMeResp) objectRef2.element;
                if (novelCommentListWithMeResp != null) {
                    commendList2 = novelCommentListWithMeResp.getCommendList();
                } else {
                    commendList2 = null;
                }
                vmLoadMoreNovelCommentsList.setValue(commendList2);
            }
            NovelCommentViewModel novelCommentViewModel = this.this$0;
            NovelCommentListWithMeResp novelCommentListWithMeResp2 = (NovelCommentListWithMeResp) objectRef2.element;
            if (novelCommentListWithMeResp2 != null && (commendList = novelCommentListWithMeResp2.getCommendList()) != null) {
                size = commendList.size();
            } else {
                size = 0;
            }
            if (size < this.$pageSize) {
                z = false;
            }
            novelCommentViewModel.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelCommentViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelCommentViewModel$initData$1", f = "NovelCommentViewModel.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C28861 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hotCommentId;
        final /* synthetic */ String $lastCommendTime;
        final /* synthetic */ String $novelId;
        final /* synthetic */ int $pageIndex;
        final /* synthetic */ int $pageSize;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28861(String str, String str2, int i, int i2, String str3, Continuation<? super C28861> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$lastCommendTime = str2;
            this.$pageSize = i;
            this.$pageIndex = i2;
            this.$hotCommentId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NovelCommentViewModel.this.new C28861(this.$novelId, this.$lastCommendTime, this.$pageSize, this.$pageIndex, this.$hotCommentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28861) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            int size;
            List<ArticleCommentResponse> commendList;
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
                NovelCommentViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                getNovelCommendListWithMeReq getnovelcommendlistwithmereq = new getNovelCommendListWithMeReq(this.$novelId, this.$lastCommendTime, this.$pageSize, this.$pageIndex, this.$hotCommentId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelCommentsWithMe = apiService.getNovelCommentsWithMe(getnovelcommendlistwithmereq, this);
                if (novelCommentsWithMe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = novelCommentsWithMe;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            T t = objectRef2.element;
            if (((NovelCommentListWithMeResp) t) != null) {
                NovelCommentViewModel novelCommentViewModel = NovelCommentViewModel.this;
                int i2 = this.$pageSize;
                List<ArticleCommentResponse> commendList2 = ((NovelCommentListWithMeResp) t).getCommendList();
                if (commendList2 != null && commendList2.isEmpty()) {
                    novelCommentViewModel.setDataState(DataState.Empty);
                } else {
                    novelCommentViewModel.setDataState(DataState.ShowContent);
                    NovelCommentListWithMeResp novelCommentListWithMeResp = (NovelCommentListWithMeResp) objectRef2.element;
                    if (novelCommentListWithMeResp != null && (commendList = novelCommentListWithMeResp.getCommendList()) != null) {
                        size = commendList.size();
                    } else {
                        size = 0;
                    }
                    if (size < i2) {
                        z = false;
                    }
                    novelCommentViewModel.setLoadMoreStatus(z);
                }
                novelCommentViewModel.getVmNovelCommentsWithMe().setValue(objectRef2.element);
            }
            NovelCommentViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelCommentViewModel$zan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelCommentViewModel$zan$1", f = "NovelCommentViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28871 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $commentId;
        final /* synthetic */ String $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28871(String str, String str2, Continuation<? super C28871> continuation) {
            super(1, continuation);
            this.$commentId = str;
            this.$option = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28871(this.$commentId, this.$option, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28871) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MyBookCommentRepository.Companion companion = MyBookCommentRepository.INSTANCE;
                UpdateCommendZanRequest updateCommendZanRequest = new UpdateCommendZanRequest(this.$commentId, this.$option);
                this.label = 1;
                if (companion.updateCommendZan(updateCommendZanRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.novelDetail.NovelCommentViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.novelDetail.NovelCommentViewModel$initData$2", f = "NovelCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NovelCommentViewModel.this.new AnonymousClass2(continuation);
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
                NovelCommentViewModel.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthorRepository authorRepository_delegate$lambda$0() {
        return new AuthorRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthorRepository getAuthorRepository() {
        return (AuthorRepository) this.authorRepository.getValue();
    }

    public static /* synthetic */ void getCommentData$default(NovelCommentViewModel novelCommentViewModel, String str, String str2, int i, int i2, String str3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 10;
        }
        novelCommentViewModel.getCommentData(str, str2, i, i2, str3);
    }

    public static /* synthetic */ void initData$default(NovelCommentViewModel novelCommentViewModel, String str, String str2, int i, int i2, String str3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 10;
        }
        novelCommentViewModel.initData(str, str2, i, i2, str3);
    }

    public final void followAuthor(int authonId, int option) {
        BaseViewModel.launch$default(this, new AnonymousClass1(authonId, option, null), null, 2, null);
    }

    public final void getCommentData(@NotNull String novelId, @Nullable String lastCommendTime, int pageSize, int pageIndex, @Nullable String hotCommentId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launch$default(this, new C28851(novelId, lastCommendTime, pageSize, pageIndex, hotCommentId, this, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<List<ArticleCommentResponse>> getVmLoadMoreNovelCommentsList() {
        return this.vmLoadMoreNovelCommentsList;
    }

    @NotNull
    public final MutableLiveData<NovelCommentListWithMeResp> getVmNovelCommentsWithMe() {
        return this.vmNovelCommentsWithMe;
    }

    public final void initData(@NotNull String novelId, @Nullable String lastCommendTime, int pageSize, int pageIndex, @Nullable String hotCommentId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launch(new C28861(novelId, lastCommendTime, pageSize, pageIndex, hotCommentId, null), new AnonymousClass2(null));
    }

    public final void setVmNovelCommentsWithMe(@NotNull MutableLiveData<NovelCommentListWithMeResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmNovelCommentsWithMe = mutableLiveData;
    }

    public final void zan(@NotNull String commentId, @NotNull String option) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(option, "option");
        BaseViewModel.launch$default(this, new C28871(commentId, option, null), null, 2, null);
    }
}
