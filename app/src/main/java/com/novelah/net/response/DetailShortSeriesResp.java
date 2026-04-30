package com.novelah.net.response;

import androidx.collection.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\u0006HÆ\u0003J\t\u0010P\u001a\u00020\nHÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\nHÆ\u0003J\t\u0010S\u001a\u00020\nHÆ\u0003J\t\u0010T\u001a\u00020\nHÆ\u0003J\t\u0010U\u001a\u00020\nHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u0010W\u001a\u00020\u0006HÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011HÆ\u0003J\t\u0010Y\u001a\u00020\u0017HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010[\u001a\u00020\nHÆ\u0003JÁ\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\nHÆ\u0001J\u0013\u0010]\u001a\u00020\u00172\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010_\u001a\u00020\nHÖ\u0001J\t\u0010`\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u001a\u0010\f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\u001a\u0010\r\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010,\"\u0004\b8\u0010.R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u0013\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010$\"\u0004\b>\u0010&R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010,\"\u0004\bJ\u0010.¨\u0006a"}, d2 = {"Lcom/novelah/net/response/DetailShortSeriesResp;", "", "playletId", "", "thirdPlayletId", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "", "playletName", "playletIntro", "playletSum", "", "lastReadPlayletEpisodesId", "lastReadEpisodesNo", "unLockNumber", "playletCollect", "playletZan", "list", "", "Lcom/novelah/net/response/PlayletInfo;", "episodesQuality", "playletTagList", "Lcom/novelah/net/response/PlayletTag;", "shouldPopup", "", "novelInfo", "Lcom/novelah/net/response/NovelBean;", "presentationStyle", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIIIILjava/util/List;Ljava/lang/String;Ljava/util/List;ZLcom/novelah/net/response/NovelBean;I)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getThirdPlayletId", "setThirdPlayletId", "getPhoto", "()Ljava/lang/String;", "setPhoto", "(Ljava/lang/String;)V", "getPlayletName", "setPlayletName", "getPlayletIntro", "setPlayletIntro", "getPlayletSum", "()I", "setPlayletSum", "(I)V", "getLastReadPlayletEpisodesId", "setLastReadPlayletEpisodesId", "getLastReadEpisodesNo", "setLastReadEpisodesNo", "getUnLockNumber", "setUnLockNumber", "getPlayletCollect", "setPlayletCollect", "getPlayletZan", "setPlayletZan", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getEpisodesQuality", "setEpisodesQuality", "getPlayletTagList", "setPlayletTagList", "getShouldPopup", "()Z", "setShouldPopup", "(Z)V", "getNovelInfo", "()Lcom/novelah/net/response/NovelBean;", "setNovelInfo", "(Lcom/novelah/net/response/NovelBean;)V", "getPresentationStyle", "setPresentationStyle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DetailShortSeriesResp {

    @NotNull
    private String episodesQuality;
    private int lastReadEpisodesNo;
    private long lastReadPlayletEpisodesId;

    @NotNull
    private List<PlayletInfo> list;

    @Nullable
    private NovelBean novelInfo;

    @NotNull
    private String photo;
    private int playletCollect;
    private long playletId;

    @NotNull
    private String playletIntro;

    @NotNull
    private String playletName;
    private int playletSum;

    @NotNull
    private List<PlayletTag> playletTagList;
    private int playletZan;
    private int presentationStyle;
    private boolean shouldPopup;
    private long thirdPlayletId;
    private int unLockNumber;

    public DetailShortSeriesResp(long j, long j2, @NotNull String photo, @NotNull String playletName, @NotNull String playletIntro, int i, long j3, int i2, int i3, int i4, int i5, @NotNull List<PlayletInfo> list, @NotNull String episodesQuality, @NotNull List<PlayletTag> playletTagList, boolean z, @Nullable NovelBean novelBean, int i6) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(playletName, "playletName");
        Intrinsics.checkNotNullParameter(playletIntro, "playletIntro");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(playletTagList, "playletTagList");
        this.playletId = j;
        this.thirdPlayletId = j2;
        this.photo = photo;
        this.playletName = playletName;
        this.playletIntro = playletIntro;
        this.playletSum = i;
        this.lastReadPlayletEpisodesId = j3;
        this.lastReadEpisodesNo = i2;
        this.unLockNumber = i3;
        this.playletCollect = i4;
        this.playletZan = i5;
        this.list = list;
        this.episodesQuality = episodesQuality;
        this.playletTagList = playletTagList;
        this.shouldPopup = z;
        this.novelInfo = novelBean;
        this.presentationStyle = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetailShortSeriesResp copy$default(DetailShortSeriesResp detailShortSeriesResp, long j, long j2, String str, String str2, String str3, int i, long j3, int i2, int i3, int i4, int i5, List list, String str4, List list2, boolean z, NovelBean novelBean, int i6, int i7, Object obj) {
        int i8;
        NovelBean novelBean2;
        long j4 = (i7 & 1) != 0 ? detailShortSeriesResp.playletId : j;
        long j5 = (i7 & 2) != 0 ? detailShortSeriesResp.thirdPlayletId : j2;
        String str5 = (i7 & 4) != 0 ? detailShortSeriesResp.photo : str;
        String str6 = (i7 & 8) != 0 ? detailShortSeriesResp.playletName : str2;
        String str7 = (i7 & 16) != 0 ? detailShortSeriesResp.playletIntro : str3;
        int i9 = (i7 & 32) != 0 ? detailShortSeriesResp.playletSum : i;
        long j6 = (i7 & 64) != 0 ? detailShortSeriesResp.lastReadPlayletEpisodesId : j3;
        int i10 = (i7 & 128) != 0 ? detailShortSeriesResp.lastReadEpisodesNo : i2;
        int i11 = (i7 & 256) != 0 ? detailShortSeriesResp.unLockNumber : i3;
        int i12 = (i7 & 512) != 0 ? detailShortSeriesResp.playletCollect : i4;
        int i13 = (i7 & 1024) != 0 ? detailShortSeriesResp.playletZan : i5;
        long j7 = j4;
        List list3 = (i7 & 2048) != 0 ? detailShortSeriesResp.list : list;
        String str8 = (i7 & 4096) != 0 ? detailShortSeriesResp.episodesQuality : str4;
        List list4 = list3;
        List list5 = (i7 & 8192) != 0 ? detailShortSeriesResp.playletTagList : list2;
        boolean z2 = (i7 & 16384) != 0 ? detailShortSeriesResp.shouldPopup : z;
        NovelBean novelBean3 = (i7 & 32768) != 0 ? detailShortSeriesResp.novelInfo : novelBean;
        if ((i7 & 65536) != 0) {
            novelBean2 = novelBean3;
            i8 = detailShortSeriesResp.presentationStyle;
        } else {
            i8 = i6;
            novelBean2 = novelBean3;
        }
        return detailShortSeriesResp.copy(j7, j5, str5, str6, str7, i9, j6, i10, i11, i12, i13, list4, str8, list5, z2, novelBean2, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPlayletId() {
        return this.playletId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPlayletCollect() {
        return this.playletCollect;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getPlayletZan() {
        return this.playletZan;
    }

    @NotNull
    public final List<PlayletInfo> component12() {
        return this.list;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    @NotNull
    public final List<PlayletTag> component14() {
        return this.playletTagList;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShouldPopup() {
        return this.shouldPopup;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final NovelBean getNovelInfo() {
        return this.novelInfo;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getPresentationStyle() {
        return this.presentationStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlayletName() {
        return this.playletName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlayletIntro() {
        return this.playletIntro;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPlayletSum() {
        return this.playletSum;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getLastReadPlayletEpisodesId() {
        return this.lastReadPlayletEpisodesId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLastReadEpisodesNo() {
        return this.lastReadEpisodesNo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUnLockNumber() {
        return this.unLockNumber;
    }

    @NotNull
    public final DetailShortSeriesResp copy(long playletId, long thirdPlayletId, @NotNull String photo, @NotNull String playletName, @NotNull String playletIntro, int playletSum, long lastReadPlayletEpisodesId, int lastReadEpisodesNo, int unLockNumber, int playletCollect, int playletZan, @NotNull List<PlayletInfo> list, @NotNull String episodesQuality, @NotNull List<PlayletTag> playletTagList, boolean shouldPopup, @Nullable NovelBean novelInfo, int presentationStyle) {
        Intrinsics.checkNotNullParameter(photo, "photo");
        Intrinsics.checkNotNullParameter(playletName, "playletName");
        Intrinsics.checkNotNullParameter(playletIntro, "playletIntro");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        Intrinsics.checkNotNullParameter(playletTagList, "playletTagList");
        return new DetailShortSeriesResp(playletId, thirdPlayletId, photo, playletName, playletIntro, playletSum, lastReadPlayletEpisodesId, lastReadEpisodesNo, unLockNumber, playletCollect, playletZan, list, episodesQuality, playletTagList, shouldPopup, novelInfo, presentationStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailShortSeriesResp)) {
            return false;
        }
        DetailShortSeriesResp detailShortSeriesResp = (DetailShortSeriesResp) other;
        return this.playletId == detailShortSeriesResp.playletId && this.thirdPlayletId == detailShortSeriesResp.thirdPlayletId && Intrinsics.areEqual(this.photo, detailShortSeriesResp.photo) && Intrinsics.areEqual(this.playletName, detailShortSeriesResp.playletName) && Intrinsics.areEqual(this.playletIntro, detailShortSeriesResp.playletIntro) && this.playletSum == detailShortSeriesResp.playletSum && this.lastReadPlayletEpisodesId == detailShortSeriesResp.lastReadPlayletEpisodesId && this.lastReadEpisodesNo == detailShortSeriesResp.lastReadEpisodesNo && this.unLockNumber == detailShortSeriesResp.unLockNumber && this.playletCollect == detailShortSeriesResp.playletCollect && this.playletZan == detailShortSeriesResp.playletZan && Intrinsics.areEqual(this.list, detailShortSeriesResp.list) && Intrinsics.areEqual(this.episodesQuality, detailShortSeriesResp.episodesQuality) && Intrinsics.areEqual(this.playletTagList, detailShortSeriesResp.playletTagList) && this.shouldPopup == detailShortSeriesResp.shouldPopup && Intrinsics.areEqual(this.novelInfo, detailShortSeriesResp.novelInfo) && this.presentationStyle == detailShortSeriesResp.presentationStyle;
    }

    public int hashCode() {
        int iIL1Iii = ((((((((((((((((((((((((((((IL1Iii.IL1Iii(this.playletId) * 31) + IL1Iii.IL1Iii(this.thirdPlayletId)) * 31) + this.photo.hashCode()) * 31) + this.playletName.hashCode()) * 31) + this.playletIntro.hashCode()) * 31) + this.playletSum) * 31) + IL1Iii.IL1Iii(this.lastReadPlayletEpisodesId)) * 31) + this.lastReadEpisodesNo) * 31) + this.unLockNumber) * 31) + this.playletCollect) * 31) + this.playletZan) * 31) + this.list.hashCode()) * 31) + this.episodesQuality.hashCode()) * 31) + this.playletTagList.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.shouldPopup)) * 31;
        NovelBean novelBean = this.novelInfo;
        return ((iIL1Iii + (novelBean == null ? 0 : novelBean.hashCode())) * 31) + this.presentationStyle;
    }

    @NotNull
    public String toString() {
        return "DetailShortSeriesResp(playletId=" + this.playletId + ", thirdPlayletId=" + this.thirdPlayletId + ", photo=" + this.photo + ", playletName=" + this.playletName + ", playletIntro=" + this.playletIntro + ", playletSum=" + this.playletSum + ", lastReadPlayletEpisodesId=" + this.lastReadPlayletEpisodesId + ", lastReadEpisodesNo=" + this.lastReadEpisodesNo + ", unLockNumber=" + this.unLockNumber + ", playletCollect=" + this.playletCollect + ", playletZan=" + this.playletZan + ", list=" + this.list + ", episodesQuality=" + this.episodesQuality + ", playletTagList=" + this.playletTagList + ", shouldPopup=" + this.shouldPopup + ", novelInfo=" + this.novelInfo + ", presentationStyle=" + this.presentationStyle + ")";
    }

    @NotNull
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    public final int getLastReadEpisodesNo() {
        return this.lastReadEpisodesNo;
    }

    public final long getLastReadPlayletEpisodesId() {
        return this.lastReadPlayletEpisodesId;
    }

    @NotNull
    public final List<PlayletInfo> getList() {
        return this.list;
    }

    @Nullable
    public final NovelBean getNovelInfo() {
        return this.novelInfo;
    }

    @NotNull
    public final String getPhoto() {
        return this.photo;
    }

    public final int getPlayletCollect() {
        return this.playletCollect;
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

    public final int getPlayletZan() {
        return this.playletZan;
    }

    public final int getPresentationStyle() {
        return this.presentationStyle;
    }

    public final boolean getShouldPopup() {
        return this.shouldPopup;
    }

    public final long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    public final int getUnLockNumber() {
        return this.unLockNumber;
    }

    public final void setEpisodesQuality(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesQuality = str;
    }

    public final void setLastReadEpisodesNo(int i) {
        this.lastReadEpisodesNo = i;
    }

    public final void setLastReadPlayletEpisodesId(long j) {
        this.lastReadPlayletEpisodesId = j;
    }

    public final void setList(@NotNull List<PlayletInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.list = list;
    }

    public final void setNovelInfo(@Nullable NovelBean novelBean) {
        this.novelInfo = novelBean;
    }

    public final void setPhoto(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.photo = str;
    }

    public final void setPlayletCollect(int i) {
        this.playletCollect = i;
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

    public final void setPlayletZan(int i) {
        this.playletZan = i;
    }

    public final void setPresentationStyle(int i) {
        this.presentationStyle = i;
    }

    public final void setShouldPopup(boolean z) {
        this.shouldPopup = z;
    }

    public final void setThirdPlayletId(long j) {
        this.thirdPlayletId = j;
    }

    public final void setUnLockNumber(int i) {
        this.unLockNumber = i;
    }

    public /* synthetic */ DetailShortSeriesResp(long j, long j2, String str, String str2, String str3, int i, long j3, int i2, int i3, int i4, int i5, List list, String str4, List list2, boolean z, NovelBean novelBean, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, str, str2, str3, i, j3, i2, i3, i4, i5, list, str4, list2, z, (i7 & 32768) != 0 ? null : novelBean, i6);
    }
}
