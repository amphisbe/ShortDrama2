package com.novelah.page.login.facebook;

import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.ILL;
import com.example.mvvm.utils.MainConstant;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.novelah.key.BusKeyKt;
import com.novelah.page.login.facebook.IL1Iii;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.FacebookLoginActivityLayoutBinding;
import com.novelah.util.BaseRequestSendUtil;
import com.novelah.util.I11L;
import com.novelah.util.ILLIi;
import com.novelah.widget.dialog.l1Lll;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0005J)\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/novelah/page/login/facebook/FacebookLoginActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/FacebookLoginActivityLayoutBinding;", "Lcom/novelah/page/login/facebook/IL1Iii$ILil;", "<init>", "()V", "", "getLayoutRes", "()I", "", "initView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "initData", "Lcom/novelah/page/login/facebook/ILil;", "user", "onCompleted", "(Lcom/novelah/page/login/facebook/ILil;)V", "Lcom/facebook/CallbackManager;", "mCallbackManager", "Lcom/facebook/CallbackManager;", "", "mIsFirstOpen", "Z", "", "country", "Ljava/lang/String;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacebookLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacebookLoginActivity.kt\ncom/novelah/page/login/facebook/FacebookLoginActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,122:1\n19#2,4:123\n19#2,4:127\n*S KotlinDebug\n*F\n+ 1 FacebookLoginActivity.kt\ncom/novelah/page/login/facebook/FacebookLoginActivity\n*L\n77#1:123,4\n82#1:127,4\n*E\n"})
public final class FacebookLoginActivity extends BaseActivity<FacebookLoginActivityLayoutBinding> implements IL1Iii.ILil {

    @NotNull
    public static final String intentName = "country";

    @Nullable
    private String country;

    @Nullable
    private CallbackManager mCallbackManager;
    private boolean mIsFirstOpen;

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.facebook_login_activity_layout;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    @Override // com.novelah.page.login.facebook.IL1Iii.ILil
    public void onCompleted(@NotNull ILil user) {
        String string;
        Intrinsics.checkNotNullParameter(user, "user");
        l1Lll.I1I(this, 2131952574);
        if (!ILL.IL1Iii(this)) {
            ILLIi.ILil(this, R$string.net_no_networks_found);
            l1Lll.IL1Iii();
            finish();
            return;
        }
        String strIL1Iii = I11L.IL1Iii();
        Intrinsics.checkNotNullExpressionValue(strIL1Iii, "getInviteCode(...)");
        String strILil = user.ILil();
        String strIL1Iii2 = user.IL1Iii() != null ? user.IL1Iii() : "";
        Uri uriM7704IL = user.m7704IL();
        if (uriM7704IL == null || (string = uriM7704IL.toString()) == null) {
            string = "";
        }
        String strI1I = user.I1I();
        String string2 = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLE_MESSAGE_TOKEN, "");
        String str = string;
        BaseRequestSendUtil baseRequestSendUtil = BaseRequestSendUtil.INSTANCE;
        Intrinsics.checkNotNull(strILil);
        Intrinsics.checkNotNull(strI1I);
        baseRequestSendUtil.facebookGoogleLogin(strILil, str, strI1I, "", strIL1Iii, string2, AccessToken.DEFAULT_GRAPH_DOMAIN, strIL1Iii2);
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        if (getIntent().hasExtra("country")) {
            this.country = getIntent().getStringExtra("country");
        }
        MMKVUtils mMKVUtils = MMKVUtils.INSTANCE;
        if (!mMKVUtils.getBoolean(MainConstant.FIRSTOPEN, false)) {
            this.mIsFirstOpen = true;
            mMKVUtils.putBoolean(MainConstant.FIRSTOPEN, true);
        } else {
            this.mIsFirstOpen = false;
        }
        LoginManager.Companion companion = LoginManager.INSTANCE;
        companion.getInstance().logOut();
        this.mCallbackManager = CallbackManager.Factory.create();
        LoginManager companion2 = companion.getInstance();
        companion2.registerCallback(this.mCallbackManager, new FacebookCallback<LoginResult>() { // from class: com.novelah.page.login.facebook.FacebookLoginActivity.initView.1
            @Override // com.facebook.FacebookCallback
            public void onCancel() {
                FacebookLoginActivity.this.finish();
            }

            @Override // com.facebook.FacebookCallback
            public void onError(FacebookException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                FacebookLoginActivity.this.finish();
                BaseRequestSendUtil.INSTANCE.saveLoginException("facebook:" + error);
            }

            @Override // com.facebook.FacebookCallback
            public void onSuccess(LoginResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                result.getAccessToken();
                I1I.IL1Iii(new IL1Iii(FacebookLoginActivity.this).I1I());
            }
        });
        companion2.logInWithReadPermissions(this, Arrays.asList("public_profile", "email"));
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.login.facebook.FacebookLoginActivity$initView$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                l1Lll.IL1Iii();
                this.this$0.finish();
            }
        });
        p2691lIii.IL1Iii.ILil(BusKeyKt.Login_FAIL, String.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.login.facebook.FacebookLoginActivity$initView$$inlined$observe$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                l1Lll.IL1Iii();
                this.this$0.finish();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        CallbackManager callbackManager = this.mCallbackManager;
        if (callbackManager != null) {
            callbackManager.onActivityResult(requestCode, resultCode, data);
        }
    }
}
