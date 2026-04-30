package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C1902il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f25782IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f25784Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f5385IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f5389lLi1LL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final TimestampAdjuster f25783ILil = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f5388iILLL1 = -9223372036854775807L;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f5386IiL = -9223372036854775807L;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f5387L11I = -9223372036854775807L;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ParsableByteArray f25781I1I = new ParsableByteArray();

    public TimestampAdjuster I1I() {
        return this.f25783ILil;
    }

    public final int IL1Iii(ExtractorInput extractorInput) {
        this.f25781I1I.reset(Util.EMPTY_BYTE_ARRAY);
        this.f5385IL = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    public long ILil() {
        return this.f5387L11I;
    }

    public int Ilil(ExtractorInput extractorInput, PositionHolder positionHolder, int i) {
        if (i <= 0) {
            return IL1Iii(extractorInput);
        }
        if (!this.f5389lLi1LL) {
            return m4959IiL(extractorInput, positionHolder, i);
        }
        if (this.f5386IiL == -9223372036854775807L) {
            return IL1Iii(extractorInput);
        }
        if (!this.f25784Ilil) {
            return m4962lLi1LL(extractorInput, positionHolder, i);
        }
        long j = this.f5388iILLL1;
        if (j == -9223372036854775807L) {
            return IL1Iii(extractorInput);
        }
        long jAdjustTsTimestamp = this.f25783ILil.adjustTsTimestamp(this.f5386IiL) - this.f25783ILil.adjustTsTimestamp(j);
        this.f5387L11I = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            StringBuilder sb = new StringBuilder(65);
            sb.append("Invalid duration: ");
            sb.append(jAdjustTsTimestamp);
            sb.append(". Using TIME_UNSET instead.");
            Log.w("TsDurationReader", sb.toString());
            this.f5387L11I = -9223372036854775807L;
        }
        return IL1Iii(extractorInput);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m4958IL() {
        return this.f5385IL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m4962lLi1LL(ExtractorInput extractorInput, PositionHolder positionHolder, int i) throws IOException {
        int iMin = (int) Math.min(this.f25782IL1Iii, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.position = j;
            return 1;
        }
        this.f25781I1I.reset(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f25781I1I.getData(), 0, iMin);
        this.f5388iILLL1 = m4961iILLL1(this.f25781I1I, i);
        this.f25784Ilil = true;
        return 0;
    }

    public C1902il(int i) {
        this.f25782IL1Iii = i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m4959IiL(ExtractorInput extractorInput, PositionHolder positionHolder, int i) throws IOException {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(this.f25782IL1Iii, length);
        long j = length - ((long) iMin);
        if (extractorInput.getPosition() != j) {
            positionHolder.position = j;
            return 1;
        }
        this.f25781I1I.reset(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f25781I1I.getData(), 0, iMin);
        this.f5386IiL = m4960L11I(this.f25781I1I, i);
        this.f5389lLi1LL = true;
        return 0;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final long m4960L11I(ParsableByteArray parsableByteArray, int i) {
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        for (int i2 = iLimit - 188; i2 >= position; i2--) {
            if (TsUtil.isStartOfTsPacket(parsableByteArray.getData(), position, iLimit, i2)) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(parsableByteArray, i2, i);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final long m4961iILLL1(ParsableByteArray parsableByteArray, int i) {
        int iLimit = parsableByteArray.limit();
        for (int position = parsableByteArray.getPosition(); position < iLimit; position++) {
            if (parsableByteArray.getData()[position] == 71) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(parsableByteArray, position, i);
                if (pcrFromPacket != -9223372036854775807L) {
                    return pcrFromPacket;
                }
            }
        }
        return -9223372036854775807L;
    }
}
