package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.I1L丨11L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1L11L {
    static final I1L11L EMPTY_REGISTRY_LITE = new I1L11L(true);
    static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
    private static boolean doFullRuntimeInheritanceCheck = true;
    private static volatile boolean eagerlyParseMessageSets;
    private static volatile I1L11L emptyRegistry;
    private final Map<ILil, GeneratedMessageLite.IiL> extensionsByNumber;

    /* JADX INFO: renamed from: com.google.protobuf.I1L丨11L$IL1Iii */
    public static class IL1Iii {
        static final Class<?> INSTANCE = resolveExtensionClass();

        public static Class<?> resolveExtensionClass() {
            try {
                return Class.forName(I1L11L.EXTENSION_CLASS_NAME);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        private IL1Iii() {
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I1L丨11L$ILil */
    public static final class ILil {
        private final int number;
        private final Object object;

        public boolean equals(Object obj) {
            if (!(obj instanceof ILil)) {
                return false;
            }
            ILil iLil = (ILil) obj;
            return this.object == iLil.object && this.number == iLil.number;
        }

        public int hashCode() {
            return (System.identityHashCode(this.object) * 65535) + this.number;
        }

        public ILil(Object obj, int i) {
            this.object = obj;
            this.number = i;
        }
    }

    public I1L11L() {
        this.extensionsByNumber = new HashMap();
    }

    public final void add(GeneratedMessageLite.IiL iiL) {
        this.extensionsByNumber.put(new ILil(iiL.getContainingTypeDefaultInstance(), iiL.getNumber()), iiL);
    }

    public static I1L11L getEmptyRegistry() {
        I1L11L i1l11lCreateEmpty;
        if (!doFullRuntimeInheritanceCheck) {
            return EMPTY_REGISTRY_LITE;
        }
        I1L11L i1l11l = emptyRegistry;
        if (i1l11l != null) {
            return i1l11l;
        }
        synchronized (I1L11L.class) {
            try {
                i1l11lCreateEmpty = emptyRegistry;
                if (i1l11lCreateEmpty == null) {
                    i1l11lCreateEmpty = iI1iI.createEmpty();
                    emptyRegistry = i1l11lCreateEmpty;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i1l11lCreateEmpty;
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static I1L11L newInstance() {
        return doFullRuntimeInheritanceCheck ? iI1iI.create() : new I1L11L();
    }

    public static void setEagerlyParseMessageSets(boolean z) {
        eagerlyParseMessageSets = z;
    }

    public <ContainingType extends iil1> GeneratedMessageLite.IiL findLiteExtensionByNumber(ContainingType containingtype, int i) {
        return this.extensionsByNumber.get(new ILil(containingtype, i));
    }

    public I1L11L getUnmodifiable() {
        return new I1L11L(this);
    }

    public I1L11L(I1L11L i1l11l) {
        if (i1l11l == EMPTY_REGISTRY_LITE) {
            this.extensionsByNumber = Collections.EMPTY_MAP;
        } else {
            this.extensionsByNumber = Collections.unmodifiableMap(i1l11l.extensionsByNumber);
        }
    }

    public final void add(LLL lll2) {
        if (GeneratedMessageLite.IiL.class.isAssignableFrom(lll2.getClass())) {
            add((GeneratedMessageLite.IiL) lll2);
        }
        if (doFullRuntimeInheritanceCheck && iI1iI.isFullRegistry(this)) {
            try {
                getClass().getMethod("add", IL1Iii.INSTANCE).invoke(this, lll2);
            } catch (Exception e) {
                throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", lll2), e);
            }
        }
    }

    public I1L11L(boolean z) {
        this.extensionsByNumber = Collections.EMPTY_MAP;
    }
}
