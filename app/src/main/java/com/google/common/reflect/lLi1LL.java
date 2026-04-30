package com.google.common.reflect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.L11I;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.Typography;
import p016IiL.C1168il;
import p016IiL.LlLI1;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f26693IL1Iii;

    /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ImmutableMap f26694IL1Iii;

        /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$I1I$IL1Iii */
        public class IL1Iii extends I1I {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final /* synthetic */ I1I f26695I1I;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ TypeVariable f26696ILil;

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public final /* synthetic */ I1I f7148IL;

            public IL1Iii(I1I i1i, TypeVariable typeVariable, I1I i1i2) {
                this.f26696ILil = typeVariable;
                this.f26695I1I = i1i2;
                this.f7148IL = i1i;
            }

            @Override // com.google.common.reflect.lLi1LL.I1I
            public Type ILil(TypeVariable typeVariable, I1I i1i) {
                if (typeVariable.getGenericDeclaration().equals(this.f26696ILil.getGenericDeclaration())) {
                    return typeVariable;
                }
                return this.f26695I1I.ILil(typeVariable, i1i);
            }
        }

        public I1I() {
            this.f26694IL1Iii = ImmutableMap.of();
        }

        public final Type IL1Iii(TypeVariable typeVariable) {
            return ILil(typeVariable, new IL1Iii(this, typeVariable, this));
        }

        public Type ILil(TypeVariable typeVariable, I1I i1i) {
            Type type = (Type) this.f26694IL1Iii.get(new IL(typeVariable));
            IL1Iii iL1Iii = null;
            if (type != null) {
                return new lLi1LL(i1i, iL1Iii).m6389il(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 0) {
                Type[] typeArrILL = new lLi1LL(i1i, iL1Iii).ILL(bounds);
                if (!L11I.lLi1LL.f26682IL1Iii || !Arrays.equals(bounds, typeArrILL)) {
                    return L11I.ILL(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrILL);
                }
            }
            return typeVariable;
        }

        public I1I(ImmutableMap immutableMap) {
            this.f26694IL1Iii = immutableMap;
        }

        public final I1I I1I(Map map) {
            ImmutableMap.ILil iLilBuilder = ImmutableMap.builder();
            iLilBuilder.ILL(this.f26694IL1Iii);
            for (Map.Entry entry : map.entrySet()) {
                IL il2 = (IL) entry.getKey();
                Type type = (Type) entry.getValue();
                LlLI1.m411Ll1(!il2.IL1Iii(type), "Type variable %s bound to itself", il2);
                iLilBuilder.mo5967IiL(il2, type);
            }
            return new I1I(iLilBuilder.mo5966IL());
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$IL1Iii */
    public class IL1Iii extends IiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Type f26697I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Map f26698ILil;

        public IL1Iii(Map map, Type type) {
            this.f26698ILil = map;
            this.f26697I1I = type;
        }

        @Override // com.google.common.reflect.IiL
        public void I1I(GenericArrayType genericArrayType) {
            Type type = this.f26697I1I;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeM6363L11I = L11I.m6363L11I(type);
            LlLI1.m411Ll1(typeM6363L11I != null, "%s is not an array type.", this.f26697I1I);
            lLi1LL.m6382iILLL1(this.f26698ILil, genericArrayType.getGenericComponentType(), typeM6363L11I);
        }

        @Override // com.google.common.reflect.IiL
        public void ILil(Class cls) {
            if (this.f26697I1I instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + cls + " to " + this.f26697I1I);
        }

        @Override // com.google.common.reflect.IiL
        public void Ilil(TypeVariable typeVariable) {
            this.f26698ILil.put(new IL(typeVariable), this.f26697I1I);
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: I丨L */
        public void mo6357IL(ParameterizedType parameterizedType) {
            Type type = this.f26697I1I;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType2 = (ParameterizedType) lLi1LL.Ilil(ParameterizedType.class, type);
            if (parameterizedType.getOwnerType() != null && parameterizedType2.getOwnerType() != null) {
                lLi1LL.m6382iILLL1(this.f26698ILil, parameterizedType.getOwnerType(), parameterizedType2.getOwnerType());
            }
            LlLI1.m414lIiI(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, this.f26697I1I);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            LlLI1.m414lIiI(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i = 0; i < actualTypeArguments.length; i++) {
                lLi1LL.m6382iILLL1(this.f26698ILil, actualTypeArguments[i], actualTypeArguments2[i]);
            }
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6358lLi1LL(WildcardType wildcardType) {
            Type type = this.f26697I1I;
            if (type instanceof WildcardType) {
                WildcardType wildcardType2 = (WildcardType) type;
                Type[] upperBounds = wildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType2.getUpperBounds();
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType2.getLowerBounds();
                LlLI1.m414lIiI(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, this.f26697I1I);
                for (int i = 0; i < upperBounds.length; i++) {
                    lLi1LL.m6382iILLL1(this.f26698ILil, upperBounds[i], upperBounds2[i]);
                }
                for (int i2 = 0; i2 < lowerBounds.length; i2++) {
                    lLi1LL.m6382iILLL1(this.f26698ILil, lowerBounds[i2], lowerBounds2[i2]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$ILil */
    public static final class ILil extends IiL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Map f26699ILil = I1LilL.Lil();

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: I丨L */
        public void mo6357IL(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            LlLI1.m419lL(typeParameters.length == actualTypeArguments.length);
            for (int i = 0; i < typeParameters.length; i++) {
                m6391IiL(new IL(typeParameters[i]), actualTypeArguments[i]);
            }
            IL1Iii(cls);
            IL1Iii(parameterizedType.getOwnerType());
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m6391IiL(IL il2, Type type) {
            if (this.f26699ILil.containsKey(il2)) {
                return;
            }
            Type type2 = type;
            while (type2 != null) {
                if (il2.IL1Iii(type2)) {
                    while (type != null) {
                        type = (Type) this.f26699ILil.remove(IL.I1I(type));
                    }
                    return;
                }
                type2 = (Type) this.f26699ILil.get(IL.I1I(type2));
            }
            this.f26699ILil.put(il2, type);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static ImmutableMap m6390iILLL1(Type type) {
            LlLI1.m416llL1ii(type);
            ILil iLil = new ILil();
            iLil.IL1Iii(type);
            return ImmutableMap.copyOf(iLil.f26699ILil);
        }

        @Override // com.google.common.reflect.IiL
        public void ILil(Class cls) {
            IL1Iii(cls.getGenericSuperclass());
            IL1Iii(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.IiL
        public void Ilil(TypeVariable typeVariable) {
            IL1Iii(typeVariable.getBounds());
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6358lLi1LL(WildcardType wildcardType) {
            IL1Iii(wildcardType.getUpperBounds());
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final TypeVariable f26700IL1Iii;

        public static IL I1I(Type type) {
            if (type instanceof TypeVariable) {
                return new IL((TypeVariable) type);
            }
            return null;
        }

        public boolean IL1Iii(Type type) {
            if (type instanceof TypeVariable) {
                return ILil((TypeVariable) type);
            }
            return false;
        }

        public final boolean ILil(TypeVariable typeVariable) {
            return this.f26700IL1Iii.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && this.f26700IL1Iii.getName().equals(typeVariable.getName());
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL) {
                return ILil(((IL) obj).f26700IL1Iii);
            }
            return false;
        }

        public int hashCode() {
            return lIiI.ILil(this.f26700IL1Iii.getGenericDeclaration(), this.f26700IL1Iii.getName());
        }

        public String toString() {
            return this.f26700IL1Iii.toString();
        }

        public IL(TypeVariable typeVariable) {
            this.f26700IL1Iii = (TypeVariable) LlLI1.m416llL1ii(typeVariable);
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$l丨Li1LL, reason: invalid class name and collision with other inner class name */
    public static class C0422lLi1LL {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final C0422lLi1LL f26701ILil = new C0422lLi1LL();

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicInteger f26702IL1Iii;

        /* JADX INFO: renamed from: com.google.common.reflect.l丨Li1LL$l丨Li1LL$IL1Iii */
        public class IL1Iii extends C0422lLi1LL {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final /* synthetic */ TypeVariable f26703I1I;

            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
            public final /* synthetic */ C0422lLi1LL f7149IL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IL1Iii(C0422lLi1LL c0422lLi1LL, AtomicInteger atomicInteger, TypeVariable typeVariable) {
                super(atomicInteger, null);
                this.f26703I1I = typeVariable;
                this.f7149IL = c0422lLi1LL;
            }

            @Override // com.google.common.reflect.lLi1LL.C0422lLi1LL
            public TypeVariable ILil(Type[] typeArr) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(typeArr));
                linkedHashSet.addAll(Arrays.asList(this.f26703I1I.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.ILil((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        public /* synthetic */ C0422lLi1LL(AtomicInteger atomicInteger, IL1Iii iL1Iii) {
            this(atomicInteger);
        }

        public C0422lLi1LL() {
            this(new AtomicInteger());
        }

        public final Type I1I(Type type) {
            if (type == null) {
                return null;
            }
            return IL1Iii(type);
        }

        public TypeVariable ILil(Type[] typeArr) {
            return L11I.ILL(C0422lLi1LL.class, "capture#" + this.f26702IL1Iii.incrementAndGet() + "-of ? extends " + C1168il.m434iILLL1(Typography.amp).m437lLi1LL(typeArr), typeArr);
        }

        public final C0422lLi1LL Ilil() {
            return new C0422lLi1LL(this.f26702IL1Iii);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final C0422lLi1LL m6392IL(TypeVariable typeVariable) {
            return new IL1Iii(this, this.f26702IL1Iii, typeVariable);
        }

        public C0422lLi1LL(AtomicInteger atomicInteger) {
            this.f26702IL1Iii = atomicInteger;
        }

        public final Type IL1Iii(Type type) {
            LlLI1.m416llL1ii(type);
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return L11I.m6369il(Ilil().IL1Iii(((GenericArrayType) type).getGenericComponentType()));
            }
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class cls = (Class) parameterizedType.getRawType();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    actualTypeArguments[i] = m6392IL(typeParameters[i]).IL1Iii(actualTypeArguments[i]);
                }
                return L11I.m6365lIiI(Ilil().I1I(parameterizedType.getOwnerType()), cls, actualTypeArguments);
            }
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                if (wildcardType.getLowerBounds().length == 0) {
                    return ILil(wildcardType.getUpperBounds());
                }
                return type;
            }
            throw new AssertionError("must have been one of the known types");
        }
    }

    public /* synthetic */ lLi1LL(I1I i1i, IL1Iii iL1Iii) {
        this(i1i);
    }

    public final Type[] ILL(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = m6389il(typeArr[i]);
        }
        return typeArr2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Type[] m6386Ll1(Type[] typeArr) {
        for (int i = 0; i < typeArr.length; i++) {
            typeArr[i] = m6389il(typeArr[i]);
        }
        return typeArr;
    }

    public lLi1LL() {
        this.f26693IL1Iii = new I1I();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lLi1LL m6381IL(Type type) {
        return new lLi1LL().Lil(ILil.m6390iILLL1(type));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static lLi1LL m6383lLi1LL(Type type) {
        return new lLi1LL().Lil(ILil.m6390iILLL1(C0422lLi1LL.f26701ILil.IL1Iii(type)));
    }

    public lLi1LL Lil(Map map) {
        return new lLi1LL(this.f26693IL1Iii.I1I(map));
    }

    public static Object Ilil(Class cls, Object obj) {
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(obj + " is not a " + cls.getSimpleName());
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m6382iILLL1(Map map, Type type, Type type2) {
        if (type.equals(type2)) {
            return;
        }
        new IL1Iii(map, type2).IL1Iii(type);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lLi1LL m6384ILl(Type type, Type type2) {
        HashMap mapLil = I1LilL.Lil();
        m6382iILLL1(mapLil, (Type) LlLI1.m416llL1ii(type), (Type) LlLI1.m416llL1ii(type2));
        return Lil(mapLil);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Type m6385IiL(GenericArrayType genericArrayType) {
        return L11I.m6369il(m6389il(genericArrayType.getGenericComponentType()));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final ParameterizedType m6387L11I(ParameterizedType parameterizedType) {
        Type typeM6389il;
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType == null) {
            typeM6389il = null;
        } else {
            typeM6389il = m6389il(ownerType);
        }
        return L11I.m6365lIiI(typeM6389il, (Class) m6389il(parameterizedType.getRawType()), ILL(parameterizedType.getActualTypeArguments()));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final WildcardType m6388lIiI(WildcardType wildcardType) {
        return new L11I.C2050il(ILL(wildcardType.getLowerBounds()), ILL(wildcardType.getUpperBounds()));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Type m6389il(Type type) {
        LlLI1.m416llL1ii(type);
        if (type instanceof TypeVariable) {
            return this.f26693IL1Iii.IL1Iii((TypeVariable) type);
        }
        if (type instanceof ParameterizedType) {
            return m6387L11I((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return m6385IiL((GenericArrayType) type);
        }
        if (type instanceof WildcardType) {
            return m6388lIiI((WildcardType) type);
        }
        return type;
    }

    public lLi1LL(I1I i1i) {
        this.f26693IL1Iii = i1i;
    }
}
