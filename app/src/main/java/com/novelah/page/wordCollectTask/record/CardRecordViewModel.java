package com.novelah.page.wordCollectTask.record;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.QueryTaskCardRecordGiveReq;
import com.novelah.net.request.QueryTaskCardRecordReceivedReq;
import com.novelah.net.response.QueryTaskCardRecordReceivedResp;
import com.novelah.net.response.WordCard;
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
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/novelah/page/wordCollectTask/record/CardRecordViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "cardRecordRepository", "Lcom/novelah/page/wordCollectTask/record/CardRecordRepository;", "getCardRecordRepository", "()Lcom/novelah/page/wordCollectTask/record/CardRecordRepository;", "cardRecordRepository$delegate", "Lkotlin/Lazy;", "pageSize", "", "pageIndex", "endTime", "", "vmCardList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/WordCard;", "getVmCardList", "()Landroidx/lifecycle/MutableLiveData;", "vmQueryTaskCardRecordReceivedResp", "Lcom/novelah/net/response/QueryTaskCardRecordReceivedResp;", "getVmQueryTaskCardRecordReceivedResp", "initData", "", "recordType", "taskId", "", "loadMore", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CardRecordViewModel extends BaseRecyclerViewModel {
    public static final int TYPE_FROM = 0;
    public static final int TYPE_SEND = 1;
    private long endTime;

    /* JADX INFO: renamed from: cardRecordRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cardRecordRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.wordCollectTask.record.ILL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CardRecordViewModel.cardRecordRepository_delegate$lambda$0();
        }
    });
    private int pageSize = 100;
    private int pageIndex = 1;

    @NotNull
    private final MutableLiveData<List<WordCard>> vmCardList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryTaskCardRecordReceivedResp> vmQueryTaskCardRecordReceivedResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$1", f = "CardRecordViewModel.kt", i = {0}, l = {43}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CardRecordViewModel.this.new AnonymousClass1(this.$taskId, continuation);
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
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                CardRecordRepository cardRecordRepository = CardRecordViewModel.this.getCardRecordRepository();
                QueryTaskCardRecordReceivedReq queryTaskCardRecordReceivedReq = new QueryTaskCardRecordReceivedReq(CardRecordViewModel.this.pageIndex, CardRecordViewModel.this.pageSize, CardRecordViewModel.this.endTime, this.$taskId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objQueryTaskCardRecordReceive = cardRecordRepository.queryTaskCardRecordReceive(queryTaskCardRecordReceivedReq, this);
                if (objQueryTaskCardRecordReceive == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objQueryTaskCardRecordReceive;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList.isEmpty()) {
                CardRecordViewModel.this.setDataState(DataState.Empty);
            } else {
                MutableLiveData<List<WordCard>> vmCardList = CardRecordViewModel.this.getVmCardList();
                ArrayList arrayList = new ArrayList();
                List<WordCard> cardList = ((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList;
                Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
                arrayList.addAll(cardList);
                vmCardList.setValue(arrayList);
                CardRecordViewModel.this.setDataState(DataState.ShowContent);
                CardRecordViewModel.this.getVmQueryTaskCardRecordReceivedResp().setValue(objectRef2.element);
            }
            CardRecordViewModel.this.endTime = ((QueryTaskCardRecordReceivedResp) objectRef2.element).endTime;
            CardRecordViewModel cardRecordViewModel = CardRecordViewModel.this;
            if (((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList.size() < CardRecordViewModel.this.pageSize) {
                z = false;
            }
            cardRecordViewModel.setLoadMoreStatus(z);
            CardRecordViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$3", f = "CardRecordViewModel.kt", i = {0}, l = {75}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CardRecordViewModel.this.new AnonymousClass3(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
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
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                CardRecordRepository cardRecordRepository = CardRecordViewModel.this.getCardRecordRepository();
                QueryTaskCardRecordGiveReq queryTaskCardRecordGiveReq = new QueryTaskCardRecordGiveReq(CardRecordViewModel.this.pageIndex, CardRecordViewModel.this.pageSize, CardRecordViewModel.this.endTime, this.$taskId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objQueryTaskCardRecordGive = cardRecordRepository.queryTaskCardRecordGive(queryTaskCardRecordGiveReq, this);
                if (objQueryTaskCardRecordGive == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objQueryTaskCardRecordGive;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList.isEmpty()) {
                CardRecordViewModel.this.setDataState(DataState.Empty);
            } else {
                MutableLiveData<List<WordCard>> vmCardList = CardRecordViewModel.this.getVmCardList();
                ArrayList arrayList = new ArrayList();
                List<WordCard> cardList = ((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList;
                Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
                arrayList.addAll(cardList);
                vmCardList.setValue(arrayList);
                CardRecordViewModel.this.getVmQueryTaskCardRecordReceivedResp().setValue(objectRef2.element);
                CardRecordViewModel.this.setDataState(DataState.ShowContent);
            }
            CardRecordViewModel.this.endTime = ((QueryTaskCardRecordReceivedResp) objectRef2.element).endTime;
            CardRecordViewModel cardRecordViewModel = CardRecordViewModel.this;
            if (((QueryTaskCardRecordReceivedResp) objectRef2.element).cardList.size() < CardRecordViewModel.this.pageSize) {
                z = false;
            }
            cardRecordViewModel.setLoadMoreStatus(z);
            CardRecordViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$1", f = "CardRecordViewModel.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31571 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31571(String str, Continuation<? super C31571> continuation) {
            super(1, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CardRecordViewModel.this.new C31571(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31571) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                CardRecordRepository cardRecordRepository = CardRecordViewModel.this.getCardRecordRepository();
                QueryTaskCardRecordReceivedReq queryTaskCardRecordReceivedReq = new QueryTaskCardRecordReceivedReq(CardRecordViewModel.this.pageIndex, CardRecordViewModel.this.pageSize, CardRecordViewModel.this.endTime, this.$taskId);
                this.label = 1;
                obj = cardRecordRepository.queryTaskCardRecordReceive(queryTaskCardRecordReceivedReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryTaskCardRecordReceivedResp queryTaskCardRecordReceivedResp = (QueryTaskCardRecordReceivedResp) obj;
            List<WordCard> value = CardRecordViewModel.this.getVmCardList().getValue();
            if (value != null) {
                List<WordCard> cardList = queryTaskCardRecordReceivedResp.cardList;
                Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
                Boxing.boxBoolean(value.addAll(cardList));
            }
            CardRecordViewModel.this.getVmCardList().setValue(value);
            CardRecordViewModel.this.endTime = queryTaskCardRecordReceivedResp.endTime;
            CardRecordViewModel cardRecordViewModel = CardRecordViewModel.this;
            if (queryTaskCardRecordReceivedResp.cardList.size() < CardRecordViewModel.this.pageSize) {
                z = false;
            }
            cardRecordViewModel.setLoadMoreStatus(z);
            CardRecordViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$3", f = "CardRecordViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31593 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31593(String str, Continuation<? super C31593> continuation) {
            super(1, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CardRecordViewModel.this.new C31593(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C31593) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                CardRecordRepository cardRecordRepository = CardRecordViewModel.this.getCardRecordRepository();
                QueryTaskCardRecordGiveReq queryTaskCardRecordGiveReq = new QueryTaskCardRecordGiveReq(CardRecordViewModel.this.pageIndex, CardRecordViewModel.this.pageSize, CardRecordViewModel.this.endTime, this.$taskId);
                this.label = 1;
                obj = cardRecordRepository.queryTaskCardRecordGive(queryTaskCardRecordGiveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            QueryTaskCardRecordReceivedResp queryTaskCardRecordReceivedResp = (QueryTaskCardRecordReceivedResp) obj;
            List<WordCard> value = CardRecordViewModel.this.getVmCardList().getValue();
            if (value != null) {
                List<WordCard> cardList = queryTaskCardRecordReceivedResp.cardList;
                Intrinsics.checkNotNullExpressionValue(cardList, "cardList");
                Boxing.boxBoolean(value.addAll(cardList));
            }
            CardRecordViewModel.this.getVmCardList().setValue(value);
            CardRecordViewModel.this.endTime = queryTaskCardRecordReceivedResp.endTime;
            CardRecordViewModel cardRecordViewModel = CardRecordViewModel.this;
            if (queryTaskCardRecordReceivedResp.cardList.size() < CardRecordViewModel.this.pageSize) {
                z = false;
            }
            cardRecordViewModel.setLoadMoreStatus(z);
            CardRecordViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$2", f = "CardRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardRecordViewModel.this.new AnonymousClass2(continuation);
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
                CardRecordViewModel.this.setRefreshState(false);
                CardRecordViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$initData$4", f = "CardRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardRecordViewModel.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CardRecordViewModel.this.setRefreshState(false);
                CardRecordViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$2", f = "CardRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31582 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31582(Continuation<? super C31582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardRecordViewModel.this.new C31582(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31582) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CardRecordViewModel.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.wordCollectTask.record.CardRecordViewModel$loadMore$4", f = "CardRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C31604 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C31604(Continuation<? super C31604> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CardRecordViewModel.this.new C31604(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C31604) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CardRecordViewModel.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CardRecordRepository cardRecordRepository_delegate$lambda$0() {
        return new CardRecordRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CardRecordRepository getCardRecordRepository() {
        return (CardRecordRepository) this.cardRecordRepository.getValue();
    }

    @NotNull
    public final MutableLiveData<List<WordCard>> getVmCardList() {
        return this.vmCardList;
    }

    @NotNull
    public final MutableLiveData<QueryTaskCardRecordReceivedResp> getVmQueryTaskCardRecordReceivedResp() {
        return this.vmQueryTaskCardRecordReceivedResp;
    }

    public final void initData(int recordType, @NotNull String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.pageIndex = 1;
        this.endTime = 0L;
        if (recordType == 0) {
            launch(new AnonymousClass1(taskId, null), new AnonymousClass2(null));
        } else {
            if (recordType != 1) {
                return;
            }
            launch(new AnonymousClass3(taskId, null), new AnonymousClass4(null));
        }
    }

    public final void loadMore(int recordType, @NotNull String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.pageIndex++;
        setDataState(DataState.Loading);
        if (recordType == 0) {
            launch(new C31571(taskId, null), new C31582(null));
        } else {
            if (recordType != 1) {
                return;
            }
            launch(new C31593(taskId, null), new C31604(null));
        }
    }
}
