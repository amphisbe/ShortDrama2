package IlILI;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: IlILI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lLi1LL implements IL {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final int f570il = NalUnitUtil.NAL_START_CODE.length;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Iterator f21741I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f21742IL1Iii = new byte[f570il];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final SlowMotionData f21743ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f21744Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final float f571IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public ILil f572IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public long f573L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil f574iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f575lLi1LL;

    /* JADX INFO: renamed from: IlILI.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public SlowMotionData f576IL;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public float f21746IL1Iii = -3.4028235E38f;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f21747ILil = -1;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f21745I1I = -1;
    }

    /* JADX INFO: renamed from: IlILI.l丨Li1LL$ILil */
    public static final class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f21748I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f21749IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f21750ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f577IL;

        public static int IL1Iii(int i, int i2, int i3) {
            int i4 = i;
            while (true) {
                if (i4 <= 0) {
                    break;
                }
                if ((i4 & 1) == 1) {
                    boolean z = (i4 >> 1) == 0;
                    StringBuilder sb = new StringBuilder(34);
                    sb.append("Invalid speed divisor: ");
                    sb.append(i);
                    Assertions.checkState(z, sb.toString());
                } else {
                    i3++;
                    i4 >>= 1;
                }
            }
            return Math.min(i3, i2);
        }

        public ILil(SlowMotionData.Segment segment, int i, int i2) {
            this.f21749IL1Iii = Util.msToUs(segment.startTimeMs);
            this.f21750ILil = Util.msToUs(segment.endTimeMs);
            int i3 = segment.speedDivisor;
            this.f21748I1I = i3;
            this.f577IL = IL1Iii(i3, i, i2);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m986IL(Metadata metadata) {
        IL1Iii iL1Iii = new IL1Iii();
        if (metadata != null) {
            for (int i = 0; i < metadata.length(); i++) {
                Metadata.Entry entry = metadata.get(i);
                if (entry instanceof SmtaMetadataEntry) {
                    SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) entry;
                    iL1Iii.f21746IL1Iii = smtaMetadataEntry.captureFrameRate;
                    iL1Iii.f21747ILil = smtaMetadataEntry.svcTemporalLayerCount - 1;
                } else if (entry instanceof SlowMotionData) {
                    iL1Iii.f576IL = (SlowMotionData) entry;
                }
            }
            if (iL1Iii.f576IL != null) {
                Assertions.checkState(iL1Iii.f21747ILil != -1, "SVC temporal layer count not found.");
                Assertions.checkState(iL1Iii.f21746IL1Iii != -3.4028235E38f, "Capture frame rate not found.");
                float f = iL1Iii.f21746IL1Iii;
                boolean z = f % 1.0f == 0.0f && f % 30.0f == 0.0f;
                StringBuilder sb = new StringBuilder(43);
                sb.append("Invalid capture frame rate: ");
                sb.append(f);
                Assertions.checkState(z, sb.toString());
                int i2 = ((int) iL1Iii.f21746IL1Iii) / 30;
                for (int i3 = iL1Iii.f21747ILil; i3 >= 0; i3--) {
                    if ((i2 & 1) == 1) {
                        boolean z2 = (i2 >> 1) == 0;
                        float f2 = iL1Iii.f21746IL1Iii;
                        StringBuilder sb2 = new StringBuilder(84);
                        sb2.append("Could not compute normal speed max SVC layer for capture frame rate  ");
                        sb2.append(f2);
                        Assertions.checkState(z2, sb2.toString());
                        iL1Iii.f21745I1I = i3;
                        return iL1Iii;
                    }
                    i2 >>= 1;
                }
            }
        }
        return iL1Iii;
    }

    public long I1I(long j) {
        long j2 = this.f573L11I + j;
        ILil iLil = this.f574iILLL1;
        if (iLil != null) {
            j2 += (j - iLil.f21749IL1Iii) * ((long) (iLil.f21748I1I - 1));
        }
        return Math.round((j2 * 30) / this.f571IL);
    }

    @Override // IlILI.IL
    public void IL1Iii(DecoderInputBuffer decoderInputBuffer) {
        if (this.f21743ILil == null) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Util.castNonNull(decoderInputBuffer.data);
        byteBuffer.position(byteBuffer.position() + f570il);
        boolean z = false;
        byteBuffer.get(this.f21742IL1Iii, 0, 4);
        byte[] bArr = this.f21742IL1Iii;
        int i = bArr[0] & 31;
        boolean z2 = ((bArr[1] & 255) >> 7) == 1;
        if (i == 14 && z2) {
            z = true;
        }
        Assertions.checkState(z, "Missing SVC extension prefix NAL unit.");
        if (!m989lLi1LL((this.f21742IL1Iii[3] & 255) >> 5, decoderInputBuffer.timeUs)) {
            decoderInputBuffer.data = null;
        } else {
            decoderInputBuffer.timeUs = I1I(decoderInputBuffer.timeUs);
            m987IiL(byteBuffer);
        }
    }

    public final void ILil() {
        if (this.f574iILLL1 != null) {
            Ilil();
        }
        this.f574iILLL1 = this.f572IiL;
        this.f572IiL = this.f21741I1I.hasNext() ? new ILil((SlowMotionData.Segment) this.f21741I1I.next(), this.f21744Ilil, this.f575lLi1LL) : null;
    }

    public final void Ilil() {
        long j = this.f573L11I;
        ILil iLil = this.f574iILLL1;
        this.f573L11I = j + ((iLil.f21750ILil - iLil.f21749IL1Iii) * ((long) (iLil.f21748I1I - 1)));
        this.f574iILLL1 = null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m988iILLL1(int i, long j) {
        int i2;
        ILil iLil = this.f572IiL;
        if (iLil != null && i < (i2 = iLil.f577IL)) {
            long j2 = ((iLil.f21749IL1Iii - j) * 30) / 1000000;
            float f = (-(1 << (this.f21744Ilil - i2))) + 0.45f;
            for (int i3 = 1; i3 < this.f572IiL.f577IL && j2 < (1 << (this.f21744Ilil - i3)) + f; i3++) {
                if (i <= i3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m989lLi1LL(int i, long j) {
        ILil iLil;
        while (true) {
            iLil = this.f572IiL;
            if (iLil == null || j < iLil.f21750ILil) {
                break;
            }
            ILil();
        }
        if (iLil == null || j < iLil.f21749IL1Iii) {
            ILil iLil2 = this.f574iILLL1;
            if (iLil2 != null && j >= iLil2.f21750ILil) {
                Ilil();
            }
        } else {
            ILil();
        }
        ILil iLil3 = this.f574iILLL1;
        return i <= (iLil3 != null ? iLil3.f577IL : this.f575lLi1LL) || m988iILLL1(i, j);
    }

    public lLi1LL(Format format) {
        List listOf;
        ILil iLil;
        String str;
        IL1Iii iL1IiiM986IL = m986IL(format.metadata);
        SlowMotionData slowMotionData = iL1IiiM986IL.f576IL;
        this.f21743ILil = slowMotionData;
        if (slowMotionData != null) {
            listOf = slowMotionData.segments;
        } else {
            listOf = ImmutableList.of();
        }
        Iterator it = listOf.iterator();
        this.f21741I1I = it;
        this.f571IL = iL1IiiM986IL.f21746IL1Iii;
        int i = iL1IiiM986IL.f21747ILil;
        this.f21744Ilil = i;
        int i2 = iL1IiiM986IL.f21745I1I;
        this.f575lLi1LL = i2;
        if (it.hasNext()) {
            iLil = new ILil((SlowMotionData.Segment) it.next(), i, i2);
        } else {
            iLil = null;
        }
        this.f572IiL = iLil;
        if (slowMotionData != null) {
            boolean zEquals = "video/avc".equals(format.sampleMimeType);
            String strValueOf = String.valueOf(format.sampleMimeType);
            if (strValueOf.length() != 0) {
                str = "Unsupported MIME type for SEF slow motion video track: ".concat(strValueOf);
            } else {
                str = new String("Unsupported MIME type for SEF slow motion video track: ");
            }
            Assertions.checkArgument(zEquals, str);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m987IiL(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        while (true) {
            int iRemaining = byteBuffer.remaining();
            int i = f570il;
            if (iRemaining >= i) {
                byteBuffer.get(this.f21742IL1Iii, 0, i);
                if (Arrays.equals(this.f21742IL1Iii, NalUnitUtil.NAL_START_CODE)) {
                    byteBuffer.position(iPosition);
                    return;
                } else {
                    iPosition++;
                    byteBuffer.position(iPosition);
                }
            } else {
                throw new IllegalStateException("Could not find NAL unit start code.");
            }
        }
    }
}
