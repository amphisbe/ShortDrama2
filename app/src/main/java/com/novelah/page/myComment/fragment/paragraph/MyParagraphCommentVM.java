package com.novelah.page.myComment.fragment.paragraph;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.page.myComment.entity.GetMyChapterCommendsReq;
import com.novelah.page.myComment.entity.MyChapterComment;
import com.novelah.page.myComment.entity.UpdateNovelParagraphCommentZanStateRequest;
import com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentRepository;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014¨\u0006!"}, d2 = {"Lcom/novelah/page/myComment/fragment/paragraph/MyParagraphCommentVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "chapterCommentList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/page/myComment/entity/MyChapterComment;", "getChapterCommentList", "()Landroidx/lifecycle/MutableLiveData;", "vmNovelInfo", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelInfo", "setVmNovelInfo", "(Landroidx/lifecycle/MutableLiveData;)V", "page", "", "getPage", "()I", "setPage", "(I)V", "pageSize", "getPageSize", "setPageSize", "loadData", "", "loadMore", "updateNovelParagraphCommentZanState", "req", "Lcom/novelah/page/myComment/entity/UpdateNovelParagraphCommentZanStateRequest;", "getNovelDetailInfo", "novelId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyParagraphCommentVM extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<List<MyChapterComment>> chapterCommentList = new MutableLiveData<>(new ArrayList());

    @NotNull
    private MutableLiveData<GetNovelDetailInfoResp> vmNovelInfo = new MutableLiveData<>();
    private int page = 1;
    private int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$getNovelDetailInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$getNovelDetailInfo$1", f = "MyParagraphCommentVM.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;
        final /* synthetic */ MyParagraphCommentVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, MyParagraphCommentVM myParagraphCommentVM, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.this$0 = myParagraphCommentVM;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$novelId, this.this$0, continuation);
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
                MyParagraphCommentRepository.Companion companion = MyParagraphCommentRepository.INSTANCE;
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.label = 1;
                obj = companion.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmNovelInfo().setValue((GetNovelDetailInfoResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadData$1", f = "MyParagraphCommentVM.kt", i = {0}, l = {28}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    public static final class C28791 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28791(Continuation<? super C28791> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MyParagraphCommentVM.this.new C28791(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28791) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MyParagraphCommentVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyChapterCommendsReq getMyChapterCommendsReq = new GetMyChapterCommendsReq(MyParagraphCommentVM.this.getPage(), MyParagraphCommentVM.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object chapterComments = apiService.getChapterComments(getMyChapterCommendsReq, this);
                if (chapterComments == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = chapterComments;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            T t = objectRef2.element;
            if (((List) t) != null) {
                MyParagraphCommentVM myParagraphCommentVM = MyParagraphCommentVM.this;
                if (!((Collection) t).isEmpty()) {
                    myParagraphCommentVM.getChapterCommentList().setValue(objectRef2.element);
                    if (((List) objectRef2.element).size() < myParagraphCommentVM.getPageSize()) {
                        z = false;
                    }
                    myParagraphCommentVM.setLoadMoreStatus(z);
                    myParagraphCommentVM.setDataState(DataState.ShowContent);
                } else {
                    myParagraphCommentVM.setDataState(DataState.Empty);
                }
            }
            MyParagraphCommentVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadMore$1", f = "MyParagraphCommentVM.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
    public static final class C28801 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28801(Continuation<? super C28801> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MyParagraphCommentVM.this.new C28801(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28801) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<MyChapterComment> value;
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
                MyParagraphCommentVM myParagraphCommentVM = MyParagraphCommentVM.this;
                myParagraphCommentVM.setPage(myParagraphCommentVM.getPage() + 1);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetMyChapterCommendsReq getMyChapterCommendsReq = new GetMyChapterCommendsReq(MyParagraphCommentVM.this.getPage(), MyParagraphCommentVM.this.getPageSize());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object chapterComments = apiService.getChapterComments(getMyChapterCommendsReq, this);
                if (chapterComments == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = chapterComments;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            if (((List) objectRef2.element) != null && (value = MyParagraphCommentVM.this.getChapterCommentList().getValue()) != null) {
                Boxing.boxBoolean(value.addAll((Collection) objectRef2.element));
            }
            MyParagraphCommentVM.this.getChapterCommentList().setValue(MyParagraphCommentVM.this.getChapterCommentList().getValue());
            MyParagraphCommentVM myParagraphCommentVM2 = MyParagraphCommentVM.this;
            if (((List) objectRef2.element).size() < MyParagraphCommentVM.this.getPageSize()) {
                z = false;
            }
            myParagraphCommentVM2.setLoadMoreStatus(z);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$updateNovelParagraphCommentZanState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$updateNovelParagraphCommentZanState$1", f = "MyParagraphCommentVM.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28811 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ UpdateNovelParagraphCommentZanStateRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28811(UpdateNovelParagraphCommentZanStateRequest updateNovelParagraphCommentZanStateRequest, Continuation<? super C28811> continuation) {
            super(1, continuation);
            this.$req = updateNovelParagraphCommentZanStateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28811(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28811) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                UpdateNovelParagraphCommentZanStateRequest updateNovelParagraphCommentZanStateRequest = this.$req;
                this.label = 1;
                obj = apiService.updateNovelParagraphCommentZanState(updateNovelParagraphCommentZanStateRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.myComment.fragment.paragraph.MyParagraphCommentVM$loadData$2", f = "MyParagraphCommentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyParagraphCommentVM.this.new AnonymousClass2(continuation);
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
                MyParagraphCommentVM.this.setDataState(DataState.Error);
                MyParagraphCommentVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public final MutableLiveData<List<MyChapterComment>> getChapterCommentList() {
        return this.chapterCommentList;
    }

    public final void getNovelDetailInfo(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launchWithLoading$default(this, new AnonymousClass1(novelId, this, null), null, 2, null);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelInfo() {
        return this.vmNovelInfo;
    }

    public final void loadData() {
        launch(new C28791(null), new AnonymousClass2(null));
    }

    public final void loadMore() {
        BaseViewModel.launch$default(this, new C28801(null), null, 2, null);
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final void setPageSize(int i) {
        this.pageSize = i;
    }

    public final void setVmNovelInfo(@NotNull MutableLiveData<GetNovelDetailInfoResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmNovelInfo = mutableLiveData;
    }

    public final void updateNovelParagraphCommentZanState(@NotNull UpdateNovelParagraphCommentZanStateRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BaseViewModel.launch$default(this, new C28811(req, null), null, 2, null);
    }
}
