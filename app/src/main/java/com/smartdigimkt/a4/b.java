package com.smartdigimkt.a4;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.a4.c;
import com.smartdigimkt.a4.e;
import com.smartdigimkt.a4.f;
import com.smartdigimkt.a4.i;
import com.smartdigimkt.a4.j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
class b<T extends i> implements f<T> {
    private static final int A = 0;
    private static final int B = 1;
    private static final int C = 60;
    private static final String z = "DefaultDrmSession";
    private final j<T> f;
    private final c<T> g;
    private final e.b h;
    private final int i;
    private final HashMap<String, String> j;
    private final c.a k;
    private final int l;
    final n m;
    final UUID n;
    final b<T>.HandlerC0697b o;
    private int p;
    private int q;
    private HandlerThread r;
    private b<T>.a s;
    private T t;
    private f.a u;
    private byte[] v;
    private byte[] w;
    private Object x;
    private Object y;

    public class a extends Handler {
        public void a(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        public a(Looper looper) {
            super(looper);
        }

        private boolean a(Message message) {
            int i;
            if (message.arg1 != 1 || (i = message.arg2 + 1) > b.this.l) {
                return false;
            }
            Message messageObtain = Message.obtain(message);
            messageObtain.arg2 = i;
            sendMessageDelayed(messageObtain, a(i));
            return true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj = message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    b bVar = b.this;
                    e = bVar.m.a(bVar.n, (j.h) obj);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    Pair pair = (Pair) obj;
                    j.d dVar = (j.d) pair.first;
                    String str = (String) pair.second;
                    b bVar2 = b.this;
                    e = bVar2.m.a(bVar2.n, dVar, str);
                }
            } catch (Exception e) {
                e = e;
                if (a(message)) {
                    return;
                }
            }
            b.this.o.obtainMessage(message.what, Pair.create(obj, e)).sendToTarget();
        }

        private long a(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.a4.b$b, reason: collision with other inner class name */
    public class HandlerC0697b extends Handler {
        public HandlerC0697b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                b.this.b(obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                b.this.a(obj, obj2);
            }
        }
    }

    public interface c<T extends i> {
        void a();

        void a(b<T> bVar);

        void a(Exception exc);
    }

    public void c(Exception exc) {
        a(exc);
    }

    public void j() {
        if (b(false)) {
            a(true);
        }
    }

    private boolean c() {
        int i = this.p;
        return i == 3 || i == 4;
    }

    private void i() {
        if (this.p == 4) {
            this.p = 3;
            a(new m());
        }
    }

    private boolean m() {
        try {
            this.f.a(this.v, this.w);
            return true;
        } catch (Exception e) {
            a(e);
            return false;
        }
    }

    public boolean b(byte[] bArr) {
        return Arrays.equals(this.v, bArr);
    }

    @Override // com.smartdigimkt.a4.f
    public final int d() {
        return this.p;
    }

    @Override // com.smartdigimkt.a4.f
    public Map<String, String> e() {
        byte[] bArr = this.v;
        if (bArr == null) {
            return null;
        }
        return this.f.a(bArr);
    }

    @Override // com.smartdigimkt.a4.f
    public final T f() {
        return this.t;
    }

    @Override // com.smartdigimkt.a4.f
    public byte[] g() {
        return this.w;
    }

