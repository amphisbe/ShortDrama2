package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f25760IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final TrackOutput[] f25761ILil;

    public void ILil(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f25761ILil.length; i++) {
            trackIdGenerator.generateNewId();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.getTrackId(), 3);
            Format format = (Format) this.f25760IL1Iii.get(i);
            String str = format.sampleMimeType;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            Assertions.checkArgument(z, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            trackOutputTrack.format(new Format.Builder().setId(trackIdGenerator.getFormatId()).setSampleMimeType(str).setSelectionFlags(format.selectionFlags).setLanguage(format.language).setAccessibilityChannel(format.accessibilityChannel).setInitializationData(format.initializationData).build());
            this.f25761ILil[i] = trackOutputTrack;
        }
    }

    public Ll1(List list) {
        this.f25760IL1Iii = list;
        this.f25761ILil = new TrackOutput[list.size()];
    }

    public void IL1Iii(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.bytesLeft() >= 9) {
            int i = parsableByteArray.readInt();
            int i2 = parsableByteArray.readInt();
            int unsignedByte = parsableByteArray.readUnsignedByte();
            if (i == 434 && i2 == 1195456820 && unsignedByte == 3) {
                CeaUtil.consumeCcData(j, parsableByteArray, this.f25761ILil);
            }
        }
    }
}
