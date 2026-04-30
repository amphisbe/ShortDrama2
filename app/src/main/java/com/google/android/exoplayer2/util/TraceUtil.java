package com.google.android.exoplayer2.util;

import android.os.Trace;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class TraceUtil {
    public static void beginSection(String str) {
        if (Util.SDK_INT >= 18) {
            beginSectionV18(str);
        }
    }

    public static void endSection() {
        if (Util.SDK_INT >= 18) {
            endSectionV18();
        }
    }

    private TraceUtil() {
    }

    @RequiresApi(18)
    private static void beginSectionV18(String str) {
        Trace.beginSection(str);
    }

    @RequiresApi(18)
    private static void endSectionV18() {
        Trace.endSection();
    }
}
