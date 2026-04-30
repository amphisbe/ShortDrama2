package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class iI1iI {
    static final Class<?> EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();
    static final String FULL_REGISTRY_CLASS_NAME = "com.google.protobuf.ExtensionRegistry";

    public static I1L11L create() {
        I1L11L i1l11lInvokeSubclassFactory = invokeSubclassFactory("newInstance");
        return i1l11lInvokeSubclassFactory != null ? i1l11lInvokeSubclassFactory : new I1L11L();
    }

    public static I1L11L createEmpty() {
        I1L11L i1l11lInvokeSubclassFactory = invokeSubclassFactory("getEmptyRegistry");
        return i1l11lInvokeSubclassFactory != null ? i1l11lInvokeSubclassFactory : I1L11L.EMPTY_REGISTRY_LITE;
    }

    private static final I1L11L invokeSubclassFactory(String str) {
        Class<?> cls = EXTENSION_REGISTRY_CLASS;
        if (cls == null) {
            return null;
        }
        try {
            return (I1L11L) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean isFullRegistry(I1L11L i1l11l) {
        Class<?> cls = EXTENSION_REGISTRY_CLASS;
        return cls != null && cls.isAssignableFrom(i1l11l.getClass());
    }

    public static Class<?> reflectExtensionRegistry() {
        try {
            return Class.forName(FULL_REGISTRY_CLASS_NAME);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
