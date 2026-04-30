package com.google.android.exoplayer2.extractor.ts;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L11I extends BinarySearchSeeker {

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.L丨1丨1丨I$IL1Iii */
    public static final class IL1Iii implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25762I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TimestampAdjuster f25763IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ParsableByteArray f25764ILil = new ParsableByteArray();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f5375IL;

        public final BinarySearchSeeker.TimestampSearchResult IL1Iii(ParsableByteArray parsableByteArray, long j, long j2) {
            int iFindSyncBytePosition;
            int iFindSyncBytePosition2;
            int iLimit = parsableByteArray.limit();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (parsableByteArray.bytesLeft() >= 188 && (iFindSyncBytePosition2 = (iFindSyncBytePosition = TsUtil.findSyncBytePosition(parsableByteArray.getData(), parsableByteArray.getPosition(), iLimit)) + 188) <= iLimit) {
                long pcrFromPacket = TsUtil.readPcrFromPacket(parsableByteArray, iFindSyncBytePosition, this.f25762I1I);
                if (pcrFromPacket != -9223372036854775807L) {
                    long jAdjustTsTimestamp = this.f25763IL1Iii.adjustTsTimestamp(pcrFromPacket);
                    if (jAdjustTsTimestamp > j) {
                        return j5 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jAdjustTsTimestamp, j2) : BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j2 + j4);
                    }
                    if (SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US + jAdjustTsTimestamp > j) {
                        return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(j2 + ((long) iFindSyncBytePosition));
                    }
                    j4 = iFindSyncBytePosition;
                    j5 = jAdjustTsTimestamp;
                }
                parsableByteArray.setPosition(iFindSyncBytePosition2);
                j3 = iFindSyncBytePosition2;
            }
            return j5 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.underestimatedResult(j5, j2 + j3) : BinarySearchSeeker.TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public void onSeekFinished() {
            this.f25764ILil.reset(Util.EMPTY_BYTE_ARRAY);
        }

        public IL1Iii(int i, TimestampAdjuster timestampAdjuster, int i2) {
            this.f25762I1I = i;
            this.f25763IL1Iii = timestampAdjuster;
            this.f5375IL = i2;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(this.f5375IL, extractorInput.getLength() - position);
            this.f25764ILil.reset(iMin);
            extractorInput.peekFully(this.f25764ILil.getData(), 0, iMin);
            return IL1Iii(this.f25764ILil, j, position);
        }
    }

    public L11I(TimestampAdjuster timestampAdjuster, long j, long j2, int i, int i2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new IL1Iii(i, timestampAdjuster, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
