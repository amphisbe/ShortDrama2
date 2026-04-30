package com.apm.insight;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public enum CrashType {
    LAUNCH("launch"),
    JAVA("java"),
    NATIVE("native"),
    ASAN("asan"),
    TSAN("tsan"),
    ANR("anr"),
    BLOCK("block"),
    ENSURE("ensure"),
    DART("dart"),
    CUSTOM_JAVA("custom_java"),
    OOM("oom"),
    ALL(TtmlNode.COMBINE_ALL);

    private String mName;

    public final String getName() {
        return this.mName;
    }

    CrashType(String str) {
        this.mName = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return getName();
    }
}
