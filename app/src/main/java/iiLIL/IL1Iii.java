package iiLIL;

import com.google.gson.internal.ILil;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL1Iii<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    public IL1Iii() {
        Type typeILil = ILil();
        this.type = typeILil;
        this.rawType = ILil.ILL(typeILil);
        this.hashCode = typeILil.hashCode();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10313IL(Type type, ParameterizedType parameterizedType, Map map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class clsILL = ILil.ILL(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<T>>[] typeParameters = clsILL.getTypeParameters();
            for (int i = 0; i < actualTypeArguments.length; i++) {
                Type type2 = actualTypeArguments[i];
                TypeVariable<Class<T>> typeVariable = typeParameters[i];
                while (type2 instanceof TypeVariable) {
                    type2 = (Type) map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (m10314lLi1LL(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : clsILL.getGenericInterfaces()) {
            if (m10313IL(type3, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return m10313IL(clsILL.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }

    public static IL1Iii<?> get(Type type) {
        return new IL1Iii<>(type);
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> cls) {
        return isAssignableFrom((Type) cls);
    }

    public static AssertionError IL1Iii(Type type, Class... clsArr) {
        StringBuilder sb = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class cls : clsArr) {
            sb.append(cls.getName());
            sb.append(", ");
        }
        sb.append("but got: ");
        sb.append(type.getClass().getName());
        sb.append(", for type token: ");
        sb.append(type.toString());
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        return new AssertionError(sb.toString());
    }

    public static <T> IL1Iii<T> get(Class<T> cls) {
        return new IL1Iii<>(cls);
    }

    public static IL1Iii<?> getArray(Type type) {
        return new IL1Iii<>(ILil.IL1Iii(type));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IL1Iii) && ILil.m6900lLi1LL(this.type, ((IL1Iii) obj).type);
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Type type) {
        if (type == null) {
            return false;
        }
        if (this.type.equals(type)) {
            return true;
        }
        Type type2 = this.type;
        if (type2 instanceof Class) {
            return this.rawType.isAssignableFrom(ILil.ILL(type));
        }
        if (type2 instanceof ParameterizedType) {
            return m10313IL(type, (ParameterizedType) type2, new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.rawType.isAssignableFrom(ILil.ILL(type)) && I1I(type, (GenericArrayType) this.type);
        }
        throw IL1Iii(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
    }

    public final String toString() {
        return ILil.iIlLiL(this.type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static boolean I1I(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof ParameterizedType) {
            if (type instanceof GenericArrayType) {
                type = ((GenericArrayType) type).getGenericComponentType();
            } else if (type instanceof Class) {
                type = (Class) type;
                while (type.isArray()) {
                    type = type.getComponentType();
                }
            }
            return m10313IL(type, (ParameterizedType) genericComponentType, new HashMap());
        }
        return true;
    }

    public static boolean Ilil(Type type, Type type2, Map map) {
        if (!type2.equals(type)) {
            if (!(type instanceof TypeVariable) || !type2.equals(map.get(((TypeVariable) type).getName()))) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static IL1Iii<?> getParameterized(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (type instanceof Class) {
            Class cls = (Class) type;
            TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
            int length = typeParameters.length;
            int length2 = typeArr.length;
            if (length2 == length) {
                for (int i = 0; i < length; i++) {
                    Type type2 = typeArr[i];
                    Class<?> clsILL = ILil.ILL(type2);
                    TypeVariable<Class<T>> typeVariable = typeParameters[i];
                    for (Type type3 : typeVariable.getBounds()) {
                        if (!ILil.ILL(type3).isAssignableFrom(clsILL)) {
                            throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                        }
                    }
                }
                return new IL1Iii<>(ILil.m6891ILl(null, type, typeArr));
            }
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m10314lLi1LL(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            if (!Ilil(actualTypeArguments[i], actualTypeArguments2[i], map)) {
                return false;
            }
        }
        return true;
    }

    public final Type ILil() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == IL1Iii.class) {
                return ILil.ILil(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == IL1Iii.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    public IL1Iii(Type type) {
        Objects.requireNonNull(type);
        Type typeILil = ILil.ILil(type);
        this.type = typeILil;
        this.rawType = ILil.ILL(typeILil);
        this.hashCode = typeILil.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(IL1Iii<?> iL1Iii) {
        return isAssignableFrom(iL1Iii.getType());
    }
}
