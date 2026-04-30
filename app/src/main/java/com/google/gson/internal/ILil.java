package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Type[] f27365IL1Iii = new Type[0];

    public static final class I1I implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Type f7647ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Type f7648;

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && ILil.m6900lLi1LL(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f7648;
            return type != null ? new Type[]{type} : ILil.f27365IL1Iii;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f7647ill};
        }

        public int hashCode() {
            Type type = this.f7648;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f7647ill.hashCode() + 31);
        }

        public String toString() {
            if (this.f7648 != null) {
                return "? super " + ILil.iIlLiL(this.f7648);
            }
            if (this.f7647ill == Object.class) {
                return "?";
            }
            return "? extends " + ILil.iIlLiL(this.f7647ill);
        }

        public I1I(Type[] typeArr, Type[] typeArr2) {
            boolean z;
            boolean z2;
            if (typeArr2.length <= 1) {
                z = true;
            } else {
                z = false;
            }
            com.google.gson.internal.IL1Iii.IL1Iii(z);
            if (typeArr.length == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            com.google.gson.internal.IL1Iii.IL1Iii(z2);
            if (typeArr2.length == 1) {
                Objects.requireNonNull(typeArr2[0]);
                ILil.I1I(typeArr2[0]);
                com.google.gson.internal.IL1Iii.IL1Iii(typeArr[0] == Object.class);
                this.f7648 = ILil.ILil(typeArr2[0]);
                this.f7647ill = Object.class;
                return;
            }
            Objects.requireNonNull(typeArr[0]);
            ILil.I1I(typeArr[0]);
            this.f7648 = null;
            this.f7647ill = ILil.ILil(typeArr[0]);
        }
    }

    public static final class IL1Iii implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Type f7649ill;

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && ILil.m6900lLi1LL(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f7649ill;
        }

        public int hashCode() {
            return this.f7649ill.hashCode();
        }

        public String toString() {
            return ILil.iIlLiL(this.f7649ill) + "[]";
        }

        public IL1Iii(Type type) {
            Objects.requireNonNull(type);
            this.f7649ill = ILil.ILil(type);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.ILil$ILil, reason: collision with other inner class name */
    public static final class C0470ILil implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Type[] f7650L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Type f7651ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Type f7652;

        public static int IL1Iii(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && ILil.m6900lLi1LL(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f7650L11.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f7651ill;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f7652;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f7650L11) ^ this.f7652.hashCode()) ^ IL1Iii(this.f7651ill);
        }

        public String toString() {
            int length = this.f7650L11.length;
            if (length == 0) {
                return ILil.iIlLiL(this.f7652);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(ILil.iIlLiL(this.f7652));
            sb.append("<");
            sb.append(ILil.iIlLiL(this.f7650L11[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(ILil.iIlLiL(this.f7650L11[i]));
            }
            sb.append(">");
            return sb.toString();
        }

        public C0470ILil(Type type, Type type2, Type... typeArr) {
            Type typeILil;
            boolean z;
            Objects.requireNonNull(type2);
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z2 = true;
                if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (type == null && !z) {
                    z2 = false;
                }
                com.google.gson.internal.IL1Iii.IL1Iii(z2);
            }
            if (type == null) {
                typeILil = null;
            } else {
                typeILil = ILil.ILil(type);
            }
            this.f7651ill = typeILil;
            this.f7652 = ILil.ILil(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f7650L11 = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                Objects.requireNonNull(this.f7650L11[i]);
                ILil.I1I(this.f7650L11[i]);
                Type[] typeArr3 = this.f7650L11;
                typeArr3[i] = ILil.ILil(typeArr3[i]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.reflect.Type LlLI1(java.lang.reflect.Type r9, java.lang.Class r10, java.lang.reflect.Type r11, java.util.Map r12) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ILil.LlLI1(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.Map):java.lang.reflect.Type");
    }

    public static WildcardType iIi1(Type type) {
        return new I1I(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m6897lIiI(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m6900lLi1LL(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return Ilil(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m6900lLi1LL(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Type[] m6901il(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM6894Ll1 = m6894Ll1(type, cls, Map.class);
        return typeM6894Ll1 instanceof ParameterizedType ? ((ParameterizedType) typeM6894Ll1).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static void I1I(Type type) {
        com.google.gson.internal.IL1Iii.IL1Iii(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static GenericArrayType IL1Iii(Type type) {
        return new IL1Iii(type);
    }

    public static Class ILL(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            com.google.gson.internal.IL1Iii.IL1Iii(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) ILL(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return ILL(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? AbstractJsonLexerKt.NULL : type.getClass().getName()));
    }

    public static Type ILil(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new IL1Iii(ILil(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C0470ILil(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new IL1Iii(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new I1I(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static ParameterizedType m6891ILl(Type type, Type type2, Type... typeArr) {
        return new C0470ILil(type, type2, typeArr);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Type m6893IiL(Type type, Class cls) {
        Type typeM6894Ll1 = m6894Ll1(type, cls, Collection.class);
        return typeM6894Ll1 instanceof ParameterizedType ? ((ParameterizedType) typeM6894Ll1).getActualTypeArguments()[0] : Object.class;
    }

    public static Type Lil(Type type, Class cls, Type type2) {
        return LlLI1(type, cls, type2, new HashMap());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Type m6894Ll1(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        com.google.gson.internal.IL1Iii.IL1Iii(cls2.isAssignableFrom(cls));
        return Lil(type, cls, m6895L11I(type, cls, cls2));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Type m6895L11I(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m6895L11I(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m6895L11I(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static String iIlLiL(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Type m6896iILLL1(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static WildcardType m6898lIlii(Type type) {
        return new I1I(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f27365IL1Iii);
    }

    public static boolean Ilil(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Class m6892IL(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Type m6899llL1ii(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM6892IL = m6892IL(typeVariable);
        if (clsM6892IL != null) {
            Type typeM6895L11I = m6895L11I(type, cls, clsM6892IL);
            if (typeM6895L11I instanceof ParameterizedType) {
                return ((ParameterizedType) typeM6895L11I).getActualTypeArguments()[m6897lIiI(clsM6892IL.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }
}
