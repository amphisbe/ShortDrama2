package com.novelah.page.message;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.EmptyMessageReq;
import com.novelah.net.request.MessageListReq;
import com.novelah.net.request.UpdateNoticeIsReadReq;
import com.novelah.net.response.MessageListResponse;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/novelah/page/message/MessageViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "messageRepository", "Lcom/novelah/page/message/MessageAndNoticeRepository;", "getMessageRepository", "()Lcom/novelah/page/message/MessageAndNoticeRepository;", "messageRepository$delegate", "Lkotlin/Lazy;", "vmMessageList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/MessageListResponse;", "getVmMessageList", "()Landroidx/lifecycle/MutableLiveData;", "initNoticeList", "", "pageStart", "", "pageSize", "getNoticeList", "updateMessageIsRead", "articleId", "", "emptyAllMessage", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MessageViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: messageRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy messageRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.message.lIi丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MessageViewModel.messageRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<MessageListResponse>> vmMessageList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$emptyAllMessage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$emptyAllMessage$1", f = "MessageViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MessageViewModel.this.new AnonymousClass1(continuation);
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
                MessageAndNoticeRepository messageRepository = MessageViewModel.this.getMessageRepository();
                EmptyMessageReq emptyMessageReq = new EmptyMessageReq();
                this.label = 1;
                if (messageRepository.emptyMessage(emptyMessageReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MessageViewModel.this.setDataState(DataState.Empty);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$getNoticeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$getNoticeList$1", f = "MessageViewModel.kt", i = {0}, l = {56}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMessageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageViewModel.kt\ncom/novelah/page/message/MessageViewModel$getNoticeList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
    public static final class C28671 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pageSize;
        final /* synthetic */ int $pageStart;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28671(int i, int i2, Continuation<? super C28671> continuation) {
            super(1, continuation);
            this.$pageStart = i;
            this.$pageSize = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MessageViewModel.this.new C28671(this.$pageStart, this.$pageSize, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28671) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MessageAndNoticeRepository messageRepository = MessageViewModel.this.getMessageRepository();
                MessageListReq messageListReq = new MessageListReq(String.valueOf(this.$pageSize), String.valueOf(this.$pageStart), null, 4, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object messageList = messageRepository.getMessageList(messageListReq, this);
                if (messageList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = messageList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            MessageViewModel.this.setLoadMoreStatus(true);
            T t2 = objectRef2.element;
            List list = (List) t2;
            if (list != null) {
                if (((Collection) t2).isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    MessageViewModel messageViewModel = MessageViewModel.this;
                    int i2 = this.$pageSize;
                    List<MessageListResponse> value = messageViewModel.getVmMessageList().getValue();
                    if (value != null) {
                        Boxing.boxBoolean(value.addAll((Collection) objectRef2.element));
                    }
                    messageViewModel.getVmMessageList().postValue(messageViewModel.getVmMessageList().getValue());
                    if (((List) objectRef2.element).size() < i2) {
                        messageViewModel.getLoadMoreStatus().setValue(LoadMoreStatus.End);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$initNoticeList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$initNoticeList$1", f = "MessageViewModel.kt", i = {0}, l = {27}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMessageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageViewModel.kt\ncom/novelah/page/message/MessageViewModel$initNoticeList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
    public static final class C28681 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pageSize;
        final /* synthetic */ int $pageStart;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28681(int i, int i2, Continuation<? super C28681> continuation) {
            super(1, continuation);
            this.$pageStart = i;
            this.$pageSize = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MessageViewModel.this.new C28681(this.$pageStart, this.$pageSize, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28681) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MessageViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                MessageAndNoticeRepository messageRepository = MessageViewModel.this.getMessageRepository();
                MessageListReq messageListReq = new MessageListReq(String.valueOf(this.$pageSize), String.valueOf(this.$pageStart), null, 4, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object messageList = messageRepository.getMessageList(messageListReq, this);
                if (messageList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = messageList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            MessageViewModel.this.setRefreshState(false);
            T t2 = objectRef2.element;
            List list = (List) t2;
            List list2 = null;
            if (list != null) {
                if (!((List) t2).isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    MessageViewModel.this.setDataState(DataState.Empty);
                    return Unit.INSTANCE;
                }
            }
            MessageViewModel.this.setDataState(DataState.ShowContent);
            T t3 = objectRef2.element;
            List list3 = (List) t3;
            if (list3 != null) {
                if (!((Collection) t3).isEmpty()) {
                    list2 = list3;
                }
                if (list2 != null) {
                    MessageViewModel messageViewModel = MessageViewModel.this;
                    int i2 = this.$pageSize;
                    messageViewModel.getVmMessageList().setValue(objectRef2.element);
                    if (((List) objectRef2.element).size() < i2) {
                        messageViewModel.getLoadMoreStatus().setValue(LoadMoreStatus.End);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$updateMessageIsRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$updateMessageIsRead$1", f = "MessageViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28701 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $articleId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28701(String str, Continuation<? super C28701> continuation) {
            super(1, continuation);
            this.$articleId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MessageViewModel.this.new C28701(this.$articleId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28701) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MessageAndNoticeRepository messageRepository = MessageViewModel.this.getMessageRepository();
                UpdateNoticeIsReadReq updateNoticeIsReadReq = new UpdateNoticeIsReadReq(this.$articleId);
                this.label = 1;
                if (messageRepository.updateNoticeRead(updateNoticeIsReadReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$getNoticeList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$getNoticeList$2", f = "MessageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageViewModel.this.new AnonymousClass2(continuation);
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
                MessageViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.message.MessageViewModel$initNoticeList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.message.MessageViewModel$initNoticeList$2", f = "MessageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28692 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28692(Continuation<? super C28692> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MessageViewModel.this.new C28692(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28692) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MessageViewModel.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessageAndNoticeRepository getMessageRepository() {
        return (MessageAndNoticeRepository) this.messageRepository.getValue();
    }

    public static /* synthetic */ void getNoticeList$default(MessageViewModel messageViewModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 10;
        }
        messageViewModel.getNoticeList(i, i2);
    }

    public static /* synthetic */ void initNoticeList$default(MessageViewModel messageViewModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 10;
        }
        messageViewModel.initNoticeList(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageAndNoticeRepository messageRepository_delegate$lambda$0() {
        return new MessageAndNoticeRepository();
    }

    public final void emptyAllMessage() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    public final void getNoticeList(int pageStart, int pageSize) {
        launch(new C28671(pageStart, pageSize, null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<List<MessageListResponse>> getVmMessageList() {
        return this.vmMessageList;
    }

    public final void initNoticeList(int pageStart, int pageSize) {
        launch(new C28681(pageStart, pageSize, null), new C28692(null));
    }

    public final void updateMessageIsRead(@NotNull String articleId) {
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        BaseViewModel.launch$default(this, new C28701(articleId, null), null, 2, null);
    }
}
