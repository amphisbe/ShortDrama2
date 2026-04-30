package iL;

import java.io.PrintStream;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static IL f30073I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String[] f30074IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static int f30075ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static String f30076Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean f15325IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Map f15326lLi1LL;

    public static class IL1Iii implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f30077IL1Iii;

        public IL1Iii(String str) {
            this.f30077IL1Iii = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f30077IL1Iii, null);
        }
    }

    public static IL IL1Iii(int i) {
        if (i != -1) {
            return ILil(i);
        }
        int i2 = 5;
        int i3 = 5;
        while (i3 >= -1) {
            if (Lil(i3)) {
                if (i3 == 3 && m10237Ll1()) {
                    i3 = i2;
                }
                try {
                    return ILil(i3);
                } catch (ClassNotFoundException unused) {
                    continue;
                } catch (Throwable th) {
                    iIlLiL("Unexpected error when initializing logging for \"" + m10238L11I(i3) + "\".", th);
                }
            }
            i3--;
        }
        m10240lL("Auto detecton couldn't set up any logger libraries; FreeMarker logging suppressed.");
        return new IiL();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m10236IiL(int i) {
        if (i == -1 || i == 0) {
            return null;
        }
        return f30074IL1Iii[(i - 1) * 2];
    }

    public static boolean Lil(int i) {
        return (i == -1 || i == 0 || i == 5 || i == 4) ? false : true;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m10237Ll1() {
        try {
            Class.forName(m10236IiL(3));
            Class.forName(m10236IiL(5));
            try {
                Class.forName("org.apache.log4j.FileAppender");
                return false;
            } catch (ClassNotFoundException unused) {
                int i = iILLL1.f30079IL1Iii;
                return ((Boolean) iILLL1.class.getMethod("test", null).invoke(null, null)).booleanValue();
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m10238L11I(int i) {
        return i == -1 ? "auto" : i == 0 ? "none" : f30074IL1Iii[((i - 1) * 2) + 1];
    }

    public static void iIlLiL(String str, Throwable th) {
        I11li1(true, str, th);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m10240lL(String str) {
        I11li1(false, str, null);
    }

    public abstract void I1I(String str);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract void mo10241ILl(String str, Throwable th);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract void mo10242IL(String str, Throwable th);

    public abstract boolean LlLI1();

    public abstract boolean iIi1();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo10243iILLL1(String str, Throwable th);

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public abstract void mo10244lIiI(String str);

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public abstract boolean mo10245lIlii();

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract boolean mo10246llL1ii();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract void mo10247lLi1LL(String str);

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public abstract void mo10248l(String str);

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public abstract void mo102491(String str, Throwable th);

    static {
        String[] strArr = {null, "JUL", "org.apache.log.Logger", "Avalon", "org.apache.log4j.Logger", "Log4j", "org.apache.commons.logging.Log", "CommonsLogging", "org.slf4j.Logger", "SLF4J"};
        f30074IL1Iii = strArr;
        if (strArr.length / 2 != 5) {
            throw new AssertionError();
        }
        f30076Ilil = "";
        f15326lLi1LL = new HashMap();
    }

    public static synchronized void I11L(int i) {
        f30073I1I = IL1Iii(i);
        f30075ILil = i;
    }

    public static void I11li1(boolean z, String str, Throwable th) {
        boolean z2;
        boolean z3;
        synchronized (I1I.class) {
            try {
                IL il2 = f30073I1I;
                z2 = false;
                z3 = (il2 == null || (il2 instanceof IiL)) ? false : true;
            } finally {
            }
        }
        if (z3) {
            try {
                I1I i1iM10239il = m10239il("freemarker.logger");
                if (z) {
                    i1iM10239il.mo10247lLi1LL(str);
                } else {
                    i1iM10239il.mo10248l(str);
                }
                z2 = z3;
            } catch (Throwable unused) {
            }
        } else {
            z2 = z3;
        }
        if (z2) {
            return;
        }
        PrintStream printStream = System.err;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "ERROR" : "WARN");
        sb.append(" ");
        sb.append(IL.class.getName());
        sb.append(": ");
        sb.append(str);
        printStream.println(sb.toString());
        if (th != null) {
            System.err.println("\tException: " + llliI(th));
            while (th.getCause() != null) {
                th = th.getCause();
                System.err.println("\tCaused by: " + llliI(th));
            }
        }
    }

    public static String ILL(String str) {
        try {
            return (String) AccessController.doPrivileged(new IL1Iii(str));
        } catch (AccessControlException unused) {
            m10240lL("Insufficient permissions to read system property \"" + str + "\".");
            return null;
        } catch (Throwable th) {
            iIlLiL("Failed to read system property \"" + str + "\".", th);
            return null;
        }
    }

    public static void Ilil(boolean z) {
        RuntimeException runtimeException;
        if (f30073I1I != null) {
            return;
        }
        synchronized (I1I.class) {
            try {
                if (f30073I1I != null) {
                    return;
                }
                String strILL = ILL("org.freemarker.loggerLibrary");
                int i = -1;
                int i2 = 1;
                if (strILL != null) {
                    strILL = strILL.trim();
                    int i3 = -1;
                    boolean z2 = false;
                    do {
                        if (strILL.equalsIgnoreCase(m10238L11I(i3))) {
                            z2 = true;
                        } else {
                            i3++;
                        }
                        if (i3 > 5) {
                            break;
                        }
                    } while (!z2);
                    if (!z2) {
                        m10240lL("Ignored invalid \"org.freemarker.loggerLibrary\" system property value: \"" + strILL + "\"");
                        if (z) {
                            return;
                        }
                    }
                    if (z2) {
                        i = i3;
                    }
                } else if (z) {
                    return;
                }
                try {
                    I11L(i);
                    if (strILL != null) {
                        f15325IL = true;
                    }
                } finally {
                    if (i2 != 0) {
                        try {
                        } catch (ClassNotFoundException e) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String llliI(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.toString();
        } catch (Throwable unused) {
            return obj.getClass().getName();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static I1I m10239il(String str) {
        I1I i1iIL1Iii;
        if (f30076Ilil.length() != 0) {
            str = f30076Ilil + str;
        }
        Map map = f15326lLi1LL;
        synchronized (map) {
            try {
                i1iIL1Iii = (I1I) map.get(str);
                if (i1iIL1Iii == null) {
                    Ilil(false);
                    i1iIL1Iii = f30073I1I.IL1Iii(str);
                    map.put(str, i1iIL1Iii);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i1iIL1Iii;
    }

    public static IL ILil(int i) throws ClassNotFoundException {
        String strM10236IiL = m10236IiL(i);
        if (strM10236IiL != null) {
            Class.forName(strM10236IiL);
            String strM10238L11I = m10238L11I(i);
            try {
                return (IL) Class.forName("freemarker.log._" + strM10238L11I + "LoggerFactory").newInstance();
            } catch (Exception e) {
                throw new RuntimeException("Unexpected error when creating logger factory for \"" + strM10238L11I + "\".", e);
            }
        }
        if (i == 1) {
            return new lLi1LL();
        }
        if (i == 0) {
            return new IiL();
        }
        throw new RuntimeException("Bug");
    }
}
