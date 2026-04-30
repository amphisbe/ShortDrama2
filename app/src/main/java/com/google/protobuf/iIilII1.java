package com.google.protobuf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iIilII1 {
    private static final ILLIi LITE_SCHEMA = new C2091li11();
    private static final ILLIi FULL_SCHEMA = loadSchemaForFullRuntime();

    private static ILLIi loadSchemaForFullRuntime() {
        try {
            return (ILLIi) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static ILLIi full() {
        ILLIi iLLIi = FULL_SCHEMA;
        if (iLLIi != null) {
            return iLLIi;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static ILLIi lite() {
        return LITE_SCHEMA;
    }
}
