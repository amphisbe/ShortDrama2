package com.smartdigimkt.l0;

import com.smartdigimkt.h0.j;
import com.smartdigimkt.h0.k;
import com.smartdigimkt.h0.l;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class b {
    private k a;
    private int b;
    private LinkedList<C0794b> c = new LinkedList<>();

    /* JADX INFO: renamed from: com.smartdigimkt.l0.b$b, reason: collision with other inner class name */
    public class C0794b {
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
        public static final int k = 4;
        private String a;
        private File b;
        private com.smartdigimkt.h0.e<Void> c;
        private com.smartdigimkt.l0.a d;
        private int e;

        /* JADX INFO: renamed from: com.smartdigimkt.l0.b$b$a */
        public class a extends com.smartdigimkt.h0.f<Void> {
            boolean e;

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void a() {
                if (this.e) {
                    return;
                }
                C0794b.this.e = 3;
                C0794b.this.c.a();
                C0794b c0794b = C0794b.this;
                b.this.a(c0794b);
            }

            public a() {
            }

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void b() {
                C0794b.this.c.b();
            }

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void d() {
                C0794b.this.c.d();
                this.e = true;
            }

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void a(l lVar) {
                if (this.e) {
                    return;
                }
                C0794b.this.c.a(lVar);
            }

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void a(com.smartdigimkt.i0.a aVar) {
                if (this.e) {
                    return;
                }
                C0794b.this.c.a(aVar);
            }

            @Override // com.smartdigimkt.h0.f, com.smartdigimkt.h0.e
            public void a(long j, long j2) {
                C0794b.this.c.a(j, j2);
            }
        }

        private C0794b(b bVar, String str, String str2, com.smartdigimkt.h0.e<Void> eVar) {
            this(new File(str), str2, eVar);
        }

        public boolean b() {
            int i2 = this.e;
            if (i2 == 4 || i2 == 3) {
                return false;
            }
            if (i2 == 1) {
                this.d.a();
            }
            this.e = 4;
            b.this.a(this);
            return true;
        }

        public int c() {
            return this.e;
        }

        public boolean d() {
            return this.e == 1;
        }

        public boolean e() {
            int i2 = this.e;
            if (i2 == 0) {
                this.e = 2;
                b.this.b();
                return true;
            }
            if (i2 != 1) {
                return false;
            }
            this.d.a();
            this.e = 2;
            b.this.b();
            return true;
        }

        public boolean f() {
            if (this.e != 2) {
                return false;
            }
            this.e = 0;
            b.this.b();
            return true;
        }

        private C0794b(File file, String str, com.smartdigimkt.h0.e<Void> eVar) {
            this.b = file;
            this.c = eVar;
            this.a = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            if (this.e != 0) {
                return false;
            }
            com.smartdigimkt.l0.a aVarA = b.this.a(this.b, this.a);
            this.d = aVarA;
            aVarA.a((com.smartdigimkt.h0.e) new a());
            this.e = 1;
            b.this.a.a((j) this.d);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (this) {
            try {
                Iterator<C0794b> it = this.c.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().d()) {
                        i++;
                    }
                }
                if (i >= this.b) {
                    return;
                }
                Iterator<C0794b> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    if (it2.next().a() && (i = i + 1) == this.b) {
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(k kVar, int i) {
        this.a = kVar;
        this.b = i;
    }

    public C0794b a(File file, String str, com.smartdigimkt.h0.e<Void> eVar) {
        C0794b c0794b = new C0794b(file, str, eVar);
        synchronized (this) {
            this.c.add(c0794b);
        }
        b();
        return c0794b;
    }

    public C0794b a(String str, String str2, com.smartdigimkt.h0.e<Void> eVar) {
        return a(new File(str), str2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C0794b c0794b) {
        synchronized (this) {
            this.c.remove(c0794b);
        }
        b();
    }

    public void a() {
        synchronized (this) {
            while (!this.c.isEmpty()) {
                try {
                    this.c.get(0).b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public com.smartdigimkt.l0.a a(File file, String str) {
        return new com.smartdigimkt.l0.a(file, str);
    }
}
