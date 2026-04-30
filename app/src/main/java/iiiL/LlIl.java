package iiiL;

import iI1Lll.L11I;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.l;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import p165lil.InterfaceC1101;
import p165lil.L1l;

/* JADX INFO: renamed from: iiiL.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LlIl extends iIl1il implements l {
    public LlIl() {
        super(null);
    }

    public static Object l11(InterfaceC1101 interfaceC1101, boolean z) {
        if (interfaceC1101 == null) {
            return null;
        }
        JavaModelManager.m15016l1IIi1().Ilil(interfaceC1101);
        File file = new File(interfaceC1101.mo13234LLlI1());
        if (z && !LIlIlIL(interfaceC1101)) {
            return null;
        }
        return file;
    }

    public static L11I l1L(InterfaceC1101 interfaceC1101) {
        if (interfaceC1101 != null && interfaceC1101.mo13222Ll1() == null) {
            iI1Lll.Lil.I1I();
        }
        return null;
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.l
    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public LlLLL[] mo10399iI1LI() {
        ArrayList arrayListM15097iLiLI = m15097iLiLI(2);
        LlLLL[] llLLLArr = new LlLLL[arrayListM15097iLiLI.size()];
        arrayListM15097iLiLI.toArray(llLLLArr);
        return llLLLArr;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 1;
    }

    public static boolean illl(Object obj) {
        if (obj instanceof File) {
            return LIlIlIL(p165lil.LlIl.m13212lIiI(((File) obj).getPath()));
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.l
    public LlLLL I11L(String str) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    @Override // iiiL.iIl1il
    public L1l IliI(L11I l11i) {
        return iI1iI.f15617ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof LlIl) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        return p165lil.LlIl.f31339LLL;
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return new lliiI1();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        p165lil.LlLLL.m13237lLi1LL(false, "Should not be called");
        return (char) 0;
    }

    public static boolean I1i1LL1(File file) {
        if (p165lil.LlIl.m13212lIiI(file.getPath()).mo13231li11().equalsIgnoreCase("jmod")) {
            return true;
        }
        return false;
    }

    public static File IlILI(Object obj) {
        if (illl(obj)) {
            return (File) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public static Object m10397IlLLl(InterfaceC1101 interfaceC1101, boolean z) {
        l1L(interfaceC1101);
        return l11(interfaceC1101, z);
    }

    public static boolean LIlIlIL(InterfaceC1101 interfaceC1101) {
        if (JavaModelManager.m15021().m15056lIIiIlL(interfaceC1101)) {
            return true;
        }
        if (JavaModelManager.f32651L1iI1) {
            System.out.println("(" + Thread.currentThread() + ") [JavaModel.isExternalFile(...)] Checking existence of " + interfaceC1101.toString());
        }
        boolean zIsFile = interfaceC1101.L1iI1().isFile();
        if (zIsFile) {
            JavaModelManager.m15021().m15030IL(interfaceC1101);
        }
        return zIsFile;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        stringBuffer.append(IL1Iii());
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public L11I mo10398LilI(C1 c1) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) {
        iI1Lll.Lil.I1I();
        throw null;
    }

    public LlLLL i1iL1(L11I l11i) {
        int type = l11i.getType();
        if (type != 1) {
            if (type != 2) {
                if (type == 4) {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(l11i);
                    return new lIlii(null, this);
                }
                throw new IllegalArgumentException(p172ll1lLI.L11I.f17466IiL);
            }
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(l11i);
            throw null;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(l11i);
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        stringBuffer.append("Java Model");
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }
}
