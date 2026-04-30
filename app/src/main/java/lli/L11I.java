package Lli;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: Lli.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class L11I implements InterfaceC1300ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f23254I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lIiI f23255IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public long f23256ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f23257ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f23258Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LlLI1 f2218IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f2219IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long f2220Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f2221L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f2222iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f2223lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long f2224il;

    /* JADX INFO: renamed from: Lli.L丨1丨1丨I$ILil */
    public final class ILil implements SeekMap {
        public ILil() {
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public long getDurationUs() {
            return L11I.this.f2218IL.ILil(L11I.this.f2223lLi1LL);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j) {
            return new SeekMap.SeekPoints(new SeekPoint(j, Util.constrainValue((L11I.this.f23257ILil + ((L11I.this.f2218IL.I1I(j) * (L11I.this.f23254I1I - L11I.this.f23257ILil)) / L11I.this.f2223lLi1LL)) - 30000, L11I.this.f23257ILil, L11I.this.f23254I1I - 1)));
        }
    }

    @Override // Lli.InterfaceC1300ILl
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public ILil createSeekMap() {
        if (this.f2223lLi1LL != 0) {
            return new ILil();
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2676IiL(ExtractorInput extractorInput) throws IOException {
        while (true) {
            this.f23255IL1Iii.I1I(extractorInput);
            this.f23255IL1Iii.IL1Iii(extractorInput, false);
            lIiI liii = this.f23255IL1Iii;
            if (liii.f23260I1I > this.f2219IiL) {
                extractorInput.resetPeekPosition();
                return;
            } else {
                extractorInput.skipFully(liii.f2226IiL + liii.f2227L11I);
                this.f2221L11I = extractorInput.getPosition();
                this.f23256ILL = this.f23255IL1Iii.f23260I1I;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long m2677iILLL1(ExtractorInput extractorInput) throws IOException {
        this.f23255IL1Iii.ILil();
        if (!this.f23255IL1Iii.I1I(extractorInput)) {
            throw new EOFException();
        }
        this.f23255IL1Iii.IL1Iii(extractorInput, false);
        lIiI liii = this.f23255IL1Iii;
        extractorInput.skipFully(liii.f2226IiL + liii.f2227L11I);
        long j = this.f23255IL1Iii.f23260I1I;
        while (true) {
            lIiI liii2 = this.f23255IL1Iii;
            if ((liii2.f23263ILil & 4) == 4 || !liii2.I1I(extractorInput) || extractorInput.getPosition() >= this.f23254I1I || !this.f23255IL1Iii.IL1Iii(extractorInput, true)) {
                break;
            }
            lIiI liii3 = this.f23255IL1Iii;
            if (!ExtractorUtil.skipFullyQuietly(extractorInput, liii3.f2226IiL + liii3.f2227L11I)) {
                break;
            }
            j = this.f23255IL1Iii.f23260I1I;
        }
        return j;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long m2678lLi1LL(ExtractorInput extractorInput) throws IOException {
        if (this.f2221L11I == this.f2224il) {
            return -1L;
        }
        long position = extractorInput.getPosition();
        if (!this.f23255IL1Iii.m2679IL(extractorInput, this.f2224il)) {
            long j = this.f2221L11I;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f23255IL1Iii.IL1Iii(extractorInput, false);
        extractorInput.resetPeekPosition();
        long j2 = this.f2219IiL;
        lIiI liii = this.f23255IL1Iii;
        long j3 = liii.f23260I1I;
        long j4 = j2 - j3;
        int i = liii.f2226IiL + liii.f2227L11I;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.f2224il = position;
            this.f2220Ll1 = j3;
        } else {
            this.f2221L11I = extractorInput.getPosition() + ((long) i);
            this.f23256ILL = this.f23255IL1Iii.f23260I1I;
        }
        long j5 = this.f2224il;
        long j6 = this.f2221L11I;
        if (j5 - j6 < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
            this.f2224il = j6;
            return j6;
        }
        long position2 = extractorInput.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j7 = this.f2224il;
        long j8 = this.f2221L11I;
        return Util.constrainValue(position2 + ((j4 * (j7 - j8)) / (this.f2220Ll1 - this.f23256ILL)), j8, j7 - 1);
    }

    @Override // Lli.InterfaceC1300ILl
    public long read(ExtractorInput extractorInput) throws IOException {
        int i = this.f23258Ilil;
        if (i == 0) {
            long position = extractorInput.getPosition();
            this.f2222iILLL1 = position;
            this.f23258Ilil = 1;
            long j = this.f23254I1I - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jM2678lLi1LL = m2678lLi1LL(extractorInput);
                if (jM2678lLi1LL != -1) {
                    return jM2678lLi1LL;
                }
                this.f23258Ilil = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m2676IiL(extractorInput);
            this.f23258Ilil = 4;
            return -(this.f23256ILL + 2);
        }
        this.f2223lLi1LL = m2677iILLL1(extractorInput);
        this.f23258Ilil = 4;
        return this.f2222iILLL1;
    }

    @Override // Lli.InterfaceC1300ILl
    public void startSeek(long j) {
        this.f2219IiL = Util.constrainValue(j, 0L, this.f2223lLi1LL - 1);
        this.f23258Ilil = 2;
        this.f2221L11I = this.f23257ILil;
        this.f2224il = this.f23254I1I;
        this.f23256ILL = 0L;
        this.f2220Ll1 = this.f2223lLi1LL;
    }

    public L11I(LlLI1 llLI1, long j, long j2, long j3, long j4, boolean z) {
        boolean z2;
        if (j >= 0 && j2 > j) {
            z2 = true;
        } else {
            z2 = false;
        }
        Assertions.checkArgument(z2);
        this.f2218IL = llLI1;
        this.f23257ILil = j;
        this.f23254I1I = j2;
        if (j3 != j2 - j && !z) {
            this.f23258Ilil = 0;
        } else {
            this.f2223lLi1LL = j4;
            this.f23258Ilil = 4;
        }
        this.f23255IL1Iii = new lIiI();
    }
}
