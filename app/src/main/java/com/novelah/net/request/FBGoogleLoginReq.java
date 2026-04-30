package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.baseNet.NetHelper;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IL1Iii;
import com.example.mvvm.utils.MainConstant;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b*\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BI\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u0012R\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u0012R\u001a\u0010\f\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010\u0012¨\u0006/"}, d2 = {"Lcom/novelah/net/request/FBGoogleLoginReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "openid", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "nickname", "sex", MainConstant.GGC, "googlepushtoken", "authtype", "email", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "appchannel", "getAppchannel", "()Ljava/lang/String;", "setAppchannel", "(Ljava/lang/String;)V", "devicecode", "getDevicecode", "setDevicecode", "eismulator", "getEismulator", "setEismulator", "sysLanguage", "getSysLanguage", "setSysLanguage", "gaid", "getGaid", "setGaid", "getOpenid", "setOpenid", "getPhoto", "setPhoto", "getNickname", "setNickname", "getSex", "setSex", "getGgc", "setGgc", "getGooglepushtoken", "setGooglepushtoken", "getAuthtype", "setAuthtype", "getEmail", "setEmail", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FBGoogleLoginReq extends BaseRequest {

    @NotNull
    private String appchannel;
    public String authtype;

    @NotNull
    private String devicecode;

    @NotNull
    private String eismulator;
    public String email;

    @NotNull
    private String gaid;
    public String ggc;
    public String googlepushtoken;
    public String nickname;
    public String openid;
    public String photo;
    public String sex;

    @NotNull
    private String sysLanguage;

    public FBGoogleLoginReq() {
        super("FacebookGoogleLogin", "1.0");
        this.appchannel = "";
        String strI1I = IL1Iii.I1I(NetHelper.INSTANCE.getmContext());
        Intrinsics.checkNotNullExpressionValue(strI1I, "getDeviceId(...)");
        this.devicecode = strI1I;
        AppUtils appUtils = AppUtils.INSTANCE;
        this.eismulator = appUtils.getIsEmulator();
        this.sysLanguage = appUtils.getSystemRealLanguage();
        this.gaid = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "");
    }

    @NotNull
    public final String getAppchannel() {
        return this.appchannel;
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
    public final String getDevicecode() {
        return this.devicecode;
    }

    @NotNull
    public final String getEismulator() {
        return this.eismulator;
    }

    @NotNull
    public final String getEmail() {
        String str = this.email;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("email");
        return null;
    }

    @NotNull
    public final String getGaid() {
        return this.gaid;
    }

    @NotNull
    public final String getGgc() {
        String str = this.ggc;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MainConstant.GGC);
        return null;
    }

    @NotNull
    public final String getGooglepushtoken() {
        String str = this.googlepushtoken;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("googlepushtoken");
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

    @NotNull
    public final String getSex() {
        String str = this.sex;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sex");
        return null;
    }

    @NotNull
    public final String getSysLanguage() {
        return this.sysLanguage;
    }

    public final void setAppchannel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appchannel = str;
    }

    public final void setAuthtype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authtype = str;
    }

    public final void setDevicecode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.devicecode = str;
    }

    public final void setEismulator(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eismulator = str;
    }

    public final void setEmail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setGaid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaid = str;
    }

    public final void setGgc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ggc = str;
    }

    public final void setGooglepushtoken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.googlepushtoken = str;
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

    public final void setSex(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sex = str;
    }

    public final void setSysLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sysLanguage = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FBGoogleLoginReq(@NotNull String openid, @NotNull String photo, @NotNull String nickname, @NotNull String sex, @NotNull String ggc, @NotNull String googlepushtoken, @NotNull String authtype, @NotNull String email) {
        this();
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(sex, "sex");
        Intrinsics.checkNotNullParameter(ggc, "ggc");
        Intrinsics.checkNotNullParameter(googlepushtoken, "googlepushtoken");
        Intrinsics.checkNotNullParameter(authtype, "authtype");
        Intrinsics.checkNotNullParameter(email, "email");
        setOpenid(openid);
        setPhoto(photo);
        setNickname(nickname);
        setSex(sex);
        setGgc(ggc);
        setGooglepushtoken(googlepushtoken);
        setAuthtype(authtype);
        setEmail(email);
        String applicationMetadata = AppUtils.INSTANCE.getApplicationMetadata(NetHelper.INSTANCE.getmContext());
        if (applicationMetadata != null) {
            this.appchannel = applicationMetadata;
        }
    }
}
