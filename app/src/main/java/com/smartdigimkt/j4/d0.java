package com.smartdigimkt.j4;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.s;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.n4.h;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class d0 extends com.smartdigimkt.j4.c {
    public static final int n0 = 3;
    private final com.smartdigimkt.n4.k g0;
    private final h.a h0;
    private final com.smartdigimkt.w3.m i0;
    private final long j0;
    private final int k0;
    private final boolean l0;
    private final com.smartdigimkt.w3.e0 m0;

    @Deprecated
    public interface b {
        void a(int i, IOException iOException);
    }

    public static final class c extends k {
        private final b a;
        private final int b;

        @Override // com.smartdigimkt.j4.k, com.smartdigimkt.j4.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            this.a.a(this.b, iOException);
        }

        public c(b bVar, int i) {
            this.a = (b) com.smartdigimkt.p4.a.a(bVar);
            this.b = i;
        }
    }

    @Override // com.smartdigimkt.j4.c
    public void a(com.smartdigimkt.w3.h hVar, boolean z) {
        a(this.m0, (Object) null);
    }

    @Override // com.smartdigimkt.j4.s
    public void b() throws IOException {
    }

    @Override // com.smartdigimkt.j4.c
    public void g() {
    }

    public static final class d {
        private final h.a a;
        private int b = 3;
        private boolean c;
        private boolean d;

        @Nullable
        private Object e;

        public d a(Object obj) {
            com.smartdigimkt.p4.a.b(!this.d);
            this.e = obj;
            return this;
        }

        public d(h.a aVar) {
            this.a = (h.a) com.smartdigimkt.p4.a.a(aVar);
        }

        public d a(int i) {
            com.smartdigimkt.p4.a.b(!this.d);
            this.b = i;
            return this;
        }

        public d a(boolean z) {
            com.smartdigimkt.p4.a.b(!this.d);
            this.c = z;
            return this;
        }

        public d0 a(Uri uri, com.smartdigimkt.w3.m mVar, long j) {
            this.d = true;
            return new d0(uri, this.a, mVar, j, this.b, this.c, this.e);
        }

        @Deprecated
        public d0 a(Uri uri, com.smartdigimkt.w3.m mVar, long j, @Nullable Handler handler, @Nullable t tVar) {
            d0 d0VarA = a(uri, mVar, j);
            if (handler != null && tVar != null) {
                d0VarA.a(handler, tVar);
            }
            return d0VarA;
        }
    }

    @Deprecated
    public d0(Uri uri, h.a aVar, com.smartdigimkt.w3.m mVar, long j) {
        this(uri, aVar, mVar, j, 3);
    }

    @Override // com.smartdigimkt.j4.s
    public r a(s.a aVar, com.smartdigimkt.n4.b bVar) {
        com.smartdigimkt.p4.a.a(aVar.a == 0);
        return new c0(this.g0, this.h0, this.i0, this.j0, this.k0, a(aVar), this.l0);
    }

    @Deprecated
    public d0(Uri uri, h.a aVar, com.smartdigimkt.w3.m mVar, long j, int i) {
        this(uri, aVar, mVar, j, i, false, null);
    }

    @Deprecated
    public d0(Uri uri, h.a aVar, com.smartdigimkt.w3.m mVar, long j, int i, Handler handler, b bVar, int i2, boolean z) {
        this(uri, aVar, mVar, j, i, z, null);
        if (handler == null || bVar == null) {
            return;
        }
        a(handler, new c(bVar, i2));
    }

    @Override // com.smartdigimkt.j4.s
    public void a(r rVar) {
        ((c0) rVar).a();
    }

    private d0(Uri uri, h.a aVar, com.smartdigimkt.w3.m mVar, long j, int i, boolean z, @Nullable Object obj) {
        this.h0 = aVar;
        this.i0 = mVar;
        this.j0 = j;
        this.k0 = i;
        this.l0 = z;
        this.g0 = new com.smartdigimkt.n4.k(uri);
        this.m0 = new b0(j, true, false, obj);
    }
}
