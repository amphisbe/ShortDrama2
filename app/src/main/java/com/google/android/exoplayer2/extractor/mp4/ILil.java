package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import androidx.media3.container.Mp4Box;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.IL1Iii;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p016IiL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final byte[] f25700IL1Iii = Util.getUtf8Bytes("OpusHead");

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f25704I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25705IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f25706ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final boolean f25707Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f5332IL;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f5333IiL;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5334L11I;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final ParsableByteArray f5335iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final ParsableByteArray f5336lLi1LL;

        public boolean IL1Iii() {
            int i = this.f25706ILil + 1;
            this.f25706ILil = i;
            if (i == this.f25705IL1Iii) {
                return false;
            }
            this.f5332IL = this.f25707Ilil ? this.f5336lLi1LL.readUnsignedLongToLong() : this.f5336lLi1LL.readUnsignedInt();
            if (this.f25706ILil == this.f5333IiL) {
                this.f25704I1I = this.f5335iILLL1.readUnsignedIntToInt();
                this.f5335iILLL1.skipBytes(4);
                int i2 = this.f5334L11I - 1;
                this.f5334L11I = i2;
                this.f5333IiL = i2 > 0 ? this.f5335iILLL1.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }

        public IL1Iii(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.f5335iILLL1 = parsableByteArray;
            this.f5336lLi1LL = parsableByteArray2;
            this.f25707Ilil = z;
            parsableByteArray2.setPosition(12);
            this.f25705IL1Iii = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.f5334L11I = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.f25706ILil = -1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mp4.ILil$ILil, reason: collision with other inner class name */
    public interface InterfaceC0371ILil {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mp4.ILil$I丨L, reason: invalid class name */
    public static final class IL implements InterfaceC0371ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final ParsableByteArray f25708I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25709IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25710ILil;

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int getFixedSampleSize() {
            return this.f25709IL1Iii;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int getSampleCount() {
            return this.f25710ILil;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int readNextSampleSize() {
            int i = this.f25709IL1Iii;
            return i == -1 ? this.f25708I1I.readUnsignedIntToInt() : i;
        }

        public IL(IL1Iii.ILil iLil, Format format) {
            ParsableByteArray parsableByteArray = iLil.f25699ILil;
            this.f25708I1I = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if ("audio/raw".equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(pcmFrameSize);
                    sb.append(", stsz sample size: ");
                    sb.append(unsignedIntToInt);
                    Log.w("AtomParsers", sb.toString());
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.f25709IL1Iii = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.f25710ILil = parsableByteArray.readUnsignedIntToInt();
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mp4.ILil$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25711I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f25712IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25713ILil;

        public iILLL1(int i, long j, int i2) {
            this.f25712IL1Iii = i;
            this.f25713ILil = j;
            this.f25711I1I = i2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mp4.ILil$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements InterfaceC0371ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final int f25714I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ParsableByteArray f25715IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25716ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f25717Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5337IL;

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int getSampleCount() {
            return this.f25716ILil;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.ILil.InterfaceC0371ILil
        public int readNextSampleSize() {
            int i = this.f25714I1I;
            if (i == 8) {
                return this.f25715IL1Iii.readUnsignedByte();
            }
            if (i == 16) {
                return this.f25715IL1Iii.readUnsignedShort();
            }
            int i2 = this.f5337IL;
            this.f5337IL = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f25717Ilil & 15;
            }
            int unsignedByte = this.f25715IL1Iii.readUnsignedByte();
            this.f25717Ilil = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }

        public lLi1LL(IL1Iii.ILil iLil) {
            ParsableByteArray parsableByteArray = iLil.f25699ILil;
            this.f25715IL1Iii = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.f25714I1I = parsableByteArray.readUnsignedIntToInt() & 255;
            this.f25716ILil = parsableByteArray.readUnsignedIntToInt();
        }
    }

    public static Metadata I11li1(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935766900) {
                if (i2 < 14) {
                    return null;
                }
                parsableByteArray.skipBytes(5);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f = unsignedByte == 12 ? 240.0f : 120.0f;
                parsableByteArray.skipBytes(1);
                return new Metadata(new SmtaMetadataEntry(f, parsableByteArray.readUnsignedByte()));
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    public static boolean ILil(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m4922IL(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f25701I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TrackEncryptionBox[] f25702IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Format f25703ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5331IL = 0;

        public I1I(int i) {
            this.f25702IL1Iii = new TrackEncryptionBox[i];
        }
    }

    public static I1I I11L(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.setPosition(12);
        int i3 = parsableByteArray.readInt();
        I1I i1i = new I1I(i3);
        int i4 = 0;
        while (i4 < i3) {
            int position = parsableByteArray.getPosition();
            int i5 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i5 > 0, "childAtomSize must be positive");
            int i6 = parsableByteArray.readInt();
            if (i6 == 1635148593 || i6 == 1635148595 || i6 == 1701733238 || i6 == 1831958048 || i6 == 1836070006 || i6 == 1752589105 || i6 == 1751479857 || i6 == 1932670515 || i6 == 1211250227 || i6 == 1987063864 || i6 == 1987063865 || i6 == 1635135537 || i6 == 1685479798 || i6 == 1685479729 || i6 == 1685481573 || i6 == 1685481521) {
                I1I i1i2 = i1i;
                int i7 = i4;
                m4924L111(parsableByteArray, i6, position, i5, i, i2, drmInitData, i1i2, i7);
                i1i = i1i2;
                i4 = i7;
            } else if (i6 == 1836069985 || i6 == 1701733217 || i6 == 1633889587 || i6 == 1700998451 || i6 == 1633889588 || i6 == 1835823201 || i6 == 1685353315 || i6 == 1685353317 || i6 == 1685353320 || i6 == 1685353324 || i6 == 1685353336 || i6 == 1935764850 || i6 == 1935767394 || i6 == 1819304813 || i6 == 1936684916 || i6 == 1953984371 || i6 == 778924082 || i6 == 778924083 || i6 == 1835557169 || i6 == 1835560241 || i6 == 1634492771 || i6 == 1634492791 || i6 == 1970037111 || i6 == 1332770163 || i6 == 1716281667) {
                I1I i1i3 = i1i;
                m4933lLi1LL(parsableByteArray, i6, position, i5, i, str, z, drmInitData, i1i3, i4);
                i1i = i1i3;
            } else if (i6 == 1414810956 || i6 == 1954034535 || i6 == 2004251764 || i6 == 1937010800 || i6 == 1664495672) {
                llliI(parsableByteArray, i6, position, i5, i, str, i1i);
            } else if (i6 == 1835365492) {
                Lil(parsableByteArray, i6, position, i, i1i);
            } else if (i6 == 1667329389) {
                i1i.f25703ILil = new Format.Builder().setId(i).setSampleMimeType("application/x-camera-motion").build();
            }
            parsableByteArray.setPosition(position + i5);
            i4++;
        }
        return i1i;
    }

    public static ByteBuffer IL1Iii() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int ILL(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m4924L111(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, I1I i1i, int i6) throws ParserException {
        int i7;
        DrmInitData drmInitData2;
        int i8;
        String str;
        byte[] bArr;
        float f;
        List<byte[]> list;
        String str2;
        int i9 = i2;
        int i10 = i3;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        I1I i1i2 = i1i;
        parsableByteArray.setPosition(i9 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair pairIIi1 = iIi1(parsableByteArray, i9, i10);
            if (pairIIi1 != null) {
                iIntValue = ((Integer) pairIIi1.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) pairIIi1.second).schemeType);
                i1i2.f25702IL1Iii[i6] = (TrackEncryptionBox) pairIIi1.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str3 = "video/3gpp";
        String str4 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fM4932llL1ii = 1.0f;
        byte[] bArrM4931lIlii = null;
        String str5 = null;
        List<byte[]> listOf = null;
        int i11 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i12 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferIL1Iii = null;
        boolean z = false;
        while (position - i9 < i10) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i13 = parsableByteArray.readInt();
            if (i13 == 0) {
                i7 = position;
                if (parsableByteArray.getPosition() - i2 == i10) {
                    break;
                }
            } else {
                i7 = position;
            }
            ExtractorUtil.checkContainerInput(i13 > 0, "childAtomSize must be positive");
            int i14 = parsableByteArray.readInt();
            if (i14 == 1635148611) {
                ExtractorUtil.checkContainerInput(str4 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listOf = avcConfig.initializationData;
                i1i2.f25701I1I = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    fM4932llL1ii = avcConfig.pixelWidthHeightRatio;
                }
                str5 = avcConfig.codecs;
                str2 = "video/avc";
            } else if (i14 == 1752589123) {
                ExtractorUtil.checkContainerInput(str4 == null, null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listOf = hevcConfig.initializationData;
                i1i2.f25701I1I = hevcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    fM4932llL1ii = hevcConfig.pixelWidthHeightRatio;
                }
                str5 = hevcConfig.codecs;
                str2 = "video/hevc";
            } else {
                if (i14 == 1685480259 || i14 == 1685485123) {
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    i8 = iIntValue;
                    str = str3;
                    bArr = bArrM4931lIlii;
                    f = fM4932llL1ii;
                    list = listOf;
                    DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                    if (dolbyVisionConfig != null) {
                        str5 = dolbyVisionConfig.codecs;
                        str4 = "video/dolby-vision";
                    }
                } else if (i14 == 1987076931) {
                    ExtractorUtil.checkContainerInput(str4 == null, null);
                    str2 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                } else if (i14 == 1635135811) {
                    ExtractorUtil.checkContainerInput(str4 == null, null);
                    str2 = "video/av01";
                } else if (i14 == 1668050025) {
                    if (byteBufferIL1Iii == null) {
                        byteBufferIL1Iii = IL1Iii();
                    }
                    ByteBuffer byteBuffer = byteBufferIL1Iii;
                    byteBuffer.position(21);
                    byteBuffer.putShort(parsableByteArray.readShort());
                    byteBuffer.putShort(parsableByteArray.readShort());
                    byteBufferIL1Iii = byteBuffer;
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    i8 = iIntValue;
                    str = str3;
                    position = i7 + i13;
                    i9 = i2;
                    i10 = i3;
                    i1i2 = i1i;
                    iIntValue = i8;
                    str3 = str;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                } else if (i14 == 1835295606) {
                    if (byteBufferIL1Iii == null) {
                        byteBufferIL1Iii = IL1Iii();
                    }
                    ByteBuffer byteBuffer2 = byteBufferIL1Iii;
                    short s = parsableByteArray.readShort();
                    short s2 = parsableByteArray.readShort();
                    i8 = iIntValue;
                    short s3 = parsableByteArray.readShort();
                    str = str3;
                    short s4 = parsableByteArray.readShort();
                    short s5 = parsableByteArray.readShort();
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    short s6 = parsableByteArray.readShort();
                    List<byte[]> list2 = listOf;
                    short s7 = parsableByteArray.readShort();
                    byte[] bArr2 = bArrM4931lIlii;
                    short s8 = parsableByteArray.readShort();
                    long unsignedInt = parsableByteArray.readUnsignedInt();
                    long unsignedInt2 = parsableByteArray.readUnsignedInt();
                    byteBuffer2.position(1);
                    byteBuffer2.putShort(s5);
                    byteBuffer2.putShort(s6);
                    byteBuffer2.putShort(s);
                    byteBuffer2.putShort(s2);
                    byteBuffer2.putShort(s3);
                    byteBuffer2.putShort(s4);
                    byteBuffer2.putShort(s7);
                    byteBuffer2.putShort(s8);
                    byteBuffer2.putShort((short) (unsignedInt / 10000));
                    byteBuffer2.putShort((short) (unsignedInt2 / 10000));
                    byteBufferIL1Iii = byteBuffer2;
                    listOf = list2;
                    bArrM4931lIlii = bArr2;
                    fM4932llL1ii = fM4932llL1ii;
                    position = i7 + i13;
                    i9 = i2;
                    i10 = i3;
                    i1i2 = i1i;
                    iIntValue = i8;
                    str3 = str;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                } else {
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                    i8 = iIntValue;
                    str = str3;
                    bArr = bArrM4931lIlii;
                    f = fM4932llL1ii;
                    list = listOf;
                    if (i14 == 1681012275) {
                        ExtractorUtil.checkContainerInput(str4 == null, null);
                        str4 = str;
                    } else if (i14 == 1702061171) {
                        ExtractorUtil.checkContainerInput(str4 == null, null);
                        Pair pairM4926L11I = m4926L11I(parsableByteArray, position2);
                        String str6 = (String) pairM4926L11I.first;
                        byte[] bArr3 = (byte[]) pairM4926L11I.second;
                        listOf = bArr3 != null ? ImmutableList.of(bArr3) : list;
                        str4 = str6;
                        bArrM4931lIlii = bArr;
                        fM4932llL1ii = f;
                        position = i7 + i13;
                        i9 = i2;
                        i10 = i3;
                        i1i2 = i1i;
                        iIntValue = i8;
                        str3 = str;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                    } else if (i14 == 1885434736) {
                        fM4932llL1ii = m4932llL1ii(parsableByteArray, position2);
                        listOf = list;
                        bArrM4931lIlii = bArr;
                        z = true;
                        position = i7 + i13;
                        i9 = i2;
                        i10 = i3;
                        i1i2 = i1i;
                        iIntValue = i8;
                        str3 = str;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                    } else if (i14 == 1937126244) {
                        bArrM4931lIlii = m4931lIlii(parsableByteArray, position2, i13);
                        listOf = list;
                        fM4932llL1ii = f;
                        position = i7 + i13;
                        i9 = i2;
                        i10 = i3;
                        i1i2 = i1i;
                        iIntValue = i8;
                        str3 = str;
                        drmInitDataCopyWithSchemeType = drmInitData2;
                    } else if (i14 == 1936995172) {
                        int unsignedByte = parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(3);
                        if (unsignedByte == 0) {
                            int unsignedByte2 = parsableByteArray.readUnsignedByte();
                            if (unsignedByte2 == 0) {
                                i11 = 0;
                            } else if (unsignedByte2 == 1) {
                                i11 = 1;
                            } else if (unsignedByte2 == 2) {
                                i11 = 2;
                            } else if (unsignedByte2 == 3) {
                                i11 = 3;
                            }
                        }
                    } else if (i14 == 1668246642) {
                        int i15 = parsableByteArray.readInt();
                        if (i15 == 1852009592 || i15 == 1852009571) {
                            int unsignedShort3 = parsableByteArray.readUnsignedShort();
                            int unsignedShort4 = parsableByteArray.readUnsignedShort();
                            parsableByteArray.skipBytes(2);
                            boolean z2 = i13 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                            i12 = z2 ? 1 : 2;
                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                        } else {
                            String strValueOf = String.valueOf(com.google.android.exoplayer2.extractor.mp4.IL1Iii.IL1Iii(i15));
                            Log.w("AtomParsers", strValueOf.length() != 0 ? "Unsupported color type: ".concat(strValueOf) : new String("Unsupported color type: "));
                        }
                    }
                }
                listOf = list;
                bArrM4931lIlii = bArr;
                fM4932llL1ii = f;
                position = i7 + i13;
                i9 = i2;
                i10 = i3;
                i1i2 = i1i;
                iIntValue = i8;
                str3 = str;
                drmInitDataCopyWithSchemeType = drmInitData2;
            }
            str4 = str2;
            drmInitData2 = drmInitDataCopyWithSchemeType;
            i8 = iIntValue;
            str = str3;
            position = i7 + i13;
            i9 = i2;
            i10 = i3;
            i1i2 = i1i;
            iIntValue = i8;
            str3 = str;
            drmInitDataCopyWithSchemeType = drmInitData2;
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        byte[] bArr4 = bArrM4931lIlii;
        float f2 = fM4932llL1ii;
        List<byte[]> list3 = listOf;
        if (str4 == null) {
            return;
        }
        Format.Builder drmInitData4 = new Format.Builder().setId(i4).setSampleMimeType(str4).setCodecs(str5).setWidth(unsignedShort).setHeight(unsignedShort2).setPixelWidthHeightRatio(f2).setRotationDegrees(i5).setProjectionData(bArr4).setStereoMode(i11).setInitializationData(list3).setDrmInitData(drmInitData3);
        int i16 = iIsoColorPrimariesToColorSpace;
        int i17 = i12;
        int i18 = iIsoTransferCharacteristicsToColorTransfer;
        if (i16 != -1 || i17 != -1 || i18 != -1 || byteBufferIL1Iii != null) {
            drmInitData4.setColorInfo(new ColorInfo(i16, i17, i18, byteBufferIL1Iii != null ? byteBufferIL1Iii.array() : null));
        }
        i1i.f25703ILil = drmInitData4.build();
    }

    public static Metadata LL1IL(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        Ilil(parsableByteArray);
        while (parsableByteArray.getPosition() < i) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return m4925Ll1(parsableByteArray, position + i2);
            }
            parsableByteArray.setPosition(position + i2);
        }
        return null;
    }

    public static void Lil(ParsableByteArray parsableByteArray, int i, int i2, int i3, I1I i1i) {
        parsableByteArray.setPosition(i2 + 16);
        if (i == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                i1i.f25703ILil = new Format.Builder().setId(i3).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    public static long LlLI1(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Metadata m4925Ll1(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i) {
            Metadata.Entry entryI1I = p209IlL1ll1.IL.I1I(parsableByteArray);
            if (entryI1I != null) {
                arrayList.add(entryI1I);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Pair m4926L11I(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 12);
        parsableByteArray.skipBytes(1);
        m4934il(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        m4934il(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int iM4934il = m4934il(parsableByteArray);
        byte[] bArr = new byte[iM4934il];
        parsableByteArray.readBytes(bArr, 0, iM4934il);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static List m4927LlLLL(IL1Iii.C0370IL1Iii c0370IL1Iii, GaplessInfoHolder gaplessInfoHolder, long j, DrmInitData drmInitData, boolean z, boolean z2, L11I l11i) {
        Track track;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c0370IL1Iii.f5330IL.size(); i++) {
            IL1Iii.C0370IL1Iii c0370IL1Iii2 = (IL1Iii.C0370IL1Iii) c0370IL1Iii.f5330IL.get(i);
            if (c0370IL1Iii2.f25696IL1Iii == 1953653099 && (track = (Track) l11i.apply(m49371(c0370IL1Iii2, (IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_mvhd)), j, drmInitData, z, z2))) != null) {
                arrayList.add(m4935lL(track, (IL1Iii.C0370IL1Iii) Assertions.checkNotNull(((IL1Iii.C0370IL1Iii) Assertions.checkNotNull(((IL1Iii.C0370IL1Iii) Assertions.checkNotNull(c0370IL1Iii2.m4920lLi1LL(Mp4Box.TYPE_mdia))).m4920lLi1LL(Mp4Box.TYPE_minf))).m4920lLi1LL(Mp4Box.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static TrackEncryptionBox iIlLiL(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (iI1I == 0) {
                    parsableByteArray.skipBytes(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i3 = unsignedByte & 15;
                    i4 = (unsignedByte & 240) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i4, i3, bArr);
            }
            i5 += i6;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Pair m4928iILLL1(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i6 = parsableByteArray.readInt();
            int i7 = parsableByteArray.readInt();
            if (i7 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i7 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i7 == 1935894633) {
                i4 = i3;
                i5 = i6;
            }
            i3 += i6;
        }
        if (!"cenc".equals(string) && !"cbc1".equals(string) && !"cens".equals(string) && !"cbcs".equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox trackEncryptionBoxIIlLiL = iIlLiL(parsableByteArray, i4, i5, string);
        ExtractorUtil.checkContainerInput(trackEncryptionBoxIIlLiL != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(trackEncryptionBoxIIlLiL));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Pair m4929lIiI(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        parsableByteArray.skipBytes(iI1I == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(iI1I == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((unsignedShort >> 10) & 31) + 96));
        sb.append((char) (((unsignedShort >> 5) & 31) + 96));
        sb.append((char) ((unsignedShort & 31) + 96));
        return Pair.create(Long.valueOf(unsignedInt), sb.toString());
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static Pair m4930lIII(IL1Iii.ILil iLil) {
        ParsableByteArray parsableByteArray = iLil.f25699ILil;
        parsableByteArray.setPosition(8);
        Metadata metadataLL1IL = null;
        Metadata metadataI11li1 = null;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i = parsableByteArray.readInt();
            int i2 = parsableByteArray.readInt();
            if (i2 == 1835365473) {
                parsableByteArray.setPosition(position);
                metadataLL1IL = LL1IL(parsableByteArray, position + i);
            } else if (i2 == 1936553057) {
                parsableByteArray.setPosition(position);
                metadataI11li1 = I11li1(parsableByteArray, position + i);
            }
            parsableByteArray.setPosition(position + i);
        }
        return Pair.create(metadataLL1IL, metadataI11li1);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static byte[] m4931lIlii(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.setPosition(i3);
            int i4 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i3, i4 + i3);
            }
            i3 += i4;
        }
        return null;
    }

    public static void llliI(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, I1I i1i) {
        parsableByteArray.setPosition(i2 + 16);
        String str2 = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                parsableByteArray.readBytes(bArr, 0, i5);
                immutableListOf = ImmutableList.of(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                i1i.f5331IL = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        i1i.f25703ILil = new Format.Builder().setId(i4).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j).setInitializationData(immutableListOf).build();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static float m4932llL1ii(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.setPosition(i + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0168  */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m4933lLi1LL(com.google.android.exoplayer2.util.ParsableByteArray r21, int r22, int r23, int r24, int r25, java.lang.String r26, boolean r27, com.google.android.exoplayer2.drm.DrmInitData r28, com.google.android.exoplayer2.extractor.mp4.ILil.I1I r29, int r30) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 825
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.ILil.m4933lLi1LL(com.google.android.exoplayer2.util.ParsableByteArray, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.ILil$I1I, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0248  */
    /* JADX WARN: Type inference failed for: r11v15, types: [int] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [int] */
    /* JADX WARN: Type inference failed for: r12v16, types: [int] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p209IlL1ll1.ILL m4935lL(com.google.android.exoplayer2.extractor.mp4.Track r36, com.google.android.exoplayer2.extractor.mp4.IL1Iii.C0370IL1Iii r37, com.google.android.exoplayer2.extractor.GaplessInfoHolder r38) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 1262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.ILil.m4935lL(com.google.android.exoplayer2.extractor.mp4.Track, com.google.android.exoplayer2.extractor.mp4.IL1Iii$IL1Iii, com.google.android.exoplayer2.extractor.GaplessInfoHolder):丨IlL1ll1.ILL");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static iILLL1 m4936l(ParsableByteArray parsableByteArray) {
        long j;
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        parsableByteArray.skipBytes(iI1I == 0 ? 8 : 16);
        int i = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i2 = iI1I == 0 ? 4 : 8;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i4 >= i2) {
                parsableByteArray.skipBytes(i2);
                break;
            }
            if (parsableByteArray.getData()[position + i4] != -1) {
                long unsignedInt = iI1I == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt != 0) {
                    j = unsignedInt;
                }
            } else {
                i4++;
            }
        }
        parsableByteArray.skipBytes(16);
        int i5 = parsableByteArray.readInt();
        int i6 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i7 = parsableByteArray.readInt();
        int i8 = parsableByteArray.readInt();
        if (i5 == 0 && i6 == 65536 && i7 == -65536 && i8 == 0) {
            i3 = 90;
        } else if (i5 == 0 && i6 == -65536 && i7 == 65536 && i8 == 0) {
            i3 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (i5 == -65536 && i6 == 0 && i7 == 0 && i8 == -65536) {
            i3 = SubsamplingScaleImageView.ORIENTATION_180;
        }
        return new iILLL1(i, j, i3);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static Track m49371(IL1Iii.C0370IL1Iii c0370IL1Iii, IL1Iii.ILil iLil, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        IL1Iii.C0370IL1Iii c0370IL1IiiM4920lLi1LL;
        Pair pairM4923IiL;
        IL1Iii.C0370IL1Iii c0370IL1Iii2 = (IL1Iii.C0370IL1Iii) Assertions.checkNotNull(c0370IL1Iii.m4920lLi1LL(Mp4Box.TYPE_mdia));
        int iM4922IL = m4922IL(ILL(((IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii2.m4919iILLL1(Mp4Box.TYPE_hdlr))).f25699ILil));
        if (iM4922IL == -1) {
            return null;
        }
        iILLL1 iilll1M4936l = m4936l(((IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_tkhd))).f25699ILil);
        long j2 = j == -9223372036854775807L ? iilll1M4936l.f25713ILil : j;
        long jLlLI1 = LlLI1(iLil.f25699ILil);
        long jScaleLargeTimestamp = j2 != -9223372036854775807L ? Util.scaleLargeTimestamp(j2, 1000000L, jLlLI1) : -9223372036854775807L;
        IL1Iii.C0370IL1Iii c0370IL1Iii3 = (IL1Iii.C0370IL1Iii) Assertions.checkNotNull(((IL1Iii.C0370IL1Iii) Assertions.checkNotNull(c0370IL1Iii2.m4920lLi1LL(Mp4Box.TYPE_minf))).m4920lLi1LL(Mp4Box.TYPE_stbl));
        Pair pairM4929lIiI = m4929lIiI(((IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii2.m4919iILLL1(Mp4Box.TYPE_mdhd))).f25699ILil);
        I1I i1iI11L = I11L(((IL1Iii.ILil) Assertions.checkNotNull(c0370IL1Iii3.m4919iILLL1(Mp4Box.TYPE_stsd))).f25699ILil, iilll1M4936l.f25712IL1Iii, iilll1M4936l.f25711I1I, (String) pairM4929lIiI.second, drmInitData, z2);
        if (z || (c0370IL1IiiM4920lLi1LL = c0370IL1Iii.m4920lLi1LL(Mp4Box.TYPE_edts)) == null || (pairM4923IiL = m4923IiL(c0370IL1IiiM4920lLi1LL)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM4923IiL.first;
            jArr2 = (long[]) pairM4923IiL.second;
            jArr = jArr3;
        }
        if (i1iI11L.f25703ILil == null) {
            return null;
        }
        return new Track(iilll1M4936l.f25712IL1Iii, iM4922IL, ((Long) pairM4929lIiI.first).longValue(), jLlLI1, jScaleLargeTimestamp, i1iI11L.f25703ILil, i1iI11L.f5331IL, i1iI11L.f25702IL1Iii, i1iI11L.f25701I1I, jArr, jArr2);
    }

    public static int I1I(ParsableByteArray parsableByteArray, int i, int i2, int i3) throws ParserException {
        boolean z;
        boolean z2;
        int position = parsableByteArray.getPosition();
        if (position >= i2) {
            z = true;
        } else {
            z = false;
        }
        ExtractorUtil.checkContainerInput(z, null);
        while (position - i2 < i3) {
            parsableByteArray.setPosition(position);
            int i4 = parsableByteArray.readInt();
            if (i4 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ExtractorUtil.checkContainerInput(z2, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i) {
                return position;
            }
            position += i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Metadata m4921ILl(IL1Iii.C0370IL1Iii c0370IL1Iii) {
        IL1Iii.ILil iLilM4919iILLL1 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_hdlr);
        IL1Iii.ILil iLilM4919iILLL12 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_keys);
        IL1Iii.ILil iLilM4919iILLL13 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_ilst);
        if (iLilM4919iILLL1 == null || iLilM4919iILLL12 == null || iLilM4919iILLL13 == null || ILL(iLilM4919iILLL1.f25699ILil) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = iLilM4919iILLL12.f25699ILil;
        parsableByteArray.setPosition(12);
        int i = parsableByteArray.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i2] = parsableByteArray.readString(i3 - 8);
        }
        ParsableByteArray parsableByteArray2 = iLilM4919iILLL13.f25699ILil;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i4 = parsableByteArray2.readInt();
            int i5 = parsableByteArray2.readInt() - 1;
            if (i5 >= 0 && i5 < i) {
                MdtaMetadataEntry mdtaMetadataEntryM15656lLi1LL = p209IlL1ll1.IL.m15656lLi1LL(parsableByteArray2, position + i4, strArr[i5]);
                if (mdtaMetadataEntryM15656lLi1LL != null) {
                    arrayList.add(mdtaMetadataEntryM15656lLi1LL);
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(i5);
                Log.w("AtomParsers", sb.toString());
            }
            parsableByteArray2.setPosition(position + i4);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static void Ilil(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Pair m4923IiL(IL1Iii.C0370IL1Iii c0370IL1Iii) {
        long unsignedInt;
        long j;
        IL1Iii.ILil iLilM4919iILLL1 = c0370IL1Iii.m4919iILLL1(Mp4Box.TYPE_elst);
        if (iLilM4919iILLL1 == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = iLilM4919iILLL1.f25699ILil;
        parsableByteArray.setPosition(8);
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i = 0; i < unsignedIntToInt; i++) {
            if (iI1I == 1) {
                unsignedInt = parsableByteArray.readUnsignedLongToLong();
            } else {
                unsignedInt = parsableByteArray.readUnsignedInt();
            }
            jArr[i] = unsignedInt;
            if (iI1I == 1) {
                j = parsableByteArray.readLong();
            } else {
                j = parsableByteArray.readInt();
            }
            jArr2[i] = j;
            if (parsableByteArray.readShort() == 1) {
                parsableByteArray.skipBytes(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    public static Pair iIi1(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        boolean z;
        Pair pairM4928iILLL1;
        int position = parsableByteArray.getPosition();
        while (position - i < i2) {
            parsableByteArray.setPosition(position);
            int i3 = parsableByteArray.readInt();
            if (i3 > 0) {
                z = true;
            } else {
                z = false;
            }
            ExtractorUtil.checkContainerInput(z, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (pairM4928iILLL1 = m4928iILLL1(parsableByteArray, position, i3)) != null) {
                return pairM4928iILLL1;
            }
            position += i3;
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m4934il(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }
}
