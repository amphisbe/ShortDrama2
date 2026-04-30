package com.lzx.starrysky.playback;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/lzx/starrysky/playback/SoundPoolVolume;", "", "leftVolume", "", "rightVolume", "<init>", "(FF)V", "getLeftVolume", "()F", "setLeftVolume", "(F)V", "getRightVolume", "setRightVolume", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SoundPoolVolume {
    private float leftVolume;
    private float rightVolume;

    public static /* synthetic */ SoundPoolVolume copy$default(SoundPoolVolume soundPoolVolume, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = soundPoolVolume.leftVolume;
        }
        if ((i & 2) != 0) {
            f2 = soundPoolVolume.rightVolume;
        }
        return soundPoolVolume.copy(f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLeftVolume() {
        return this.leftVolume;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getRightVolume() {
        return this.rightVolume;
    }

    @NotNull
    public final SoundPoolVolume copy(float leftVolume, float rightVolume) {
        return new SoundPoolVolume(leftVolume, rightVolume);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoundPoolVolume)) {
            return false;
        }
        SoundPoolVolume soundPoolVolume = (SoundPoolVolume) other;
        return Float.compare(this.leftVolume, soundPoolVolume.leftVolume) == 0 && Float.compare(this.rightVolume, soundPoolVolume.rightVolume) == 0;
    }

    @NotNull
    public String toString() {
        return "SoundPoolVolume(leftVolume=" + this.leftVolume + ", rightVolume=" + this.rightVolume + ")";
    }

    public final float getLeftVolume() {
        return this.leftVolume;
    }

    public final float getRightVolume() {
        return this.rightVolume;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.leftVolume) * 31) + Float.floatToIntBits(this.rightVolume);
    }

    public final void setLeftVolume(float f) {
        this.leftVolume = f;
    }

    public final void setRightVolume(float f) {
        this.rightVolume = f;
    }

    public SoundPoolVolume(float f, float f2) {
        this.leftVolume = f;
        this.rightVolume = f2;
    }
}
