package com.novelah.util;

import android.content.Context;
import android.content.Intent;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.utils.AppUtils;
import com.facebook.login.LoginManager;
import com.novelah.key.BusKeyKt;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.page.login.GoogleFacebook;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/novelah/util/LoginUtil;", "", "<init>", "()V", "isLogin", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "logout", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginUtil.kt\ncom/novelah/util/LoginUtil\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,40:1\n10#2,2:41\n*S KotlinDebug\n*F\n+ 1 LoginUtil.kt\ncom/novelah/util/LoginUtil\n*L\n33#1:41,2\n*E\n"})
public final class LoginUtil {

    @NotNull
    public static final LoginUtil INSTANCE = new LoginUtil();

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final boolean isLogin(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String userId = AppUtils.INSTANCE.getUserId();
        if (userId != null && userId.length() != 0) {
            return true;
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, HomeMoreActivity.INSTANCE.getIntent(context, GoogleFacebook.class.getName()));
        return false;
    }

    public final void logout(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.Logout_Success, String.class).I1I("");
        com.example.mvvm.utils.Lil.m4430lLi1LL(context);
        LoginManager.INSTANCE.getInstance().logOut();
    }

    private LoginUtil() {
    }
}
