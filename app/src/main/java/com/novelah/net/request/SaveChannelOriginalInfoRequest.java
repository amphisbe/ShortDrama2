package com.novelah.net.request;

import android.os.Build;
import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;", "Lcom/example/mvvm/baseNet/BaseRequest;", "<init>", "()V", "channelOriginalString", "", "channelType", "isGooglePlayInstant", "isFromADSource", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getChannelOriginalString", "()Ljava/lang/String;", "setChannelOriginalString", "(Ljava/lang/String;)V", "getChannelType", "setChannelType", "setGooglePlayInstant", "gaid", "getGaid", "setGaid", "osAndVersion", "getOsAndVersion", "setOsAndVersion", "locale", "getLocale", "setLocale", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "getDevice", "setDevice", "buildVersion", "getBuildVersion", "setBuildVersion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveChannelOriginalInfoRequest extends BaseRequest {
    public String buildVersion;
    public String channelOriginalString;
    public String channelType;
    public String device;
    public String gaid;
    private int isFromADSource;
    public String isGooglePlayInstant;
    public String locale;
    public String osAndVersion;

    public SaveChannelOriginalInfoRequest() {
        super("saveChannelOriginalInfo", "1.0");
    }

    @NotNull
    public final String getBuildVersion() {
        String str = this.buildVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("buildVersion");
        return null;
    }

    @NotNull
    public final String getChannelOriginalString() {
        String str = this.channelOriginalString;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channelOriginalString");
        return null;
    }

    @NotNull
    public final String getChannelType() {
        String str = this.channelType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channelType");
        return null;
    }

    @NotNull
    public final String getDevice() {
        String str = this.device;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(DeviceRequestsHelper.DEVICE_INFO_DEVICE);
        return null;
    }

    @NotNull
    public final String getGaid() {
        String str = this.gaid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gaid");
        return null;
    }

    @NotNull
    public final String getLocale() {
        String str = this.locale;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locale");
        return null;
    }

    @NotNull
    public final String getOsAndVersion() {
        String str = this.osAndVersion;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("osAndVersion");
        return null;
    }

    @NotNull
    public final String isGooglePlayInstant() {
        String str = this.isGooglePlayInstant;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("isGooglePlayInstant");
        return null;
    }

    public final void setBuildVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buildVersion = str;
    }

    public final void setChannelOriginalString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelOriginalString = str;
    }

    public final void setChannelType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelType = str;
    }

    public final void setDevice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.device = str;
    }

    public final void setGaid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gaid = str;
    }

    public final void setGooglePlayInstant(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isGooglePlayInstant = str;
    }

    public final void setLocale(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locale = str;
    }

    public final void setOsAndVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.osAndVersion = str;
    }

    public /* synthetic */ SaveChannelOriginalInfoRequest(String str, String str2, String str3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SaveChannelOriginalInfoRequest(@NotNull String channelOriginalString, @NotNull String channelType, @NotNull String isGooglePlayInstant, int i) {
        this();
        Intrinsics.checkNotNullParameter(channelOriginalString, "channelOriginalString");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(isGooglePlayInstant, "isGooglePlayInstant");
        setChannelOriginalString(channelOriginalString);
        setChannelType(channelType);
        setGooglePlayInstant(isGooglePlayInstant);
        setGaid(MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, ""));
        setOsAndVersion("Android " + Build.VERSION.RELEASE);
        setLocale(Locale.getDefault().toString());
        setDevice(Build.MODEL);
        setBuildVersion("Build/" + Build.ID);
        this.isFromADSource = i;
    }
}
