package iiiL;

import java.io.File;
import java.io.IOException;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.InterfaceC1115;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.env.llL1ii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: renamed from: iiiL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL implements lIlii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public char[] f15551IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public char[][] f15552L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public char[] f15553LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[] f15554ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f15555lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public char[] f15556;

    public IL(char[] cArr, char[][] cArr2, String str) {
        this.f15554ill = cArr;
        this.f15556 = str.toCharArray();
        this.f15552L11 = cArr2;
    }

    public final void IL1Iii(org.greenrobot.eclipse.jdt.core.I11L i11l) {
        if (i11l == null) {
            this.f15555lliiI1 = null;
            return;
        }
        org.greenrobot.eclipse.jdt.core.llI lliMo14478iILLL1 = null;
        while (true) {
            if (i11l == null) {
                break;
            }
            try {
                int iMo103301iIl = i11l.mo103301iIl();
                if (iMo103301iIl == 2) {
                    lliMo14478iILLL1 = ((LlLLL) i11l).mo14478iILLL1();
                    break;
                }
                if (iMo103301iIl == 3) {
                    lliMo14478iILLL1 = ((LIll) i11l).mo14461iILLL1();
                    break;
                }
                if (iMo103301iIl != 5) {
                    if (iMo103301iIl == 6 && (i11l instanceof InterfaceC1115)) {
                        lliMo14478iILLL1 = ((InterfaceC1115) i11l).getModule();
                        break;
                    }
                    i11l = i11l.getParent();
                } else {
                    i11l.li();
                    lliMo14478iILLL1 = ((org.greenrobot.eclipse.jdt.core.LlLI1) i11l).getModule();
                    if (lliMo14478iILLL1 != null) {
                        break;
                    } else {
                        i11l = i11l.getParent();
                    }
                }
            } catch (CoreException unused) {
                this.f15555lliiI1 = null;
                return;
            }
        }
        if (lliMo14478iILLL1 != null) {
            this.f15551IIiI = lliMo14478iILLL1.IL1Iii().toCharArray();
        }
        if (this.f15555lliiI1 == null) {
            i11l.mo14419i11LL().L1iI1();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: ili丨11 */
    public /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL mo2803ili11(C3742il c3742il) {
        return llL1ii.IL1Iii(this, c3742il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: l丨liiI1 */
    public boolean mo2804lliiI1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] I1() {
        if (this.f15553LlIl == null) {
            int iM1972iILLl = p046LIIi.ILil.m1972iILLl(IOUtils.DIR_SEPARATOR_UNIX, this.f15556) + 1;
            if (iM1972iILLl == 0 || iM1972iILLl < p046LIIi.ILil.m1972iILLl('\\', this.f15556)) {
                iM1972iILLl = p046LIIi.ILil.m1972iILLl('\\', this.f15556) + 1;
            }
            int iM1972iILLl2 = p046LIIi.ILil.m1972iILLl('|', this.f15556) + 1;
            if (iM1972iILLl2 > iM1972iILLl) {
                iM1972iILLl = iM1972iILLl2;
            }
            int iM1972iILLl3 = p046LIIi.ILil.m1972iILLl(Typography.dollar, this.f15556);
            if ((iM1972iILLl3 == -1 || !LlIII.llI.iIi1(this.f15556)) && (iM1972iILLl3 = p046LIIi.ILil.m1972iILLl(FilenameUtils.EXTENSION_SEPARATOR, this.f15556)) == -1) {
                iM1972iILLl3 = this.f15556.length;
            }
            this.f15553LlIl = p046LIIi.ILil.iI(this.f15556, iM1972iILLl, iM1972iILLl3);
        }
        return this.f15553LlIl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] Lil() {
        char[] cArr = this.f15554ill;
        if (cArr != null) {
            return cArr;
        }
        try {
            return LlIII.llI.ILL(new File(new String(this.f15556)), this.f15555lliiI1);
        } catch (IOException unused) {
            return p046LIIi.ILil.f22451IL1Iii;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return this.f15556;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[][] getPackageName() {
        return this.f15552L11;
    }

    public String toString() {
        return "CompilationUnit: " + new String(this.f15556);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: 丨l丨 */
    public char[] mo2805l() {
        return this.f15551IIiI;
    }

    public IL(char[] cArr, char[][] cArr2, String str, org.greenrobot.eclipse.jdt.core.I11L i11l) {
        this(cArr, cArr2, str);
        IL1Iii(i11l);
    }
}
