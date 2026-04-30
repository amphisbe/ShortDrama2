package androidx.media3.common;

import android.os.SystemClock;
import androidx.media3.common.SimpleBasePlayer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract /* synthetic */ class IIi1II {
    static {
        SimpleBasePlayer.PositionSupplier positionSupplier = SimpleBasePlayer.PositionSupplier.ZERO;
    }

    public static /* synthetic */ long I1I(long j) {
        return j;
    }

    public static SimpleBasePlayer.PositionSupplier IL1Iii(final long j) {
        return new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.il丨iiL丨
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return IIi1II.I1I(j);
            }
        };
    }

    public static SimpleBasePlayer.PositionSupplier ILil(final long j, final float f) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        return new SimpleBasePlayer.PositionSupplier() { // from class: androidx.media3.common.Li1丨IL1
            @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
            public final long get() {
                return IIi1II.m3006IL(j, jElapsedRealtime, f);
            }
        };
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ long m3006IL(long j, long j2, float f) {
        return j + ((long) ((SystemClock.elapsedRealtime() - j2) * f));
    }
}
