package com.smartdigimkt.n4;

import android.text.TextUtils;
import com.smartdigimkt.n4.h;
import com.smartdigimkt.p4.f0;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public interface s extends h {
    public static final com.smartdigimkt.p4.u<String> a = new a();

    public class a implements com.smartdigimkt.p4.u<String> {
        @Override // com.smartdigimkt.p4.u
        public boolean a(String str) {
            String strK = f0.k(str);
            if (TextUtils.isEmpty(strK)) {
                return false;
            }
            return ((strK.contains("text") && !strK.contains("text/vtt")) || strK.contains("html") || strK.contains("xml")) ? false : true;
        }
    }

    public static abstract class b implements c {
        private final g a = new g();

        public abstract s a(g gVar);

        @Override // com.smartdigimkt.n4.s.c, com.smartdigimkt.n4.h.a
        public final s a() {
            return a(this.a);
        }

        @Override // com.smartdigimkt.n4.s.c
        @Deprecated
        public final void b() {
            this.a.a();
        }

        @Override // com.smartdigimkt.n4.s.c
        public final g c() {
            return this.a;
        }

        @Override // com.smartdigimkt.n4.s.c
        @Deprecated
        public final void a(String str, String str2) {
            this.a.a(str, str2);
        }

        @Override // com.smartdigimkt.n4.s.c
        @Deprecated
        public final void a(String str) {
            this.a.a(str);
        }
    }

    public interface c extends h.a {
        @Override // com.smartdigimkt.n4.h.a
        /* bridge */ /* synthetic */ h a();

        @Override // com.smartdigimkt.n4.h.a
        s a();

        @Deprecated
        void a(String str);

        @Deprecated
        void a(String str, String str2);

        @Deprecated
        void b();

        g c();
    }

    public static final class e extends d {
        public final String f;

        public e(String str, k kVar) {
            super("Invalid content type: " + str, kVar, 1);
            this.f = str;
        }
    }

    public static final class f extends d {
        public final int f;
        public final Map<String, List<String>> g;

        public f(int i, Map<String, List<String>> map, k kVar) {
            super("Response code: " + i, kVar, 1);
            this.f = i;
            this.g = map;
        }
    }

    @Override // com.smartdigimkt.n4.h
    int a(byte[] bArr, int i, int i2) throws d;

    @Override // com.smartdigimkt.n4.h
    long a(k kVar) throws d;

    Map<String, List<String>> a();

    void a(String str);

    void a(String str, String str2);

    void b();

    @Override // com.smartdigimkt.n4.h
    void close() throws d;

    public static final class g {
        private final Map<String, String> a = new HashMap();
        private Map<String, String> b;

        public synchronized void a(String str, String str2) {
            this.b = null;
            this.a.put(str, str2);
        }

        public synchronized void b(Map<String, String> map) {
            this.b = null;
            this.a.putAll(map);
        }

        public synchronized void a(Map<String, String> map) {
            this.b = null;
            this.a.clear();
            this.a.putAll(map);
        }

        public synchronized Map<String, String> b() {
            try {
                if (this.b == null) {
                    this.b = Collections.unmodifiableMap(new HashMap(this.a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.b;
        }

        public synchronized void a(String str) {
            this.b = null;
            this.a.remove(str);
        }

        public synchronized void a() {
            this.b = null;
            this.a.clear();
        }
    }

    public static class d extends IOException {
        public static final int c = 1;
        public static final int d = 2;
        public static final int e = 3;
        public final int a;
        public final k b;

        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public d(k kVar, int i) {
            this.b = kVar;
            this.a = i;
        }

        public d(String str, k kVar, int i) {
            super(str);
            this.b = kVar;
            this.a = i;
        }

        public d(IOException iOException, k kVar, int i) {
            super(iOException);
            this.b = kVar;
            this.a = i;
        }

        public d(String str, IOException iOException, k kVar, int i) {
            super(str, iOException);
            this.b = kVar;
            this.a = i;
        }
    }
}
