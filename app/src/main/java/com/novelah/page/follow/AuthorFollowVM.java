package com.novelah.page.follow;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.FollowAuthorReq;
import com.novelah.net.request.GetUserFavoriteAuthorsReq;
import com.novelah.net.request.RemoveMyFollowAuthorReq;
import com.novelah.net.response.AuthorFollow;
import com.novelah.net.response.GetUserFavoriteAuthorsResp;
import com.novelah.page.author.AuthorRepository;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016J\u0014\u0010!\u001a\u00020\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006#"}, d2 = {"Lcom/novelah/page/follow/AuthorFollowVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "authenticatorResponse", "Lcom/novelah/page/follow/AuthorFollowRepository;", "getAuthenticatorResponse", "()Lcom/novelah/page/follow/AuthorFollowRepository;", "authenticatorResponse$delegate", "Lkotlin/Lazy;", "authorRepository", "Lcom/novelah/page/author/AuthorRepository;", "getAuthorRepository", "()Lcom/novelah/page/author/AuthorRepository;", "authorRepository$delegate", "vmFollows", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/AuthorFollow;", "getVmFollows", "()Landroidx/lifecycle/MutableLiveData;", "vmTotalCount", "", "getVmTotalCount", "vmShowSelectState", "", "getVmShowSelectState", "initData", "", "getFollowList", "followAuthor", "authorId", "option", "delAuthor", "authorIdList", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthorFollowVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: authenticatorResponse$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authenticatorResponse = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.L丨lLLL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthorFollowVM.authenticatorResponse_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: authorRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authorRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.follow.lI丨II
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthorFollowVM.authorRepository_delegate$lambda$1();
        }
    });

    @NotNull
    private final MutableLiveData<List<AuthorFollow>> vmFollows = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Integer> vmTotalCount = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmShowSelectState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.follow.AuthorFollowVM$delAuthor$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AuthorFollowVM$delAuthor$1", f = "AuthorFollowVM.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Integer> $authorIdList;
        int label;
        final /* synthetic */ AuthorFollowVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Integer> list, AuthorFollowVM authorFollowVM, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$authorIdList = list;
            this.this$0 = authorFollowVM;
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
                RemoveMyFollowAuthorReq removeMyFollowAuthorReq = new RemoveMyFollowAuthorReq(this.$authorIdList);
                this.label = 1;
                obj = apiService.removeMyFollowAuthor(removeMyFollowAuthorReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmShowSelectState().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AuthorFollowVM$followAuthor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AuthorFollowVM$followAuthor$1", f = "AuthorFollowVM.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27061 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $authorId;
        final /* synthetic */ int $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27061(int i, int i2, Continuation<? super C27061> continuation) {
            super(1, continuation);
            this.$authorId = i;
            this.$option = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorFollowVM.this.new C27061(this.$authorId, this.$option, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27061) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorRepository authorRepository = AuthorFollowVM.this.getAuthorRepository();
                FollowAuthorReq followAuthorReq = new FollowAuthorReq(this.$authorId, this.$option);
                this.label = 1;
                if (authorRepository.followAuthor(followAuthorReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AuthorFollowVM$getFollowList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AuthorFollowVM$getFollowList$1", f = "AuthorFollowVM.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAuthorFollowVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthorFollowVM.kt\ncom/novelah/page/follow/AuthorFollowVM$getFollowList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
    public static final class C27071 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27071(Continuation<? super C27071> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorFollowVM.this.new C27071(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27071) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorFollowVM.this.setDataState(DataState.Loading);
                AuthorFollowRepository authenticatorResponse = AuthorFollowVM.this.getAuthenticatorResponse();
                GetUserFavoriteAuthorsReq getUserFavoriteAuthorsReq = new GetUserFavoriteAuthorsReq();
                this.label = 1;
                obj = authenticatorResponse.getAuthorFollow(getUserFavoriteAuthorsReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetUserFavoriteAuthorsResp getUserFavoriteAuthorsResp = (GetUserFavoriteAuthorsResp) obj;
            AuthorFollowVM authorFollowVM = AuthorFollowVM.this;
            if (getUserFavoriteAuthorsResp.getAuthorInfoVOList().isEmpty()) {
                authorFollowVM.setDataState(DataState.Empty);
            } else {
                authorFollowVM.setDataState(DataState.ShowContent);
                MutableLiveData<List<AuthorFollow>> vmFollows = authorFollowVM.getVmFollows();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(getUserFavoriteAuthorsResp.getAuthorInfoVOList());
                vmFollows.setValue(arrayList);
            }
            authorFollowVM.getVmTotalCount().setValue(Boxing.boxInt(getUserFavoriteAuthorsResp.getTotalCount()));
            AuthorFollowVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AuthorFollowVM$delAuthor$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AuthorFollowVM$delAuthor$2", f = "AuthorFollowVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthorFollowVM.this.new AnonymousClass2(continuation);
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
                AuthorFollowVM.this.getVmShowSelectState().setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.follow.AuthorFollowVM$getFollowList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.follow.AuthorFollowVM$getFollowList$2", f = "AuthorFollowVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27082 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27082(Continuation<? super C27082> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AuthorFollowVM.this.new C27082(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27082) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AuthorFollowVM.this.setDataState(DataState.Error);
                AuthorFollowVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthorFollowRepository authenticatorResponse_delegate$lambda$0() {
        return new AuthorFollowRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthorRepository authorRepository_delegate$lambda$1() {
        return new AuthorRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthorFollowRepository getAuthenticatorResponse() {
        return (AuthorFollowRepository) this.authenticatorResponse.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthorRepository getAuthorRepository() {
        return (AuthorRepository) this.authorRepository.getValue();
    }

    private final void getFollowList() {
        launch(new C27071(null), new C27082(null));
    }

    public final void delAuthor(@NotNull List<Integer> authorIdList) {
        Intrinsics.checkNotNullParameter(authorIdList, "authorIdList");
        launch(new AnonymousClass1(authorIdList, this, null), new AnonymousClass2(null));
    }

    public final void followAuthor(int authorId, int option) {
        BaseViewModel.launch$default(this, new C27061(authorId, option, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<List<AuthorFollow>> getVmFollows() {
        return this.vmFollows;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmShowSelectState() {
        return this.vmShowSelectState;
    }

    @NotNull
    public final MutableLiveData<Integer> getVmTotalCount() {
        return this.vmTotalCount;
    }

    public final void initData() {
        getFollowList();
    }
}
