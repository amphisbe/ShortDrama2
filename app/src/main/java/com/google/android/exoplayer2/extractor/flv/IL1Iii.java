package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii extends TagPayloadReader {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final int[] f25657Ilil = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f25658I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f25659ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f5285IL;

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean I1I(ParsableByteArray parsableByteArray, long j) throws ParserException {
        if (this.f5285IL == 2) {
            int iBytesLeft = parsableByteArray.bytesLeft();
            this.f25663IL1Iii.sampleData(parsableByteArray, iBytesLeft);
            this.f25663IL1Iii.sampleMetadata(j, 1, iBytesLeft, 0, null);
            return true;
        }
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if (unsignedByte != 0 || this.f25658I1I) {
            if (this.f5285IL == 10 && unsignedByte != 1) {
                return false;
            }
            int iBytesLeft2 = parsableByteArray.bytesLeft();
            this.f25663IL1Iii.sampleData(parsableByteArray, iBytesLeft2);
            this.f25663IL1Iii.sampleMetadata(j, 1, iBytesLeft2, 0, null);
            return true;
        }
        int iBytesLeft3 = parsableByteArray.bytesLeft();
        byte[] bArr = new byte[iBytesLeft3];
        parsableByteArray.readBytes(bArr, 0, iBytesLeft3);
        AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
        this.f25663IL1Iii.format(new Format.Builder().setSampleMimeType("audio/mp4a-latm").setCodecs(audioSpecificConfig.codecs).setChannelCount(audioSpecificConfig.channelCount).setSampleRate(audioSpecificConfig.sampleRateHz).setInitializationData(Collections.singletonList(bArr)).build());
        this.f25658I1I = true;
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public boolean ILil(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f25659ILil) {
            parsableByteArray.skipBytes(1);
        } else {
            int unsignedByte = parsableByteArray.readUnsignedByte();
            int i = (unsignedByte >> 4) & 15;
            this.f5285IL = i;
            if (i == 2) {
                this.f25663IL1Iii.format(new Format.Builder().setSampleMimeType("audio/mpeg").setChannelCount(1).setSampleRate(f25657Ilil[(unsignedByte >> 2) & 3]).build());
                this.f25658I1I = true;
            } else if (i == 7 || i == 8) {
                this.f25663IL1Iii.format(new Format.Builder().setSampleMimeType(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").setChannelCount(1).setSampleRate(8000).build());
                this.f25658I1I = true;
            } else if (i != 10) {
                int i2 = this.f5285IL;
                StringBuilder sb = new StringBuilder(39);
                sb.append("Audio format not supported: ");
                sb.append(i2);
                throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
            }
            this.f25659ILil = true;
        }
        return true;
    }

    public IL1Iii(TrackOutput trackOutput) {
        super(trackOutput);
    }
}
