package com.smartdigimkt.l;

import com.smartdigimkt.l.b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c {
    private static a a;

    public interface a {
        boolean a(b.a aVar);
    }

    public static abstract class b {

        public static class a extends Throwable {
            private static final long d = 1;
            private Class<?> a;
            private String b;
            private String c;

            public a(String str) {
                super(str);
            }

            public Class<?> b() {
                return this.a;
            }

            public void c(String str) {
                this.c = str;
            }

            public a(Exception exc) {
                super(exc);
            }

            public void a(Class<?> cls) {
                this.a = cls;
            }

            public void b(String str) {
                this.b = str;
            }

            public String c() {
                return this.b;
            }

            public String d() {
                return this.c;
            }

            @Override // java.lang.Throwable
            public String toString() {
                if (getCause() != null) {
                    return getClass().getName() + ": " + getCause();
                }
                return super.toString();
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.l.c$c, reason: collision with other inner class name */
    public static class C0793c<C> {
        protected Class<C> a;

        public e<C, Object> a(String str) throws b.a {
            return new e<>(this.a, str, 0);
        }

        public e<C, Object> b(String str) throws b.a {
            return new e<>(this.a, str, 8);
        }

        public f a(String str, Class<?>... clsArr) throws b.a {
            return new f(this.a, str, clsArr, 0);
        }

        public f b(String str, Class<?>... clsArr) throws b.a {
            return new f(this.a, str, clsArr, 8);
        }

        public C0793c(Class<C> cls) {
            this.a = cls;
        }

        public d a(Class<?>... clsArr) throws b.a {
            return new d(this.a, clsArr);
        }

        public Class<C> a() {
            return this.a;
        }
    }

    public static class d {
        protected Constructor<?> a;

        public Object a(Object... objArr) throws IllegalArgumentException {
            this.a.setAccessible(true);
            try {
                return this.a.newInstance(objArr);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public d(Class<?> cls, Class<?>[] clsArr) throws b.a {
            if (cls != null) {
                try {
                    this.a = cls.getDeclaredConstructor(clsArr);
                } catch (NoSuchMethodException e) {
                    b.a aVar = new b.a(e);
                    aVar.a(cls);
                    c.b(aVar);
                }
            }
        }
    }

    public static class e<C, T> {
        private Object a;
        private final Field b;

        /* JADX WARN: Multi-variable type inference failed */
        public <T2> e<C, T2> a(Class<?> cls) throws b.a {
            Field field = this.b;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                c.b(new b.a(new ClassCastException(this.b + " is not of type " + cls)));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <T2> e<C, T2> b(Class<T2> cls) throws b.a {
            Field field = this.b;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                c.b(new b.a(new ClassCastException(this.b + " is not of type " + cls)));
            }
            return this;
        }

        public e(Class<C> cls, String str, int i) throws b.a {
            Field declaredField = null;
            if (cls == null) {
                this.b = null;
                return;
            }
            try {
                try {
                    this.a = null;
                    declaredField = cls.getDeclaredField(str);
                    if (i > 0 && (declaredField.getModifiers() & i) != i) {
                        c.b(new b.a(declaredField + " does not match modifiers: " + i));
                    }
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    b.a aVar = new b.a(e);
                    aVar.a(cls);
                    aVar.b(str);
                    c.b(aVar);
                }
                this.b = declaredField;
            } catch (Throwable th) {
                this.b = declaredField;
                throw th;
            }
        }

        public e<C, T> a(String str) throws b.a {
            try {
                return (e<C, T>) b(Class.forName(str));
            } catch (ClassNotFoundException e) {
                c.b(new b.a(e));
                return this;
            }
        }

        public void b(Object obj) {
            try {
                this.b.set(this.a, obj);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        public T a() {
            try {
                return (T) this.b.get(this.a);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return null;
            }
        }

        public Field b() {
            return this.b;
        }

        public void a(b.AbstractC0792b<?> abstractC0792b) {
            T tA = a();
            if (tA != null) {
                b(com.smartdigimkt.l.b.a(tA, abstractC0792b, tA.getClass().getInterfaces()));
                return;
            }
            throw new IllegalStateException("Cannot mapping null");
        }

        public e<C, T> a(C c) {
            this.a = c;
            return this;
        }
    }

    public static class f {
        protected final Method a;

        public Object a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            Method method = this.a;
            if (method == null) {
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Throwable unused) {
                return null;
            }
        }

        public f(Class<?> cls, String str, Class<?>[] clsArr, int i) throws b.a {
            Method declaredMethod = null;
            if (cls == null) {
                return;
            }
            while (cls != Object.class && cls != null) {
                try {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e) {
                    if (com.smartdigimkt.b.b.a && cls.getSuperclass() == Object.class) {
                        e.printStackTrace();
                    }
                    cls = cls.getSuperclass();
                } catch (SecurityException e2) {
                    try {
                        if (com.smartdigimkt.b.b.a && cls.getSuperclass() == Object.class) {
                            e2.printStackTrace();
                        }
                        cls = cls.getSuperclass();
                    } catch (Exception e3) {
                        b.a aVar = new b.a(e3);
                        aVar.a(cls);
                        aVar.c(str);
                        c.b(aVar);
                        return;
                    } finally {
                        this.a = declaredMethod;
                    }
                }
            }
            if (declaredMethod != null) {
                if (i > 0 && (declaredMethod.getModifiers() & i) != i) {
                    c.b(new b.a(declaredMethod + " does not match modifiers: " + i));
                }
                declaredMethod.setAccessible(true);
            }
        }

        public Method a() {
            return this.a;
        }
    }

    public static <T> C0793c<T> a(Class<T> cls) {
        return new C0793c<>(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b.a aVar) throws b.a {
        a aVar2 = a;
        if (aVar2 == null || !aVar2.a(aVar)) {
            throw aVar;
        }
    }

    private c() {
    }

    public static <T> C0793c<T> a(String str) throws b.a {
        try {
            return new C0793c<>(Class.forName(str));
        } catch (ClassNotFoundException e2) {
            b(new b.a(e2));
            return new C0793c<>(null);
        }
    }

    public static <T> C0793c<T> a(ClassLoader classLoader, String str) throws b.a {
        try {
            return new C0793c<>(classLoader.loadClass(str));
        } catch (Exception e2) {
            b(new b.a(e2));
            return new C0793c<>(null);
        }
    }

    public static void a(a aVar) {
        a = aVar;
    }
}