    @Override // com.smartdigimkt.a4.f
    public final f.a h() {
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    public void k() {
        j.h hVarA = this.f.a();
        this.y = hVarA;
        this.s.a(0, hVarA, true);
    }

    public boolean l() {
        int i = this.q - 1;
        this.q = i;
        if (i != 0) {
            return false;
        }
        this.p = 0;
        this.o.removeCallbacksAndMessages(null);
        this.s.removeCallbacksAndMessages(null);
        this.s = null;
        this.r.quit();
        this.r = null;
        this.t = null;
        this.u = null;
        this.x = null;
        this.y = null;
        byte[] bArr = this.v;
        if (bArr != null) {
            this.f.b(bArr);
            this.v = null;
        }
        return true;
    }

    public b(UUID uuid, j<T> jVar, c<T> cVar, @Nullable e.b bVar, int i, @Nullable byte[] bArr, HashMap<String, String> map, n nVar, Looper looper, c.a aVar, int i2) {
        this.n = uuid;
        this.g = cVar;
        this.f = jVar;
        this.i = i;
        this.w = bArr;
        this.h = bArr != null ? null : bVar;
        this.j = map;
        this.m = nVar;
        this.l = i2;
        this.k = aVar;
        this.p = 2;
        this.o = new HandlerC0697b(looper);
        HandlerThread handlerThread = new HandlerThread("DrmRequestHandler");
        this.r = handlerThread;
        handlerThread.start();
        this.s = new a(this.r.getLooper());
    }

    private boolean b(boolean z2) {
        if (c()) {
            return true;
        }
        try {
            byte[] bArrB = this.f.b();
            this.v = bArrB;
            this.t = (T) this.f.c(bArrB);
            this.p = 3;
            return true;
        } catch (Exception e) {
            a(e);
            return false;
        }
    }

    public void a() {
        int i = this.q + 1;
        this.q = i;
        if (i == 1 && this.p != 1 && b(true)) {
            a(true);
        }
    }

    public boolean a(byte[] bArr) {
        e.b bVar = this.h;
        return Arrays.equals(bVar != null ? bVar.e : null, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Object obj, Object obj2) {
        if (obj == this.y) {
            if (this.p == 2 || c()) {
                this.y = null;
                if (obj2 instanceof Exception) {
                    this.g.a((Exception) obj2);
                    return;
                }
                try {
                    this.f.d((byte[]) obj2);
                    this.g.a();
                } catch (Exception e) {
                    this.g.a(e);
                }
            }
        }
    }

    public void a(int i) {
        if (c()) {
            if (i == 1) {
                this.p = 3;
                this.g.a(this);
            } else if (i == 2) {
                a(false);
            } else {
                if (i != 3) {
                    return;
                }
                i();
            }
        }
    }

    private void a(boolean z2) {
        int i = this.i;
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i == 3 && m()) {
                    a(3, z2);
                    return;
                }
                return;
            }
            if (this.w == null) {
                a(2, z2);
                return;
            } else {
                if (m()) {
                    a(2, z2);
                    return;
                }
                return;
            }
        }
        if (this.w == null) {
            a(1, z2);
            return;
        }
        if (this.p == 4 || m()) {
            long jB = b();
            if (this.i == 0 && jB <= 60) {
                a(2, z2);
            } else if (jB <= 0) {
                a(new m());
            } else {
                this.p = 4;
                this.k.c();
            }
        }
    }

    private long b() {
        if (!com.smartdigimkt.w3.b.k1.equals(this.n)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> pairA = p.a(this);
        return Math.min(((Long) pairA.first).longValue(), ((Long) pairA.second).longValue());
    }

    private void b(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.g.a(this);
        } else {
            a(exc);
        }
    }

    private void a(int i, boolean z2) {
        String str;
        byte[] bArr;
        String str2;
        byte[] bArr2 = i == 3 ? this.w : this.v;
        e.b bVar = this.h;
        if (bVar != null) {
            byte[] bArr3 = bVar.e;
            String str3 = bVar.d;
            str = bVar.c;
            str2 = str3;
            bArr = bArr3;
        } else {
            str = null;
            bArr = null;
            str2 = null;
        }
        try {
            Pair pairCreate = Pair.create(this.f.a(bArr2, bArr, str2, i, this.j), str);
            this.x = pairCreate;
            this.s.a(1, pairCreate, z2);
        } catch (Exception e) {
            b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object obj, Object obj2) {
        if (obj == this.x && c()) {
            this.x = null;
            if (obj2 instanceof Exception) {
                b((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.i == 3) {
                    this.f.b(this.w, bArr);
                    this.k.b();
                    return;
                }
                byte[] bArrB = this.f.b(this.v, bArr);
                int i = this.i;
                if ((i == 2 || (i == 0 && this.w != null)) && bArrB != null && bArrB.length != 0) {
                    this.w = bArrB;
                }
                this.p = 4;
                this.k.a();
            } catch (Exception e) {
                b(e);
            }
        }
    }

    private void a(Exception exc) {
        this.u = new f.a(exc);
        this.k.a(exc);
        if (this.p != 4) {
            this.p = 1;
        }
    }
}
