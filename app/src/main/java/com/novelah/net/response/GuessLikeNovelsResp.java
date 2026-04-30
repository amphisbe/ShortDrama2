package com.novelah.net.response;

import androidx.collection.IL1Iii;
import androidx.media3.common.C;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.novelah.util.EventUtils;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bl\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B£\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u000f\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u000f\u0012\u0006\u0010 \u001a\u00020\u0007\u0012\u0006\u0010!\u001a\u00020\u000f\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001d\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010(J\u0006\u0010o\u001a\u00020\u0007J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010s\u001a\u00020\u0007HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u000fHÆ\u0003J\t\u0010{\u001a\u00020\u0011HÆ\u0003J\t\u0010|\u001a\u00020\u0011HÆ\u0003J\t\u0010}\u001a\u00020\u0011HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u000fHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u000fHÆ\u0003J\u0010\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dHÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u000fHÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0007HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u000fHÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020$0\u001dHÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u000fHÆ\u0003JÄ\u0002\u0010\u008e\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020\u00032\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u000fHÆ\u0001J\u0016\u0010\u008f\u0001\u001a\u00020\u00112\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001HÖ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u000fHÖ\u0001J\n\u0010\u0093\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010*\"\u0004\b6\u0010,R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010*\"\u0004\b:\u0010,R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010*\"\u0004\b<\u0010,R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010*\"\u0004\b>\u0010,R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010*\"\u0004\b@\u0010,R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010HR\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010*\"\u0004\bN\u0010,R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u00102\"\u0004\bP\u00104R\u001a\u0010\u0016\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00102\"\u0004\bR\u00104R\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010*\"\u0004\bT\u0010,R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010*\"\u0004\bV\u0010,R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010*\"\u0004\bX\u0010,R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010B\"\u0004\bZ\u0010DR\u001a\u0010\u001b\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010B\"\u0004\b\\\u0010DR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010\u001f\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010B\"\u0004\bb\u0010DR\u001a\u0010 \u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u00102\"\u0004\bd\u00104R\u001a\u0010!\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010B\"\u0004\bf\u0010DR\u001a\u0010\"\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010*\"\u0004\bh\u0010,R \u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010^\"\u0004\bj\u0010`R\u001a\u0010%\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010*\"\u0004\bl\u0010,R\u001a\u0010&\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010B\"\u0004\bn\u0010D¨\u0006\u0094\u0001"}, d2 = {"Lcom/novelah/net/response/GuessLikeNovelsResp;", "Ljava/io/Serializable;", "musicSrc", "", "summary", "summaryTemp", "novelId", "", "authorId", "penName", "name", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "novelFeelCode", "recommend", "inBookshelf", "", "Showing", "", "collectAnimation", SafeDKWebAppInterface.c, "type", "playletId", "thirdPlayletId", "playletName", "fromChannel", "playletIntro", "playletSum", "episodesNo", "playletUrlList", "", "Lcom/novelah/net/response/PlayletUrl;", "playletCollect", "playletEpisodesId", "playletZan", "episodesQuality", "playletTagList", "Lcom/novelah/net/response/PlayletTag;", "subtitlesUrl", "presentationStyle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;IJILjava/lang/String;Ljava/util/List;Ljava/lang/String;I)V", "getMusicSrc", "()Ljava/lang/String;", "setMusicSrc", "(Ljava/lang/String;)V", "getSummary", "setSummary", "getSummaryTemp", "setSummaryTemp", "getNovelId", "()J", "setNovelId", "(J)V", "getAuthorId", "setAuthorId", "getPenName", "setPenName", "getName", "setName", "getPhoto", "setPhoto", "getNovelFeelCode", "setNovelFeelCode", "getRecommend", "setRecommend", "getInBookshelf", "()I", "setInBookshelf", "(I)V", "getShowing", "()Z", "setShowing", "(Z)V", "getCollectAnimation", "setCollectAnimation", "getPlaying", "setPlaying", "getType", "setType", "getPlayletId", "setPlayletId", "getThirdPlayletId", "setThirdPlayletId", "getPlayletName", "setPlayletName", "getFromChannel", "setFromChannel", "getPlayletIntro", "setPlayletIntro", "getPlayletSum", "setPlayletSum", "getEpisodesNo", "setEpisodesNo", "getPlayletUrlList", "()Ljava/util/List;", "setPlayletUrlList", "(Ljava/util/List;)V", "getPlayletCollect", "setPlayletCollect", "getPlayletEpisodesId", "setPlayletEpisodesId", "getPlayletZan", "setPlayletZan", "getEpisodesQuality", "setEpisodesQuality", "getPlayletTagList", "setPlayletTagList", "getSubtitlesUrl", "setSubtitlesUrl", "getPresentationStyle", "setPresentationStyle", "getSoleCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "equals", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GuessLikeNovelsResp implements Serializable {
    private boolean Showing;

    @NotNull
    private String authorId;
    private boolean collectAnimation;
    private int episodesNo;

    @NotNull
    private String episodesQuality;

    @NotNull
    private String fromChannel;
    private int inBookshelf;

    @NotNull
    private String musicSrc;

    @NotNull
    private String name;

    @NotNull
    private String novelFeelCode;
    private long novelId;

    @NotNull
    private String penName;

    @NotNull
    private String photo;
    private boolean playing;
    private int playletCollect;
    private long playletEpisodesId;
    private long playletId;

    @NotNull
    private String playletIntro;

    @NotNull
    private String playletName;
    private int playletSum;

    @NotNull
    private List<PlayletTag> playletTagList;

    @NotNull
    private List<PlayletUrl> playletUrlList;
    private int playletZan;
    private int presentationStyle;

    @NotNull
    private String recommend;

    @NotNull
    private String subtitlesUrl;

    @NotNull
    private String summary;

    @Nullable
    private String summaryTemp;
    private long thirdPlayletId;

    @NotNull
    private String type;

    public GuessLikeNovelsResp(@NotNull String musicSrc, @NotNull String summary, @Nullable String str, long j, @NotNull String authorId, @NotNull String penName, @NotNull String name, @NotNull String photo, @NotNull String novelFeelCode, @NotNull String recommend, int i, boolean z, boolean z2, boolean z3, @NotNull String type, long j2, long j3, @NotNull String playletName, @NotNull String fromChannel, @NotNull String playletIntro, int i2, int i3, @NotNull List<PlayletUrl> playletUrlList, int i4, long j4, int i5, @NotNull String episodesQuality, @NotNull List<PlayletTag> playletTagList, @NotNull String subtitlesUrl, int i6) {
        Intrinsics.checkNotNullParameter(musicSrc, "musicSrc");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(novelFeelCode, "novelFeelCode");
        Intrinsics.checkNotNullParameter(recommend, "recommend");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(playletName, "playletName");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        Intrinsics.checkNotNullParameter(playletIntro, "playletIntro");
        Intrinsics.checkNotNullParameter(playletUrlList, "playletUrlList");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(playletTagList, "playletTagList");
        Intrinsics.checkNotNullParameter(subtitlesUrl, "subtitlesUrl");
        this.musicSrc = musicSrc;
        this.summary = summary;
        this.summaryTemp = str;
        this.novelId = j;
        this.authorId = authorId;
        this.penName = penName;
        this.name = name;
        this.photo = photo;
        this.novelFeelCode = novelFeelCode;
        this.recommend = recommend;
        this.inBookshelf = i;
        this.Showing = z;
        this.collectAnimation = z2;
        this.playing = z3;
        this.type = type;
        this.playletId = j2;
        this.thirdPlayletId = j3;
        this.playletName = playletName;
        this.fromChannel = fromChannel;
        this.playletIntro = playletIntro;
        this.playletSum = i2;
        this.episodesNo = i3;
        this.playletUrlList = playletUrlList;
        this.playletCollect = i4;
        this.playletEpisodesId = j4;
        this.playletZan = i5;
        this.episodesQuality = episodesQuality;
        this.playletTagList = playletTagList;
        this.subtitlesUrl = subtitlesUrl;
        this.presentationStyle = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuessLikeNovelsResp copy$default(GuessLikeNovelsResp guessLikeNovelsResp, String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, String str8, String str9, int i, boolean z, boolean z2, boolean z3, String str10, long j2, long j3, String str11, String str12, String str13, int i2, int i3, List list, int i4, long j4, int i5, String str14, List list2, String str15, int i6, int i7, Object obj) {
        int i8;
        String str16;
        String str17 = (i7 & 1) != 0 ? guessLikeNovelsResp.musicSrc : str;
        String str18 = (i7 & 2) != 0 ? guessLikeNovelsResp.summary : str2;
        String str19 = (i7 & 4) != 0 ? guessLikeNovelsResp.summaryTemp : str3;
        long j5 = (i7 & 8) != 0 ? guessLikeNovelsResp.novelId : j;
        String str20 = (i7 & 16) != 0 ? guessLikeNovelsResp.authorId : str4;
        String str21 = (i7 & 32) != 0 ? guessLikeNovelsResp.penName : str5;
        String str22 = (i7 & 64) != 0 ? guessLikeNovelsResp.name : str6;
        String str23 = (i7 & 128) != 0 ? guessLikeNovelsResp.photo : str7;
        String str24 = (i7 & 256) != 0 ? guessLikeNovelsResp.novelFeelCode : str8;
        String str25 = (i7 & 512) != 0 ? guessLikeNovelsResp.recommend : str9;
        int i9 = (i7 & 1024) != 0 ? guessLikeNovelsResp.inBookshelf : i;
        boolean z4 = (i7 & 2048) != 0 ? guessLikeNovelsResp.Showing : z;
        boolean z5 = (i7 & 4096) != 0 ? guessLikeNovelsResp.collectAnimation : z2;
        String str26 = str17;
        boolean z6 = (i7 & 8192) != 0 ? guessLikeNovelsResp.playing : z3;
        String str27 = (i7 & 16384) != 0 ? guessLikeNovelsResp.type : str10;
        long j6 = (i7 & 32768) != 0 ? guessLikeNovelsResp.playletId : j2;
        long j7 = (i7 & 65536) != 0 ? guessLikeNovelsResp.thirdPlayletId : j3;
        String str28 = (i7 & 131072) != 0 ? guessLikeNovelsResp.playletName : str11;
        String str29 = (i7 & 262144) != 0 ? guessLikeNovelsResp.fromChannel : str12;
        String str30 = str28;
        String str31 = (i7 & 524288) != 0 ? guessLikeNovelsResp.playletIntro : str13;
        int i10 = (i7 & 1048576) != 0 ? guessLikeNovelsResp.playletSum : i2;
        int i11 = (i7 & 2097152) != 0 ? guessLikeNovelsResp.episodesNo : i3;
        List list3 = (i7 & 4194304) != 0 ? guessLikeNovelsResp.playletUrlList : list;
        int i12 = (i7 & 8388608) != 0 ? guessLikeNovelsResp.playletCollect : i4;
        String str32 = str29;
        long j8 = (i7 & 16777216) != 0 ? guessLikeNovelsResp.playletEpisodesId : j4;
        int i13 = (i7 & 33554432) != 0 ? guessLikeNovelsResp.playletZan : i5;
        String str33 = (i7 & 67108864) != 0 ? guessLikeNovelsResp.episodesQuality : str14;
        int i14 = i13;
        List list4 = (i7 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? guessLikeNovelsResp.playletTagList : list2;
        String str34 = (i7 & 268435456) != 0 ? guessLikeNovelsResp.subtitlesUrl : str15;
        if ((i7 & 536870912) != 0) {
            str16 = str34;
            i8 = guessLikeNovelsResp.presentationStyle;
        } else {
            i8 = i6;
            str16 = str34;
        }
        return guessLikeNovelsResp.copy(str26, str18, str19, j5, str20, str21, str22, str23, str24, str25, i9, z4, z5, z6, str27, j6, j7, str30, str32, str31, i10, i11, list3, i12, j8, i14, str33, list4, str16, i8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMusicSrc() {
        return this.musicSrc;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRecommend() {
        return this.recommend;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getInBookshelf() {
        return this.inBookshelf;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getShowing() {
        return this.Showing;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getCollectAnimation() {
        return this.collectAnimation;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getPlaying() {
        return this.playing;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPlayletName() {
        return this.playletName;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFromChannel() {
        return this.fromChannel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPlayletIntro() {
        return this.playletIntro;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getPlayletSum() {
        return this.playletSum;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getEpisodesNo() {
        return this.episodesNo;
    }

    @NotNull
    public final List<PlayletUrl> component23() {
        return this.playletUrlList;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getPlayletCollect() {
        return this.playletCollect;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getPlayletZan() {
        return this.playletZan;
    }

    @NotNull
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    @NotNull
    public final List<PlayletTag> component28() {
        return this.playletTagList;
    }

    @NotNull
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getSubtitlesUrl() {
        return this.subtitlesUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummaryTemp() {
        return this.summaryTemp;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getPresentationStyle() {
        return this.presentationStyle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getNovelId() {
        return this.novelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAuthorId() {
        return this.authorId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPenName() {
        return this.penName;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNovelFeelCode() {
        return this.novelFeelCode;
    }

    @NotNull
    public final GuessLikeNovelsResp copy(@NotNull String musicSrc, @NotNull String summary, @Nullable String summaryTemp, long novelId, @NotNull String authorId, @NotNull String penName, @NotNull String name, @NotNull String photo, @NotNull String novelFeelCode, @NotNull String recommend, int inBookshelf, boolean Showing, boolean collectAnimation, boolean playing, @NotNull String type, long playletId, long thirdPlayletId, @NotNull String playletName, @NotNull String fromChannel, @NotNull String playletIntro, int playletSum, int episodesNo, @NotNull List<PlayletUrl> playletUrlList, int playletCollect, long playletEpisodesId, int playletZan, @NotNull String episodesQuality, @NotNull List<PlayletTag> playletTagList, @NotNull String subtitlesUrl, int presentationStyle) {
        Intrinsics.checkNotNullParameter(musicSrc, "musicSrc");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(penName, "penName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(novelFeelCode, "novelFeelCode");
        Intrinsics.checkNotNullParameter(recommend, "recommend");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(playletName, "playletName");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        Intrinsics.checkNotNullParameter(playletIntro, "playletIntro");
        Intrinsics.checkNotNullParameter(playletUrlList, "playletUrlList");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(playletTagList, "playletTagList");
        Intrinsics.checkNotNullParameter(subtitlesUrl, "subtitlesUrl");
        return new GuessLikeNovelsResp(musicSrc, summary, summaryTemp, novelId, authorId, penName, name, photo, novelFeelCode, recommend, inBookshelf, Showing, collectAnimation, playing, type, playletId, thirdPlayletId, playletName, fromChannel, playletIntro, playletSum, episodesNo, playletUrlList, playletCollect, playletEpisodesId, playletZan, episodesQuality, playletTagList, subtitlesUrl, presentationStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuessLikeNovelsResp)) {
            return false;
        }
        GuessLikeNovelsResp guessLikeNovelsResp = (GuessLikeNovelsResp) other;
        return Intrinsics.areEqual(this.musicSrc, guessLikeNovelsResp.musicSrc) && Intrinsics.areEqual(this.summary, guessLikeNovelsResp.summary) && Intrinsics.areEqual(this.summaryTemp, guessLikeNovelsResp.summaryTemp) && this.novelId == guessLikeNovelsResp.novelId && Intrinsics.areEqual(this.authorId, guessLikeNovelsResp.authorId) && Intrinsics.areEqual(this.penName, guessLikeNovelsResp.penName) && Intrinsics.areEqual(this.name, guessLikeNovelsResp.name) && Intrinsics.areEqual(this.photo, guessLikeNovelsResp.photo) && Intrinsics.areEqual(this.novelFeelCode, guessLikeNovelsResp.novelFeelCode) && Intrinsics.areEqual(this.recommend, guessLikeNovelsResp.recommend) && this.inBookshelf == guessLikeNovelsResp.inBookshelf && this.Showing == guessLikeNovelsResp.Showing && this.collectAnimation == guessLikeNovelsResp.collectAnimation && this.playing == guessLikeNovelsResp.playing && Intrinsics.areEqual(this.type, guessLikeNovelsResp.type) && this.playletId == guessLikeNovelsResp.playletId && this.thirdPlayletId == guessLikeNovelsResp.thirdPlayletId && Intrinsics.areEqual(this.playletName, guessLikeNovelsResp.playletName) && Intrinsics.areEqual(this.fromChannel, guessLikeNovelsResp.fromChannel) && Intrinsics.areEqual(this.playletIntro, guessLikeNovelsResp.playletIntro) && this.playletSum == guessLikeNovelsResp.playletSum && this.episodesNo == guessLikeNovelsResp.episodesNo && Intrinsics.areEqual(this.playletUrlList, guessLikeNovelsResp.playletUrlList) && this.playletCollect == guessLikeNovelsResp.playletCollect && this.playletEpisodesId == guessLikeNovelsResp.playletEpisodesId && this.playletZan == guessLikeNovelsResp.playletZan && Intrinsics.areEqual(this.episodesQuality, guessLikeNovelsResp.episodesQuality) && Intrinsics.areEqual(this.playletTagList, guessLikeNovelsResp.playletTagList) && Intrinsics.areEqual(this.subtitlesUrl, guessLikeNovelsResp.subtitlesUrl) && this.presentationStyle == guessLikeNovelsResp.presentationStyle;
    }

    public int hashCode() {
        int iHashCode = ((this.musicSrc.hashCode() * 31) + this.summary.hashCode()) * 31;
        String str = this.summaryTemp;
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + IL1Iii.IL1Iii(this.novelId)) * 31) + this.authorId.hashCode()) * 31) + this.penName.hashCode()) * 31) + this.name.hashCode()) * 31) + this.photo.hashCode()) * 31) + this.novelFeelCode.hashCode()) * 31) + this.recommend.hashCode()) * 31) + this.inBookshelf) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.Showing)) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.collectAnimation)) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.playing)) * 31) + this.type.hashCode()) * 31) + IL1Iii.IL1Iii(this.playletId)) * 31) + IL1Iii.IL1Iii(this.thirdPlayletId)) * 31) + this.playletName.hashCode()) * 31) + this.fromChannel.hashCode()) * 31) + this.playletIntro.hashCode()) * 31) + this.playletSum) * 31) + this.episodesNo) * 31) + this.playletUrlList.hashCode()) * 31) + this.playletCollect) * 31) + IL1Iii.IL1Iii(this.playletEpisodesId)) * 31) + this.playletZan) * 31) + this.episodesQuality.hashCode()) * 31) + this.playletTagList.hashCode()) * 31) + this.subtitlesUrl.hashCode()) * 31) + this.presentationStyle;
    }

    @NotNull
    public String toString() {
        return "GuessLikeNovelsResp(musicSrc=" + this.musicSrc + ", summary=" + this.summary + ", summaryTemp=" + this.summaryTemp + ", novelId=" + this.novelId + ", authorId=" + this.authorId + ", penName=" + this.penName + ", name=" + this.name + ", photo=" + this.photo + ", novelFeelCode=" + this.novelFeelCode + ", recommend=" + this.recommend + ", inBookshelf=" + this.inBookshelf + ", Showing=" + this.Showing + ", collectAnimation=" + this.collectAnimation + ", playing=" + this.playing + ", type=" + this.type + ", playletId=" + this.playletId + ", thirdPlayletId=" + this.thirdPlayletId + ", playletName=" + this.playletName + ", fromChannel=" + this.fromChannel + ", playletIntro=" + this.playletIntro + ", playletSum=" + this.playletSum + ", episodesNo=" + this.episodesNo + ", playletUrlList=" + this.playletUrlList + ", playletCollect=" + this.playletCollect + ", playletEpisodesId=" + this.playletEpisodesId + ", playletZan=" + this.playletZan + ", episodesQuality=" + this.episodesQuality + ", playletTagList=" + this.playletTagList + ", subtitlesUrl=" + this.subtitlesUrl + ", presentationStyle=" + this.presentationStyle + ")";
    }

    @NotNull
    public final String getAuthorId() {
        return this.authorId;
    }

    public final boolean getCollectAnimation() {
        return this.collectAnimation;
    }

    public final int getEpisodesNo() {
        return this.episodesNo;
    }

    @NotNull
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    @NotNull
    public final String getFromChannel() {
        return this.fromChannel;
    }

    public final int getInBookshelf() {
        return this.inBookshelf;
    }

    @NotNull
    public final String getMusicSrc() {
        return this.musicSrc;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNovelFeelCode() {
        return this.novelFeelCode;
    }

    public final long getNovelId() {
        return this.novelId;
    }

    @NotNull
    public final String getPenName() {
        return this.penName;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final boolean getPlaying() {
        return this.playing;
    }

    public final int getPlayletCollect() {
        return this.playletCollect;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    @NotNull
    public final String getPlayletIntro() {
        return this.playletIntro;
    }

    @NotNull
    public final String getPlayletName() {
        return this.playletName;
    }

    public final int getPlayletSum() {
        return this.playletSum;
    }

    @NotNull
    public final List<PlayletTag> getPlayletTagList() {
        return this.playletTagList;
    }

    @NotNull
    public final List<PlayletUrl> getPlayletUrlList() {
        return this.playletUrlList;
    }

    public final int getPlayletZan() {
        return this.playletZan;
    }

    public final int getPresentationStyle() {
        return this.presentationStyle;
    }

    @NotNull
    public final String getRecommend() {
        return this.recommend;
    }

    public final boolean getShowing() {
        return this.Showing;
    }

    public final long getSoleCode() {
        int iHashCode;
        if (Intrinsics.areEqual(EventUtils.NOVEL, this.type)) {
            iHashCode = ("Book_" + this.novelId).hashCode();
        } else if (Intrinsics.areEqual("Pangel", this.fromChannel)) {
            iHashCode = ("Panlge_" + this.thirdPlayletId + "_episodesNo" + this.episodesNo).hashCode();
        } else {
            iHashCode = ("famelnk_" + this.playletId + "_episodesNo" + this.episodesNo).hashCode();
        }
        return iHashCode;
    }

    @NotNull
    public final String getSubtitlesUrl() {
        return this.subtitlesUrl;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    @Nullable
    public final String getSummaryTemp() {
        return this.summaryTemp;
    }

    public final long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setAuthorId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorId = str;
    }

    public final void setCollectAnimation(boolean z) {
        this.collectAnimation = z;
    }

    public final void setEpisodesNo(int i) {
        this.episodesNo = i;
    }

    public final void setEpisodesQuality(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesQuality = str;
    }

    public final void setFromChannel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromChannel = str;
    }

    public final void setInBookshelf(int i) {
        this.inBookshelf = i;
    }

    public final void setMusicSrc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicSrc = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setNovelFeelCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.novelFeelCode = str;
    }

    public final void setNovelId(long j) {
        this.novelId = j;
    }

    public final void setPenName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.penName = str;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setPlaying(boolean z) {
        this.playing = z;
    }

    public final void setPlayletCollect(int i) {
        this.playletCollect = i;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setPlayletIntro(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playletIntro = str;
    }

    public final void setPlayletName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playletName = str;
    }

    public final void setPlayletSum(int i) {
        this.playletSum = i;
    }

    public final void setPlayletTagList(@NotNull List<PlayletTag> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.playletTagList = list;
    }

    public final void setPlayletUrlList(@NotNull List<PlayletUrl> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.playletUrlList = list;
    }

    public final void setPlayletZan(int i) {
        this.playletZan = i;
    }

    public final void setPresentationStyle(int i) {
        this.presentationStyle = i;
    }

    public final void setRecommend(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommend = str;
    }

    public final void setShowing(boolean z) {
        this.Showing = z;
    }

    public final void setSubtitlesUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitlesUrl = str;
    }

    public final void setSummary(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    public final void setSummaryTemp(@Nullable String str) {
        this.summaryTemp = str;
    }

    public final void setThirdPlayletId(long j) {
        this.thirdPlayletId = j;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public /* synthetic */ GuessLikeNovelsResp(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, String str8, String str9, int i, boolean z, boolean z2, boolean z3, String str10, long j2, long j3, String str11, String str12, String str13, int i2, int i3, List list, int i4, long j4, int i5, String str14, List list2, String str15, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? 0L : j, (i7 & 16) != 0 ? "" : str4, (i7 & 32) != 0 ? "" : str5, (i7 & 64) != 0 ? "" : str6, (i7 & 128) != 0 ? "" : str7, (i7 & 256) != 0 ? "" : str8, (i7 & 512) != 0 ? "" : str9, (i7 & 1024) != 0 ? 0 : i, (i7 & 2048) != 0 ? false : z, (i7 & 4096) != 0 ? false : z2, (i7 & 8192) != 0 ? false : z3, str10, j2, (i7 & 65536) != 0 ? 0L : j3, str11, str12, str13, i2, i3, list, i4, j4, i5, str14, list2, str15, i6);
    }
}
