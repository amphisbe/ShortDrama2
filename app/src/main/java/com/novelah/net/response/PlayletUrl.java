package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lcom/novelah/net/response/PlayletUrl;", "Ljava/io/Serializable;", "playletEpisodesId", "", "episodesUrl", "", "episodesQuality", "vodId", "playAuthToken", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlayletEpisodesId", "()J", "setPlayletEpisodesId", "(J)V", "getEpisodesUrl", "()Ljava/lang/String;", "setEpisodesUrl", "(Ljava/lang/String;)V", "getEpisodesQuality", "setEpisodesQuality", "getVodId", "setVodId", "getPlayAuthToken", "setPlayAuthToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlayletUrl implements Serializable {

    @NotNull
    private String episodesQuality;

    @NotNull
    private String episodesUrl;

    @NotNull
    private String playAuthToken;
    private long playletEpisodesId;

    @NotNull
    private String vodId;

    public static /* synthetic */ PlayletUrl copy$default(PlayletUrl playletUrl, long j, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = playletUrl.playletEpisodesId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = playletUrl.episodesUrl;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = playletUrl.episodesQuality;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = playletUrl.vodId;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = playletUrl.playAuthToken;
        }
        return playletUrl.copy(j2, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEpisodesUrl() {
        return this.episodesUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVodId() {
        return this.vodId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlayAuthToken() {
        return this.playAuthToken;
    }

    @NotNull
    public final PlayletUrl copy(long playletEpisodesId, @NotNull String episodesUrl, @NotNull String episodesQuality, @NotNull String vodId, @NotNull String playAuthToken) {
        Intrinsics.checkNotNullParameter(episodesUrl, "episodesUrl");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(vodId, "vodId");
        Intrinsics.checkNotNullParameter(playAuthToken, "playAuthToken");
        return new PlayletUrl(playletEpisodesId, episodesUrl, episodesQuality, vodId, playAuthToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayletUrl)) {
            return false;
        }
        PlayletUrl playletUrl = (PlayletUrl) other;
        return this.playletEpisodesId == playletUrl.playletEpisodesId && Intrinsics.areEqual(this.episodesUrl, playletUrl.episodesUrl) && Intrinsics.areEqual(this.episodesQuality, playletUrl.episodesQuality) && Intrinsics.areEqual(this.vodId, playletUrl.vodId) && Intrinsics.areEqual(this.playAuthToken, playletUrl.playAuthToken);
    }

    public int hashCode() {
        return (((((((IL1Iii.IL1Iii(this.playletEpisodesId) * 31) + this.episodesUrl.hashCode()) * 31) + this.episodesQuality.hashCode()) * 31) + this.vodId.hashCode()) * 31) + this.playAuthToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlayletUrl(playletEpisodesId=" + this.playletEpisodesId + ", episodesUrl=" + this.episodesUrl + ", episodesQuality=" + this.episodesQuality + ", vodId=" + this.vodId + ", playAuthToken=" + this.playAuthToken + ")";
    }

    public PlayletUrl(long j, @NotNull String episodesUrl, @NotNull String episodesQuality, @NotNull String vodId, @NotNull String playAuthToken) {
        Intrinsics.checkNotNullParameter(episodesUrl, "episodesUrl");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(vodId, "vodId");
        Intrinsics.checkNotNullParameter(playAuthToken, "playAuthToken");
        this.playletEpisodesId = j;
        this.episodesUrl = episodesUrl;
        this.episodesQuality = episodesQuality;
        this.vodId = vodId;
        this.playAuthToken = playAuthToken;
    }

    @NotNull
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    @NotNull
    public final String getEpisodesUrl() {
        return this.episodesUrl;
    }

    @NotNull
    public final String getPlayAuthToken() {
        return this.playAuthToken;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    @NotNull
    public final String getVodId() {
        return this.vodId;
    }

    public final void setEpisodesQuality(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesQuality = str;
    }

    public final void setEpisodesUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesUrl = str;
    }

    public final void setPlayAuthToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playAuthToken = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setVodId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vodId = str;
    }
}
