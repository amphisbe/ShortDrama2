package com.google.common.reflect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.LllL;
import com.google.common.collect.liIlil;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import p016IiL.C1168il;
import p016IiL.LlLI1;
import p016IiL.lIiI;
import p016IiL.lIlii;

/* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C1168il f26675IL1Iii = C1168il.m433IiL(", ").mo438il(AbstractJsonLexerKt.NULL);

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I1I */
    public static final class I1I implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Type f7132ill;

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return lIiI.IL1Iii(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f7132ill;
        }

        public int hashCode() {
            return this.f7132ill.hashCode();
        }

        public String toString() {
            return L11I.iIi1(this.f7132ill) + "[]";
        }

        public I1I(Type type) {
            this.f7132ill = IL.f7134ill.mo6371lLi1LL(type);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$IL1Iii */
    public class IL1Iii extends com.google.common.reflect.IiL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ AtomicReference f26676ILil;

        public IL1Iii(AtomicReference atomicReference) {
            this.f26676ILil = atomicReference;
        }

        @Override // com.google.common.reflect.IiL
        public void I1I(GenericArrayType genericArrayType) {
            this.f26676ILil.set(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.IiL
        public void ILil(Class cls) {
            this.f26676ILil.set(cls.getComponentType());
        }

        @Override // com.google.common.reflect.IiL
        public void Ilil(TypeVariable typeVariable) {
            this.f26676ILil.set(L11I.LlLI1(typeVariable.getBounds()));
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6358lLi1LL(WildcardType wildcardType) {
            this.f26676ILil.set(L11I.LlLI1(wildcardType.getUpperBounds()));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$ILil */
    public static abstract class ILil {
        public static final ILil OWNED_BY_ENCLOSING_CLASS = new IL1Iii("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final ILil LOCAL_CLASS_HAS_NO_OWNER = new I1I("LOCAL_CLASS_HAS_NO_OWNER", 1);
        private static final /* synthetic */ ILil[] $VALUES = IL1Iii();

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final ILil f7133ill = ILil();

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$ILil$ILil, reason: collision with other inner class name */
        public class C0419ILil {
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$ILil$I丨L, reason: invalid class name */
        public class IL extends C0419ILil {
        }

        public ILil(String str, int i) {
        }

        public static /* synthetic */ ILil[] IL1Iii() {
            return new ILil[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        public abstract Class I1I(Class cls);

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$ILil$I1I */
        public enum I1I extends ILil {
            public I1I(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.ILil
            public Class I1I(Class cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$ILil$IL1Iii */
        public enum IL1Iii extends ILil {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.ILil
            public Class I1I(Class cls) {
                return cls.getEnclosingClass();
            }
        }

        public /* synthetic */ ILil(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static ILil ILil() {
            new IL();
            ParameterizedType parameterizedType = (ParameterizedType) IL.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (ILil iLil : values()) {
                if (iLil.I1I(C0419ILil.class) == parameterizedType2.getOwnerType()) {
                    return iLil;
                }
            }
            throw new AssertionError();
        }

        public static ILil valueOf(String str) {
            return (ILil) Enum.valueOf(ILil.class, str);
        }

        public static ILil[] values() {
            return (ILil[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L, reason: invalid class name */
    public static abstract class IL {
        private static final /* synthetic */ IL[] $VALUES;
        public static final IL JAVA6;
        public static final IL JAVA7;
        public static final IL JAVA8;
        public static final IL JAVA9;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final IL f7134ill;

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$I1I */
        public enum I1I extends IL {
            public I1I(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.IL
            public Type I1I(Type type) {
                return IL.JAVA7.I1I(type);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: I丨L */
            public String mo6370IL(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e) {
                    e = e;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e2) {
                    e = e2;
                    throw new RuntimeException(e);
                }
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Type mo6371lLi1LL(Type type) {
                return IL.JAVA7.mo6371lLi1LL(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$IL1Iii */
        public enum IL1Iii extends IL {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public GenericArrayType I1I(Type type) {
                return new I1I(type);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Type mo6371lLi1LL(Type type) {
                LlLI1.m416llL1ii(type);
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    if (cls.isArray()) {
                        return new I1I(cls.getComponentType());
                    }
                    return type;
                }
                return type;
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$ILil */
        public enum ILil extends IL {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.IL
            public Type I1I(Type type) {
                return type instanceof Class ? L11I.m6361IiL((Class) type) : new I1I(type);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Type mo6371lLi1LL(Type type) {
                return (Type) LlLI1.m416llL1ii(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$I丨L, reason: invalid class name and collision with other inner class name */
        public enum C0420IL extends IL {
            public C0420IL(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.L11I.IL
            public boolean ILil() {
                return false;
            }

            @Override // com.google.common.reflect.L11I.IL
            public Type I1I(Type type) {
                return IL.JAVA8.I1I(type);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: I丨L */
            public String mo6370IL(Type type) {
                return IL.JAVA8.mo6370IL(type);
            }

            @Override // com.google.common.reflect.L11I.IL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Type mo6371lLi1LL(Type type) {
                return IL.JAVA8.mo6371lLi1LL(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$iI丨LLL1, reason: invalid class name */
        public class iILLL1 extends com.google.common.reflect.I1I {
        }

        /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨L$l丨Li1LL, reason: invalid class name */
        public class lLi1LL extends com.google.common.reflect.I1I {
        }

        public IL(String str, int i) {
        }

        public static /* synthetic */ IL[] IL1Iii() {
            return new IL[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        public abstract Type I1I(Type type);

        public boolean ILil() {
            return true;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract Type mo6371lLi1LL(Type type);

        static {
            IL1Iii iL1Iii = new IL1Iii("JAVA6", 0);
            JAVA6 = iL1Iii;
            ILil iLil = new ILil("JAVA7", 1);
            JAVA7 = iLil;
            I1I i1i = new I1I("JAVA8", 2);
            JAVA8 = i1i;
            C0420IL c0420il = new C0420IL("JAVA9", 3);
            JAVA9 = c0420il;
            $VALUES = IL1Iii();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new lLi1LL().capture().toString().contains("java.util.Map.java.util.Map")) {
                    f7134ill = i1i;
                    return;
                } else {
                    f7134ill = c0420il;
                    return;
                }
            }
            if (new iILLL1().capture() instanceof Class) {
                f7134ill = iLil;
            } else {
                f7134ill = iL1Iii;
            }
        }

        public /* synthetic */ IL(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static IL valueOf(String str) {
            return (IL) Enum.valueOf(IL.class, str);
        }

        public static IL[] values() {
            return (IL[]) $VALUES.clone();
        }

        public final ImmutableList Ilil(Type[] typeArr) {
            ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
            for (Type type : typeArr) {
                iL1IiiBuilder.IL1Iii(mo6371lLi1LL(type));
            }
            return iL1IiiBuilder.Ilil();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String mo6370IL(Type type) {
            return L11I.iIi1(type);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final ImmutableList f26677I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final GenericDeclaration f26678IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f26679ILil;

        public GenericDeclaration IL1Iii() {
            return this.f26678IL1Iii;
        }

        public String ILil() {
            return this.f26679ILil;
        }

        public boolean equals(Object obj) {
            if (!lLi1LL.f26682IL1Iii) {
                if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (this.f26679ILil.equals(typeVariable.getName()) && this.f26678IL1Iii.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            }
            if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof C0421L11I)) {
                IiL iiL = ((C0421L11I) Proxy.getInvocationHandler(obj)).f26681IL1Iii;
                if (this.f26679ILil.equals(iiL.ILil()) && this.f26678IL1Iii.equals(iiL.IL1Iii()) && this.f26677I1I.equals(iiL.f26677I1I)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f26678IL1Iii.hashCode() ^ this.f26679ILil.hashCode();
        }

        public String toString() {
            return this.f26679ILil;
        }

        public IiL(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
            L11I.m6368lLi1LL(typeArr, "bound for type variable");
            this.f26678IL1Iii = (GenericDeclaration) LlLI1.m416llL1ii(genericDeclaration);
            this.f26679ILil = (String) LlLI1.m416llL1ii(str);
            this.f26677I1I = ImmutableList.copyOf(typeArr);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$L丨1丨1丨I, reason: invalid class name and collision with other inner class name */
    public static final class C0421L11I implements InvocationHandler {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final ImmutableMap f26680ILil;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final IiL f26681IL1Iii;

        static {
            ImmutableMap.ILil iLilBuilder = ImmutableMap.builder();
            for (Method method : IiL.class.getMethods()) {
                if (method.getDeclaringClass().equals(IiL.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    iLilBuilder.mo5967IiL(method.getName(), method);
                }
            }
            f26680ILil = iLilBuilder.I1I();
        }

        public C0421L11I(IiL iiL) {
            this.f26681IL1Iii = iiL;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) f26680ILil.get(name);
            if (method2 != null) {
                try {
                    return method2.invoke(this.f26681IL1Iii, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            throw new UnsupportedOperationException(name);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Class f7135L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Type f7136ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final ImmutableList f7137;

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            return getRawType().equals(parameterizedType.getRawType()) && lIiI.IL1Iii(getOwnerType(), parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return L11I.m6366lIlii(this.f7137);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f7136ill;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f7135L11;
        }

        public int hashCode() {
            Type type = this.f7136ill;
            return ((type == null ? 0 : type.hashCode()) ^ this.f7137.hashCode()) ^ this.f7135L11.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.f7136ill != null) {
                IL il2 = IL.f7134ill;
                if (il2.ILil()) {
                    sb.append(il2.mo6370IL(this.f7136ill));
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                }
            }
            sb.append(this.f7135L11.getName());
            sb.append(Typography.less);
            C1168il c1168il = L11I.f26675IL1Iii;
            ImmutableList immutableList = this.f7137;
            final IL il3 = IL.f7134ill;
            Objects.requireNonNull(il3);
            sb.append(c1168il.m435IL(LllL.iIi1(immutableList, new p016IiL.L11I() { // from class: com.google.common.reflect.丨il
                @Override // p016IiL.L11I
                public final Object apply(Object obj) {
                    return il3.mo6370IL((Type) obj);
                }
            })));
            sb.append(Typography.greater);
            return sb.toString();
        }

        public iILLL1(Type type, Class cls, Type[] typeArr) {
            boolean z;
            LlLI1.m416llL1ii(cls);
            if (typeArr.length == cls.getTypeParameters().length) {
                z = true;
            } else {
                z = false;
            }
            LlLI1.m409IL(z);
            L11I.m6368lLi1LL(typeArr, "type parameter");
            this.f7136ill = type;
            this.f7135L11 = cls;
            this.f7137 = IL.f7134ill.Ilil(typeArr);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final boolean f26682IL1Iii = !lLi1LL.class.getTypeParameters()[0].equals(L11I.ILL(lLi1LL.class, "X", new Type[0]));
    }

    /* JADX INFO: renamed from: com.google.common.reflect.L丨1丨1丨I$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C2050il implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableList f7138ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final ImmutableList f7139;

        public boolean equals(Object obj) {
            if (obj instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) obj;
                if (this.f7138ill.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.f7139.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return L11I.m6366lIlii(this.f7138ill);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return L11I.m6366lIlii(this.f7139);
        }

        public int hashCode() {
            return this.f7138ill.hashCode() ^ this.f7139.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            liIlil it = this.f7138ill.iterator();
            while (it.hasNext()) {
                Type type = (Type) it.next();
                sb.append(" super ");
                sb.append(IL.f7134ill.mo6370IL(type));
            }
            for (Type type2 : L11I.m6364iILLL1(this.f7139)) {
                sb.append(" extends ");
                sb.append(IL.f7134ill.mo6370IL(type2));
            }
            return sb.toString();
        }

        public C2050il(Type[] typeArr, Type[] typeArr2) {
            L11I.m6368lLi1LL(typeArr, "lower bound for wildcard");
            L11I.m6368lLi1LL(typeArr2, "upper bound for wildcard");
            IL il2 = IL.f7134ill;
            this.f7138ill = il2.Ilil(typeArr);
            this.f7139 = il2.Ilil(typeArr2);
        }
    }

    public static TypeVariable ILL(GenericDeclaration genericDeclaration, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        return m6359ILl(genericDeclaration, str, typeArr);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Class m6361IiL(Class cls) {
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static Type LlLI1(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeM6363L11I = m6363L11I(type);
            if (typeM6363L11I != null) {
                if (typeM6363L11I instanceof Class) {
                    Class cls = (Class) typeM6363L11I;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return Lil(typeM6363L11I);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static Type[] m6366lIlii(Collection collection) {
        return (Type[]) collection.toArray(new Type[0]);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m6368lLi1LL(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                LlLI1.m414lIiI(!r2.isPrimitive(), "Primitive type '%s' used as %s", (Class) type, str);
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static TypeVariable m6359ILl(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        return (TypeVariable) com.google.common.reflect.ILil.IL1Iii(TypeVariable.class, new C0421L11I(new IiL(genericDeclaration, str, typeArr)));
    }

    public static WildcardType Lil(Type type) {
        return new C2050il(new Type[0], new Type[]{type});
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static ParameterizedType m6362Ll1(Class cls, Type... typeArr) {
        return new iILLL1(ILil.f7133ill.I1I(cls), cls, typeArr);
    }

    public static String iIi1(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Iterable m6364iILLL1(Iterable iterable) {
        return LllL.Ilil(iterable, lIlii.m429L11I(lIlii.m431lLi1LL(Object.class)));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ParameterizedType m6365lIiI(Type type, Class cls, Type... typeArr) {
        if (type == null) {
            return m6362Ll1(cls, typeArr);
        }
        LlLI1.m416llL1ii(typeArr);
        LlLI1.m411Ll1(cls.getEnclosingClass() != null, "Owner type for unenclosed %s", cls);
        return new iILLL1(type, cls, typeArr);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static WildcardType m6367llL1ii(Type type) {
        return new C2050il(new Type[]{type}, new Type[]{Object.class});
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Type m6369il(Type type) {
        if (!(type instanceof WildcardType)) {
            return IL.f7134ill.I1I(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        LlLI1.Ilil(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return m6367llL1ii(m6369il(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        LlLI1.Ilil(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return Lil(m6369il(upperBounds[0]));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Type m6363L11I(Type type) {
        LlLI1.m416llL1ii(type);
        AtomicReference atomicReference = new AtomicReference();
        new IL1Iii(atomicReference).IL1Iii(type);
        return (Type) atomicReference.get();
    }
}
