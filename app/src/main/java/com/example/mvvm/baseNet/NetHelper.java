package com.example.mvvm.baseNet;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/example/mvvm/baseNet/NetHelper;", "", "<init>", "()V", "mContext", "Landroid/app/Application;", "ruitKey", "", "getRuitKey", "()Ljava/lang/String;", "setRuitKey", "(Ljava/lang/String;)V", "ruitAllDataKey", "getRuitAllDataKey", "setRuitAllDataKey", "ruitBackKey", "getRuitBackKey", "setRuitBackKey", "loginState", "Lcom/example/mvvm/baseNet/LoginState;", "getLoginState", "()Lcom/example/mvvm/baseNet/LoginState;", "setLoginState", "(Lcom/example/mvvm/baseNet/LoginState;)V", "getmContext", "setmContext", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetHelper {
    public static LoginState loginState;

    @Nullable
    private static Application mContext;

    @NotNull
    public static final NetHelper INSTANCE = new NetHelper();

    @NotNull
    private static String ruitKey = "1111111111";

    @NotNull
    private static String ruitAllDataKey = "11111111";

    @NotNull
    private static String ruitBackKey = "11111111";

    /* JADX INFO: renamed from: setLoginState, reason: collision with other method in class */
    public final void m4415setLoginState(@NotNull LoginState loginState2) {
        Intrinsics.checkNotNullParameter(loginState2, "<set-?>");
        loginState = loginState2;
    }

    /* JADX INFO: renamed from: setRuitAllDataKey, reason: collision with other method in class */
    public final void m4416setRuitAllDataKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        ruitAllDataKey = str;
    }

    /* JADX INFO: renamed from: setRuitBackKey, reason: collision with other method in class */
    public final void m4417setRuitBackKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        ruitBackKey = str;
    }

    /* JADX INFO: renamed from: setRuitKey, reason: collision with other method in class */
    public final void m4418setRuitKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        ruitKey = str;
    }

    @NotNull
    public final LoginState getLoginState() {
        LoginState loginState2 = loginState;
        if (loginState2 != null) {
            return loginState2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginState");
        return null;
    }

    @NotNull
    public final String getRuitAllDataKey() {
        return ruitAllDataKey;
    }

    @NotNull
    public final String getRuitBackKey() {
        return ruitBackKey;
    }

    @NotNull
    public final String getRuitKey() {
        return ruitKey;
    }

    @NotNull
    public final Application getmContext() {
        Application application = mContext;
        if (application == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNull(application);
        return application;
    }

    @NotNull
    public final NetHelper setLoginState(@NotNull LoginState loginState2) {
        Intrinsics.checkNotNullParameter(loginState2, "loginState");
        m4415setLoginState(loginState2);
        return this;
    }

    @NotNull
    public final NetHelper setRuitAllDataKey(@NotNull String ruitAllDataKey2) {
        Intrinsics.checkNotNullParameter(ruitAllDataKey2, "ruitAllDataKey");
        ruitAllDataKey = ruitAllDataKey2;
        return this;
    }

    @NotNull
    public final NetHelper setRuitBackKey(@NotNull String ruitBackKey2) {
        Intrinsics.checkNotNullParameter(ruitBackKey2, "ruitBackKey");
        ruitBackKey = ruitBackKey2;
        return this;
    }

    @NotNull
    public final NetHelper setRuitKey(@NotNull String ruitKey2) {
        Intrinsics.checkNotNullParameter(ruitKey2, "ruitKey");
        ruitKey = ruitKey2;
        return this;
    }

    @NotNull
    public final NetHelper setmContext(@NotNull Application mContext2) {
        Intrinsics.checkNotNullParameter(mContext2, "mContext");
        mContext = mContext2;
        return this;
    }

    private NetHelper() {
    }
}
