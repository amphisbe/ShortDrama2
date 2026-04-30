package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003Jk\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u0006HÖ\u0001J\t\u00108\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0019\"\u0004\b\"\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0019\"\u0004\b#\u0010\u001bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001f¨\u00069"}, d2 = {"Lcom/novelah/net/response/PlayletInfo;", "", "playletId", "", "playletEpisodesId", "episodesNo", "", "episodesName", "", "episodesPhoto", "isVip", "isUnlock", "playletUrlList", "", "Lcom/novelah/net/response/PlayletUrl;", "subtitlesUrl", "<init>", "(JJILjava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "getEpisodesNo", "()I", "setEpisodesNo", "(I)V", "getEpisodesName", "()Ljava/lang/String;", "setEpisodesName", "(Ljava/lang/String;)V", "getEpisodesPhoto", "setEpisodesPhoto", "setVip", "setUnlock", "getPlayletUrlList", "()Ljava/util/List;", "setPlayletUrlList", "(Ljava/util/List;)V", "getSubtitlesUrl", "setSubtitlesUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlayletInfo {

    @NotNull
    private String episodesName;
    private int episodesNo;

    @NotNull
    private String episodesPhoto;
    private int isUnlock;
    private int isVip;
    private long playletEpisodesId;
    private long playletId;

    @NotNull
    private List<PlayletUrl> playletUrlList;

    @Nullable
    private String subtitlesUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlayletInfo copy$default(PlayletInfo playletInfo, long j, long j2, int i, String str, String str2, int i2, int i3, List list, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = playletInfo.playletId;
        }
        return playletInfo.copy(j, (i4 & 2) != 0 ? playletInfo.playletEpisodesId : j2, (i4 & 4) != 0 ? playletInfo.episodesNo : i, (i4 & 8) != 0 ? playletInfo.episodesName : str, (i4 & 16) != 0 ? playletInfo.episodesPhoto : str2, (i4 & 32) != 0 ? playletInfo.isVip : i2, (i4 & 64) != 0 ? playletInfo.isUnlock : i3, (i4 & 128) != 0 ? playletInfo.playletUrlList : list, (i4 & 256) != 0 ? playletInfo.subtitlesUrl : str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEpisodesNo() {
        return this.episodesNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEpisodesName() {
        return this.episodesName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEpisodesPhoto() {
        return this.episodesPhoto;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIsVip() {
        return this.isVip;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIsUnlock() {
        return this.isUnlock;
    }

    @NotNull
    public final List<PlayletUrl> component8() {
        return this.playletUrlList;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubtitlesUrl() {
        return this.subtitlesUrl;
    }

    @NotNull
    public final PlayletInfo copy(long playletId, long playletEpisodesId, int episodesNo, @NotNull String episodesName, @NotNull String episodesPhoto, int isVip, int isUnlock, @NotNull List<PlayletUrl> playletUrlList, @Nullable String subtitlesUrl) {
        Intrinsics.checkNotNullParameter(episodesName, "episodesName");
        Intrinsics.checkNotNullParameter(episodesPhoto, "episodesPhoto");
        Intrinsics.checkNotNullParameter(playletUrlList, "playletUrlList");
        return new PlayletInfo(playletId, playletEpisodesId, episodesNo, episodesName, episodesPhoto, isVip, isUnlock, playletUrlList, subtitlesUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayletInfo)) {
            return false;
        }
        PlayletInfo playletInfo = (PlayletInfo) other;
        return this.playletId == playletInfo.playletId && this.playletEpisodesId == playletInfo.playletEpisodesId && this.episodesNo == playletInfo.episodesNo && Intrinsics.areEqual(this.episodesName, playletInfo.episodesName) && Intrinsics.areEqual(this.episodesPhoto, playletInfo.episodesPhoto) && this.isVip == playletInfo.isVip && this.isUnlock == playletInfo.isUnlock && Intrinsics.areEqual(this.playletUrlList, playletInfo.playletUrlList) && Intrinsics.areEqual(this.subtitlesUrl, playletInfo.subtitlesUrl);
    }

    public int hashCode() {
        int iIL1Iii = ((((((((((((((IL1Iii.IL1Iii(this.playletId) * 31) + IL1Iii.IL1Iii(this.playletEpisodesId)) * 31) + this.episodesNo) * 31) + this.episodesName.hashCode()) * 31) + this.episodesPhoto.hashCode()) * 31) + this.isVip) * 31) + this.isUnlock) * 31) + this.playletUrlList.hashCode()) * 31;
        String str = this.subtitlesUrl;
        return iIL1Iii + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PlayletInfo(playletId=" + this.playletId + ", playletEpisodesId=" + this.playletEpisodesId + ", episodesNo=" + this.episodesNo + ", episodesName=" + this.episodesName + ", episodesPhoto=" + this.episodesPhoto + ", isVip=" + this.isVip + ", isUnlock=" + this.isUnlock + ", playletUrlList=" + this.playletUrlList + ", subtitlesUrl=" + this.subtitlesUrl + ")";
    }

    public PlayletInfo(long j, long j2, int i, @NotNull String episodesName, @NotNull String episodesPhoto, int i2, int i3, @NotNull List<PlayletUrl> playletUrlList, @Nullable String str) {
        Intrinsics.checkNotNullParameter(episodesName, "episodesName");
        Intrinsics.checkNotNullParameter(episodesPhoto, "episodesPhoto");
        Intrinsics.checkNotNullParameter(playletUrlList, "playletUrlList");
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.episodesNo = i;
        this.episodesName = episodesName;
        this.episodesPhoto = episodesPhoto;
        this.isVip = i2;
        this.isUnlock = i3;
        this.playletUrlList = playletUrlList;
        this.subtitlesUrl = str;
    }

    @NotNull
    public final String getEpisodesName() {
        return this.episodesName;
    }

    public final int getEpisodesNo() {
        return this.episodesNo;
    }

    @NotNull
    public final String getEpisodesPhoto() {
        return this.episodesPhoto;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @NotNull
    public final List<PlayletUrl> getPlayletUrlList() {
        return this.playletUrlList;
    }

    @Nullable
    public final String getSubtitlesUrl() {
        return this.subtitlesUrl;
    }

    public final int isUnlock() {
        return this.isUnlock;
    }

    public final int isVip() {
        return this.isVip;
    }

    public final void setEpisodesName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesName = str;
    }

    public final void setEpisodesNo(int i) {
        this.episodesNo = i;
    }

    public final void setEpisodesPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesPhoto = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setPlayletUrlList(@NotNull List<PlayletUrl> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.playletUrlList = list;
    }

    public final void setSubtitlesUrl(@Nullable String str) {
        this.subtitlesUrl = str;
    }

    public final void setUnlock(int i) {
        this.isUnlock = i;
    }

    public final void setVip(int i) {
        this.isVip = i;
    }
}
