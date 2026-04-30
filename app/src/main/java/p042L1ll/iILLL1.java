package p042L1ll;

import freemarker.core.BugException;
import freemarker.core.C3275iilIl;
import freemarker.core._TemplateModelException;
import freemarker.core.iI1ILI;
import freemarker.template.IIiI;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.Lil;
import freemarker.template.TemplateModelException;
import freemarker.template.Version;
import freemarker.template.l;
import freemarker.template.llL1ii;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import li1.InterfaceC3660ill;
import li1.l1IIi1;
import li1.lL;
import p042L1ll.AbstractC1237ill;

/* JADX INFO: renamed from: L1丨ll.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iILLL1 implements l1IIi1, InterfaceC3660ill {

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public static volatile boolean f22290llliI;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public final p082LlllL.ILil f22291I11li1;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final C1242il f22292ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1180ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Object f22293Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lIiI f1181IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public InterfaceC3344ILl f22294Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f22295LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public volatile boolean f1182Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p082LlllL.IL1Iii f1183L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public boolean f22296iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final Version f22297iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final iIilII1 f1184iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public L111 f1185lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f1186lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f1187llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C1236Lil f1188lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final C1242il f1189il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static final iL.I1I f1177lL = iL.I1I.m10239il("freemarker.beans");

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public static final Object f22289I11L = Lil.f15082IL;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final p082LlllL.ILil f1178l = new IL();

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final p082LlllL.ILil f11791 = new lLi1LL();

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$I1I */
    public class I1I implements p082LlllL.ILil {
        public I1I() {
        }

        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return ((Boolean) obj).booleanValue() ? iILLL1.this.f22292ILL : iILLL1.this.f1189il;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$ILil */
    public class ILil implements InterfaceC1243LLlI1 {
        public ILil() {
        }

        @Override // p042L1ll.InterfaceC1243LLlI1
        public void IL1Iii(IiL iiL, C0038iILLL1 c0038iILLL1) {
            iILLL1.this.m1773Ll1(iiL.IL1Iii(), iiL.ILil(), c0038iILLL1);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$I丨L, reason: invalid class name */
    public static class IL implements p082LlllL.ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new l((Iterator) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Method f22300IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Class f22301ILil;

        public void I1I(Class cls) {
            this.f22301ILil = cls;
        }

        public Class IL1Iii() {
            return this.f22301ILil;
        }

        public Method ILil() {
            return this.f22300IL1Iii;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m1787IL(Method method) {
            this.f22300IL1Iii = method;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$iI丨LLL1, reason: invalid class name and collision with other inner class name */
    public static final class C0038iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f22302I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public PropertyDescriptor f22303IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public boolean f22304ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f1190IL;

        public void Ilil(Method method) {
            this.f22303IL1Iii = null;
            this.f22304ILil = false;
            this.f22302I1I = method.getName();
            this.f1190IL = true;
        }

        public boolean I1I() {
            return this.f1190IL;
        }

        public PropertyDescriptor IL1Iii() {
            return this.f22303IL1Iii;
        }

        public String ILil() {
            return this.f22302I1I;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m1788IL() {
            return this.f22304ILil;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements p082LlllL.ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new lL((Enumeration) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    public iILLL1() {
        this(freemarker.template.I1I.f15043L);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m1763il(Class[] clsArr, Object[] objArr) {
        int length = clsArr.length;
        int length2 = objArr.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            Object obj = objArr[i];
            if (obj instanceof BigDecimal) {
                objArr[i] = m1759L11I((BigDecimal) obj, clsArr[i]);
            }
        }
        if (length2 > length) {
            Class cls = clsArr[length - 1];
            while (length < length2) {
                Object obj2 = objArr[length];
                if (obj2 instanceof BigDecimal) {
                    objArr[length] = m1759L11I((BigDecimal) obj2, cls);
                }
                length++;
            }
        }
    }

    @Override // li1.InterfaceC3660ill
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo1767IL() {
        this.f1182Ll1 = true;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public Object m1771LIll(L111 l111, Class cls) {
        return m1776ill(l111, cls, 0);
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Object m1772LlIl(InterfaceC3345ill interfaceC3345ill, Class cls, boolean z, Map map) throws TemplateModelException {
        if (map != null) {
            Object obj = map.get(interfaceC3345ill);
            if (obj != null) {
                return obj;
            }
        } else {
            map = new IdentityHashMap();
        }
        Class<?> componentType = cls.getComponentType();
        int size = interfaceC3345ill.size();
        Object objNewInstance = Array.newInstance(componentType, size);
        map.put(interfaceC3345ill, objNewInstance);
        for (int i = 0; i < size; i++) {
            try {
                L111 l111 = interfaceC3345ill.get(i);
                Object objM1786 = m1786(l111, componentType, 0, map);
                Object obj2 = Lil.f15082IL;
                if (objM1786 == obj2) {
                    if (!z) {
                        throw new _TemplateModelException("Failed to convert ", new C3275iilIl(interfaceC3345ill), " object to ", new iI1ILI(objNewInstance.getClass()), ": Problematic sequence item at index ", Integer.valueOf(i), " with value type: ", new C3275iilIl(l111));
                    }
                    map.remove(interfaceC3345ill);
                    return obj2;
                }
                Array.set(objNewInstance, i, objM1786);
            } catch (Throwable th) {
                map.remove(interfaceC3345ill);
                throw th;
            }
        }
        map.remove(interfaceC3345ill);
        return objNewInstance;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m1773Ll1(Class cls, Method method, C0038iILLL1 c0038iILLL1) {
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object m1776ill(L111 l111, Class cls, int i) throws TemplateModelException {
        Object objM1786 = m1786(l111, cls, i, null);
        return ((i & 1) == 0 || !(objM1786 instanceof Number)) ? objM1786 : AbstractC1237ill.IL1Iii((Number) objM1786, i);
    }

    /* JADX INFO: renamed from: L1丨ll.iI丨LLL1$IL1Iii */
    public class IL1Iii extends p042L1ll.IiL {
        public IL1Iii(Version version) {
            super(version);
        }
    }

    public iILLL1(Version version) {
        this(new IL1Iii(version), false);
    }

    public static final iILLL1 LlLI1() {
        return L11I.f22284IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Object m1759L11I(BigDecimal bigDecimal, Class cls) {
        return (cls == Integer.TYPE || cls == Integer.class) ? Integer.valueOf(bigDecimal.intValue()) : (cls == Double.TYPE || cls == Double.class) ? Double.valueOf(bigDecimal.doubleValue()) : (cls == Long.TYPE || cls == Long.class) ? Long.valueOf(bigDecimal.longValue()) : (cls == Float.TYPE || cls == Float.class) ? Float.valueOf(bigDecimal.floatValue()) : (cls == Short.TYPE || cls == Short.class) ? Short.valueOf(bigDecimal.shortValue()) : (cls == Byte.TYPE || cls == Byte.class) ? Byte.valueOf(bigDecimal.byteValue()) : BigInteger.class.isAssignableFrom(cls) ? bigDecimal.toBigInteger() : bigDecimal;
    }

    public boolean I11li1() {
        return this.f22296iIi1;
    }

    @Override // freemarker.template.Lil
    public Object I1I(L111 l111) {
        return m1769L11(l111, Object.class);
    }

    @Override // li1.InterfaceC1093
    public l IL1Iii(Object obj) {
        return new p042L1ll.IL1Iii(obj, this);
    }

    public void ILL(boolean z) {
        if (z) {
            mo1767IL();
        }
        m1777l1IIi1();
    }

    @Override // freemarker.template.InterfaceC3344ILl
    public L111 ILil(Object obj) {
        return obj == null ? this.f1185lIiI : this.f1183L11I.I1I(obj);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public C1236Lil m1765ILl() {
        return this.f1188lLi1LL;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public String mo1766IIi() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("simpleMapWrapper=");
        sb.append(this.f1187llL1ii);
        sb.append(", exposureLevel=");
        sb.append(this.f1188lLi1LL.LlLI1());
        sb.append(", exposeFields=");
        sb.append(this.f1188lLi1LL.Lil());
        sb.append(", preferIndexedReadMethod=");
        sb.append(this.f22296iIi1);
        sb.append(", treatDefaultMethodsAsBeanMembers=");
        sb.append(this.f1188lLi1LL.m1745lL());
        sb.append(", sharedClassIntrospCache=");
        if (this.f1188lLi1LL.llliI()) {
            str = "@" + System.identityHashCode(this.f1188lLi1LL);
        } else {
            str = "none";
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m1768IiL() {
        if (this.f1182Ll1) {
            throw new IllegalStateException("Can't modify the " + getClass().getName() + " object, as it was write protected.");
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public boolean m1770L111() {
        return this.f1182Ll1;
    }

    public boolean LL1IL() {
        return this.f1186lIlii;
    }

    public int Lil() {
        return this.f1180ILl;
    }

    public p082LlllL.ILil iIi1(Class cls) {
        return Map.class.isAssignableFrom(cls) ? this.f1187llL1ii ? iI1iI.f1174 : LlLLL.f1173iI1iI : Collection.class.isAssignableFrom(cls) ? lIlii.f1216iI1iI : Number.class.isAssignableFrom(cls) ? l1IIi1.f22305LLL : Date.class.isAssignableFrom(cls) ? iIi1.f1176iI1iI : Boolean.class == cls ? this.f22291I11li1 : ResourceBundle.class.isAssignableFrom(cls) ? IIiI.f1132iI1iI : Iterator.class.isAssignableFrom(cls) ? f1178l : Enumeration.class.isAssignableFrom(cls) ? f11791 : cls.isArray() ? p042L1ll.I1I.f1127iI1iI : i1.f22285LLL;
    }

    public InterfaceC3344ILl iIlLiL() {
        return this.f22294Lil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m1775iILLL1(Object obj) {
        if (!(obj instanceof Object[])) {
            return Array.getLength(obj) == 0 ? Collections.EMPTY_LIST : new L11(obj);
        }
        Object[] objArr = (Object[]) obj;
        return objArr.length == 0 ? Collections.EMPTY_LIST : new llI(objArr);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m1777l1IIi1() {
        iIilII1 iiilii1 = this.f1184iILLL1;
        if (iiilii1 != null) {
            this.f1188lLi1LL.m1747(iiilii1);
        }
        lIiI liii = this.f1181IiL;
        if (liii != null) {
            this.f1188lLi1LL.m1747(liii);
        }
        p082LlllL.IL1Iii iL1Iii = this.f1183L11I;
        if (iL1Iii != null) {
            this.f1188lLi1LL.llI(iL1Iii);
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public boolean m1778lIII() {
        return this.f22295LlLI1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Version m1779lIlii() {
        return this.f22297iIlLiL;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int m1780llL1ii() {
        return this.f1188lLi1LL.LlLI1();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Object m1782lL() {
        return this.f22293Ilil;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public Object m1783(Class cls, List list) throws TemplateModelException {
        try {
            Object obj = this.f1188lLi1LL.ILL(cls).get(C1236Lil.f22268iIi1);
            if (obj == null) {
                throw new TemplateModelException("Class " + cls.getName() + " has no public constructors.");
            }
            if (obj instanceof I1L11L) {
                I1L11L i1l11l = (I1L11L) obj;
                Constructor constructor = (Constructor) i1l11l.m1690iILLL1();
                try {
                    cls = constructor.newInstance(i1l11l.m1689IiL(list, this));
                    return cls;
                } catch (Exception e) {
                    if (e instanceof TemplateModelException) {
                        throw ((TemplateModelException) e);
                    }
                    throw I.m1709lIiI(null, constructor, e);
                }
            }
            if (!(obj instanceof iILLl)) {
                throw new BugException();
            }
            L111 l111M1797iILLL1 = ((iILLl) obj).m1797iILLL1(list, this);
            try {
                cls = l111M1797iILLL1.ILil(this);
                return cls;
            } catch (Exception e2) {
                if (e2 instanceof TemplateModelException) {
                    throw ((TemplateModelException) e2);
                }
                throw I.ILL(null, l111M1797iILLL1.IL1Iii(), e2);
            }
        } catch (TemplateModelException e3) {
            throw e3;
        } catch (Exception e4) {
            throw new TemplateModelException("Error while creating new instance of class " + cls.getName() + "; see cause exception", e4);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Object m1784LLlI1(List list, Class cls, Map map) {
        if (list instanceof lliiI1) {
            return m1772LlIl(((lliiI1) list).ILil(), cls, false, map);
        }
        if (map != null) {
            Object obj = map.get(list);
            if (obj != null) {
                return obj;
            }
        } else {
            map = new IdentityHashMap();
        }
        Class<?> componentType = cls.getComponentType();
        Object objNewInstance = Array.newInstance(componentType, list.size());
        map.put(list, objNewInstance);
        try {
            Iterator it = list.iterator();
            boolean z = false;
            boolean zM13072Ll1 = false;
            boolean zIsAssignableFrom = false;
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null && !componentType.isInstance(next)) {
                    if (!z) {
                        zM13072Ll1 = lL.m13072Ll1(componentType);
                        zIsAssignableFrom = List.class.isAssignableFrom(componentType);
                        z = true;
                    }
                    if (zM13072Ll1 && (next instanceof Number)) {
                        next = m1761lIiI((Number) next, componentType, true);
                    } else if (componentType == String.class && (next instanceof Character)) {
                        next = String.valueOf(((Character) next).charValue());
                    } else if ((componentType == Character.class || componentType == Character.TYPE) && (next instanceof String)) {
                        String str = (String) next;
                        if (str.length() == 1) {
                            next = Character.valueOf(str.charAt(0));
                        }
                    } else if (componentType.isArray()) {
                        if (next instanceof List) {
                            next = m1784LLlI1((List) next, componentType, map);
                        } else if (next instanceof InterfaceC3345ill) {
                            next = m1772LlIl((InterfaceC3345ill) next, componentType, false, map);
                        }
                    } else if (zIsAssignableFrom && next.getClass().isArray()) {
                        next = m1775iILLL1(next);
                    }
                }
                try {
                    Array.set(objNewInstance, i, next);
                    i++;
                } catch (IllegalArgumentException e) {
                    throw new TemplateModelException("Failed to convert " + lL.m13073L11I(list) + " object to " + lL.m13073L11I(objNewInstance) + ": Problematic List item at index " + i + " with value type: " + lL.m13073L11I(next), (Exception) e);
                }
            }
            map.remove(list);
            return objNewInstance;
        } catch (Throwable th) {
            map.remove(list);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0172, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x018c, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01cd, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x01ea, code lost:
    
        return java.lang.Boolean.valueOf(((freemarker.template.lIlii) r7).getAsBoolean());
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0208, code lost:
    
        return new p042L1ll.llliI((freemarker.template.l) r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0225, code lost:
    
        return new p042L1ll.lliiI1((freemarker.template.InterfaceC3345ill) r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0242, code lost:
    
        return new p042L1ll.LLL((freemarker.template.iIi1) r7, r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1786(freemarker.template.L111 r7, java.lang.Class r8, int r9, java.util.Map r10) throws freemarker.template.TemplateModelException {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p042L1ll.iILLL1.m1786(freemarker.template.L11丨丨丨1, java.lang.Class, int, java.util.Map):java.lang.Object");
    }

    public iILLL1(p042L1ll.IiL iiL, boolean z) {
        this(iiL, z, true);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static boolean m1760LlLLL(Version version) {
        if (version.intValue() >= IIiI.f15068iILLL1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Number m1761lIiI(Number number, Class cls, boolean z) {
        if (cls == number.getClass()) {
            return number;
        }
        if (cls != Integer.TYPE && cls != Integer.class) {
            if (cls != Long.TYPE && cls != Long.class) {
                if (cls != Double.TYPE && cls != Double.class) {
                    if (cls == BigDecimal.class) {
                        if (number instanceof BigDecimal) {
                            return number;
                        }
                        if (number instanceof BigInteger) {
                            return new BigDecimal((BigInteger) number);
                        }
                        if (number instanceof Long) {
                            return BigDecimal.valueOf(number.longValue());
                        }
                        return new BigDecimal(number.doubleValue());
                    }
                    if (cls != Float.TYPE && cls != Float.class) {
                        if (cls != Byte.TYPE && cls != Byte.class) {
                            if (cls != Short.TYPE && cls != Short.class) {
                                if (cls == BigInteger.class) {
                                    if (number instanceof BigInteger) {
                                        return number;
                                    }
                                    if (z) {
                                        if (number instanceof AbstractC1237ill.I11li1) {
                                            return ((AbstractC1237ill.I11li1) number).ILil();
                                        }
                                        if (number instanceof BigDecimal) {
                                            return ((BigDecimal) number).toBigInteger();
                                        }
                                        return BigInteger.valueOf(number.longValue());
                                    }
                                    return new BigInteger(number.toString());
                                }
                                if (number instanceof AbstractC1237ill.LL1IL) {
                                    number = ((AbstractC1237ill.LL1IL) number).IL1Iii();
                                }
                                if (cls.isInstance(number)) {
                                    return number;
                                }
                                return null;
                            }
                            if (number instanceof Short) {
                                return (Short) number;
                            }
                            return Short.valueOf(number.shortValue());
                        }
                        if (number instanceof Byte) {
                            return (Byte) number;
                        }
                        return Byte.valueOf(number.byteValue());
                    }
                    if (number instanceof Float) {
                        return (Float) number;
                    }
                    return Float.valueOf(number.floatValue());
                }
                if (number instanceof Double) {
                    return (Double) number;
                }
                return Double.valueOf(number.doubleValue());
            }
            if (number instanceof Long) {
                return (Long) number;
            }
            return Long.valueOf(number.longValue());
        }
        if (number instanceof Integer) {
            return (Integer) number;
        }
        return Integer.valueOf(number.intValue());
    }

    public static Version llI(Version version) {
        IIiI.IL1Iii(version);
        if (version.intValue() >= IIiI.f29785IL1Iii) {
            if (version.intValue() >= IIiI.f15071il) {
                return freemarker.template.I1I.f29769Li;
            }
            if (version.intValue() == IIiI.f15067L11I) {
                return freemarker.template.I1I.f15041IiIi;
            }
            if (m1760LlLLL(version)) {
                return freemarker.template.I1I.f15042IlL1ll1;
            }
            if (m1764l(version)) {
                return freemarker.template.I1I.f15044iIIi1;
            }
            return freemarker.template.I1I.f29770Ll1;
        }
        throw new IllegalArgumentException("Version must be at least 2.3.0.");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m1764l(Version version) {
        if (version.intValue() >= IIiI.f15064IL) {
            return true;
        }
        return false;
    }

    public L111 I11L(Object obj, Method method, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = method.invoke(obj, objArr);
        if (method.getReturnType() == Void.TYPE) {
            return L111.f15080L11I;
        }
        return iIlLiL().ILil(objInvoke);
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Object m1769L11(L111 l111, Class cls) throws TemplateModelException {
        Object objM1771LIll = m1771LIll(l111, cls);
        if (objM1771LIll != Lil.f15082IL) {
            return objM1771LIll;
        }
        throw new TemplateModelException("Can not unwrap model of type " + l111.getClass().getName() + " to type " + cls.getName());
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m1774L1l(boolean z) {
        m1768IiL();
        this.f1186lIlii = z;
    }

    public boolean llliI() {
        return m1764l(m1779lIlii());
    }

    public String toString() {
        String str;
        String strMo1766IIi = mo1766IIi();
        StringBuilder sb = new StringBuilder();
        sb.append(lL.m13073L11I(this));
        sb.append("@");
        sb.append(System.identityHashCode(this));
        sb.append("(");
        sb.append(this.f22297iIlLiL);
        sb.append(", ");
        if (strMo1766IIi.length() != 0) {
            str = strMo1766IIi + ", ...";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m1781iILLl(boolean z) {
        m1768IiL();
        this.f1183L11I.m2866iILLL1(z);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m17851() {
        return m1760LlLLL(m1779lIlii());
    }

    public iILLL1(p042L1ll.IiL iiL, boolean z, boolean z2) {
        boolean z3;
        this.f1185lIiI = null;
        this.f22294Lil = this;
        this.f22295LlLI1 = true;
        this.f22291I11li1 = new I1I();
        if (iiL.Ilil() == null) {
            Class<?> superclass = getClass();
            boolean z4 = false;
            while (!z4 && superclass != freemarker.template.IL.class && superclass != iILLL1.class && superclass != llL1ii.class) {
                try {
                    try {
                        superclass.getDeclaredMethod("finetuneMethodAppearance", Class.class, Method.class, C0038iILLL1.class);
                        z4 = true;
                    } catch (NoSuchMethodException unused) {
                        superclass = superclass.getSuperclass();
                    }
                } catch (Throwable th) {
                    f1177lL.mo10241ILl("Failed to check if finetuneMethodAppearance is overidden in " + superclass.getName() + "; acting like if it was, but this way it won't utilize the shared class introspection cache.", th);
                    z3 = true;
                    z4 = true;
                }
            }
            z3 = false;
            if (z4) {
                if (!z3 && !f22290llliI) {
                    f1177lL.mo10248l("Overriding " + iILLL1.class.getName() + ".finetuneMethodAppearance is deprecated and will be banned sometimes in the future. Use setMethodAppearanceFineTuner instead.");
                    f22290llliI = true;
                }
                iiL = (p042L1ll.IiL) iiL.IL1Iii(false);
                iiL.m1718llL1ii(new ILil());
            }
        }
        this.f22297iIlLiL = iiL.m1715IL();
        this.f1187llL1ii = iiL.m1717lIiI();
        this.f22296iIi1 = iiL.m1716L11I();
        this.f1180ILl = iiL.I1I();
        this.f22294Lil = iiL.m1719lLi1LL() != null ? iiL.m1719lLi1LL() : this;
        this.f1186lIlii = iiL.Lil();
        if (!z) {
            Object obj = new Object();
            this.f22293Ilil = obj;
            this.f1188lLi1LL = new C1236Lil(iI.m1757IL(iiL), obj);
        } else {
            C1236Lil c1236LilIL1Iii = iI.m1757IL(iiL).IL1Iii();
            this.f1188lLi1LL = c1236LilIL1Iii;
            this.f22293Ilil = c1236LilIL1Iii.I11li1();
        }
        this.f1189il = new C1242il(Boolean.FALSE, this);
        this.f22292ILL = new C1242il(Boolean.TRUE, this);
        this.f1184iILLL1 = new iIilII1(this);
        this.f1181IiL = new LlLiLL(this);
        this.f1183L11I = new p042L1ll.lLi1LL(this);
        m1781iILLl(iiL.m1720il());
        ILL(z);
    }
}
