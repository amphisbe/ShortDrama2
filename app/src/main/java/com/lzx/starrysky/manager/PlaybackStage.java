package com.lzx.starrysky.manager;

import com.lzx.starrysky.SongInfo;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/lzx/starrysky/manager/PlaybackStage;", "", "<init>", "()V", "lastSongInfo", "Lcom/lzx/starrysky/SongInfo;", "getLastSongInfo", "()Lcom/lzx/starrysky/SongInfo;", "setLastSongInfo", "(Lcom/lzx/starrysky/SongInfo;)V", "songInfo", "getSongInfo", "setSongInfo", "isStop", "", "()Z", "setStop", "(Z)V", "errorMsg", "", "getErrorMsg", "()Ljava/lang/String;", "setErrorMsg", "(Ljava/lang/String;)V", b.X0, "getStage", "setStage", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStage {

    @NotNull
    public static final String BUFFERING = "BUFFERING";

    @NotNull
    public static final String ERROR = "ERROR";

    @NotNull
    public static final String IDLE = "IDLE";

    @NotNull
    public static final String PAUSE = "PAUSE";

    @NotNull
    public static final String PLAYING = "PLAYING";

    @NotNull
    public static final String SWITCH = "SWITCH";

    @Nullable
    private String errorMsg;
    private boolean isStop;

    @Nullable
    private SongInfo lastSongInfo;

    @Nullable
    private SongInfo songInfo;

    @NotNull
    private String stage = IDLE;

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @Nullable
    public final SongInfo getLastSongInfo() {
        return this.lastSongInfo;
    }

    @Nullable
    public final SongInfo getSongInfo() {
        return this.songInfo;
    }

    @NotNull
    public final String getStage() {
        return this.stage;
    }

    /* JADX INFO: renamed from: isStop, reason: from getter */
    public final boolean getIsStop() {
        return this.isStop;
    }

    public final void setErrorMsg(@Nullable String str) {
        this.errorMsg = str;
    }

    public final void setLastSongInfo(@Nullable SongInfo songInfo) {
        this.lastSongInfo = songInfo;
    }

    public final void setSongInfo(@Nullable SongInfo songInfo) {
        this.songInfo = songInfo;
    }

    public final void setStage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stage = str;
    }

    public final void setStop(boolean z) {
        this.isStop = z;
    }
}
