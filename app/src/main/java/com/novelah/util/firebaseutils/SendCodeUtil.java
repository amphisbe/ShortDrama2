package com.novelah.util.firebaseutils;

import android.app.Activity;
import android.text.TextUtils;
import androidx.core.app.FrameMetricsAggregator;
import com.blankj.utilcode.util.lIiI;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.FirebaseTooManyRequestsException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.ILil;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.novelah.net.response.Data;
import com.novelah.util.firebaseutils.SendCodeUtil;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p120ilILI.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/novelah/util/firebaseutils/SendCodeUtil;", "", "<init>", "()V", "Lcom/google/firebase/auth/PhoneAuthCredential;", "credential", "", "signInWithPhoneAuthCredential", "(Lcom/google/firebase/auth/PhoneAuthCredential;)V", "getCallBackData", "LilI丨L丨I/IL1Iii;", "callback", "setCallBack", "(LilI丨L丨I/IL1Iii;)V", "Landroid/app/Activity;", "activity", "", "phoneNumber", "msgType", "sendCode", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "code", "verifyCode", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/app/Activity;", "mCallBack", "LilI丨L丨I/IL1Iii;", "Lcom/google/firebase/auth/FirebaseAuth;", "mAuth", "Lcom/google/firebase/auth/FirebaseAuth;", "Lcom/novelah/net/response/Data;", "data", "Lcom/novelah/net/response/Data;", "Lcom/google/firebase/auth/PhoneAuthProvider$IL1Iii;", "mCallbacks", "Lcom/google/firebase/auth/PhoneAuthProvider$IL1Iii;", "mVerificationId", "Ljava/lang/String;", "Lcom/google/firebase/auth/PhoneAuthProvider$ForceResendingToken;", "mResendToken", "Lcom/google/firebase/auth/PhoneAuthProvider$ForceResendingToken;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSendCodeUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendCodeUtil.kt\ncom/novelah/util/firebaseutils/SendCodeUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
public final class SendCodeUtil {

    @NotNull
    public static final SendCodeUtil INSTANCE = new SendCodeUtil();

    @Nullable
    private static Activity activity;

    @Nullable
    private static Data data;

    @NotNull
    private static final FirebaseAuth mAuth;

    @Nullable
    private static IL1Iii mCallBack;

    @Nullable
    private static PhoneAuthProvider.IL1Iii mCallbacks;

    @Nullable
    private static PhoneAuthProvider.ForceResendingToken mResendToken;

