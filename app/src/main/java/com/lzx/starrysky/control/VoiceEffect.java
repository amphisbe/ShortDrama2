package com.lzx.starrysky.control;

import android.media.audiofx.AudioEffect;
import android.media.audiofx.BassBoost;
import android.media.audiofx.Equalizer;
import android.media.audiofx.Virtualizer;
import com.applovin.sdk.AppLovinEventTypes;
import com.lzx.starrysky.StarrySky;
import com.lzx.starrysky.utils.StarrySkyConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u0017\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\u0010J$\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aJ\u000e\u0010#\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010$\u001a\u00020\u001aJ\u0006\u0010%\u001a\u00020\u001aJ\u0006\u0010&\u001a\u00020\u001aJ\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u001aJ\u000e\u0010&\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/lzx/starrysky/control/VoiceEffect;", "", "<init>", "()V", "isInit", "", "equalizer", "Landroid/media/audiofx/Equalizer;", "bassBoost", "Landroid/media/audiofx/BassBoost;", "virtualizer", "Landroid/media/audiofx/Virtualizer;", "currSessionId", "", "effectSwitchIsOpen", "attachAudioEffect", "", "audioSessionId", "applyChanges", "updateConfig", "effectConfig", "", "bassBoostConfig", "virtualizerConfig", "equalizerUsePreset", "preset", "", "equalizerBandLevel", "band", AppLovinEventTypes.USER_COMPLETED_LEVEL, "equalizerNumberOfPresets", "equalizerPresetName", "equalizerBandLevelRange", "", "equalizerNumberOfBands", "equalizerCenterFreq", "equalizerCurrentPreset", "bassBoostRoundedStrength", "virtualizerStrength", "bassBoostStrength", "strength", "releaseAudioEffect", "starrysky_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceEffect {

    @Nullable
    private BassBoost bassBoost;
    private int currSessionId = -1;

    @Nullable
    private Equalizer equalizer;
    private boolean isInit;

    @Nullable
    private Virtualizer virtualizer;

    public final void equalizerBandLevel(short band, short level) {
        Equalizer equalizer;
        if (effectSwitchIsOpen() && this.isInit && (equalizer = this.equalizer) != null) {
            equalizer.setBandLevel(band, level);
        }
    }

    public final short virtualizerStrength() {
        Virtualizer virtualizer = this.virtualizer;
        if (virtualizer != null) {
            return virtualizer.getRoundedStrength();
        }
        return (short) 0;
    }

    private final boolean effectSwitchIsOpen() {
        return StarrySkyConstant.INSTANCE.getKeyEffectSwitch();
    }

    public final void applyChanges() {
        Equalizer equalizer = this.equalizer;
        String strValueOf = String.valueOf(equalizer != null ? equalizer.getProperties() : null);
        BassBoost bassBoost = this.bassBoost;
        String strValueOf2 = String.valueOf(bassBoost != null ? bassBoost.getProperties() : null);
        Virtualizer virtualizer = this.virtualizer;
        updateConfig(strValueOf, strValueOf2, String.valueOf(virtualizer != null ? virtualizer.getProperties() : null));
    }

    public final void attachAudioEffect(int audioSessionId) {
        if (audioSessionId == 0) {
            this.currSessionId = -1;
        }
        if (this.currSessionId == audioSessionId) {
            return;
        }
        releaseAudioEffect();
        StarrySky.INSTANCE.log$starrysky_release("audioSessionId = " + audioSessionId);
        if (audioSessionId == 0) {
            return;
        }
        this.currSessionId = audioSessionId;
        this.equalizer = new Equalizer(1, audioSessionId);
        this.bassBoost = new BassBoost(1, audioSessionId);
        this.virtualizer = new Virtualizer(1, audioSessionId);
        StarrySkyConstant starrySkyConstant = StarrySkyConstant.INSTANCE;
        if (starrySkyConstant.getKeySaveEffectConfig()) {
            Equalizer equalizer = this.equalizer;
            if (equalizer != null) {
                VoiceEffectKt.applySettings(equalizer, starrySkyConstant.getKeyEqualizerSetting());
            }
            BassBoost bassBoost = this.bassBoost;
            if (bassBoost != null) {
                VoiceEffectKt.applySettings(bassBoost, starrySkyConstant.getKeyBassBoostSetting());
            }
            Virtualizer virtualizer = this.virtualizer;
            if (virtualizer != null) {
                VoiceEffectKt.applySettings(virtualizer, starrySkyConstant.getKeyVirtualizerSetting());
            }
        }
        Equalizer equalizer2 = this.equalizer;
        if (equalizer2 != null) {
            equalizer2.setControlStatusListener(new AudioEffect.OnControlStatusChangeListener() { // from class: I丨ll丨.ILil
                @Override // android.media.audiofx.AudioEffect.OnControlStatusChangeListener
                public final void onControlStatusChange(AudioEffect audioEffect, boolean z) {
                    this.f21986IL1Iii.applyChanges();
                }
            });
        }
        BassBoost bassBoost2 = this.bassBoost;
        if (bassBoost2 != null) {
            bassBoost2.setControlStatusListener(new AudioEffect.OnControlStatusChangeListener() { // from class: I丨ll丨.I1I
                @Override // android.media.audiofx.AudioEffect.OnControlStatusChangeListener
                public final void onControlStatusChange(AudioEffect audioEffect, boolean z) {
                    this.f21985IL1Iii.applyChanges();
                }
            });
        }
        Virtualizer virtualizer2 = this.virtualizer;
        if (virtualizer2 != null) {
            virtualizer2.setControlStatusListener(new AudioEffect.OnControlStatusChangeListener() { // from class: I丨ll丨.I丨L
                @Override // android.media.audiofx.AudioEffect.OnControlStatusChangeListener
                public final void onControlStatusChange(AudioEffect audioEffect, boolean z) {
                    this.f21987IL1Iii.applyChanges();
                }
            });
        }
        Equalizer equalizer3 = this.equalizer;
        if (equalizer3 != null) {
            equalizer3.setEnabled(true);
        }
        BassBoost bassBoost3 = this.bassBoost;
        if (bassBoost3 != null) {
            bassBoost3.setEnabled(true);
        }
        Virtualizer virtualizer3 = this.virtualizer;
        if (virtualizer3 != null) {
            virtualizer3.setEnabled(true);
        }
        this.isInit = true;
    }

    @Nullable
    /* JADX INFO: renamed from: bassBoost, reason: from getter */
    public final BassBoost getBassBoost() {
        return this.bassBoost;
    }

    public final short bassBoostRoundedStrength() {
        BassBoost bassBoost = this.bassBoost;
        if (bassBoost != null) {
            return bassBoost.getRoundedStrength();
        }
        return (short) 0;
    }

    @Nullable
    /* JADX INFO: renamed from: equalizer, reason: from getter */
    public final Equalizer getEqualizer() {
        return this.equalizer;
    }

    @NotNull
    public final short[] equalizerBandLevelRange() {
        short[] bandLevelRange;
        Equalizer equalizer = this.equalizer;
        return (equalizer == null || (bandLevelRange = equalizer.getBandLevelRange()) == null) ? new short[0] : bandLevelRange;
    }

    public final int equalizerCenterFreq(short band) {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            return equalizer.getCenterFreq(band);
        }
        return 0;
    }

    public final short equalizerCurrentPreset() {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            return equalizer.getCurrentPreset();
        }
        return (short) 0;
    }

    public final short equalizerNumberOfBands() {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            return equalizer.getNumberOfBands();
        }
        return (short) 0;
    }

    public final short equalizerNumberOfPresets() {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            return equalizer.getNumberOfPresets();
        }
        return (short) 0;
    }

    @NotNull
    public final String equalizerPresetName(short preset) {
        Equalizer equalizer = this.equalizer;
        String presetName = equalizer != null ? equalizer.getPresetName(preset) : null;
        return presetName == null ? "" : presetName;
    }

    public final void releaseAudioEffect() {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            equalizer.release();
        }
        BassBoost bassBoost = this.bassBoost;
        if (bassBoost != null) {
            bassBoost.release();
        }
        Virtualizer virtualizer = this.virtualizer;
        if (virtualizer != null) {
            virtualizer.release();
        }
        this.equalizer = null;
        this.bassBoost = null;
        this.virtualizer = null;
        this.isInit = false;
        this.currSessionId = -1;
    }

    @Nullable
    /* JADX INFO: renamed from: virtualizer, reason: from getter */
    public final Virtualizer getVirtualizer() {
        return this.virtualizer;
    }

    public final void virtualizerStrength(short strength) {
        Virtualizer virtualizer;
        if (effectSwitchIsOpen() && this.isInit && (virtualizer = this.virtualizer) != null) {
            virtualizer.setStrength(strength);
        }
    }

    public final void bassBoostStrength(short strength) {
        BassBoost bassBoost;
        if (effectSwitchIsOpen() && this.isInit && (bassBoost = this.bassBoost) != null) {
            bassBoost.setStrength(strength);
        }
    }

    public final void equalizerUsePreset(short preset) {
        Equalizer equalizer;
        if (effectSwitchIsOpen() && this.isInit && (equalizer = this.equalizer) != null) {
            equalizer.usePreset(preset);
        }
    }

    public final void updateConfig(@Nullable String effectConfig, @Nullable String bassBoostConfig, @Nullable String virtualizerConfig) {
        if (effectSwitchIsOpen() && this.isInit) {
            StarrySkyConstant starrySkyConstant = StarrySkyConstant.INSTANCE;
            boolean keySaveEffectConfig = starrySkyConstant.getKeySaveEffectConfig();
            Equalizer equalizer = this.equalizer;
            if (equalizer != null && equalizer.hasControl() && effectConfig != null && effectConfig.length() != 0) {
                Equalizer equalizer2 = this.equalizer;
                if (equalizer2 != null) {
                    VoiceEffectKt.applySettings(equalizer2, effectConfig);
                }
                if (keySaveEffectConfig) {
                    starrySkyConstant.setKeyEqualizerSetting(effectConfig);
                }
            }
            BassBoost bassBoost = this.bassBoost;
            if (bassBoost != null && bassBoost.hasControl() && bassBoostConfig != null && bassBoostConfig.length() != 0) {
                BassBoost bassBoost2 = this.bassBoost;
                if (bassBoost2 != null) {
                    VoiceEffectKt.applySettings(bassBoost2, bassBoostConfig);
                }
                if (keySaveEffectConfig) {
                    starrySkyConstant.setKeyBassBoostSetting(bassBoostConfig);
                }
            }
            Virtualizer virtualizer = this.virtualizer;
            if (virtualizer != null && virtualizer.hasControl() && virtualizerConfig != null && virtualizerConfig.length() != 0) {
                Virtualizer virtualizer2 = this.virtualizer;
                if (virtualizer2 != null) {
                    VoiceEffectKt.applySettings(virtualizer2, virtualizerConfig);
                }
                if (keySaveEffectConfig) {
                    starrySkyConstant.setKeyVirtualizerSetting(virtualizerConfig);
                }
            }
        }
    }

    public final short equalizerBandLevel(short band) {
        Equalizer equalizer = this.equalizer;
        if (equalizer != null) {
            return equalizer.getBandLevel(band);
        }
        return (short) 0;
    }
}
