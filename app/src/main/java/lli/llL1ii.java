package Lli;

import Lli.LlLI1;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.VorbisUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: Lli.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class llL1ii extends LlLI1 {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public IL1Iii f2231ILl;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f23265Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f23266LlLI1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public VorbisUtil.CommentHeader f2232lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public VorbisUtil.VorbisIdHeader f2233llL1ii;

    public static int LlLI1(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m2681lIlii(ParsableByteArray parsableByteArray) {
        try {
            return VorbisUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Lli.ll丨L1ii$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f23267I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final VorbisUtil.VorbisIdHeader f23268IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final VorbisUtil.CommentHeader f23269ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final int f23270Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final VorbisUtil.Mode[] f2234IL;

        public IL1Iii(VorbisUtil.VorbisIdHeader vorbisIdHeader, VorbisUtil.CommentHeader commentHeader, byte[] bArr, VorbisUtil.Mode[] modeArr, int i) {
            this.f23268IL1Iii = vorbisIdHeader;
            this.f23269ILil = commentHeader;
            this.f23267I1I = bArr;
            this.f2234IL = modeArr;
            this.f23270Ilil = i;
        }
    }

    public static int Lil(byte b, IL1Iii iL1Iii) {
        return !iL1Iii.f2234IL[LlLI1(b, iL1Iii.f23270Ilil, 1)].blockFlag ? iL1Iii.f23268IL1Iii.blockSize0 : iL1Iii.f23268IL1Iii.blockSize1;
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo2666L11I(ParsableByteArray parsableByteArray, long j, LlLI1.ILil iLil) throws ParserException {
        if (this.f2231ILl != null) {
            Assertions.checkNotNull(iLil.f23248IL1Iii);
            return false;
        }
        IL1Iii iL1IiiM2682llL1ii = m2682llL1ii(parsableByteArray);
        this.f2231ILl = iL1IiiM2682llL1ii;
        if (iL1IiiM2682llL1ii == null) {
            return true;
        }
        VorbisUtil.VorbisIdHeader vorbisIdHeader = iL1IiiM2682llL1ii.f23268IL1Iii;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisIdHeader.data);
        arrayList.add(iL1IiiM2682llL1ii.f23267I1I);
        iLil.f23248IL1Iii = new Format.Builder().setSampleMimeType("audio/vorbis").setAverageBitrate(vorbisIdHeader.bitrateNominal).setPeakBitrate(vorbisIdHeader.bitrateMaximum).setChannelCount(vorbisIdHeader.channels).setSampleRate(vorbisIdHeader.sampleRate).setInitializationData(arrayList).build();
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public IL1Iii m2682llL1ii(ParsableByteArray parsableByteArray) throws ParserException {
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f2233llL1ii;
        if (vorbisIdHeader == null) {
            this.f2233llL1ii = VorbisUtil.readVorbisIdentificationHeader(parsableByteArray);
            return null;
        }
        VorbisUtil.CommentHeader commentHeader = this.f2232lIlii;
        if (commentHeader == null) {
            this.f2232lIlii = VorbisUtil.readVorbisCommentHeader(parsableByteArray);
            return null;
        }
        byte[] bArr = new byte[parsableByteArray.limit()];
        System.arraycopy(parsableByteArray.getData(), 0, bArr, 0, parsableByteArray.limit());
        return new IL1Iii(vorbisIdHeader, commentHeader, bArr, VorbisUtil.readVorbisModes(parsableByteArray, vorbisIdHeader.channels), VorbisUtil.iLog(r4.length - 1));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m2680ILl(ParsableByteArray parsableByteArray, long j) {
        if (parsableByteArray.capacity() < parsableByteArray.limit() + 4) {
            parsableByteArray.reset(Arrays.copyOf(parsableByteArray.getData(), parsableByteArray.limit() + 4));
        } else {
            parsableByteArray.setLimit(parsableByteArray.limit() + 4);
        }
        byte[] data = parsableByteArray.getData();
        data[parsableByteArray.limit() - 4] = (byte) (j & 255);
        data[parsableByteArray.limit() - 3] = (byte) ((j >>> 8) & 255);
        data[parsableByteArray.limit() - 2] = (byte) ((j >>> 16) & 255);
        data[parsableByteArray.limit() - 1] = (byte) ((j >>> 24) & 255);
    }

    @Override // Lli.LlLI1
    public void Ilil(long j) {
        boolean z;
        super.Ilil(j);
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f23266LlLI1 = z;
        VorbisUtil.VorbisIdHeader vorbisIdHeader = this.f2233llL1ii;
        if (vorbisIdHeader != null) {
            i = vorbisIdHeader.blockSize0;
        }
        this.f23265Lil = i;
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo2665Ll1(boolean z) {
        super.mo2665Ll1(z);
        if (z) {
            this.f2231ILl = null;
            this.f2233llL1ii = null;
            this.f2232lIlii = null;
        }
        this.f23265Lil = 0;
        this.f23266LlLI1 = false;
    }

    @Override // Lli.LlLI1
    /* JADX INFO: renamed from: l丨Li1LL */
    public long mo2667lLi1LL(ParsableByteArray parsableByteArray) {
        int i = 0;
        if ((parsableByteArray.getData()[0] & 1) == 1) {
            return -1L;
        }
        int iLil = Lil(parsableByteArray.getData()[0], (IL1Iii) Assertions.checkStateNotNull(this.f2231ILl));
        if (this.f23266LlLI1) {
            i = (this.f23265Lil + iLil) / 4;
        }
        long j = i;
        m2680ILl(parsableByteArray, j);
        this.f23266LlLI1 = true;
        this.f23265Lil = iLil;
        return j;
    }
}
