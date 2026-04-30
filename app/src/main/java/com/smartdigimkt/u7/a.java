package com.smartdigimkt.u7;

import com.smartdigimkt.k8.c;
import com.smartdigimkt.l8.e;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    private final String a;
    private final e b;
    private final Map<String, Object> c;
    private final c.a d;
    private final boolean e;

    public static class b {
        private String a;
        private e b;
        private Map<String, Object> c;
        private c.a d;
        private boolean e;

        public b a(e eVar) {
            this.b = eVar;
            return this;
        }

        public b(String str) {
            this.a = str;
        }

        public b a(Map<String, Object> map) {
            this.c = map;
            return this;
        }

        public b a(c.a aVar) {
            this.d = aVar;
            return this;
        }

        public b a(boolean z) {
            this.e = z;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    private a(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
    }

    public e a() {
        return this.b;
    }

    public c.a b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public Map<String, Object> d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }
}
