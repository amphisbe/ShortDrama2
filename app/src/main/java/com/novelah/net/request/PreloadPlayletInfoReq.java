package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/novelah/net/request/PreloadPlayletInfoReq;", "Lcom/example/mvvm/baseNet/BaseRequest;", "playletId", "", "thirdPlayletId", "playletEpisodesId", "fromChannel", "", "<init>", "(JJJLjava/lang/String;)V", "getPlayletId", "()J", "setPlayletId", "(J)V", "getThirdPlayletId", "setThirdPlayletId", "getPlayletEpisodesId", "setPlayletEpisodesId", "getFromChannel", "()Ljava/lang/String;", "setFromChannel", "(Ljava/lang/String;)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreloadPlayletInfoReq extends BaseRequest {

    @NotNull
    private String fromChannel;
    private long playletEpisodesId;
    private long playletId;
    private long thirdPlayletId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadPlayletInfoReq(long j, long j2, long j3, @NotNull String fromChannel) {
        super("preloadPlayletInfo", "1.0");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        this.playletId = j;
        this.thirdPlayletId = j2;
        this.playletEpisodesId = j3;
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
}
