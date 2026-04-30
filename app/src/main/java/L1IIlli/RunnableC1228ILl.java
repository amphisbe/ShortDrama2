package L1IIlli;

import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;

/* JADX INFO: renamed from: L1IIlli.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class RunnableC1228ILl implements Runnable {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f996I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f997IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Throwable f998ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public lIlii[] f999L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Thread[] f22091LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public char[][] f1000LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[] f1001iI1iI = new char[0];

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lIlii[] f1002ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f1003lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f1004;

    public synchronized void ILil() {
        this.f22091LLL = null;
        notifyAll();
    }

    public char[] IL1Iii(lIlii lilii) {
        char[] cArr;
        Thread[] threadArr = this.f22091LLL;
        if (threadArr == null || this.f1002ill.length == 0) {
            Throwable th = this.f998ILLIi;
            if (th == null) {
                return lilii.Lil();
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw ((RuntimeException) th);
        }
        boolean z = this.f996I1L11L == threadArr.length;
        synchronized (this) {
            try {
                lIlii[] liliiArr = this.f999L11;
                int i = this.f997IIiI;
                cArr = null;
                if (lilii == liliiArr[i]) {
                    char[] cArr2 = this.f1000LlIl[i];
                    while (true) {
                        if (cArr2 == this.f1001iI1iI || cArr2 == null) {
                            this.f1000LlIl[this.f997IIiI] = null;
                            try {
                                wait(250L);
                            } catch (InterruptedException unused) {
                            }
                            Throwable th2 = this.f998ILLIi;
                            if (th2 != null) {
                                if (th2 instanceof Error) {
                                    throw ((Error) th2);
                                }
                                throw ((RuntimeException) th2);
                            }
                            cArr2 = this.f1000LlIl[this.f997IIiI];
                        } else {
                            lIlii[] liliiArr2 = this.f999L11;
                            int i2 = this.f997IIiI;
                            liliiArr2[i2] = null;
                            char[][] cArr3 = this.f1000LlIl;
                            cArr3[i2] = null;
                            int i3 = i2 + 1;
                            this.f997IIiI = i3;
                            if (i3 >= cArr3.length) {
                                this.f997IIiI = 0;
                            }
                            if (this.f996I1L11L > 0) {
                                notify();
                            }
                            cArr = cArr2;
                        }
                    }
                } else {
                    int length = this.f1002ill.length;
                    int i4 = 0;
                    while (i4 < length && this.f1002ill[i4] != lilii) {
                        i4++;
                    }
                    if (i4 == this.f1002ill.length) {
                        this.f1002ill = new lIlii[0];
                    } else if (i4 >= this.f1004) {
                        this.f1004 = i4 + 5;
                        this.f997IIiI = 0;
                        this.f1003lliiI1 = 0;
                        this.f999L11 = new lIlii[15];
                        this.f1000LlIl = new char[15][];
                        notifyAll();
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z) {
            Thread.yield();
        }
        return cArr != null ? cArr : lilii.Lil();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        lIlii lilii;
        while (this.f22091LLL != null && this.f1004 < this.f1002ill.length) {
            try {
                synchronized (this) {
                    try {
                        if (this.f22091LLL == null) {
                            return;
                        }
                        do {
                            lIlii[] liliiArr = this.f999L11;
                            i = this.f1003lliiI1;
                            if (liliiArr[i] == null) {
                                int i2 = this.f1004;
                                lIlii[] liliiArr2 = this.f1002ill;
                                if (i2 >= liliiArr2.length) {
                                    return;
                                }
                                this.f1004 = i2 + 1;
                                lilii = liliiArr2[i2];
                                int i3 = i + 1;
                                this.f1003lliiI1 = i3;
                                char[][] cArr = this.f1000LlIl;
                                if (i3 >= cArr.length) {
                                    this.f1003lliiI1 = 0;
                                }
                                liliiArr[i] = lilii;
                                cArr[i] = this.f1001iI1iI;
                            } else {
                                this.f996I1L11L++;
                                try {
                                    wait(250L);
                                } catch (InterruptedException unused) {
                                }
                                this.f996I1L11L--;
                            }
                        } while (this.f22091LLL != null);
                        return;
                    } finally {
                    }
                }
                char[] cArrLil = lilii.Lil();
                synchronized (this) {
                    try {
                        if (this.f999L11[i] == lilii) {
                            if (this.f1000LlIl[i] == null) {
                                notifyAll();
                            }
                            this.f1000LlIl[i] = cArrLil;
                        }
                    } finally {
                    }
                }
            } catch (Error | RuntimeException e) {
                synchronized (this) {
                    this.f998ILLIi = e;
                    ILil();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RunnableC1228ILl(org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii[] r7, int r8) {
        /*
            r6 = this;
            r6.<init>()
            r0 = 0
            char[] r1 = new char[r0]
            r6.f1001iI1iI = r1
            r1 = 1
            r2 = 15
            java.lang.String r3 = "java.lang.Runtime"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = "availableProcessors"
            r5 = 0
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> L2c
            if (r3 == 0) goto L2c
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r3 = r3.invoke(r4, r5)     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L2c
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L2c
            int r3 = r3 + r1
            r4 = 2
            if (r3 >= r4) goto L2e
        L2c:
            r3 = r0
            goto L31
        L2e:
            if (r3 <= r2) goto L31
            r3 = r2
        L31:
            if (r3 <= 0) goto L74
            monitor-enter(r6)
            org.greenrobot.eclipse.jdt.internal.compiler.env.lI丨lii[] r4 = new org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii[r8]     // Catch: java.lang.Throwable -> L56
            r6.f1002ill = r4     // Catch: java.lang.Throwable -> L56
            java.lang.System.arraycopy(r7, r0, r4, r0, r8)     // Catch: java.lang.Throwable -> L56
            r7 = 5
            r6.f1004 = r7     // Catch: java.lang.Throwable -> L56
            org.greenrobot.eclipse.jdt.internal.compiler.env.lI丨lii[] r7 = new org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii[r2]     // Catch: java.lang.Throwable -> L56
            r6.f999L11 = r7     // Catch: java.lang.Throwable -> L56
            char[][] r7 = new char[r2][]     // Catch: java.lang.Throwable -> L56
            r6.f1000LlIl = r7     // Catch: java.lang.Throwable -> L56
            r6.f997IIiI = r0     // Catch: java.lang.Throwable -> L56
            r6.f1003lliiI1 = r0     // Catch: java.lang.Throwable -> L56
            r6.f996I1L11L = r0     // Catch: java.lang.Throwable -> L56
            java.lang.Thread[] r7 = new java.lang.Thread[r3]     // Catch: java.lang.Throwable -> L56
            r6.f22091LLL = r7     // Catch: java.lang.Throwable -> L56
        L50:
            int r3 = r3 + (-1)
            if (r3 >= 0) goto L58
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            goto L74
        L56:
            r7 = move-exception
            goto L72
        L58:
            java.lang.Thread[] r7 = r6.f22091LLL     // Catch: java.lang.Throwable -> L56
            java.lang.Thread r8 = new java.lang.Thread     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "Compiler Source File Reader"
            r8.<init>(r6, r0)     // Catch: java.lang.Throwable -> L56
            r7[r3] = r8     // Catch: java.lang.Throwable -> L56
            java.lang.Thread[] r7 = r6.f22091LLL     // Catch: java.lang.Throwable -> L56
            r7 = r7[r3]     // Catch: java.lang.Throwable -> L56
            r7.setDaemon(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.Thread[] r7 = r6.f22091LLL     // Catch: java.lang.Throwable -> L56
            r7 = r7[r3]     // Catch: java.lang.Throwable -> L56
            r7.start()     // Catch: java.lang.Throwable -> L56
            goto L50
        L72:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            throw r7
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.RunnableC1228ILl.<init>(org.greenrobot.eclipse.jdt.internal.compiler.env.lI丨lii[], int):void");
    }
}
