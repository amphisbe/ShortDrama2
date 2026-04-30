package com.novelah.page.read.errorRewarded;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.novelah.net.request.GetUserCorrectionRewardConfigReq;
import com.novelah.net.request.SaveUserParagraphCorrectionReq;
import com.novelah.net.response.GetUserCorrectionRewardConfigResp;
import com.novelah.page.read.commentAndErrorDialog.Repository;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J.\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/novelah/page/read/errorRewarded/ErrorRewardedViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "repository", "Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "getRepository", "()Lcom/novelah/page/read/commentAndErrorDialog/Repository;", "repository$delegate", "Lkotlin/Lazy;", "vmUserCorrectionRewardConfigResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/GetUserCorrectionRewardConfigResp;", "getVmUserCorrectionRewardConfigResp", "()Landroidx/lifecycle/MutableLiveData;", "vmSubmitState", "", "getVmSubmitState", "setVmSubmitState", "(Landroidx/lifecycle/MutableLiveData;)V", "getInfo", "", "saveUserParagraphCorrection", "novelId", "", "chapterId", "paragraphId", "paragraphNo", "changedParagraphContent", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorRewardedViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.read.errorRewarded.I丨iL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ErrorRewardedViewModel.repository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<GetUserCorrectionRewardConfigResp> vmUserCorrectionRewardConfigResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<Boolean> vmSubmitState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$getInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$getInfo$1", f = "ErrorRewardedViewModel.kt", i = {0}, l = {25}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedViewModel.this.new AnonymousClass1(continuation);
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
                Repository repository = ErrorRewardedViewModel.this.getRepository();
                GetUserCorrectionRewardConfigReq getUserCorrectionRewardConfigReq = new GetUserCorrectionRewardConfigReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object userCorrectionRewardConfig = repository.getUserCorrectionRewardConfig(getUserCorrectionRewardConfigReq, this);
                if (userCorrectionRewardConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = userCorrectionRewardConfig;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetUserCorrectionRewardConfigResp) objectRef2.element) != null) {
                ErrorRewardedViewModel.this.getVmUserCorrectionRewardConfigResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$saveUserParagraphCorrection$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$saveUserParagraphCorrection$1", f = "ErrorRewardedViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29561 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $changedParagraphContent;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ String $novelId;
        final /* synthetic */ String $paragraphId;
        final /* synthetic */ String $paragraphNo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29561(String str, String str2, String str3, String str4, String str5, Continuation<? super C29561> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$chapterId = str2;
            this.$paragraphId = str3;
            this.$paragraphNo = str4;
            this.$changedParagraphContent = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ErrorRewardedViewModel.this.new C29561(this.$novelId, this.$chapterId, this.$paragraphId, this.$paragraphNo, this.$changedParagraphContent, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29561) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                Repository repository = ErrorRewardedViewModel.this.getRepository();
                SaveUserParagraphCorrectionReq saveUserParagraphCorrectionReq = new SaveUserParagraphCorrectionReq(this.$novelId, this.$chapterId, this.$paragraphId, this.$paragraphNo, this.$changedParagraphContent);
                this.label = 1;
                if (repository.saveUserParagraphCorrection(saveUserParagraphCorrectionReq, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ErrorRewardedViewModel.this.getVmSubmitState().setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$saveUserParagraphCorrection$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.read.errorRewarded.ErrorRewardedViewModel$saveUserParagraphCorrection$2", f = "ErrorRewardedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ErrorRewardedViewModel.this.new AnonymousClass2(continuation);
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
                ErrorRewardedViewModel.this.getVmSubmitState().setValue(Boxing.boxBoolean(false));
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

    public final void getInfo() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmSubmitState() {
        return this.vmSubmitState;
    }

    @NotNull
    public final MutableLiveData<GetUserCorrectionRewardConfigResp> getVmUserCorrectionRewardConfigResp() {
        return this.vmUserCorrectionRewardConfigResp;
    }

    public final void saveUserParagraphCorrection(@NotNull String novelId, @NotNull String chapterId, @NotNull String paragraphId, @NotNull String paragraphNo, @NotNull String changedParagraphContent) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(paragraphId, "paragraphId");
        Intrinsics.checkNotNullParameter(paragraphNo, "paragraphNo");
        Intrinsics.checkNotNullParameter(changedParagraphContent, "changedParagraphContent");
        launchWithLoading(new C29561(novelId, chapterId, paragraphId, paragraphNo, changedParagraphContent, null), new AnonymousClass2(null));
    }

    public final void setVmSubmitState(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmSubmitState = mutableLiveData;
    }
}
