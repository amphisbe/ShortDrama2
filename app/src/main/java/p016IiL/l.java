package p016IiL;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: IiL丨丨.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class l {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Method f21447I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Object f21448IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Method f21449ILil;

    public static Method I1I(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method IL1Iii() {
        return I1I("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    public static Object ILil() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Method m439IL(Object obj) {
        try {
            Method methodI1I = I1I("getStackTraceDepth", Throwable.class);
            if (methodI1I == null) {
                return null;
            }
            methodI1I.invoke(obj, new Throwable());
            return methodI1I;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static String Ilil(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    static {
        Method methodIL1Iii;
        Object objILil = ILil();
        f21448IL1Iii = objILil;
        Method methodM439IL = null;
        if (objILil == null) {
            methodIL1Iii = null;
        } else {
            methodIL1Iii = IL1Iii();
        }
        f21449ILil = methodIL1Iii;
        if (objILil != null) {
            methodM439IL = m439IL(objILil);
        }
        f21447I1I = methodM439IL;
    }
}
