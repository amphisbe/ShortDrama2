package com.google.common.reflect;

import com.google.common.collect.AbstractC2010iiLL;
import com.google.common.collect.AbstractC2026llL1;
import com.google.common.collect.I1LilL;
import com.google.common.collect.IlL1ll1;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.liIlil;
import com.google.common.reflect.IL1Iii;
import com.google.common.reflect.L11I;
import com.thinkup.core.common.n.mo;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p016IiL.C1168il;
import p016IiL.LlLI1;
import p016IiL.llL1ii;
import p280LllL.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class TypeToken<T> extends com.google.common.reflect.I1I implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    private transient com.google.common.reflect.lLi1LL covariantTypeResolver;
    private transient com.google.common.reflect.lLi1LL invariantTypeResolver;
    private final Type runtimeType;

    public class I1I extends com.google.common.reflect.IiL {
        public I1I() {
        }

        @Override // com.google.common.reflect.IiL
        public void Ilil(TypeVariable typeVariable) {
            throw new IllegalArgumentException(TypeToken.this.runtimeType + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.IiL
        public void I1I(GenericArrayType genericArrayType) {
            IL1Iii(genericArrayType.getGenericComponentType());
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: I丨L */
        public void mo6357IL(ParameterizedType parameterizedType) {
            IL1Iii(parameterizedType.getActualTypeArguments());
            IL1Iii(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo6358lLi1LL(WildcardType wildcardType) {
            IL1Iii(wildcardType.getLowerBounds());
            IL1Iii(wildcardType.getUpperBounds());
        }
    }

    public class IL1Iii extends IL1Iii.ILil {
        public IL1Iii(Method method) {
            super(method);
        }

        @Override // com.google.common.reflect.IL1Iii
        public TypeToken IL1Iii() {
            return TypeToken.this;
        }

        @Override // com.google.common.reflect.IL1Iii
        public String toString() {
            return IL1Iii() + mo.ono + super.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class ILL implements llL1ii {
        public static final ILL IGNORE_TYPE_VARIABLE_OR_WILDCARD = new IL1Iii("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0);
        public static final ILL INTERFACE_ONLY = new ILil("INTERFACE_ONLY", 1);
        private static final /* synthetic */ ILL[] $VALUES = IL1Iii();

        public enum IL1Iii extends ILL {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.TypeToken.ILL, p016IiL.llL1ii
            public boolean apply(TypeToken<?> typeToken) {
                return ((((TypeToken) typeToken).runtimeType instanceof TypeVariable) || (((TypeToken) typeToken).runtimeType instanceof WildcardType)) ? false : true;
            }
        }

        public enum ILil extends ILL {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.reflect.TypeToken.ILL, p016IiL.llL1ii
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        }

        public ILL(String str, int i) {
        }

        public static /* synthetic */ ILL[] IL1Iii() {
            return new ILL[]{IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY};
        }

        @Override // p016IiL.llL1ii
        public abstract /* synthetic */ boolean apply(Object obj);

        public /* synthetic */ ILL(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static ILL valueOf(String str) {
            return (ILL) Enum.valueOf(ILL.class, str);
        }

        public static ILL[] values() {
            return (ILL[]) $VALUES.clone();
        }
    }

    public class ILil extends IL1Iii.C0418IL1Iii {
        public ILil(Constructor constructor) {
            super(constructor);
        }

        @Override // com.google.common.reflect.IL1Iii.C0418IL1Iii
        public Type[] I1I() {
            return TypeToken.this.getInvariantTypeResolver().m6386Ll1(super.I1I());
        }

        @Override // com.google.common.reflect.IL1Iii
        public TypeToken IL1Iii() {
            return TypeToken.this;
        }

        @Override // com.google.common.reflect.IL1Iii
        public String toString() {
            return IL1Iii() + "(" + C1168il.m433IiL(", ").m437lLi1LL(I1I()) + ")";
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$I丨L, reason: invalid class name */
    public class IL extends com.google.common.reflect.IiL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ TypeToken f26686I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ImmutableSet.IL1Iii f26687ILil;

        public IL(TypeToken typeToken, ImmutableSet.IL1Iii iL1Iii) {
            this.f26687ILil = iL1Iii;
            this.f26686I1I = typeToken;
        }

        @Override // com.google.common.reflect.IiL
        public void I1I(GenericArrayType genericArrayType) {
            this.f26687ILil.IL1Iii(com.google.common.reflect.L11I.m6361IiL(TypeToken.of(genericArrayType.getGenericComponentType()).getRawType()));
        }

        @Override // com.google.common.reflect.IiL
        public void ILil(Class cls) {
            this.f26687ILil.IL1Iii(cls);
        }

        @Override // com.google.common.reflect.IiL
        /* JADX INFO: renamed from: I丨L */
        public void mo6357IL(ParameterizedType parameterizedType) {
            this.f26687ILil.IL1Iii((Class) parameterizedType.getRawType());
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

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$I丨iL, reason: invalid class name */
    public final class IiL extends TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient TypeSet f7141ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public transient ImmutableSet f7142;

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet interfaces() {
            return this;
        }

        public IiL(TypeSet typeSet) {
            super();
            this.f7141ill = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set rawTypes() {
            return IlL1ll1.m6272IL(AbstractC2051il.f26691ILil.I1I(TypeToken.this.getRawTypes())).I1I(new llL1ii() { // from class: com.google.common.reflect.iI丨LLL1
                @Override // p016IiL.llL1ii
                public final boolean apply(Object obj) {
                    return ((Class) obj).isInterface();
                }
            }).m6273lLi1LL();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            ImmutableSet immutableSet = this.f7142;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetM6273lLi1LL = IlL1ll1.m6272IL(this.f7141ill).I1I(ILL.INTERFACE_ONLY).m6273lLi1LL();
            this.f7142 = immutableSetM6273lLi1LL;
            return immutableSetM6273lLi1LL;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends TypeToken {
        private static final long serialVersionUID = 0;

        public L11I(Type type) {
            super(type, null);
        }
    }

    public class TypeSet extends AbstractC2010iiLL implements Serializable {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new iILLL1(TypeToken.this, null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new IiL(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) AbstractC2051il.f26691ILil.I1I(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> immutableSetM6273lLi1LL = IlL1ll1.m6272IL(AbstractC2051il.f26690IL1Iii.m6374IL(TypeToken.this)).I1I(ILL.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m6273lLi1LL();
            this.types = immutableSetM6273lLi1LL;
            return immutableSetM6273lLi1LL;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends TypeSet {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient ImmutableSet f7143ill;

        public iILLL1() {
            super();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet classes() {
            return this;
        }

        public /* synthetic */ iILLL1(TypeToken typeToken, IL1Iii iL1Iii) {
            this();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set rawTypes() {
            return ImmutableSet.copyOf((Collection) AbstractC2051il.f26691ILil.IL1Iii().I1I(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            ImmutableSet immutableSet = this.f7143ill;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetM6273lLi1LL = IlL1ll1.m6272IL(AbstractC2051il.f26690IL1Iii.IL1Iii().m6374IL(TypeToken.this)).I1I(ILL.IGNORE_TYPE_VARIABLE_OR_WILDCARD).m6273lLi1LL();
            this.f7143ill = immutableSetM6273lLi1LL;
            return immutableSetM6273lLi1LL;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Type[] f26688IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f26689ILil;

        public boolean IL1Iii(Type type) {
            for (Type type2 : this.f26688IL1Iii) {
                boolean zIsSubtypeOf = TypeToken.of(type2).isSubtypeOf(type);
                boolean z = this.f26689ILil;
                if (zIsSubtypeOf == z) {
                    return z;
                }
            }
            return !this.f26689ILil;
        }

        public lLi1LL(Type[] typeArr, boolean z) {
            this.f26688IL1Iii = typeArr;
            this.f26689ILil = z;
        }

        public boolean ILil(Type type) {
            TypeToken<?> typeTokenOf = TypeToken.of(type);
            for (Type type2 : this.f26688IL1Iii) {
                boolean zIsSubtypeOf = typeTokenOf.isSubtypeOf(type2);
                boolean z = this.f26689ILil;
                if (zIsSubtypeOf == z) {
                    return z;
                }
            }
            return !this.f26689ILil;
        }
    }

    /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC2051il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final AbstractC2051il f26690IL1Iii = new IL1Iii();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final AbstractC2051il f26691ILil = new ILil();

        /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il$I1I */
        public class I1I extends lLi1LL {
            public I1I(AbstractC2051il abstractC2051il) {
                super(abstractC2051il);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            public ImmutableList I1I(Iterable iterable) {
                ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
                for (T t : iterable) {
                    if (!mo6376lLi1LL(t).isInterface()) {
                        iL1IiiBuilder.IL1Iii(t);
                    }
                }
                return super.I1I(iL1IiiBuilder.Ilil());
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            public Iterable Ilil(Object obj) {
                return ImmutableSet.of();
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il$I丨L, reason: invalid class name */
        public class IL extends AbstractC2026llL1 {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Comparator f7146ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Map f7147;

            public IL(Comparator comparator, Map map) {
                this.f7146ill = comparator;
                this.f7147 = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.AbstractC2026llL1, java.util.Comparator
            public int compare(Object obj, Object obj2) {
                Comparator comparator = this.f7146ill;
                Object obj3 = this.f7147.get(obj);
                Objects.requireNonNull(obj3);
                Object obj4 = this.f7147.get(obj2);
                Objects.requireNonNull(obj4);
                return comparator.compare(obj3, obj4);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il$l丨Li1LL, reason: invalid class name */
        public static class lLi1LL extends AbstractC2051il {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final AbstractC2051il f26692I1I;

            public lLi1LL(AbstractC2051il abstractC2051il) {
                super(null);
                this.f26692I1I = abstractC2051il;
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: iI丨LLL1 */
            public Object mo6375iILLL1(Object obj) {
                return this.f26692I1I.mo6375iILLL1(obj);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: l丨Li1LL */
            public Class mo6376lLi1LL(Object obj) {
                return this.f26692I1I.mo6376lLi1LL(obj);
            }
        }

        public AbstractC2051il() {
        }

        public abstract Iterable Ilil(Object obj);

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public abstract Object mo6375iILLL1(Object obj);

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract Class mo6376lLi1LL(Object obj);

        /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il$IL1Iii */
        public class IL1Iii extends AbstractC2051il {
            public IL1Iii() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public TypeToken mo6375iILLL1(TypeToken typeToken) {
                return typeToken.getGenericSuperclass();
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Iterable Ilil(TypeToken typeToken) {
                return typeToken.getGenericInterfaces();
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Class mo6376lLi1LL(TypeToken typeToken) {
                return typeToken.getRawType();
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.TypeToken$丨il$ILil */
        public class ILil extends AbstractC2051il {
            public ILil() {
                super(null);
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Class mo6376lLi1LL(Class cls) {
                return cls;
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
            public Class mo6375iILLL1(Class cls) {
                return cls.getSuperclass();
            }

            @Override // com.google.common.reflect.TypeToken.AbstractC2051il
            /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Iterable Ilil(Class cls) {
                return Arrays.asList(cls.getInterfaces());
            }
        }

        public /* synthetic */ AbstractC2051il(IL1Iii iL1Iii) {
            this();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static ImmutableList m6373IiL(Map map, Comparator comparator) {
            return new IL(comparator, map).I1I(map.keySet());
        }

        public final AbstractC2051il IL1Iii() {
            return new I1I(this);
        }

        public ImmutableList I1I(Iterable iterable) {
            HashMap mapLil = I1LilL.Lil();
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                ILil(it.next(), mapLil);
            }
            return m6373IiL(mapLil, AbstractC2026llL1.m6249lLi1LL().mo6166L11I());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final int ILil(Object obj, Map map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = mo6376lLi1LL(obj).isInterface();
            Iterator<T> it = Ilil(obj).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, ILil(it.next(), map));
            }
            Object objMo6375iILLL1 = mo6375iILLL1(obj);
            int iMax2 = iMax;
            if (objMo6375iILLL1 != null) {
                iMax2 = Math.max(iMax, ILil(objMo6375iILLL1, map));
            }
            int i = iMax2 + 1;
            map.put(obj, Integer.valueOf(i));
            return i;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final ImmutableList m6374IL(Object obj) {
            return I1I(ImmutableList.of(obj));
        }
    }

    public /* synthetic */ TypeToken(Type type, IL1Iii iL1Iii) {
        this(type);
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (TypeToken<? extends T>) of(typeArr[0]).getSubtype(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.isSubtypeOf(cls)) {
                return (TypeToken<? super T>) typeTokenOf.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new L11I(cls);
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final <X> TypeToken<T> where(com.google.common.reflect.IL il2, TypeToken<X> typeToken) {
        new com.google.common.reflect.lLi1LL();
        throw null;
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        LlLI1.m420l(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    private static lLi1LL any(Type[] typeArr) {
        return new lLi1LL(typeArr, true);
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        return type instanceof ParameterizedType ? canonicalizeWildcardsInParameterizedType((ParameterizedType) type) : type instanceof GenericArrayType ? com.google.common.reflect.L11I.m6369il(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static lLi1LL every(Type[] typeArr) {
        return new lLi1LL(typeArr, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.reflect.lLi1LL getCovariantTypeResolver() {
        com.google.common.reflect.lLi1LL lli1ll = this.covariantTypeResolver;
        if (lli1ll != null) {
            return lli1ll;
        }
        com.google.common.reflect.lLi1LL lli1llM6381IL = com.google.common.reflect.lLi1LL.m6381IL(this.runtimeType);
        this.covariantTypeResolver = lli1llM6381IL;
        return lli1llM6381IL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.reflect.lLi1LL getInvariantTypeResolver() {
        com.google.common.reflect.lLi1LL lli1ll = this.invariantTypeResolver;
        if (lli1ll != null) {
            return lli1ll;
        }
        com.google.common.reflect.lLi1LL lli1llM6383lLi1LL = com.google.common.reflect.lLi1LL.m6383lLi1LL(this.runtimeType);
        this.invariantTypeResolver = lli1llM6383lLi1LL;
        return lli1llM6383lLi1LL;
    }

    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    private boolean is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType wildcardTypeCanonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        return every(wildcardTypeCanonicalizeWildcardType.getUpperBounds()).ILil(this.runtimeType) && every(wildcardTypeCanonicalizeWildcardType.getLowerBounds()).IL1Iii(this.runtimeType);
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return of((Class) cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        }
        return false;
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        }
        return false;
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return L11I.IL.JAVA7.I1I(type);
    }

    public static TypeToken<?> of(Type type) {
        return new L11I(type);
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        TypeToken genericType = toGenericType(cls);
        return new com.google.common.reflect.lLi1LL().m6384ILl(genericType.getSupertype(getRawType()).runtimeType, this.runtimeType).m6389il(genericType.runtimeType);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken<?> getComponentType() {
        Type typeM6363L11I = com.google.common.reflect.L11I.m6363L11I(this.runtimeType);
        if (typeM6363L11I == null) {
            return null;
        }
        return of(typeM6363L11I);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            iL1IiiBuilder.IL1Iii(resolveSupertype(type2));
        }
        return iL1IiiBuilder.Ilil();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (TypeToken<? super T>) resolveSupertype(genericSuperclass);
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        LlLI1.m411Ll1(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        LlLI1.m414lIiI(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        TypeToken<? extends T> typeToken = (TypeToken<? extends T>) of(resolveTypeArgsForSubclass(cls));
        LlLI1.m414lIiI(typeToken.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", typeToken, this);
        return typeToken;
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(Type type) {
        LlLI1.m416llL1ii(type);
        if (type instanceof WildcardType) {
            return any(((WildcardType) type).getLowerBounds()).ILil(this.runtimeType);
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            return any(((WildcardType) type2).getUpperBounds()).IL1Iii(type);
        }
        if (type2 instanceof TypeVariable) {
            return type2.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).IL1Iii(type);
        }
        if (type2 instanceof GenericArrayType) {
            return of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
        }
        if (type instanceof Class) {
            return someRawTypeIsSubclassOf((Class) type);
        }
        if (type instanceof ParameterizedType) {
            return isSubtypeOfParameterizedType((ParameterizedType) type);
        }
        if (type instanceof GenericArrayType) {
            return isSubtypeOfArrayType((GenericArrayType) type);
        }
        return false;
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final TypeToken<T> rejectTypeVariables() {
        new I1I().IL1Iii(this.runtimeType);
        return this;
    }

    public String toString() {
        return com.google.common.reflect.L11I.iIi1(this.runtimeType);
    }

    public final <X> TypeToken<T> where(com.google.common.reflect.IL il2, Class<X> cls) {
        return where(il2, of((Class) cls));
    }

    public Object writeReplace() {
        return of(new com.google.common.reflect.lLi1LL().m6389il(this.runtimeType));
    }

    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<? super T> typeToken = (TypeToken<? super T>) of(type);
        if (typeToken.getRawType().isInterface()) {
            return null;
        }
        return typeToken;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        ImmutableCollection.IL1Iii iL1IiiBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.getRawType().isInterface()) {
                iL1IiiBuilder.IL1Iii(typeTokenOf);
            }
        }
        return iL1IiiBuilder.Ilil();
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).IL1Iii(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new L11I.C2050il(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            actualTypeArguments[i] = canonicalizeTypeArg(typeParameters[i], actualTypeArguments[i]);
        }
        return com.google.common.reflect.L11I.m6365lIiI(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            TypeToken<?> componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? extends T>) of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        if (componentType != 0) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return (TypeToken<? super T>) of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getRawTypes() {
        ImmutableSet.IL1Iii iL1IiiBuilder = ImmutableSet.builder();
        new IL(this, iL1IiiBuilder).IL1Iii(this.runtimeType);
        return iL1IiiBuilder.Ilil();
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it = getTypes().iterator();
        while (it.hasNext()) {
            Type ownerTypeIfPresent = ((TypeToken) it.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<? super Object> rawType = of(parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < typeParameters.length; i++) {
            if (!of(getCovariantTypeResolver().m6389il(typeParameters[i])).is(actualTypeArguments[i], typeParameters[i])) {
                return false;
            }
        }
        if (!Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) && parameterizedType.getOwnerType() != null && !isOwnedBySubtypeOf(parameterizedType.getOwnerType())) {
            return false;
        }
        return true;
    }

    private boolean isWrapper() {
        return Ll1.ILil().contains(this.runtimeType);
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> typeTokenOf = of(getCovariantTypeResolver().m6389il(type));
        typeTokenOf.covariantTypeResolver = this.covariantTypeResolver;
        typeTokenOf.invariantTypeResolver = this.invariantTypeResolver;
        return typeTokenOf;
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        liIlil it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        Type type;
        if (cls.isArray()) {
            return (TypeToken<? extends T>) of(com.google.common.reflect.L11I.m6369il(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            type = toGenericType(cls.getEnclosingClass()).runtimeType;
        } else {
            type = null;
        }
        if (typeParameters.length <= 0 && (type == null || type == cls.getEnclosingClass())) {
            return of((Class) cls);
        }
        return (TypeToken<? extends T>) of(com.google.common.reflect.L11I.m6365lIiI(type, cls, typeParameters));
    }

    public final com.google.common.reflect.IL1Iii constructor(Constructor<?> constructor) {
        boolean z;
        if (constructor.getDeclaringClass() == getRawType()) {
            z = true;
        } else {
            z = false;
        }
        LlLI1.m414lIiI(z, "%s not declared by %s", constructor, getRawType());
        return new ILil(constructor);
    }

    public final Class<? super T> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        LlLI1.m414lIiI(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds());
        }
        if (cls.isArray()) {
            return getArraySupertype(cls);
        }
        return (TypeToken<? super T>) resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final boolean isArray() {
        if (getComponentType() != null) {
            return true;
        }
        return false;
    }

    public final com.google.common.reflect.IL1Iii method(Method method) {
        LlLI1.m414lIiI(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new IL1Iii(method);
    }

    public final TypeToken<?> resolveType(Type type) {
        LlLI1.m416llL1ii(type);
        return of(getInvariantTypeResolver().m6389il(type));
    }

    public final TypeToken<T> unwrap() {
        if (isWrapper()) {
            return of(Ll1.I1I((Class) this.runtimeType));
        }
        return this;
    }

    public final TypeToken<T> wrap() {
        if (isPrimitive()) {
            return of(Ll1.m17182IL((Class) this.runtimeType));
        }
        return this;
    }

    public TypeToken(Class<?> cls) {
        Type typeCapture = super.capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
        } else {
            this.runtimeType = com.google.common.reflect.lLi1LL.m6381IL(cls).m6389il(typeCapture);
        }
    }

    private TypeToken(Type type) {
        this.runtimeType = (Type) LlLI1.m416llL1ii(type);
    }
}
