package com.novelah.page.message;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.NoticePageListReq;
import com.novelah.net.request.UpdateNoticeIsReadReq;
import com.novelah.net.response.NoticePageListResponse;
import com.novelah.util.AbstractC3165ILl;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00162\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/novelah/page/message/NoticeViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "messageRepository", "Lcom/novelah/page/message/MessageAndNoticeRepository;", "getMessageRepository", "()Lcom/novelah/page/message/MessageAndNoticeRepository;", "messageRepository$delegate", "Lkotlin/Lazy;", "vmNoticeList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/NoticePageListResponse;", "getVmNoticeList", "()Landroidx/lifecycle/MutableLiveData;", "initNoticeList", "", "pageStart", "", "pageSize", "getNoticeList", "", "updateNoticeIsRead", "articleId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: messageRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy messageRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.message.丨lL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NoticeViewModel.messageRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<NoticePageListResponse>> vmNoticeList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.message.NoticeViewModel$getNoticeList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.NoticeViewModel$getNoticeList$1", f = "NoticeViewModel.kt", i = {0}, l = {55}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nNoticeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoticeViewModel.kt\ncom/novelah/page/message/NoticeViewModel$getNoticeList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $pageStart;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$pageStart = str;
            this.$pageSize = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NoticeViewModel.this.new AnonymousClass1(this.$pageStart, this.$pageSize, continuation);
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
                MessageAndNoticeRepository messageRepository = NoticeViewModel.this.getMessageRepository();
                NoticePageListReq noticePageListReq = new NoticePageListReq(this.$pageStart.toString(), String.valueOf(this.$pageSize));
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object noticeList = messageRepository.getNoticeList(noticePageListReq, this);
                if (noticeList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = noticeList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            NoticeViewModel.this.setLoadMoreStatus(true);
            T t2 = objectRef2.element;
            List list = (List) t2;
            if (list != null) {
                if (((Collection) t2).isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    NoticeViewModel noticeViewModel = NoticeViewModel.this;
                    int i2 = this.$pageSize;
                    List<NoticePageListResponse> value = noticeViewModel.getVmNoticeList().getValue();
                    if (value != null) {
                        Boxing.boxBoolean(value.addAll((Collection) objectRef2.element));
                    }
                    noticeViewModel.getVmNoticeList().postValue(noticeViewModel.getVmNoticeList().getValue());
                    if (((List) objectRef2.element).size() < i2) {
                        noticeViewModel.getLoadMoreStatus().setValue(LoadMoreStatus.End);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.NoticeViewModel$initNoticeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.NoticeViewModel$initNoticeList$1", f = "NoticeViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28711 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pageSize;
        final /* synthetic */ int $pageStart;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28711(int i, int i2, Continuation<? super C28711> continuation) {
            super(1, continuation);
            this.$pageStart = i;
            this.$pageSize = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NoticeViewModel.this.new C28711(this.$pageStart, this.$pageSize, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28711) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                NoticeViewModel.this.setDataState(DataState.Loading);
                MessageAndNoticeRepository messageRepository = NoticeViewModel.this.getMessageRepository();
                NoticePageListReq noticePageListReq = new NoticePageListReq(String.valueOf(this.$pageStart), String.valueOf(this.$pageSize));
                this.label = 1;
                obj = messageRepository.getNoticeList(noticePageListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<NoticePageListResponse> list = (List) obj;
            NoticeViewModel.this.setRefreshState(false);
            if (AbstractC3165ILl.IL1Iii(list)) {
                NoticeViewModel.this.setDataState(DataState.Empty);
                return Unit.INSTANCE;
            }
            NoticeViewModel.this.setDataState(DataState.ShowContent);
            NoticeViewModel.this.getVmNoticeList().setValue(list);
            if (list.size() < this.$pageSize) {
                NoticeViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.End);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.NoticeViewModel$updateNoticeIsRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.NoticeViewModel$updateNoticeIsRead$1", f = "NoticeViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28731 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $articleId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28731(String str, Continuation<? super C28731> continuation) {
            super(1, continuation);
            this.$articleId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NoticeViewModel.this.new C28731(this.$articleId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28731) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MessageAndNoticeRepository messageRepository = NoticeViewModel.this.getMessageRepository();
                UpdateNoticeIsReadReq updateNoticeIsReadReq = new UpdateNoticeIsReadReq(this.$articleId);
                this.label = 1;
                if (messageRepository.updateNoticeRead(updateNoticeIsReadReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.NoticeViewModel$getNoticeList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.NoticeViewModel$getNoticeList$2", f = "NoticeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoticeViewModel.this.new AnonymousClass2(continuation);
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
                NoticeViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.NoticeViewModel$initNoticeList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.NoticeViewModel$initNoticeList$2", f = "NoticeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28722 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28722(Continuation<? super C28722> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoticeViewModel.this.new C28722(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28722) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NoticeViewModel.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessageAndNoticeRepository getMessageRepository() {
        return (MessageAndNoticeRepository) this.messageRepository.getValue();
    }

    public static /* synthetic */ void getNoticeList$default(NoticeViewModel noticeViewModel, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 10;
        }
        noticeViewModel.getNoticeList(str, i);
    }

    public static /* synthetic */ void initNoticeList$default(NoticeViewModel noticeViewModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 10;
        }
        noticeViewModel.initNoticeList(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageAndNoticeRepository messageRepository_delegate$lambda$0() {
        return new MessageAndNoticeRepository();
    }

    public final void getNoticeList(@NotNull String pageStart, int pageSize) {
        Intrinsics.checkNotNullParameter(pageStart, "pageStart");
        launch(new AnonymousClass1(pageStart, pageSize, null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<List<NoticePageListResponse>> getVmNoticeList() {
        return this.vmNoticeList;
    }

    public final void initNoticeList(int pageStart, int pageSize) {
        launch(new C28711(pageStart, pageSize, null), new C28722(null));
    }

    public final void updateNoticeIsRead(@NotNull String articleId) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        BaseViewModel.launch$default(this, new C28731(articleId, null), null, 2, null);
    }
}
