package com.lzx.starrysky.control;

import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lzx.starrysky.utils.StarrySkyConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/lzx/starrysky/control/RepeatMode;", "", "repeatMode", "", "isLoop", "", "<init>", "(IZ)V", "getRepeatMode", "()I", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RepeatMode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int REPEAT_MODE_NONE = 100;
    public static final int REPEAT_MODE_ONE = 200;
    public static final int REPEAT_MODE_REVERSE = 400;
    public static final int REPEAT_MODE_SHUFFLE = 300;
    private final boolean isLoop;
    private final int repeatMode;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/lzx/starrysky/control/RepeatMode$Companion;", "", "<init>", "()V", "REPEAT_MODE_NONE", "", "REPEAT_MODE_ONE", "REPEAT_MODE_SHUFFLE", "REPEAT_MODE_REVERSE", "saveRepeatMode", "", "repeatMode", "isLoop", "", "with", "Lcom/lzx/starrysky/control/RepeatMode;", "getWith", "()Lcom/lzx/starrysky/control/RepeatMode;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final RepeatMode getWith() {
            String key_repeat_mode = StarrySkyConstant.INSTANCE.getKEY_REPEAT_MODE();
            RepeatMode repeatMode = new RepeatMode(100, true);
            if (key_repeat_mode == null || key_repeat_mode.length() == 0) {
                return repeatMode;
            }
            try {
                JSONObject jSONObject = new JSONObject(key_repeat_mode);
                return new RepeatMode(jSONObject.getInt("repeatMode"), jSONObject.getBoolean("isLoop"));
            } catch (Exception e) {
                e.printStackTrace();
                return repeatMode;
            }
        }

        public final void saveRepeatMode(int repeatMode, boolean isLoop) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("repeatMode", repeatMode);
                jSONObject.put("isLoop", isLoop);
                StarrySkyConstant.INSTANCE.setKEY_REPEAT_MODE(jSONObject.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static /* synthetic */ RepeatMode copy$default(RepeatMode repeatMode, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = repeatMode.repeatMode;
        }
        if ((i2 & 2) != 0) {
            z = repeatMode.isLoop;
        }
        return repeatMode.copy(i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepeatMode() {
        return this.repeatMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsLoop() {
        return this.isLoop;
    }

    @NotNull
    public final RepeatMode copy(int repeatMode, boolean isLoop) {
        return new RepeatMode(repeatMode, isLoop);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepeatMode)) {
            return false;
        }
        RepeatMode repeatMode = (RepeatMode) other;
        return this.repeatMode == repeatMode.repeatMode && this.isLoop == repeatMode.isLoop;
    }

    public int hashCode() {
        return (this.repeatMode * 31) + IL1Iii.IL1Iii(this.isLoop);
    }

    @NotNull
    public String toString() {
        return "RepeatMode(repeatMode=" + this.repeatMode + ", isLoop=" + this.isLoop + ")";
    }

    public final int getRepeatMode() {
        return this.repeatMode;
    }

    public final boolean isLoop() {
        return this.isLoop;
    }

    public RepeatMode(int i, boolean z) {
        this.repeatMode = i;
        this.isLoop = z;
    }
}
