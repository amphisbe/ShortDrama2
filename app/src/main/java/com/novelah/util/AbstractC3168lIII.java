package com.novelah.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.novelah.App;
import com.novelah.page.login.facebook.FacebookLoginActivity;
import com.novelah.storyon.R$string;
import com.novelah.widget.dialog.l1Lll;
import com.safedk.android.utils.Logger;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* JADX INFO: renamed from: com.novelah.util.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3168lIII {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f28895IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static Disposable f28896ILil;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static /* synthetic */ void IL1Iii(Context context, p018Il1Ll1.ILil iLil) throws Throwable {
        Context context2;
        ApiException apiException;
        Task<GoogleSignInAccount> signedInAccountFromIntent;
        GoogleSignInAccount result;
        String email;
        Intent intent = iLil.f21723IL1Iii;
        if (intent == null) {
            BaseRequestSendUtil.INSTANCE.saveLoginException("google:data is null");
            ILLIi.ILil(context, R$string.failed_login_information);
            return;
        }
        try {
            signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            result = signedInAccountFromIntent.getResult(ApiException.class);
        } catch (ApiException e) {
            e = e;
            context2 = context;
        }
        try {
            if (result == null) {
                BaseRequestSendUtil.INSTANCE.saveLoginException("google:" + signedInAccountFromIntent.getException().toString());
                ILLIi.ILil(context, R$string.failed_login_information);
                return;
            }
            String id = result.getId();
            result.getIdToken();
            String displayName = "";
            if (result.getEmail() != null) {
                try {
                    email = result.getEmail();
                } catch (ApiException e2) {
                    apiException = e2;
                    context2 = context;
                }
            } else {
                email = "";
            }
            Uri photoUrl = result.getPhotoUrl() != null ? result.getPhotoUrl() : null;
            String string = (photoUrl == null || photoUrl.toString() == null) ? "" : photoUrl.toString();
            if (result.getFamilyName() != null && result.getGivenName() != null) {
                displayName = result.getFamilyName() + result.getGivenName();
            } else if (result.getDisplayName() != null) {
                displayName = result.getDisplayName();
            }
            String str = displayName;
            if (id != null) {
                I1I(id, string, str, "google", email, null, context);
                return;
            } else {
                BaseRequestSendUtil.INSTANCE.saveLoginException("google: OpenId is null");
                ILLIi.ILil(context, R$string.failed_login_information);
                return;
            }
        } catch (ApiException e3) {
            e = e3;
            apiException = e;
        }
        apiException = e;
        BaseRequestSendUtil.INSTANCE.saveLoginException("google:" + apiException.toString());
        ILLIi.ILil(context2, R$string.failed_login_information);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8546lLi1LL() {
        Disposable disposable = f28896ILil;
        if (disposable != null && !disposable.isDisposed()) {
            f28896ILil.dispose();
        }
        f28896ILil = null;
    }

    public static void I1I(String str, String str2, String str3, String str4, String str5, String str6, Context context) {
        if (!com.example.mvvm.utils.ILL.IL1Iii(context)) {
            ILLIi.ILil(context, R$string.net_no_networks_found);
            l1Lll.IL1Iii();
        } else {
            BaseRequestSendUtil.INSTANCE.facebookGoogleLogin(str, str2, str3, "", I11L.IL1Iii(), MMKVUtils.INSTANCE.getString(MainConstant.GOOGLE_MESSAGE_TOKEN, ""), str4, str5);
        }
    }

    public static /* synthetic */ void ILil(Task task) {
        if (!task.isSuccessful()) {
            return;
        }
        MMKVUtils.INSTANCE.putString(MainConstant.GOOGLE_MESSAGE_TOKEN, (String) task.getResult());
    }

    public static void Ilil(final Context context, FirebaseAnalytics firebaseAnalytics, boolean z) {
        m8545iILLL1();
        f28895IL1Iii = z;
        App.fireBaseInstance.IL1Iii("Action", App.INSTANCE.getAnalyticsBundle("login_google"));
        GoogleSignInClient client = GoogleSignIn.getClient(context, new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(context.getString(R$string.server_client_id)).requestEmail().build());
        client.signOut();
        Intent signInIntent = client.getSignInIntent();
        Disposable disposable = f28896ILil;
        if (disposable != null && !disposable.isDisposed()) {
            f28896ILil.dispose();
        }
        f28896ILil = p018Il1Ll1.I1I.ILil(context).IL1Iii(signInIntent).subscribe(new Consumer() { // from class: com.novelah.util.丨丨丨1丨
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Throwable {
                AbstractC3168lIII.IL1Iii(context, (p018Il1Ll1.ILil) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8544IL(Context context) {
        m8545iILLL1();
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) FacebookLoginActivity.class));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8545iILLL1() {
        FirebaseMessaging.LlLI1().iIi1().addOnCompleteListener(new OnCompleteListener() { // from class: com.novelah.util.L丨lLLL
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                AbstractC3168lIII.ILil(task);
            }
        });
    }
}
