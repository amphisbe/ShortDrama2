package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.video.AvcConfig;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILil extends TagPayloadReader {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ParsableByteArray f25660I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ParsableByteArray f25661ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f25662Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f5286IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f5287iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f5288lLi1LL;

    public ILil(TrackOutput trackOutput) {
        super(trackOutput);
        this.f25661ILil = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.f25660I1I = new ParsableByteArray(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean I1I(ParsableByteArray parsableByteArray, long j) throws ParserException {
        int i;
        int unsignedByte = parsableByteArray.readUnsignedByte();
        long int24 = j + (((long) parsableByteArray.readInt24()) * 1000);
        if (unsignedByte == 0 && !this.f25662Ilil) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.bytesLeft()]);
            parsableByteArray.readBytes(parsableByteArray2.getData(), 0, parsableByteArray.bytesLeft());
            AvcConfig avcConfig = AvcConfig.parse(parsableByteArray2);
            this.f5286IL = avcConfig.nalUnitLengthFieldLength;
            this.f25663IL1Iii.format(new Format.Builder().setSampleMimeType("video/avc").setCodecs(avcConfig.codecs).setWidth(avcConfig.width).setHeight(avcConfig.height).setPixelWidthHeightRatio(avcConfig.pixelWidthHeightRatio).setInitializationData(avcConfig.initializationData).build());
            this.f25662Ilil = true;
            return false;
        }
        if (unsignedByte != 1 || !this.f25662Ilil) {
            return false;
        }
        if (this.f5287iILLL1 == 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (!this.f5288lLi1LL && i == 0) {
            return false;
        }
        byte[] data = this.f25660I1I.getData();
        data[0] = 0;
        data[1] = 0;
        data[2] = 0;
        int i2 = 4 - this.f5286IL;
        int i3 = 0;
        while (parsableByteArray.bytesLeft() > 0) {
            parsableByteArray.readBytes(this.f25660I1I.getData(), i2, this.f5286IL);
            this.f25660I1I.setPosition(0);
            int unsignedIntToInt = this.f25660I1I.readUnsignedIntToInt();
            this.f25661ILil.setPosition(0);
            this.f25663IL1Iii.sampleData(this.f25661ILil, 4);
            this.f25663IL1Iii.sampleData(parsableByteArray, unsignedIntToInt);
            i3 = i3 + 4 + unsignedIntToInt;
        }
        this.f25663IL1Iii.sampleMetadata(int24, i, i3, 0, null);
        this.f5288lLi1LL = true;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean ILil(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = (unsignedByte >> 4) & 15;
        int i2 = unsignedByte & 15;
        if (i2 == 7) {
            this.f5287iILLL1 = i;
            if (i != 5) {
                return true;
            }
            return false;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i2);
        throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
    }
}
