package com.google.protobuf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class lI1I1 {
    private static final LII FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final LII LITE_SCHEMA = new LIlLi();

    private static LII loadSchemaForFullRuntime() {
        try {
            return (LII) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static LII full() {
        return FULL_SCHEMA;
    }

    public static LII lite() {
        return LITE_SCHEMA;
    }
}
