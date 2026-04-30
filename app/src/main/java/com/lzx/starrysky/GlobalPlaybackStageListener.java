package com.lzx.starrysky;

import com.lzx.starrysky.manager.PlaybackStage;
import com.smartdigimkt.q0.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/lzx/starrysky/GlobalPlaybackStageListener;", "", "onPlaybackStageChange", "", b.X0, "Lcom/lzx/starrysky/manager/PlaybackStage;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GlobalPlaybackStageListener {
    void onPlaybackStageChange(@NotNull PlaybackStage stage);
}
