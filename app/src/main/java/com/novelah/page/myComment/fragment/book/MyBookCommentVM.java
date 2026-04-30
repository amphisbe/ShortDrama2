package com.novelah.page.myComment.fragment.book;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.page.myComment.entity.DeleteBookCommentRequest;
import com.novelah.page.myComment.entity.GetMyNovelCommendListReq;
import com.novelah.page.myComment.entity.MyNovelComment;
import com.novelah.page.myComment.entity.UpdateCommendZanRequest;
import com.novelah.page.myComment.fragment.book.MyBookCommentRepository;
import java.util.ArrayList;
import java.util.Collection;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bJ\u0016\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\b\u0010\u001d\u001a\u00020\u0014H\u0014R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/novelah/page/myComment/fragment/book/MyBookCommentVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "myNovelCommentList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/page/myComment/entity/MyNovelComment;", "getMyNovelCommentList", "()Landroidx/lifecycle/MutableLiveData;", "page", "", "getPage", "()I", "setPage", "(I)V", "pageSize", "getPageSize", "setPageSize", "loadData", "", "loadMore", "updateCommendZan", "commentId", "isPick", "deleteBookComment", "messageId", "", "articleId", "onError", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyBookCommentVM extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<List<MyNovelComment>> myNovelCommentList = new MutableLiveData<>(new ArrayList());
    private int page = 1;
    private int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.book.MyBookCommentVM$deleteBookComment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentVM$deleteBookComment$1", f = "MyBookCommentVM.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $articleId;
        final /* synthetic */ String $messageId;
        int label;
        final /* synthetic */ MyBookCommentVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, MyBookCommentVM myBookCommentVM, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$messageId = str;
            this.$articleId = str2;
            this.this$0 = myBookCommentVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$messageId, this.$articleId, this.this$0, continuation);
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
                DeleteBookCommentRequest deleteBookCommentRequest = new DeleteBookCommentRequest(this.$messageId, this.$articleId);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                this.label = 1;
                obj = apiService.deleteBookComment(deleteBookCommentRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.loadData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadData$1", f = "MyBookCommentVM.kt", i = {0}, l = {27}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    public static final class C28751 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28751(Continuation<? super C28751> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MyBookCommentVM.this.new C28751(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28751) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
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
                MyBookCommentVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyNovelCommendListReq getMyNovelCommendListReq = new GetMyNovelCommendListReq(MyBookCommentVM.this.getPage(), MyBookCommentVM.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object myCommentList = apiService.getMyCommentList(getMyNovelCommendListReq, this);
                if (myCommentList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = myCommentList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            T t = objectRef2.element;
            if (((List) t) != null) {
                MyBookCommentVM myBookCommentVM = MyBookCommentVM.this;
                if (((List) t).isEmpty()) {
                    myBookCommentVM.setDataState(DataState.Empty);
                } else {
                    myBookCommentVM.setDataState(DataState.ShowContent);
                    myBookCommentVM.getMyNovelCommentList().setValue(objectRef2.element);
                    if (((List) objectRef2.element).size() < myBookCommentVM.getPageSize()) {
                        z = false;
                    }
                    myBookCommentVM.setLoadMoreStatus(z);
                }
            }
            MyBookCommentVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadMore$1", f = "MyBookCommentVM.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    public static final class C28761 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28761(Continuation<? super C28761> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MyBookCommentVM.this.new C28761(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<MyNovelComment> value;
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
                MyBookCommentVM myBookCommentVM = MyBookCommentVM.this;
                myBookCommentVM.setPage(myBookCommentVM.getPage() + 1);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyNovelCommendListReq getMyNovelCommendListReq = new GetMyNovelCommendListReq(MyBookCommentVM.this.getPage(), MyBookCommentVM.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object myCommentList = apiService.getMyCommentList(getMyNovelCommendListReq, this);
                if (myCommentList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = myCommentList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            if (((List) objectRef2.element) != null && (value = MyBookCommentVM.this.getMyNovelCommentList().getValue()) != null) {
                Boxing.boxBoolean(value.addAll((Collection) objectRef2.element));
            }
            MyBookCommentVM.this.getMyNovelCommentList().setValue(MyBookCommentVM.this.getMyNovelCommentList().getValue());
            MyBookCommentVM myBookCommentVM2 = MyBookCommentVM.this;
            if (((List) objectRef2.element).size() < MyBookCommentVM.this.getPageSize()) {
                z = false;
            }
            myBookCommentVM2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.book.MyBookCommentVM$updateCommendZan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentVM$updateCommendZan$1", f = "MyBookCommentVM.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28771 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $commentId;
        final /* synthetic */ int $isPick;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28771(int i, int i2, Continuation<? super C28771> continuation) {
            super(1, continuation);
            this.$commentId = i;
            this.$isPick = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28771(this.$commentId, this.$isPick, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28771) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UpdateCommendZanRequest updateCommendZanRequest = new UpdateCommendZanRequest(String.valueOf(this.$commentId), String.valueOf(this.$isPick));
                MyBookCommentRepository.Companion companion = MyBookCommentRepository.INSTANCE;
                this.label = 1;
                if (companion.updateCommendZan(updateCommendZanRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.book.MyBookCommentVM$loadData$2", f = "MyBookCommentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyBookCommentVM.this.new AnonymousClass2(continuation);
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
                MyBookCommentVM.this.setDataState(DataState.Error);
                MyBookCommentVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void deleteBookComment(@NotNull String messageId, @NotNull String articleId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        BaseViewModel.launch$default(this, new AnonymousClass1(messageId, articleId, this, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<List<MyNovelComment>> getMyNovelCommentList() {
        return this.myNovelCommentList;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final void loadData() {
        launch(new C28751(null), new AnonymousClass2(null));
    }

    public final void loadMore() {
        BaseViewModel.launch$default(this, new C28761(null), null, 2, null);
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void updateCommendZan(int commentId, int isPick) {
        BaseViewModel.launch$default(this, new C28771(commentId, isPick, null), null, 2, null);
    }

    @Override // com.example.mvvm.base.BaseRecyclerViewModel, com.example.mvvm.base.BaseViewModel
    public void onError() {
        super.onError();
    }
}
