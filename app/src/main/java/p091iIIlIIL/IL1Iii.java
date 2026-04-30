package p091iIIlIIL;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: iIIlI丨IL.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1038IL1Iii implements InvocationHandler {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f29946IL1Iii;

        public Object IL1Iii() {
            return this.f29946IL1Iii;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return IL1Iii.m10089IL(method, this.f29946IL1Iii.getClass().getClassLoader()).invoke(this.f29946IL1Iii, objArr);
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            } catch (ReflectiveOperationException e2) {
                throw new RuntimeException("Reflection failed for method " + method, e2);
            }
        }

        public C1038IL1Iii(Object obj) {
            this.f29946IL1Iii = obj;
        }
    }

    public static InvocationHandler I1I(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C1038IL1Iii(obj);
    }

    public static Object IL1Iii(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(IL1Iii.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static Object Ilil(InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return ((C1038IL1Iii) invocationHandler).IL1Iii();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m10090lLi1LL() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    public static boolean ILil(Collection collection, String str) {
        if (!collection.contains(str)) {
            if (m10090lLi1LL()) {
                if (!collection.contains(str + ":dev")) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Method m10089IL(Method method, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }
}
