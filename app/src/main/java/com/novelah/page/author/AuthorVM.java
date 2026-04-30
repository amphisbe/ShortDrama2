package com.novelah.page.author;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.FollowAuthorReq;
import com.novelah.net.request.GetAuthonHomePageInfoReq;
import com.novelah.net.request.GetAuthonNovelListReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.response.Author;
import com.novelah.net.response.AuthorContent;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020 2\u0006\u0010!\u001a\u00020 J\u0016\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001dJ\u000e\u0010%\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001dR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000e¨\u0006&"}, d2 = {"Lcom/novelah/page/author/AuthorVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "authorRepository", "Lcom/novelah/page/author/AuthorRepository;", "getAuthorRepository", "()Lcom/novelah/page/author/AuthorRepository;", "authorRepository$delegate", "Lkotlin/Lazy;", "vmAuthorResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/Author;", "getVmAuthorResp", "()Landroidx/lifecycle/MutableLiveData;", "vmAuthorContentResp", "Lcom/novelah/net/response/AuthorContent;", "getVmAuthorContentResp", "vmChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmChapterBean", "setVmChapterBean", "(Landroidx/lifecycle/MutableLiveData;)V", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "getAuthonHomePageInfo", "", "authonId", "", "getAuthonNovelList", "followAuthor", "", "option", "doReading", "novelId", "novelChapterId", "getNovelDetailInfo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthorVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: authorRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authorRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.author.lI丨lii
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthorVM.authorRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<Author> vmAuthorResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<AuthorContent> vmAuthorContentResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChapterBean> vmChapterBean = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$doReading$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$doReading$1", f = "AuthorVM.kt", i = {1}, l = {64, 67}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelChapterId;
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$novelChapterId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorVM.this.new AnonymousClass1(this.$novelId, this.$novelChapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AuthorVM authorVM;
            List<ChapterBean> chapterList;
            MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp;
            ChapterBean chapterBean;
            GetNovelDetailInfoResp value;
            List<ChapterBean> chapterList2;
            GetNovelDetailInfoResp value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        chapterBean = (ChapterBean) this.L$1;
                        authorVM = (AuthorVM) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        authorVM.getVmChapterBean().setValue(chapterBean);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                AuthorRepository authorRepository = AuthorVM.this.getAuthorRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, this.$novelChapterId);
                this.label = 1;
                obj = authorRepository.doReading(doReadingReq, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            ChapterBean chapterBean2 = (ChapterBean) obj;
            if (chapterBean2 != null) {
                authorVM = AuthorVM.this;
                MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp2 = authorVM.getVmNovelDetailInfoResp();
                if (vmNovelDetailInfoResp2 != null && (value2 = vmNovelDetailInfoResp2.getValue()) != null) {
                    chapterList = value2.getChapterList();
                } else {
                    chapterList = null;
                }
                if (chapterList != null && ((vmNovelDetailInfoResp = authorVM.getVmNovelDetailInfoResp()) == null || (value = vmNovelDetailInfoResp.getValue()) == null || (chapterList2 = value.getChapterList()) == null || !chapterList2.isEmpty())) {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AuthorVM$doReading$1$1$1 authorVM$doReading$1$1$1 = new AuthorVM$doReading$1$1$1(authorVM, chapterBean2, null);
                    this.L$0 = authorVM;
                    this.L$1 = chapterBean2;
                    this.label = 2;
                    if (BuildersKt.withContext(io2, authorVM$doReading$1$1$1, this) != coroutine_suspended) {
                        chapterBean = chapterBean2;
                        authorVM.getVmChapterBean().setValue(chapterBean);
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$followAuthor$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$followAuthor$1", f = "AuthorVM.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26361 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $authonId;
        final /* synthetic */ int $option;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26361(int i, int i2, Continuation<? super C26361> continuation) {
            super(1, continuation);
            this.$authonId = i;
            this.$option = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorVM.this.new C26361(this.$authonId, this.$option, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26361) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorRepository authorRepository = AuthorVM.this.getAuthorRepository();
                FollowAuthorReq followAuthorReq = new FollowAuthorReq(this.$authonId, this.$option);
                this.label = 1;
                if (authorRepository.followAuthor(followAuthorReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$getAuthonHomePageInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$getAuthonHomePageInfo$1", f = "AuthorVM.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26371 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $authonId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26371(String str, Continuation<? super C26371> continuation) {
            super(1, continuation);
            this.$authonId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorVM.this.new C26371(this.$authonId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26371) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorRepository authorRepository = AuthorVM.this.getAuthorRepository();
                GetAuthonHomePageInfoReq getAuthonHomePageInfoReq = new GetAuthonHomePageInfoReq(this.$authonId);
                this.label = 1;
                obj = authorRepository.getAuthonHomePageInfo(getAuthonHomePageInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AuthorVM.this.getVmAuthorResp().setValue((Author) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$getAuthonNovelList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$getAuthonNovelList$1", f = "AuthorVM.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26381 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $authonId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26381(String str, Continuation<? super C26381> continuation) {
            super(1, continuation);
            this.$authonId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorVM.this.new C26381(this.$authonId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26381) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorRepository authorRepository = AuthorVM.this.getAuthorRepository();
                GetAuthonNovelListReq getAuthonNovelListReq = new GetAuthonNovelListReq(this.$authonId);
                this.label = 1;
                obj = authorRepository.getAuthonNovelList(getAuthonNovelListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AuthorVM.this.getVmAuthorContentResp().setValue((AuthorContent) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$getNovelDetailInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$getNovelDetailInfo$1", f = "AuthorVM.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26391 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26391(String str, Continuation<? super C26391> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AuthorVM.this.new C26391(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26391) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                AuthorRepository authorRepository = AuthorVM.this.getAuthorRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.label = 1;
                obj = authorRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AuthorVM.this.getVmNovelDetailInfoResp().setValue((GetNovelDetailInfoResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.author.AuthorVM$getNovelDetailInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.author.AuthorVM$getNovelDetailInfo$2", f = "AuthorVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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

    public final void doReading(@NotNull String novelId, @NotNull String novelChapterId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(novelChapterId, "novelChapterId");
        BaseViewModel.launchWithLoading$default(this, new AnonymousClass1(novelId, novelChapterId, null), null, 2, null);
    }

    public final void followAuthor(int authonId, int option) {
        BaseViewModel.launch$default(this, new C26361(authonId, option, null), null, 2, null);
    }

    public final void getAuthonHomePageInfo(@NotNull String authonId) {
        Intrinsics.checkNotNullParameter(authonId, "authonId");
        BaseViewModel.launch$default(this, new C26371(authonId, null), null, 2, null);
    }

    public final void getAuthonNovelList(@NotNull String authonId) {
        Intrinsics.checkNotNullParameter(authonId, "authonId");
        BaseViewModel.launch$default(this, new C26381(authonId, null), null, 2, null);
    }

    public final void getNovelDetailInfo(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new C26391(novelId, null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<AuthorContent> getVmAuthorContentResp() {
        return this.vmAuthorContentResp;
    }

    @NotNull
    public final MutableLiveData<Author> getVmAuthorResp() {
        return this.vmAuthorResp;
    }

    @NotNull
    public final MutableLiveData<ChapterBean> getVmChapterBean() {
        return this.vmChapterBean;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    public final void setVmChapterBean(@NotNull MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmChapterBean = mutableLiveData;
    }
}
