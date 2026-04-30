package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: renamed from: androidx.media3.extractor.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract /* synthetic */ class IiL {
    public static void I1I(TrackOutput trackOutput, ParsableByteArray parsableByteArray, int i) {
        trackOutput.sampleData(parsableByteArray, i, 0);
    }

    public static void IL1Iii(TrackOutput trackOutput, long j) {
    }

    public static int ILil(TrackOutput trackOutput, DataReader dataReader, int i, boolean z) {
        return trackOutput.sampleData(dataReader, i, z, 0);
    }
}
