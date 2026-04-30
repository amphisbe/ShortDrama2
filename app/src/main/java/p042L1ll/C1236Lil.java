package p042L1ll;

import com.tapjoy.TJAdUnitConstants;
import freemarker.core.BugException;
import freemarker.core.iLiIi;
import freemarker.template.utility.NullArgumentException;
import iL.I1I;
import java.beans.BeanInfo;
import java.beans.IndexedPropertyDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.MethodDescriptor;
import java.beans.PropertyDescriptor;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import li1.L1l;
import org.greenrobot.osgi.framework.ServicePermission;
import p042L1ll.iILLL1;

/* JADX INFO: renamed from: L1丨ll.Lil, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class C1236Lil {

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static final I1I f22266Lil = I1I.m10239il("freemarker.beans");

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final boolean f22267LlLI1 = "true".equals(L1l.I1I("freemarker.development", TJAdUnitConstants.String.FALSE));

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static final Object f22268iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static final Object f22269iIlLiL;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static final Object f1155lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static final InterfaceC1235ILl f1156llL1ii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final InterfaceC1243LLlI1 f22270I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f22271IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final Set f22272ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f22273ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f1157ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f22274Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean f1158IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Object f1159IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List f1160Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Map f1161L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean f1162iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final ReferenceQueue f1163lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f1164lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Set f1165il;

    /* JADX INFO: renamed from: L1丨ll.Lil$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final IL1Iii f22275I1I = new IL1Iii(ServicePermission.GET, new Class[]{String.class});

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final IL1Iii f1166IL = new IL1Iii(ServicePermission.GET, new Class[]{Object.class});

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f22276IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Class[] f22277ILil;

        public IL1Iii(String str, Class[] clsArr) {
            this.f22276IL1Iii = str;
            this.f22277ILil = clsArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (iL1Iii.f22276IL1Iii.equals(this.f22276IL1Iii) && Arrays.equals(this.f22277ILil, iL1Iii.f22277ILil)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f22276IL1Iii.hashCode() ^ this.f22277ILil.length;
        }

        public IL1Iii(Method method) {
            this(method.getName(), method.getParameterTypes());
        }
    }

    /* JADX INFO: renamed from: L1丨ll.Lil$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Method f22278IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Method f22279ILil;

        public ILil(Method method, Method method2) {
            this.f22278IL1Iii = method;
            this.f22279ILil = method2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ILil iLil = (ILil) obj;
            return iLil.f22278IL1Iii == this.f22278IL1Iii && iLil.f22279ILil == this.f22279ILil;
        }

        public static ILil I1I(Object obj) {
            if (obj instanceof ILil) {
                return (ILil) obj;
            }
            if (obj instanceof PropertyDescriptor) {
                return new ILil((PropertyDescriptor) obj);
            }
            if (obj instanceof Method) {
                return new ILil((Method) obj, null);
            }
            throw new BugException("Unexpected obj type: " + obj.getClass().getName());
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static ILil m1750IL(ILil iLil, ILil iLil2) {
            Method method = iLil2.f22278IL1Iii;
            if (method == null) {
                method = iLil.f22278IL1Iii;
            }
            Method method2 = iLil2.f22279ILil;
            if (method2 == null) {
                method2 = iLil.f22279ILil;
            }
            return new ILil(method, method2);
        }

        public int hashCode() {
            Method method = this.f22279ILil;
            int iHashCode = ((method == null ? 0 : method.hashCode()) + 31) * 31;
            Method method2 = this.f22278IL1Iii;
            return iHashCode + (method2 != null ? method2.hashCode() : 0);
        }

        public ILil(PropertyDescriptor propertyDescriptor) {
            this(propertyDescriptor.getReadMethod(), propertyDescriptor instanceof IndexedPropertyDescriptor ? ((IndexedPropertyDescriptor) propertyDescriptor).getIndexedReadMethod() : null);
        }
    }

    public C1236Lil(LlLI1 llLI1, Object obj) {
        this(llLI1, obj, false, false);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static Method m1732lIlii(Method method, Map map) {
        List<Method> list;
        if (method == null || (list = (List) map.get(new IL1Iii(method))) == null) {
            return null;
        }
        for (Method method2 : list) {
            if (method2.getReturnType() == method.getReturnType()) {
                return method2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m1742lLi1LL(List list, Method method) {
        if (list == null) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Arrays.equals(((Method) it.next()).getParameterTypes(), parameterTypes)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m1743iILLl(List list) {
    }

    static {
        InterfaceC1235ILl interfaceC1235ILl = null;
        try {
            try {
                Class.forName("org.zeroturnaround.javarebel.ClassEventListener");
                try {
                    interfaceC1235ILl = (InterfaceC1235ILl) C1.class.newInstance();
                } catch (Throwable th) {
                    f22266Lil.mo10243iILLL1("Error initializing JRebel integration. JRebel integration disabled.", th);
                }
            } catch (Throwable th2) {
                if (!(th2 instanceof ClassNotFoundException)) {
                    f22266Lil.mo10243iILLL1("Error initializing JRebel integration. JRebel integration disabled.", th2);
                }
            }
        } catch (Throwable unused) {
        }
        f1156llL1ii = interfaceC1235ILl;
        f1155lIlii = new Object();
        f22268iIi1 = new Object();
        f22269iIlLiL = new Object();
    }

    public C1236Lil(LlLI1 llLI1, Object obj, boolean z, boolean z2) {
        this.f1161L11I = new ConcurrentHashMap(0, 0.75f, 16);
        this.f1165il = new HashSet(0);
        this.f22272ILL = new HashSet(0);
        this.f1160Ll1 = new LinkedList();
        this.f1163lIiI = new ReferenceQueue();
        NullArgumentException.check("sharedLock", obj);
        this.f22271IL1Iii = llLI1.I1I();
        this.f22273ILil = llLI1.ILil();
        this.f22270I1I = llLI1.m1752IL();
        llLI1.Ilil();
        this.f1158IL = llLI1.m1755lLi1LL();
        this.f22274Ilil = llLI1.m1753L11I();
        this.f1159IiL = obj;
        this.f1164lLi1LL = z;
        this.f1162iILLL1 = z2;
        InterfaceC1235ILl interfaceC1235ILl = f1156llL1ii;
        if (interfaceC1235ILl != null) {
            interfaceC1235ILl.IL1Iii(this);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Map m1728IiL(Class cls) {
        HashMap map = new HashMap();
        m1730L11I(cls, map);
        return map;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Class[] m1729Ll1(Map map, Method method) {
        return (Class[]) ((Map) map.get(f1155lIlii)).get(method);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Map m1731lIiI(Map map) {
        Object obj = f1155lIlii;
        Map map2 = (Map) map.get(obj);
        if (map2 != null) {
            return map2;
        }
        HashMap map3 = new HashMap();
        map.put(obj, map3);
        return map3;
    }

    public boolean I11L(Method method) {
        return this.f22271IL1Iii < 1 || !LIl.I1I(method);
    }

    public Object I11li1() {
        return this.f1159IiL;
    }

    public Map ILL(Class cls) {
        Map map = (Map) this.f1161L11I.get(cls);
        if (map != null) {
            return map;
        }
        synchronized (this.f1159IiL) {
            try {
                Map map2 = (Map) this.f1161L11I.get(cls);
                if (map2 != null) {
                    return map2;
                }
                String name = cls.getName();
                if (this.f1165il.contains(name)) {
                    m1736L111(name);
                }
                while (map2 == null && this.f22272ILL.contains(cls)) {
                    try {
                        this.f1159IiL.wait();
                        map2 = (Map) this.f1161L11I.get(cls);
                    } catch (InterruptedException e) {
                        throw new RuntimeException("Class inrospection data lookup aborded: " + e);
                    }
                }
                if (map2 != null) {
                    return map2;
                }
                this.f22272ILL.add(cls);
                try {
                    Map mapM1739iILLL1 = m1739iILLL1(cls);
                    synchronized (this.f1159IiL) {
                        this.f1161L11I.put(cls, mapM1739iILLL1);
                        this.f1165il.add(name);
                    }
                    synchronized (this.f1159IiL) {
                        this.f22272ILL.remove(cls);
                        this.f1159IiL.notifyAll();
                    }
                    return mapM1739iILLL1;
                } catch (Throwable th) {
                    synchronized (this.f1159IiL) {
                        this.f22272ILL.remove(cls);
                        this.f1159IiL.notifyAll();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int m1734ILl() {
        int i;
        synchronized (this.f1159IiL) {
            i = this.f1157ILl;
        }
        return i;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final void m1736L111(String str) {
        I1I i1i = f22266Lil;
        if (i1i.mo10245lIlii()) {
            i1i.mo10244lIiI("Detected multiple classes with the same name, \"" + str + "\". Assuming it was a class-reloading. Clearing class introspection caches to release old data.");
        }
        m1744il();
    }

    public boolean Lil() {
        return this.f22273ILil;
    }

    public int LlLI1() {
        return this.f22271IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m1737L1l() {
        while (true) {
            Reference referencePoll = this.f1163lIiI.poll();
            if (referencePoll == null) {
                return;
            }
            synchronized (this.f1159IiL) {
                try {
                    Iterator it = this.f1160Ll1.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (it.next() == referencePoll) {
                            it.remove();
                            break;
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Map m1739iILLL1(Class cls) {
        HashMap map = new HashMap();
        if (this.f22273ILil) {
            I1I(map, cls);
        }
        Map mapM1728IiL = m1728IiL(cls);
        m1735IL(map, mapM1728IiL);
        if (this.f22271IL1Iii != 3) {
            try {
                IL1Iii(map, cls, mapM1728IiL);
            } catch (IntrospectionException e) {
                f22266Lil.mo102491("Couldn't properly perform introspection for class " + cls, e);
                map.clear();
            }
        }
        ILil(map, cls);
        if (map.size() > 1) {
            return map;
        }
        if (map.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m1740l1IIi1(Object obj) {
        synchronized (this.f1159IiL) {
            this.f1160Ll1.add(new WeakReference(obj, this.f1163lIiI));
            m1737L1l();
        }
    }

    public boolean llliI() {
        return this.f1162iILLL1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m1744il() {
        synchronized (this.f1159IiL) {
            try {
                this.f1161L11I.clear();
                this.f1165il.clear();
                this.f1157ILl++;
                Iterator it = this.f1160Ll1.iterator();
                while (it.hasNext()) {
                    Object obj = ((WeakReference) it.next()).get();
                    if (obj != null) {
                        if (obj instanceof lIiI) {
                            ((lIiI) obj).I1I();
                        } else {
                            if (!(obj instanceof p082LlllL.IL1Iii)) {
                                throw new BugException();
                            }
                            ((p082LlllL.IL1Iii) obj).IL1Iii();
                        }
                    }
                }
                m1737L1l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m1745lL() {
        return this.f1158IL;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Set m17491(Class cls) {
        HashSet hashSet = new HashSet(ILL(cls).keySet());
        hashSet.remove(f22268iIi1);
        hashSet.remove(f22269iIlLiL);
        hashSet.remove(f1155lIlii);
        return hashSet;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m1730L11I(Class cls, Map map) {
        if (Modifier.isPublic(cls.getModifiers())) {
            try {
                for (Method method : cls.getMethods()) {
                    IL1Iii iL1Iii = new IL1Iii(method);
                    List linkedList = (List) map.get(iL1Iii);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        map.put(iL1Iii, linkedList);
                    }
                    linkedList.add(method);
                }
                return;
            } catch (SecurityException e) {
                f22266Lil.mo102491("Could not discover accessible methods of class " + cls.getName() + ", attemping superclasses/interfaces.", e);
            }
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            m1730L11I(cls2, map);
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            m1730L11I(superclass, map);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Method m1733llL1ii(IL1Iii iL1Iii, Map map) {
        List list = (List) map.get(iL1Iii);
        if (list != null && !list.isEmpty()) {
            return (Method) list.get(0);
        }
        return null;
    }

    public final void I1I(Map map, Class cls) {
        for (Field field : cls.getFields()) {
            if ((field.getModifiers() & 8) == 0) {
                map.put(field.getName(), field);
            }
        }
    }

    public final void IL1Iii(Map map, Class cls, Map map2) {
        BeanInfo beanInfo = Introspector.getBeanInfo(cls);
        List listIIlLiL = iIlLiL(beanInfo, cls);
        for (int size = listIIlLiL.size() - 1; size >= 0; size--) {
            Ilil(map, (PropertyDescriptor) listIIlLiL.get(size), cls, map2);
        }
        if (this.f22271IL1Iii < 2) {
            iILLL1.C0038iILLL1 c0038iILLL1 = new iILLL1.C0038iILLL1();
            List listIIi1 = iIi1(beanInfo, cls);
            m1743iILLl(listIIi1);
            iILLL1.IiL iiL = null;
            IdentityHashMap identityHashMap = null;
            for (int size2 = listIIi1.size() - 1; size2 >= 0; size2--) {
                Method methodM1732lIlii = m1732lIlii(((MethodDescriptor) listIIi1.get(size2)).getMethod(), map2);
                if (methodM1732lIlii != null && I11L(methodM1732lIlii)) {
                    c0038iILLL1.Ilil(methodM1732lIlii);
                    if (this.f22270I1I != null) {
                        if (iiL == null) {
                            iiL = new iILLL1.IiL();
                        }
                        iiL.I1I(cls);
                        iiL.m1787IL(methodM1732lIlii);
                        this.f22270I1I.IL1Iii(iiL, c0038iILLL1);
                    }
                    PropertyDescriptor propertyDescriptorIL1Iii = c0038iILLL1.IL1Iii();
                    if (propertyDescriptorIL1Iii != null && (c0038iILLL1.m1788IL() || !(map.get(propertyDescriptorIL1Iii.getName()) instanceof I11L))) {
                        Ilil(map, propertyDescriptorIL1Iii, cls, map2);
                    }
                    String strILil = c0038iILLL1.ILil();
                    if (strILil != null) {
                        Object obj = map.get(strILil);
                        if (obj instanceof Method) {
                            iILLl iilll = new iILLl(this.f22274Ilil);
                            iilll.m1798lLi1LL((Method) obj);
                            iilll.m1798lLi1LL(methodM1732lIlii);
                            map.put(strILil, iilll);
                            if (identityHashMap == null || !identityHashMap.containsKey(obj)) {
                                m1731lIiI(map).remove(obj);
                            }
                        } else if (obj instanceof iILLl) {
                            ((iILLl) obj).m1798lLi1LL(methodM1732lIlii);
                        } else if (c0038iILLL1.I1I() || !(obj instanceof I11L)) {
                            map.put(strILil, methodM1732lIlii);
                            if (((Class[]) m1731lIiI(map).put(methodM1732lIlii, methodM1732lIlii.getParameterTypes())) != null) {
                                if (identityHashMap == null) {
                                    identityHashMap = new IdentityHashMap();
                                }
                                identityHashMap.put(methodM1732lIlii, null);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void ILil(Map map, Class cls) {
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            if (constructors.length == 1) {
                Constructor<?> constructor = constructors[0];
                map.put(f22268iIi1, new I1L11L(constructor, constructor.getParameterTypes()));
            } else if (constructors.length > 1) {
                iILLl iilll = new iILLl(this.f22274Ilil);
                for (Constructor<?> constructor2 : constructors) {
                    iilll.m1793IL(constructor2);
                }
                map.put(f22268iIi1, iilll);
            }
        } catch (SecurityException e) {
            f22266Lil.mo102491("Can't discover constructors for class " + cls.getName(), e);
        }
    }

    public final void Ilil(Map map, PropertyDescriptor propertyDescriptor, Class cls, Map map2) {
        Method methodM1732lIlii = m1732lIlii(propertyDescriptor.getReadMethod(), map2);
        Method method = null;
        if (methodM1732lIlii != null && !I11L(methodM1732lIlii)) {
            methodM1732lIlii = null;
        }
        if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
            Method methodM1732lIlii2 = m1732lIlii(((IndexedPropertyDescriptor) propertyDescriptor).getIndexedReadMethod(), map2);
            if (methodM1732lIlii2 == null || I11L(methodM1732lIlii2)) {
                method = methodM1732lIlii2;
            }
            if (method != null) {
                m1731lIiI(map).put(method, method.getParameterTypes());
            }
        }
        if (methodM1732lIlii == null && method == null) {
            return;
        }
        map.put(propertyDescriptor.getName(), new I11L(methodM1732lIlii, method));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1735IL(Map map, Map map2) {
        Method methodM1733llL1ii = m1733llL1ii(IL1Iii.f22275I1I, map2);
        if (methodM1733llL1ii == null) {
            methodM1733llL1ii = m1733llL1ii(IL1Iii.f1166IL, map2);
        }
        if (methodM1733llL1ii != null) {
            map.put(f22269iIlLiL, methodM1733llL1ii);
        }
    }

    public final void LL1IL(LinkedHashMap linkedHashMap, String str, ILil iLil) {
        Object objPut = linkedHashMap.put(str, iLil);
        if (objPut != null) {
            m1748LLlI1(linkedHashMap, str, objPut, iLil);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m1738LlLLL(LinkedHashMap linkedHashMap, PropertyDescriptor propertyDescriptor) {
        String name = propertyDescriptor.getName();
        Object objPut = linkedHashMap.put(name, propertyDescriptor);
        if (objPut != null) {
            m1748LLlI1(linkedHashMap, name, objPut, new ILil(propertyDescriptor));
        }
    }

    public final List iIi1(BeanInfo beanInfo, Class cls) {
        List<MethodDescriptor> listAsList;
        MethodDescriptor[] methodDescriptors = beanInfo.getMethodDescriptors();
        if (methodDescriptors != null && methodDescriptors.length != 0) {
            listAsList = Arrays.asList(methodDescriptors);
        } else {
            listAsList = Collections.EMPTY_LIST;
        }
        if (this.f1158IL && iLiIi.f14732IL != null) {
            HashMap map = null;
            for (Method method : cls.getMethods()) {
                if (iLiIi.f14732IL.IL1Iii(method) && !method.isBridge()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    List arrayList = (List) map.get(method.getName());
                    if (arrayList == null) {
                        arrayList = new ArrayList(0);
                        map.put(method.getName(), arrayList);
                    }
                    arrayList.add(method);
                }
            }
            if (map != null) {
                ArrayList arrayList2 = new ArrayList(listAsList.size() + 16);
                for (MethodDescriptor methodDescriptor : listAsList) {
                    Method method2 = methodDescriptor.getMethod();
                    if (!m1742lLi1LL((List) map.get(method2.getName()), method2)) {
                        arrayList2.add(methodDescriptor);
                    }
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new MethodDescriptor((Method) it2.next()));
                    }
                }
                return arrayList2;
            }
        }
        return listAsList;
    }

    public final List iIlLiL(BeanInfo beanInfo, Class cls) {
        List arrayList;
        Method method;
        Method method2;
        PropertyDescriptor indexedPropertyDescriptor;
        String strI1I;
        PropertyDescriptor[] propertyDescriptors = beanInfo.getPropertyDescriptors();
        if (propertyDescriptors != null) {
            arrayList = Arrays.asList(propertyDescriptors);
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        if (this.f1158IL && iLiIi.f14732IL != null) {
            LinkedHashMap linkedHashMap = null;
            for (Method method3 : cls.getMethods()) {
                if (iLiIi.f14732IL.IL1Iii(method3) && method3.getReturnType() != Void.TYPE && !method3.isBridge()) {
                    Class<?>[] parameterTypes = method3.getParameterTypes();
                    if ((parameterTypes.length == 0 || (parameterTypes.length == 1 && parameterTypes[0] == Integer.TYPE)) && (strI1I = I.I1I(method3.getName(), method3.getReturnType())) != null) {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        if (parameterTypes.length == 0) {
                            m1741lIII(linkedHashMap, strI1I, method3);
                        } else {
                            LL1IL(linkedHashMap, strI1I, new ILil(null, method3));
                        }
                    }
                }
            }
            if (linkedHashMap != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m1738LlLLL(linkedHashMap, (PropertyDescriptor) it.next());
                }
                arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof PropertyDescriptor) {
                        arrayList.add((PropertyDescriptor) value);
                    } else {
                        if (value instanceof Method) {
                            method2 = (Method) value;
                            method = null;
                        } else if (value instanceof ILil) {
                            ILil iLil = (ILil) value;
                            Method method4 = iLil.f22278IL1Iii;
                            Method method5 = iLil.f22279ILil;
                            if (method4 != null && method5 != null && method5.getReturnType() != method4.getReturnType().getComponentType()) {
                                method5 = null;
                            }
                            method = method5;
                            method2 = method4;
                        } else {
                            throw new BugException();
                        }
                        if (method != null) {
                            try {
                                indexedPropertyDescriptor = new IndexedPropertyDescriptor(str, method2, (Method) null, method, (Method) null);
                            } catch (IntrospectionException e) {
                                I1I i1i = f22266Lil;
                                if (i1i.iIi1()) {
                                    i1i.mo102491("Failed creating property descriptor for " + cls.getName() + " property " + str, e);
                                }
                            }
                        } else {
                            indexedPropertyDescriptor = new PropertyDescriptor(str, method2, (Method) null);
                        }
                        arrayList.add(indexedPropertyDescriptor);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final void m1741lIII(LinkedHashMap linkedHashMap, String str, Method method) {
        Object objPut = linkedHashMap.put(str, method);
        if (objPut != null) {
            m1748LLlI1(linkedHashMap, str, objPut, new ILil(method, null));
        }
    }

    public void llI(p082LlllL.IL1Iii iL1Iii) {
        m1740l1IIi1(iL1Iii);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int m1746l(Class cls) {
        Map mapILL = ILL(cls);
        int size = mapILL.size();
        if (mapILL.containsKey(f22268iIi1)) {
            size--;
        }
        if (mapILL.containsKey(f22269iIlLiL)) {
            size--;
        }
        if (mapILL.containsKey(f1155lIlii)) {
            return size - 1;
        }
        return size;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m1747(lIiI liii) {
        m1740l1IIi1(liii);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m1748LLlI1(LinkedHashMap linkedHashMap, String str, Object obj, ILil iLil) {
        ILil iLilM1750IL = ILil.m1750IL(ILil.I1I(obj), iLil);
        if (!iLilM1750IL.equals(iLil)) {
            linkedHashMap.put(str, iLilM1750IL);
        }
    }
}
