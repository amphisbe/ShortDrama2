package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f27349I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f27350IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f27351ILil;

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$I1I, reason: collision with other inner class name */
    public class C0469I1I implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new ArrayDeque();
        }
    }

    public class IL1Iii implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new TreeSet();
        }
    }

    public class ILL implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Class f27352IL1Iii;

        public ILL(Class cls) {
            this.f27352IL1Iii = cls;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            try {
                return com.google.gson.internal.Ll1.f27368IL1Iii.mo6903IL(this.f27352IL1Iii);
            } catch (Exception e) {
                throw new RuntimeException("Unable to create instance of " + this.f27352IL1Iii + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
            }
        }
    }

    public class ILil implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C2073ILl implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27354IL1Iii;

        public C2073ILl(String str) {
            this.f27354IL1Iii = str;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            throw new JsonIOException(this.f27354IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$I丨L, reason: invalid class name */
    public class IL implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$I丨iL, reason: invalid class name */
    public class IiL implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new TreeMap();
        }
    }

    public class Lil implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Type f27356IL1Iii;

        public Lil(Type type) {
            this.f27356IL1Iii = type;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            Type type = this.f27356IL1Iii;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f27356IL1Iii.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f27356IL1Iii.toString());
        }
    }

    public class LlLI1 implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Type f27357IL1Iii;

        public LlLI1(Type type) {
            this.f27357IL1Iii = type;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            Type type = this.f27357IL1Iii;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f27357IL1Iii.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f27357IL1Iii.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$Ll丨1, reason: invalid class name */
    public class Ll1 implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27358IL1Iii;

        public Ll1(String str) {
            this.f27358IL1Iii = str;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            throw new JsonIOException(this.f27358IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new LinkedHashMap();
        }
    }

    public class iIi1 implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Constructor f27360IL1Iii;

        public iIi1(Constructor constructor) {
            this.f27360IL1Iii = constructor;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            try {
                return this.f27360IL1Iii.newInstance(null);
            } catch (IllegalAccessException e) {
                throw Ii1I1LlI.IL1Iii.Ilil(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27360IL1Iii) + "' with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke constructor '" + Ii1I1LlI.IL1Iii.I1I(this.f27360IL1Iii) + "' with no args", e3.getCause());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$lIi丨I, reason: invalid class name */
    public class lIiI implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27361IL1Iii;

        public lIiI(String str) {
            this.f27361IL1Iii = str;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            throw new JsonIOException(this.f27361IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$lI丨lii, reason: invalid class name */
    public class lIlii implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27363IL1Iii;

        public lIlii(String str) {
            this.f27363IL1Iii = str;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            throw new JsonIOException(this.f27363IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements com.google.gson.internal.iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f27364IL1Iii;

        public llL1ii(String str) {
            this.f27364IL1Iii = str;
        }

        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            throw new JsonIOException(this.f27364IL1Iii);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.I1I$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2074il implements com.google.gson.internal.iILLL1 {
        @Override // com.google.gson.internal.iILLL1
        public Object construct() {
            return new LinkedTreeMap();
        }
    }

    public static com.google.gson.internal.iILLL1 Ilil(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new Lil(type);
        }
        if (cls == EnumMap.class) {
            return new LlLI1(type);
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static com.google.gson.internal.iILLL1 m6889IL(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new IL1Iii() : Set.class.isAssignableFrom(cls) ? new ILil() : Queue.class.isAssignableFrom(cls) ? new C0469I1I() : new IL();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new lLi1LL() : ConcurrentMap.class.isAssignableFrom(cls) ? new iILLL1() : SortedMap.class.isAssignableFrom(cls) ? new IiL() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(iiLIL.IL1Iii.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new C2074il() : new L11I();
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final com.google.gson.internal.iILLL1 m6890lLi1LL(Class cls) {
        if (this.f27351ILil) {
            return new ILL(cls);
        }
        return new Ll1("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public String toString() {
        return this.f27350IL1Iii.toString();
    }

    public I1I(Map map, boolean z, List list) {
        this.f27350IL1Iii = map;
        this.f27351ILil = z;
        this.f27349I1I = list;
    }

    public static com.google.gson.internal.iILLL1 I1I(Class cls, ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult) {
        String strM364lIiI;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResult2 = ReflectionAccessFilter$FilterResult.ALLOW;
            if (reflectionAccessFilter$FilterResult != reflectionAccessFilter$FilterResult2 && (!AbstractC2079il.IL1Iii(declaredConstructor, null) || (reflectionAccessFilter$FilterResult == ReflectionAccessFilter$FilterResult.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return new llL1ii("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
            }
            if (reflectionAccessFilter$FilterResult == reflectionAccessFilter$FilterResult2 && (strM364lIiI = Ii1I1LlI.IL1Iii.m364lIiI(declaredConstructor)) != null) {
                return new lIlii(strM364lIiI);
            }
            return new iIi1(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static String IL1Iii(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
        }
        return null;
    }

    public com.google.gson.internal.iILLL1 ILil(iiLIL.IL1Iii iL1Iii) {
        Type type = iL1Iii.getType();
        Class rawType = iL1Iii.getRawType();
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f27350IL1Iii.get(type));
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(this.f27350IL1Iii.get(rawType));
        com.google.gson.internal.iILLL1 iilll1Ilil = Ilil(type, rawType);
        if (iilll1Ilil != null) {
            return iilll1Ilil;
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultILil = AbstractC2079il.ILil(this.f27349I1I, rawType);
        com.google.gson.internal.iILLL1 iilll1I1I = I1I(rawType, reflectionAccessFilter$FilterResultILil);
        if (iilll1I1I != null) {
            return iilll1I1I;
        }
        com.google.gson.internal.iILLL1 iilll1M6889IL = m6889IL(type, rawType);
        if (iilll1M6889IL != null) {
            return iilll1M6889IL;
        }
        String strIL1Iii = IL1Iii(rawType);
        if (strIL1Iii != null) {
            return new lIiI(strIL1Iii);
        }
        if (reflectionAccessFilter$FilterResultILil == ReflectionAccessFilter$FilterResult.ALLOW) {
            return m6890lLi1LL(rawType);
        }
        return new C2073ILl("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }
}
