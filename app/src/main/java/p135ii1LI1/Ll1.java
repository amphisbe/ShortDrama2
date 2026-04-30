package p135ii1LI1;

import ili.iILLL1;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import liLi.I1I;
import p046LIIi.ILil;
import p165lil.InterfaceC1101;
import p165lil.LL1IL;
import p165lil.iIilII1;
import p165lil.llI;
import p172ll1lLI.LlLI1;

/* JADX INFO: renamed from: i丨i1丨LI1.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final InterfaceC1101 f30738I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f30739IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f30740ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[][] f30741Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f16085IL = new Object();

    public char[][] I1I(llI lli2) throws Throwable {
        char[][] cArr;
        synchronized (this.f16085IL) {
            cArr = this.f30741Ilil;
        }
        if (cArr != null) {
            return cArr;
        }
        try {
            char[] cArrILL = LlIII.llI.ILL(this.f30739IL1Iii, null);
            if (cArrILL.length > 0) {
                char[][] cArrM1962ili11 = ILil.m1962ili11('\n', cArrILL);
                if (cArrM1962ili11.length > 1) {
                    if (("INDEX VERSION 1.131+" + this.f30738I1I.mo13234LLlI1()).equals(new String(cArrM1962ili11[0]))) {
                        return cArrM1962ili11;
                    }
                }
            }
        } catch (IOException unused) {
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("Failed to read saved index file names");
            }
        }
        return null;
    }

    public void ILil() {
        synchronized (this.f16085IL) {
            this.f30741Ilil = null;
        }
        this.f30740ILil.lLIL1();
        try {
            this.f30740ILil.IL1();
        } catch (InterruptedException unused) {
        }
        synchronized (this.f16085IL) {
            this.f30741Ilil = null;
        }
        this.f30739IL1Iii.delete();
    }

    public void Ilil(char[][] cArr) {
        synchronized (this.f16085IL) {
            this.f30741Ilil = cArr;
        }
        this.f30740ILil.IliI();
    }

    public Ll1(File file, InterfaceC1101 interfaceC1101) {
        this.f30739IL1Iii = file;
        iILLL1 iilll1M10684iIli1 = iILLL1.m10684iIli1("Updating index names", new LL1IL() { // from class: i丨i1丨LI1.ILL
            @Override // p165lil.LL1IL
            /* JADX INFO: renamed from: l丨Li1LL */
            public final void mo10376lLi1LL(llI lli2) throws Throwable {
                this.f30720IL1Iii.m11001IL(lli2);
            }
        });
        this.f30740ILil = iilll1M10684iIli1;
        iilll1M10684iIli1.mo10691ii1(true);
        this.f30738I1I = interfaceC1101;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m11001IL(llI lli2) throws Throwable {
        char[][] cArr;
        Throwable th;
        iIilII1 iiilii1M13240L11I = iIilII1.m13240L11I(lli2);
        synchronized (this.f16085IL) {
            cArr = this.f30741Ilil;
        }
        if (cArr != null) {
            iiilii1M13240L11I.m13245lIlii(cArr.length);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.f30739IL1Iii));
                try {
                    bufferedWriter.write("INDEX VERSION 1.131");
                    bufferedWriter.write(43);
                    bufferedWriter.write(this.f30738I1I.mo13234LLlI1());
                    bufferedWriter.write(10);
                    for (char[] cArr2 : cArr) {
                        iiilii1M13240L11I.iIi1(1);
                        bufferedWriter.write(cArr2);
                        bufferedWriter.write(10);
                    }
                    bufferedWriter.close();
                    synchronized (this.f16085IL) {
                        try {
                            if (this.f30741Ilil == cArr) {
                                this.f30741Ilil = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        bufferedWriter.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th = th3;
                        th = th4;
                        if (th != null) {
                            if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (IOException unused) {
                                    if (I1I.f17103ILLIi) {
                                        LlLI1.m13643iI1iI("Failed to write saved index file names", System.err);
                                    }
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                th = null;
            }
        }
    }
}
