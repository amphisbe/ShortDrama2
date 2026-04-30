package com.lzx.starrysky.playback;

import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/lzx/starrysky/playback/SourceTypeErrorInfo;", "", "<init>", "()V", "seekToPosition", "", "getSeekToPosition", "()J", "setSeekToPosition", "(J)V", "happenSourceError", "", "getHappenSourceError", "()Z", "setHappenSourceError", "(Z)V", "seekToPositionWhenError", "getSeekToPositionWhenError", "setSeekToPositionWhenError", "currPositionWhenError", "getCurrPositionWhenError", "setCurrPositionWhenError", "clear", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SourceTypeErrorInfo {
    private long currPositionWhenError;
    private boolean happenSourceError;
    private long seekToPosition;
    private long seekToPositionWhenError;

    public final void clear() {
        this.happenSourceError = false;
        this.seekToPosition = 0L;
        this.seekToPositionWhenError = 0L;
        this.currPositionWhenError = 0L;
    }

    public final long getCurrPositionWhenError() {
        return this.currPositionWhenError;
    }

    public final boolean getHappenSourceError() {
        return this.happenSourceError;
    }

    public final long getSeekToPosition() {
        return this.seekToPosition;
    }

    public final long getSeekToPositionWhenError() {
        return this.seekToPositionWhenError;
    }

    public final void setCurrPositionWhenError(long j) {
        this.currPositionWhenError = j;
    }

    public final void setHappenSourceError(boolean z) {
        this.happenSourceError = z;
    }

    public final void setSeekToPosition(long j) {
        this.seekToPosition = j;
    }

    public final void setSeekToPositionWhenError(long j) {
        this.seekToPositionWhenError = j;
    }
}
