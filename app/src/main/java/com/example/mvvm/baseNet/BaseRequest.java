package com.example.mvvm.baseNet;

import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.IL1Iii;
import com.example.mvvm.utils.VpnCheckUtil;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b5\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bR\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u000bR\u001a\u0010\u001a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR\u001a\u0010\u001d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u000bR\u001a\u0010#\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u000bR\u001a\u0010&\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\t\"\u0004\b(\u0010\u000bR\u001a\u0010)\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR\u001a\u0010,\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR\u001a\u0010/\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\t\"\u0004\b0\u0010\u000bR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\t\"\u0004\b3\u0010\u000bR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\t\"\u0004\b6\u0010\u000bR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\t\"\u0004\b9\u0010\u000b¨\u0006:"}, d2 = {"Lcom/example/mvvm/baseNet/BaseRequest;", "Ljava/io/Serializable;", "<init>", "()V", "Method", "", "Infversion", "(Ljava/lang/String;Ljava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "setMethod", "(Ljava/lang/String;)V", "getInfversion", "setInfversion", "UID", "getUID", "setUID", "appv", "getAppv", "setAppv", "versioncode", "getVersioncode", "setVersioncode", "systemtype", "getSystemtype", "setSystemtype", "system", "getSystem", "setSystem", "i18n", "getI18n", "setI18n", "country", "getCountry", "setCountry", "sourceOrigin", "getSourceOrigin", "setSourceOrigin", "packageName", "getPackageName", "setPackageName", "npvState", "getNpvState", "setNpvState", "Key", "getKey", "setKey", "isOnline", "setOnline", "deviceCode", "getDeviceCode", "setDeviceCode", "identification", "getIdentification", "setIdentification", "installerPackageName", "getInstallerPackageName", "setInstallerPackageName", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseRequest implements Serializable {

    @NotNull
    private String Infversion;
    public String Key;
    public String Method;

    @NotNull
    private String UID;

    @NotNull
    private String appv;

    @NotNull
    private String country;

    @NotNull
    private String deviceCode;

    @NotNull
    private String i18n;

    @NotNull
    private String identification;

    @NotNull
    private String installerPackageName;

    @NotNull
    private String isOnline;

    @NotNull
    private String npvState;

    @NotNull
    private String packageName;

    @NotNull
    private String sourceOrigin;

    @NotNull
    private String system;

    @NotNull
    private String systemtype;

    @NotNull
    private String versioncode;

    public BaseRequest() {
        this.Infversion = "1.0";
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        this.UID = sb.toString();
        AppUtils appUtils = AppUtils.INSTANCE;
        NetHelper netHelper = NetHelper.INSTANCE;
        this.appv = appUtils.appVersionName(netHelper.getmContext());
        this.versioncode = appUtils.appVersionName(netHelper.getmContext());
        this.systemtype = "2";
        this.system = "2";
        this.i18n = appUtils.getAppLanguage();
        this.country = MMKVUtils.INSTANCE.getString("country", "");
        this.sourceOrigin = appUtils.appIsFromGooglePlay(netHelper.getmContext());
        this.packageName = appUtils.appPackageName(netHelper.getmContext());
        this.npvState = VpnCheckUtil.INSTANCE.isVpnUsed() ? "1" : "0";
        this.isOnline = "1";
        String strI1I = IL1Iii.I1I(netHelper.getmContext());
        Intrinsics.checkNotNullExpressionValue(strI1I, "getDeviceId(...)");
        this.deviceCode = strI1I;
        this.identification = strI1I;
        this.installerPackageName = appUtils.getInstallerPackageName(netHelper.getmContext());
    }

    @NotNull
    public final String getAppv() {
        return this.appv;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getDeviceCode() {
        return this.deviceCode;
    }

    @NotNull
    public final String getI18n() {
        return this.i18n;
    }

    @NotNull
    public final String getIdentification() {
        return this.identification;
    }

    @NotNull
    public final String getInfversion() {
        return this.Infversion;
    }

    @NotNull
    public final String getInstallerPackageName() {
        return this.installerPackageName;
    }

    @NotNull
    public final String getKey() {
        String str = this.Key;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("Key");
        return null;
    }

    @NotNull
    public final String getMethod() {
        String str = this.Method;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("Method");
        return null;
    }

    @NotNull
    public final String getNpvState() {
        return this.npvState;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final String getSourceOrigin() {
        return this.sourceOrigin;
    }

    @NotNull
    public final String getSystem() {
        return this.system;
    }

    @NotNull
    public final String getSystemtype() {
        return this.systemtype;
    }

    @NotNull
    public final String getUID() {
        return this.UID;
    }

    @NotNull
    public final String getVersioncode() {
        return this.versioncode;
    }

    @NotNull
    /* JADX INFO: renamed from: isOnline, reason: from getter */
    public final String getIsOnline() {
        return this.isOnline;
    }

    public final void setAppv(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appv = str;
    }

    public final void setCountry(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.country = str;
    }

    public final void setDeviceCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceCode = str;
    }

    public final void setI18n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i18n = str;
    }

    public final void setIdentification(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.identification = str;
    }

    public final void setInfversion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Infversion = str;
    }

    public final void setInstallerPackageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.installerPackageName = str;
    }

    public final void setKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Key = str;
    }

    public final void setMethod(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.Method = str;
    }

    public final void setNpvState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.npvState = str;
    }

    public final void setOnline(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isOnline = str;
    }

    public final void setPackageName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageName = str;
    }

    public final void setSourceOrigin(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceOrigin = str;
    }

    public final void setSystem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.system = str;
    }

    public final void setSystemtype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.systemtype = str;
    }

    public final void setUID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.UID = str;
    }

    public final void setVersioncode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.versioncode = str;
    }

    public BaseRequest(@NotNull String Method, @NotNull String Infversion) {
        Intrinsics.checkNotNullParameter(Method, "Method");
        Intrinsics.checkNotNullParameter(Infversion, "Infversion");
        this.Infversion = "1.0";
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        this.UID = sb.toString();
        AppUtils appUtils = AppUtils.INSTANCE;
        NetHelper netHelper = NetHelper.INSTANCE;
        this.appv = appUtils.appVersionName(netHelper.getmContext());
        this.versioncode = appUtils.appVersionName(netHelper.getmContext());
        this.systemtype = "2";
        this.system = "2";
        this.i18n = appUtils.getAppLanguage();
        this.country = MMKVUtils.INSTANCE.getString("country", "");
        this.sourceOrigin = appUtils.appIsFromGooglePlay(netHelper.getmContext());
        this.packageName = appUtils.appPackageName(netHelper.getmContext());
        this.npvState = VpnCheckUtil.INSTANCE.isVpnUsed() ? "1" : "0";
        this.isOnline = "1";
        String strI1I = IL1Iii.I1I(netHelper.getmContext());
        Intrinsics.checkNotNullExpressionValue(strI1I, "getDeviceId(...)");
        this.deviceCode = strI1I;
        this.identification = strI1I;
        this.installerPackageName = appUtils.getInstallerPackageName(netHelper.getmContext());
        setMethod(Method);
        this.Infversion = Infversion;
    }

    public /* synthetic */ BaseRequest(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "1.0" : str2);
    }
}
