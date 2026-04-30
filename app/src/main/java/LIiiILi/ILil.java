package LIiiILi;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ILil extends BinarySearchSeeker {

    /* JADX INFO: renamed from: LIiiILi.ILil$ILil, reason: collision with other inner class name */
    public static final class C0045ILil implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final FlacFrameReader.SampleNumberHolder f22491I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final FlacStreamMetadata f22492IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f22493ILil;

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public /* synthetic */ void onSeekFinished() {
            com.google.android.exoplayer2.extractor.IL1Iii.IL1Iii(this);
        }

        public C0045ILil(FlacStreamMetadata flacStreamMetadata, int i) {
            this.f22492IL1Iii = flacStreamMetadata;
            this.f22493ILil = i;
            this.f22491I1I = new FlacFrameReader.SampleNumberHolder();
        }

        public final long IL1Iii(ExtractorInput extractorInput) throws IOException {
            while (extractorInput.getPeekPosition() < extractorInput.getLength() - 6 && !FlacFrameReader.checkFrameHeaderFromPeek(extractorInput, this.f22492IL1Iii, this.f22493ILil, this.f22491I1I)) {
                extractorInput.advancePeekPosition(1);
            }
            if (extractorInput.getPeekPosition() >= extractorInput.getLength() - 6) {
                extractorInput.advancePeekPosition((int) (extractorInput.getLength() - extractorInput.getPeekPosition()));
                return this.f22492IL1Iii.totalSamples;
            }
            return this.f22491I1I.sampleNumber;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        public BinarySearchSeeker.TimestampSearchResult searchForTimestamp(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            long jIL1Iii = IL1Iii(extractorInput);
            long peekPosition = extractorInput.getPeekPosition();
            extractorInput.advancePeekPosition(Math.max(6, this.f22492IL1Iii.minFrameSize));
            long jIL1Iii2 = IL1Iii(extractorInput);
            long peekPosition2 = extractorInput.getPeekPosition();
            if (jIL1Iii <= j && jIL1Iii2 > j) {
                return BinarySearchSeeker.TimestampSearchResult.targetFoundResult(peekPosition);
            }
            if (jIL1Iii2 <= j) {
                return BinarySearchSeeker.TimestampSearchResult.underestimatedResult(jIL1Iii2, peekPosition2);
            }
            return BinarySearchSeeker.TimestampSearchResult.overestimatedResult(jIL1Iii, position);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILil(final FlacStreamMetadata flacStreamMetadata, int i, long j, long j2) {
        super(new BinarySearchSeeker.SeekTimestampConverter() { // from class: LIiiILi.IL1Iii
            @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
            public final long timeUsToTargetTime(long j3) {
                return flacStreamMetadata.getSampleNumber(j3);
            }
        }, new C0045ILil(flacStreamMetadata, i), flacStreamMetadata.getDurationUs(), 0L, flacStreamMetadata.totalSamples, j, j2, flacStreamMetadata.getApproxBytesPerFrame(), Math.max(6, flacStreamMetadata.minFrameSize));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
