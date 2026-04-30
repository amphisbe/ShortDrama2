package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\b\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/novelah/net/request/FacebookGoogleBindleReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "openid", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "nickname", "authtype", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOpenid", "()Ljava/lang/String;", "setOpenid", "(Ljava/lang/String;)V", "getPhoto", "setPhoto", "getNickname", "setNickname", "getAuthtype", "setAuthtype", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacebookGoogleBindleReq extends BaseRequest {
    public String authtype;
    public String nickname;
    public String openid;
    public String photo;

    public FacebookGoogleBindleReq() {
        super("FacebookGoogleBindle", "1.0");
    }

    @NotNull
    public final String getAuthtype() {
        String str = this.authtype;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authtype");
        return null;
    }

    @NotNull
    public final String getNickname() {
        String str = this.nickname;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nickname");
        return null;
    }

    @NotNull
    public final String getOpenid() {
        String str = this.openid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openid");
        return null;
    }

    @NotNull
    public final String getPhoto() {
        String str = this.photo;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO);
        return null;
    }

    public final void setAuthtype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authtype = str;
    }

    public final void setNickname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setOpenid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.openid = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacebookGoogleBindleReq(@NotNull String openid, @NotNull String photo, @NotNull String nickname, @NotNull String authtype) {
        this();
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(authtype, "authtype");
        setOpenid(openid);
        setPhoto(photo);
        setNickname(nickname);
        setAuthtype(authtype);
    }
}
