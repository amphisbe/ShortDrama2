package com.smartdigimkt.j7;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class b {
    private static final String f = "CountDownTimerExt";
    private CountDownTimer a;
    private long b;
    private boolean c = true;
    private long d;
    private long e;

    public class a extends CountDownTimer {
        public a(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            b.this.e();
            b.this.i();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            b.this.c(j);
            b.this.a(j);
        }
    }

    public abstract void a(long j);

    public final void a(boolean z) {
        this.c = z;
    }

    public final void b(long j) {
        this.d = j;
    }

    public final void c(long j) {
        this.e = j;
    }

    public abstract void e();

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.e;
    }

    public final boolean c() {
        return !this.c;
    }

    public final boolean d() {
        return this.c;
    }

    public final void f() {
        if (this.c) {
            return;
        }
        try {
            this.a.cancel();
        } catch (Throwable unused) {
        }
        this.c = true;
    }

    public final void h() throws Throwable {
        a(this.e, this.b);
    }

    public final void i() {
        try {
            this.a.cancel();
        } catch (Throwable unused) {
        }
        this.c = true;
        this.e = this.d;
    }

    public b(long j, long j2) {
        this.b = j2;
        this.d = j;
        this.e = j;
    }

    public final void a(long j, long j2, long j3) throws Throwable {
        this.d = j;
        this.e = j2;
        this.b = j3;
        h();
    }

    public final void g() throws Throwable {
        if (!c()) {
            a(this.e, this.b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void a(long r7, long r9) throws java.lang.Throwable {
        /*
            r6 = this;
            monitor-enter(r6)
            r6.e = r7     // Catch: java.lang.Throwable -> L39
            r6.b = r9     // Catch: java.lang.Throwable -> L39
            long r7 = r6.d     // Catch: java.lang.Throwable -> L39
            r0 = 0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 <= 0) goto L3c
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 <= 0) goto L3c
            boolean r7 = r6.c     // Catch: java.lang.Throwable -> L39
            if (r7 != 0) goto L1d
            r6.i()     // Catch: java.lang.Throwable -> L19
            goto L1d
        L19:
            r0 = move-exception
            r7 = r0
            r1 = r6
            goto L3f
        L1d:
            boolean r7 = r6.c     // Catch: java.lang.Throwable -> L39
            if (r7 == 0) goto L3c
            com.smartdigimkt.j7.b$a r0 = new com.smartdigimkt.j7.b$a     // Catch: java.lang.Throwable -> L39
            long r2 = r6.b()     // Catch: java.lang.Throwable -> L39
            long r4 = r6.b     // Catch: java.lang.Throwable -> L39
            r1 = r6
            r0.<init>(r2, r4)     // Catch: java.lang.Throwable -> L36
            r1.a = r0     // Catch: java.lang.Throwable -> L36
            r0.start()     // Catch: java.lang.Throwable -> L32
        L32:
            r7 = 0
            r1.c = r7     // Catch: java.lang.Throwable -> L36
            goto L3d
        L36:
            r0 = move-exception
        L37:
            r7 = r0
            goto L3f
        L39:
            r0 = move-exception
            r1 = r6
            goto L37
        L3c:
            r1 = r6
        L3d:
            monitor-exit(r6)
            return
        L3f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L36
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.j7.b.a(long, long):void");
    }
}
