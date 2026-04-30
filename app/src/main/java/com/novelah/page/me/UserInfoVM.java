package com.novelah.page.me;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.facebook.AccessToken;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.novelah.net.request.EditUserPhotoOSSReq;
import com.novelah.net.request.EditUserinfoDetailedReq;
import com.novelah.net.request.FacebookGoogleBindleReq;
import com.novelah.net.request.GetMyInfo;
import com.novelah.net.response.EditUserPhotoOSSResp;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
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
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/novelah/page/me/UserInfoVM;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "", "getUserInfo", "Landroid/content/Context;", AdminPermission.CONTEXT, "googleBindle", "(Landroid/content/Context;)V", "Lcom/novelah/page/login/facebook/ILil;", "user", "facebookBindle", "(Lcom/novelah/page/login/facebook/ILil;)V", "", "sex", "birthday", "editUserInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "imgUrl", "editUserPhotoOSS", "(Ljava/lang/String;)V", "Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/example/mvvm/baseNet/UserInfo;", "vmUserInfo", "Landroidx/lifecycle/MutableLiveData;", "getVmUserInfo", "()Landroidx/lifecycle/MutableLiveData;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserInfoVM extends BaseViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.ill1LI1l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UserInfoVM.meRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<UserInfo> vmUserInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoVM$editUserInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoVM$editUserInfo$1", f = "UserInfoVM.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $birthday;
        final /* synthetic */ String $sex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$sex = str;
            this.$birthday = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UserInfoVM.this.new AnonymousClass1(this.$sex, this.$birthday, continuation);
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
                MeRepository meRepository = UserInfoVM.this.getMeRepository();
                EditUserinfoDetailedReq editUserinfoDetailedReq = new EditUserinfoDetailedReq(this.$sex, this.$birthday);
                this.label = 1;
                obj = meRepository.editUserInfo(editUserinfoDetailedReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((BaseResponse) obj).getCode() == 1000) {
                if (this.$sex != null) {
                    UserInfo value = UserInfoVM.this.getVmUserInfo().getValue();
                    if (value != null) {
                        value.setSex(this.$sex);
                    }
                    UserInfoVM.this.getVmUserInfo().postValue(UserInfoVM.this.getVmUserInfo().getValue());
                } else if (this.$birthday != null) {
                    UserInfo value2 = UserInfoVM.this.getVmUserInfo().getValue();
                    if (value2 != null) {
                        value2.setBirthday(this.$birthday);
                    }
                    UserInfoVM.this.getVmUserInfo().postValue(UserInfoVM.this.getVmUserInfo().getValue());
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoVM$editUserPhotoOSS$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoVM$editUserPhotoOSS$1", f = "UserInfoVM.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nUserInfoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoVM.kt\ncom/novelah/page/me/UserInfoVM$editUserPhotoOSS$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,163:1\n10#2,2:164\n*S KotlinDebug\n*F\n+ 1 UserInfoVM.kt\ncom/novelah/page/me/UserInfoVM$editUserPhotoOSS$1\n*L\n156#1:164,2\n*E\n"})
    public static final class C28531 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $imgUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28531(String str, Continuation<? super C28531> continuation) {
            super(1, continuation);
            this.$imgUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UserInfoVM.this.new C28531(this.$imgUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28531) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = UserInfoVM.this.getMeRepository();
                EditUserPhotoOSSReq editUserPhotoOSSReq = new EditUserPhotoOSSReq(this.$imgUrl);
                this.label = 1;
                obj = meRepository.editUserPhotoOSS(editUserPhotoOSSReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            EditUserPhotoOSSResp editUserPhotoOSSResp = (EditUserPhotoOSSResp) obj;
            UserInfo value = UserInfoVM.this.getVmUserInfo().getValue();
            if (value != null) {
                value.setPhoto(editUserPhotoOSSResp.getNewimgurl());
            }
            UserInfoVM.this.getVmUserInfo().postValue(UserInfoVM.this.getVmUserInfo().getValue());
            String loadingState = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoVM$facebookBindle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoVM$facebookBindle$1", f = "UserInfoVM.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28541 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $OpenId;
        final /* synthetic */ String $authtype;
        final /* synthetic */ String $nickname;
        final /* synthetic */ String $photo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28541(String str, String str2, String str3, String str4, Continuation<? super C28541> continuation) {
            super(1, continuation);
            this.$OpenId = str;
            this.$photo = str2;
            this.$nickname = str3;
            this.$authtype = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UserInfoVM.this.new C28541(this.$OpenId, this.$photo, this.$nickname, this.$authtype, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28541) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = UserInfoVM.this.getMeRepository();
                String str = this.$OpenId;
                String str2 = this.$photo;
                String str3 = this.$nickname;
                Intrinsics.checkNotNull(str3);
                FacebookGoogleBindleReq facebookGoogleBindleReq = new FacebookGoogleBindleReq(str, str2, str3, this.$authtype);
                this.label = 1;
                obj = meRepository.facebookGoogleBindle(facebookGoogleBindleReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (((BaseResponse) obj).getCode() == 1000) {
                UserInfo value = UserInfoVM.this.getVmUserInfo().getValue();
                if (value != null) {
                    value.setFacebookopenid(this.$OpenId);
                }
                UserInfo value2 = UserInfoVM.this.getVmUserInfo().getValue();
                if (value2 != null) {
                    value2.setFacebookname(this.$nickname);
                }
                UserInfoVM.this.getVmUserInfo().postValue(UserInfoVM.this.getVmUserInfo().getValue());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoVM$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoVM$getUserInfo$1", f = "UserInfoVM.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28551 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28551(Continuation<? super C28551> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UserInfoVM.this.new C28551(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28551) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = UserInfoVM.this.getMeRepository();
                GetMyInfo getMyInfo = new GetMyInfo();
                this.label = 1;
                obj = meRepository.getMyInfo(getMyInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            UserInfoVM.this.getVmUserInfo().setValue((UserInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoVM$editUserPhotoOSS$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoVM$editUserPhotoOSS$2", f = "UserInfoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nUserInfoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoVM.kt\ncom/novelah/page/me/UserInfoVM$editUserPhotoOSS$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,163:1\n10#2,2:164\n*S KotlinDebug\n*F\n+ 1 UserInfoVM.kt\ncom/novelah/page/me/UserInfoVM$editUserPhotoOSS$2\n*L\n158#1:164,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeRepository getMeRepository() {
        return (MeRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r13v7, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
    public static final Unit googleBindle$lambda$1(UserInfoVM userInfoVM, Context context, p018Il1Ll1.ILil iLil) throws Throwable {
        Intent intent = iLil.f21723IL1Iii;
        if (intent == null) {
            ILLIi.ILil(context, R$string.failed_login_information);
        } else if (iLil.IL1Iii()) {
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            Intrinsics.checkNotNullExpressionValue(signedInAccountFromIntent, "getSignedInAccountFromIntent(...)");
            try {
                GoogleSignInAccount result = signedInAccountFromIntent.getResult(ApiException.class);
                if (result != null) {
                    String id = result.getId();
                    result.getIdToken();
                    Uri photoUrl = result.getPhotoUrl() != null ? result.getPhotoUrl() : null;
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "";
                    if ((photoUrl != null ? photoUrl.toString() : null) != null) {
                        objectRef.element = photoUrl.toString();
                    }
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = "";
                    if (result.getFamilyName() != null && result.getGivenName() != null) {
                        objectRef2.element = result.getFamilyName() + result.getGivenName();
                    }
                    if (id == null || id.length() == 0) {
                        ILLIi.ILil(context, R$string.failed_login_information);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        BaseViewModel.launch$default(userInfoVM, new UserInfoVM$googleBindle$1$1(userInfoVM, id, objectRef, objectRef2, "google", null), null, 2, null);
                    }
                } else {
                    ILLIi.ILil(context, R$string.failed_login_information);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (ApiException unused) {
                ILLIi.ILil(context, R$string.failed_login_information);
                Unit unit3 = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$0() {
        return new MeRepository();
    }

    public final void editUserInfo(@Nullable String sex, @Nullable String birthday) {
        BaseViewModel.launch$default(this, new AnonymousClass1(sex, birthday, null), null, 2, null);
    }

    public final void editUserPhotoOSS(@NotNull String imgUrl) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        launch(new C28531(imgUrl, null), new AnonymousClass2(null));
    }

    public final void facebookBindle(@NotNull com.novelah.page.login.facebook.ILil user) {
        String string;
        Intrinsics.checkNotNullParameter(user, "user");
        String strILil = user.ILil();
        Uri uriM7704IL = user.m7704IL();
        if (uriM7704IL == null || (string = uriM7704IL.toString()) == null) {
            string = "";
        }
        String str = string;
        String strI1I = user.I1I();
        if (strILil == null || strILil.length() == 0) {
            return;
        }
        BaseViewModel.launch$default(this, new C28541(strILil, str, strI1I, AccessToken.DEFAULT_GRAPH_DOMAIN, null), null, 2, null);
    }

    public final void getUserInfo() {
        BaseViewModel.launch$default(this, new C28551(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<UserInfo> getVmUserInfo() {
        return this.vmUserInfo;
    }

    public final void googleBindle(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(context.getString(R$string.server_client_id)).requestEmail().build();
        Intrinsics.checkNotNullExpressionValue(googleSignInOptionsBuild, "build(...)");
        GoogleSignInClient client = GoogleSignIn.getClient(context, googleSignInOptionsBuild);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        client.signOut();
        Intent signInIntent = client.getSignInIntent();
        Intrinsics.checkNotNullExpressionValue(signInIntent, "getSignInIntent(...)");
        Observable observableIL1Iii = p018Il1Ll1.I1I.ILil(context).IL1Iii(signInIntent);
        final Function1 function1 = new Function1() { // from class: com.novelah.page.me.l1Lll
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserInfoVM.googleBindle$lambda$1(this.f8965ill, context, (p018Il1Ll1.ILil) obj);
            }
        };
        observableIL1Iii.subscribe(new Consumer() { // from class: com.novelah.page.me.I1IILIIL
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                function1.invoke(obj);
            }
        });
    }
}
