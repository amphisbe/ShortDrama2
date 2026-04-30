package li1;

import androidx.activity.Ll1;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import freemarker.core.Environment;
import freemarker.core.LL1L11;
import freemarker.core.LLIl11l;
import freemarker.core.iLLlI;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC1031;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.LIll;
import freemarker.template.iILLl;
import freemarker.template.iIi1;
import freemarker.template.iIlLiL;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import p042L1ll.C1242il;
import p042L1ll.IIi;
import p042L1ll.IL;
import p042L1ll.ILLIi;
import p042L1ll.LlLLL;
import p042L1ll.i1;
import p042L1ll.l;
import p042L1ll.l1IIi1;
import p042L1ll.lIlii;

/* JADX INFO: renamed from: li1.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lL {

    /* JADX INFO: renamed from: li1.丨lL$ILil */
    public static class ILil extends Exception {
        public ILil() {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x001a, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Class ILL(freemarker.template.L111 r2) {
        /*
            r0 = 0
            boolean r1 = r2 instanceof p082LlllL.I1I     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto Lc
            L丨l丨ll丨L.I1I r2 = (p082LlllL.I1I) r2     // Catch: java.lang.Throwable -> L19
            java.lang.Object r2 = r2.getWrappedObject()     // Catch: java.lang.Throwable -> L19
            goto L1a
        Lc:
            boolean r1 = r2 instanceof freemarker.template.IL1Iii     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L19
            freemarker.template.IL1Iii r2 = (freemarker.template.IL1Iii) r2     // Catch: java.lang.Throwable -> L19
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.Object r2 = r2.getAdaptedObject(r1)     // Catch: java.lang.Throwable -> L19
            goto L1a
        L19:
            r2 = r0
        L1a:
            if (r2 == 0) goto L20
            java.lang.Class r0 = r2.getClass()
        L20:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: li1.lL.ILL(freemarker.template.L11丨丨丨1):java.lang.Class");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m13073L11I(Object obj) {
        return m13077il(obj, false);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m13074iILLL1(Class cls) {
        return m13071IiL(cls, false);
    }

    public static void I1I(InputStream inputStream, Class cls, String str) throws IOException {
        if (inputStream != null) {
            return;
        }
        throw new IOException("Class-loader resource not found (shown quoted): " + IIi.llI(str) + ". The base class was " + cls.getName() + mo.ono);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Class m13069ILl(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Boolean.TYPE ? Boolean.class : cls == Long.TYPE ? Long.class : cls == Double.TYPE ? Double.class : cls == Character.TYPE ? Character.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }

    public static String Ilil(L111 l111) {
        if (l111 == null) {
            return "Null";
        }
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        Class clsM13076lLi1LL = m13076lLi1LL(l111);
        if (clsM13076lLi1LL != null) {
            IL1Iii(sb, hashSet, clsM13076lLi1LL);
        }
        if (l111 instanceof LLIl11l) {
            ILil(sb, hashSet, ((LLIl11l) l111).m9518llI11I() ? "function" : "macro");
        }
        IL1Iii(sb, hashSet, l111.getClass());
        Class clsILL = ILL(l111);
        String strM13071IiL = clsILL != null ? m13071IiL(clsILL, true) : null;
        sb.append(" (");
        String strM13071IiL2 = m13071IiL(l111.getClass(), true);
        if (strM13071IiL == null) {
            sb.append("wrapper: ");
            sb.append(strM13071IiL2);
        } else {
            sb.append(strM13071IiL);
            sb.append(" wrapped into ");
            sb.append(strM13071IiL2);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m13071IiL(Class cls, boolean z) {
        if (cls == null) {
            return null;
        }
        if (cls.isArray()) {
            return m13074iILLL1(cls.getComponentType()) + "[]";
        }
        String name = cls.getName();
        if (name.startsWith("java.lang.") || name.startsWith("java.util.")) {
            return name.substring(10);
        }
        if (!z) {
            return name;
        }
        if (name.startsWith("freemarker.template.")) {
            return "f.t" + name.substring(19);
        }
        if (name.startsWith("freemarker.ext.beans.")) {
            return "f.e.b" + name.substring(20);
        }
        if (name.startsWith("freemarker.core.")) {
            return "f.c" + name.substring(15);
        }
        if (name.startsWith("freemarker.ext.")) {
            return "f.e" + name.substring(14);
        }
        if (!name.startsWith("freemarker.")) {
            return name;
        }
        return "f" + name.substring(10);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m13072Ll1(Class cls) {
        if (Number.class.isAssignableFrom(cls)) {
            return true;
        }
        return (!cls.isPrimitive() || cls == Boolean.TYPE || cls == Character.TYPE || cls == Void.TYPE) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Properties] */
    /* JADX WARN: Type inference failed for: r1v0, types: [li1.丨lL$IL1Iii] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Properties m13075lIiI(Class cls, String str) throws Throwable {
        InputStream resourceAsStream;
        ?? properties = new Properties();
        InputStream inputStream = null;
        try {
            try {
                try {
                    resourceAsStream = cls.getResourceAsStream(str);
                } catch (Exception unused) {
                }
                try {
                    try {
                        I1I(resourceAsStream, cls, str);
                    } catch (ILil unused2) {
                        URL resource = cls.getResource(str);
                        OpenStream = resource != null ? resource.openStream() : 0;
                        I1I(OpenStream, cls, str);
                        properties.load(OpenStream);
                        if (OpenStream != 0) {
                            OpenStream.close();
                        }
                        return properties;
                    }
                    try {
                        try {
                            properties.load(resourceAsStream);
                            resourceAsStream.close();
                            return properties;
                        } catch (Exception unused3) {
                            throw new ILil();
                        }
                    } catch (Throwable th) {
                        try {
                            resourceAsStream.close();
                        } catch (Exception unused4) {
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = resourceAsStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused6) {
                throw new ILil();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Class m13076lLi1LL(L111 l111) {
        if (!(l111 instanceof IL)) {
            if ((l111 instanceof ILLIi) || (l111 instanceof IIi)) {
                return freemarker.template.LL1IL.class;
            }
            if ((l111 instanceof iIi1) && iLLlI.m9571iILLL1((iIi1) l111)) {
                return InterfaceC3345ill.class;
            }
            return null;
        }
        if (l111 instanceof lIlii) {
            return InterfaceC3345ill.class;
        }
        if ((l111 instanceof l) || (l111 instanceof p042L1ll.lL)) {
            return iIi1.class;
        }
        if (l111 instanceof LlLLL) {
            return freemarker.template.LlLLL.class;
        }
        if (l111 instanceof l1IIi1) {
            return freemarker.template.IIi.class;
        }
        if (l111 instanceof C1242il) {
            return freemarker.template.lIlii.class;
        }
        if (l111 instanceof p042L1ll.iIi1) {
            return freemarker.template.I11li1.class;
        }
        if (l111 instanceof i1) {
            if (((IL) l111).getWrappedObject() instanceof String) {
                return LIll.class;
            }
            if (Ll1.IL1Iii(l111)) {
                return freemarker.template.LlLLL.class;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m13077il(Object obj, boolean z) {
        return obj == null ? "Null" : m13071IiL(obj.getClass(), z);
    }

    public static void IL1Iii(StringBuilder sb, Set set, Class cls) {
        String str;
        int length = sb.length();
        if (iILLl.class.isAssignableFrom(cls)) {
            ILil(sb, set, "extended node");
        } else if (L1l.class.isAssignableFrom(cls)) {
            ILil(sb, set, "node");
        }
        if (freemarker.template.I11L.class.isAssignableFrom(cls)) {
            ILil(sb, set, "directive");
        } else if (InterfaceC1031.class.isAssignableFrom(cls)) {
            ILil(sb, set, "transform");
        }
        if (InterfaceC3345ill.class.isAssignableFrom(cls)) {
            ILil(sb, set, "sequence");
        } else if (iIi1.class.isAssignableFrom(cls)) {
            if (iIlLiL.class.isAssignableFrom(cls)) {
                str = "extended_collection";
            } else {
                str = "collection";
            }
            ILil(sb, set, str);
        } else if (InterfaceC1030.class.isAssignableFrom(cls)) {
            ILil(sb, set, "iterator");
        }
        if (InterfaceC3346lIII.class.isAssignableFrom(cls)) {
            ILil(sb, set, TJAdUnitConstants.String.METHOD);
        }
        if (Environment.Namespace.class.isAssignableFrom(cls)) {
            ILil(sb, set, "namespace");
        } else if (freemarker.template.LlLLL.class.isAssignableFrom(cls)) {
            ILil(sb, set, "extended_hash");
        } else if (freemarker.template.l.class.isAssignableFrom(cls)) {
            ILil(sb, set, "hash");
        }
        if (freemarker.template.IIi.class.isAssignableFrom(cls)) {
            ILil(sb, set, "number");
        }
        if (freemarker.template.I11li1.class.isAssignableFrom(cls)) {
            ILil(sb, set, "date_or_time_or_datetime");
        }
        if (freemarker.template.lIlii.class.isAssignableFrom(cls)) {
            ILil(sb, set, TypedValues.Custom.S_BOOLEAN);
        }
        if (LIll.class.isAssignableFrom(cls)) {
            ILil(sb, set, "string");
        }
        if (LL1L11.class.isAssignableFrom(cls)) {
            ILil(sb, set, "markup_output");
        }
        if (sb.length() == length) {
            ILil(sb, set, "misc_template_model");
        }
    }

    public static void ILil(StringBuilder sb, Set set, String str) {
        if (!set.contains(str)) {
            if (sb.length() != 0) {
                sb.append("+");
            }
            sb.append(str);
            set.add(str);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Class m13070IL(String str) {
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                return Class.forName(str, true, contextClassLoader);
            }
        } catch (ClassNotFoundException | SecurityException unused) {
        }
        return Class.forName(str);
    }
}
