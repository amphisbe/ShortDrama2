package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.lIiI;
import com.applovin.shadow.okio.L11I;
import iiiL.C3377ill;
import iiiL.IIi;
import iiiL.LI11;
import iiiL.iI1L1Ll;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p172ll1lLI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iIlLiL extends Lil implements InterfaceC3740LLlI1 {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final ThreadLocal f18757I = new ThreadLocal();

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public String f18758LlLiLL;

    public class IL1Iii implements lIiI.ILil {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ lLi1LL f32721ILil;

        public IL1Iii(lLi1LL lli1ll) {
            this.f32721ILil = lli1ll;
        }

        public FileVisitResult Ilil(Path path, String str) {
            return !iIlLiL.this.f18758LlLiLL.equals(str) ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public FileVisitResult m15115IL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            iIlLiL.this.lLi(this.f32721ILil, path.toString(), false, "1.8");
            return FileVisitResult.CONTINUE;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public FileVisitResult m15116lLi1LL(Path path, Path path2, BasicFileAttributes basicFileAttributes) {
            iIlLiL.this.lLi(this.f32721ILil, path.toString(), true, "1.8");
            return FileVisitResult.CONTINUE;
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult I1I(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return m15116lLi1LL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult IL1Iii(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) {
            return m15115IL(L11I.IL1Iii(obj), L11I.IL1Iii(obj2), basicFileAttributes);
        }

        @Override // LlIII.lIiI.ILil
        public /* bridge */ /* synthetic */ FileVisitResult ILil(Object obj, String str) {
            return Ilil(L11I.IL1Iii(obj), str);
        }
    }

    public iIlLiL(InterfaceC1101 interfaceC1101, String str, lIlii lilii, Ll1[] ll1Arr) {
        super(null, interfaceC1101, lilii, ll1Arr);
        this.f18758LlLiLL = str;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public boolean LIIIiI() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: Ll丨1 */
    public /* synthetic */ l mo2780Ll1(char[] cArr) {
        return L111.ILil(this, cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iIlLiL) {
            iIlLiL iillil = (iIlLiL) obj;
            if (this.f18758LlLiLL.equals(iillil.f18758LlLiLL) && this.f32705iIilII1.equals(iillil.f32705iIilII1) && Arrays.equals(this.f18728LIl, iillil.f18728LIl)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: iil1丨 */
    public /* synthetic */ char[][] mo2784iil1() {
        return L111.I1I(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f18758LlLiLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.C1
    public l LI1(String[] strArr) {
        return new IIi(this, strArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        return this.f32705iIilII1.hashCode() + this.f18758LlLiLL.hashCode() + Arrays.hashCode(this.f18728LIl);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.C1
    public boolean l11(LI11 li11, iI1Lll.L11I l11i) {
        lLi1LL lli1ll = new lLi1LL();
        Object[] objArr = p046LIIi.ILil.f22450I1I;
        ArrayList arrayList = Lil.f32703iI;
        lli1ll.m13666L11I(objArr, new ArrayList[]{arrayList, arrayList});
        try {
            lIiI.m2499L11I(this.f32705iIilII1.L1iI1(), new IL1Iii(lli1ll), lIiI.f2050L11I);
        } catch (IOException unused) {
            p172ll1lLI.LlLI1.m13636L111(4, "Error reading modules" + m15093LLil());
        }
        li11.LiL1(lILIlI(lli1ll));
        ((C3377ill) li11).f15641ILLIi = lli1ll;
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public iI1L1Ll IlILI(InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012) {
        String strLL1IL;
        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = ((lIlii) getParent()).mo14479iiIIi11(getPath());
        String strMo13234LLlI1 = null;
        if (lilMo14479iiIIi11 == null) {
            strLL1IL = null;
        } else {
            strLL1IL = ((ClasspathEntry) lilMo14479iiIIi11).LL1IL();
        }
        l module = getModule();
        if (module != null) {
            strMo13234LLlI1 = new String(module.name());
        }
        if (interfaceC11012 != null) {
            strMo13234LLlI1 = interfaceC11012.mo13234LLlI1();
        }
        return new iI1L1Ll(interfaceC1101, strMo13234LLlI1, mo14419i11LL().mo14476ILLIi(true), strLL1IL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public l getModule() {
        org.greenrobot.eclipse.jdt.core.I11L i11lMo14461iILLL1 = mo14461iILLL1();
        if (i11lMo14461iILLL1 != null) {
            try {
                return (l) ((LlLI1) i11lMo14461iILLL1).m15092IIiI();
            } catch (JavaModelException e) {
                p172ll1lLI.LlLI1.m13658LLlI1(e);
                return null;
            }
        }
        return null;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: i丨丨Ll */
    public boolean mo10459iLl(L1l l1l) {
        if (l1l.getCode() == 1006 && f18757I.get() == Boolean.TRUE) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        stringBuffer.append("<module:");
        stringBuffer.append(this.f18758LlLiLL);
        stringBuffer.append(">");
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }
}
