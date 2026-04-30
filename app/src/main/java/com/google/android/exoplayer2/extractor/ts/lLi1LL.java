package com.google.android.exoplayer2.extractor.ts;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLi1LL extends BinarySearchSeeker {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.l丨Li1LL$ILil */
    public static final class ILil implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TimestampAdjuster f25779IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ParsableByteArray f25780ILil;

        public final BinarySearchSeeker.TimestampSearchResult IL1Iii(ParsableByteArray parsableByteArray, long j, long j2) {
            int position = -1;
            int position2 = -1;
            long j3 = -9223372036854775807L;
            while (parsableByteArray.bytesLeft() >= 4) {
                if (lLi1LL.ILil(parsableByteArray.getData(), parsableByteArray.getPosition()) != 442) {
                    parsableByteArray.skipBytes(1);
                } else {
                    parsableByteArray.skipBytes(4);
                    long jM4950Ll1 = iILLL1.m4950Ll1(parsableByteArray);
                    if (jM4950Ll1 != -9223372036854775807L) {
                        long jAdjustTsTimestamp = this.f25779IL1Iii.adjustTsTimestamp(jM4950Ll1);
                        if (jAdjustTsTimestamp > j) {
                            return j3 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j2) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j2 + ((long) position2));
                        }
                        if (SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + jAdjustTsTimestamp > j) {
                            return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j2 + ((long) parsableByteArray.getPosition()));
                        }
                        position2 = parsableByteArray.getPosition();
                        j3 = jAdjustTsTimestamp;
                    }
                    ILil(parsableByteArray);
                    position = parsableByteArray.getPosition();
                }
            }
            return j3 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j3, j2 + ((long) position)) : BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
        }

        public ILil(TimestampAdjuster timestampAdjuster) {
            this.f25779IL1Iii = timestampAdjuster;
            this.f25780ILil = new ParsableByteArray();
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public void onSeekFinished() {
            this.f25780ILil.reset(Util.EMPTY_BYTE_ARRAY);
        }

        public static void ILil(ParsableByteArray parsableByteArray) {
            int iILil;
            int iLimit = parsableByteArray.limit();
            if (parsableByteArray.bytesLeft() < 10) {
                parsableByteArray.setPosition(iLimit);
                return;
            }
            parsableByteArray.skipBytes(9);
            int unsignedByte = parsableByteArray.readUnsignedByte() & 7;
            if (parsableByteArray.bytesLeft() < unsignedByte) {
                parsableByteArray.setPosition(iLimit);
                return;
            }
            parsableByteArray.skipBytes(unsignedByte);
            if (parsableByteArray.bytesLeft() < 4) {
                parsableByteArray.setPosition(iLimit);
                return;
            }
            if (lLi1LL.ILil(parsableByteArray.getData(), parsableByteArray.getPosition()) == 443) {
                parsableByteArray.skipBytes(4);
                int unsignedShort = parsableByteArray.readUnsignedShort();
                if (parsableByteArray.bytesLeft() < unsignedShort) {
                    parsableByteArray.setPosition(iLimit);
                    return;
                }
                parsableByteArray.skipBytes(unsignedShort);
            }
            while (parsableByteArray.bytesLeft() >= 4 && (iILil = lLi1LL.ILil(parsableByteArray.getData(), parsableByteArray.getPosition())) != 442 && iILil != 441 && (iILil >>> 8) == 1) {
                parsableByteArray.skipBytes(4);
                if (parsableByteArray.bytesLeft() < 2) {
                    parsableByteArray.setPosition(iLimit);
                    return;
                }
                parsableByteArray.setPosition(Math.min(parsableByteArray.limit(), parsableByteArray.getPosition() + parsableByteArray.readUnsignedShort()));
            }
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(20000L, extractorInput.getLength() - position);
            this.f25780ILil.reset(iMin);
            extractorInput.peekFully(this.f25780ILil.getData(), 0, iMin);
            return IL1Iii(this.f25780ILil, j, position);
        }
    }

    public lLi1LL(TimestampAdjuster timestampAdjuster, long j, long j2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new ILil(timestampAdjuster), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int ILil(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
