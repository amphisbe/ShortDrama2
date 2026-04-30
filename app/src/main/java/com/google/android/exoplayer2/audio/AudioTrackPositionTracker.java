package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.media3.exoplayer.dash.DashMediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class AudioTrackPositionTracker {

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public int f25557I11L;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public long f25558I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public AudioTrack f25559I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Listener f25560IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f25561ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long[] f25562ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Method f5177ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f25563Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f5178IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f5179IiL;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean f5180L111;

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public long f25564LL1IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public long f25565Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f25566LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long f5181Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f5182L11I;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public long f5183LlLLL;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public long f25567iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public long f25568iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f5184iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public long f5185lIiI;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public long f5186lIII;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public long f5187lIlii;

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public long f25569llliI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f5188llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Lil f5189lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f5190il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int f5191lL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public long f5192l;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public long f5193;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public long f5194LLlI1;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public long f51951;

    public interface Listener {
        void onInvalidLatency(long j);

        void onPositionAdvancing(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public static boolean LlLI1(int i) {
        if (Util.SDK_INT < 23) {
            return i == 5 || i == 6;
        }
        return false;
    }

    public void I11li1(float f) {
        this.f5190il = f;
        Lil lil = this.f5189lLi1LL;
        if (lil != null) {
            lil.m4865iILLL1();
        }
    }

    public final boolean IL1Iii() {
        return this.f5179IiL && ((AudioTrack) Assertions.checkNotNull(this.f25559I1I)).getPlayState() == 2 && m4844lLi1LL() == 0;
    }

    public boolean ILL(long j) {
        return this.f5192l != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f5192l >= 200;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long m4836IL(boolean z) {
        long jM4840iILLL1;
        if (((AudioTrack) Assertions.checkNotNull(this.f25559I1I)).getPlayState() == 3) {
            m4835ILl();
        }
        long jNanoTime = System.nanoTime() / 1000;
        Lil lil = (Lil) Assertions.checkNotNull(this.f5189lLi1LL);
        boolean zM4863IL = lil.m4863IL();
        if (zM4863IL) {
            jM4840iILLL1 = ILil(lil.ILil()) + Util.getMediaDurationForPlayoutDuration(jNanoTime - lil.I1I(), this.f5190il);
        } else {
            jM4840iILLL1 = this.f25557I11L == 0 ? m4840iILLL1() : this.f5181Ll1 + jNanoTime;
            if (!z) {
                jM4840iILLL1 = Math.max(0L, jM4840iILLL1 - this.f25565Lil);
            }
        }
        if (this.f5180L111 != zM4863IL) {
            this.f5193 = this.f25564LL1IL;
            this.f5194LLlI1 = this.f5186lIII;
        }
        long j = jNanoTime - this.f5193;
        if (j < 1000000) {
            long mediaDurationForPlayoutDuration = this.f5194LLlI1 + Util.getMediaDurationForPlayoutDuration(j, this.f5190il);
            long j2 = (j * 1000) / 1000000;
            jM4840iILLL1 = ((jM4840iILLL1 * j2) + ((1000 - j2) * mediaDurationForPlayoutDuration)) / 1000;
        }
        if (!this.f25561ILL) {
            long j3 = this.f5186lIII;
            if (jM4840iILLL1 > j3) {
                this.f25561ILL = true;
                this.f25560IL1Iii.onPositionAdvancing(System.currentTimeMillis() - Util.usToMs(Util.getPlayoutDurationForMediaDuration(Util.usToMs(jM4840iILLL1 - j3), this.f5190il)));
            }
        }
        this.f25564LL1IL = jNanoTime;
        this.f5186lIII = jM4840iILLL1;
        this.f5180L111 = zM4863IL;
        return jM4840iILLL1;
    }

    public final void Lil(long j) {
        Method method;
        if (!this.f5188llL1ii || (method = this.f5177ILl) == null || j - this.f5187lIlii < 500000) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) Util.castNonNull((Integer) method.invoke(Assertions.checkNotNull(this.f25559I1I), null))).intValue()) * 1000) - this.f5182L11I;
            this.f25565Lil = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f25565Lil = jMax;
            if (jMax > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                this.f25560IL1Iii.onInvalidLatency(jMax);
                this.f25565Lil = 0L;
            }
        } catch (Exception unused) {
            this.f5177ILl = null;
        }
        this.f5187lIlii = j;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m4838Ll1(long j) {
        int playState = ((AudioTrack) Assertions.checkNotNull(this.f25559I1I)).getPlayState();
        if (this.f5179IiL) {
            if (playState == 2) {
                this.f25566LlLI1 = false;
                return false;
            }
            if (playState == 1 && m4844lLi1LL() == 0) {
                return false;
            }
        }
        boolean z = this.f25566LlLI1;
        boolean zM4839L11I = m4839L11I(j);
        this.f25566LlLI1 = zM4839L11I;
        if (z && !zM4839L11I && playState != 1) {
            this.f25560IL1Iii.onUnderrun(this.f25563Ilil, Util.usToMs(this.f5182L11I));
        }
        return true;
    }

    public final void iIi1() {
        this.f5181Ll1 = 0L;
        this.f25557I11L = 0;
        this.f5191lL = 0;
        this.f5185lIiI = 0L;
        this.f25564LL1IL = 0L;
        this.f5193 = 0L;
        this.f25561ILL = false;
    }

    public void iIlLiL(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f25559I1I = audioTrack;
        this.f5178IL = i2;
        this.f25563Ilil = i3;
        this.f5189lLi1LL = new Lil(audioTrack);
        this.f5184iILLL1 = audioTrack.getSampleRate();
        this.f5179IiL = z && LlLI1(i);
        boolean zIsEncodingLinearPcm = Util.isEncodingLinearPcm(i);
        this.f5188llL1ii = zIsEncodingLinearPcm;
        this.f5182L11I = zIsEncodingLinearPcm ? ILil(i3 / i2) : -9223372036854775807L;
        this.f25567iIi1 = 0L;
        this.f25568iIlLiL = 0L;
        this.f25558I11li1 = 0L;
        this.f25566LlLI1 = false;
        this.f25569llliI = -9223372036854775807L;
        this.f5192l = -9223372036854775807L;
        this.f5187lIlii = 0L;
        this.f25565Lil = 0L;
        this.f5190il = 1.0f;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m4841lIiI(long j, long j2) {
        Lil lil = (Lil) Assertions.checkNotNull(this.f5189lLi1LL);
        if (lil.Ilil(j)) {
            long jI1I = lil.I1I();
            long jILil = lil.ILil();
            if (Math.abs(jI1I - j) > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                this.f25560IL1Iii.onSystemTimeUsMismatch(jILil, jI1I, j, j2);
                lil.m4866lLi1LL();
            } else if (Math.abs(ILil(jILil) - j2) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                lil.IL1Iii();
            } else {
                this.f25560IL1Iii.onPositionFramesMismatch(jILil, jI1I, j, j2);
                lil.m4866lLi1LL();
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long m4844lLi1LL() {
        AudioTrack audioTrack = (AudioTrack) Assertions.checkNotNull(this.f25559I1I);
        if (this.f25569llliI != -9223372036854775807L) {
            return Math.min(this.f5183LlLLL, this.f51951 + ((((SystemClock.elapsedRealtime() * 1000) - this.f25569llliI) * ((long) this.f5184iILLL1)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f5179IiL) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f25558I11li1 = this.f25567iIi1;
            }
            playbackHeadPosition += this.f25558I11li1;
        }
        if (Util.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.f25567iIi1 > 0 && playState == 3) {
                if (this.f5192l == -9223372036854775807L) {
                    this.f5192l = SystemClock.elapsedRealtime();
                }
                return this.f25567iIi1;
            }
            this.f5192l = -9223372036854775807L;
        }
        if (this.f25567iIi1 > playbackHeadPosition) {
            this.f25568iIlLiL++;
        }
        this.f25567iIi1 = playbackHeadPosition;
        return playbackHeadPosition + (this.f25568iIlLiL << 32);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m4845il() {
        return ((AudioTrack) Assertions.checkNotNull(this.f25559I1I)).getPlayState() == 3;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m4846lL() {
        ((Lil) Assertions.checkNotNull(this.f5189lLi1LL)).m4865iILLL1();
    }

    public AudioTrackPositionTracker(Listener listener) {
        this.f25560IL1Iii = (Listener) Assertions.checkNotNull(listener);
        if (Util.SDK_INT >= 18) {
            try {
                this.f5177ILl = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f25562ILil = new long[10];
    }

    public int I1I(long j) {
        return this.f25563Ilil - ((int) (j - (m4844lLi1LL() * ((long) this.f5178IL))));
    }

    public final long ILil(long j) {
        return (j * 1000000) / ((long) this.f5184iILLL1);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m4835ILl() {
        long jM4840iILLL1 = m4840iILLL1();
        if (jM4840iILLL1 != 0) {
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - this.f5185lIiI >= 30000) {
                long[] jArr = this.f25562ILil;
                int i = this.f5191lL;
                jArr[i] = jM4840iILLL1 - jNanoTime;
                this.f5191lL = (i + 1) % 10;
                int i2 = this.f25557I11L;
                if (i2 < 10) {
                    this.f25557I11L = i2 + 1;
                }
                this.f5185lIiI = jNanoTime;
                this.f5181Ll1 = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f25557I11L;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f5181Ll1 += this.f25562ILil[i3] / ((long) i4);
                    i3++;
                }
            }
            if (this.f5179IiL) {
                return;
            }
            m4841lIiI(jNanoTime, jM4840iILLL1);
            Lil(jNanoTime);
        }
    }

    public long Ilil(long j) {
        return Util.usToMs(ILil(j - m4844lLi1LL()));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m4837IiL(long j) {
        this.f51951 = m4844lLi1LL();
        this.f25569llliI = SystemClock.elapsedRealtime() * 1000;
        this.f5183LlLLL = j;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m4839L11I(long j) {
        if (j <= m4844lLi1LL() && !IL1Iii()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long m4840iILLL1() {
        return ILil(m4844lLi1LL());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m4842lIlii() {
        iIi1();
        this.f25559I1I = null;
        this.f5189lLi1LL = null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m4843llL1ii() {
        iIi1();
        if (this.f25569llliI == -9223372036854775807L) {
            ((Lil) Assertions.checkNotNull(this.f5189lLi1LL)).m4865iILLL1();
            return true;
        }
        return false;
    }
}
