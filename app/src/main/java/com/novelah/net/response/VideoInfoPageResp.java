package com.novelah.net.response;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/novelah/net/response/VideoInfoPageResp;", "", "type", "", "shortVideo", "Lcom/novelah/net/response/ShortVideoPlay;", "detailShortSeriesResp", "Lcom/novelah/net/response/DetailShortSeriesResp;", "<init>", "(ILcom/novelah/net/response/ShortVideoPlay;Lcom/novelah/net/response/DetailShortSeriesResp;)V", "getType", "()I", "setType", "(I)V", "getShortVideo", "()Lcom/novelah/net/response/ShortVideoPlay;", "setShortVideo", "(Lcom/novelah/net/response/ShortVideoPlay;)V", "getDetailShortSeriesResp", "()Lcom/novelah/net/response/DetailShortSeriesResp;", "setDetailShortSeriesResp", "(Lcom/novelah/net/response/DetailShortSeriesResp;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VideoInfoPageResp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int LIKE_SHORT_LIST = 1;
    private static final int SHORT_VIDEO = 2;
    private static final int VIDEO_DETAIL = 0;

    @Nullable
    private DetailShortSeriesResp detailShortSeriesResp;

    @Nullable
    private ShortVideoPlay shortVideo;
    private int type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/novelah/net/response/VideoInfoPageResp$Companion;", "", "<init>", "()V", "VIDEO_DETAIL", "", "getVIDEO_DETAIL", "()I", "LIKE_SHORT_LIST", "getLIKE_SHORT_LIST", "SHORT_VIDEO", "getSHORT_VIDEO", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getLIKE_SHORT_LIST() {
            return VideoInfoPageResp.LIKE_SHORT_LIST;
        }

        public final int getSHORT_VIDEO() {
            return VideoInfoPageResp.SHORT_VIDEO;
        }

        public final int getVIDEO_DETAIL() {
            return VideoInfoPageResp.VIDEO_DETAIL;
        }
    }

    public VideoInfoPageResp(int i, @Nullable ShortVideoPlay shortVideoPlay, @Nullable DetailShortSeriesResp detailShortSeriesResp) {
        this.type = i;
        this.shortVideo = shortVideoPlay;
        this.detailShortSeriesResp = detailShortSeriesResp;
    }

    public static /* synthetic */ VideoInfoPageResp copy$default(VideoInfoPageResp videoInfoPageResp, int i, ShortVideoPlay shortVideoPlay, DetailShortSeriesResp detailShortSeriesResp, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoInfoPageResp.type;
        }
        if ((i2 & 2) != 0) {
            shortVideoPlay = videoInfoPageResp.shortVideo;
        }
        if ((i2 & 4) != 0) {
            detailShortSeriesResp = videoInfoPageResp.detailShortSeriesResp;
        }
        return videoInfoPageResp.copy(i, shortVideoPlay, detailShortSeriesResp);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ShortVideoPlay getShortVideo() {
        return this.shortVideo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DetailShortSeriesResp getDetailShortSeriesResp() {
        return this.detailShortSeriesResp;
    }

    @NotNull
    public final VideoInfoPageResp copy(int type, @Nullable ShortVideoPlay shortVideo, @Nullable DetailShortSeriesResp detailShortSeriesResp) {
        return new VideoInfoPageResp(type, shortVideo, detailShortSeriesResp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoInfoPageResp)) {
            return false;
        }
        VideoInfoPageResp videoInfoPageResp = (VideoInfoPageResp) other;
        return this.type == videoInfoPageResp.type && Intrinsics.areEqual(this.shortVideo, videoInfoPageResp.shortVideo) && Intrinsics.areEqual(this.detailShortSeriesResp, videoInfoPageResp.detailShortSeriesResp);
    }

    public int hashCode() {
        int i = this.type * 31;
        ShortVideoPlay shortVideoPlay = this.shortVideo;
        int iHashCode = (i + (shortVideoPlay == null ? 0 : shortVideoPlay.hashCode())) * 31;
        DetailShortSeriesResp detailShortSeriesResp = this.detailShortSeriesResp;
        return iHashCode + (detailShortSeriesResp != null ? detailShortSeriesResp.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VideoInfoPageResp(type=" + this.type + ", shortVideo=" + this.shortVideo + ", detailShortSeriesResp=" + this.detailShortSeriesResp + ")";
    }

    @Nullable
    public final DetailShortSeriesResp getDetailShortSeriesResp() {
        return this.detailShortSeriesResp;
    }

    @Nullable
    public final ShortVideoPlay getShortVideo() {
        return this.shortVideo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setDetailShortSeriesResp(@Nullable DetailShortSeriesResp detailShortSeriesResp) {
        this.detailShortSeriesResp = detailShortSeriesResp;
    }

    public final void setShortVideo(@Nullable ShortVideoPlay shortVideoPlay) {
        this.shortVideo = shortVideoPlay;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public /* synthetic */ VideoInfoPageResp(int i, ShortVideoPlay shortVideoPlay, DetailShortSeriesResp detailShortSeriesResp, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : shortVideoPlay, (i2 & 4) != 0 ? null : detailShortSeriesResp);
    }
}
