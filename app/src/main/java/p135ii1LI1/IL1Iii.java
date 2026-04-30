package p135ii1LI1;

import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p147lI1Ll.AbstractC3649il;
import p147lI1Ll.IL;
import p147lI1Ll.ILil;
import p147lI1Ll.L11I;
import p147lI1Ll.iILLL1;
import p147lI1Ll.lLi1LL;
import p274Il1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii implements IiL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public I1I f16061ill;

    public void LlLI1(char[] cArr, char[] cArr2, char[] cArr3, int i, char[] cArr4, char[][] cArr5, char[][] cArr6, char[] cArr7, int i2, char[] cArr8, int i3, char[][] cArr9, int i4) {
        try {
            m10983ILl(IiL.f16078lIlii, IL.m12867lIlii(cArr, cArr2, cArr3, i, cArr4, cArr5, cArr6, cArr7, i2, cArr8, i3, i4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m10990llL1ii(char[] cArr, char[][] cArr2, char[] cArr3, char[][] cArr4) {
        int length = cArr2 == null ? 0 : cArr2.length;
        m10983ILl(IiL.f16079llL1ii, lLi1LL.m12871llL1ii(cArr, length));
        if (cArr2 != null) {
            for (int i = 0; i < length; i++) {
                llliI(cArr2[i]);
            }
        }
        if (cArr4 != null) {
            for (char[] cArr5 : cArr4) {
                llliI(cArr5);
            }
        }
        if (cArr3 != null) {
            llliI(cArr3);
        }
    }

    public void I11li1(char[] cArr) {
        m10983ILl(IiL.f16080lL, iILLL1.m12870llL1ii(cArr));
    }

    public void ILL(int i, char[] cArr, char[] cArr2, char[][] cArr3, char[] cArr4, char[][] cArr5, boolean z) {
        I11L(i, cArr, cArr2, cArr3, z);
        m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, null, 'E', cArr4, 'C'));
        if (cArr5 != null) {
            for (char[] cArr6 : cArr5) {
                char[] cArrM10994l = m10994l(cArr6);
                llliI(cArrM10994l);
                m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, null, 'E', cArrM10994l, 'I'));
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m10983ILl(char[] cArr, char[] cArr2) {
        this.f16061ill.IL1Iii(cArr, cArr2);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m10984IiL(char[] cArr, int i, char[] cArr2, char[][] cArr3, char[][] cArr4, int i2, char[] cArr5, int i3, char[][] cArr6, int i4) {
        m10983ILl(IiL.f30733iIi1, p147lI1Ll.IL1Iii.m12865llL1ii(cArr, i, cArr2, cArr3, cArr4, i2, cArr5, i3, i4));
        if (cArr3 != null) {
            for (int i5 = 0; i5 < i; i5++) {
                llliI(cArr3[i5]);
            }
        }
        if (cArr6 != null) {
            for (char[] cArr7 : cArr6) {
                llliI(cArr7);
            }
        }
    }

    public void Lil(int i, char[] cArr, char[] cArr2, char[][] cArr3, char[][] cArr4, char[][] cArr5, boolean z) {
        I11L(i, cArr, cArr2, cArr3, z);
        if (cArr4 != null) {
            for (char[] cArr6 : cArr4) {
                char[] cArrM10994l = m10994l(cArr6);
                llliI(cArrM10994l);
                m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, cArr5, 'I', cArrM10994l, 'I'));
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m10985Ll1(char[] cArr, char[] cArr2) {
        m10983ILl(IiL.f30734iIlLiL, ILil.m12866llL1ii(cArr2));
        llliI(cArr);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m10986L11I(char[] cArr, int i) {
        char[] cArrM1945IIi = p046LIIi.ILil.m1945IIi(cArr, FilenameUtils.EXTENSION_SEPARATOR);
        llliI(cArrM1945IIi);
        char[] cArr2 = IiL.f16072ILl;
        m10983ILl(cArr2, p147lI1Ll.IL1Iii.iIi1(cArrM1945IIi, i));
        char[] cArrM1945IIi2 = p046LIIi.ILil.m1945IIi(cArrM1945IIi, Typography.dollar);
        if (cArrM1945IIi2 != cArrM1945IIi) {
            m10983ILl(cArr2, p147lI1Ll.IL1Iii.iIi1(cArrM1945IIi2, i));
        }
    }

    public void iIi1(char[] cArr) {
        m10983ILl(IiL.f30728I11li1, iILLL1.m12870llL1ii(cArr));
    }

    public void iIlLiL(char[] cArr) {
        for (char[] cArr2 : p046LIIi.ILil.m1962ili11(FilenameUtils.EXTENSION_SEPARATOR, cArr)) {
            m10993lL(cArr2);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m10987iILLL1(int i, char[] cArr, char[] cArr2, char[][] cArr3, char[] cArr4, char[][] cArr5, char[][] cArr6, boolean z) {
        char[] cArr7;
        I11L(i, cArr, cArr2, cArr3, z);
        if (cArr4 != null) {
            char[] cArrM10994l = m10994l(cArr4);
            llliI(cArrM10994l);
            cArr7 = cArrM10994l;
        } else {
            cArr7 = cArr4;
        }
        m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, cArr6, 'C', cArr7, 'C'));
        if (cArr5 != null) {
            for (char[] cArr8 : cArr5) {
                char[] cArrM10994l2 = m10994l(cArr8);
                llliI(cArrM10994l2);
                m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, cArr6, 'C', cArrM10994l2, 'I'));
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m10989lIlii(char[] cArr, int i) {
        m10983ILl(IiL.f16076lIiI, lLi1LL.m12871llL1ii(cArr, i));
    }

    public void llliI(char[] cArr) {
        m10993lL(p046LIIi.ILil.m1945IIi(cArr, FilenameUtils.EXTENSION_SEPARATOR));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10991lLi1LL(char[] cArr) {
        m10983ILl(IiL.f16074Ll1, p046LIIi.ILil.m1945IIi(cArr, FilenameUtils.EXTENSION_SEPARATOR));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m10992il(char[] cArr, char[] cArr2, int i, int i2) {
        m10983ILl(IiL.f30733iIi1, p147lI1Ll.IL1Iii.m12864lIlii(p046LIIi.ILil.m1945IIi(cArr, FilenameUtils.EXTENSION_SEPARATOR), cArr2, i, i2));
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m10993lL(char[] cArr) {
        m10983ILl(IiL.f30729ILL, cArr);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final char[] m10994l(char[] cArr) {
        int iLL1IL = p046LIIi.ILil.LL1IL(Typography.less, cArr);
        return iLL1IL > -1 ? p046LIIi.ILil.iI(cArr, 0, iLL1IL) : cArr;
    }

    public IL1Iii(I1I i1i) {
        this.f16061ill = i1i;
    }

    public void I11L(int i, char[] cArr, char[] cArr2, char[][] cArr3, boolean z) {
        char[] cArrM12872lIlii = AbstractC3649il.m12872lIlii(i, cArr2, cArr, cArr3, z);
        if (z) {
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            String strM17119lLi1LL = this.f16061ill.m17119lLi1LL();
            if (cArr2 == null) {
                cArr2 = p046LIIi.ILil.f22451IL1Iii;
            }
            if (cArr == null) {
                cArr = p046LIIi.ILil.f22451IL1Iii;
            }
            javaModelManagerM15021.m15049iil1(strM17119lLi1LL, cArr2, cArr);
        }
        m10983ILl(IiL.f30732LlLI1, cArrM12872lIlii);
    }

    public void Ilil(int i, char[] cArr, char[] cArr2, char[][] cArr3, boolean z) {
        I11L(i, cArr, cArr2, cArr3, z);
        m10983ILl(IiL.f30731Lil, L11I.m12869llL1ii(i, cArr, cArr2, cArr3, null, 'A', p046LIIi.ILil.Lil(TypeConstants.f32484IIi1II, FilenameUtils.EXTENSION_SEPARATOR), 'A'));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m10988lIiI(char[] cArr) {
        m10993lL(cArr);
    }
}
