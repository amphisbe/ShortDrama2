package com.lzx.starrysky.playback;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;
import androidx.media3.common.audio.lLi1LL;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Util;
import com.lzx.starrysky.StarrySky;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 /2\u00020\u0001:\u0003/01B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0011J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020\u0011H\u0002J\b\u0010'\u001a\u00020\u0011H\u0003J\b\u0010(\u001a\u00020\"H\u0002J\b\u0010)\u001a\u00020\"H\u0003J\b\u0010*\u001a\u00020\u0013H\u0002J\u0012\u0010+\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\u0010\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00060\u000fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00062"}, d2 = {"Lcom/lzx/starrysky/playback/FocusManager;", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "audioAttributes", "Lcom/google/android/exoplayer2/audio/AudioAttributes;", "audioManager", "Landroid/media/AudioManager;", "audioFocusRequest", "Landroid/media/AudioFocusRequest;", "focusListener", "Lcom/lzx/starrysky/playback/FocusManager$AudioFocusListener;", "focusGain", "", "rebuildAudioFocusRequest", "", "playerCommand", "audioFocusState", "volumeMultiplier", "", "listener", "Lcom/lzx/starrysky/playback/FocusManager$OnFocusStateChangeListener;", "getListener", "()Lcom/lzx/starrysky/playback/FocusManager$OnFocusStateChangeListener;", InAppPurchaseConstants.METHOD_SET_LISTENER, "(Lcom/lzx/starrysky/playback/FocusManager$OnFocusStateChangeListener;)V", "updateAudioFocus", "playWhenReady", "playbackState", "release", "", "shouldAbandonAudioFocus", "requestAudioFocus", "abandonAudioFocus", "requestAudioFocusDefault", "requestAudioFocusV26", "abandonAudioFocusDefault", "abandonAudioFocusV26", "willPauseWhenDucked", "convertAudioAttributesToFocusGain", "setAudioFocusState", "handlePlatformAudioFocusChange", "focusChange", "Companion", "AudioFocusListener", "OnFocusStateChangeListener", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FocusManager {
    public static final int DO_NOT_PLAY = -1;
    public static final int PLAY_WHEN_READY = 1;
    public static final int STATE_HAVE_FOCUS = 1;
    public static final int STATE_LOSS_TRANSIENT = 2;
    public static final int STATE_LOSS_TRANSIENT_DUCK = 3;
    public static final int STATE_NO_FOCUS = 0;
    public static final float VOLUME_DUCK = 0.2f;
    public static final float VOLUME_NORMAL = 1.0f;
    public static final int WAIT_FOR_CALLBACK = 0;

    @NotNull
    private final AudioAttributes audioAttributes;

    @Nullable
    private AudioFocusRequest audioFocusRequest;
    private int audioFocusState;

    @Nullable
    private AudioManager audioManager;

    @NotNull
    private final Context context;
    private int focusGain;

    @NotNull
    private AudioFocusListener focusListener;

    @Nullable
    private OnFocusStateChangeListener listener;
    private int playerCommand;
    private boolean rebuildAudioFocusRequest;
    private float volumeMultiplier;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/lzx/starrysky/playback/FocusManager$AudioFocusListener;", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "<init>", "(Lcom/lzx/starrysky/playback/FocusManager;)V", "onAudioFocusChange", "", "focusChange", "", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AudioFocusListener implements AudioManager.OnAudioFocusChangeListener {
        public AudioFocusListener() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            FocusManager.this.handlePlatformAudioFocusChange(focusChange);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/lzx/starrysky/playback/FocusManager$OnFocusStateChangeListener;", "", "focusStateChange", "", "info", "Lcom/lzx/starrysky/playback/FocusInfo;", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnFocusStateChangeListener {
        void focusStateChange(@NotNull FocusInfo info);
    }

    private final int convertAudioAttributesToFocusGain(AudioAttributes audioAttributes) {
        if (audioAttributes == null) {
            return 0;
        }
        switch (audioAttributes.usage) {
            case 0:
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (audioAttributes.contentType == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                return 0;
            case 16:
                return Util.SDK_INT >= 19 ? 4 : 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePlatformAudioFocusChange(int focusChange) {
        if (focusChange == -3 || focusChange == -2) {
            if (focusChange == -2) {
                this.playerCommand = 0;
                setAudioFocusState(2);
            } else {
                setAudioFocusState(3);
            }
            OnFocusStateChangeListener onFocusStateChangeListener = this.listener;
            if (onFocusStateChangeListener != null) {
                onFocusStateChangeListener.focusStateChange(new FocusInfo(null, this.audioFocusState, this.playerCommand, this.volumeMultiplier));
                return;
            }
            return;
        }
        if (focusChange == -1) {
            this.playerCommand = -1;
            abandonAudioFocus();
            OnFocusStateChangeListener onFocusStateChangeListener2 = this.listener;
            if (onFocusStateChangeListener2 != null) {
                onFocusStateChangeListener2.focusStateChange(new FocusInfo(null, this.audioFocusState, this.playerCommand, this.volumeMultiplier));
                return;
            }
            return;
        }
        if (focusChange != 1) {
            StarrySky.INSTANCE.log$starrysky_release("Unknown focus change type: " + focusChange);
            return;
        }
        setAudioFocusState(1);
        this.playerCommand = 1;
        OnFocusStateChangeListener onFocusStateChangeListener3 = this.listener;
        if (onFocusStateChangeListener3 != null) {
            onFocusStateChangeListener3.focusStateChange(new FocusInfo(null, this.audioFocusState, 1, this.volumeMultiplier));
        }
    }

    private final boolean shouldAbandonAudioFocus(int playbackState) {
        return playbackState == 1 || this.focusGain != 1;
    }

    public FocusManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        AudioAttributes DEFAULT = AudioAttributes.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.audioAttributes = DEFAULT;
        this.focusListener = new AudioFocusListener();
        this.playerCommand = 1;
        this.volumeMultiplier = 1.0f;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.audioManager = (AudioManager) applicationContext.getSystemService("audio");
        this.focusGain = convertAudioAttributesToFocusGain(DEFAULT);
    }

    private final void abandonAudioFocus() {
        if (this.audioFocusState == 0) {
            return;
        }
        if (Util.SDK_INT >= 26) {
            abandonAudioFocusV26();
        } else {
            abandonAudioFocusDefault();
        }
        setAudioFocusState(0);
    }

    private final void abandonAudioFocusDefault() {
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.focusListener);
        }
    }

    @RequiresApi(26)
    private final void abandonAudioFocusV26() {
        AudioManager audioManager;
        AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
        if (audioFocusRequest == null || (audioManager = this.audioManager) == null) {
            return;
        }
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    private final int requestAudioFocus() {
        if (this.audioFocusState == 1) {
            return 1;
        }
        if ((Util.SDK_INT >= 26 ? requestAudioFocusV26() : requestAudioFocusDefault()) == 1) {
            setAudioFocusState(1);
            return 1;
        }
        setAudioFocusState(0);
        return -1;
    }

    private final int requestAudioFocusDefault() {
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            return audioManager.requestAudioFocus(this.focusListener, Util.getStreamTypeForAudioUsage(this.audioAttributes.usage), this.focusGain);
        }
        return 0;
    }

    @RequiresApi(26)
    private final int requestAudioFocusV26() {
        AudioFocusRequest.Builder builderIL1Iii;
        AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
        if (audioFocusRequest == null || this.rebuildAudioFocusRequest) {
            if (audioFocusRequest == null) {
                com.google.android.exoplayer2.I1I.IL1Iii();
                builderIL1Iii = lLi1LL.IL1Iii(this.focusGain);
            } else {
                com.google.android.exoplayer2.I1I.IL1Iii();
                AudioFocusRequest audioFocusRequest2 = this.audioFocusRequest;
                Intrinsics.checkNotNull(audioFocusRequest2);
                builderIL1Iii = com.google.android.exoplayer2.ILil.IL1Iii(audioFocusRequest2);
            }
            this.audioFocusRequest = builderIL1Iii.setAudioAttributes(this.audioAttributes.getAudioAttributesV21()).setWillPauseWhenDucked(willPauseWhenDucked()).setOnAudioFocusChangeListener(this.focusListener).build();
            this.rebuildAudioFocusRequest = false;
        }
        AudioManager audioManager = this.audioManager;
        if (audioManager == null) {
            return 0;
        }
        AudioFocusRequest audioFocusRequest3 = this.audioFocusRequest;
        Intrinsics.checkNotNull(audioFocusRequest3);
        return audioManager.requestAudioFocus(audioFocusRequest3);
    }

    private final void setAudioFocusState(int audioFocusState) {
        if (this.audioFocusState == audioFocusState) {
            return;
        }
        this.audioFocusState = audioFocusState;
        float f = audioFocusState == 3 ? 0.2f : 1.0f;
        if (this.volumeMultiplier == f) {
            return;
        }
        this.volumeMultiplier = f;
    }

    private final boolean willPauseWhenDucked() {
        return this.audioAttributes.contentType == 1;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final OnFocusStateChangeListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable OnFocusStateChangeListener onFocusStateChangeListener) {
        this.listener = onFocusStateChangeListener;
    }

    public final void release() {
        abandonAudioFocus();
    }

    public final int updateAudioFocus(boolean playWhenReady, int playbackState) {
        if (shouldAbandonAudioFocus(playbackState)) {
            abandonAudioFocus();
            if (!playWhenReady) {
                return -1;
            }
            return 1;
        }
        if (!playWhenReady) {
            return -1;
        }
        return requestAudioFocus();
    }
}
