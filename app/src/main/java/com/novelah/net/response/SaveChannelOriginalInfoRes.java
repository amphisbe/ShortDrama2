package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.example.mvvm.utils.MainConstant;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003Jm\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u00069"}, d2 = {"Lcom/novelah/net/response/SaveChannelOriginalInfoRes;", "", MainConstant.CHANNELCODE, "", MainConstant.GGC, "articleId", "clickGoldStr", "clickGold", "chapterId", "deviceInit", "playletId", "", "playletEpisodesId", "playletChannel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;)V", "getChannelCode", "()Ljava/lang/String;", "setChannelCode", "(Ljava/lang/String;)V", "getGgc", "setGgc", "getArticleId", "setArticleId", "getClickGoldStr", "setClickGoldStr", "getClickGold", "setClickGold", "getChapterId", "setChapterId", "getDeviceInit", "setDeviceInit", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "getPlayletChannel", "setPlayletChannel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SaveChannelOriginalInfoRes {

    @NotNull
    private String articleId;

    @NotNull
    private String channelCode;

    @NotNull
    private String chapterId;

    @NotNull
    private String clickGold;

    @NotNull
    private String clickGoldStr;

    @NotNull
    private String deviceInit;

    @NotNull
    private String ggc;

    @NotNull
    private String playletChannel;
    private long playletEpisodesId;
    private long playletId;

    public SaveChannelOriginalInfoRes(@NotNull String channelCode, @NotNull String ggc, @NotNull String articleId, @NotNull String clickGoldStr, @NotNull String clickGold, @NotNull String chapterId, @NotNull String deviceInit, long j, long j2, @NotNull String playletChannel) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(ggc, "ggc");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(clickGoldStr, "clickGoldStr");
        Intrinsics.checkNotNullParameter(clickGold, "clickGold");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(deviceInit, "deviceInit");
        Intrinsics.checkNotNullParameter(playletChannel, "playletChannel");
        this.channelCode = channelCode;
        this.ggc = ggc;
        this.articleId = articleId;
        this.clickGoldStr = clickGoldStr;
        this.clickGold = clickGold;
        this.chapterId = chapterId;
        this.deviceInit = deviceInit;
        this.playletId = j;
        this.playletEpisodesId = j2;
        this.playletChannel = playletChannel;
    }

    public static /* synthetic */ SaveChannelOriginalInfoRes copy$default(SaveChannelOriginalInfoRes saveChannelOriginalInfoRes, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = saveChannelOriginalInfoRes.channelCode;
        }
        if ((i & 2) != 0) {
            str2 = saveChannelOriginalInfoRes.ggc;
        }
        if ((i & 4) != 0) {
            str3 = saveChannelOriginalInfoRes.articleId;
        }
        if ((i & 8) != 0) {
            str4 = saveChannelOriginalInfoRes.clickGoldStr;
        }
        if ((i & 16) != 0) {
            str5 = saveChannelOriginalInfoRes.clickGold;
        }
        if ((i & 32) != 0) {
            str6 = saveChannelOriginalInfoRes.chapterId;
        }
        if ((i & 64) != 0) {
            str7 = saveChannelOriginalInfoRes.deviceInit;
        }
        if ((i & 128) != 0) {
            j = saveChannelOriginalInfoRes.playletId;
        }
        if ((i & 256) != 0) {
            j2 = saveChannelOriginalInfoRes.playletEpisodesId;
        }
        if ((i & 512) != 0) {
            str8 = saveChannelOriginalInfoRes.playletChannel;
        }
        String str9 = str8;
        long j3 = j2;
        long j4 = j;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return saveChannelOriginalInfoRes.copy(str, str2, str13, str4, str12, str10, str11, j4, j3, str9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPlayletChannel() {
        return this.playletChannel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGgc() {
        return this.ggc;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArticleId() {
        return this.articleId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClickGoldStr() {
        return this.clickGoldStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClickGold() {
        return this.clickGold;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceInit() {
        return this.deviceInit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    @NotNull
    public final SaveChannelOriginalInfoRes copy(@NotNull String channelCode, @NotNull String ggc, @NotNull String articleId, @NotNull String clickGoldStr, @NotNull String clickGold, @NotNull String chapterId, @NotNull String deviceInit, long playletId, long playletEpisodesId, @NotNull String playletChannel) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(ggc, "ggc");
        Intrinsics.checkNotNullParameter(articleId, "articleId");
        Intrinsics.checkNotNullParameter(clickGoldStr, "clickGoldStr");
        Intrinsics.checkNotNullParameter(clickGold, "clickGold");
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(deviceInit, "deviceInit");
        Intrinsics.checkNotNullParameter(playletChannel, "playletChannel");
        return new SaveChannelOriginalInfoRes(channelCode, ggc, articleId, clickGoldStr, clickGold, chapterId, deviceInit, playletId, playletEpisodesId, playletChannel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveChannelOriginalInfoRes)) {
            return false;
        }
        SaveChannelOriginalInfoRes saveChannelOriginalInfoRes = (SaveChannelOriginalInfoRes) other;
        return Intrinsics.areEqual(this.channelCode, saveChannelOriginalInfoRes.channelCode) && Intrinsics.areEqual(this.ggc, saveChannelOriginalInfoRes.ggc) && Intrinsics.areEqual(this.articleId, saveChannelOriginalInfoRes.articleId) && Intrinsics.areEqual(this.clickGoldStr, saveChannelOriginalInfoRes.clickGoldStr) && Intrinsics.areEqual(this.clickGold, saveChannelOriginalInfoRes.clickGold) && Intrinsics.areEqual(this.chapterId, saveChannelOriginalInfoRes.chapterId) && Intrinsics.areEqual(this.deviceInit, saveChannelOriginalInfoRes.deviceInit) && this.playletId == saveChannelOriginalInfoRes.playletId && this.playletEpisodesId == saveChannelOriginalInfoRes.playletEpisodesId && Intrinsics.areEqual(this.playletChannel, saveChannelOriginalInfoRes.playletChannel);
    }

    public int hashCode() {
        return (((((((((((((((((this.channelCode.hashCode() * 31) + this.ggc.hashCode()) * 31) + this.articleId.hashCode()) * 31) + this.clickGoldStr.hashCode()) * 31) + this.clickGold.hashCode()) * 31) + this.chapterId.hashCode()) * 31) + this.deviceInit.hashCode()) * 31) + IL1Iii.IL1Iii(this.playletId)) * 31) + IL1Iii.IL1Iii(this.playletEpisodesId)) * 31) + this.playletChannel.hashCode();
    }

    @NotNull
    public String toString() {
        return "SaveChannelOriginalInfoRes(channelCode=" + this.channelCode + ", ggc=" + this.ggc + ", articleId=" + this.articleId + ", clickGoldStr=" + this.clickGoldStr + ", clickGold=" + this.clickGold + ", chapterId=" + this.chapterId + ", deviceInit=" + this.deviceInit + ", playletId=" + this.playletId + ", playletEpisodesId=" + this.playletEpisodesId + ", playletChannel=" + this.playletChannel + ")";
    }

    @NotNull
    public final String getArticleId() {
        return this.articleId;
    }

    @NotNull
    public final String getChannelCode() {
        return this.channelCode;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getClickGold() {
        return this.clickGold;
    }

    @NotNull
    public final String getClickGoldStr() {
        return this.clickGoldStr;
    }

    @NotNull
    public final String getDeviceInit() {
        return this.deviceInit;
    }

    @NotNull
    public final String getGgc() {
        return this.ggc;
    }

    @NotNull
    public final String getPlayletChannel() {
        return this.playletChannel;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final void setArticleId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.articleId = str;
    }

    public final void setChannelCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelCode = str;
    }

    public final void setChapterId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.chapterId = str;
    }

    public final void setClickGold(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickGold = str;
    }

    public final void setClickGoldStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickGoldStr = str;
    }

    public final void setDeviceInit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceInit = str;
    }

    public final void setGgc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ggc = str;
    }

    public final void setPlayletChannel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playletChannel = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public /* synthetic */ SaveChannelOriginalInfoRes(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i & 128) != 0 ? 0L : j, (i & 256) != 0 ? 0L : j2, str8);
    }
}
