package p101iL11ll;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderOutputBuffer;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p101iL11ll.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I1I implements SubtitleDecoder {
    private static final int NUM_INPUT_BUFFERS = 10;
    private static final int NUM_OUTPUT_BUFFERS = 2;
    private final ArrayDeque<ILil> availableInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<SubtitleOutputBuffer> availableOutputBuffers;

    @Nullable
    private ILil dequeuedInputBuffer;
    private long playbackPositionUs;
    private long queuedInputBufferCount;
    private final PriorityQueue<ILil> queuedInputBuffers;

    /* JADX INFO: renamed from: iL1丨1ll.I1I$I1I, reason: collision with other inner class name */
    public static final class C1043I1I extends SubtitleOutputBuffer {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public DecoderOutputBuffer.Owner f15328ill;

        @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer
        public final void release() {
            this.f15328ill.releaseOutputBuffer(this);
        }

        public C1043I1I(DecoderOutputBuffer.Owner owner) {
            this.f15328ill = owner;
        }
    }

    public static final class ILil extends SubtitleInputBuffer implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public long f15329ill;

        public ILil() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public int compareTo(ILil iLil) {
            if (isEndOfStream() != iLil.isEndOfStream()) {
                if (!isEndOfStream()) {
                    return -1;
                }
                return 1;
            }
            long j = this.timeUs - iLil.timeUs;
            if (j == 0) {
                j = this.f15329ill - iLil.f15329ill;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
            return 1;
        }
    }

    public abstract Subtitle createSubtitle();

    public abstract void decode(SubtitleInputBuffer subtitleInputBuffer);

    public abstract boolean isNewSubtitleDataAvailable();

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    public SubtitleInputBuffer dequeueInputBuffer() {
        Assertions.checkState(this.dequeuedInputBuffer == null);
        if (this.availableInputBuffers.isEmpty()) {
            return null;
        }
        ILil iLilPollFirst = this.availableInputBuffers.pollFirst();
        this.dequeuedInputBuffer = iLilPollFirst;
        return iLilPollFirst;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    public SubtitleOutputBuffer dequeueOutputBuffer() {
        if (this.availableOutputBuffers.isEmpty()) {
            return null;
        }
        while (!this.queuedInputBuffers.isEmpty() && ((ILil) Util.castNonNull(this.queuedInputBuffers.peek())).timeUs <= this.playbackPositionUs) {
            ILil iLil = (ILil) Util.castNonNull(this.queuedInputBuffers.poll());
            if (iLil.isEndOfStream()) {
                SubtitleOutputBuffer subtitleOutputBuffer = (SubtitleOutputBuffer) Util.castNonNull(this.availableOutputBuffers.pollFirst());
                subtitleOutputBuffer.addFlag(4);
                IL1Iii(iLil);
                return subtitleOutputBuffer;
            }
            decode(iLil);
            if (isNewSubtitleDataAvailable()) {
                Subtitle subtitleCreateSubtitle = createSubtitle();
                SubtitleOutputBuffer subtitleOutputBuffer2 = (SubtitleOutputBuffer) Util.castNonNull(this.availableOutputBuffers.pollFirst());
                subtitleOutputBuffer2.setContent(iLil.timeUs, subtitleCreateSubtitle, Long.MAX_VALUE);
                IL1Iii(iLil);
                return subtitleOutputBuffer2;
            }
            IL1Iii(iLil);
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        this.queuedInputBufferCount = 0L;
        this.playbackPositionUs = 0L;
        while (!this.queuedInputBuffers.isEmpty()) {
            IL1Iii((ILil) Util.castNonNull(this.queuedInputBuffers.poll()));
        }
        ILil iLil = this.dequeuedInputBuffer;
        if (iLil != null) {
            IL1Iii(iLil);
            this.dequeuedInputBuffer = null;
        }
    }

    @Nullable
    public final SubtitleOutputBuffer getAvailableOutputBuffer() {
        return this.availableOutputBuffers.pollFirst();
    }

    public final long getPositionUs() {
        return this.playbackPositionUs;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    public void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        Assertions.checkArgument(subtitleInputBuffer == this.dequeuedInputBuffer);
        ILil iLil = (ILil) subtitleInputBuffer;
        if (iLil.isDecodeOnly()) {
            IL1Iii(iLil);
        } else {
            long j = this.queuedInputBufferCount;
            this.queuedInputBufferCount = 1 + j;
            iLil.f15329ill = j;
            this.queuedInputBuffers.add(iLil);
        }
        this.dequeuedInputBuffer = null;
    }

    @Override // com.google.android.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long j) {
        this.playbackPositionUs = j;
    }

    public I1I() {
        for (int i = 0; i < 10; i++) {
            this.availableInputBuffers.add(new ILil());
        }
        this.availableOutputBuffers = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.availableOutputBuffers.add(new C1043I1I(new DecoderOutputBuffer.Owner() { // from class: iL1丨1ll.ILil
                @Override // com.google.android.exoplayer2.decoder.DecoderOutputBuffer.Owner
                public final void releaseOutputBuffer(DecoderOutputBuffer decoderOutputBuffer) {
                    this.f30080IL1Iii.releaseOutputBuffer((I1I.C1043I1I) decoderOutputBuffer);
                }
            }));
        }
        this.queuedInputBuffers = new PriorityQueue<>();
    }

    public final void IL1Iii(ILil iLil) {
        iLil.clear();
        this.availableInputBuffers.add(iLil);
    }

    public void releaseOutputBuffer(SubtitleOutputBuffer subtitleOutputBuffer) {
        subtitleOutputBuffer.clear();
        this.availableOutputBuffers.add(subtitleOutputBuffer);
    }
}
