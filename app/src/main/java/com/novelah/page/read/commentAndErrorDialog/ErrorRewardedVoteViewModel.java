package com.novelah.page.read.commentAndErrorDialog;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.QueryDetectionErrorCorrectionReq;
import com.novelah.net.request.SaveUserVoteCorrectionReq;
import com.novelah.net.request.SaveUserVoteOriginalReq;
import com.novelah.net.response.GetUserCorrectionRewardConfigResp;
import com.novelah.net.response.GetUserParagraphCorrectionListResp;
import com.novelah.net.response.VoteResponse;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001bR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006 "}, d2 = {"Lcom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "repository", "Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "getRepository", "()Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "repository$delegate", "Lkotlin/Lazy;", "vmUserCorrectionRewardConfigResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/GetUserCorrectionRewardConfigResp;", "getVmUserCorrectionRewardConfigResp", "()Landroidx/lifecycle/MutableLiveData;", "vmUserParagraphCorrectionListResp", "Lcom/novelah/net/response/GetUserParagraphCorrectionListResp;", "getVmUserParagraphCorrectionListResp", "vmCanSubmitNewErrorRewarded", "", "getVmCanSubmitNewErrorRewarded", "vmVoteResponse", "Lcom/novelah/net/response/VoteResponse;", "getVmVoteResponse", "getInfo", "", "paragraphId", "", "queryDetectionErrorCorrection", "saveUserVoteOriginal", "saveUserVoteCorrection", "correctionId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorRewardedVoteViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.read.commentAndErrorDialog.丨丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ErrorRewardedVoteViewModel.repository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<GetUserCorrectionRewardConfigResp> vmUserCorrectionRewardConfigResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetUserParagraphCorrectionListResp> vmUserParagraphCorrectionListResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmCanSubmitNewErrorRewarded = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<VoteResponse> vmVoteResponse = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$getInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$getInfo$1", f = "ErrorRewardedVoteViewModel.kt", i = {0, 1}, l = {31, 35}, m = "invokeSuspend", n = {"bean", "vm"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nErrorRewardedVoteViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorRewardedVoteViewModel.kt\ncom/novelah/page/read/commentAndErrorDialog/ErrorRewardedVoteViewModel$getInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $paragraphId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$paragraphId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new AnonymousClass1(this.$paragraphId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                r3 = 0
                r4 = 2
                if (r1 == 0) goto L30
                if (r1 == r2) goto L24
                if (r1 != r4) goto L1c
                java.lang.Object r0 = r6.L$1
                kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
                java.lang.Object r1 = r6.L$0
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L8d
            L1c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L24:
                java.lang.Object r1 = r6.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r2 = r6.L$0
                kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
                kotlin.ResultKt.throwOnFailure(r7)
                goto L58
            L30:
                kotlin.ResultKt.throwOnFailure(r7)
                com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel r7 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.Loading
                r7.setDataState(r1)
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel r7 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.this
                com.novelah.page.read.commentAndErrorDialog.Repository r7 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.access$getRepository(r7)
                com.novelah.net.request.GetUserCorrectionRewardConfigReq r5 = new com.novelah.net.request.GetUserCorrectionRewardConfigReq
                r5.<init>()
                r6.L$0 = r1
                r6.L$1 = r1
                r6.label = r2
                java.lang.Object r7 = r7.getUserCorrectionRewardConfig(r5, r6)
                if (r7 != r0) goto L57
                goto L89
            L57:
                r2 = r1
            L58:
                r1.element = r7
                T r7 = r2.element
                com.novelah.net.response.GetUserCorrectionRewardConfigResp r7 = (com.novelah.net.response.GetUserCorrectionRewardConfigResp) r7
                if (r7 == 0) goto L6b
                com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel r7 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.this
                androidx.lifecycle.MutableLiveData r7 = r7.getVmUserCorrectionRewardConfigResp()
                T r1 = r2.element
                r7.setValue(r1)
            L6b:
                kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                r7.<init>()
                com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel r1 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.this
                com.novelah.page.read.commentAndErrorDialog.Repository r1 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.access$getRepository(r1)
                com.novelah.net.request.GetUserParagraphCorrectionListReq r2 = new com.novelah.net.request.GetUserParagraphCorrectionListReq
                java.lang.String r5 = r6.$paragraphId
                r2.<init>(r5, r3, r4, r3)
                r6.L$0 = r7
                r6.L$1 = r7
                r6.label = r4
                java.lang.Object r1 = r1.getUserParagraphCorrectionList(r2, r6)
                if (r1 != r0) goto L8a
            L89:
                return r0
            L8a:
                r0 = r7
                r7 = r1
                r1 = r0
            L8d:
                r0.element = r7
                T r7 = r1.element
                com.novelah.net.response.GetUserParagraphCorrectionListResp r7 = (com.novelah.net.response.GetUserParagraphCorrectionListResp) r7
                if (r7 == 0) goto Lbd
                com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel r7 = com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.this
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.ShowContent
                r7.setDataState(r0)
                T r0 = r1.element
                com.novelah.net.response.GetUserParagraphCorrectionListResp r0 = (com.novelah.net.response.GetUserParagraphCorrectionListResp) r0
                java.util.List r0 = r0.getCorrectionList()
                if (r0 == 0) goto Lb4
                boolean r2 = r0.isEmpty()
                if (r2 == 0) goto Lad
                r3 = r0
            Lad:
                if (r3 == 0) goto Lb4
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.Empty
                r7.setDataState(r0)
            Lb4:
                androidx.lifecycle.MutableLiveData r7 = r7.getVmUserParagraphCorrectionListResp()
                T r0 = r1.element
                r7.setValue(r0)
            Lbd:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$queryDetectionErrorCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$queryDetectionErrorCorrection$1", f = "ErrorRewardedVoteViewModel.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29331 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C29331(Continuation<? super C29331> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new C29331(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29331) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ErrorRewardedVoteViewModel.this.getRepository();
                QueryDetectionErrorCorrectionReq queryDetectionErrorCorrectionReq = new QueryDetectionErrorCorrectionReq();
                this.label = 1;
                if (repository.queryDetectionErrorCorrection(queryDetectionErrorCorrectionReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ErrorRewardedVoteViewModel.this.getVmCanSubmitNewErrorRewarded().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$saveUserVoteCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$saveUserVoteCorrection$1", f = "ErrorRewardedVoteViewModel.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $correctionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29351(String str, Continuation<? super C29351> continuation) {
            super(1, continuation);
            this.$correctionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new C29351(this.$correctionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29351) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ErrorRewardedVoteViewModel.this.getRepository();
                SaveUserVoteCorrectionReq saveUserVoteCorrectionReq = new SaveUserVoteCorrectionReq(this.$correctionId);
                this.label = 1;
                obj = repository.saveUserVoteCorrection(saveUserVoteCorrectionReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ErrorRewardedVoteViewModel.this.getVmVoteResponse().setValue((VoteResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$saveUserVoteOriginal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$saveUserVoteOriginal$1", f = "ErrorRewardedVoteViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29361 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $paragraphId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29361(String str, Continuation<? super C29361> continuation) {
            super(1, continuation);
            this.$paragraphId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new C29361(this.$paragraphId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29361) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ErrorRewardedVoteViewModel.this.getRepository();
                SaveUserVoteOriginalReq saveUserVoteOriginalReq = new SaveUserVoteOriginalReq(this.$paragraphId);
                this.label = 1;
                obj = repository.saveUserVoteOriginal(saveUserVoteOriginalReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ErrorRewardedVoteViewModel.this.getVmVoteResponse().setValue((VoteResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$getInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$getInfo$2", f = "ErrorRewardedVoteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new AnonymousClass2(continuation);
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
                ErrorRewardedVoteViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$queryDetectionErrorCorrection$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.commentAndErrorDialog.ErrorRewardedVoteViewModel$queryDetectionErrorCorrection$2", f = "ErrorRewardedVoteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29342 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29342(Continuation<? super C29342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ErrorRewardedVoteViewModel.this.new C29342(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29342) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ErrorRewardedVoteViewModel.this.getVmCanSubmitNewErrorRewarded().setValue(Boxing.boxBoolean(false));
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

    public final void getInfo(@NotNull String paragraphId) {
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        launch(new AnonymousClass1(paragraphId, null), new AnonymousClass2(null));
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmCanSubmitNewErrorRewarded() {
        return this.vmCanSubmitNewErrorRewarded;
    }

    @NotNull
    public final MutableLiveData<GetUserCorrectionRewardConfigResp> getVmUserCorrectionRewardConfigResp() {
        return this.vmUserCorrectionRewardConfigResp;
    }

    @NotNull
    public final MutableLiveData<GetUserParagraphCorrectionListResp> getVmUserParagraphCorrectionListResp() {
        return this.vmUserParagraphCorrectionListResp;
    }

    @NotNull
    public final MutableLiveData<VoteResponse> getVmVoteResponse() {
        return this.vmVoteResponse;
    }

    public final void queryDetectionErrorCorrection() {
        launch(new C29331(null), new C29342(null));
    }

    public final void saveUserVoteCorrection(@NotNull String correctionId) {
        Intrinsics.checkNotNullParameter(correctionId, "correctionId");
        BaseViewModel.launchWithLoading$default(this, new C29351(correctionId, null), null, 2, null);
    }

    public final void saveUserVoteOriginal(@NotNull String paragraphId) {
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        BaseViewModel.launchWithLoading$default(this, new C29361(paragraphId, null), null, 2, null);
    }
}
