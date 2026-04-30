package com.google.android.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f25587I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f25588IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f25589ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f25590Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f5214IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f5215lLi1LL;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f25591I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AudioTrack f25592IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final AudioTimestamp f25593ILil = new AudioTimestamp();

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f25594Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f5216IL;

        public boolean I1I() {
            boolean timestamp = this.f25592IL1Iii.getTimestamp(this.f25593ILil);
            if (timestamp) {
                long j = this.f25593ILil.framePosition;
                if (this.f5216IL > j) {
                    this.f25591I1I++;
                }
                this.f5216IL = j;
                this.f25594Ilil = j + (this.f25591I1I << 32);
            }
            return timestamp;
        }

        public long IL1Iii() {
            return this.f25594Ilil;
        }

        public long ILil() {
            return this.f25593ILil.nanoTime / 1000;
        }

        public IL1Iii(AudioTrack audioTrack) {
            this.f25592IL1Iii = audioTrack;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4866lLi1LL() {
        m4864IiL(4);
    }

    public long I1I() {
        IL1Iii iL1Iii = this.f25588IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.ILil();
        }
        return -9223372036854775807L;
    }

    public void IL1Iii() {
        if (this.f25589ILil == 4) {
            m4865iILLL1();
        }
    }

    public long ILil() {
        IL1Iii iL1Iii = this.f25588IL1Iii;
        if (iL1Iii != null) {
            return iL1Iii.IL1Iii();
        }
        return -1L;
    }

    public boolean Ilil(long j) {
        IL1Iii iL1Iii = this.f25588IL1Iii;
        if (iL1Iii == null || j - this.f25590Ilil < this.f5214IL) {
            return false;
        }
        this.f25590Ilil = j;
        boolean zI1I = iL1Iii.I1I();
        int i = this.f25589ILil;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zI1I) {
                        m4865iILLL1();
                        return zI1I;
                    }
                } else if (!zI1I) {
                    m4865iILLL1();
                    return zI1I;
                }
            } else {
                if (!zI1I) {
                    m4865iILLL1();
                    return zI1I;
                }
                if (this.f25588IL1Iii.IL1Iii() > this.f5215lLi1LL) {
                    m4864IiL(2);
                    return zI1I;
                }
            }
        } else {
            if (zI1I) {
                if (this.f25588IL1Iii.ILil() < this.f25587I1I) {
                    return false;
                }
                this.f5215lLi1LL = this.f25588IL1Iii.IL1Iii();
                m4864IiL(1);
                return zI1I;
            }
            if (j - this.f25587I1I > 500000) {
                m4864IiL(3);
            }
        }
        return zI1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m4863IL() {
        return this.f25589ILil == 2;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m4864IiL(int i) {
        this.f25589ILil = i;
        if (i == 0) {
            this.f25590Ilil = 0L;
            this.f5215lLi1LL = -1L;
            this.f25587I1I = System.nanoTime() / 1000;
            this.f5214IL = 10000L;
            return;
        }
        if (i == 1) {
            this.f5214IL = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f5214IL = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.f5214IL = 500000L;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m4865iILLL1() {
        if (this.f25588IL1Iii != null) {
            m4864IiL(0);
        }
    }

    public Lil(AudioTrack audioTrack) {
        if (Util.SDK_INT >= 19) {
            this.f25588IL1Iii = new IL1Iii(audioTrack);
            m4865iILLL1();
        } else {
            this.f25588IL1Iii = null;
            m4864IiL(3);
        }
    }
}
