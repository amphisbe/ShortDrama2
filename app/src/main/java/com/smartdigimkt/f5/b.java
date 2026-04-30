package com.smartdigimkt.f5;

import com.smartdigimkt.i7.a;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class b {
    public static final String b = "b";
    private Map<String, c> a;

    /* JADX INFO: renamed from: com.smartdigimkt.f5.b$b, reason: collision with other inner class name */
    public static class C0749b {
        private static final b a = new b();

        private C0749b() {
        }
    }

    public static abstract class c implements Serializable {
        private Map<String, Object> a;
        private int b;
        private volatile boolean c = false;

        public class a implements a.InterfaceC0776a {
            final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // com.smartdigimkt.i7.a.InterfaceC0776a
            public void a(String str) {
                if (!this.a.equals(str) || c.this.c) {
                    return;
                }
                c.this.a(3);
                c.this.c();
            }
        }

        public c() {
        }

        public abstract void a(j jVar);

        public abstract void a(com.smartdigimkt.v3.h hVar);

        public abstract void a(boolean z);

        public int b() {
            return this.b;
        }

        public abstract void b(j jVar);

        public abstract void d();

        public abstract void e();

        public abstract void f();

        public void a(int i) {
            this.b = i;
        }

        public void c() {
            if (this.c) {
                return;
            }
            this.c = true;
            Map<String, Object> map = this.a;
            if (map != null) {
                map.put("close_scene", Integer.valueOf(this.b));
            }
        }

        public c(Map<String, Object> map, String str) {
            this.a = map;
            com.smartdigimkt.i7.a.a().a(str, new a(str));
        }
    }

    public static b a() {
        return C0749b.a;
    }

    private b() {
        this.a = new HashMap(2);
    }

    public void a(String str, c cVar) {
        this.a.put(str, cVar);
    }

    public void b(String str) {
        this.a.remove(str);
    }

    public c a(String str) {
        return this.a.get(str);
    }
}
