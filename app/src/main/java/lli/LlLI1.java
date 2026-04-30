package Lli;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ExtractorOutput f23243I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long f23245ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public TrackOutput f23246ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f23247Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1300ILl f2209IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f2210IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f2211Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f2212L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f2213iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f2214lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f2215lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Ll1 f23244IL1Iii = new Ll1();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public ILil f2216il = new ILil();

    public static final class I1I implements InterfaceC1300ILl {
        public I1I() {
        }

        @Override // Lli.InterfaceC1300ILl
        public void startSeek(long j) {
        }

        @Override // Lli.InterfaceC1300ILl
        public SeekMap createSeekMap() {
            return new SeekMap.Unseekable(-9223372036854775807L);
        }

        @Override // Lli.InterfaceC1300ILl
        public long read(ExtractorInput extractorInput) {
            return -1L;
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Format f23248IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public InterfaceC1300ILl f23249ILil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public abstract boolean mo2666L11I(ParsableByteArray parsableByteArray, long j, ILil iLil);

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract long mo2667lLi1LL(ParsableByteArray parsableByteArray);

    public long I1I(long j) {
        return (((long) this.f2212L11I) * j) / 1000000;
    }

    public final void IL1Iii() {
        Assertions.checkStateNotNull(this.f23246ILil);
        Util.castNonNull(this.f23243I1I);
    }

    public final int ILL(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long j = this.f2209IL.read(extractorInput);
        if (j >= 0) {
            positionHolder.position = j;
            return 1;
        }
        if (j < -1) {
            Ilil(-(j + 2));
        }
        if (!this.f2211Ll1) {
            this.f23243I1I.seekMap((SeekMap) Assertions.checkStateNotNull(this.f2209IL.createSeekMap()));
            this.f2211Ll1 = true;
        }
        if (this.f23245ILL <= 0 && !this.f23244IL1Iii.m2673IL(extractorInput)) {
            this.f2210IiL = 3;
            return -1;
        }
        this.f23245ILL = 0L;
        ParsableByteArray parsableByteArrayI1I = this.f23244IL1Iii.I1I();
        long jMo2667lLi1LL = mo2667lLi1LL(parsableByteArrayI1I);
        if (jMo2667lLi1LL >= 0) {
            long j2 = this.f2213iILLL1;
            if (j2 + jMo2667lLi1LL >= this.f23247Ilil) {
                long jILil = ILil(j2);
                this.f23246ILil.sampleData(parsableByteArrayI1I, parsableByteArrayI1I.limit());
                this.f23246ILil.sampleMetadata(jILil, 1, parsableByteArrayI1I.limit(), 0, null);
                this.f23247Ilil = -1L;
            }
        }
        this.f2213iILLL1 += jMo2667lLi1LL;
        return 0;
    }

    public void Ilil(long j) {
        this.f2213iILLL1 = j;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2668IL(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.f23243I1I = extractorOutput;
        this.f23246ILil = trackOutput;
        mo2665Ll1(true);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m2669IiL(ExtractorInput extractorInput) {
        while (this.f23244IL1Iii.m2673IL(extractorInput)) {
            this.f23245ILL = extractorInput.getPosition() - this.f2215lLi1LL;
            if (!mo2666L11I(this.f23244IL1Iii.I1I(), this.f2215lLi1LL, this.f2216il)) {
                return true;
            }
            this.f2215lLi1LL = extractorInput.getPosition();
        }
        this.f2210IiL = 3;
        return false;
    }

    /* JADX INFO: renamed from: Ll丨1 */
    public void mo2665Ll1(boolean z) {
        if (z) {
            this.f2216il = new ILil();
            this.f2215lLi1LL = 0L;
            this.f2210IiL = 0;
        } else {
            this.f2210IiL = 1;
        }
        this.f23247Ilil = -1L;
        this.f2213iILLL1 = 0L;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m2671lIiI(long j, long j2) {
        this.f23244IL1Iii.Ilil();
        if (j == 0) {
            mo2665Ll1(!this.f2211Ll1);
        } else if (this.f2210IiL != 0) {
            this.f23247Ilil = I1I(j2);
            ((InterfaceC1300ILl) Util.castNonNull(this.f2209IL)).startSeek(this.f23247Ilil);
            this.f2210IiL = 2;
        }
    }

    public long ILil(long j) {
        return (j * 1000000) / ((long) this.f2212L11I);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m2670iILLL1(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        IL1Iii();
        int i = this.f2210IiL;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                Util.castNonNull(this.f2209IL);
                return ILL(extractorInput, positionHolder);
            }
            extractorInput.skipFully((int) this.f2215lLi1LL);
            this.f2210IiL = 2;
            return 0;
        }
        return m2672il(extractorInput);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m2672il(ExtractorInput extractorInput) {
        boolean z;
        if (!m2669IiL(extractorInput)) {
            return -1;
        }
        Format format = this.f2216il.f23248IL1Iii;
        this.f2212L11I = format.sampleRate;
        if (!this.f2214lIiI) {
            this.f23246ILil.format(format);
            this.f2214lIiI = true;
        }
        InterfaceC1300ILl interfaceC1300ILl = this.f2216il.f23249ILil;
        if (interfaceC1300ILl != null) {
            this.f2209IL = interfaceC1300ILl;
        } else if (extractorInput.getLength() == -1) {
            this.f2209IL = new I1I();
        } else {
            lIiI liiiILil = this.f23244IL1Iii.ILil();
            if ((liiiILil.f23263ILil & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.f2209IL = new L11I(this, this.f2215lLi1LL, extractorInput.getLength(), liiiILil.f2226IiL + liiiILil.f2227L11I, liiiILil.f23260I1I, z);
        }
        this.f2210IiL = 2;
        this.f23244IL1Iii.m2674lLi1LL();
        return 0;
    }
}
