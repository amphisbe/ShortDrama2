package Ii1I1LlI;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ILil f21408IL1Iii;

    public static class I1I extends ILil {
        public I1I() {
            super();
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean mo367IL(Class cls) {
            return false;
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public String[] I1I(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public Method IL1Iii(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public Constructor ILil(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }
    }

    public static abstract class ILil {
        public ILil() {
        }

        public abstract String[] I1I(Class cls);

        public abstract Method IL1Iii(Class cls, Field field);

        public abstract Constructor ILil(Class cls);

        /* JADX INFO: renamed from: I丨L */
        public abstract boolean mo367IL(Class cls);
    }

    /* JADX INFO: renamed from: Ii1I1LlI.IL1Iii$I丨L, reason: invalid class name */
    public static class IL extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Method f21409I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Method f21410IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Method f21411ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Method f260IL;

        public IL() throws NoSuchMethodException {
            super();
            this.f21410IL1Iii = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f21411ILil = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f21409I1I = componentType.getMethod("getName", null);
            this.f260IL = componentType.getMethod("getType", null);
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public String[] I1I(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f21411ILil.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    strArr[i] = (String) this.f21409I1I.invoke(objArr[i], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e) {
                throw IL1Iii.m359IL(e);
            }
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public Constructor ILil(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f21411ILil.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    clsArr[i] = (Class) this.f260IL.invoke(objArr[i], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e) {
                throw IL1Iii.m359IL(e);
            }
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        /* JADX INFO: renamed from: I丨L */
        public boolean mo367IL(Class cls) {
            try {
                return ((Boolean) this.f21410IL1Iii.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e) {
                throw IL1Iii.m359IL(e);
            }
        }

        @Override // Ii1I1LlI.IL1Iii.ILil
        public Method IL1Iii(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e) {
                throw IL1Iii.m359IL(e);
            }
        }
    }

    static {
        ILil i1i;
        try {
            i1i = new IL();
        } catch (NoSuchMethodException unused) {
            i1i = new I1I();
        }
        f21408IL1Iii = i1i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m361Ll1(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            throw new JsonIOException("Failed making " + m363iILLL1(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m364lIiI(Constructor constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            return "Failed making constructor '" + I1I(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
        }
    }

    public static String I1I(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        ILil(constructor, sb);
        return sb.toString();
    }

    public static boolean ILL(Class cls) {
        return f21408IL1Iii.mo367IL(cls);
    }

    public static void ILil(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }

    public static RuntimeException Ilil(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static RuntimeException m359IL(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Method m360IiL(Class cls, Field field) {
        return f21408IL1Iii.IL1Iii(cls, field);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Constructor m362L11I(Class cls) {
        return f21408IL1Iii.ILil(cls);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m363iILLL1(AccessibleObject accessibleObject, boolean z) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m365lLi1LL((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            ILil(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + I1I((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m365lLi1LL(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String[] m366il(Class cls) {
        return f21408IL1Iii.I1I(cls);
    }
}
