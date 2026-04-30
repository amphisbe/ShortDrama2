package IlILI;

import android.media.MediaCodec;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.SonicAudioProcessor;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: IlILI.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class Ll1 extends lIiI {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public I1I f543I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public I1I f544ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f545I;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f546LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final DecoderInputBuffer f21730LLL;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f547LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public AudioProcessor.AudioFormat f21731i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public float f21732iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final SonicAudioProcessor f548iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Format f21733iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f549iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ByteBuffer f550ili11;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final DecoderInputBuffer f551lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public IiL f552li11;

    public Ll1(com.google.android.exoplayer2.transformer.IL1Iii iL1Iii, C1194ILl c1194ILl, C1195il c1195il) {
        super(1, iL1Iii, c1194ILl, c1195il);
        this.f551lliiI1 = new DecoderInputBuffer(0);
        this.f21730LLL = new DecoderInputBuffer(0);
        this.f548iI1iI = new SonicAudioProcessor();
        this.f550ili11 = AudioProcessor.EMPTY_BUFFER;
        this.f546LIl = 0L;
        this.f21732iI = -1.0f;
    }

    public static long ILL(long j, int i, int i2) {
        return ((j / ((long) i)) * 1000000) / ((long) i2);
    }

    public final boolean I1I() throws ExoPlaybackException {
        if (this.f544ILLIi != null && this.f21731i1 != null) {
            return true;
        }
        Format formatM973il = this.f543I1L11L.m973il();
        if (formatM973il == null) {
            return false;
        }
        AudioProcessor.AudioFormat audioFormat = new AudioProcessor.AudioFormat(formatM973il.sampleRate, formatM973il.channelCount, formatM973il.pcmEncoding);
        if (this.f554L11.f21751I1I) {
            try {
                audioFormat = this.f548iI1iI.configure(audioFormat);
                m981il(this.f21732iI);
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw IL1Iii(e, 1000);
            }
        }
        String str = this.f554L11.f21754Ilil;
        if (str == null) {
            str = this.f21733iIilII1.sampleMimeType;
        }
        try {
            this.f544ILLIi = I1I.ILil(new Format.Builder().setSampleMimeType(str).setSampleRate(audioFormat.sampleRate).setChannelCount(audioFormat.channelCount).setAverageBitrate(131072).build());
            this.f21731i1 = audioFormat;
            return true;
        } catch (IOException e2) {
            throw IL1Iii(e2, 1000);
        }
    }

    public final boolean ILil() throws ExoPlaybackException {
        if (this.f543I1L11L != null && this.f21733iIilII1 != null) {
            return true;
        }
        FormatHolder formatHolder = getFormatHolder();
        if (readSource(formatHolder, this.f551lliiI1, 2) != -5) {
            return false;
        }
        Format format = (Format) Assertions.checkNotNull(formatHolder.format);
        this.f21733iIilII1 = format;
        try {
            I1I i1iIL1Iii = I1I.IL1Iii(format);
            iILLL1 iilll1 = new iILLL1(this.f21733iIilII1);
            this.f552li11 = iilll1;
            this.f21732iI = iilll1.getSpeed(0L);
            this.f543I1L11L = i1iIL1Iii;
            return true;
        } catch (IOException e) {
            throw IL1Iii(e, 1000);
        }
    }

    public final void Ilil(I1I i1i, ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = (ByteBuffer) Assertions.checkNotNull(this.f21730LLL.data);
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + byteBuffer2.capacity()));
        byteBuffer2.put(byteBuffer);
        DecoderInputBuffer decoderInputBuffer = this.f21730LLL;
        long j = this.f546LIl;
        decoderInputBuffer.timeUs = j;
        long jPosition = byteBuffer2.position();
        AudioProcessor.AudioFormat audioFormat = this.f21731i1;
        this.f546LIl = j + ILL(jPosition, audioFormat.bytesPerFrame, audioFormat.sampleRate);
        this.f21730LLL.setFlags(0);
        this.f21730LLL.flip();
        byteBuffer.limit(iLimit);
        i1i.Lil(this.f21730LLL);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m974IL(I1I i1i) {
        if (!i1i.m970lIiI(this.f551lliiI1)) {
            return false;
        }
        this.f551lliiI1.clear();
        int source = readSource(getFormatHolder(), this.f551lliiI1, 0);
        if (source == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        }
        if (source != -4) {
            return false;
        }
        this.f557.IL1Iii(getTrackType(), this.f551lliiI1.timeUs);
        DecoderInputBuffer decoderInputBuffer = this.f551lliiI1;
        decoderInputBuffer.timeUs -= this.f553IIiI;
        decoderInputBuffer.flip();
        i1i.Lil(this.f551lliiI1);
        return !this.f551lliiI1.isEndOfStream();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m975IiL(I1I i1i) {
        if (!this.f545I) {
            Format formatM973il = i1i.m973il();
            if (formatM973il == null) {
                return false;
            }
            this.f545I = true;
            this.f556ill.IL1Iii(formatM973il);
        }
        if (i1i.ILL()) {
            this.f556ill.I1I(getTrackType());
            this.f547LlLiLL = true;
            return false;
        }
        ByteBuffer byteBufferM966IiL = i1i.m966IiL();
        if (byteBufferM966IiL == null) {
            return false;
        }
        if (!this.f556ill.m5388IiL(getTrackType(), byteBufferM966IiL, true, ((MediaCodec.BufferInfo) Assertions.checkNotNull(i1i.m968L11I())).presentationTimeUs)) {
            return false;
        }
        i1i.m972llL1ii();
        return true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m976Ll1(MediaCodec.BufferInfo bufferInfo) {
        if (!this.f554L11.f21751I1I) {
            return false;
        }
        float speed = ((IiL) Assertions.checkNotNull(this.f552li11)).getSpeed(bufferInfo.presentationTimeUs);
        boolean z = speed != this.f21732iI;
        this.f21732iI = speed;
        return z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m977L11I(I1I i1i) {
        if (this.f549iiIIi11) {
            if (this.f548iI1iI.isEnded() && !this.f550ili11.hasRemaining()) {
                m981il(this.f21732iI);
                this.f549iiIIi11 = false;
            }
            return false;
        }
        if (this.f550ili11.hasRemaining()) {
            return false;
        }
        if (i1i.ILL()) {
            this.f548iI1iI.queueEndOfStream();
            return false;
        }
        Assertions.checkState(!this.f548iI1iI.isEnded());
        ByteBuffer byteBufferM966IiL = i1i.m966IiL();
        if (byteBufferM966IiL == null) {
            return false;
        }
        if (m976Ll1((MediaCodec.BufferInfo) Assertions.checkNotNull(i1i.m968L11I()))) {
            this.f548iI1iI.queueEndOfStream();
            this.f549iiIIi11 = true;
            return false;
        }
        this.f548iI1iI.queueInput(byteBufferM966IiL);
        if (!byteBufferM966IiL.hasRemaining()) {
            i1i.m972llL1ii();
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TransformerAudioRenderer";
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m978iILLL1(I1I i1i, I1I i1i2) {
        if (!i1i2.m970lIiI(this.f21730LLL)) {
            return false;
        }
        if (!this.f550ili11.hasRemaining()) {
            ByteBuffer output = this.f548iI1iI.getOutput();
            this.f550ili11 = output;
            if (!output.hasRemaining()) {
                if (i1i.ILL() && this.f548iI1iI.isEnded()) {
                    m979lIiI(i1i2);
                }
                return false;
            }
        }
        Ilil(i1i2, this.f550ili11);
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f547LlLiLL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m979lIiI(I1I i1i) {
        Assertions.checkState(((ByteBuffer) Assertions.checkNotNull(this.f21730LLL.data)).position() == 0);
        DecoderInputBuffer decoderInputBuffer = this.f21730LLL;
        decoderInputBuffer.timeUs = this.f546LIl;
        decoderInputBuffer.addFlag(4);
        this.f21730LLL.flip();
        i1i.Lil(this.f21730LLL);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m980lLi1LL(I1I i1i, I1I i1i2) {
        if (!i1i2.m970lIiI(this.f21730LLL)) {
            return false;
        }
        if (i1i.ILL()) {
            m979lIiI(i1i2);
            return false;
        }
        ByteBuffer byteBufferM966IiL = i1i.m966IiL();
        if (byteBufferM966IiL == null) {
            return false;
        }
        if (m976Ll1((MediaCodec.BufferInfo) Assertions.checkNotNull(i1i.m968L11I()))) {
            m981il(this.f21732iI);
            return false;
        }
        Ilil(i1i2, byteBufferM966IiL);
        if (byteBufferM966IiL.hasRemaining()) {
            return true;
        }
        i1i.m972llL1ii();
        return true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onReset() {
        this.f551lliiI1.clear();
        this.f551lliiI1.data = null;
        this.f21730LLL.clear();
        this.f21730LLL.data = null;
        this.f548iI1iI.reset();
        I1I i1i = this.f543I1L11L;
        if (i1i != null) {
            i1i.LlLI1();
            this.f543I1L11L = null;
        }
        I1I i1i2 = this.f544ILLIi;
        if (i1i2 != null) {
            i1i2.LlLI1();
            this.f544ILLIi = null;
        }
        this.f552li11 = null;
        this.f550ili11 = AudioProcessor.EMPTY_BUFFER;
        this.f546LIl = 0L;
        this.f21732iI = -1.0f;
        this.f547LlLiLL = false;
        this.f545I = false;
        this.f549iiIIi11 = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        if (this.f555LlIl && !isEnded() && ILil()) {
            I1I i1i = this.f543I1L11L;
            if (I1I()) {
                I1I i1i2 = this.f544ILLIi;
                while (m975IiL(i1i2)) {
                }
                if (this.f548iI1iI.isActive()) {
                    while (m978iILLL1(i1i, i1i2)) {
                    }
                    while (m977L11I(i1i)) {
                    }
                } else {
                    while (m980lLi1LL(i1i, i1i2)) {
                    }
                }
            }
            while (m974IL(i1i)) {
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m981il(float f) {
        this.f548iI1iI.setSpeed(f);
        this.f548iI1iI.setPitch(f);
        this.f548iI1iI.flush();
    }

    public final ExoPlaybackException IL1Iii(Throwable th, int i) {
        return ExoPlaybackException.createForRenderer(th, "TransformerAudioRenderer", getIndex(), this.f21733iIilII1, 4, false, i);
    }
}
