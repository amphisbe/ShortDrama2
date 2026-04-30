package com.novelah.page.wordCollectTask;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.novelah.net.request.CountAllTaskCardReq;
import com.novelah.net.request.QueryHeChengTaskDetailReq;
import com.novelah.net.request.QueryTaskCardListReq;
import com.novelah.net.response.CountAllTaskCardResp;
import com.novelah.net.response.QueryHeChengTaskDetailResp;
import com.novelah.net.response.QueryTaskCardListResp;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J:\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/novelah/page/wordCollectTask/WordCollectTaskViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "wordCollectTaskRepository", "Lcom/novelah/page/wordCollectTask/WordCollectTaskRepository;", "getWordCollectTaskRepository", "()Lcom/novelah/page/wordCollectTask/WordCollectTaskRepository;", "wordCollectTaskRepository$delegate", "Lkotlin/Lazy;", "vmQueryHeChengTaskDetailResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/QueryHeChengTaskDetailResp;", "getVmQueryHeChengTaskDetailResp", "()Landroidx/lifecycle/MutableLiveData;", "vmCountAllTaskCardResp", "Lcom/novelah/net/response/CountAllTaskCardResp;", "getVmCountAllTaskCardResp", "vmQueryTaskCardListResp", "Lcom/novelah/net/response/QueryTaskCardListResp;", "getVmQueryTaskCardListResp", "queryHeChengTaskDetail", "", "countAllTaskCard", "queryTaskCardList", "taskId", "", "cardType", "", "cardName", "pageIndex", "pageSize", "queryTime", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WordCollectTaskViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: wordCollectTaskRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy wordCollectTaskRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.wordCollectTask.LlLI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WordCollectTaskViewModel.wordCollectTaskRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<QueryHeChengTaskDetailResp> vmQueryHeChengTaskDetailResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<CountAllTaskCardResp> vmCountAllTaskCardResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryTaskCardListResp> vmQueryTaskCardListResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$countAllTaskCard$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$countAllTaskCard$1", f = "WordCollectTaskViewModel.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new AnonymousClass1(continuation);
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
                WordCollectTaskRepository wordCollectTaskRepository = WordCollectTaskViewModel.this.getWordCollectTaskRepository();
                CountAllTaskCardReq countAllTaskCardReq = new CountAllTaskCardReq();
                this.label = 1;
                obj = wordCollectTaskRepository.countAllTaskCard(countAllTaskCardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            WordCollectTaskViewModel.this.getVmCountAllTaskCardResp().setValue((CountAllTaskCardResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryHeChengTaskDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryHeChengTaskDetail$1", f = "WordCollectTaskViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31521 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C31521(Continuation<? super C31521> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new C31521(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31521) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                WordCollectTaskRepository wordCollectTaskRepository = WordCollectTaskViewModel.this.getWordCollectTaskRepository();
                QueryHeChengTaskDetailReq queryHeChengTaskDetailReq = new QueryHeChengTaskDetailReq();
                this.label = 1;
                obj = wordCollectTaskRepository.queryHeChengTaskDetail(queryHeChengTaskDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            WordCollectTaskViewModel.this.getVmQueryHeChengTaskDetailResp().setValue((QueryHeChengTaskDetailResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryTaskCardList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryTaskCardList$1", f = "WordCollectTaskViewModel.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31541 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cardName;
        final /* synthetic */ int $cardType;
        final /* synthetic */ int $pageIndex;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ long $queryTime;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31541(String str, int i, String str2, int i2, int i3, long j, Continuation<? super C31541> continuation) {
            super(1, continuation);
            this.$taskId = str;
            this.$cardType = i;
            this.$cardName = str2;
            this.$pageIndex = i2;
            this.$pageSize = i3;
            this.$queryTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new C31541(this.$taskId, this.$cardType, this.$cardName, this.$pageIndex, this.$pageSize, this.$queryTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31541) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                WordCollectTaskRepository wordCollectTaskRepository = WordCollectTaskViewModel.this.getWordCollectTaskRepository();
                QueryTaskCardListReq queryTaskCardListReq = new QueryTaskCardListReq(this.$taskId, this.$cardType, this.$cardName, this.$pageIndex, this.$pageSize, this.$queryTime);
                this.label = 1;
                obj = wordCollectTaskRepository.queryTaskCardList(queryTaskCardListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryTaskCardListResp queryTaskCardListResp = (QueryTaskCardListResp) obj;
            queryTaskCardListResp.setCardType(this.$cardType);
            String str = this.$cardName;
            if (str != null) {
                queryTaskCardListResp.setCardName(str);
            }
            WordCollectTaskViewModel.this.getVmQueryTaskCardListResp().setValue(queryTaskCardListResp);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$countAllTaskCard$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$countAllTaskCard$2", f = "WordCollectTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new AnonymousClass2(continuation);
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
                WordCollectTaskViewModel.this.getVmCountAllTaskCardResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryHeChengTaskDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryHeChengTaskDetail$2", f = "WordCollectTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31532 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31532(Continuation<? super C31532> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new C31532(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31532) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WordCollectTaskViewModel.this.getVmQueryHeChengTaskDetailResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryTaskCardList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.WordCollectTaskViewModel$queryTaskCardList$2", f = "WordCollectTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31552 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31552(Continuation<? super C31552> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WordCollectTaskViewModel.this.new C31552(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31552) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WordCollectTaskViewModel.this.getVmQueryTaskCardListResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WordCollectTaskRepository getWordCollectTaskRepository() {
        return (WordCollectTaskRepository) this.wordCollectTaskRepository.getValue();
    }

    public static /* synthetic */ void queryTaskCardList$default(WordCollectTaskViewModel wordCollectTaskViewModel, String str, int i, String str2, int i2, int i3, long j, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            str2 = null;
        }
        wordCollectTaskViewModel.queryTaskCardList(str, i, str2, i2, i3, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WordCollectTaskRepository wordCollectTaskRepository_delegate$lambda$0() {
        return new WordCollectTaskRepository();
    }

    public final void countAllTaskCard() {
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<CountAllTaskCardResp> getVmCountAllTaskCardResp() {
        return this.vmCountAllTaskCardResp;
    }

    @NotNull
    public final MutableLiveData<QueryHeChengTaskDetailResp> getVmQueryHeChengTaskDetailResp() {
        return this.vmQueryHeChengTaskDetailResp;
    }

    @NotNull
    public final MutableLiveData<QueryTaskCardListResp> getVmQueryTaskCardListResp() {
        return this.vmQueryTaskCardListResp;
    }

    public final void queryHeChengTaskDetail() {
        launch(new C31521(null), new C31532(null));
    }

    public final void queryTaskCardList(@NotNull String taskId, int cardType, @Nullable String cardName, int pageIndex, int pageSize, long queryTime) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        launch(new C31541(taskId, cardType, cardName, pageIndex, pageSize, queryTime, null), new C31552(null));
    }
}
