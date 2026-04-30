package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.gson.internal.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Ll1 f27368IL1Iii = I1I();

    /* JADX INFO: renamed from: com.google.gson.internal.Ll丨1$I1I */
    public class I1I extends Ll1 {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Method f27369ILil;

        public I1I(Method method) {
            this.f27369ILil = method;
        }

        @Override // com.google.gson.internal.Ll1
        /* JADX INFO: renamed from: I丨L */
        public Object mo6903IL(Class cls) {
            Ll1.ILil(cls);
            return this.f27369ILil.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.Ll丨1$IL1Iii */
    public class IL1Iii extends Ll1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Object f27370I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Method f27371ILil;

        public IL1Iii(Method method, Object obj) {
            this.f27371ILil = method;
            this.f27370I1I = obj;
        }

        @Override // com.google.gson.internal.Ll1
        /* JADX INFO: renamed from: I丨L */
        public Object mo6903IL(Class cls) {
            Ll1.ILil(cls);
            return this.f27371ILil.invoke(this.f27370I1I, cls);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.Ll丨1$ILil */
    public class ILil extends Ll1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ int f27372I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Method f27373ILil;

        public ILil(Method method, int i) {
            this.f27373ILil = method;
            this.f27372I1I = i;
        }

        @Override // com.google.gson.internal.Ll1
        /* JADX INFO: renamed from: I丨L */
        public Object mo6903IL(Class cls) {
            Ll1.ILil(cls);
            return this.f27373ILil.invoke(null, cls, Integer.valueOf(this.f27372I1I));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.Ll丨1$I丨L, reason: invalid class name */
    public class IL extends Ll1 {
        @Override // com.google.gson.internal.Ll1
        /* JADX INFO: renamed from: I丨L */
        public Object mo6903IL(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    public static Ll1 I1I() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new IL1Iii(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    return new IL();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod2.setAccessible(true);
                return new ILil(declaredMethod2, iIntValue);
            }
        } catch (Exception unused3) {
            Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            declaredMethod3.setAccessible(true);
            return new I1I(declaredMethod3);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Object mo6903IL(Class cls);

    public static void ILil(Class cls) {
        String strIL1Iii = com.google.gson.internal.I1I.IL1Iii(cls);
        if (strIL1Iii == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strIL1Iii);
    }
}
