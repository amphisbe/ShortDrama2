package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25775I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f25778Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f5381IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TimestampAdjuster f25776IL1Iii = new TimestampAdjuster(0);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f5384lLi1LL = -9223372036854775807L;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f5383iILLL1 = -9223372036854775807L;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long f5382IiL = -9223372036854775807L;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableByteArray f25777ILil = new ParsableByteArray();

    public static boolean IL1Iii(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static long m4951lIiI(byte[] bArr) {
        byte b = bArr[0];
        long j = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long I1I() {
        return this.f5382IiL;
    }

    public final int ILil(ExtractorInput extractorInput) {
        this.f25777ILil.reset(Util.EMPTY_BYTE_ARRAY);
        this.f25775I1I = true;
        extractorInput.resetPeekPosition();
        return 0;
    }

    public boolean Ilil() {
        return this.f25775I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TimestampAdjuster m4952IL() {
        return this.f25776IL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m4955iILLL1(ExtractorInput extractorInput, PositionHolder positionHolder) {
        if (!this.f25778Ilil) {
            return m4957il(extractorInput, positionHolder);
        }
        if (this.f5383iILLL1 == -9223372036854775807L) {
            return ILil(extractorInput);
        }
        if (!this.f5381IL) {
            return m4953IiL(extractorInput, positionHolder);
        }
        long j = this.f5384lLi1LL;
        if (j == -9223372036854775807L) {
            return ILil(extractorInput);
        }
        long jAdjustTsTimestamp = this.f25776IL1Iii.adjustTsTimestamp(this.f5383iILLL1) - this.f25776IL1Iii.adjustTsTimestamp(j);
        this.f5382IiL = jAdjustTsTimestamp;
        if (jAdjustTsTimestamp < 0) {
            StringBuilder sb = new StringBuilder(65);
            sb.append("Invalid duration: ");
            sb.append(jAdjustTsTimestamp);
            sb.append(". Using TIME_UNSET instead.");
            Log.w("PsDurationReader", sb.toString());
            this.f5382IiL = -9223372036854775807L;
        }
        return ILil(extractorInput);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m4956lLi1LL(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static long m4950Ll1(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        if (parsableByteArray.bytesLeft() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.readBytes(bArr, 0, 9);
        parsableByteArray.setPosition(position);
        if (!IL1Iii(bArr)) {
            return -9223372036854775807L;
        }
        return m4951lIiI(bArr);
    }

    public final long ILL(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        for (int iLimit = parsableByteArray.limit() - 4; iLimit >= position; iLimit--) {
            if (m4956lLi1LL(parsableByteArray.getData(), iLimit) == 442) {
                parsableByteArray.setPosition(iLimit + 4);
                long jM4950Ll1 = m4950Ll1(parsableByteArray);
                if (jM4950Ll1 != -9223372036854775807L) {
                    return jM4950Ll1;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m4953IiL(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int iMin = (int) Math.min(20000L, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.position = j;
            return 1;
        }
        this.f25777ILil.reset(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f25777ILil.getData(), 0, iMin);
        this.f5384lLi1LL = m4954L11I(this.f25777ILil);
        this.f5381IL = true;
        return 0;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final long m4954L11I(ParsableByteArray parsableByteArray) {
        int iLimit = parsableByteArray.limit();
        for (int position = parsableByteArray.getPosition(); position < iLimit - 3; position++) {
            if (m4956lLi1LL(parsableByteArray.getData(), position) == 442) {
                parsableByteArray.setPosition(position + 4);
                long jM4950Ll1 = m4950Ll1(parsableByteArray);
                if (jM4950Ll1 != -9223372036854775807L) {
                    return jM4950Ll1;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int m4957il(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long length = extractorInput.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - ((long) iMin);
        if (extractorInput.getPosition() != j) {
            positionHolder.position = j;
            return 1;
        }
        this.f25777ILil.reset(iMin);
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f25777ILil.getData(), 0, iMin);
        this.f5383iILLL1 = ILL(this.f25777ILil);
        this.f25778Ilil = true;
        return 0;
    }
}
