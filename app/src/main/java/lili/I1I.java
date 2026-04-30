package liLi;

import ili.iILLL1;
import p165lil.L1l;
import p165lil.li11;
import p165lil.llI;
import p172ll1lLI.L11I;
import p172ll1lLI.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I1I implements Runnable {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static boolean f17103ILLIi;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Thread f17105IIiI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public iILLL1 f17110lliiI1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil[] f17109ill = new ILil[10];

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f17111 = 0;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f17106L11 = -1;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f17107LlIl = false;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f31291LLL = 1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f17108iI1iI = false;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f17104I1L11L = 0;

    public class IL1Iii extends iILLL1 {
        public IL1Iii(String str) {
            super(str);
        }

        @Override // p272IiI1l.IL
        /* JADX INFO: renamed from: 丨丨l丨1L */
        public L1l mo1684l1L(llI lli2) {
            ILil iLilI1I = I1I.this.I1I();
            while (!lli2.isCanceled() && iLilI1I != null) {
                StringBuffer stringBuffer = new StringBuffer(L11I.f17500IillIi);
                stringBuffer.append(L11I.m13661IiL(L11I.f31660li, iLilI1I.Ilil(), Integer.toString(I1I.this.ILil())));
                String string = stringBuffer.toString();
                lli2.IL1Iii(string);
                Lli(string);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
                iLilI1I = I1I.this.I1I();
            }
            return li11.f17220lLi1LL;
        }
    }

    public synchronized ILil I1I() {
        int i;
        if (this.f31291LLL <= 0 || (i = this.f17111) > this.f17106L11) {
            return null;
        }
        return this.f17109ill[i];
    }

    public void IL1Iii() {
        this.f17108iI1iI = true;
    }

    public abstract String ILL();

    public synchronized int ILil() {
        return this.f17108iI1iI ? 1 + (this.f17106L11 - this.f17111) : 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m13155IL() {
        this.f31291LLL--;
        if (f17103ILLIi) {
            LlLI1.LLL("DISABLING background indexing");
        }
    }

    /* JADX INFO: renamed from: I丨iL */
    public synchronized void mo11043IiL() {
        int i = this.f17111;
        int i2 = this.f17106L11;
        if (i <= i2) {
            ILil[] iLilArr = this.f17109ill;
            int i3 = i + 1;
            this.f17111 = i3;
            iLilArr[i] = null;
            if (i3 > i2) {
                this.f17111 = 0;
                this.f17106L11 = -1;
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized void m13156Ll1(ILil iLil) {
        try {
            iLil.ILil();
            ILil[] iLilArr = this.f17109ill;
            int length = iLilArr.length;
            int i = this.f17106L11 + 1;
            this.f17106L11 = i;
            if (i == length) {
                int i2 = this.f17111;
                int i3 = i - i2;
                this.f17106L11 = i3;
                if (i3 >= 50 || i3 >= i2) {
                    ILil[] iLilArr2 = new ILil[length * 2];
                    this.f17109ill = iLilArr2;
                    System.arraycopy(iLilArr, i2, iLilArr2, 0, i3);
                } else {
                    System.arraycopy(iLilArr, i2, iLilArr, 0, i3);
                    for (int i4 = this.f17111; i4 < length; i4++) {
                        this.f17109ill[i4] = null;
                    }
                }
                this.f17111 = 0;
            }
            this.f17109ill[this.f17106L11] = iLil;
            if (f17103ILLIi) {
                LlLI1.LLL("REQUEST   background job - " + iLil);
                LlLI1.LLL("AWAITING JOBS count: " + ILil());
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I */
    public abstract void mo11051L11I(long j);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized boolean m13157iILLL1(ILil iLil) {
        for (int i = this.f17106L11; i > this.f17111; i--) {
            if (iLil.equals(this.f17109ill[i])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m13158lLi1LL() {
        try {
            this.f31291LLL++;
            if (f17103ILLIi) {
                LlLI1.LLL("ENABLING  background indexing");
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void Ilil(String str) {
        ILil iLilI1I;
        if (f17103ILLIi) {
            LlLI1.LLL("DISCARD   background job family - " + str);
        }
        try {
            synchronized (this) {
                iLilI1I = I1I();
                m13155IL();
            }
            if (iLilI1I != null && (str == null || iLilI1I.IL1Iii(str))) {
                iLilI1I.cancel();
                while (this.f17105IIiI != null && this.f17107LlIl) {
                    try {
                        if (f17103ILLIi) {
                            LlLI1.LLL("-> waiting end of current background job - " + iLilI1I);
                        }
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            synchronized (this) {
                int i = -1;
                for (int i2 = this.f17111; i2 <= this.f17106L11; i2++) {
                    ILil[] iLilArr = this.f17109ill;
                    ILil iLil = iLilArr[i2];
                    if (iLil != null) {
                        iLilArr[i2] = null;
                        if (str == null || iLil.IL1Iii(str)) {
                            if (f17103ILLIi) {
                                LlLI1.LLL("-> discarding background job  - " + iLil);
                            }
                            iLil.cancel();
                        } else {
                            i++;
                            this.f17109ill[i] = iLil;
                        }
                    }
                }
                this.f17111 = 0;
                this.f17106L11 = i;
            }
            m13158lLi1LL();
            if (f17103ILLIi) {
                LlLI1.LLL("DISCARD   DONE with background job family - " + str);
            }
        } catch (Throwable th) {
            m13158lLi1LL();
            throw th;
        }
    }

    /* JADX INFO: renamed from: lIi丨I */
    public void mo11057lIiI() {
        Thread thread;
        if (f17103ILLIi) {
            LlLI1.LLL("Reset");
        }
        synchronized (this) {
            thread = this.f17105IIiI;
        }
        if (thread != null) {
            Ilil(null);
            return;
        }
        synchronized (this) {
            Thread thread2 = new Thread(this, ILL());
            this.f17105IIiI = thread2;
            thread2.setDaemon(true);
            this.f17105IIiI.setPriority(4);
            this.f17105IIiI.setContextClassLoader(getClass().getClassLoader());
            this.f17105IIiI.start();
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append("Enable count:");
        stringBuffer.append(this.f31291LLL);
        stringBuffer.append('\n');
        int i = (this.f17106L11 - this.f17111) + 1;
        stringBuffer.append("Jobs in queue:");
        stringBuffer.append(i);
        stringBuffer.append('\n');
        for (int i2 = 0; i2 < i && i2 < 15; i2++) {
            stringBuffer.append(i2);
            stringBuffer.append(" - job[" + i2 + "]: ");
            stringBuffer.append(this.f17109ill[this.f17111 + i2]);
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
    
        monitor-enter(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        r17.f17104I1L11L -= r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        monitor-exit(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r6 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        if (r8 <= (-1)) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if (r6.isAlive() == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        r6.setPriority(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m13159il(liLi.ILil r18, int r19, p165lil.llI r20) {
        /*
            Method dump skipped, instruction units count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: liLi.I1I.m13159il(liLi.ILil, int, li丨l.llI):boolean");
    }

    @Override // java.lang.Runnable
    public void run() {
        IL1Iii();
        try {
            this.f17110lliiI1 = null;
            long jCurrentTimeMillis = -1;
            while (this.f17105IIiI != null) {
                try {
                    synchronized (this) {
                        try {
                            if (this.f17105IIiI != null) {
                                ILil iLilI1I = I1I();
                                if (iLilI1I == null) {
                                    iILLL1 iilll1 = this.f17110lliiI1;
                                    if (iilll1 != null) {
                                        iilll1.lLIL1();
                                        this.f17110lliiI1 = null;
                                    }
                                    if (jCurrentTimeMillis < 0) {
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                    } else {
                                        mo11051L11I(System.currentTimeMillis() - jCurrentTimeMillis);
                                    }
                                    wait();
                                } else {
                                    jCurrentTimeMillis = -1;
                                }
                                if (iLilI1I == null) {
                                    mo11051L11I(System.currentTimeMillis() - jCurrentTimeMillis);
                                    Thread.sleep(500L);
                                } else {
                                    if (f17103ILLIi) {
                                        LlLI1.LLL(String.valueOf(ILil()) + " awaiting jobs");
                                        LlLI1.LLL("STARTING background job - " + iLilI1I);
                                    }
                                    try {
                                        this.f17107LlIl = true;
                                        if (this.f17110lliiI1 == null) {
                                            IL1Iii iL1Iii = new IL1Iii(L11I.m13661IiL(L11I.f17500IillIi, "", ""));
                                            this.f17110lliiI1 = iL1Iii;
                                            iL1Iii.mo10685LIIlL(30);
                                            this.f17110lliiI1.mo10691ii1(true);
                                            this.f17110lliiI1.IliI();
                                        }
                                        iLilI1I.I1I(null);
                                        this.f17107LlIl = false;
                                        if (f17103ILLIi) {
                                            LlLI1.LLL("FINISHED background job - " + iLilI1I);
                                        }
                                        mo11043IiL();
                                        if (this.f17104I1L11L == 0 && iLilI1I.mo2227IL()) {
                                            if (f17103ILLIi) {
                                                LlLI1.LLL("WAITING after job - " + iLilI1I);
                                            }
                                            Thread.sleep(5L);
                                        }
                                    } catch (Throwable th) {
                                        this.f17107LlIl = false;
                                        if (f17103ILLIi) {
                                            LlLI1.LLL("FINISHED background job - " + iLilI1I);
                                        }
                                        mo11043IiL();
                                        if (this.f17104I1L11L == 0 && iLilI1I.mo2227IL()) {
                                            if (f17103ILLIi) {
                                                LlLI1.LLL("WAITING after job - " + iLilI1I);
                                            }
                                            Thread.sleep(5L);
                                        }
                                        throw th;
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        } catch (Error e) {
            if (this.f17105IIiI != null && !(e instanceof ThreadDeath)) {
                LlLI1.m13657(e, "Background Indexer Crash Recovery");
                Ilil(null);
                this.f17105IIiI = null;
                mo11057lIiI();
            }
            throw e;
        } catch (RuntimeException e2) {
            if (this.f17105IIiI != null) {
                LlLI1.m13657(e2, "Background Indexer Crash Recovery");
                Ilil(null);
                this.f17105IIiI = null;
                mo11057lIiI();
            }
            throw e2;
        }
    }
}
