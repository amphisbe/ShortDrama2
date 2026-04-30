package com.google.firebase.auth.ktx;

import androidx.annotation.NonNull;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.IL1Iii;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.ktx.Firebase;
import com.google.firebase.lLi1LL;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a4\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a4\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a<\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00112\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0019\u001a,\u0010\u001c\u001a\u00020\u001b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0015\u0010\u0012\u001a\u00020\u0011*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"Lkotlin/Function1;", "Lcom/google/firebase/auth/ActionCodeSettings$IL1Iii;", "", "Lkotlin/ExtensionFunctionType;", "init", "Lcom/google/firebase/auth/ActionCodeSettings;", "actionCodeSettings", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/auth/ActionCodeSettings;", "", "providerId", "Lcom/google/firebase/auth/IL1Iii$ILil;", "Lcom/google/firebase/auth/AuthCredential;", "oAuthCredential", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/auth/AuthCredential;", "Lcom/google/firebase/ktx/Firebase;", "Lcom/google/firebase/l丨Li1LL;", "app", "Lcom/google/firebase/auth/FirebaseAuth;", "auth", "(Lcom/google/firebase/ktx/Firebase;Lcom/google/firebase/l丨Li1LL;)Lcom/google/firebase/auth/FirebaseAuth;", "Lcom/google/firebase/auth/IL1Iii$IL1Iii;", "Lcom/google/firebase/auth/IL1Iii;", "oAuthProvider", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/auth/IL1Iii;", "firebaseAuth", "(Ljava/lang/String;Lcom/google/firebase/auth/FirebaseAuth;Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/auth/IL1Iii;", "Lcom/google/firebase/auth/UserProfileChangeRequest$IL1Iii;", "Lcom/google/firebase/auth/UserProfileChangeRequest;", "userProfileChangeRequest", "(Lkotlin/jvm/functions/Function1;)Lcom/google/firebase/auth/UserProfileChangeRequest;", "getAuth", "(Lcom/google/firebase/ktx/Firebase;)Lcom/google/firebase/auth/FirebaseAuth;", "java.com.google.android.gmscore.integ.client.firebase-auth-api_firebase-auth-api"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AuthKt {
    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.")
    @NotNull
    public static final IL1Iii oAuthProvider(@NonNull String providerId, @NonNull Function1<? super IL1Iii.C0427IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.C0427IL1Iii c0427IL1IiiIL1Iii = IL1Iii.IL1Iii(providerId);
        Intrinsics.checkNotNullExpressionValue(c0427IL1IiiIL1Iii, "newBuilder(...)");
        init.invoke(c0427IL1IiiIL1Iii);
        IL1Iii IL1Iii2 = c0427IL1IiiIL1Iii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(IL1Iii2, "build(...)");
        return IL1Iii2;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.")
    @NotNull
    public static final ActionCodeSettings actionCodeSettings(@NonNull Function1<? super ActionCodeSettings.IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ActionCodeSettings.IL1Iii iL1IiiLL = ActionCodeSettings.lL();
        Intrinsics.checkNotNullExpressionValue(iL1IiiLL, "newBuilder(...)");
        init.invoke(iL1IiiLL);
        ActionCodeSettings actionCodeSettingsIL1Iii = iL1IiiLL.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(actionCodeSettingsIL1Iii, "build(...)");
        return actionCodeSettingsIL1Iii;
    }

    @NotNull
    public static final FirebaseAuth auth(@NonNull Firebase firebase, @NonNull lLi1LL app) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        Intrinsics.checkNotNullParameter(app, "app");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(app);
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        return firebaseAuth;
    }

    @NotNull
    public static final FirebaseAuth getAuth(@NonNull Firebase firebase) {
        Intrinsics.checkNotNullParameter(firebase, "<this>");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        return firebaseAuth;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.")
    @NotNull
    public static final AuthCredential oAuthCredential(@NonNull String providerId, @NonNull Function1<? super IL1Iii.ILil, Unit> init) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.ILil iLilI1I = IL1Iii.I1I(providerId);
        Intrinsics.checkNotNullExpressionValue(iLilI1I, "newCredentialBuilder(...)");
        init.invoke(iLilI1I);
        AuthCredential authCredentialIL1Iii = iLilI1I.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(authCredentialIL1Iii, "build(...)");
        return authCredentialIL1Iii;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.")
    @NotNull
    public static final UserProfileChangeRequest userProfileChangeRequest(@NonNull Function1<? super UserProfileChangeRequest.IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        UserProfileChangeRequest.IL1Iii iL1Iii = new UserProfileChangeRequest.IL1Iii();
        init.invoke(iL1Iii);
        UserProfileChangeRequest userProfileChangeRequestIL1Iii = iL1Iii.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(userProfileChangeRequestIL1Iii, "build(...)");
        return userProfileChangeRequestIL1Iii;
    }

    @Deprecated(message = "Migrate to use the KTX API from the main module: https://firebase.google.com/docs/android/kotlin-migration.")
    @NotNull
    public static final IL1Iii oAuthProvider(@NonNull String providerId, @NonNull FirebaseAuth firebaseAuth, @NonNull Function1<? super IL1Iii.C0427IL1Iii, Unit> init) {
        Intrinsics.checkNotNullParameter(providerId, "providerId");
        Intrinsics.checkNotNullParameter(firebaseAuth, "firebaseAuth");
        Intrinsics.checkNotNullParameter(init, "init");
        IL1Iii.C0427IL1Iii c0427IL1IiiILil = IL1Iii.ILil(providerId, firebaseAuth);
        Intrinsics.checkNotNullExpressionValue(c0427IL1IiiILil, "newBuilder(...)");
        init.invoke(c0427IL1IiiILil);
        IL1Iii IL1Iii2 = c0427IL1IiiILil.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(IL1Iii2, "build(...)");
        return IL1Iii2;
    }
}
