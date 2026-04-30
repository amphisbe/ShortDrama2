package IlILI;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Format f21725I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final MediaCodecAdapter f21727ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ByteBuffer f532IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f533IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f534iILLL1;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaCodec.BufferInfo f21726IL1Iii = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f21728Ilil = -1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f535lLi1LL = -1;

    public static class ILil extends SynchronousMediaCodecAdapter.Factory {
        public ILil() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter.Factory
        public MediaCodec createCodec(MediaCodecAdapter.Configuration configuration) {
            String str = (String) Assertions.checkNotNull(configuration.mediaFormat.getString("mime"));
            return (configuration.flags & 1) == 0 ? MediaCodec.createDecoderByType((String) Assertions.checkNotNull(str)) : MediaCodec.createEncoderByType((String) Assertions.checkNotNull(str));
        }
    }

    public static I1I I1I(Format format, Surface surface) throws Exception {
        MediaCodecAdapter mediaCodecAdapterCreateAdapter = null;
        byte b = 0;
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat((String) Assertions.checkNotNull(format.sampleMimeType), format.width, format.height);
            MediaFormatUtil.maybeSetInteger(mediaFormatCreateVideoFormat, "max-input-size", format.maxInputSize);
            MediaFormatUtil.setCsdBuffers(mediaFormatCreateVideoFormat, format.initializationData);
            mediaCodecAdapterCreateAdapter = new ILil().createAdapter(MediaCodecAdapter.Configuration.createForVideoDecoding(Ilil(), mediaFormatCreateVideoFormat, format, surface, null));
            return new I1I(mediaCodecAdapterCreateAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapterCreateAdapter != null) {
                mediaCodecAdapterCreateAdapter.release();
            }
            throw e;
        }
    }

    public static I1I IL1Iii(Format format) {
        MediaCodecAdapter mediaCodecAdapterCreateAdapter = null;
        byte b = 0;
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat((String) Assertions.checkNotNull(format.sampleMimeType), format.sampleRate, format.channelCount);
            MediaFormatUtil.maybeSetInteger(mediaFormatCreateAudioFormat, "max-input-size", format.maxInputSize);
            MediaFormatUtil.setCsdBuffers(mediaFormatCreateAudioFormat, format.initializationData);
            mediaCodecAdapterCreateAdapter = new ILil().createAdapter(MediaCodecAdapter.Configuration.createForAudioDecoding(Ilil(), mediaFormatCreateAudioFormat, format, null));
            return new I1I(mediaCodecAdapterCreateAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapterCreateAdapter != null) {
                mediaCodecAdapterCreateAdapter.release();
            }
            throw e;
        }
    }

    public static I1I ILil(Format format) throws Exception {
        MediaCodecAdapter mediaCodecAdapterCreateAdapter = null;
        byte b = 0;
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat((String) Assertions.checkNotNull(format.sampleMimeType), format.sampleRate, format.channelCount);
            mediaFormatCreateAudioFormat.setInteger("bitrate", format.bitrate);
            mediaCodecAdapterCreateAdapter = new ILil().createAdapter(MediaCodecAdapter.Configuration.createForAudioEncoding(Ilil(), mediaFormatCreateAudioFormat, format));
            return new I1I(mediaCodecAdapterCreateAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapterCreateAdapter != null) {
                mediaCodecAdapterCreateAdapter.release();
            }
            throw e;
        }
    }

    public static MediaCodecInfo Ilil() {
        return MediaCodecInfo.newInstance("name-placeholder", "mime-type-placeholder", "mime-type-placeholder", null, false, false, false, false, false);
    }

    public void LlLI1() {
        this.f532IL = null;
        this.f21727ILil.release();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m971lIlii(boolean z) {
        this.f532IL = null;
        this.f21727ILil.releaseOutputBuffer(this.f535lLi1LL, z);
        this.f535lLi1LL = -1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m972llL1ii() {
        m971lIlii(false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I1I m963IL(Format format, Map map) throws Exception {
        Assertions.checkArgument(format.width != -1);
        Assertions.checkArgument(format.height != -1);
        MediaCodecAdapter mediaCodecAdapterCreateAdapter = null;
        byte b = 0;
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat((String) Assertions.checkNotNull(format.sampleMimeType), format.width, format.height);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaFormatCreateVideoFormat.setInteger("bitrate", 413000);
            for (Map.Entry entry : map.entrySet()) {
                mediaFormatCreateVideoFormat.setInteger((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
            }
            mediaCodecAdapterCreateAdapter = new ILil().createAdapter(MediaCodecAdapter.Configuration.createForVideoEncoding(Ilil(), mediaFormatCreateVideoFormat, format));
            return new I1I(mediaCodecAdapterCreateAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapterCreateAdapter != null) {
                mediaCodecAdapterCreateAdapter.release();
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Format m964lLi1LL(MediaFormat mediaFormat) {
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        int i = 0;
        while (true) {
            StringBuilder sb = new StringBuilder(15);
            sb.append("csd-");
            sb.append(i);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb.toString());
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            iL1Iii.IL1Iii(bArr);
            i++;
        }
        String string = mediaFormat.getString("mime");
        Format.Builder initializationData = new Format.Builder().setSampleMimeType(mediaFormat.getString("mime")).setInitializationData(iL1Iii.Ilil());
        if (MimeTypes.isVideo(string)) {
            initializationData.setWidth(mediaFormat.getInteger("width")).setHeight(mediaFormat.getInteger("height"));
        } else if (MimeTypes.isAudio(string)) {
            initializationData.setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).setPcmEncoding(2);
        }
        return initializationData.build();
    }

    public boolean ILL() {
        return this.f533IiL && this.f535lLi1LL == -1;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m965ILl() {
        if (this.f535lLi1LL >= 0) {
            return true;
        }
        if (this.f533IiL) {
            return false;
        }
        int iDequeueOutputBufferIndex = this.f21727ILil.dequeueOutputBufferIndex(this.f21726IL1Iii);
        this.f535lLi1LL = iDequeueOutputBufferIndex;
        if (iDequeueOutputBufferIndex < 0) {
            if (iDequeueOutputBufferIndex == -2) {
                this.f21725I1I = m964lLi1LL(this.f21727ILil.getOutputFormat());
            }
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = this.f21726IL1Iii;
        int i = bufferInfo.flags;
        if ((i & 4) != 0) {
            this.f533IiL = true;
            if (bufferInfo.size == 0) {
                m972llL1ii();
                return false;
            }
        }
        if ((i & 2) == 0) {
            return true;
        }
        m972llL1ii();
        return false;
    }

    public void Lil(DecoderInputBuffer decoderInputBuffer) {
        int iPosition;
        int iRemaining;
        Assertions.checkState(!this.f534iILLL1, "Input buffer can not be queued after the input stream has ended.");
        ByteBuffer byteBuffer = decoderInputBuffer.data;
        int i = 0;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            iPosition = 0;
            iRemaining = 0;
        } else {
            iPosition = decoderInputBuffer.data.position();
            iRemaining = decoderInputBuffer.data.remaining();
        }
        if (decoderInputBuffer.isEndOfStream()) {
            this.f534iILLL1 = true;
            i = 4;
        }
        this.f21727ILil.queueInputBuffer(this.f21728Ilil, iPosition, iRemaining, decoderInputBuffer.timeUs, i);
        this.f21728Ilil = -1;
        decoderInputBuffer.data = null;
    }

    public void iIi1() {
        this.f21727ILil.signalEndOfInputStream();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Surface m969iILLL1() {
        return this.f21727ILil.getInputSurface();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m970lIiI(DecoderInputBuffer decoderInputBuffer) {
        if (this.f534iILLL1) {
            return false;
        }
        if (this.f21728Ilil < 0) {
            int iDequeueInputBufferIndex = this.f21727ILil.dequeueInputBufferIndex();
            this.f21728Ilil = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            decoderInputBuffer.data = this.f21727ILil.getInputBuffer(iDequeueInputBufferIndex);
            decoderInputBuffer.clear();
        }
        Assertions.checkNotNull(decoderInputBuffer.data);
        return true;
    }

    public I1I(MediaCodecAdapter mediaCodecAdapter) {
        this.f21727ILil = mediaCodecAdapter;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ByteBuffer m966IiL() {
        if (m967Ll1()) {
            return this.f532IL;
        }
        return null;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m967Ll1() {
        if (!m965ILl()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(this.f21727ILil.getOutputBuffer(this.f535lLi1LL));
        this.f532IL = byteBuffer;
        byteBuffer.position(this.f21726IL1Iii.offset);
        ByteBuffer byteBuffer2 = this.f532IL;
        MediaCodec.BufferInfo bufferInfo = this.f21726IL1Iii;
        byteBuffer2.limit(bufferInfo.offset + bufferInfo.size);
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public MediaCodec.BufferInfo m968L11I() {
        if (m965ILl()) {
            return this.f21726IL1Iii;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Format m973il() {
        m965ILl();
        return this.f21725I1I;
    }
}
