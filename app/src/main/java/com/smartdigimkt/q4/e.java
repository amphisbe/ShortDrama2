package com.smartdigimkt.q4;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.smartdigimkt.a4.k;
import com.smartdigimkt.d4.d;
import com.smartdigimkt.p4.d0;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.o;
import com.smartdigimkt.q4.h;
import com.smartdigimkt.w3.m;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e extends com.smartdigimkt.d4.b {
    private static final String Y1 = "MediaCodecVideoRenderer";
    private static final String Z1 = "crop-left";
    private static final String a2 = "crop-right";
    private static final String b2 = "crop-bottom";
    private static final String c2 = "crop-top";
    private static final int[] d2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final int e2 = 10;
    private static boolean f2;
    private static boolean g2;
    private boolean A1;
    private long B1;
    private long C1;
    private long D1;
    private int E1;
    private int F1;
    private int G1;
    private long H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    private int f29310I1;
    private float J1;
    private int K1;
    private int L1;
    private int M1;
    private float N1;
    private int O1;
    private int P1;
    private int Q1;
    private float R1;
    private boolean S1;
    private int T1;
    c U1;
    private long V1;
    private long W1;
    private int X1;
    private final Context n1;
    private final f o1;
    private final h.a p1;
    private final long q1;
    private final int r1;
    private final boolean s1;
    private final long[] t1;
    private final long[] u1;
    private b v1;
    private boolean w1;
    private Surface x1;
    private Surface y1;
    private int z1;

    public final class c implements MediaCodec.OnFrameRenderedListener {
        private c(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            e eVar = e.this;
            if (this != eVar.U1) {
                return;
            }
            eVar.Q();
        }
    }

    public e(Context context, com.smartdigimkt.d4.c cVar) {
        this(context, cVar, 0L);
    }

    private void M() {
        MediaCodec mediaCodecY;
        this.A1 = false;
        if (f0.a < 23 || !this.S1 || (mediaCodecY = y()) == null) {
            return;
        }
        this.U1 = new c(mediaCodecY);
    }

    private void N() {
        this.O1 = -1;
        this.P1 = -1;
        this.R1 = -1.0f;
        this.Q1 = -1;
    }

    private static boolean e(long j) {
        return j < -30000;
    }

    private static boolean f(long j) {
        return j < -500000;
    }

    @Override // com.smartdigimkt.d4.b
    @CallSuper
    public void H() {
        try {
            super.H();
            this.G1 = 0;
            Surface surface = this.y1;
            if (surface != null) {
                if (this.x1 == surface) {
                    this.x1 = null;
                }
                surface.release();
                this.y1 = null;
            }
        } catch (Throwable th) {
            this.G1 = 0;
            if (this.y1 != null) {
                Surface surface2 = this.x1;
                Surface surface3 = this.y1;
                if (surface2 == surface3) {
                    this.x1 = null;
                }
                surface3.release();
                this.y1 = null;
            }
            throw th;
        }
    }

    @Override // com.smartdigimkt.d4.b
    public int a(com.smartdigimkt.d4.c cVar, com.smartdigimkt.a4.g<k> gVar, m mVar) throws d.c {
        boolean z;
        int i;
        int i2;
        String str = mVar.f;
        if (!o.m(str)) {
            return 0;
        }
        com.smartdigimkt.a4.e eVar = mVar.i;
        if (eVar != null) {
            z = false;
            for (int i3 = 0; i3 < eVar.d; i3++) {
                z |= eVar.a(i3).f;
            }
        } else {
            z = false;
        }
        com.smartdigimkt.d4.a aVarA = cVar.a(str, z);
        if (aVarA == null) {
            return (!z || cVar.a(str, false) == null) ? 1 : 2;
        }
        if (!com.smartdigimkt.w3.a.a(gVar, eVar)) {
            return 2;
        }
        boolean zA = aVarA.a(mVar.c);
        if (zA && (i = mVar.k) > 0 && (i2 = mVar.l) > 0) {
            if (f0.a >= 21) {
                zA = aVarA.a(i, i2, mVar.m);
            } else {
                boolean z2 = i * i2 <= com.smartdigimkt.d4.d.b();
                if (!z2) {
                    int i4 = f0.a;
                }
                zA = z2;
            }
        }
        return (zA ? 4 : 3) | (aVarA.d ? 16 : 8) | (aVarA.e ? 32 : 0);
    }

    @Override // com.smartdigimkt.d4.b
    public boolean b(com.smartdigimkt.d4.a aVar) {
        return this.x1 != null || c(aVar);
    }

    @Override // com.smartdigimkt.d4.b
    @CallSuper
    public void c(long j) {
        this.G1--;
        while (true) {
            int i = this.X1;
            if (i == 0 || j < this.u1[0]) {
                return;
            }
            long[] jArr = this.t1;
            this.W1 = jArr[0];
            int i2 = i - 1;
            this.X1 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.u1;
            System.arraycopy(jArr2, 1, jArr2, 0, this.X1);
        }
    }

    public boolean d(long j, long j2) {
        return e(j);
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.a
    public void s() {
        this.K1 = -1;
        this.L1 = -1;
        this.N1 = -1.0f;
        this.J1 = -1.0f;
        this.W1 = -9223372036854775807L;
        this.V1 = -9223372036854775807L;
        this.X1 = 0;
        N();
        M();
        this.o1.a();
        this.U1 = null;
        this.S1 = false;
        try {
            super.s();
        } finally {
            this.W0.a();
            this.p1.a(this.W0);
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public e(Context context, com.smartdigimkt.d4.c cVar, long j) {
        this(context, cVar, j, null, null, -1);
    }

    private static boolean O() {
        return f0.a <= 22 && "foster".equals(f0.b) && "NVIDIA".equals(f0.c);
    }

    private void P() {
        if (this.E1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.p1.a(this.E1, jElapsedRealtime - this.D1);
            this.E1 = 0;
            this.D1 = jElapsedRealtime;
        }
    }

    private void R() {
        int i = this.K1;
        if (i == -1 && this.L1 == -1) {
            return;
        }
        if (this.O1 == i && this.P1 == this.L1 && this.Q1 == this.M1 && this.R1 == this.N1) {
            return;
        }
        this.p1.a(i, this.L1, this.M1, this.N1);
        this.O1 = this.K1;
        this.P1 = this.L1;
        this.Q1 = this.M1;
        this.R1 = this.N1;
    }

    private void S() {
        if (this.A1) {
            this.p1.a(this.x1);
        }
    }

    private void T() {
        int i = this.O1;
        if (i == -1 && this.P1 == -1) {
            return;
        }
        this.p1.a(i, this.P1, this.Q1, this.R1);
    }

    private void U() {
        this.C1 = this.q1 > 0 ? SystemClock.elapsedRealtime() + this.q1 : -9223372036854775807L;
    }

    public void Q() {
        if (this.A1) {
            return;
        }
        this.A1 = true;
        this.p1.a(this.x1);
    }

    @Override // com.smartdigimkt.d4.b
    public void b(m mVar) throws com.smartdigimkt.w3.g {
        super.b(mVar);
        this.p1.a(mVar);
        this.J1 = mVar.o;
        this.f29310I1 = mVar.n;
    }

    public void d(int i) {
        com.smartdigimkt.z3.d dVar = this.W0;
        dVar.g += i;
        this.E1 += i;
        int i2 = this.F1 + i;
        this.F1 = i2;
        dVar.h = Math.max(i2, dVar.h);
        if (this.E1 >= this.r1) {
            P();
        }
    }

    public boolean e(long j, long j2) {
        return e(j) && j2 > SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    public e(Context context, com.smartdigimkt.d4.c cVar, long j, @Nullable Handler handler, @Nullable h hVar, int i) {
        this(context, cVar, j, null, false, handler, hVar, i);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:370:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x05ce A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:9:0x0014, B:11:0x0018, B:12:0x0020, B:371:0x059e, B:374:0x05a4, B:390:0x05d0, B:389:0x05ce, B:379:0x05b5, B:382:0x05bf, B:373:0x05a2, B:14:0x0025, B:19:0x0034, B:22:0x0040, B:25:0x004c, B:28:0x0058, B:31:0x0064, B:34:0x0070, B:37:0x007c, B:40:0x0088, B:43:0x0094, B:46:0x00a0, B:49:0x00ac, B:52:0x00b8, B:55:0x00c2, B:58:0x00ce, B:61:0x00da, B:64:0x00e6, B:67:0x00f2, B:70:0x00fe, B:73:0x0109, B:76:0x0115, B:79:0x0121, B:82:0x012d, B:85:0x0139, B:88:0x0145, B:91:0x0151, B:94:0x015d, B:97:0x0169, B:100:0x0175, B:103:0x0181, B:106:0x018d, B:109:0x0199, B:112:0x01a5, B:115:0x01b1, B:118:0x01bd, B:121:0x01c8, B:124:0x01d4, B:127:0x01e0, B:130:0x01ec, B:133:0x01f8, B:136:0x0204, B:139:0x0210, B:142:0x021c, B:145:0x0228, B:148:0x0234, B:151:0x0240, B:154:0x024c, B:157:0x0258, B:160:0x0264, B:163:0x0270, B:166:0x027b, B:169:0x0287, B:172:0x0293, B:175:0x029f, B:178:0x02ab, B:181:0x02b7, B:184:0x02c3, B:187:0x02cf, B:190:0x02db, B:193:0x02e6, B:196:0x02f1, B:199:0x02fc, B:202:0x0308, B:205:0x0314, B:208:0x0320, B:211:0x032c, B:214:0x0338, B:217:0x0344, B:220:0x0350, B:223:0x035c, B:226:0x0368, B:229:0x0374, B:232:0x0380, B:235:0x038c, B:238:0x0398, B:241:0x03a4, B:244:0x03b0, B:247:0x03bc, B:250:0x03c8, B:253:0x03d4, B:256:0x03e0, B:259:0x03ec, B:262:0x03f8, B:265:0x0404, B:268:0x0410, B:271:0x041c, B:274:0x0428, B:277:0x0434, B:280:0x0440, B:283:0x044c, B:286:0x0457, B:289:0x0463, B:292:0x046f, B:295:0x047b, B:298:0x0487, B:301:0x0492, B:304:0x049e, B:307:0x04aa, B:310:0x04b6, B:313:0x04c2, B:316:0x04ce, B:319:0x04da, B:322:0x04e6, B:325:0x04f2, B:328:0x04fe, B:331:0x050a, B:334:0x0516, B:337:0x0522, B:340:0x052e, B:343:0x053a, B:346:0x0545, B:349:0x0550, B:352:0x055b, B:355:0x0566, B:358:0x0571, B:361:0x057c, B:364:0x0587, B:367:0x0592, B:391:0x05d2), top: B:397:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 2212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.q4.e.e(java.lang.String):boolean");
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.y
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.A1 || (((surface = this.y1) != null && this.x1 == surface) || y() == null || this.S1))) {
            this.C1 = -9223372036854775807L;
            return true;
        }
        if (this.C1 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.C1) {
            return true;
        }
        this.C1 = -9223372036854775807L;
        return false;
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.a
    public void t() {
        super.t();
        this.E1 = 0;
        this.D1 = SystemClock.elapsedRealtime();
        this.H1 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.smartdigimkt.d4.b
    @CallSuper
    public void x() throws com.smartdigimkt.w3.g {
        super.x();
        this.G1 = 0;
    }

    public e(Context context, com.smartdigimkt.d4.c cVar, long j, @Nullable com.smartdigimkt.a4.g<k> gVar, boolean z, @Nullable Handler handler, @Nullable h hVar, int i) {
        super(2, cVar, gVar, z);
        this.q1 = j;
        this.r1 = i;
        Context applicationContext = context.getApplicationContext();
        this.n1 = applicationContext;
        this.o1 = new f(applicationContext);
        this.p1 = new h.a(handler, hVar);
        this.s1 = O();
        this.t1 = new long[10];
        this.u1 = new long[10];
        this.W1 = -9223372036854775807L;
        this.V1 = -9223372036854775807L;
        this.C1 = -9223372036854775807L;
        this.K1 = -1;
        this.L1 = -1;
        this.N1 = -1.0f;
        this.J1 = -1.0f;
        this.z1 = 1;
        N();
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.a
    public void u() {
        this.C1 = -9223372036854775807L;
        P();
        super.u();
    }

    public void b(MediaCodec mediaCodec, int i, long j) {
        R();
        d0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        d0.a();
        this.H1 = SystemClock.elapsedRealtime() * 1000;
        this.W0.e++;
        this.F1 = 0;
        Q();
    }

    public boolean c(long j, long j2) {
        return f(j);
    }

    public void c(MediaCodec mediaCodec, int i, long j) {
        d0.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        d0.a();
        this.W0.f++;
    }

    private boolean c(com.smartdigimkt.d4.a aVar) {
        if (f0.a < 23 || this.S1 || e(aVar.a)) {
            return false;
        }
        return !aVar.f || com.smartdigimkt.q4.c.b(this.n1);
    }

    public void b(MediaCodec mediaCodec, int i, long j, long j2) {
        R();
        d0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        d0.a();
        this.H1 = SystemClock.elapsedRealtime() * 1000;
        this.W0.e++;
        this.F1 = 0;
        Q();
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.a
    public void a(boolean z) throws com.smartdigimkt.w3.g {
        super.a(z);
        int i = o().a;
        this.T1 = i;
        this.S1 = i != 0;
        this.p1.b(this.W0);
        this.o1.b();
    }

    private static int b(com.smartdigimkt.d4.a aVar, m mVar) {
        if (mVar.g != -1) {
            int size = mVar.h.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += mVar.h.get(i).length;
            }
            return mVar.g + length;
        }
        return a(aVar, mVar.f, mVar.k, mVar.l);
    }

    @Override // com.smartdigimkt.w3.a
    public void a(m[] mVarArr, long j) throws com.smartdigimkt.w3.g {
        if (this.W1 == -9223372036854775807L) {
            this.W1 = j;
        } else {
            int i = this.X1;
            if (i == this.t1.length) {
                long j2 = this.t1[this.X1 - 1];
            } else {
                this.X1 = i + 1;
            }
            long[] jArr = this.t1;
            int i2 = this.X1 - 1;
            jArr[i2] = j;
            this.u1[i2] = this.V1;
        }
        super.a(mVarArr, j);
    }

    @Override // com.smartdigimkt.d4.b, com.smartdigimkt.w3.a
    public void a(long j, boolean z) throws com.smartdigimkt.w3.g {
        super.a(j, z);
        M();
        this.B1 = -9223372036854775807L;
        this.F1 = 0;
        this.V1 = -9223372036854775807L;
        int i = this.X1;
        if (i != 0) {
            this.W1 = this.t1[i - 1];
            this.X1 = 0;
        }
        if (z) {
            U();
        } else {
            this.C1 = -9223372036854775807L;
        }
    }

    @Override // com.smartdigimkt.w3.a, com.smartdigimkt.w3.x.b
    public void a(int i, Object obj) throws com.smartdigimkt.w3.g {
        if (i == 1) {
            a((Surface) obj);
            return;
        }
        if (i == 4) {
            this.z1 = ((Integer) obj).intValue();
            MediaCodec mediaCodecY = y();
            if (mediaCodecY != null) {
                mediaCodecY.setVideoScalingMode(this.z1);
                return;
            }
            return;
        }
        super.a(i, obj);
    }

    private void a(Surface surface) throws com.smartdigimkt.w3.g {
        if (surface == null) {
            Surface surface2 = this.y1;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.smartdigimkt.d4.a aVarA = A();
                if (aVarA != null && c(aVarA)) {
                    surface = com.smartdigimkt.q4.c.a(this.n1, aVarA.f);
                    this.y1 = surface;
                }
            }
        }
        if (this.x1 != surface) {
            this.x1 = surface;
            int iD = d();
            if (iD == 1 || iD == 2) {
                MediaCodec mediaCodecY = y();
                if (f0.a >= 23 && mediaCodecY != null && surface != null && !this.w1) {
                    a(mediaCodecY, surface);
                } else {
                    H();
                    D();
                }
            }
            if (surface != null && surface != this.y1) {
                T();
                M();
                if (iD == 2) {
                    U();
                    return;
                }
                return;
            }
            N();
            M();
            return;
        }
        if (surface == null || surface == this.y1) {
            return;
        }
        T();
        S();
    }

    @Override // com.smartdigimkt.d4.b
    public void a(com.smartdigimkt.d4.a aVar, MediaCodec mediaCodec, m mVar, MediaCrypto mediaCrypto) throws d.c {
        b bVarA = a(aVar, mVar, q());
        this.v1 = bVarA;
        MediaFormat mediaFormatA = a(mVar, bVarA, this.s1, this.T1);
        if (this.x1 == null) {
            com.smartdigimkt.p4.a.b(c(aVar));
            if (this.y1 == null) {
                this.y1 = com.smartdigimkt.q4.c.a(this.n1, aVar.f);
            }
            this.x1 = this.y1;
        }
        mediaCodec.configure(mediaFormatA, this.x1, mediaCrypto, 0);
        if (f0.a < 23 || !this.S1) {
            return;
        }
        this.U1 = new c(mediaCodec);
    }

    @Override // com.smartdigimkt.d4.b
    public int a(MediaCodec mediaCodec, com.smartdigimkt.d4.a aVar, m mVar, m mVar2) {
        if (!a(aVar.d, mVar, mVar2)) {
            return 0;
        }
        int i = mVar2.k;
        b bVar = this.v1;
        if (i > bVar.a || mVar2.l > bVar.b || b(aVar, mVar2) > this.v1.c) {
            return 0;
        }
        return mVar.b(mVar2) ? 1 : 3;
    }

    @Override // com.smartdigimkt.d4.b
    public void a(String str, long j, long j2) {
        this.p1.a(str, j, j2);
        this.w1 = e(str);
    }

    @Override // com.smartdigimkt.d4.b
    @CallSuper
    public void a(com.smartdigimkt.z3.e eVar) {
        this.G1++;
        this.V1 = Math.max(eVar.d, this.V1);
        if (f0.a >= 23 || !this.S1) {
            return;
        }
        Q();
    }

    @Override // com.smartdigimkt.d4.b
    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey(a2) && mediaFormat.containsKey(Z1) && mediaFormat.containsKey(b2) && mediaFormat.containsKey(c2);
        if (z) {
            integer = (mediaFormat.getInteger(a2) - mediaFormat.getInteger(Z1)) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.K1 = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger(b2) - mediaFormat.getInteger(c2)) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.L1 = integer2;
        float f = this.J1;
        this.N1 = f;
        if (f0.a >= 21) {
            int i = this.f29310I1;
            if (i == 90 || i == 270) {
                int i2 = this.K1;
                this.K1 = integer2;
                this.L1 = i2;
                this.N1 = 1.0f / f;
            }
        } else {
            this.M1 = this.f29310I1;
        }
        mediaCodec.setVideoScalingMode(this.z1);
    }

    @Override // com.smartdigimkt.d4.b
    public boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws com.smartdigimkt.w3.g {
        MediaCodec mediaCodec2;
        long j4;
        if (this.B1 == -9223372036854775807L) {
            this.B1 = j;
        }
        long j5 = j3 - this.W1;
        if (z) {
            c(mediaCodec, i, j5);
            return true;
        }
        long j6 = j3 - j;
        if (this.x1 == this.y1) {
            if (!e(j6)) {
                return false;
            }
            c(mediaCodec, i, j5);
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        boolean z2 = d() == 2;
        if (!this.A1 || (z2 && e(j6, jElapsedRealtime - this.H1))) {
            if (f0.a >= 21) {
                b(mediaCodec, i, j5, System.nanoTime());
            } else {
                b(mediaCodec, i, j5);
            }
            return true;
        }
        if (z2 && j != this.B1) {
            long jNanoTime = System.nanoTime();
            long jA = this.o1.a(j3, ((j6 - (jElapsedRealtime - j2)) * 1000) + jNanoTime);
            long j7 = (jA - jNanoTime) / 1000;
            if (c(j7, j2)) {
                mediaCodec2 = mediaCodec;
                j4 = j5;
                if (a(mediaCodec2, i, j4, j)) {
                    return false;
                }
            } else {
                mediaCodec2 = mediaCodec;
                j4 = j5;
            }
            if (d(j7, j2)) {
                a(mediaCodec2, i, j4);
                return true;
            }
            if (f0.a >= 21) {
                if (j7 < 50000) {
                    b(mediaCodec2, i, j4, jA);
                    return true;
                }
            } else if (j7 < 30000) {
                if (j7 > 11000) {
                    try {
                        Thread.sleep((j7 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                b(mediaCodec2, i, j4);
                return true;
            }
        }
        return false;
    }

    public void a(MediaCodec mediaCodec, int i, long j) {
        d0.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        d0.a();
        d(1);
    }

    public boolean a(MediaCodec mediaCodec, int i, long j, long j2) throws com.smartdigimkt.w3.g {
        int iB = b(j2);
        if (iB == 0) {
            return false;
        }
        this.W0.i++;
        d(this.G1 + iB);
        x();
        return true;
    }

    private static void a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    private static void a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    public MediaFormat a(m mVar, b bVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", mVar.f);
        mediaFormat.setInteger("width", mVar.k);
        mediaFormat.setInteger("height", mVar.l);
        com.smartdigimkt.d4.e.a(mediaFormat, mVar.h);
        com.smartdigimkt.d4.e.a(mediaFormat, "frame-rate", mVar.m);
        com.smartdigimkt.d4.e.a(mediaFormat, "rotation-degrees", mVar.n);
        com.smartdigimkt.d4.e.a(mediaFormat, mVar.r);
        mediaFormat.setInteger("max-width", bVar.a);
        mediaFormat.setInteger("max-height", bVar.b);
        com.smartdigimkt.d4.e.a(mediaFormat, "max-input-size", bVar.c);
        if (f0.a >= 23) {
            mediaFormat.setInteger("priority", 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            a(mediaFormat, i);
        }
        return mediaFormat;
    }

    public b a(com.smartdigimkt.d4.a aVar, m mVar, m[] mVarArr) throws d.c {
        Point pointA;
        int iMax = mVar.k;
        int iMax2 = mVar.l;
        int iB = b(aVar, mVar);
        if (mVarArr.length == 1) {
            return new b(iMax, iMax2, iB);
        }
        boolean z = false;
        for (m mVar2 : mVarArr) {
            if (a(aVar.d, mVar, mVar2)) {
                int i = mVar2.k;
                z |= i == -1 || mVar2.l == -1;
                iMax = Math.max(iMax, i);
                iMax2 = Math.max(iMax2, mVar2.l);
                iB = Math.max(iB, b(aVar, mVar2));
            }
        }
        if (z && (pointA = a(aVar, mVar)) != null) {
            iMax = Math.max(iMax, pointA.x);
            iMax2 = Math.max(iMax2, pointA.y);
            iB = Math.max(iB, a(aVar, mVar.f, iMax, iMax2));
        }
        return new b(iMax, iMax2, iB);
    }

    private static Point a(com.smartdigimkt.d4.a aVar, m mVar) throws d.c {
        int i = mVar.l;
        int i2 = mVar.k;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : d2) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (f0.a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointA = aVar.a(i6, i4);
                if (aVar.a(pointA.x, pointA.y, mVar.m)) {
                    return pointA;
                }
            } else {
                int iA = f0.a(i4, 16) * 16;
                int iA2 = f0.a(i5, 16) * 16;
                if (iA * iA2 <= com.smartdigimkt.d4.d.b()) {
                    int i7 = z ? iA2 : iA;
                    if (!z) {
                        iA = iA2;
                    }
                    return new Point(i7, iA);
                }
            }
        }
        return null;
    }

    private static int a(com.smartdigimkt.d4.a aVar, String str, int i, int i2) {
        int iA;
        int i3 = 4;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iA = i * i2;
                i3 = 2;
                break;
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iA = i * i2;
                break;
            case "video/avc":
                String str2 = f0.d;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(f0.c) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !aVar.f)))) {
                    iA = f0.a(i, 16) * f0.a(i2, 16) * 256;
                    i3 = 2;
                    break;
                }
                break;
        }
        return -1;
    }

    private static boolean a(boolean z, m mVar, m mVar2) {
        if (mVar.f.equals(mVar2.f) && mVar.n == mVar2.n) {
            return (z || (mVar.k == mVar2.k && mVar.l == mVar2.l)) && f0.a(mVar.r, mVar2.r);
        }
        return false;
    }
}
