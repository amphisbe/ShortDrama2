package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/novelah/net/request/UpdateUserGooglePushTokenReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "googletoken", "", "<init>", "(Ljava/lang/String;)V", "getGoogletoken", "()Ljava/lang/String;", "setGoogletoken", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateUserGooglePushTokenReq extends BaseRequest {

    @NotNull
    private String googletoken;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateUserGooglePushTokenReq(@NotNull String googletoken) {
        super("UpdateUserGooglePushToken", "1.0");
        Intrinsics.checkNotNullParameter(googletoken, "googletoken");
        this.googletoken = googletoken;
    }

    @NotNull
    public final String getGoogletoken() {
        return this.googletoken;
    }

    public final void setGoogletoken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.googletoken = str;
    }
}
