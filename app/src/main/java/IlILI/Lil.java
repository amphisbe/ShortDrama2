package IlILI;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class Lil extends lIiI {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f538I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f539ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public IL f21729LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f540iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final DecoderInputBuffer f541lliiI1;

    public Lil(com.google.android.exoplayer2.transformer.IL1Iii iL1Iii, C1194ILl c1194ILl, C1195il c1195il) {
        super(2, iL1Iii, c1194ILl, c1195il);
        this.f541lliiI1 = new DecoderInputBuffer(2);
    }

    public final boolean IL1Iii() {
        this.f541lliiI1.clear();
        int source = readSource(getFormatHolder(), this.f541lliiI1, 0);
        if (source == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        }
        if (source == -3) {
            return false;
        }
        if (this.f541lliiI1.isEndOfStream()) {
            this.f539ILLIi = true;
            this.f556ill.I1I(getTrackType());
            return false;
        }
        this.f557.IL1Iii(getTrackType(), this.f541lliiI1.timeUs);
        DecoderInputBuffer decoderInputBuffer = this.f541lliiI1;
        decoderInputBuffer.timeUs -= this.f553IIiI;
        ((ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.data)).flip();
        IL il2 = this.f21729LLL;
        if (il2 != null) {
            il2.IL1Iii(this.f541lliiI1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TransformerVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f539ILLIi;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j, long j2) {
        boolean zM5388IiL;
        if (!this.f555LlIl || isEnded()) {
            return;
        }
        if (!this.f540iI1iI) {
            FormatHolder formatHolder = getFormatHolder();
            if (readSource(formatHolder, this.f541lliiI1, 2) != -5) {
                return;
            }
            Format format = (Format) Assertions.checkNotNull(formatHolder.format);
            this.f540iI1iI = true;
            if (this.f554L11.f21751I1I) {
                this.f21729LLL = new lLi1LL(format);
            }
            this.f556ill.IL1Iii(format);
        }
        do {
            if (!this.f538I1L11L && !IL1Iii()) {
                return;
            }
            com.google.android.exoplayer2.transformer.IL1Iii iL1Iii = this.f556ill;
            int trackType = getTrackType();
            DecoderInputBuffer decoderInputBuffer = this.f541lliiI1;
            zM5388IiL = iL1Iii.m5388IiL(trackType, decoderInputBuffer.data, decoderInputBuffer.isKeyFrame(), this.f541lliiI1.timeUs);
            this.f538I1L11L = !zM5388IiL;
        } while (zM5388IiL);
    }
}
