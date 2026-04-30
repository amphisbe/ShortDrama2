package p234LI;

import L1IIlli.ILL;
import L1IIlli.InterfaceC1230il;
import LlIII.llI;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import p046LIIi.IL1Iii;
import p046LIIi.ILil;
import p18811.IL;
import p18811.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I1I {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final String[] f19716lLi1LL = ILil.f22450I1I;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f33450I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public InterfaceC1230il f33451IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILL f33452ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f33453Ilil = false;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public InterfaceC1230il f19717IL;

    public abstract int IL1Iii(int i);

    public void Ilil(int i, String[] strArr, String[] strArr2, int i2, int i3, Lil lil, L1IIlli.IL il2) {
        m15851IL(i, strArr, 0, strArr2, IL1Iii(i), i2, i3, lil, il2);
    }

    public IL1Iii I1I(char[] cArr, int i, String[] strArr, String[] strArr2, int i2, int i3, int i4, int i5, int i6) {
        return this.f33452ILil.IL1Iii(cArr, i, strArr, strArr2, i2, i3, i4, i5, i6);
    }

    public IL1Iii ILil(char[] cArr, int i, String[] strArr, int i2, String[] strArr2, int i3, int i4, int i5, int i6, int i7) {
        return this.f33452ILil.ILil(cArr, i, strArr, i2, strArr2, i3, i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15851IL(int i, String[] strArr, int i2, String[] strArr2, int i3, int i4, int i5, Lil lil, L1IIlli.IL il2) {
        int iLil;
        L11I l11iMo14075l;
        lIlii liliiIlil;
        if (i3 == 256) {
            return;
        }
        boolean z = (i3 & 33) == 1;
        if ((i3 & 512) == 0 && this.f33451IL1Iii.IL1Iii()) {
            if (lil == null) {
                if ((i3 & 1) != 0) {
                    throw new AbortCompilation((L1IIlli.IL) null, ILil(null, i, strArr, i2, strArr2, i3, 0, 0, 0, 0));
                }
                return;
            } else {
                if (z) {
                    lil.ILL(i);
                    return;
                }
                return;
            }
        }
        if ((i3 & 32) != 0 && i != 536871362 && !this.f33450I1I.f19098I && (liliiIlil = il2.Ilil()) != null) {
            try {
                if (liliiIlil.mo2804lliiI1()) {
                    return;
                }
            } catch (AbstractMethodError unused) {
            }
        }
        if (lil == null) {
            if ((i3 & 1) != 0) {
                throw new AbortCompilation((L1IIlli.IL) null, ILil(null, i, strArr, i2, strArr2, i3, 0, 0, 0, 0));
            }
            return;
        }
        if (i4 >= 0) {
            int[] iArrM1563IiL = il2.m1563IiL();
            iLil = llI.Lil(i4, iArrM1563IiL, 0, iArrM1563IiL.length - 1);
        } else {
            iLil = 0;
        }
        IL1Iii iL1IiiILil = ILil(il2.m1566iILLL1(), i, strArr, i2, strArr2, i3, i4, i5, iLil, i4 >= 0 ? llI.m2519iILLl(il2.m1563IiL(), iLil, i4) : 0);
        if (iL1IiiILil == null) {
            return;
        }
        int i6 = i3 & 1;
        if (i6 == 0) {
            mo1616lLi1LL(iL1IiiILil, il2, lil, false);
            return;
        }
        if (i6 != 1) {
            return;
        }
        mo1616lLi1LL(iL1IiiILil, il2, lil, z);
        if ((i3 & 128) != 0) {
            if (lil.mo14062lIiI() || z || !this.f33450I1I.f32971LLL || (l11iMo14075l = lil.mo14075l()) == null || !l11iMo14075l.m14607iIl1il(iL1IiiILil)) {
                if (!this.f33453Ilil || this.f33450I1I.f19112iI1iI) {
                    lil.iIi1();
                }
                int i7 = this.f33451IL1Iii.ILil() ? 2 : i3 & 30;
                if (i7 != 0) {
                    lil.mo14064lLi1LL(i7, iL1IiiILil);
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public InterfaceC1230il m15852IiL() {
        InterfaceC1230il interfaceC1230il = this.f33451IL1Iii;
        InterfaceC1230il interfaceC1230il2 = this.f19717IL;
        if (interfaceC1230il2 != null) {
            this.f33451IL1Iii = interfaceC1230il2;
        }
        return interfaceC1230il;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public InterfaceC1230il m15853L11I(InterfaceC1230il interfaceC1230il) {
        if (this.f19717IL == null) {
            this.f19717IL = this.f33451IL1Iii;
        }
        InterfaceC1230il interfaceC1230il2 = this.f33451IL1Iii;
        this.f33451IL1Iii = interfaceC1230il;
        return interfaceC1230il2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15854iILLL1(InterfaceC1230il interfaceC1230il) {
        this.f33451IL1Iii = interfaceC1230il;
    }

    public I1I(InterfaceC1230il interfaceC1230il, IL il2, ILL ill) {
        this.f33451IL1Iii = interfaceC1230il;
        this.f33452ILil = ill;
        this.f33450I1I = il2;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo1616lLi1LL(IL1Iii iL1Iii, L1IIlli.IL il2, Lil lil, boolean z) {
        il2.m1567lIiI(iL1Iii, lil, z);
    }
}
