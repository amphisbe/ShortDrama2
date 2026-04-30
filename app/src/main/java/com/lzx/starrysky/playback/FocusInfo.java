package com.lzx.starrysky.playback;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lzx.starrysky.SongInfo;
import com.smartdigimkt.expressad.advanced.js.NativeAdvancedJsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J3\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/lzx/starrysky/playback/FocusInfo;", "", "songInfo", "Lcom/lzx/starrysky/SongInfo;", "audioFocusState", "", "playerCommand", MediaRouteProviderProtocol.CLIENT_DATA_VOLUME, "", "<init>", "(Lcom/lzx/starrysky/SongInfo;IIF)V", "getSongInfo", "()Lcom/lzx/starrysky/SongInfo;", "setSongInfo", "(Lcom/lzx/starrysky/SongInfo;)V", "getAudioFocusState", "()I", "setAudioFocusState", "(I)V", "getPlayerCommand", "setPlayerCommand", "getVolume", "()F", NativeAdvancedJsUtils.i, "(F)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FocusInfo {
    private int audioFocusState;
    private int playerCommand;

    @Nullable
    private SongInfo songInfo;
    private float volume;

    public static /* synthetic */ FocusInfo copy$default(FocusInfo focusInfo, SongInfo songInfo, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            songInfo = focusInfo.songInfo;
        }
        if ((i3 & 2) != 0) {
            i = focusInfo.audioFocusState;
        }
        if ((i3 & 4) != 0) {
            i2 = focusInfo.playerCommand;
        }
        if ((i3 & 8) != 0) {
            f = focusInfo.volume;
        }
        return focusInfo.copy(songInfo, i, i2, f);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SongInfo getSongInfo() {
        return this.songInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAudioFocusState() {
        return this.audioFocusState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPlayerCommand() {
        return this.playerCommand;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getVolume() {
        return this.volume;
    }

    @NotNull
    public final FocusInfo copy(@Nullable SongInfo songInfo, int audioFocusState, int playerCommand, float volume) {
        return new FocusInfo(songInfo, audioFocusState, playerCommand, volume);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FocusInfo)) {
            return false;
        }
        FocusInfo focusInfo = (FocusInfo) other;
        return Intrinsics.areEqual(this.songInfo, focusInfo.songInfo) && this.audioFocusState == focusInfo.audioFocusState && this.playerCommand == focusInfo.playerCommand && Float.compare(this.volume, focusInfo.volume) == 0;
    }

    @NotNull
    public String toString() {
        return "FocusInfo(songInfo=" + this.songInfo + ", audioFocusState=" + this.audioFocusState + ", playerCommand=" + this.playerCommand + ", volume=" + this.volume + ")";
    }

    public final int getAudioFocusState() {
        return this.audioFocusState;
    }

    public final int getPlayerCommand() {
        return this.playerCommand;
    }

    @Nullable
    public final SongInfo getSongInfo() {
        return this.songInfo;
    }

    public final float getVolume() {
        return this.volume;
    }

    public int hashCode() {
        SongInfo songInfo = this.songInfo;
        return ((((((songInfo == null ? 0 : songInfo.hashCode()) * 31) + this.audioFocusState) * 31) + this.playerCommand) * 31) + Float.floatToIntBits(this.volume);
    }

    public final void setAudioFocusState(int i) {
        this.audioFocusState = i;
    }

    public final void setPlayerCommand(int i) {
        this.playerCommand = i;
    }

    public final void setSongInfo(@Nullable SongInfo songInfo) {
        this.songInfo = songInfo;
    }

    public final void setVolume(float f) {
        this.volume = f;
    }

    public FocusInfo(@Nullable SongInfo songInfo, int i, int i2, float f) {
        this.songInfo = songInfo;
        this.audioFocusState = i;
        this.playerCommand = i2;
        this.volume = f;
    }
}
