package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.L11I;
import iiiL.C3377ill;
import iiiL.IIi;
import iiiL.LlIl;
import iiiL.iI1iI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.jar.Manifest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p165lil.InterfaceC1101;
import p172ll1lLI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Lil extends C1 {

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ArrayList f32703iI = new ArrayList();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Ll1[] f18728LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f32704i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final InterfaceC1101 f32705iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f18729ili11;

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public int Ili() {
        return 2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public L11I mo10398LilI(C1 c1) {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Lil) {
            Lil lil = (Lil) obj;
            if (this.f32705iIilII1.equals(lil.f32705iIilII1) && Arrays.equals(this.f18728LIl, lil.f18728LIl)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.core.LIll
    public int getKind() {
        return 2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public int i1iL1(L11I l11i) {
        return 2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public Manifest mo15089iIL() throws Throwable {
        ZipFile zipFileM15090I;
        Throwable th;
        try {
            zipFileM15090I = m15090I();
            try {
                ZipEntry entry = zipFileM15090I.getEntry("META-INF/MANIFEST.MF");
                if (entry != null) {
                    Manifest manifest = new Manifest(zipFileM15090I.getInputStream(entry));
                    JavaModelManager.m15021().ILL(zipFileM15090I);
                    return manifest;
                }
            } catch (IOException | CoreException unused) {
            } catch (Throwable th2) {
                th = th2;
                JavaModelManager.m15021().ILL(zipFileM15090I);
                throw th;
            }
        } catch (IOException | CoreException unused2) {
            zipFileM15090I = null;
        } catch (Throwable th3) {
            zipFileM15090I = null;
            th = th3;
        }
        JavaModelManager.m15021().ILL(zipFileM15090I);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.core.LIll
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public boolean mo14462iILilI() {
        return true;
    }

    public void lLi(lLi1LL lli1ll, String str, boolean z, String str2) {
        int length = z ? str.charAt(str.length() - 1) == '/' ? str.length() - 1 : str.length() : str.lastIndexOf(47);
        String[] strArrM13638LlIl = p172ll1lLI.LlLI1.m13638LlIl(IOUtils.DIR_SEPARATOR_UNIX, str, 0, length);
        int length2 = strArrM13638LlIl.length;
        int i = length2;
        Object[] objArr = null;
        while (i >= 0) {
            objArr = (String[]) lli1ll.m13665IL(strArrM13638LlIl, i);
            if (objArr != null) {
                break;
            } else {
                i--;
            }
        }
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        while (i < length2) {
            if (!p172ll1lLI.LlLI1.m13648lIII(strArrM13638LlIl[i], null, str2)) {
                if (z) {
                    return;
                }
                ArrayList[] arrayListArr = (ArrayList[]) lli1ll.ILil(objArr);
                if (arrayListArr[1] == f32703iI) {
                    arrayListArr[1] = new ArrayList();
                }
                arrayListArr[1].add(str);
                return;
            }
            int i2 = i + 1;
            Object[] objArr2 = new String[i2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            objArr2[i] = javaModelManagerM15021.L1iI1(strArrM13638LlIl[i]);
            ArrayList arrayList = f32703iI;
            lli1ll.m13666L11I(objArr2, new ArrayList[]{arrayList, arrayList});
            i = i2;
            objArr = objArr2;
        }
        if (z) {
            return;
        }
        ArrayList[] arrayListArr2 = (ArrayList[]) lli1ll.ILil(strArrM13638LlIl);
        if (LlIII.llI.m2516lIlii(str)) {
            if (arrayListArr2[0] == f32703iI) {
                arrayListArr2[0] = new ArrayList();
            }
            arrayListArr2[0].add(str.substring(length + 1, str.length() - 6));
        } else {
            if (arrayListArr2[1] == f32703iI) {
                arrayListArr2[1] = new ArrayList();
            }
            arrayListArr2[1].add(str);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ll丨I11I */
    public boolean mo10357llI11I() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public String I1i1LL1(String str) {
        if (!this.f18729ili11) {
            return str;
        }
        try {
            String str2 = (String) ((C3377ill) m15092IIiI()).f15642li11.get(str);
            if (str2 == null) {
                return str;
            }
            return str2 + IOUtils.DIR_SEPARATOR_UNIX + str;
        } catch (JavaModelException unused) {
            return str;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f32705iIilII1.mo13215ILl();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    public l LI1(String[] strArr) {
        return new IIi(this, strArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        return this.f32705iIilII1.hashCode() + Arrays.hashCode(this.f18728LIl);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.core.LIll
    /* JADX INFO: renamed from: iI丨LLL1 */
    public org.greenrobot.eclipse.jdt.core.llI mo14461iILLL1() {
        if (this.f32704i1) {
            return null;
        }
        org.greenrobot.eclipse.jdt.core.llI lliMo14461iILLL1 = super.mo14461iILLL1();
        if (lliMo14461iILLL1 == null) {
            this.f32704i1 = true;
        }
        return lliMo14461iILLL1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:113|3)|(8:5|112|6|111|7|(3:9|(2:11|(4:13|(2:17|14)|115|16)(2:20|21))(1:22)|(1:24))(0)|99|100)(1:37)|114|(10:39|109|40|(4:44|(4:48|(2:50|118)(1:117)|53|45)|116|47)|54|(1:56)|57|(6:62|(1:80)(5:68|69|107|70|(2:120|72)(2:73|(1:77)))|81|121|72|58)|119|60)|61|87|(3:90|(2:92|124)(3:93|94|123)|95)|122|89|99|100|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ba, code lost:
    
        r18 = r18;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e5  */
    /* JADX WARN: Type inference failed for: r16v0, types: [org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.internal.core.Lil, org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.internal.core.丨丨丨1丨] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v4 */
    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l11(iiiL.LI11 r17, iI1Lll.L11I r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 533
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.Lil.l11(iiiL.LI11, iI1Lll.L丨1丨1丨I):boolean");
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return new C3377ill();
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: 丨iIli1 */
    public boolean mo10463iIli1(L11I l11i) {
        return l11i == null ? LlIl.l11(getPath(), true) != null : super.mo10463iIli1(l11i);
    }

    public Lil(L11I l11i, InterfaceC1101 interfaceC1101, lIlii lilii, Ll1[] ll1Arr) {
        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11;
        super(l11i, lilii);
        this.f32705iIilII1 = interfaceC1101;
        if (ll1Arr == null) {
            try {
                JavaModelManager.LlLI1 llLI1I1LilL = lilii.I1LilL();
                synchronized (llLI1I1LilL) {
                    try {
                        if (llLI1I1LilL.f18717IiL != null && llLI1I1LilL.f18719L11I == iI1iI.f15617ILl && (lilMo14479iiIIi11 = lilii.mo14479iiIIi11(interfaceC1101)) != null) {
                            ll1Arr = lilMo14479iiIIi11.mo14465IiL();
                        }
                    } finally {
                    }
                }
            } catch (JavaModelException unused) {
            }
        }
        this.f18728LIl = ll1Arr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1
    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public InterfaceC1101 mo15088IiL() {
        if (isExternal()) {
            return this.f32705iIilII1;
        }
        return super.mo15088IiL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        if (isExternal()) {
            if (exists()) {
                return null;
            }
            throw m15100IL1iLI();
        }
        super.LIlLi();
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void Ll1(StringBuffer stringBuffer) {
        if (isExternal()) {
            return;
        }
        super.Ll1(stringBuffer);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.C1, org.greenrobot.eclipse.jdt.core.LIll
    public boolean isExternal() {
        lI11lLL();
        return true;
    }

    public org.greenrobot.eclipse.jdt.core.I11L[] lILIlI(lLi1LL lli1ll) {
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = new org.greenrobot.eclipse.jdt.core.I11L[lli1ll.m13667lIiI()];
        int length = lli1ll.f17515ill.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String[] strArr = (String[]) lli1ll.f17515ill[i2];
            if (strArr != null) {
                i11lArr[i] = LI1(strArr);
                i++;
            }
        }
        return i11lArr;
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public ZipFile m15090I() {
        return JavaModelManager.m15021().m15028I(getPath());
    }
}
