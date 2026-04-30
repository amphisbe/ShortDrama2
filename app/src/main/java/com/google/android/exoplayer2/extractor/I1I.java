package com.google.android.exoplayer2.extractor;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract /* synthetic */ class I1I {
    static {
        ExtractorsFactory extractorsFactory = ExtractorsFactory.EMPTY;
    }

    public static /* synthetic */ Extractor[] ILil() {
        return new Extractor[0];
    }

    public static Extractor[] IL1Iii(ExtractorsFactory extractorsFactory, Uri uri, Map map) {
        return extractorsFactory.createExtractors();
    }
}
