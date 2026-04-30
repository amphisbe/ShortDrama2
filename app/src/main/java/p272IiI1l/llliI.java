package p272IiI1l;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p165lil.L1l;
import p165lil.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llliI {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public llL1ii f20382IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f34024IL1Iii = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f34023I1I = false;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f34026Ilil = 0;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f20384lLi1LL = 0;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public I11L[] f20383iILLL1 = new I11L[10];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ClassLoader f34025ILil = Thread.currentThread().getContextClassLoader();

    public final synchronized void IL1Iii(I11L i11l) {
        try {
            I11L[] i11lArr = this.f20383iILLL1;
            int length = i11lArr.length;
            if (this.f34026Ilil + 1 > length) {
                I11L[] i11lArr2 = new I11L[length * 2];
                System.arraycopy(i11lArr, 0, i11lArr2, 0, length);
                this.f20383iILLL1 = i11lArr2;
            }
            I11L[] i11lArr3 = this.f20383iILLL1;
            int i = this.f34026Ilil;
            this.f34026Ilil = i + 1;
            i11lArr3[i] = i11l;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void ILil() {
        try {
            int i = this.f34024IL1Iii - 1;
            this.f34024IL1Iii = i;
            if (i < 0) {
                if (llL1ii.f20386llL1ii) {
                    LlLLL.m13237lLi1LL(false, Integer.toString(i));
                }
                this.f34024IL1Iii = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void Ilil() {
        try {
            int i = this.f34024IL1Iii + 1;
            this.f34024IL1Iii = i;
            if (i > this.f34026Ilil) {
                if (llL1ii.f20386llL1ii) {
                    LlLLL.m13237lLi1LL(false, String.valueOf(Integer.toString(i)) + AbstractJsonLexerKt.COMMA + this.f34026Ilil);
                }
                this.f34024IL1Iii = this.f34026Ilil;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized void m17089IL(I11L i11l) {
        if (m17092iILLL1(i11l) && llL1ii.f20386llL1ii) {
            llL1ii.m17095lLi1LL("worker removed from pool: " + i11l);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final synchronized void m17091L11I(long j) {
        int i;
        this.f20384lLi1LL++;
        this.f34024IL1Iii--;
        if (llL1ii.f20386llL1ii) {
            llL1ii.m17095lLi1LL("worker sleeping for: " + j + "ms");
        }
        try {
            try {
                wait(j);
                this.f20384lLi1LL--;
                i = this.f34024IL1Iii;
            } catch (Throwable th) {
                this.f20384lLi1LL--;
                this.f34024IL1Iii++;
                throw th;
            }
        } catch (InterruptedException unused) {
            if (llL1ii.f20386llL1ii) {
                llL1ii.m17095lLi1LL("worker interrupted while waiting... :-|");
            }
            this.f20384lLi1LL--;
            i = this.f34024IL1Iii;
        }
        this.f34024IL1Iii = i + 1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final synchronized boolean m17092iILLL1(I11L i11l) {
        int i = 0;
        while (true) {
            I11L[] i11lArr = this.f20383iILLL1;
            if (i >= i11lArr.length) {
                return false;
            }
            if (i11lArr[i] == i11l) {
                System.arraycopy(i11lArr, i + 1, i11lArr, i, (this.f34026Ilil - i) - 1);
                I11L[] i11lArr2 = this.f20383iILLL1;
                int i2 = this.f34026Ilil - 1;
                this.f34026Ilil = i2;
                i11lArr2[i2] = null;
                return true;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m17093lLi1LL() {
        if (this.f20384lLi1LL > 0) {
            notify();
            return;
        }
        if (this.f34024IL1Iii >= this.f34026Ilil) {
            I11L i11l = new I11L(this);
            i11l.setDaemon(this.f34023I1I);
            IL1Iii(i11l);
            if (llL1ii.f20386llL1ii) {
                llL1ii.m17095lLi1LL("worker added to pool: " + i11l);
            }
            i11l.start();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:50:0x0083
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public p272IiI1l.IL m17094il(p272IiI1l.I11L r14) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p272IiI1l.llliI.m17094il(丨丨Ii丨I1l.I11L):丨丨Ii丨I1l.I丨L");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m17090IiL(boolean z) {
        this.f34023I1I = z;
    }

    public llliI(llL1ii lll1ii) {
        this.f20382IL = lll1ii;
    }

    public void I1I(IL il2, L1l l1l) {
        try {
            if (il2.L1li1() != null) {
                this.f20382IL.m17099Ll1().m17056IiL(Thread.currentThread(), il2.L1li1());
            }
            this.f20382IL.m17100L11I(il2, l1l, true);
            this.f20382IL.f34032ILil.IL1Iii(il2);
            ILil();
        } catch (Throwable th) {
            ILil();
            throw th;
        }
    }
}
