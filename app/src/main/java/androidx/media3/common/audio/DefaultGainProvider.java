package androidx.media3.common.audio;

import android.util.Pair;
import androidx.annotation.IntRange;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.audio.GainProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.C2023li1;
import com.google.common.collect.Range;
import java.util.Map;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@UnstableApi
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final C2023li1 gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new FadeProvider() { // from class: androidx.media3.common.audio.lIi丨I
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.m3048IL(j, j2);
        }
    };
    public static final FadeProvider FADE_OUT_LINEAR = new FadeProvider() { // from class: androidx.media3.common.audio.IL丨丨l
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.I1I(j, j2);
        }
    };
    public static final FadeProvider FADE_IN_EQUAL_POWER = new FadeProvider() { // from class: androidx.media3.common.audio.Lil
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.ILil(j, j2);
        }
    };
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new FadeProvider() { // from class: androidx.media3.common.audio.LlLI1
        @Override // androidx.media3.common.audio.DefaultGainProvider.FadeProvider
        public final float getGainFactorAt(long j, long j2) {
            return DefaultGainProvider.IL1Iii(j, j2);
        }
    };

    public static final class Builder {
        private final float defaultGain;
        private final C2023li1 gainMap;

        public static /* synthetic */ Float IL1Iii(long j, FadeProvider fadeProvider, long j2, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j, iIntValue), Util.durationUsToSampleCount(j2, iIntValue)));
        }

        public Builder addFadeAt(@IntRange(from = 0) final long j, @IntRange(from = 1) final long j2, final FadeProvider fadeProvider) {
            Assertions.checkArgument(j >= 0);
            Assertions.checkArgument(j2 > 1);
            this.gainMap.Ilil(Range.closedOpen(Long.valueOf(j), Long.valueOf(j + j2)), new L11I() { // from class: androidx.media3.common.audio.lI丨lii
                @Override // p016IiL.L11I
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.IL1Iii(j, fadeProvider, j2, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }

        public Builder(float f) {
            C2023li1 c2023li1ILil = C2023li1.ILil();
            this.gainMap = c2023li1ILil;
            this.defaultGain = f;
            c2023li1ILil.Ilil(Range.all(), new L11I() { // from class: androidx.media3.common.audio.ll丨L1ii
                @Override // p016IiL.L11I
                public final Object apply(Object obj) {
                    return Float.valueOf(-3.4028235E38f);
                }
            });
        }
    }

    public interface FadeProvider {
        float getGainFactorAt(@IntRange(from = 0) long j, @IntRange(from = 1) long j2);
    }

    public static /* synthetic */ float I1I(long j, long j2) {
        return (j2 - j) / j2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ float m3048IL(long j, long j2) {
        return j / j2;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(@IntRange(from = 0) long j, @IntRange(from = 1) int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        float fFloatValue = ((Float) ((L11I) Assertions.checkNotNull((L11I) this.gainMap.I1I(Long.valueOf(Util.sampleCountToDurationUs(j, i))))).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(@IntRange(from = 0) long j, @IntRange(from = 1) int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        Map.Entry entry = (Map.Entry) Assertions.checkNotNull(this.gainMap.m6231IL(Long.valueOf(Util.sampleCountToDurationUs(j, i))));
        float fFloatValue = ((Float) ((L11I) entry.getValue()).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return -9223372036854775807L;
        }
        if (((Range) entry.getKey()).hasUpperBound()) {
            return Util.durationUsToSampleCount(((Long) ((Range) entry.getKey()).upperEndpoint()).longValue(), i);
        }
        return Long.MIN_VALUE;
    }

    private DefaultGainProvider(C2023li1 c2023li1, float f) {
        C2023li1 c2023li1ILil = C2023li1.ILil();
        this.gainMap = c2023li1ILil;
        c2023li1ILil.m6234lLi1LL(c2023li1);
        this.defaultGain = f;
    }

    public static /* synthetic */ float IL1Iii(long j, long j2) {
        return (float) Math.cos((j * 1.5707963267948966d) / j2);
    }

    public static /* synthetic */ float ILil(long j, long j2) {
        return (float) Math.sin((j * 1.5707963267948966d) / j2);
    }
}
