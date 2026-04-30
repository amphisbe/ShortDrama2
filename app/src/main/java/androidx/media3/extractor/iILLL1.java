package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.Map;

/* JADX INFO: renamed from: androidx.media3.extractor.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class iILLL1 {
    static {
        ExtractorsFactory extractorsFactory = ExtractorsFactory.EMPTY;
    }

    public static ExtractorsFactory I1I(ExtractorsFactory extractorsFactory, boolean z) {
        return extractorsFactory;
    }

    public static ExtractorsFactory ILil(ExtractorsFactory extractorsFactory, int i) {
        return extractorsFactory;
    }

    public static /* synthetic */ Extractor[] Ilil() {
        return new Extractor[0];
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ExtractorsFactory m3339IL(ExtractorsFactory extractorsFactory, SubtitleParser.Factory factory) {
        return extractorsFactory;
    }

    public static Extractor[] IL1Iii(ExtractorsFactory extractorsFactory, Uri uri, Map map) {
        return extractorsFactory.createExtractors();
    }
}
