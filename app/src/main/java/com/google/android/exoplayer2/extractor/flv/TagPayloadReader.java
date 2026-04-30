package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class TagPayloadReader {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TrackOutput f25663IL1Iii;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    public abstract boolean I1I(ParsableByteArray parsableByteArray, long j);

    public abstract boolean ILil(ParsableByteArray parsableByteArray);

    public TagPayloadReader(TrackOutput trackOutput) {
        this.f25663IL1Iii = trackOutput;
    }

    public final boolean IL1Iii(ParsableByteArray parsableByteArray, long j) {
        if (ILil(parsableByteArray) && I1I(parsableByteArray, j)) {
            return true;
        }
        return false;
    }
}
