package com.smartdigimkt.l;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b {

    public interface a {
    }

    /* JADX INFO: renamed from: com.smartdigimkt.l.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0792b<T> implements InvocationHandler {
        private T a;

        public T a() {
            return this.a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return method.invoke(a(), objArr);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
                return null;
            } catch (InvocationTargetException e3) {
                throw e3.getTargetException();
            }
        }

        public void a(T t) {
            this.a = t;
        }
    }

    public static <T> T a(Object obj, Class<T> cls, AbstractC0792b<T> abstractC0792b) throws IllegalArgumentException {
        abstractC0792b.a(obj);
        return (T) Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{cls, a.class}, abstractC0792b);
    }

    private b() {
    }

    public static <T> T a(Object obj, AbstractC0792b<T> abstractC0792b, Class<?>... clsArr) throws IllegalArgumentException {
        abstractC0792b.a(obj);
        return (T) Proxy.newProxyInstance(b.class.getClassLoader(), clsArr, abstractC0792b);
    }
}
