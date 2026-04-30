package com.novelah.page.login.email;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.utils.MainConstant;
import com.novelah.net.request.EmailIsItRegisteredReq;
import com.novelah.net.request.EmailLoginReq;
import com.novelah.net.request.EmailRegisterByCheckCodeReq;
import com.novelah.net.request.EmailResetPasswordReq;
import com.novelah.net.request.EmailSentCheckCodeReq;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011J.\u0010!\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011J\u001e\u0010&\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u0011R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000f¨\u0006("}, d2 = {"Lcom/novelah/page/login/email/EmailVM;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "meRepository", "Lcom/novelah/page/login/email/EmailRepository;", "getMeRepository", "()Lcom/novelah/page/login/email/EmailRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "userInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/example/mvvm/baseNet/BaseResponse;", "Lcom/example/mvvm/baseNet/UserInfo;", "getUserInfo", "()Landroidx/lifecycle/MutableLiveData;", "codeResp", "", "getCodeResp", "emailRegisterResp", "", "getEmailRegisterResp", "emailResetPasswordResp", "getEmailResetPasswordResp", "loadStatusLiveData", "", "getLoadStatusLiveData", "emailLogin", "", "email", "password", "googlepushtoken", "sendVcode", "emailRegisterByCheckCode", "checkCode", MainConstant.GGC, "checkIsEmailRegister", "sendVcodeByFind", "emailResetPassword", "newPassword", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmailVM extends BaseViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.login.email.I11L
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EmailVM.meRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<BaseResponse<UserInfo>> userInfo = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<BaseResponse<String>> codeResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<BaseResponse<Object>> emailRegisterResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<BaseResponse<String>> emailResetPasswordResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> loadStatusLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$checkIsEmailRegister$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$checkIsEmailRegister$1", f = "EmailVM.kt", i = {0}, l = {79}, m = "invokeSuspend", n = {"u"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new AnonymousClass1(this.$email, continuation);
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
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(true));
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailIsItRegisteredReq emailIsItRegisteredReq = new EmailIsItRegisteredReq(this.$email);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objCheckIsEmailRegister = meRepository.checkIsEmailRegister(emailIsItRegisteredReq, this);
                if (objCheckIsEmailRegister == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objCheckIsEmailRegister;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            if (((BaseResponse) t2) != null) {
                EmailVM emailVM = EmailVM.this;
                String str = this.$email;
                if (((BaseResponse) t2).getCode() == 1000) {
                    emailVM.sendVcodeByFind(str);
                } else {
                    emailVM.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailLogin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailLogin$1", f = "EmailVM.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28231 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $googlepushtoken;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28231(String str, String str2, String str3, Continuation<? super C28231> continuation) {
            super(1, continuation);
            this.$email = str;
            this.$password = str2;
            this.$googlepushtoken = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new C28231(this.$email, this.$password, this.$googlepushtoken, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28231) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(true));
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailLoginReq emailLoginReq = new EmailLoginReq(this.$email, this.$password, this.$googlepushtoken);
                this.label = 1;
                obj = meRepository.emailLogin(emailLoginReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmailVM.this.getUserInfo().setValue((BaseResponse) obj);
            EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailRegisterByCheckCode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailRegisterByCheckCode$1", f = "EmailVM.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28251 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $checkCode;
        final /* synthetic */ String $email;
        final /* synthetic */ String $ggc;
        final /* synthetic */ String $googlepushtoken;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28251(String str, String str2, String str3, String str4, String str5, Continuation<? super C28251> continuation) {
            super(1, continuation);
            this.$email = str;
            this.$checkCode = str2;
            this.$password = str3;
            this.$ggc = str4;
            this.$googlepushtoken = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new C28251(this.$email, this.$checkCode, this.$password, this.$ggc, this.$googlepushtoken, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28251) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(true));
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailRegisterByCheckCodeReq emailRegisterByCheckCodeReq = new EmailRegisterByCheckCodeReq(this.$email, this.$checkCode, this.$password, this.$ggc, this.$googlepushtoken);
                this.label = 1;
                obj = meRepository.emailRegisterByCheckCode(emailRegisterByCheckCodeReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmailVM.this.getEmailRegisterResp().setValue((BaseResponse) obj);
            EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailResetPassword$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailResetPassword$1", f = "EmailVM.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28271 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $checkCode;
        final /* synthetic */ String $email;
        final /* synthetic */ String $newPassword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28271(String str, String str2, String str3, Continuation<? super C28271> continuation) {
            super(1, continuation);
            this.$email = str;
            this.$checkCode = str2;
            this.$newPassword = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new C28271(this.$email, this.$checkCode, this.$newPassword, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28271) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailResetPasswordReq emailResetPasswordReq = new EmailResetPasswordReq(this.$email, this.$checkCode, this.$newPassword);
                this.label = 1;
                obj = meRepository.emailResetPassword(emailResetPasswordReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmailVM.this.getEmailResetPasswordResp().setValue((BaseResponse) obj);
            EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$sendVcode$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$sendVcode$1", f = "EmailVM.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28291 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28291(String str, Continuation<? super C28291> continuation) {
            super(1, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new C28291(this.$email, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28291) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(true));
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailSentCheckCodeReq emailSentCheckCodeReq = new EmailSentCheckCodeReq(this.$email, 1);
                this.label = 1;
                obj = meRepository.sendVcode(emailSentCheckCodeReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmailVM.this.getCodeResp().setValue((BaseResponse) obj);
            EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$sendVcodeByFind$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$sendVcodeByFind$1", f = "EmailVM.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28311 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28311(String str, Continuation<? super C28311> continuation) {
            super(1, continuation);
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return EmailVM.this.new C28311(this.$email, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28311) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                EmailRepository meRepository = EmailVM.this.getMeRepository();
                EmailSentCheckCodeReq emailSentCheckCodeReq = new EmailSentCheckCodeReq(this.$email, 2);
                this.label = 1;
                obj = meRepository.sendVcode(emailSentCheckCodeReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EmailVM.this.getCodeResp().setValue((BaseResponse) obj);
            EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$checkIsEmailRegister$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$checkIsEmailRegister$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new AnonymousClass2(continuation);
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
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailLogin$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailLogin$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28242 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28242(Continuation<? super C28242> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new C28242(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28242) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailRegisterByCheckCode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailRegisterByCheckCode$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28262 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28262(Continuation<? super C28262> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new C28262(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28262) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$emailResetPassword$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$emailResetPassword$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28282 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28282(Continuation<? super C28282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new C28282(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28282) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$sendVcode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$sendVcode$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28302 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28302(Continuation<? super C28302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new C28302(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28302) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.login.email.EmailVM$sendVcodeByFind$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.login.email.EmailVM$sendVcodeByFind$2", f = "EmailVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28322 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28322(Continuation<? super C28322> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EmailVM.this.new C28322(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28322) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmailVM.this.getLoadStatusLiveData().setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EmailRepository getMeRepository() {
        return (EmailRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmailRepository meRepository_delegate$lambda$0() {
        return new EmailRepository();
    }

    public final void checkIsEmailRegister(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        launch(new AnonymousClass1(email, null), new AnonymousClass2(null));
    }

    public final void emailLogin(@NotNull String email, @NotNull String password, @NotNull String googlepushtoken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(googlepushtoken, "googlepushtoken");
        launch(new C28231(email, password, googlepushtoken, null), new C28242(null));
    }

    public final void emailRegisterByCheckCode(@NotNull String email, @NotNull String checkCode, @NotNull String password, @NotNull String ggc, @NotNull String googlepushtoken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(checkCode, "checkCode");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(ggc, "ggc");
        Intrinsics.checkNotNullParameter(googlepushtoken, "googlepushtoken");
        launch(new C28251(email, checkCode, password, ggc, googlepushtoken, null), new C28262(null));
    }

    public final void emailResetPassword(@NotNull String email, @NotNull String checkCode, @NotNull String newPassword) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(checkCode, "checkCode");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        launch(new C28271(email, checkCode, newPassword, null), new C28282(null));
    }

    @NotNull
    public final MutableLiveData<BaseResponse<String>> getCodeResp() {
        return this.codeResp;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<Object>> getEmailRegisterResp() {
        return this.emailRegisterResp;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<String>> getEmailResetPasswordResp() {
        return this.emailResetPasswordResp;
    }

    @NotNull
    public final MutableLiveData<Boolean> getLoadStatusLiveData() {
        return this.loadStatusLiveData;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<UserInfo>> getUserInfo() {
        return this.userInfo;
    }

    public final void sendVcode(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        launch(new C28291(email, null), new C28302(null));
    }

    public final void sendVcodeByFind(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        launch(new C28311(email, null), new C28322(null));
    }
}
