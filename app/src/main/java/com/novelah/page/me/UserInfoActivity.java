package com.novelah.page.me;

import LlIILI.IL1Iii;
import LliLiLl.lIiI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.luck.picture.lib.entity.LocalMedia;
import com.novelah.App;
import com.novelah.dialog.RequestPolicyDialog;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.login.facebook.IL1Iii;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityUserInfoLayoutBinding;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.util.LoginUtil;
import com.novelah.util.iILLL1;
import com.novelah.widget.dialog.IsPublicSexDialog;
import com.novelah.widget.dialog.SelectPhotoDialog;
import com.novelah.widget.dialog.SexSelectDialog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p026I1L.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001DB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J!\u0010\r\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u00072\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0014¢\u0006\u0004\b#\u0010\u0006J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0014¢\u0006\u0004\b%\u0010&J)\u0010+\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0014¢\u0006\u0004\b1\u0010\u0006R\u0018\u00102\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010@\u001a\u0010\u0012\f\u0012\n ?*\u0004\u0018\u00010)0)0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u0010\u0012\f\u0012\n ?*\u0004\u0018\u00010B0B0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010A¨\u0006E"}, d2 = {"Lcom/novelah/page/me/UserInfoActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/me/UserInfoVM;", "Lcom/novelah/storyon/databinding/ActivityUserInfoLayoutBinding;", "Lcom/novelah/page/login/facebook/IL1Iii$ILil;", "<init>", "()V", "", "showActionSheetDialog", "Landroid/app/Activity;", "activity", "Landroid/widget/TextView;", "tv", "showDatePickerDialog", "(Landroid/app/Activity;Landroid/widget/TextView;)V", "", "type", "showIsPublicDialog", "(I)V", "", "sex", "editUserSex", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/luck/picture/lib/entity/LocalMedia;", "result", "upLoadPhoto", "(Ljava/util/ArrayList;)V", "Landroid/net/Uri;", "upLoadPhotoFromUri", "(Landroid/net/Uri;)V", "getLayoutRes", "()I", "initView", "initData", "observe", "Ljava/lang/Class;", "getViewModelClass", "()Ljava/lang/Class;", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/novelah/page/login/facebook/ILil;", "user", "onCompleted", "(Lcom/novelah/page/login/facebook/ILil;)V", "onDestroy", "localUri", "Landroid/net/Uri;", "Lcom/facebook/CallbackManager;", "mCallbackManager", "Lcom/facebook/CallbackManager;", "Lcom/example/mvvm/baseNet/UserInfo;", "mUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "getMUserInfo", "()Lcom/example/mvvm/baseNet/UserInfo;", "setMUserInfo", "(Lcom/example/mvvm/baseNet/UserInfo;)V", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "cropMedia", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "pickMedia", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoActivity.kt\ncom/novelah/page/me/UserInfoActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,604:1\n1#2:605\n10#3,2:606\n*S KotlinDebug\n*F\n+ 1 UserInfoActivity.kt\ncom/novelah/page/me/UserInfoActivity\n*L\n432#1:606,2\n*E\n"})
public final class UserInfoActivity extends BaseViewModelActivity<UserInfoVM, ActivityUserInfoLayoutBinding> implements IL1Iii.ILil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ActivityResultLauncher<Intent> cropMedia;

    @Nullable
    private Uri localUri;

    @Nullable
    private CallbackManager mCallbackManager;

    @Nullable
    private UserInfo mUserInfo;

    @NotNull
    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/page/me/UserInfoActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "getIntent", "Landroid/content/Intent;", "userInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) UserInfoActivity.class));
        }

        private Companion() {
        }

        @NotNull
        public final Intent getIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) UserInfoActivity.class);
        }

        public final void open(@NotNull Context context, @NotNull UserInfo userInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intent intent = new Intent(context, (Class<?>) UserInfoActivity.class);
            intent.putExtra("UserInfo", userInfo);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.UserInfoActivity$upLoadPhotoFromUri$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.UserInfoActivity$upLoadPhotoFromUri$1", f = "UserInfoActivity.kt", i = {}, l = {584}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $result;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.me.UserInfoActivity$upLoadPhotoFromUri$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.me.UserInfoActivity$upLoadPhotoFromUri$1$1", f = "UserInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Uri $result;
            int label;
            final /* synthetic */ UserInfoActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06421(Uri uri, UserInfoActivity userInfoActivity, Continuation<? super C06421> continuation) {
                super(2, continuation);
                this.$result = uri;
                this.this$0 = userInfoActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06421(this.$result, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Uri uri = this.$result;
                    if (uri != null) {
                        UserInfoActivity userInfoActivity = this.this$0;
                        String strM8537IL = iILLL1.m8537IL(userInfoActivity, uri);
                        if (strM8537IL != null && strM8537IL.length() != 0) {
                            UserInfoActivity.access$getMViewModel(userInfoActivity).editUserPhotoOSS(((Object) "data:image/jpg;base64,") + strM8537IL);
                        } else {
                            ILLIi.ILil(userInfoActivity, R$string.photo_is_incorrect);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserInfoActivity.this.new AnonymousClass1(this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                UserInfoActivity.this.showLoading();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06421 c06421 = new C06421(this.$result, UserInfoActivity.this, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06421, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10$lambda$9(UserInfoActivity userInfoActivity, View view, int i) {
        if (i == 1 || i == 2) {
            userInfoActivity.showIsPublicDialog(i);
        } else {
            userInfoActivity.editUserSex("0");
        }
    }

    public static void safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(ComponentActivity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActionSheetDialog$lambda$17(final UserInfoActivity userInfoActivity, View view, int i) {
        if (i == 1) {
            App.INSTANCE.setTempIgnoreSplashAD(true);
            p159liIlil.iILLL1.IL1Iii(userInfoActivity).I1I(IL.I1I()).ILil(new iIiII.ILil()).IL1Iii(new iIiII.IL1Iii()).forResult(new lIiI() { // from class: com.novelah.page.me.UserInfoActivity$showActionSheetDialog$1$1
                @Override // LliLiLl.lIiI
                public void onCancel() {
                    ILLIi.ILil(this.this$0, 2131951815);
                }

                @Override // LliLiLl.lIiI
                public void onResult(ArrayList<LocalMedia> result) {
                    this.this$0.upLoadPhoto(result);
                }
            });
        } else {
            App.INSTANCE.setTempIgnoreSplashAD(true);
            userInfoActivity.pickMedia.launch(PickVisualMediaRequestKt.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE));
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_user_info_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$15(UserInfoActivity userInfoActivity, View view) {
        H5Activity.Companion companion = H5Activity.INSTANCE;
        String strILil = AbstractC0675.ILil(MainConstant.UN_REGISTER);
        UserInfo userInfo = userInfoActivity.mUserInfo;
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(userInfoActivity, companion.getIntent(userInfoActivity, strILil + "nickName=" + (userInfo != null ? userInfo.getNickname() : null) + "&"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$16(UserInfoActivity userInfoActivity, View view) {
        LoginUtil.INSTANCE.logout(userInfoActivity);
        userInfoActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kotlin.Unit observe$lambda$21$lambda$20(com.novelah.page.me.UserInfoActivity r11, com.example.mvvm.baseNet.UserInfo r12) {
        /*
            Method dump skipped, instruction units count: 1126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.me.UserInfoActivity.observe$lambda$21$lambda$20(com.novelah.page.me.UserInfoActivity, com.example.mvvm.baseNet.UserInfo):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickMedia$lambda$4(UserInfoActivity userInfoActivity, Uri uri) {
        if (uri == null) {
            LogUtil.INSTANCE.e("PhotoPicker", "No media selected");
            return;
        }
        userInfoActivity.localUri = uri;
        try {
            userInfoActivity.cropMedia.launch(com.yalantis.ucrop.IL1Iii.m9176L11I(uri, Uri.fromFile(new File(userInfoActivity.getCacheDir(), "cropped_image"))).m9181lIiI(iIiII.ILil.ILil(userInfoActivity)).ILil(userInfoActivity));
        } catch (Exception unused) {
            userInfoActivity.upLoadPhotoFromUri(uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showActionSheetDialog() {
        new IL1Iii.C0067IL1Iii(this).ILil(new SelectPhotoDialog(this, new p183lll.I1I() { // from class: com.novelah.page.me.l丨liiI1
            @Override // p183lll.I1I
            public final void IL1Iii(View view, int i) {
                UserInfoActivity.showActionSheetDialog$lambda$17(this.f27900IL1Iii, view, i);
            }
        })).show();
    }

    private final void showDatePickerDialog(Activity activity, final TextView tv2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        Calendar calendar3 = Calendar.getInstance();
        UserInfo userInfo = this.mUserInfo;
        if (userInfo != null) {
            Intrinsics.checkNotNull(userInfo);
            if (TextUtils.isEmpty(userInfo.getBirthday())) {
                calendar.set(1995, 5, 6);
            } else {
                UserInfo userInfo2 = this.mUserInfo;
                Intrinsics.checkNotNull(userInfo2);
                String birthday = userInfo2.getBirthday();
                List listSplit$default = birthday != null ? StringsKt.split$default((CharSequence) birthday, new String[]{"-"}, false, 0, 6, (Object) null) : null;
                if (listSplit$default == null || listSplit$default.size() < 3) {
                    calendar.set(1995, 5, 6);
                } else {
                    try {
                        Integer numValueOf = Integer.valueOf((String) listSplit$default.get(0));
                        Intrinsics.checkNotNullExpressionValue(numValueOf, "valueOf(...)");
                        int iIntValue = numValueOf.intValue();
                        int iIntValue2 = Integer.valueOf((String) listSplit$default.get(1)).intValue() - 1 > 0 ? Integer.valueOf((String) listSplit$default.get(1)).intValue() - 1 : 0;
                        Integer numValueOf2 = Integer.valueOf((String) listSplit$default.get(2));
                        Intrinsics.checkNotNullExpressionValue(numValueOf2, "valueOf(...)");
                        calendar.set(iIntValue, iIntValue2, numValueOf2.intValue());
                    } catch (Exception unused) {
                        calendar.set(1995, 5, 6);
                    }
                }
            }
        } else {
            calendar.set(1995, 5, 6);
        }
        calendar2.set(1900, 0, 1);
        new p261l.ILil(activity, new p080LlLLL.I1I() { // from class: com.novelah.page.me.i1
            @Override // p080LlLLL.I1I
            public final void IL1Iii(Date date, View view) {
                UserInfoActivity.showDatePickerDialog$lambda$23(tv2, this, date, view);
            }
        }).Ilil(getString(2131951815)).m16948IL(ContextCompat.getColor(this, 2131100012)).m16951L11I(15).ILL(getString(R$string.ok_finsh)).m16955il(ContextCompat.getColor(this, 2131099875)).m16950Ll1(20).m16953lIiI(getString(R$string.select_date)).m16952iILLL1(false).I1I(true).m16954lLi1LL(calendar).m16949IiL(calendar2, calendar3).ILil(false).IL1Iii().iIlLiL();
    }

    private final void showIsPublicDialog(int type) {
        new IL1Iii.C0067IL1Iii(this).ILil(new IsPublicSexDialog(this, new p183lll.I1I() { // from class: com.novelah.page.me.LI丨l
            @Override // p183lll.I1I
            public final void IL1Iii(View view, int i) {
                UserInfoActivity.showIsPublicDialog$lambda$24(this.f27895IL1Iii, view, i);
            }
        }, type)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upLoadPhoto(ArrayList<LocalMedia> result) {
        if (result == null || result.size() <= 0) {
            return;
        }
        LocalMedia localMedia = result.get(0);
        String strM7229iILLL1 = localMedia != null ? localMedia.m7229iILLL1() : null;
        if (strM7229iILLL1 == null || strM7229iILLL1.length() == 0) {
            ILLIi.ILil(this, R$string.photo_is_incorrect);
            return;
        }
        if (!Intrinsics.areEqual(BrandSafetyUtils.a, com.novelah.util.iIlLiL.ILil(strM7229iILLL1)) && !Intrinsics.areEqual(".png", com.novelah.util.iIlLiL.ILil(strM7229iILLL1))) {
            ILLIi.ILil(this, R$string.jpg_or_png);
            return;
        }
        String str = Intrinsics.areEqual(BrandSafetyUtils.a, com.novelah.util.iIlLiL.ILil(strM7229iILLL1)) ? "data:image/jpg;base64," : null;
        if (Intrinsics.areEqual(".png", com.novelah.util.iIlLiL.ILil(strM7229iILLL1))) {
            str = "data:image/png;base64,";
        }
        if (strM7229iILLL1 == null || strM7229iILLL1.length() == 0) {
            ILLIi.ILil(this, R$string.photo_is_incorrect);
            return;
        }
        String strI1I = iILLL1.I1I(strM7229iILLL1);
        if (strI1I == null || strI1I.length() == 0) {
            ILLIi.ILil(this, R$string.photo_is_incorrect);
            return;
        }
        getMViewModel().editUserPhotoOSS(((Object) str) + strI1I);
    }

    @Nullable
    public final UserInfo getMUserInfo() {
        return this.mUserInfo;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<UserInfoVM> getViewModelClass() {
        return UserInfoVM.class;
    }

    @Override // com.novelah.page.login.facebook.IL1Iii.ILil
    public void onCompleted(@Nullable com.novelah.page.login.facebook.ILil user) {
        if (user != null) {
            getMViewModel().facebookBindle(user);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, String.class).I1I("");
        super.onDestroy();
        this.cropMedia.unregister();
        this.pickMedia.unregister();
    }

    public final void setMUserInfo(@Nullable UserInfo userInfo) {
        this.mUserInfo = userInfo;
    }

    public UserInfoActivity() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.novelah.page.me.l丨丨i11
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                UserInfoActivity.cropMedia$lambda$3(this.f27901IL1Iii, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.cropMedia = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.novelah.page.me.iIilII1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                UserInfoActivity.pickMedia$lambda$4(this.f27898IL1Iii, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.pickMedia = activityResultLauncherRegisterForActivityResult2;
    }

    public static final /* synthetic */ UserInfoVM access$getMViewModel(UserInfoActivity userInfoActivity) {
        return userInfoActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cropMedia$lambda$3(UserInfoActivity userInfoActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            if (data != null) {
                userInfoActivity.upLoadPhotoFromUri(com.yalantis.ucrop.IL1Iii.I1I(data));
                return;
            }
            Uri uri = userInfoActivity.localUri;
            if (uri != null) {
                userInfoActivity.upLoadPhotoFromUri(uri);
            }
        }
    }

    private final void editUserSex(String sex) {
        getMViewModel().editUserInfo(sex, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(final UserInfoActivity userInfoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        new IL1Iii.C0067IL1Iii(userInfoActivity).ILil(new SexSelectDialog(userInfoActivity, new p183lll.I1I() { // from class: com.novelah.page.me.ILL丨Ii
            @Override // p183lll.I1I
            public final void IL1Iii(View view2, int i) {
                UserInfoActivity.initView$lambda$10$lambda$9(this.f27893IL1Iii, view2, i);
            }
        })).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$11(UserInfoActivity userInfoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        TextView tvBirthday = ((ActivityUserInfoLayoutBinding) userInfoActivity.getBinding()).f28360I1IILIIL;
        Intrinsics.checkNotNullExpressionValue(tvBirthday, "tvBirthday");
        userInfoActivity.showDatePickerDialog(userInfoActivity, tvBirthday);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$12(UserInfoActivity userInfoActivity, View view) {
        UserInfo userInfo;
        if (!AbstractC3169il.I1I(view.getId()) && (userInfo = userInfoActivity.mUserInfo) != null) {
            Intrinsics.checkNotNull(userInfo);
            String modifyCountryUrl = userInfo.getModifyCountryUrl();
            if (modifyCountryUrl != null && modifyCountryUrl.length() != 0) {
                H5Activity.Companion companion = H5Activity.INSTANCE;
                UserInfo userInfo2 = userInfoActivity.mUserInfo;
                Intrinsics.checkNotNull(userInfo2);
                String modifyCountryUrl2 = userInfo2.getModifyCountryUrl();
                Intrinsics.checkNotNull(modifyCountryUrl2);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(userInfoActivity, companion.getIntent(userInfoActivity, modifyCountryUrl2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$13(UserInfoActivity userInfoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        UserInfo userInfo = userInfoActivity.mUserInfo;
        if (userInfo != null) {
            Intrinsics.checkNotNull(userInfo);
            String googleopenid = userInfo.getGoogleopenid();
            if (googleopenid != null && googleopenid.length() != 0) {
                return;
            }
        }
        userInfoActivity.getMViewModel().googleBindle(userInfoActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$14(final UserInfoActivity userInfoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        UserInfo userInfo = userInfoActivity.mUserInfo;
        if (userInfo != null) {
            Intrinsics.checkNotNull(userInfo);
            String facebookopenid = userInfo.getFacebookopenid();
            if (facebookopenid != null && facebookopenid.length() != 0) {
                return;
            }
        }
        userInfoActivity.mCallbackManager = CallbackManager.Factory.create();
        LoginManager companion = LoginManager.INSTANCE.getInstance();
        companion.registerCallback(userInfoActivity.mCallbackManager, new FacebookCallback<LoginResult>() { // from class: com.novelah.page.me.UserInfoActivity$initView$8$1
            @Override // com.facebook.FacebookCallback
            public void onCancel() {
            }

            @Override // com.facebook.FacebookCallback
            public void onError(FacebookException error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.facebook.FacebookCallback
            public void onSuccess(LoginResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                com.novelah.page.login.facebook.I1I.IL1Iii(new com.novelah.page.login.facebook.IL1Iii(this.this$0).I1I());
            }
        });
        companion.logInWithReadPermissions(userInfoActivity, Arrays.asList("public_profile"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(UserInfoActivity userInfoActivity, View view) {
        GetMyPageMenuItemBean getMyPageMenuItemBeanI1I;
        if (!AbstractC3169il.I1I(view.getId()) && (getMyPageMenuItemBeanI1I = AbstractC0675.I1I(MainConstant.APP_H5_NICKSTATUS)) != null && !TextUtils.isEmpty(getMyPageMenuItemBeanI1I.getLinkurl())) {
            safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824(userInfoActivity, H5Activity.INSTANCE.getIntent(userInfoActivity, getMyPageMenuItemBeanI1I.getLinkurl()), com.novelah.util.llliI.f28897IL1Iii);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(final UserInfoActivity userInfoActivity, View view) {
        if (AbstractC3169il.I1I(view.getId())) {
            return;
        }
        if (MMKVUtils.INSTANCE.getBoolean(AppConstant.AGREE_COLLECT_PHOTO, true)) {
            new IL1Iii.C0067IL1Iii(userInfoActivity).m2545lLi1LL(false).m2538IiL(Boolean.TRUE).ILil(new RequestPolicyDialog(userInfoActivity, new RequestPolicyDialog.ILil() { // from class: com.novelah.page.me.ili丨11
                @Override // com.novelah.dialog.RequestPolicyDialog.ILil
                public final void IL1Iii() {
                    this.f27899IL1Iii.showActionSheetDialog();
                }
            })).show();
        } else {
            userInfoActivity.showActionSheetDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDatePickerDialog$lambda$23(TextView textView, UserInfoActivity userInfoActivity, Date date, View view) {
        Object objValueOf;
        Object objValueOf2;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(2) + 1;
        if (i2 < 10) {
            objValueOf = "0" + i3;
        } else {
            objValueOf = Integer.valueOf(i3);
        }
        int i4 = calendar.get(5);
        int i5 = calendar.get(5);
        if (i4 < 10) {
            objValueOf2 = "0" + i5;
        } else {
            objValueOf2 = Integer.valueOf(i5);
        }
        String str = i + "-" + objValueOf + "-" + objValueOf2;
        textView.setText(str);
        userInfoActivity.getMViewModel().editUserInfo(null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showIsPublicDialog$lambda$24(UserInfoActivity userInfoActivity, View view, int i) {
        if (!AbstractC3169il.I1I(view.getId())) {
            int id = view.getId();
            if (id != 2131364678) {
                if (id == 2131364681) {
                    if (i != 1) {
                        if (i == 2) {
                            userInfoActivity.editUserSex("2");
                            return;
                        }
                        return;
                    }
                    userInfoActivity.editUserSex("1");
                    return;
                }
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                userInfoActivity.editUserSex("4");
                return;
            }
            userInfoActivity.editUserSex("3");
        }
    }

    private final void upLoadPhotoFromUri(Uri result) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(result, null), 3, null);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        try {
            UserInfo userInfo = (UserInfo) getIntent().getSerializableExtra("UserInfo");
            this.mUserInfo = userInfo;
            if (userInfo != null) {
                getMViewModel().getVmUserInfo().setValue(this.mUserInfo);
            } else {
                getMViewModel().getUserInfo();
            }
        } catch (Exception unused) {
            getMViewModel().getUserInfo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityUserInfoLayoutBinding) getBinding()).f28371l1Lll.f12645LlIl.setImageResource(R$drawable.back);
        ((ActivityUserInfoLayoutBinding) getBinding()).f28371l1Lll.f12645LlIl.setVisibility(0);
        ((ActivityUserInfoLayoutBinding) getBinding()).f28371l1Lll.f12645LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.LlLiL丨L丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8951ill.finish();
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f28371l1Lll.f12643ILLIi.setText(R$string.account_information);
        ((ActivityUserInfoLayoutBinding) getBinding()).f10537i11i.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.I丨
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$6(this.f8937ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f28368iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.iiIIi丨11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$8(this.f8961ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f10519I.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.iI丨Li丨lI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$10(this.f8960ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f10521LIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.丨i1丨1i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$11(this.f8973ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f28359I1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.L1iI1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$12(this.f8944ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f10528iiIIi11.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.lL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$13(this.f8969ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f10523LlLiLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.LLL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$14(this.f8946ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f28361L1iI1.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.iI1i丨I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$15(this.f8956ill, view);
            }
        });
        ((ActivityUserInfoLayoutBinding) getBinding()).f28366Liil1L1l.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.me.I1L丨11L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserInfoActivity.initView$lambda$16(this.f8931ill, view);
            }
        });
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        getMViewModel().getVmUserInfo().observe(this, new UserInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.me.iI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserInfoActivity.observe$lambda$21$lambda$20(this.f8955ill, (UserInfo) obj);
            }
        }));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == com.novelah.util.llliI.f28897IL1Iii) {
            getMViewModel().getUserInfo();
            return;
        }
        CallbackManager callbackManager = this.mCallbackManager;
        if (callbackManager != null) {
            Intrinsics.checkNotNull(callbackManager);
            callbackManager.onActivityResult(requestCode, resultCode, data);
        }
    }
}
