package com.novelah.net.response;

import com.example.mvvm.utils.MainConstant;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003Jw\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0011\"\u0004\b&\u0010\u0013¨\u00069"}, d2 = {"Lcom/novelah/net/response/CheckVersionRes;", "", "name", "", "code", "intro", "url", "important", "updatetype", "apkurl", "rewardGold", MainConstant.h5Version, "h5CacheClearState", "isShowWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getCode", "setCode", "getIntro", "setIntro", "getUrl", "setUrl", "getImportant", "setImportant", "getUpdatetype", "setUpdatetype", "getApkurl", "setApkurl", "getRewardGold", "setRewardGold", "getH5Version", "setH5Version", "getH5CacheClearState", "setH5CacheClearState", "setShowWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckVersionRes {

    @NotNull
    private String apkurl;

    @NotNull
    private String code;

    @NotNull
    private String h5CacheClearState;

    @NotNull
    private String h5Version;

    @NotNull
    private String important;

    @NotNull
    private String intro;

    @NotNull
    private String isShowWindow;

    @NotNull
    private String name;

    @NotNull
    private String rewardGold;

    @NotNull
    private String updatetype;

    @NotNull
    private String url;

    public static /* synthetic */ CheckVersionRes copy$default(CheckVersionRes checkVersionRes, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkVersionRes.name;
        }
        if ((i & 2) != 0) {
            str2 = checkVersionRes.code;
        }
        if ((i & 4) != 0) {
            str3 = checkVersionRes.intro;
        }
        if ((i & 8) != 0) {
            str4 = checkVersionRes.url;
        }
        if ((i & 16) != 0) {
            str5 = checkVersionRes.important;
        }
        if ((i & 32) != 0) {
            str6 = checkVersionRes.updatetype;
        }
        if ((i & 64) != 0) {
            str7 = checkVersionRes.apkurl;
        }
        if ((i & 128) != 0) {
            str8 = checkVersionRes.rewardGold;
        }
        if ((i & 256) != 0) {
            str9 = checkVersionRes.h5Version;
        }
        if ((i & 512) != 0) {
            str10 = checkVersionRes.h5CacheClearState;
        }
        if ((i & 1024) != 0) {
            str11 = checkVersionRes.isShowWindow;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return checkVersionRes.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getH5CacheClearState() {
        return this.h5CacheClearState;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getIsShowWindow() {
        return this.isShowWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIntro() {
        return this.intro;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImportant() {
        return this.important;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpdatetype() {
        return this.updatetype;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getApkurl() {
        return this.apkurl;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getH5Version() {
        return this.h5Version;
    }

    @NotNull
    public final CheckVersionRes copy(@NotNull String name, @NotNull String code, @NotNull String intro, @NotNull String url, @NotNull String important, @NotNull String updatetype, @NotNull String apkurl, @NotNull String rewardGold, @NotNull String h5Version, @NotNull String h5CacheClearState, @NotNull String isShowWindow) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(intro, "intro");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(important, "important");
        Intrinsics.checkNotNullParameter(updatetype, "updatetype");
        Intrinsics.checkNotNullParameter(apkurl, "apkurl");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(h5Version, "h5Version");
        Intrinsics.checkNotNullParameter(h5CacheClearState, "h5CacheClearState");
        Intrinsics.checkNotNullParameter(isShowWindow, "isShowWindow");
        return new CheckVersionRes(name, code, intro, url, important, updatetype, apkurl, rewardGold, h5Version, h5CacheClearState, isShowWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckVersionRes)) {
            return false;
        }
        CheckVersionRes checkVersionRes = (CheckVersionRes) other;
        return Intrinsics.areEqual(this.name, checkVersionRes.name) && Intrinsics.areEqual(this.code, checkVersionRes.code) && Intrinsics.areEqual(this.intro, checkVersionRes.intro) && Intrinsics.areEqual(this.url, checkVersionRes.url) && Intrinsics.areEqual(this.important, checkVersionRes.important) && Intrinsics.areEqual(this.updatetype, checkVersionRes.updatetype) && Intrinsics.areEqual(this.apkurl, checkVersionRes.apkurl) && Intrinsics.areEqual(this.rewardGold, checkVersionRes.rewardGold) && Intrinsics.areEqual(this.h5Version, checkVersionRes.h5Version) && Intrinsics.areEqual(this.h5CacheClearState, checkVersionRes.h5CacheClearState) && Intrinsics.areEqual(this.isShowWindow, checkVersionRes.isShowWindow);
    }

    public int hashCode() {
        return (((((((((((((((((((this.name.hashCode() * 31) + this.code.hashCode()) * 31) + this.intro.hashCode()) * 31) + this.url.hashCode()) * 31) + this.important.hashCode()) * 31) + this.updatetype.hashCode()) * 31) + this.apkurl.hashCode()) * 31) + this.rewardGold.hashCode()) * 31) + this.h5Version.hashCode()) * 31) + this.h5CacheClearState.hashCode()) * 31) + this.isShowWindow.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckVersionRes(name=" + this.name + ", code=" + this.code + ", intro=" + this.intro + ", url=" + this.url + ", important=" + this.important + ", updatetype=" + this.updatetype + ", apkurl=" + this.apkurl + ", rewardGold=" + this.rewardGold + ", h5Version=" + this.h5Version + ", h5CacheClearState=" + this.h5CacheClearState + ", isShowWindow=" + this.isShowWindow + ")";
    }

    public CheckVersionRes(@NotNull String name, @NotNull String code, @NotNull String intro, @NotNull String url, @NotNull String important, @NotNull String updatetype, @NotNull String apkurl, @NotNull String rewardGold, @NotNull String h5Version, @NotNull String h5CacheClearState, @NotNull String isShowWindow) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(intro, "intro");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(important, "important");
        Intrinsics.checkNotNullParameter(updatetype, "updatetype");
        Intrinsics.checkNotNullParameter(apkurl, "apkurl");
        Intrinsics.checkNotNullParameter(rewardGold, "rewardGold");
        Intrinsics.checkNotNullParameter(h5Version, "h5Version");
        Intrinsics.checkNotNullParameter(h5CacheClearState, "h5CacheClearState");
        Intrinsics.checkNotNullParameter(isShowWindow, "isShowWindow");
        this.name = name;
        this.code = code;
        this.intro = intro;
        this.url = url;
        this.important = important;
        this.updatetype = updatetype;
        this.apkurl = apkurl;
        this.rewardGold = rewardGold;
        this.h5Version = h5Version;
        this.h5CacheClearState = h5CacheClearState;
        this.isShowWindow = isShowWindow;
    }

    @NotNull
    public final String getApkurl() {
        return this.apkurl;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getH5CacheClearState() {
        return this.h5CacheClearState;
    }

    @NotNull
    public final String getH5Version() {
        return this.h5Version;
    }

    @NotNull
    public final String getImportant() {
        return this.important;
    }

    @NotNull
    public final String getIntro() {
        return this.intro;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getRewardGold() {
        return this.rewardGold;
    }

    @NotNull
    public final String getUpdatetype() {
        return this.updatetype;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String isShowWindow() {
        return this.isShowWindow;
    }

    public final void setApkurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apkurl = str;
    }

    public final void setCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setH5CacheClearState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h5CacheClearState = str;
    }

    public final void setH5Version(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h5Version = str;
    }

    public final void setImportant(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.important = str;
    }

    public final void setIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.intro = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setRewardGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rewardGold = str;
    }

    public final void setShowWindow(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isShowWindow = str;
    }

    public final void setUpdatetype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updatetype = str;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
