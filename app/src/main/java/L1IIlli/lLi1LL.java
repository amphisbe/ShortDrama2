package L1IIlli;

import Il1iLLi.C1189lL;
import Il1iLLi.LiL1;
import LlIII.I11L;
import LlIII.llI;
import java.io.OutputStream;
import java.io.PrintWriter;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilationUnit;
import p185lil.IIi;
import p18811.AbstractC3760il;
import p18811.IL;
import p259llii.iILLL1;

/* JADX INFO: renamed from: L1IIlli.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lLi1LL implements p18811.ILL {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static boolean f1069ili11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f1070I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public PrintWriter f1071IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public C3742il f1072ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public IL f1073L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f22156LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p234LI.LlLI1 f1074LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f22157i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public L11I[] f1075iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f22158iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public iILLL1 f1076ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public p18811.lLi1LL f1077lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f1078li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public L11I f1079;

    public lLi1LL(InterfaceC1119 interfaceC1119, InterfaceC1230il interfaceC1230il, IL il2, L11I l11i, ILL ill) {
        this(interfaceC1119, interfaceC1230il, il2, l11i, ill, null, null);
    }

    @Override // p18811.ILL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public /* synthetic */ void mo1634IL(l lVar, C3742il c3742il) {
        AbstractC3760il.IL1Iii(this, lVar, c3742il);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public L11I mo1636Ll1(L11I l11i, lIlii lilii, boolean z, boolean z2, boolean z3) throws Throwable {
        try {
            if (l11i == null) {
                this.f1078li11 = 0;
                m1638iILLL1(new lIlii[]{lilii});
                int i = 0;
                while (true) {
                    if (i >= this.f1070I1L11L) {
                        break;
                    }
                    L11I l11i2 = this.f1075iI1iI[i];
                    if (l11i2 != null && l11i2.f18235Ill.f22099Ilil == lilii) {
                        l11i = l11i2;
                        break;
                    }
                    i++;
                }
                if (l11i == null) {
                    l11i = this.f1075iI1iI[0];
                }
            } else {
                this.f1072ILLIi.m14929iILLL1(l11i, null);
                this.f1072ILLIi.m14955il();
            }
            this.f1072ILLIi.f18606ILlLl = l11i;
            this.f1076ill.Il1iLLi(l11i);
            C1189lL c1189lL = l11i.f32303LIL;
            if (c1189lL != null) {
                c1189lL.m939iIL();
                C1189lL c1189lL2 = l11i.f32303LIL;
                if (c1189lL2 != null && z) {
                    c1189lL2.lILi1lLl(this.f1072ILLIi.li());
                }
                l11i.m14612iILiiLl();
                if (z2) {
                    l11i.m14606LlLiLL();
                }
                if (z3) {
                    l11i.L1iI1();
                }
                l11i.m14616i11i();
            }
            L11I[] l11iArr = this.f1075iI1iI;
            if (l11iArr != null) {
                l11iArr[0] = null;
            }
            this.f1079.IL1Iii(l11i.f18235Ill.m1568lIlii());
            return l11i;
        } catch (Error e) {
            e = e;
            mo1635IiL(e, l11i, null);
            throw e;
        } catch (AbortCompilation e2) {
            mo1637L11I(e2, l11i);
            return l11i == null ? this.f1075iI1iI[0] : l11i;
        } catch (RuntimeException e3) {
            e = e3;
            mo1635IiL(e, l11i, null);
            throw e;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1638iILLL1(lIlii[] liliiArr) {
        int length = liliiArr.length;
        this.f1070I1L11L = 0;
        this.f1075iI1iI = new L11I[length];
        ILL(liliiArr, length);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public L11I m1639lIiI(lIlii lilii, boolean z, boolean z2, boolean z3) {
        return mo1636Ll1(null, lilii, z, z2, z3);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m1640lLi1LL(lIlii lilii, L11I l11i) {
        try {
            L11I[] l11iArr = this.f1075iI1iI;
            if (l11iArr == null) {
                return;
            }
            int length = l11iArr.length;
            int i = this.f1070I1L11L;
            if (i == length) {
                L11I[] l11iArr2 = new L11I[length * 2];
                this.f1075iI1iI = l11iArr2;
                System.arraycopy(l11iArr, 0, l11iArr2, 0, i);
            }
            L11I[] l11iArr3 = this.f1075iI1iI;
            int i2 = this.f1070I1L11L;
            this.f1070I1L11L = i2 + 1;
            l11iArr3[i2] = l11i;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract void mo1641il();

    public lLi1LL(InterfaceC1119 interfaceC1119, InterfaceC1230il interfaceC1230il, IL il2, L11I l11i, ILL ill, PrintWriter printWriter, p046LIIi.I1I i1i) {
        this.f22156LLL = 1;
        this.f1078li11 = -1;
        this.f22158iIilII1 = 0;
        this.f22157i1 = true;
        this.f1073L11 = il2;
        this.f1079 = l11i;
        this.f1074LlIl = new p234LI.LlLI1(interfaceC1230il, this.f1073L11, ill);
        this.f1072ILLIi = new C3742il(this, this.f1073L11, this.f1074LlIl, interfaceC1119);
        this.f1071IIiI = printWriter == null ? new PrintWriter((OutputStream) System.out, true) : printWriter;
        this.f1077lliiI1 = new p18811.lLi1LL();
        mo1641il();
    }

    @Override // p18811.ILL
    public void I1I(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        if (this.f1073L11.f19123lIiI) {
            this.f1071IIiI.println(I11L.IL1Iii(I11L.f23131Ilil, new String(lil.getName())));
        }
        liL1.f21609Ll.m14924LlLLL(lil, liL1, iL1Iii);
    }

    @Override // p18811.ILL
    public void ILil(lIlii lilii, org.greenrobot.eclipse.jdt.internal.compiler.env.IL1Iii iL1Iii) {
        int i = this.f1070I1L11L;
        IL il2 = new IL(lilii, i, i, this.f1073L11.f19126llL1ii);
        il2.f22094I11li1 = true;
        try {
            if (this.f1073L11.f19123lIiI) {
                String strValueOf = String.valueOf(this.f1070I1L11L + 1);
                this.f1071IIiI.println(I11L.I1I(I11L.f2009IL, new String[]{strValueOf, strValueOf, new String(lilii.getFileName())}));
            }
            L11I l11iM16788l1Ii = this.f1070I1L11L < this.f1078li11 ? this.f1076ill.m16788l1Ii(lilii, il2) : this.f1076ill.m16875Il1(lilii, il2);
            this.f1072ILLIi.m14929iILLL1(l11iM16788l1Ii, iL1Iii);
            m1640lLi1LL(lilii, l11iM16788l1Ii);
            this.f1072ILLIi.ILL(l11iM16788l1Ii);
        } catch (AbortCompilationUnit e) {
            if (il2.f22099Ilil != lilii) {
                throw e;
            }
            this.f1079.IL1Iii(il2.m1568lIlii());
        }
    }

    public final void Ilil(lIlii[] liliiArr, int i) {
        IL il2 = this.f1073L11;
        if (il2.f19114iI1LI) {
            try {
                if (il2.f19110L11I != LlILli11.iILLL1.ILil()) {
                    this.f1074LlIl.I11li1(IL.LlLI1(this.f1073L11.f19110L11I), IL.ILil());
                }
            } catch (AbortCompilation e) {
                if (e.compilationResult == null) {
                    e.compilationResult = new IL(liliiArr[0], 0, i, this.f1073L11.f19126llL1ii);
                }
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo1635IiL(Throwable th, L11I l11i, IL il2) {
        int i;
        L11I l11i2;
        if (il2 == null && l11i != null) {
            il2 = l11i.f18235Ill;
        }
        if (il2 == null && (l11i2 = this.f1072ILLIi.f18606ILlLl) != null) {
            il2 = l11i2.f18235Ill;
        }
        if (il2 == null) {
            synchronized (this) {
                try {
                    L11I[] l11iArr = this.f1075iI1iI;
                    if (l11iArr != null && (i = this.f1070I1L11L) > 0) {
                        il2 = l11iArr[i - 1].f18235Ill;
                    }
                } finally {
                }
            }
        }
        if (il2 != null) {
            String[] strArr = {I11L.IL1Iii(I11L.f2017lLi1LL, llI.m2510L11I(th))};
            il2.m1567lIiI(this.f1074LlIl.I1I(il2.m1566iILLL1(), 0, strArr, strArr, 1, 0, 0, 0, 0), l11i, true);
            if (!il2.f22101LlLI1) {
                this.f1079.IL1Iii(il2.m1568lIlii());
                return;
            }
        }
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo1637L11I(AbortCompilation abortCompilation, L11I l11i) {
        int i;
        L11I l11i2;
        if (abortCompilation.isSilent) {
            RuntimeException runtimeException = abortCompilation.silentException;
            if (runtimeException != null) {
                throw runtimeException;
            }
            return;
        }
        IL il2 = abortCompilation.compilationResult;
        if (il2 == null && l11i != null) {
            il2 = l11i.f18235Ill;
        }
        if (il2 == null && (l11i2 = this.f1072ILLIi.f18606ILlLl) != null) {
            il2 = l11i2.f18235Ill;
        }
        if (il2 == null) {
            synchronized (this) {
                try {
                    L11I[] l11iArr = this.f1075iI1iI;
                    if (l11iArr != null && (i = this.f1070I1L11L) > 0) {
                        il2 = l11iArr[i - 1].f18235Ill;
                    }
                } finally {
                }
            }
        }
        if (il2 == null || il2.f22101LlLI1) {
            abortCompilation.printStackTrace();
            return;
        }
        p046LIIi.IL1Iii iL1Iii = abortCompilation.problem;
        if (iL1Iii != null) {
            p046LIIi.IL1Iii[] iL1IiiArr = il2.f22096IL1Iii;
            int i2 = 0;
            while (true) {
                if (i2 >= il2.f22095I1I) {
                    if (iL1Iii instanceof p234LI.IL1Iii) {
                        ((p234LI.IL1Iii) iL1Iii).m15856il(il2.m1566iILLL1());
                    }
                    il2.m1567lIiI(iL1Iii, l11i, true);
                } else if (iL1IiiArr[i2] == iL1Iii) {
                    break;
                } else {
                    i2++;
                }
            }
        } else {
            Throwable th = abortCompilation.exception;
            if (th != null) {
                mo1635IiL(th, null, il2);
                return;
            }
        }
        if (il2.f22101LlLI1) {
            return;
        }
        this.f1079.IL1Iii(il2.m1568lIlii());
    }

    public void ILL(lIlii[] liliiArr, int i) {
        IL il2;
        L11I l11iM16875Il1;
        Ilil(liliiArr, i);
        if (!this.f22157i1 && i >= 10) {
            this.f1076ill.f20233ili = new RunnableC1228ILl(liliiArr, i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            try {
                try {
                    if (this.f1073L11.f19123lIiI) {
                        this.f1071IIiI.println(I11L.I1I(I11L.f2009IL, new String[]{String.valueOf(i2 + 1), String.valueOf(i), new String(liliiArr[i2].getFileName())}));
                    }
                    il2 = new IL(liliiArr[i2], i2, i, this.f1073L11.f19126llL1ii);
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (this.f1070I1L11L < this.f1078li11) {
                            l11iM16875Il1 = this.f1076ill.m16788l1Ii(liliiArr[i2], il2);
                        } else {
                            l11iM16875Il1 = this.f1076ill.m16875Il1(liliiArr[i2], il2);
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        this.f1077lliiI1.f19171L11 += jCurrentTimeMillis2 - jCurrentTimeMillis;
                        this.f1072ILLIi.m14929iILLL1(l11iM16875Il1, null);
                        this.f1077lliiI1.f19172LlIl += System.currentTimeMillis() - jCurrentTimeMillis2;
                        m1640lLi1LL(liliiArr[i2], l11iM16875Il1);
                        IIi iIi = l11iM16875Il1.f32300I1LI11;
                        if (iIi != null) {
                            il2.Lil(iIi.f32001I1LI11);
                        }
                        liliiArr[i2] = null;
                    } catch (AbortCompilation e) {
                        e = e;
                        if (e.compilationResult == null) {
                            e.compilationResult = il2;
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    liliiArr[i2] = null;
                    throw th;
                }
            } catch (AbortCompilation e2) {
                e = e2;
                il2 = null;
            }
        }
        RunnableC1228ILl runnableC1228ILl = this.f1076ill.f20233ili;
        if (runnableC1228ILl != null) {
            runnableC1228ILl.ILil();
            this.f1076ill.f20233ili = null;
        }
        this.f1072ILLIi.m14955il();
    }
}
