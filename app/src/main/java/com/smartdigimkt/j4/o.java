package com.smartdigimkt.j4;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.n;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.k4.c;
import com.smartdigimkt.n4.h;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class o extends com.smartdigimkt.j4.c implements n.e {
    public static final int p0 = 3;
    public static final int q0 = 6;
    public static final int r0 = -1;
    public static final int s0 = 1048576;
    private final Uri g0;
    private final h.a h0;
    private final com.smartdigimkt.b4.h i0;
    private final int j0;
    private final String k0;
    private final int l0;

    @Nullable
    private final Object m0;
    private long n0;
    private boolean o0;

    @Deprecated
    public interface b {
        void a(IOException iOException);
    }

    public static final class c extends k {
        private final b a;

        @Override // com.smartdigimkt.j4.k, com.smartdigimkt.j4.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            this.a.a(iOException);
        }

        public c(b bVar) {
            this.a = (b) com.smartdigimkt.p4.a.a(bVar);
        }
    }

    public static final class d implements c.g {
        private final h.a a;

        @Nullable
        private com.smartdigimkt.b4.h b;

        @Nullable
        private String c;

        @Nullable
        private Object d;
        private int e = -1;
        private int f = 1048576;
        private boolean g;

        public d b(int i) {
            com.smartdigimkt.p4.a.b(!this.g);
            this.e = i;
            return this;
        }

        public d a(com.smartdigimkt.b4.h hVar) {
            com.smartdigimkt.p4.a.b(!this.g);
            this.b = hVar;
            return this;
        }

        public d(h.a aVar) {
            this.a = aVar;
        }

        @Override // com.smartdigimkt.k4.c.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o a(Uri uri) {
            this.g = true;
            if (this.b == null) {
                this.b = new com.smartdigimkt.b4.c();
            }
            return new o(uri, this.a, this.b, this.e, this.c, this.f, this.d);
        }

        public d a(String str) {
            com.smartdigimkt.p4.a.b(!this.g);
            this.c = str;
            return this;
        }

        public d a(Object obj) {
            com.smartdigimkt.p4.a.b(!this.g);
            this.d = obj;
            return this;
        }

        public d a(int i) {
            com.smartdigimkt.p4.a.b(!this.g);
            this.f = i;
            return this;
        }

        @Deprecated
        public o a(Uri uri, @Nullable Handler handler, @Nullable t tVar) {
            o oVarA = a(uri);
            if (handler != null && tVar != null) {
                oVarA.a(handler, tVar);
            }
            return oVarA;
        }

        @Override // com.smartdigimkt.k4.c.g
        public int[] a() {
            return new int[]{3};
        }
    }

    @Override // com.smartdigimkt.j4.c
    public void a(com.smartdigimkt.w3.h hVar, boolean z) {
        b(this.n0, false);
    }

    @Override // com.smartdigimkt.j4.s
    public void b() throws IOException {
    }

    @Override // com.smartdigimkt.j4.c
    public void g() {
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.smartdigimkt.b4.h hVar, Handler handler, b bVar) {
        this(uri, aVar, hVar, handler, bVar, null);
    }

    private void b(long j, boolean z) {
        this.n0 = j;
        this.o0 = z;
        a(new b0(this.n0, this.o0, false, this.m0), (Object) null);
    }

    @Override // com.smartdigimkt.j4.s
    public r a(s.a aVar, com.smartdigimkt.n4.b bVar) {
        com.smartdigimkt.p4.a.a(aVar.a == 0);
        return new n(this.g0, this.h0.a(), this.i0.a(), this.j0, a(aVar), this, bVar, this.k0, this.l0);
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.smartdigimkt.b4.h hVar, Handler handler, b bVar, String str) {
        this(uri, aVar, hVar, -1, handler, bVar, str, 1048576);
    }

    @Deprecated
    public o(Uri uri, h.a aVar, com.smartdigimkt.b4.h hVar, int i, Handler handler, b bVar, String str, int i2) {
        this(uri, aVar, hVar, i, str, i2, null);
        if (bVar == null || handler == null) {
            return;
        }
        a(handler, new c(bVar));
    }

    private o(Uri uri, h.a aVar, com.smartdigimkt.b4.h hVar, int i, @Nullable String str, int i2, @Nullable Object obj) {
        this.g0 = uri;
        this.h0 = aVar;
        this.i0 = hVar;
        this.j0 = i;
        this.k0 = str;
        this.l0 = i2;
        this.n0 = -9223372036854775807L;
        this.m0 = obj;
    }

    @Override // com.smartdigimkt.j4.s
    public void a(r rVar) {
        ((n) rVar).m();
    }

    @Override // com.smartdigimkt.j4.n.e
    public void a(long j, boolean z) {
        if (j == -9223372036854775807L) {
            j = this.n0;
        }
        if (this.n0 == j && this.o0 == z) {
            return;
        }
        b(j, z);
    }
}
