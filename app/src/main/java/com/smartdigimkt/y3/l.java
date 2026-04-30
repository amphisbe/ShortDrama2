package com.smartdigimkt.y3;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.v;
import com.smartdigimkt.y3.h;
import com.smartdigimkt.y3.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class l implements com.smartdigimkt.y3.h {
    private static final long a0 = 250000;
    private static final long b0 = 750000;
    private static final long c0 = 250000;
    private static final int d0 = 4;
    private static final int e0 = -2;
    private static final int f0 = 0;
    private static final int g0 = 1;
    private static final int h0 = 1;
    private static final int i0 = 1;
    private static final String j0 = "AudioTrack";
    private static final int k0 = 0;
    private static final int l0 = 1;
    private static final int m0 = 2;
    public static boolean n0;
    public static boolean o0;
    private long A;
    private long B;

    @Nullable
    private ByteBuffer C;
    private int D;
    private int E;
    private long F;
    private long G;
    private int H;
    private long I;
    private long J;
    private int K;
    private int L;
    private long M;
    private float N;
    private com.smartdigimkt.y3.f[] O;
    private ByteBuffer[] P;

    @Nullable
    private ByteBuffer Q;

    @Nullable
    private ByteBuffer R;
    private byte[] S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private int X;
    private boolean Y;
    private long Z;

    @Nullable
    private final com.smartdigimkt.y3.c b;
    private final c c;
    private final boolean d;
    private final k e;
    private final u f;
    private final com.smartdigimkt.y3.f[] g;
    private final com.smartdigimkt.y3.f[] h;
    private final ConditionVariable i;
    private final j j;
    private final ArrayDeque<f> k;

    @Nullable
    private h.c l;

    @Nullable
    private AudioTrack m;
    private AudioTrack n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private int t;
    private com.smartdigimkt.y3.b u;
    private boolean v;
    private boolean w;
    private int x;

    @Nullable
    private v y;
    private v z;

    public class a extends Thread {
        final /* synthetic */ AudioTrack X;

        public a(AudioTrack audioTrack) {
            this.X = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.X.flush();
                this.X.release();
            } finally {
                l.this.i.open();
            }
        }
    }

    public class b extends Thread {
        final /* synthetic */ AudioTrack X;

        public b(AudioTrack audioTrack) {
            this.X = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.X.release();
        }
    }

    public interface c {
        long a();

        long a(long j);

        v a(v vVar);

        com.smartdigimkt.y3.f[] b();
    }

    public static class d implements c {
        private final com.smartdigimkt.y3.f[] a;
        private final q b;
        private final t c;

        @Override // com.smartdigimkt.y3.l.c
        public v a(v vVar) {
            this.b.a(vVar.c);
            return new v(this.c.b(vVar.a), this.c.a(vVar.b), vVar.c);
        }

        @Override // com.smartdigimkt.y3.l.c
        public com.smartdigimkt.y3.f[] b() {
            return this.a;
        }

        public d(com.smartdigimkt.y3.f... fVarArr) {
            com.smartdigimkt.y3.f[] fVarArr2 = (com.smartdigimkt.y3.f[]) Arrays.copyOf(fVarArr, fVarArr.length + 2);
            this.a = fVarArr2;
            q qVar = new q();
            this.b = qVar;
            t tVar = new t();
            this.c = tVar;
            fVarArr2[fVarArr.length] = qVar;
            fVarArr2[fVarArr.length + 1] = tVar;
        }

        @Override // com.smartdigimkt.y3.l.c
        public long a(long j) {
            return this.c.a(j);
        }

        @Override // com.smartdigimkt.y3.l.c
        public long a() {
            return this.b.b();
        }
    }

    public static final class e extends RuntimeException {
        public /* synthetic */ e(String str, a aVar) {
            this(str);
        }

        private e(String str) {
            super(str);
        }
    }

    public static final class f {
        private final v a;
        private final long b;
        private final long c;

        public /* synthetic */ f(v vVar, long j, long j2, a aVar) {
            this(vVar, j, j2);
        }

        private f(v vVar, long j, long j2) {
            this.a = vVar;
            this.b = j;
            this.c = j2;
        }
    }

    public final class g implements j.a {
        private g() {
        }

        @Override // com.smartdigimkt.y3.j.a
        public void a(long j) {
        }

        public /* synthetic */ g(l lVar, a aVar) {
            this();
        }

        @Override // com.smartdigimkt.y3.j.a
        public void a(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + l.this.m() + ", " + l.this.n();
            if (l.o0) {
                throw new e(str, null);
            }
        }

        @Override // com.smartdigimkt.y3.j.a
        public void b(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + l.this.m() + ", " + l.this.n();
            if (l.o0) {
                throw new e(str, null);
            }
        }

        @Override // com.smartdigimkt.y3.j.a
        public void a(int i, long j) {
            if (l.this.l != null) {
                l.this.l.a(i, j, SystemClock.elapsedRealtime() - l.this.Z);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    public l(@Nullable com.smartdigimkt.y3.c cVar, com.smartdigimkt.y3.f[] fVarArr) {
        this(cVar, fVarArr, false);
    }

    private void k() {
        int i = 0;
        while (true) {
            com.smartdigimkt.y3.f[] fVarArr = this.O;
            if (i >= fVarArr.length) {
                return;
            }
            com.smartdigimkt.y3.f fVar = fVarArr[i];
            fVar.flush();
            this.P[i] = fVar.d();
            i++;
        }
    }

    @Override // com.smartdigimkt.y3.h
    public void f() {
        this.W = true;
        if (q()) {
            this.j.i();
            this.n.play();
        }
    }

    @Override // com.smartdigimkt.y3.h
    public void pause() {
        this.W = false;
        if (q() && this.j.f()) {
            this.n.pause();
        }
    }

    public l(@Nullable com.smartdigimkt.y3.c cVar, com.smartdigimkt.y3.f[] fVarArr, boolean z) {
        this(cVar, new d(fVarArr), z);
    }

    private AudioTrack i() {
        AudioAttributes audioAttributesBuild = this.Y ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : this.u.a();
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.s).setEncoding(this.t).setSampleRate(this.r).build();
        int i = this.X;
        if (i == 0) {
            i = 0;
        }
        return new AudioTrack(audioAttributesBuild, audioFormatBuild, this.x, 1, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean j() throws com.smartdigimkt.y3.h.d {
        /*
            r9 = this;
            int r0 = r9.U
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L14
            boolean r0 = r9.v
            if (r0 == 0) goto Ld
            r0 = r2
            goto L10
        Ld:
            com.smartdigimkt.y3.f[] r0 = r9.O
            int r0 = r0.length
        L10:
            r9.U = r0
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            int r4 = r9.U
            com.smartdigimkt.y3.f[] r5 = r9.O
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.e()
        L28:
            r9.f(r7)
            boolean r0 = r4.a()
            if (r0 != 0) goto L32
            return r2
        L32:
            int r0 = r9.U
            int r0 = r0 + r1
            r9.U = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.R
            if (r0 == 0) goto L44
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.R
            if (r0 == 0) goto L44
            return r2
        L44:
            r9.U = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.y3.l.j():boolean");
    }

    private com.smartdigimkt.y3.f[] l() {
        return this.p ? this.h : this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long m() {
        return this.o ? this.F / ((long) this.E) : this.G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long n() {
        return this.o ? this.I / ((long) this.H) : this.J;
    }

    private void o() throws h.b {
        this.i.block();
        AudioTrack audioTrackP = p();
        this.n = audioTrackP;
        int audioSessionId = audioTrackP.getAudioSessionId();
        if (n0 && f0.a < 21) {
            AudioTrack audioTrack = this.m;
            if (audioTrack != null && audioSessionId != audioTrack.getAudioSessionId()) {
                r();
            }
            if (this.m == null) {
                this.m = d(audioSessionId);
            }
        }
        if (this.X != audioSessionId) {
            this.X = audioSessionId;
            h.c cVar = this.l;
            if (cVar != null) {
                cVar.a(audioSessionId);
            }
        }
        this.z = this.w ? this.c.a(this.z) : v.e;
        t();
        this.j.a(this.n, this.t, this.H, this.x);
        s();
    }

    private AudioTrack p() throws h.b {
        AudioTrack audioTrack;
        if (f0.a >= 21) {
            audioTrack = i();
        } else {
            int iE = f0.e(this.u.c);
            audioTrack = this.X == 0 ? new AudioTrack(iE, this.r, this.s, this.t, this.x, 1) : new AudioTrack(iE, this.r, this.s, this.t, this.x, 1, this.X);
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new h.b(state, this.r, this.s, this.x);
    }

    private boolean q() {
        return this.n != null;
    }

    private void r() {
        AudioTrack audioTrack = this.m;
        if (audioTrack == null) {
            return;
        }
        this.m = null;
        new b(audioTrack).start();
    }

    private void t() {
        ArrayList arrayList = new ArrayList();
        for (com.smartdigimkt.y3.f fVar : l()) {
            if (fVar.f()) {
                arrayList.add(fVar);
            } else {
                fVar.flush();
            }
        }
        int size = arrayList.size();
        this.O = (com.smartdigimkt.y3.f[]) arrayList.toArray(new com.smartdigimkt.y3.f[size]);
        this.P = new ByteBuffer[size];
        k();
    }

    @Override // com.smartdigimkt.y3.h
    public void a(h.c cVar) {
        this.l = cVar;
    }

    @Override // com.smartdigimkt.y3.h
    public boolean b(int i) {
        if (f0.g(i)) {
            return i != 4 || f0.a >= 21;
        }
        com.smartdigimkt.y3.c cVar = this.b;
        return cVar != null && cVar.a(i);
    }

    @Override // com.smartdigimkt.y3.h
    public void c(int i) {
        com.smartdigimkt.p4.a.b(f0.a >= 21);
        if (this.Y && this.X == i) {
            return;
        }
        this.Y = true;
        this.X = i;
        c();
    }

    @Override // com.smartdigimkt.y3.h
    public void d() throws h.d {
        if (!this.V && q() && j()) {
            this.j.c(n());
            this.n.stop();
            this.D = 0;
            this.V = true;
        }
    }

    @Override // com.smartdigimkt.y3.h
    public boolean e() {
        return q() && this.j.d(n());
    }

    @Override // com.smartdigimkt.y3.h
    public void g() {
        if (this.Y) {
            this.Y = false;
            this.X = 0;
            c();
        }
    }

    @Override // com.smartdigimkt.y3.h
    public void h() {
        if (this.L == 1) {
            this.L = 2;
        }
    }

    public l(@Nullable com.smartdigimkt.y3.c cVar, c cVar2, boolean z) {
        this.b = cVar;
        this.c = (c) com.smartdigimkt.p4.a.a(cVar2);
        this.d = z;
        this.i = new ConditionVariable(true);
        this.j = new j(new g(this, null));
        k kVar = new k();
        this.e = kVar;
        u uVar = new u();
        this.f = uVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new p(), kVar, uVar);
        Collections.addAll(arrayList, cVar2.b());
        this.g = (com.smartdigimkt.y3.f[]) arrayList.toArray(new com.smartdigimkt.y3.f[arrayList.size()]);
        this.h = new com.smartdigimkt.y3.f[]{new n()};
        this.N = 1.0f;
        this.L = 0;
        this.u = com.smartdigimkt.y3.b.e;
        this.X = 0;
        this.z = v.e;
        this.U = -1;
        this.O = new com.smartdigimkt.y3.f[0];
        this.P = new ByteBuffer[0];
        this.k = new ArrayDeque<>();
    }

    private long e(long j) {
        return (j * 1000000) / ((long) this.q);
    }

    private void s() {
        if (!q()) {
            return;
        }
        if (f0.a >= 21) {
            a(this.n, this.N);
        } else {
            b(this.n, this.N);
        }
    }

    @Override // com.smartdigimkt.y3.h
    public long a(boolean z) {
        if (!q() || this.L == 0) {
            return Long.MIN_VALUE;
        }
        return this.M + a(b(Math.min(this.j.a(z), d(n()))));
    }

    @Override // com.smartdigimkt.y3.h
    public void release() {
        c();
        r();
        for (com.smartdigimkt.y3.f fVar : this.g) {
            fVar.c();
        }
        for (com.smartdigimkt.y3.f fVar2 : this.h) {
            fVar2.c();
        }
        this.X = 0;
        this.W = false;
    }

    private void b(ByteBuffer byteBuffer, long j) throws h.d {
        l lVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.R;
            int iA = 0;
            if (byteBuffer2 != null) {
                com.smartdigimkt.p4.a.a(byteBuffer2 == byteBuffer);
            } else {
                this.R = byteBuffer;
                if (f0.a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.S;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.S = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.S, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.T = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (f0.a < 21) {
                int iB = this.j.b(this.I);
                if (iB > 0) {
                    iA = this.n.write(this.S, this.T, Math.min(iRemaining2, iB));
                    if (iA > 0) {
                        this.T += iA;
                        byteBuffer.position(byteBuffer.position() + iA);
                    }
                }
                lVar = this;
            } else if (this.Y) {
                com.smartdigimkt.p4.a.b(j != -9223372036854775807L);
                lVar = this;
                iA = lVar.a(this.n, byteBuffer, iRemaining2, j);
            } else {
                lVar = this;
                iA = a(lVar.n, byteBuffer, iRemaining2);
            }
            lVar.Z = SystemClock.elapsedRealtime();
            if (iA >= 0) {
                boolean z = lVar.o;
                if (z) {
                    lVar.I += (long) iA;
                }
                if (iA == iRemaining2) {
                    if (!z) {
                        lVar.J += (long) lVar.K;
                    }
                    lVar.R = null;
                    return;
                }
                return;
            }
            throw new h.d(iA);
        }
    }

    private void f(long j) throws h.d {
        ByteBuffer byteBuffer;
        int length = this.O.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.P[i - 1];
            } else {
                byteBuffer = this.Q;
                if (byteBuffer == null) {
                    byteBuffer = com.smartdigimkt.y3.f.a;
                }
            }
            if (i == length) {
                b(byteBuffer, j);
            } else {
                com.smartdigimkt.y3.f fVar = this.O[i];
                fVar.a(byteBuffer);
                ByteBuffer byteBufferD = fVar.d();
                this.P[i] = byteBufferD;
                if (byteBufferD.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    @Override // com.smartdigimkt.y3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r18, int r19, int r20, int r21, @androidx.annotation.Nullable int[] r22, int r23, int r24) throws com.smartdigimkt.y3.h.a {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.y3.l.a(int, int, int, int, int[], int, int):void");
    }

    @Override // com.smartdigimkt.y3.h
    public void c() {
        if (q()) {
            this.F = 0L;
            this.G = 0L;
            this.I = 0L;
            this.J = 0L;
            this.K = 0;
            v vVar = this.y;
            if (vVar != null) {
                this.z = vVar;
                this.y = null;
            } else if (!this.k.isEmpty()) {
                this.z = this.k.getLast().a;
            }
            this.k.clear();
            this.A = 0L;
            this.B = 0L;
            this.Q = null;
            this.R = null;
            k();
            this.V = false;
            this.U = -1;
            this.C = null;
            this.D = 0;
            this.L = 0;
            if (this.j.d()) {
                this.n.pause();
            }
            AudioTrack audioTrack = this.n;
            this.n = null;
            this.j.g();
            this.i.close();
            new a(audioTrack).start();
        }
    }

    private long d(long j) {
        return (j * 1000000) / ((long) this.r);
    }

    private AudioTrack d(int i) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i);
    }

    @Override // com.smartdigimkt.y3.h
    public v b() {
        return this.z;
    }

    private long b(long j) {
        long j2;
        long jA;
        f fVarRemove = null;
        while (!this.k.isEmpty() && j >= this.k.getFirst().c) {
            fVarRemove = this.k.remove();
        }
        if (fVarRemove != null) {
            this.z = fVarRemove.a;
            this.B = fVarRemove.c;
            this.A = fVarRemove.b - this.M;
        }
        if (this.z.a == 1.0f) {
            return (j + this.A) - this.B;
        }
        if (this.k.isEmpty()) {
            j2 = this.A;
            jA = this.c.a(j - this.B);
        } else {
            j2 = this.A;
            jA = f0.a(j - this.B, this.z.a);
        }
        return j2 + jA;
    }

    private long c(long j) {
        return (j * ((long) this.r)) / 1000000;
    }

    private static void b(AudioTrack audioTrack, float f2) {
        audioTrack.setStereoVolume(f2, f2);
    }

    @Override // com.smartdigimkt.y3.h
    public boolean a(ByteBuffer byteBuffer, long j) throws h.b, h.d {
        boolean z;
        ByteBuffer byteBuffer2 = this.Q;
        com.smartdigimkt.p4.a.a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (!q()) {
            o();
            if (this.W) {
                f();
            }
        }
        if (!this.j.f(n())) {
            return false;
        }
        if (this.Q != null) {
            z = false;
        } else {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.o && this.K == 0) {
                int iA = a(this.t, byteBuffer);
                this.K = iA;
                if (iA == 0) {
                    return true;
                }
            }
            if (this.y == null) {
                z = false;
            } else {
                if (!j()) {
                    return false;
                }
                v vVar = this.y;
                this.y = null;
                z = false;
                this.k.add(new f(this.c.a(vVar), Math.max(0L, j), d(n()), null));
                t();
            }
            if (this.L == 0) {
                this.M = Math.max(0L, j);
                this.L = 1;
            } else {
                long jE = this.M + e(m());
                if (this.L == 1 && Math.abs(jE - j) > 200000) {
                    this.L = 2;
                }
                if (this.L == 2) {
                    this.M += j - jE;
                    this.L = 1;
                    h.c cVar = this.l;
                    if (cVar != null) {
                        cVar.a();
                    }
                }
            }
            if (this.o) {
                this.F += (long) byteBuffer.remaining();
            } else {
                this.G += (long) this.K;
            }
            this.Q = byteBuffer;
        }
        if (this.v) {
            f(j);
        } else {
            b(this.Q, j);
        }
        if (!this.Q.hasRemaining()) {
            this.Q = null;
            return true;
        }
        if (!this.j.e(n())) {
            return z;
        }
        c();
        return true;
    }

    @Override // com.smartdigimkt.y3.h
    public boolean a() {
        if (q()) {
            return this.V && !e();
        }
        return true;
    }

    @Override // com.smartdigimkt.y3.h
    public v a(v vVar) {
        if (q() && !this.w) {
            v vVar2 = v.e;
            this.z = vVar2;
            return vVar2;
        }
        v vVar3 = this.y;
        if (vVar3 == null) {
            if (!this.k.isEmpty()) {
                vVar3 = this.k.getLast().a;
            } else {
                vVar3 = this.z;
            }
        }
        if (!vVar.equals(vVar3)) {
            if (q()) {
                this.y = vVar;
            } else {
                this.z = this.c.a(vVar);
            }
        }
        return this.z;
    }

    @Override // com.smartdigimkt.y3.h
    public void a(com.smartdigimkt.y3.b bVar) {
        if (this.u.equals(bVar)) {
            return;
        }
        this.u = bVar;
        if (this.Y) {
            return;
        }
        c();
        this.X = 0;
    }

    @Override // com.smartdigimkt.y3.h
    public void a(int i) {
        if (this.X != i) {
            this.X = i;
            c();
        }
    }

    @Override // com.smartdigimkt.y3.h
    public void a(float f2) {
        if (this.N != f2) {
            this.N = f2;
            s();
        }
    }

    private long a(long j) {
        return j + d(this.c.a());
    }

    private static int a(int i, ByteBuffer byteBuffer) {
        if (i == 7 || i == 8) {
            return m.a(byteBuffer);
        }
        if (i == 5) {
            return com.smartdigimkt.y3.a.a();
        }
        if (i == 6) {
            return com.smartdigimkt.y3.a.b(byteBuffer);
        }
        if (i == 14) {
            int iA = com.smartdigimkt.y3.a.a(byteBuffer);
            if (iA == -1) {
                return 0;
            }
            return com.smartdigimkt.y3.a.a(byteBuffer, iA) * 16;
        }
        throw new IllegalStateException("Unexpected audio encoding: " + i);
    }

    private static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    private int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (this.C == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.C = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.C.putInt(1431633921);
        }
        if (this.D == 0) {
            this.C.putInt(4, i);
            this.C.putLong(8, j * 1000);
            this.C.position(0);
            this.D = i;
        }
        int iRemaining = this.C.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.C, iRemaining, 1);
            if (iWrite < 0) {
                this.D = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iA = a(audioTrack, byteBuffer, i);
        if (iA < 0) {
            this.D = 0;
            return iA;
        }
        this.D -= iA;
        return iA;
    }

    private static void a(AudioTrack audioTrack, float f2) {
        audioTrack.setVolume(f2);
    }
}
