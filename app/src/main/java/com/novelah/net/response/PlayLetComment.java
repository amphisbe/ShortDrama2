package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\t\u0010>\u001a\u00020\bHÆ\u0003J\t\u0010?\u001a\u00020\bHÆ\u0003J\t\u0010@\u001a\u00020\bHÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u008b\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001J\u0013\u0010C\u001a\u00020\r2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0003HÖ\u0001J\t\u0010F\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010)\"\u0004\b,\u0010+R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001c¨\u0006G"}, d2 = {"Lcom/novelah/net/response/PlayLetComment;", "", "episodesCommentId", "", "playletId", "", "playletEpisodesId", "content", "", "setTop", "commendTime", "zanNum", "isSelf", "", "isZan", "nickName", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "userId", "lastClickTime", "<init>", "(IJJLjava/lang/String;ILjava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getEpisodesCommentId", "()I", "setEpisodesCommentId", "(I)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "getSetTop", "setSetTop", "getCommendTime", "setCommendTime", "getZanNum", "setZanNum", "()Z", "setSelf", "(Z)V", "setZan", "getNickName", "setNickName", "getPhoto", "setPhoto", "getUserId", "setUserId", "getLastClickTime", "setLastClickTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlayLetComment {

    @NotNull
    private String commendTime;

    @NotNull
    private String content;
    private int episodesCommentId;
    private boolean isSelf;
    private boolean isZan;
    private long lastClickTime;

    @NotNull
    private String nickName;

    @NotNull
    private String photo;
    private long playletEpisodesId;
    private long playletId;
    private int setTop;

    @NotNull
    private String userId;
    private int zanNum;

    public PlayLetComment(int i, long j, long j2, @NotNull String content, int i2, @NotNull String commendTime, int i3, boolean z, boolean z2, @NotNull String nickName, @NotNull String photo, @NotNull String userId, long j3) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(commendTime, "commendTime");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.episodesCommentId = i;
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.content = content;
        this.setTop = i2;
        this.commendTime = commendTime;
        this.zanNum = i3;
        this.isSelf = z;
        this.isZan = z2;
        this.nickName = nickName;
        this.photo = photo;
        this.userId = userId;
        this.lastClickTime = j3;
    }

    public static /* synthetic */ PlayLetComment copy$default(PlayLetComment playLetComment, int i, long j, long j2, String str, int i2, String str2, int i3, boolean z, boolean z2, String str3, String str4, String str5, long j3, int i4, Object obj) {
        long j4;
        int i5;
        int i6 = (i4 & 1) != 0 ? playLetComment.episodesCommentId : i;
        long j5 = (i4 & 2) != 0 ? playLetComment.playletId : j;
        long j6 = (i4 & 4) != 0 ? playLetComment.playletEpisodesId : j2;
        String str6 = (i4 & 8) != 0 ? playLetComment.content : str;
        int i7 = (i4 & 16) != 0 ? playLetComment.setTop : i2;
        String str7 = (i4 & 32) != 0 ? playLetComment.commendTime : str2;
        int i8 = (i4 & 64) != 0 ? playLetComment.zanNum : i3;
        boolean z3 = (i4 & 128) != 0 ? playLetComment.isSelf : z;
        boolean z4 = (i4 & 256) != 0 ? playLetComment.isZan : z2;
        String str8 = (i4 & 512) != 0 ? playLetComment.nickName : str3;
        String str9 = (i4 & 1024) != 0 ? playLetComment.photo : str4;
        String str10 = (i4 & 2048) != 0 ? playLetComment.userId : str5;
        if ((i4 & 4096) != 0) {
            i5 = i6;
            j4 = playLetComment.lastClickTime;
        } else {
            j4 = j3;
            i5 = i6;
        }
        return playLetComment.copy(i5, j5, j6, str6, i7, str7, i8, z3, z4, str8, str9, str10, j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getEpisodesCommentId() {
        return this.episodesCommentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getLastClickTime() {
        return this.lastClickTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSetTop() {
        return this.setTop;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCommendTime() {
        return this.commendTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getZanNum() {
        return this.zanNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSelf() {
        return this.isSelf;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsZan() {
        return this.isZan;
    }

    @NotNull
    public final PlayLetComment copy(int episodesCommentId, long playletId, long playletEpisodesId, @NotNull String content, int setTop, @NotNull String commendTime, int zanNum, boolean isSelf, boolean isZan, @NotNull String nickName, @NotNull String photo, @NotNull String userId, long lastClickTime) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(commendTime, "commendTime");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new PlayLetComment(episodesCommentId, playletId, playletEpisodesId, content, setTop, commendTime, zanNum, isSelf, isZan, nickName, photo, userId, lastClickTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayLetComment)) {
            return false;
        }
        PlayLetComment playLetComment = (PlayLetComment) other;
        return this.episodesCommentId == playLetComment.episodesCommentId && this.playletId == playLetComment.playletId && this.playletEpisodesId == playLetComment.playletEpisodesId && Intrinsics.areEqual(this.content, playLetComment.content) && this.setTop == playLetComment.setTop && Intrinsics.areEqual(this.commendTime, playLetComment.commendTime) && this.zanNum == playLetComment.zanNum && this.isSelf == playLetComment.isSelf && this.isZan == playLetComment.isZan && Intrinsics.areEqual(this.nickName, playLetComment.nickName) && Intrinsics.areEqual(this.photo, playLetComment.photo) && Intrinsics.areEqual(this.userId, playLetComment.userId) && this.lastClickTime == playLetComment.lastClickTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.episodesCommentId * 31) + IL1Iii.IL1Iii(this.playletId)) * 31) + IL1Iii.IL1Iii(this.playletEpisodesId)) * 31) + this.content.hashCode()) * 31) + this.setTop) * 31) + this.commendTime.hashCode()) * 31) + this.zanNum) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.isSelf)) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.isZan)) * 31) + this.nickName.hashCode()) * 31) + this.photo.hashCode()) * 31) + this.userId.hashCode()) * 31) + IL1Iii.IL1Iii(this.lastClickTime);
    }

    @NotNull
    public String toString() {
        return "PlayLetComment(episodesCommentId=" + this.episodesCommentId + ", playletId=" + this.playletId + ", playletEpisodesId=" + this.playletEpisodesId + ", content=" + this.content + ", setTop=" + this.setTop + ", commendTime=" + this.commendTime + ", zanNum=" + this.zanNum + ", isSelf=" + this.isSelf + ", isZan=" + this.isZan + ", nickName=" + this.nickName + ", photo=" + this.photo + ", userId=" + this.userId + ", lastClickTime=" + this.lastClickTime + ")";
    }

    @NotNull
    public final String getCommendTime() {
        return this.commendTime;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getEpisodesCommentId() {
        return this.episodesCommentId;
    }

    public final long getLastClickTime() {
        return this.lastClickTime;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final int getSetTop() {
        return this.setTop;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final int getZanNum() {
        return this.zanNum;
    }

    public final boolean isSelf() {
        return this.isSelf;
    }

    public final boolean isZan() {
        return this.isZan;
    }

    public final void setCommendTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commendTime = str;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setEpisodesCommentId(int i) {
        this.episodesCommentId = i;
    }

    public final void setLastClickTime(long j) {
        this.lastClickTime = j;
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickName = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setSelf(boolean z) {
        this.isSelf = z;
    }

    public final void setSetTop(int i) {
        this.setTop = i;
    }

    public final void setUserId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public final void setZan(boolean z) {
        this.isZan = z;
    }

    public final void setZanNum(int i) {
        this.zanNum = i;
    }

    public /* synthetic */ PlayLetComment(int i, long j, long j2, String str, int i2, String str2, int i3, boolean z, boolean z2, String str3, String str4, String str5, long j3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, str, i2, str2, i3, (i4 & 128) != 0 ? false : z, (i4 & 256) != 0 ? false : z2, str3, str4, str5, (i4 & 4096) != 0 ? 0L : j3);
    }
}
