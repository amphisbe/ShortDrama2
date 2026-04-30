package com.smartdigimkt.h0;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class j<T> implements Comparable<j<T>> {
    private static final String k = "j";
    private final int a;
    private final String b;
    protected ConcurrentHashMap<String, String> c;
    private final boolean d;
    protected e<T> e;
    private Integer f;
    private k g;
    private boolean h;
    private m i;
    private Object j;

    public interface a {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int g = 6;
        public static final int h = 7;
    }

    public class b {
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;

        public b() {
        }
    }

    public j(int i, String str, e<T> eVar) {
        this.c = new ConcurrentHashMap<>();
        this.h = false;
        this.b = str;
        this.a = i;
        this.e = eVar;
        this.d = false;
        a((m) new com.smartdigimkt.h0.b());
    }

    public abstract l<T> a(com.smartdigimkt.n0.c cVar);

    public void a(OutputStream outputStream) {
    }

    public com.smartdigimkt.i0.a b(com.smartdigimkt.i0.a aVar) {
        return aVar;
    }

    public byte[] g() {
        return null;
    }

    public int j() {
        return 2;
    }

    public void a(e<T> eVar) {
        this.e = eVar;
    }

    public final void b(String str) {
        this.c.remove(str);
    }

    public void c() {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.a();
        }
    }

    public void d() {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.e();
        }
    }

    public void e() {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.b();
        }
    }

    public void f() {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.c();
        }
    }

    public Map<String, String> h() {
        return this.c;
    }

    public int i() {
        return this.a;
    }

    public m k() {
        return this.i;
    }

    public final int l() {
        Integer num = this.f;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    public Object m() {
        return this.j;
    }

    public final int n() {
        return this.i.g();
    }

    public String o() {
        return this.b;
    }

    public boolean p() {
        return this.h;
    }

    public void q() {
        a("Charset", "UTF-8");
        if (this.d) {
            a(RtspHeaders.CONNECTION, "keep-alive");
        } else {
            a(RtspHeaders.CONNECTION, "close");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h ? "[X] " : "[ ] ");
        sb.append(o());
        sb.append(" ");
        sb.append(j());
        sb.append(" ");
        sb.append(this.f);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j<?> a(Object obj) {
        this.j = obj;
        return this;
    }

    public void b() {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j<?> a(m mVar) {
        this.i = mVar;
        return this;
    }

    public void a(String str) {
        k kVar = this.g;
        if (kVar != null) {
            kVar.b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j<?> a(k kVar) {
        this.g = kVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j<?> a(int i) {
        this.f = Integer.valueOf(i);
        return this;
    }

    public j(int i, String str, e<T> eVar, boolean z) {
        this.c = new ConcurrentHashMap<>();
        this.h = false;
        this.b = str;
        this.a = i;
        this.e = eVar;
        this.d = z;
        a((m) new com.smartdigimkt.h0.b());
    }

    public void a() {
        this.h = true;
    }

    public final void a(String str, String str2) {
        b(str);
        this.c.put(str, str2);
    }

    public final void a(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public byte[] a(com.smartdigimkt.n0.b bVar, c cVar) throws IOException, com.smartdigimkt.i0.a {
        if (bVar.a() != null) {
            return a(bVar);
        }
        return new byte[0];
    }

    public j(int i, String str) {
        this.c = new ConcurrentHashMap<>();
        this.e = null;
        this.h = false;
        this.b = str;
        this.a = i;
        this.d = false;
        a((m) new com.smartdigimkt.h0.b());
    }

    private byte[] a(com.smartdigimkt.n0.b bVar) throws Throwable {
        InputStream inputStreamA;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            inputStreamA = bVar.a();
            try {
                if (com.smartdigimkt.o0.d.b(bVar.b()) && !(inputStreamA instanceof GZIPInputStream)) {
                    inputStreamA = new GZIPInputStream(inputStreamA);
                }
                if (inputStreamA != null) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamA.read(bArr);
                            if (i != -1) {
                                byteArrayOutputStream2.write(bArr, 0, i);
                            } else {
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    inputStreamA.close();
                                    byteArrayOutputStream2.close();
                                    return byteArray;
                                } catch (IOException e) {
                                    e.getMessage();
                                    return byteArray;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        byteArrayOutputStream = byteArrayOutputStream2;
                        th = th;
                        if (inputStreamA != null) {
                            try {
                                inputStreamA.close();
                            } catch (IOException e2) {
                                e2.getMessage();
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } else {
                    throw new com.smartdigimkt.i0.a(7, null);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamA = null;
        }
    }

    public void a(l<T> lVar) {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.a(lVar);
        }
    }

    public void a(com.smartdigimkt.i0.a aVar) {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.a(aVar);
        }
    }

    public void a(long j, long j2) {
        e<T> eVar = this.e;
        if (eVar != null) {
            eVar.a(j, j2);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(j<T> jVar) {
        int iJ = j();
        int iJ2 = jVar.j();
        return iJ == iJ2 ? this.f.intValue() - jVar.f.intValue() : iJ2 - iJ;
    }
}
