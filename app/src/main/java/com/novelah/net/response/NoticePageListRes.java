package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003Jw\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u0006:"}, d2 = {"Lcom/novelah/net/response/NoticePageListRes;", "", "articleid", "", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "title", "summary", "showurl", "enterurl", "isread", "jumpto", "createtime", "createtimeformat", "extra", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getArticleid", "()Ljava/lang/String;", "setArticleid", "(Ljava/lang/String;)V", "getPhoto", "setPhoto", "getTitle", "setTitle", "getSummary", "setSummary", "getShowurl", "setShowurl", "getEnterurl", "setEnterurl", "getIsread", "setIsread", "getJumpto", "setJumpto", "getCreatetime", "setCreatetime", "getCreatetimeformat", "setCreatetimeformat", "getExtra", "setExtra", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NoticePageListRes {

    @NotNull
    private String articleid;

    @NotNull
    private String createtime;

    @NotNull
    private String createtimeformat;

    @NotNull
    private String enterurl;

    @NotNull
    private String extra;

    @NotNull
    private String isread;

    @NotNull
    private String jumpto;

    @NotNull
    private String photo;

    @NotNull
    private String showurl;

    @NotNull
    private String summary;

    @NotNull
    private String title;

    public static /* synthetic */ NoticePageListRes copy$default(NoticePageListRes noticePageListRes, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noticePageListRes.articleid;
        }
        if ((i & 2) != 0) {
            str2 = noticePageListRes.photo;
        }
        if ((i & 4) != 0) {
            str3 = noticePageListRes.title;
        }
        if ((i & 8) != 0) {
            str4 = noticePageListRes.summary;
        }
        if ((i & 16) != 0) {
            str5 = noticePageListRes.showurl;
        }
        if ((i & 32) != 0) {
            str6 = noticePageListRes.enterurl;
        }
        if ((i & 64) != 0) {
            str7 = noticePageListRes.isread;
        }
        if ((i & 128) != 0) {
            str8 = noticePageListRes.jumpto;
        }
        if ((i & 256) != 0) {
            str9 = noticePageListRes.createtime;
        }
        if ((i & 512) != 0) {
            str10 = noticePageListRes.createtimeformat;
        }
        if ((i & 1024) != 0) {
            str11 = noticePageListRes.extra;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str5;
        String str19 = str3;
        return noticePageListRes.copy(str, str2, str19, str4, str18, str16, str17, str14, str15, str12, str13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArticleid() {
        return this.articleid;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreatetimeformat() {
        return this.createtimeformat;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShowurl() {
        return this.showurl;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEnterurl() {
        return this.enterurl;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIsread() {
        return this.isread;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getJumpto() {
        return this.jumpto;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCreatetime() {
        return this.createtime;
    }

    @NotNull
    public final NoticePageListRes copy(@NotNull String articleid, @NotNull String photo, @NotNull String title, @NotNull String summary, @NotNull String showurl, @NotNull String enterurl, @NotNull String isread, @NotNull String jumpto, @NotNull String createtime, @NotNull String createtimeformat, @NotNull String extra) {
        Intrinsics.checkNotNullParameter(articleid, "articleid");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(showurl, "showurl");
        Intrinsics.checkNotNullParameter(enterurl, "enterurl");
        Intrinsics.checkNotNullParameter(isread, "isread");
        Intrinsics.checkNotNullParameter(jumpto, "jumpto");
        Intrinsics.checkNotNullParameter(createtime, "createtime");
        Intrinsics.checkNotNullParameter(createtimeformat, "createtimeformat");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new NoticePageListRes(articleid, photo, title, summary, showurl, enterurl, isread, jumpto, createtime, createtimeformat, extra);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticePageListRes)) {
            return false;
        }
        NoticePageListRes noticePageListRes = (NoticePageListRes) other;
        return Intrinsics.areEqual(this.articleid, noticePageListRes.articleid) && Intrinsics.areEqual(this.photo, noticePageListRes.photo) && Intrinsics.areEqual(this.title, noticePageListRes.title) && Intrinsics.areEqual(this.summary, noticePageListRes.summary) && Intrinsics.areEqual(this.showurl, noticePageListRes.showurl) && Intrinsics.areEqual(this.enterurl, noticePageListRes.enterurl) && Intrinsics.areEqual(this.isread, noticePageListRes.isread) && Intrinsics.areEqual(this.jumpto, noticePageListRes.jumpto) && Intrinsics.areEqual(this.createtime, noticePageListRes.createtime) && Intrinsics.areEqual(this.createtimeformat, noticePageListRes.createtimeformat) && Intrinsics.areEqual(this.extra, noticePageListRes.extra);
    }

    public int hashCode() {
        return (((((((((((((((((((this.articleid.hashCode() * 31) + this.photo.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.showurl.hashCode()) * 31) + this.enterurl.hashCode()) * 31) + this.isread.hashCode()) * 31) + this.jumpto.hashCode()) * 31) + this.createtime.hashCode()) * 31) + this.createtimeformat.hashCode()) * 31) + this.extra.hashCode();
    }

    @NotNull
    public String toString() {
        return "NoticePageListRes(articleid=" + this.articleid + ", photo=" + this.photo + ", title=" + this.title + ", summary=" + this.summary + ", showurl=" + this.showurl + ", enterurl=" + this.enterurl + ", isread=" + this.isread + ", jumpto=" + this.jumpto + ", createtime=" + this.createtime + ", createtimeformat=" + this.createtimeformat + ", extra=" + this.extra + ")";
    }

    public NoticePageListRes(@NotNull String articleid, @NotNull String photo, @NotNull String title, @NotNull String summary, @NotNull String showurl, @NotNull String enterurl, @NotNull String isread, @NotNull String jumpto, @NotNull String createtime, @NotNull String createtimeformat, @NotNull String extra) {
        Intrinsics.checkNotNullParameter(articleid, "articleid");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(showurl, "showurl");
        Intrinsics.checkNotNullParameter(enterurl, "enterurl");
        Intrinsics.checkNotNullParameter(isread, "isread");
        Intrinsics.checkNotNullParameter(jumpto, "jumpto");
        Intrinsics.checkNotNullParameter(createtime, "createtime");
        Intrinsics.checkNotNullParameter(createtimeformat, "createtimeformat");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.articleid = articleid;
        this.photo = photo;
        this.title = title;
        this.summary = summary;
        this.showurl = showurl;
        this.enterurl = enterurl;
        this.isread = isread;
        this.jumpto = jumpto;
        this.createtime = createtime;
        this.createtimeformat = createtimeformat;
        this.extra = extra;
    }

    @NotNull
    public final String getArticleid() {
        return this.articleid;
    }

    @NotNull
    public final String getCreatetime() {
        return this.createtime;
    }

    @NotNull
    public final String getCreatetimeformat() {
        return this.createtimeformat;
    }

    @NotNull
    public final String getEnterurl() {
        return this.enterurl;
    }

    @NotNull
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final String getIsread() {
        return this.isread;
    }

    @NotNull
    public final String getJumpto() {
        return this.jumpto;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    public final String getShowurl() {
        return this.showurl;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setArticleid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.articleid = str;
    }

    public final void setCreatetime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createtime = str;
    }

    public final void setCreatetimeformat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createtimeformat = str;
    }

    public final void setEnterurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterurl = str;
    }

    public final void setExtra(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setIsread(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isread = str;
    }

    public final void setJumpto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jumpto = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setShowurl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showurl = str;
    }

    public final void setSummary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
