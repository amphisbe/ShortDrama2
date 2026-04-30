package p042L1ll;

import freemarker.core.AbstractC3322iLL;
import freemarker.core.BugException;
import freemarker.core.IllIli1;
import freemarker.core._TemplateModelException;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import li1.lL;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: renamed from: L1丨ll.I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: L1丨ll.I丨$IL1Iii */
    public static class IL1Iii extends AbstractC3322iLL {
        @Override // freemarker.core.AbstractC3322iLL
        public String IL1Iii(Object obj) {
            return ((ILL) obj).IL1Iii();
        }

        public IL1Iii(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static TemplateModelException m1706Ll1(Object obj, Object obj2, boolean z, boolean z2, Throwable th) {
        Throwable targetException;
        while ((th instanceof InvocationTargetException) && (targetException = ((InvocationTargetException) th).getTargetException()) != null) {
            th = targetException;
        }
        return new _TemplateModelException(th, Ilil(obj2, z2), " threw an exception", (z || z2) ? "" : new Object[]{" when invoked on ", obj.getClass(), " object ", new IllIli1(obj)}, "; see cause exception in the Java stack trace.");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m1707L11I(Class cls, Class cls2) {
        if (cls2 == Short.class && cls == Byte.class) {
            return true;
        }
        if (cls2 == Integer.class && (cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Long.class && (cls == Integer.class || cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Float.class && (cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class)) {
            return true;
        }
        if (cls2 == Double.class) {
            return cls == Float.class || cls == Long.class || cls == Integer.class || cls == Short.class || cls == Byte.class;
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m1708iILLL1(Class cls, Class cls2, boolean z, int i) {
        if (i >= 4) {
            return 0;
        }
        if (cls2.isAssignableFrom(cls)) {
            return cls2 == cls ? 1 : 4;
        }
        boolean zIsPrimitive = cls.isPrimitive();
        boolean zIsPrimitive2 = cls2.isPrimitive();
        if (!zIsPrimitive) {
            return (i < 3 && z && !zIsPrimitive2 && Number.class.isAssignableFrom(cls) && Number.class.isAssignableFrom(cls2) && m1707L11I(cls, cls2)) ? 3 : 0;
        }
        if (zIsPrimitive2) {
            return (i < 3 && m1711il(cls, cls2)) ? 3 : 0;
        }
        if (z) {
            Class clsM13069ILl = lL.m13069ILl(cls);
            if (clsM13069ILl == cls2) {
                return 2;
            }
            if (cls2.isAssignableFrom(clsM13069ILl)) {
                return 4;
            }
            if (i < 3 && Number.class.isAssignableFrom(clsM13069ILl) && Number.class.isAssignableFrom(cls2) && m1707L11I(clsM13069ILl, cls2)) {
                return 3;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m1711il(Class cls, Class cls2) {
        Class cls3 = Byte.TYPE;
        Class cls4 = Short.TYPE;
        if (cls2 == cls4 && cls == cls3) {
            return true;
        }
        Class cls5 = Integer.TYPE;
        if (cls2 == cls5 && (cls == cls4 || cls == cls3)) {
            return true;
        }
        Class cls6 = Long.TYPE;
        if (cls2 == cls6 && (cls == cls5 || cls == cls4 || cls == cls3)) {
            return true;
        }
        Class cls7 = Float.TYPE;
        if (cls2 == cls7 && (cls == cls6 || cls == cls5 || cls == cls4 || cls == cls3)) {
            return true;
        }
        if (cls2 == Double.TYPE) {
            return cls == cls7 || cls == cls6 || cls == cls5 || cls == cls4 || cls == cls3;
        }
        return false;
    }

    public static String I1I(String str, Class cls) {
        int i;
        if (str.startsWith(ServicePermission.GET)) {
            i = 3;
        } else {
            if (cls != Boolean.TYPE || !str.startsWith("is")) {
                return null;
            }
            i = 2;
        }
        int length = str.length();
        if (i == length) {
            return null;
        }
        char cCharAt = str.charAt(i);
        int i2 = i + 1;
        if (i2 < length && Character.isUpperCase(str.charAt(i2)) && Character.isUpperCase(cCharAt)) {
            return str.substring(i);
        }
        StringBuilder sb = new StringBuilder(length - i);
        sb.append(Character.toLowerCase(cCharAt));
        sb.append((CharSequence) str, i2, length);
        return sb.toString();
    }

    public static TemplateModelException ILL(Object obj, ILL ill, Throwable th) {
        return m1706Ll1(obj, new IL1Iii(ill), ill.mo1697lLi1LL(), ill.Ilil(), th);
    }

    public static Set ILil(Class cls, Class cls2) {
        HashSet hashSet = new HashSet();
        IL1Iii(cls, cls2, hashSet);
        return hashSet;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m1703ILl(Member member) {
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            throw new IllegalArgumentException("\"member\" must be a Method or Constructor");
        }
        StringBuilder sb = new StringBuilder();
        if ((member.getModifiers() & 8) != 0) {
            sb.append("static ");
        }
        String strM13074iILLL1 = lL.m13074iILLL1(member.getDeclaringClass());
        if (strM13074iILLL1 != null) {
            sb.append(strM13074iILLL1);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        sb.append(member.getName());
        sb.append('(');
        Class[] clsArrM1704IL = m1704IL(member);
        for (int i = 0; i < clsArrM1704IL.length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            String strM13074iILLL12 = lL.m13074iILLL1(clsArrM1704IL[i]);
            if (i == clsArrM1704IL.length - 1 && strM13074iILLL12.endsWith("[]") && m1705IiL(member)) {
                sb.append(strM13074iILLL12.substring(0, strM13074iILLL12.length() - 2));
                sb.append("...");
            } else {
                sb.append(strM13074iILLL12);
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object[] Ilil(Object obj, boolean z) {
        return new Object[]{"Java ", z ? "constructor " : "method ", new IllIli1(obj)};
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Class[] m1704IL(Member member) {
        if (member instanceof Method) {
            return ((Method) member).getParameterTypes();
        }
        if (member instanceof Constructor) {
            return ((Constructor) member).getParameterTypes();
        }
        throw new IllegalArgumentException("\"member\" must be Method or Constructor");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m1705IiL(Member member) {
        if (member instanceof Method) {
            return ((Method) member).isVarArgs();
        }
        if (member instanceof Constructor) {
            return ((Constructor) member).isVarArgs();
        }
        throw new BugException();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Object[] m1710lLi1LL(Member member) {
        return Ilil(member, member instanceof Constructor);
    }

    public static void IL1Iii(Class cls, Class cls2, Set set) {
        if (cls.isAssignableFrom(cls2)) {
            set.add(cls);
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            IL1Iii(superclass, cls2, set);
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            IL1Iii(cls3, cls2, set);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static TemplateModelException m1709lIiI(Object obj, Member member, Throwable th) {
        boolean z;
        if ((member.getModifiers() & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        return m1706Ll1(obj, member, z, member instanceof Constructor, th);
    }
}
