package com.google.protobuf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IIi1II {
    private static final Li1IL1 FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final Li1IL1 LITE_SCHEMA = new iliiL();

    private static Li1IL1 loadSchemaForFullRuntime() {
        try {
            return (Li1IL1) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Li1IL1 full() {
        return FULL_SCHEMA;
    }

    public static Li1IL1 lite() {
        return LITE_SCHEMA;
    }
}
