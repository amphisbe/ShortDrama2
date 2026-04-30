package com.smartdigimkt.l6;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    private static InterfaceC0798a a;

    /* JADX INFO: renamed from: com.smartdigimkt.l6.a$a, reason: collision with other inner class name */
    public interface InterfaceC0798a {
        boolean a(b.C0799a c0799a);
    }

    public static abstract class b {

        /* JADX INFO: renamed from: com.smartdigimkt.l6.a$b$a, reason: collision with other inner class name */
        public static class C0799a extends Throwable {
            private static final long d = 1;
            private Class<?> a;
            private String b;
            private String c;

            public C0799a(String str) {
                super(str);
            }

            public Class<?> b() {
                return this.a;
            }

            public void c(String str) {
                this.c = str;
            }

            public C0799a(Exception exc) {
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

    public static class c<C> {
        protected Class<C> a;

        public e<C, Object> a(String str) throws b.C0799a {
            return new e<>(this.a, str, 0);
        }

        public e<C, Object> b(String str) throws b.C0799a {
            return new e<>(this.a, str, 8);
        }

        public f a(String str, Class<?>... clsArr) throws b.C0799a {
            return new f(this.a, str, clsArr, 0);
        }

        public f b(String str, Class<?>... clsArr) throws b.C0799a {
            return new f(this.a, str, clsArr, 8);
        }

        public c(Class<C> cls) {
            this.a = cls;
        }

        public d a(Class<?>... clsArr) throws b.C0799a {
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

        public d(Class<?> cls, Class<?>[] clsArr) throws b.C0799a {
            if (cls != null) {
                try {
                    this.a = cls.getDeclaredConstructor(clsArr);
                } catch (NoSuchMethodException e) {
                    b.C0799a c0799a = new b.C0799a(e);
                    c0799a.a(cls);
                    a.b(c0799a);
                }
            }
        }
    }

    public static class e<C, T> {
        private Object a;
        private final Field b;

        /* JADX WARN: Multi-variable type inference failed */
        public <T2> e<C, T2> a(Class<?> cls) throws b.C0799a {
            Field field = this.b;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                a.b(new b.C0799a(new ClassCastException(this.b + " is not of type " + cls)));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <T2> e<C, T2> b(Class<T2> cls) throws b.C0799a {
            Field field = this.b;
            if (field != null && !cls.isAssignableFrom(field.getType())) {
                a.b(new b.C0799a(new ClassCastException(this.b + " is not of type " + cls)));
            }
            return this;
        }

        public e(Class<C> cls, String str, int i) throws b.C0799a {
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
                        a.b(new b.C0799a(declaredField + " does not match modifiers: " + i));
                    }
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    b.C0799a c0799a = new b.C0799a(e);
                    c0799a.a(cls);
                    c0799a.b(str);
                    a.b(c0799a);
                }
                this.b = declaredField;
            } catch (Throwable th) {
                this.b = declaredField;
                throw th;
            }
        }

        public e<C, T> a(String str) throws b.C0799a {
            try {
                return (e<C, T>) b(Class.forName(str));
            } catch (ClassNotFoundException e) {
                a.b(new b.C0799a(e));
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
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        public f(Class<?> cls, String str, Class<?>[] clsArr, int i) throws b.C0799a {
            Method declaredMethod = null;
            if (cls == null) {
                return;
            }
            while (cls != Object.class && cls != null) {
                try {
                    try {
                        declaredMethod = cls.getDeclaredMethod(str, clsArr);
                        break;
                    } catch (Exception e) {
                        b.C0799a c0799a = new b.C0799a(e);
                        c0799a.a(cls);
                        c0799a.c(str);
                        a.b(c0799a);
                        return;
                    } finally {
                        this.a = declaredMethod;
                    }
                } catch (NoSuchMethodException | SecurityException unused) {
                    cls = cls.getSuperclass();
                }
            }
            if (declaredMethod != null) {
                if (i > 0 && (declaredMethod.getModifiers() & i) != i) {
                    a.b(new b.C0799a(declaredMethod + " does not match modifiers: " + i));
                }
                declaredMethod.setAccessible(true);
            }
        }

        public Method a() {
            return this.a;
        }
    }

    public static <T> c<T> a(Class<T> cls) {
        return new c<>(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b.C0799a c0799a) throws b.C0799a {
        InterfaceC0798a interfaceC0798a = a;
        if (interfaceC0798a == null || !interfaceC0798a.a(c0799a)) {
            throw c0799a;
        }
    }

    private a() {
    }

    public static <T> c<T> a(String str) throws b.C0799a {
        try {
            return new c<>(Class.forName(str));
        } catch (ClassNotFoundException e2) {
            b(new b.C0799a(e2));
            return new c<>(null);
        }
    }

    public static <T> c<T> a(ClassLoader classLoader, String str) throws b.C0799a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e2) {
            b(new b.C0799a(e2));
            return new c<>(null);
        }
    }

    public static void a(InterfaceC0798a interfaceC0798a) {
        a = interfaceC0798a;
    }
}