    @Nullable
    private static String mVerificationId;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void signInWithPhoneAuthCredential$lambda$3$lambda$2(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Data data2 = new Data("1", null, null, null, null, null, null, mVerificationId, null, 382, null);
            IL1Iii iL1Iii = mCallBack;
            if (iL1Iii != null) {
                iL1Iii.onBackData(MainConstant.ACTION_CHECK, data2);
            }
            lIiI.m4140il("signInWithCredential:success");
            AuthResult authResult = (AuthResult) task.getResult();
            if (authResult != null) {
                authResult.mo6441lLi1LL();
                return;
            }
            return;
        }
        lIiI.m4140il("signInWithCredential:failure", task.getException());
        boolean z = task.getException() instanceof FirebaseAuthInvalidCredentialsException;
        String str = mVerificationId;
        Exception exception = task.getException();
        Data data3 = new Data("0", null, null, null, null, null, null, str, exception != null ? exception.getMessage() : null, 126, null);
        IL1Iii iL1Iii2 = mCallBack;
        if (iL1Iii2 != null) {
            iL1Iii2.onBackData(MainConstant.ACTION_CHECK, data3);
        }
    }

    static {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        mAuth = firebaseAuth;
        data = new Data(null, null, null, null, null, null, null, null, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    private final void getCallBackData() {
        mCallbacks = new PhoneAuthProvider.IL1Iii() { // from class: com.novelah.util.firebaseutils.SendCodeUtil.getCallBackData.1
            @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
            public void onCodeSent(String verificationId, PhoneAuthProvider.ForceResendingToken token) {
                Intrinsics.checkNotNullParameter(verificationId, "verificationId");
                Intrinsics.checkNotNullParameter(token, "token");
                lIiI.m4140il("onCodeSent:" + verificationId);
                SendCodeUtil.mVerificationId = verificationId;
                SendCodeUtil.mResendToken = token;
                Lil.m4426IL();
                Data data2 = SendCodeUtil.data;
                if (data2 != null) {
                    data2.setSmsContent(SendCodeUtil.mVerificationId);
                }
                Data data3 = SendCodeUtil.data;
                if (data3 != null) {
                    data3.setSmsStatus("1");
                }
                Data data4 = SendCodeUtil.data;
                if (data4 != null) {
                    data4.setReturnCode("");
                }
                Data data5 = SendCodeUtil.data;
                if (data5 != null) {
                    data5.setType("1");
                }
                IL1Iii iL1Iii = SendCodeUtil.mCallBack;
                if (iL1Iii != null) {
                    iL1Iii.onBackData(MainConstant.ACTION_SEND, SendCodeUtil.data);
                }
            }

            @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
            public void onVerificationCompleted(PhoneAuthCredential credential) {
                Intrinsics.checkNotNullParameter(credential, "credential");
                lIiI.m4140il("onVerificationCompleted:" + credential);
                SendCodeUtil.INSTANCE.signInWithPhoneAuthCredential(credential);
            }

            @Override // com.google.firebase.auth.PhoneAuthProvider.IL1Iii
            public void onVerificationFailed(FirebaseException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Data data2 = SendCodeUtil.data;
                if (data2 != null) {
                    data2.setSmsStatus("0");
                }
                Data data3 = SendCodeUtil.data;
                if (data3 != null) {
                    data3.setReturnCode(e.getMessage());
                }
                Data data4 = SendCodeUtil.data;
                if (data4 != null) {
                    data4.setType("0");
                }
                IL1Iii iL1Iii = SendCodeUtil.mCallBack;
                if (iL1Iii != null) {
                    iL1Iii.onBackData(MainConstant.ACTION_SEND, SendCodeUtil.data);
                }
                lIiI.m4140il("onVerificationFailed", e);
                if (e instanceof FirebaseAuthInvalidCredentialsException) {
                    return;
                }
                boolean z = e instanceof FirebaseTooManyRequestsException;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        Activity activity2 = activity;
        if (activity2 != null) {
            mAuth.m6464Ll1(credential).addOnCompleteListener(activity2, new OnCompleteListener() { // from class: ilI丨L丨I.ILL
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    SendCodeUtil.signInWithPhoneAuthCredential$lambda$3$lambda$2(task);
                }
            });
        }
    }

    public final void sendCode(@NotNull Activity activity2, @Nullable String phoneNumber, @Nullable String msgType) {
        ILil iLilIL1Iii;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        activity = activity2;
        Data data2 = data;
        if (data2 != null) {
            data2.setMobile(phoneNumber);
        }
        Data data3 = data;
        if (data3 != null) {
            data3.setInfversion("2.0");
        }
        Data data4 = data;
        if (data4 != null) {
            data4.setSmsType(msgType);
        }
        getCallBackData();
        FirebaseAuth firebaseAuth = mAuth;
        firebaseAuth.m6458ILl();
        if (phoneNumber != null) {
            ILil.IL1Iii iL1IiiILil = ILil.IL1Iii(firebaseAuth).m6496IL(phoneNumber).Ilil(5L, TimeUnit.SECONDS).ILil(activity2);
            PhoneAuthProvider.IL1Iii iL1Iii = mCallbacks;
            Intrinsics.checkNotNull(iL1Iii, "null cannot be cast to non-null type com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks");
            iLilIL1Iii = iL1IiiILil.I1I(iL1Iii).IL1Iii();
        } else {
            iLilIL1Iii = null;
        }
        if (iLilIL1Iii != null) {
            PhoneAuthProvider.ILil(iLilIL1Iii);
        }
    }

    public final void setCallBack(@Nullable IL1Iii callback) {
        mCallBack = callback;
    }

    public final void verifyCode(@NotNull Activity activity2, @Nullable String code) {
        Intrinsics.checkNotNullParameter(activity2, "activity");
        getCallBackData();
        activity = activity2;
        if (TextUtils.isEmpty(mVerificationId) || TextUtils.isEmpty(code)) {
            return;
        }
        String str = mVerificationId;
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(code);
        PhoneAuthCredential phoneAuthCredentialIL1Iii = PhoneAuthProvider.IL1Iii(str, code);
        Intrinsics.checkNotNullExpressionValue(phoneAuthCredentialIL1Iii, "getCredential(...)");
        signInWithPhoneAuthCredential(phoneAuthCredentialIL1Iii);
    }

    private SendCodeUtil() {
    }
}
