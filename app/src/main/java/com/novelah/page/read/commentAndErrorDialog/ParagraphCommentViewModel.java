package com.novelah.page.read.commentAndErrorDialog;

import androidx.lifecycle.MutableLiveData;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.DeleteParagraphCommentReq;
import com.novelah.net.request.GetNovelParagraphCommentListReq;
import com.novelah.net.request.ParagraphCommentZanStateReq;
import com.novelah.net.request.SendParagraphCommentReq;
import com.novelah.net.response.GetNovelParagraphCommentListResp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0011J6\u0010 \u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0011J.\u0010!\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0014J&\u0010$\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011J&\u0010%\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006'"}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ParagraphCommentViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "repository", "Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "getRepository", "()Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "repository$delegate", "Lkotlin/Lazy;", "vmListInfo2", "Landroidx/lifecycle/MutableLiveData;", "", "", "getVmListInfo2", "()Landroidx/lifecycle/MutableLiveData;", "vmDeleteCommentId", "", "getVmDeleteCommentId", "vmSendState", "", "getVmSendState", "initData", "", "novelId", "", "chapterId", "paragraphId", "pageIndex", "", "pageSize", "hotCommentId", "loadMoreData", "zan", "commentId", "zanState", "deleteComment", "sendComment", "content", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParagraphCommentViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.read.commentAndErrorDialog.iIilII1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ParagraphCommentViewModel.repository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<Object>> vmListInfo2 = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<String> vmDeleteCommentId = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmSendState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$deleteComment$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$deleteComment$1", f = "ParagraphCommentViewModel.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $commentId;
        final /* synthetic */ long $novelId;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = j;
            this.$chapterId = str;
            this.$paragraphId = str2;
            this.$commentId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new AnonymousClass1(this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId, continuation);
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
                Repository repository = ParagraphCommentViewModel.this.getRepository();
                DeleteParagraphCommentReq deleteParagraphCommentReq = new DeleteParagraphCommentReq(this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId);
                this.label = 1;
                if (repository.deleteParagraphComment(deleteParagraphCommentReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ParagraphCommentViewModel.this.getVmDeleteCommentId().setValue(this.$commentId);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$initData$1", f = "ParagraphCommentViewModel.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nParagraphCommentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphCommentViewModel.kt\ncom/novelah/page/read/commentAndErrorDialog/ParagraphCommentViewModel$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1#2:164\n1557#3:165\n1628#3,3:166\n*S KotlinDebug\n*F\n+ 1 ParagraphCommentViewModel.kt\ncom/novelah/page/read/commentAndErrorDialog/ParagraphCommentViewModel$initData$1\n*L\n52#1:165\n52#1:166,3\n*E\n"})
    public static final class C29381 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $chapterId;
        final /* synthetic */ String $hotCommentId;
        final /* synthetic */ long $novelId;
        final /* synthetic */ int $pageIndex;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29381(long j, long j2, String str, int i, int i2, String str2, Continuation<? super C29381> continuation) {
            super(1, continuation);
            this.$novelId = j;
            this.$chapterId = j2;
            this.$paragraphId = str;
            this.$pageIndex = i;
            this.$pageSize = i2;
            this.$hotCommentId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new C29381(this.$novelId, this.$chapterId, this.$paragraphId, this.$pageIndex, this.$pageSize, this.$hotCommentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29381) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<GetNovelParagraphCommentListResp.ListInfo> list;
            List<GetNovelParagraphCommentListResp.ListInfo> list2;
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
                ParagraphCommentViewModel.this.setDataState(DataState.Loading);
                Repository repository = ParagraphCommentViewModel.this.getRepository();
                GetNovelParagraphCommentListReq getNovelParagraphCommentListReq = new GetNovelParagraphCommentListReq(String.valueOf(this.$novelId), String.valueOf(this.$chapterId), this.$paragraphId, this.$pageIndex, this.$pageSize, this.$hotCommentId);
                this.label = 1;
                obj = repository.getParagraphComment(getNovelParagraphCommentListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetNovelParagraphCommentListResp getNovelParagraphCommentListResp = (GetNovelParagraphCommentListResp) obj;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = null;
            if (getNovelParagraphCommentListResp != null && (list2 = getNovelParagraphCommentListResp.hot_list) != null) {
                if (list2.isEmpty()) {
                    list2 = null;
                }
                if (list2 != null) {
                    arrayList.add("hotComment");
                    List<GetNovelParagraphCommentListResp.ListInfo> list3 = list2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it = list3.iterator();
                    while (it.hasNext()) {
                        ((GetNovelParagraphCommentListResp.ListInfo) it.next()).isHot = true;
                        arrayList3.add(Unit.INSTANCE);
                    }
                    Boxing.boxBoolean(arrayList.addAll(list2));
                }
            }
            if (getNovelParagraphCommentListResp != null && (list = getNovelParagraphCommentListResp.list) != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    arrayList.add("allComment");
                    Boxing.boxBoolean(arrayList.addAll(list));
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList2 = arrayList;
            }
            if (arrayList2 != null) {
                ParagraphCommentViewModel paragraphCommentViewModel = ParagraphCommentViewModel.this;
                int i2 = this.$pageSize;
                paragraphCommentViewModel.setDataState(DataState.ShowContent);
                paragraphCommentViewModel.getVmListInfo2().setValue(arrayList);
                if (arrayList2.size() < i2) {
                    z = false;
                }
                paragraphCommentViewModel.setLoadMoreStatus(z);
                return Unit.INSTANCE;
            }
            ParagraphCommentViewModel.this.setDataState(DataState.Empty);
            ParagraphCommentViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$loadMoreData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$loadMoreData$1", f = "ParagraphCommentViewModel.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nParagraphCommentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphCommentViewModel.kt\ncom/novelah/page/read/commentAndErrorDialog/ParagraphCommentViewModel$loadMoreData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
    public static final class C29391 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $chapterId;
        final /* synthetic */ String $hotCommentId;
        final /* synthetic */ long $novelId;
        final /* synthetic */ int $pageIndex;
        final /* synthetic */ int $pageSize;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29391(long j, long j2, String str, int i, int i2, String str2, Continuation<? super C29391> continuation) {
            super(1, continuation);
            this.$novelId = j;
            this.$chapterId = j2;
            this.$paragraphId = str;
            this.$pageIndex = i;
            this.$pageSize = i2;
            this.$hotCommentId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new C29391(this.$novelId, this.$chapterId, this.$paragraphId, this.$pageIndex, this.$pageSize, this.$hotCommentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29391) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r11)
                goto L42
            Lf:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L17:
                kotlin.ResultKt.throwOnFailure(r11)
                com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel r11 = com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel.this
                com.novelah.page.read.commentAndErrorDialog.Repository r11 = com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel.access$getRepository(r11)
                com.novelah.net.request.GetNovelParagraphCommentListReq r3 = new com.novelah.net.request.GetNovelParagraphCommentListReq
                long r4 = r10.$novelId
                java.lang.String r4 = java.lang.String.valueOf(r4)
                long r5 = r10.$chapterId
                java.lang.String r5 = java.lang.String.valueOf(r5)
                java.lang.String r6 = r10.$paragraphId
                int r7 = r10.$pageIndex
                int r8 = r10.$pageSize
                java.lang.String r9 = r10.$hotCommentId
                r3.<init>(r4, r5, r6, r7, r8, r9)
                r10.label = r2
                java.lang.Object r11 = r11.getParagraphComment(r3, r10)
                if (r11 != r0) goto L42
                return r0
            L42:
                com.novelah.net.response.GetNovelParagraphCommentListResp r11 = (com.novelah.net.response.GetNovelParagraphCommentListResp) r11
                r0 = 0
                if (r11 == 0) goto L86
                java.util.List<com.novelah.net.response.GetNovelParagraphCommentListResp$ListInfo> r11 = r11.list
                if (r11 == 0) goto L86
                r1 = r11
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 != 0) goto L55
                goto L56
            L55:
                r11 = 0
            L56:
                if (r11 == 0) goto L86
                com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel r1 = com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel.this
                int r3 = r10.$pageSize
                androidx.lifecycle.MutableLiveData r4 = r1.getVmListInfo2()
                java.lang.Object r4 = r4.getValue()
                java.util.List r4 = (java.util.List) r4
                if (r4 != 0) goto L6d
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
            L6d:
                r5 = r11
                java.util.Collection r5 = (java.util.Collection) r5
                r4.addAll(r5)
                androidx.lifecycle.MutableLiveData r5 = r1.getVmListInfo2()
                r5.setValue(r4)
                int r11 = r11.size()
                if (r11 < r3) goto L81
                goto L82
            L81:
                r2 = r0
            L82:
                r1.setLoadMoreStatus(r2)
                goto L8b
            L86:
                com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel r11 = com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel.this
                r11.setLoadMoreStatus(r0)
            L8b:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel.C29391.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$sendComment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$sendComment$1", f = "ParagraphCommentViewModel.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29411 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $content;
        final /* synthetic */ long $novelId;
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29411(long j, String str, String str2, String str3, Continuation<? super C29411> continuation) {
            super(1, continuation);
            this.$novelId = j;
            this.$chapterId = str;
            this.$paragraphId = str2;
            this.$content = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new C29411(this.$novelId, this.$chapterId, this.$paragraphId, this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29411) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ParagraphCommentViewModel.this.getRepository();
                SendParagraphCommentReq sendParagraphCommentReq = new SendParagraphCommentReq(this.$novelId, this.$chapterId, this.$paragraphId, this.$content);
                this.label = 1;
                if (repository.sendParagraphComment(sendParagraphCommentReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ParagraphCommentViewModel.this.getVmSendState().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$zan$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$zan$1", f = "ParagraphCommentViewModel.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29421 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $commentId;
        final /* synthetic */ long $novelId;
        final /* synthetic */ String $paragraphId;
        final /* synthetic */ boolean $zanState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29421(long j, String str, String str2, String str3, boolean z, Continuation<? super C29421> continuation) {
            super(1, continuation);
            this.$novelId = j;
            this.$chapterId = str;
            this.$paragraphId = str2;
            this.$commentId = str3;
            this.$zanState = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new C29421(this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId, this.$zanState, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29421) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ParagraphCommentViewModel.this.getRepository();
                ParagraphCommentZanStateReq paragraphCommentZanStateReq = new ParagraphCommentZanStateReq(this.$novelId, this.$chapterId, this.$paragraphId, this.$commentId, this.$zanState);
                this.label = 1;
                if (repository.zanParagraphComment(paragraphCommentZanStateReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$initData$2", f = "ParagraphCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new AnonymousClass2(continuation);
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
                ParagraphCommentViewModel.this.setRefreshState(false);
                ParagraphCommentViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$loadMoreData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ParagraphCommentViewModel$loadMoreData$2", f = "ParagraphCommentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29402 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29402(Continuation<? super C29402> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ParagraphCommentViewModel.this.new C29402(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29402) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ParagraphCommentViewModel.this.getLoadMoreStatus().setValue(LoadMoreStatus.Fail);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Repository getRepository() {
        return (Repository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Repository repository_delegate$lambda$0() {
        return new Repository();
    }

    public final void deleteComment(long novelId, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String commentId) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        BaseViewModel.launch$default(this, new AnonymousClass1(novelId, chapterId, paragraphId, commentId, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<String> getVmDeleteCommentId() {
        return this.vmDeleteCommentId;
    }

    @NotNull
    public final MutableLiveData<List<Object>> getVmListInfo2() {
        return this.vmListInfo2;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmSendState() {
        return this.vmSendState;
    }

    public final void initData(long novelId, long chapterId, @NotNull String paragraphId, int pageIndex, int pageSize, @NotNull String hotCommentId) {
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(hotCommentId, "hotCommentId");
        launch(new C29381(novelId, chapterId, paragraphId, pageIndex, pageSize, hotCommentId, null), new AnonymousClass2(null));
    }

    public final void loadMoreData(long novelId, long chapterId, @NotNull String paragraphId, int pageIndex, int pageSize, @NotNull String hotCommentId) {
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(hotCommentId, "hotCommentId");
        launch(new C29391(novelId, chapterId, paragraphId, pageIndex, pageSize, hotCommentId, null), new C29402(null));
    }

    public final void sendComment(long novelId, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(content, "content");
        BaseViewModel.launch$default(this, new C29411(novelId, chapterId, paragraphId, content, null), null, 2, null);
    }

    public final void zan(long novelId, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String commentId, boolean zanState) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        BaseViewModel.launch$default(this, new C29421(novelId, chapterId, paragraphId, commentId, zanState, null), null, 2, null);
    }
}
