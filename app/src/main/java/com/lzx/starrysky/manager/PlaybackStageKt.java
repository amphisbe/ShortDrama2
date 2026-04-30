package com.lzx.starrysky.manager;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"changePlaybackState", "", "", "starrysky_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackStageKt {
    @NotNull
    public static final String changePlaybackState(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 6 ? PlaybackStage.IDLE : "ERROR" : PlaybackStage.PAUSE : PlaybackStage.PLAYING : PlaybackStage.BUFFERING : PlaybackStage.IDLE;
    }
}
