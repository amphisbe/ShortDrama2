package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/novelah/net/request/UnlockShortSeriesReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "playletId", "", "thirdPlayletId", "playletEpisodesId", "unlockType", "", "fromChannel", "<init>", "(JJJLjava/lang/String;Ljava/lang/String;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getThirdPlayletId", "setThirdPlayletId", "getPlayletEpisodesId", "setPlayletEpisodesId", "getUnlockType", "()Ljava/lang/String;", "setUnlockType", "(Ljava/lang/String;)V", "getFromChannel", "setFromChannel", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnlockShortSeriesReq extends BaseRequest {

    @NotNull
    private String fromChannel;
    private long playletEpisodesId;
    private long playletId;
    private long thirdPlayletId;

    @NotNull
    private String unlockType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String POINTS = "points";

    @NotNull
    private static final String ADVIDEO = "adVideo";

    @NotNull
    private static final String ADVIDEONO = "adVideoNo";

    @NotNull
    private static final String QUERYUNLOCK = "queryUnlock";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/novelah/net/request/UnlockShortSeriesReq$Companion;", "", "<init>", "()V", "POINTS", "", "getPOINTS", "()Ljava/lang/String;", "ADVIDEO", "getADVIDEO", "ADVIDEONO", "getADVIDEONO", "QUERYUNLOCK", "getQUERYUNLOCK", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final String getADVIDEO() {
            return UnlockShortSeriesReq.ADVIDEO;
        }

        @NotNull
        public final String getADVIDEONO() {
            return UnlockShortSeriesReq.ADVIDEONO;
        }

        @NotNull
        public final String getPOINTS() {
            return UnlockShortSeriesReq.POINTS;
        }

        @NotNull
        public final String getQUERYUNLOCK() {
            return UnlockShortSeriesReq.QUERYUNLOCK;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnlockShortSeriesReq(long j, long j2, long j3, @NotNull String unlockType, @NotNull String fromChannel) {
        super("unlockShortSeries", "1.0");
        Intrinsics.checkNotNullParameter(unlockType, "unlockType");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        this.playletId = j;
        this.thirdPlayletId = j2;
        this.playletEpisodesId = j3;
        this.unlockType = unlockType;
        this.fromChannel = fromChannel;
    }

    @NotNull
    public final String getFromChannel() {
        return this.fromChannel;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final long getThirdPlayletId() {
        return this.thirdPlayletId;
    }

    @NotNull
    public final String getUnlockType() {
        return this.unlockType;
    }

    public final void setFromChannel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fromChannel = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }

    public final void setThirdPlayletId(long j) {
        this.thirdPlayletId = j;
    }

    public final void setUnlockType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unlockType = str;
    }
}
