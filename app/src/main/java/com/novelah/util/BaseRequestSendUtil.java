package com.novelah.util;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.FBGoogleLoginReq;
import com.novelah.net.request.SaveLoginExceptionReq;
import com.novelah.net.request.UpdateUserGooglePushTokenReq;
import com.novelah.page.h5.H5Activity;
import com.novelah.widget.dialog.l1Lll;
import com.ruite.ad.ADManage;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007JF\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007J\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/novelah/util/BaseRequestSendUtil;", "", "<init>", "()V", "saveLoginException", "", "exceptionMsg", "", "facebookGoogleLogin", "openid", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "nickname", "sex", MainConstant.GGC, "googlepushtoken", "authtype", "email", "sendGoogleToken", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseRequestSendUtil {

    @NotNull
    public static final BaseRequestSendUtil INSTANCE = new BaseRequestSendUtil();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendGoogleToken$lambda$1(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            MMKVUtils.INSTANCE.putString(MainConstant.GOOGLE_MESSAGE_TOKEN, str);
            if (TextUtils.isEmpty(com.example.mvvm.utils.Lil.m4426IL()) || str == null) {
                return;
            }
            JavaToKotlinNet.INSTANCE.updateUserGooglePushToken(new UpdateUserGooglePushTokenReq(str));
        }
    }

    public final void facebookGoogleLogin(@NotNull String openid, @NotNull String photo, @NotNull String nickname, @NotNull String sex, @NotNull String ggc, @NotNull String googlepushtoken, @NotNull String authtype, @NotNull String email) {
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(sex, "sex");
        Intrinsics.checkNotNullParameter(ggc, "ggc");
        Intrinsics.checkNotNullParameter(googlepushtoken, "googlepushtoken");
        Intrinsics.checkNotNullParameter(authtype, "authtype");
        Intrinsics.checkNotNullParameter(email, "email");
        JavaToKotlinNet.INSTANCE.facebookGoogleLogin(new FBGoogleLoginReq(openid, photo, nickname, sex, ggc, googlepushtoken, authtype, email), new J2KCallBackWithT<UserInfo>() { // from class: com.novelah.util.BaseRequestSendUtil.facebookGoogleLogin.1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // com.novelah.net.J2KCallBackWithT
            public void backT(UserInfo userInfo) {
                if (userInfo == null) {
                    l1Lll.IL1Iii();
                    Bus bus = Bus.INSTANCE;
                    p2691lIii.IL1Iii.ILil(BusKeyKt.Login_FAIL, String.class).I1I("");
                    return;
                }
                LogUtil.INSTANCE.e("result: " + userInfo);
                String userAppToken = userInfo.getUserAppToken();
                if (userAppToken != null) {
                    com.example.mvvm.utils.Lil.m4429iILLL1(userAppToken);
                }
                String userid = userInfo.getUserid();
                if (userid != null) {
                    com.example.mvvm.utils.Lil.m4428L11I(userid);
                    ADManage.getInstance().setUserID(userid);
                }
                String ggc2 = userInfo.getGgc();
                if (ggc2 != null) {
                    com.example.mvvm.utils.Lil.m4427IiL(ggc2);
                    AdJustUtil adJustUtil = AdJustUtil.INSTANCE;
                    adJustUtil.addSessionCallbackParameter(ggc2);
                    AdJustUtil.postEvent$default(adJustUtil, AdJustUtil.USER_LOGIN, null, 2, null);
                    OriginEventUtils.INSTANCE.sendEvent(OriginEventUtils.USER_LOGIN);
                }
                String country = userInfo.getCountry();
                if (country != null) {
                    MMKVUtils.INSTANCE.putString("country", country);
                }
                String state = userInfo.getState();
                if (state != null) {
                    if (!Intrinsics.areEqual(state, "0")) {
                        if (Intrinsics.areEqual(state, "1")) {
                            Bus bus2 = Bus.INSTANCE;
                            p2691lIii.IL1Iii.ILil(BusKeyKt.Login_Success, String.class).I1I("");
                            return;
                        }
                        return;
                    }
                    try {
                        H5Activity.Companion companion = H5Activity.INSTANCE;
                        App.Companion companion2 = App.INSTANCE;
                        Intent intent = companion.getIntent(companion2.getInstance(), userInfo.getRestricturl() + "?");
                        intent.setFlags(268435456);
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(companion2.getInstance(), intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public final void saveLoginException(@NotNull String exceptionMsg) {
        Intrinsics.checkNotNullParameter(exceptionMsg, "exceptionMsg");
        JavaToKotlinNet.INSTANCE.uploadLoginException(new SaveLoginExceptionReq(exceptionMsg));
    }

    private BaseRequestSendUtil() {
    }

    public final void sendGoogleToken() {
        FirebaseMessaging.LlLI1().iIi1().addOnCompleteListener(new OnCompleteListener() { // from class: com.novelah.util.I丨L
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                BaseRequestSendUtil.sendGoogleToken$lambda$1(task);
            }
        });
    }
}
