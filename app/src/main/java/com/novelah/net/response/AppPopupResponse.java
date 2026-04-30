package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003Jm\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u00020\bHÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001d¨\u00068"}, d2 = {"Lcom/novelah/net/response/AppPopupResponse;", "", "popid", "", "popcontent", "proptype", "popurl", "poprate", "", "begintime", "endtime", "extra", "mustJumpTo", "morePopup", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getPopid", "()Ljava/lang/String;", "setPopid", "(Ljava/lang/String;)V", "getPopcontent", "setPopcontent", "getProptype", "setProptype", "getPopurl", "setPopurl", "getPoprate", "()I", "setPoprate", "(I)V", "getBegintime", "setBegintime", "getEndtime", "setEndtime", "getExtra", "setExtra", "getMustJumpTo", "setMustJumpTo", "getMorePopup", "setMorePopup", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppPopupResponse {

    @NotNull
    private String begintime;

    @NotNull
    private String endtime;

    @NotNull
    private String extra;
    private int morePopup;
    private int mustJumpTo;

    @NotNull
    private String popcontent;

    @NotNull
    private String popid;
    private int poprate;

    @NotNull
    private String popurl;

    @NotNull
    private String proptype;

    public static /* synthetic */ AppPopupResponse copy$default(AppPopupResponse appPopupResponse, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = appPopupResponse.popid;
        }
        if ((i4 & 2) != 0) {
            str2 = appPopupResponse.popcontent;
        }
        if ((i4 & 4) != 0) {
            str3 = appPopupResponse.proptype;
        }
        if ((i4 & 8) != 0) {
            str4 = appPopupResponse.popurl;
        }
        if ((i4 & 16) != 0) {
            i = appPopupResponse.poprate;
        }
        if ((i4 & 32) != 0) {
            str5 = appPopupResponse.begintime;
        }
        if ((i4 & 64) != 0) {
            str6 = appPopupResponse.endtime;
        }
        if ((i4 & 128) != 0) {
            str7 = appPopupResponse.extra;
        }
        if ((i4 & 256) != 0) {
            i2 = appPopupResponse.mustJumpTo;
        }
        if ((i4 & 512) != 0) {
            i3 = appPopupResponse.morePopup;
        }
        int i5 = i2;
        int i6 = i3;
        String str8 = str6;
        String str9 = str7;
        int i7 = i;
        String str10 = str5;
        return appPopupResponse.copy(str, str2, str3, str4, i7, str10, str8, str9, i5, i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPopid() {
        return this.popid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMorePopup() {
        return this.morePopup;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPopcontent() {
        return this.popcontent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProptype() {
        return this.proptype;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPopurl() {
        return this.popurl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPoprate() {
        return this.poprate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBegintime() {
        return this.begintime;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndtime() {
        return this.endtime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getMustJumpTo() {
        return this.mustJumpTo;
    }

    @NotNull
    public final AppPopupResponse copy(@NotNull String popid, @NotNull String popcontent, @NotNull String proptype, @NotNull String popurl, int poprate, @NotNull String begintime, @NotNull String endtime, @NotNull String extra, int mustJumpTo, int morePopup) {
        Intrinsics.checkNotNullParameter(popid, "popid");
        Intrinsics.checkNotNullParameter(popcontent, "popcontent");
        Intrinsics.checkNotNullParameter(proptype, "proptype");
        Intrinsics.checkNotNullParameter(popurl, "popurl");
        Intrinsics.checkNotNullParameter(begintime, "begintime");
        Intrinsics.checkNotNullParameter(endtime, "endtime");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new AppPopupResponse(popid, popcontent, proptype, popurl, poprate, begintime, endtime, extra, mustJumpTo, morePopup);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppPopupResponse)) {
            return false;
        }
        AppPopupResponse appPopupResponse = (AppPopupResponse) other;
        return Intrinsics.areEqual(this.popid, appPopupResponse.popid) && Intrinsics.areEqual(this.popcontent, appPopupResponse.popcontent) && Intrinsics.areEqual(this.proptype, appPopupResponse.proptype) && Intrinsics.areEqual(this.popurl, appPopupResponse.popurl) && this.poprate == appPopupResponse.poprate && Intrinsics.areEqual(this.begintime, appPopupResponse.begintime) && Intrinsics.areEqual(this.endtime, appPopupResponse.endtime) && Intrinsics.areEqual(this.extra, appPopupResponse.extra) && this.mustJumpTo == appPopupResponse.mustJumpTo && this.morePopup == appPopupResponse.morePopup;
    }

    public int hashCode() {
        return (((((((((((((((((this.popid.hashCode() * 31) + this.popcontent.hashCode()) * 31) + this.proptype.hashCode()) * 31) + this.popurl.hashCode()) * 31) + this.poprate) * 31) + this.begintime.hashCode()) * 31) + this.endtime.hashCode()) * 31) + this.extra.hashCode()) * 31) + this.mustJumpTo) * 31) + this.morePopup;
    }

    @NotNull
    public String toString() {
        return "AppPopupResponse(popid=" + this.popid + ", popcontent=" + this.popcontent + ", proptype=" + this.proptype + ", popurl=" + this.popurl + ", poprate=" + this.poprate + ", begintime=" + this.begintime + ", endtime=" + this.endtime + ", extra=" + this.extra + ", mustJumpTo=" + this.mustJumpTo + ", morePopup=" + this.morePopup + ")";
    }

    public AppPopupResponse(@NotNull String popid, @NotNull String popcontent, @NotNull String proptype, @NotNull String popurl, int i, @NotNull String begintime, @NotNull String endtime, @NotNull String extra, int i2, int i3) {
        Intrinsics.checkNotNullParameter(popid, "popid");
        Intrinsics.checkNotNullParameter(popcontent, "popcontent");
        Intrinsics.checkNotNullParameter(proptype, "proptype");
        Intrinsics.checkNotNullParameter(popurl, "popurl");
        Intrinsics.checkNotNullParameter(begintime, "begintime");
        Intrinsics.checkNotNullParameter(endtime, "endtime");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.popid = popid;
        this.popcontent = popcontent;
        this.proptype = proptype;
        this.popurl = popurl;
        this.poprate = i;
        this.begintime = begintime;
        this.endtime = endtime;
        this.extra = extra;
        this.mustJumpTo = i2;
        this.morePopup = i3;
    }

    @NotNull
    public final String getBegintime() {
        return this.begintime;
    }

    @NotNull
    public final String getEndtime() {
        return this.endtime;
    }

    @NotNull
    public final String getExtra() {
        return this.extra;
    }

    public final int getMorePopup() {
        return this.morePopup;
    }

    public final int getMustJumpTo() {
        return this.mustJumpTo;
    }

    @NotNull
    public final String getPopcontent() {
        return this.popcontent;
    }

    @NotNull
    public final String getPopid() {
        return this.popid;
    }

    public final int getPoprate() {
        return this.poprate;
    }

    @NotNull
    public final String getPopurl() {
        return this.popurl;
    }

    @NotNull
    public final String getProptype() {
        return this.proptype;
    }

    public final void setBegintime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.begintime = str;
    }

    public final void setEndtime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.endtime = str;
    }

    public final void setExtra(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setMorePopup(int i) {
        this.morePopup = i;
    }

    public final void setMustJumpTo(int i) {
        this.mustJumpTo = i;
    }

    public final void setPopcontent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.popcontent = str;
    }

    public final void setPopid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.popid = str;
    }

    public final void setPoprate(int i) {
        this.poprate = i;
    }

    public final void setPopurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.popurl = str;
    }

    public final void setProptype(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.proptype = str;
    }
}
