package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/novelah/net/request/SaveWatchResolutionReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "episodesQuality", "", "playletId", "", "playletEpisodesId", "<init>", "(Ljava/lang/String;JJ)V", "getEpisodesQuality", "()Ljava/lang/String;", "setEpisodesQuality", "(Ljava/lang/String;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getPlayletEpisodesId", "setPlayletEpisodesId", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SaveWatchResolutionReq extends BaseRequest {

    @NotNull
    private String episodesQuality;
    private long playletEpisodesId;
    private long playletId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveWatchResolutionReq(@NotNull String episodesQuality, long j, long j2) {
        super("saveWatchResolution", "1.0");
        Intrinsics.checkNotNullParameter(episodesQuality, "episodesQuality");
        this.episodesQuality = episodesQuality;
        this.playletId = j;
        this.playletEpisodesId = j2;
    }

    @NotNull
    public final String getEpisodesQuality() {
        return this.episodesQuality;
    }

    public final long getPlayletEpisodesId() {
        return this.playletEpisodesId;
    }

    public final long getPlayletId() {
        return this.playletId;
    }

    public final void setEpisodesQuality(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.episodesQuality = str;
    }

    public final void setPlayletEpisodesId(long j) {
        this.playletEpisodesId = j;
    }

    public final void setPlayletId(long j) {
        this.playletId = j;
    }
}
