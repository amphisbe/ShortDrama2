package lLL;

import Il1iLLi.IIiI;
import Il1iLLi.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p185lil.iILLl;

/* JADX INFO: renamed from: lLL.iIl1il丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iIl1il {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final UnconditionalFlowInfo f31127ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31128IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public static UnconditionalFlowInfo m12950LIll(iIl1il iil1il, boolean z, iIl1il iil1il2, boolean z2, boolean z3) {
        return z ? (iil1il == f31127ILil && z3) ? iil1il2.mo12952I1L11L(1).i1() : iil1il.I1I(iil1il2.mo12956L11()).i1() : z2 ? (iil1il2 == f31127ILil && z3) ? iil1il.mo12952I1L11L(1).i1() : iil1il2.I1I(iil1il.mo12956L11()).i1() : iil1il.mo12981(iil1il2.i1());
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static UnconditionalFlowInfo m12951ill(iIl1il iil1il, boolean z, iIl1il iil1il2, boolean z2, boolean z3, iIl1il iil1il3, iILLl iilll, boolean z4) {
        UnconditionalFlowInfo unconditionalFlowInfo;
        UnconditionalFlowInfo unconditionalFlowInfo2;
        if (z) {
            UnconditionalFlowInfo unconditionalFlowInfo3 = f31127ILil;
            if (iil1il != unconditionalFlowInfo3 || !z3) {
                return iil1il.I1I(iil1il2.mo12956L11()).i1();
            }
            if (z4) {
                return iil1il2.mo12952I1L11L(1).i1();
            }
            if (iilll.f32120LIIiL == null) {
                return iil1il3.i1();
            }
            UnconditionalFlowInfo unconditionalFlowInfoI1 = iil1il2.i1();
            if (iil1il2 != unconditionalFlowInfo3) {
                unconditionalFlowInfoI1.mo12952I1L11L(iil1il3.m12953IIiI());
            }
            return unconditionalFlowInfoI1;
        }
        if (z2) {
            UnconditionalFlowInfo unconditionalFlowInfo4 = f31127ILil;
            if (iil1il2 != unconditionalFlowInfo4 || !z3) {
                return iil1il2.I1I(iil1il.mo12956L11()).i1();
            }
            if (z4) {
                return iil1il.mo12952I1L11L(1).i1();
            }
            if (iilll.f32123liliiL1 == null) {
                return iil1il3.i1();
            }
            UnconditionalFlowInfo unconditionalFlowInfoI12 = iil1il.i1();
            if (iil1il != unconditionalFlowInfo4) {
                unconditionalFlowInfoI12.mo12952I1L11L(iil1il3.m12953IIiI());
            }
            return unconditionalFlowInfoI12;
        }
        int i = iil1il3.f31128IL1Iii;
        if ((i & 3) == 0 && (iilll.f18149lILiL & 128) != 0 && iil1il != (unconditionalFlowInfo2 = f31127ILil) && iil1il2 != unconditionalFlowInfo2) {
            UnconditionalFlowInfo unconditionalFlowInfoI13 = iil1il.I1I(iil1il2.mo12956L11()).i1();
            unconditionalFlowInfoI13.l1Lll(iil1il2.mo12973li11());
            int i2 = unconditionalFlowInfoI13.f31128IL1Iii;
            if ((i2 & 1) != 0 && (iil1il2.f31128IL1Iii & 3) == 2) {
                unconditionalFlowInfoI13.f31128IL1Iii = (i2 & (-2)) | 2;
            }
            return unconditionalFlowInfoI13;
        }
        if ((i & 3) != 0 || (iilll.f18149lILiL & 256) == 0 || iil1il == (unconditionalFlowInfo = f31127ILil) || iil1il2 == unconditionalFlowInfo) {
            return iil1il.mo12981(iil1il2.i1());
        }
        UnconditionalFlowInfo unconditionalFlowInfoI14 = iil1il2.I1I(iil1il.mo12956L11()).i1();
        unconditionalFlowInfoI14.l1Lll(iil1il.mo12973li11());
        int i3 = unconditionalFlowInfoI14.f31128IL1Iii;
        if ((i3 & 1) != 0 && (iil1il.f31128IL1Iii & 3) == 2) {
            unconditionalFlowInfoI14.f31128IL1Iii = (i3 & (-2)) | 2;
        }
        return unconditionalFlowInfoI14;
    }

    public abstract boolean I11L(IIiI iIiI);

    public abstract boolean I11li1(IIiI iIiI);

    public abstract iIl1il I1I(iIl1il iil1il);

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public abstract iIl1il mo12952I1L11L(int i);

    public abstract iIl1il IL1Iii(iIl1il iil1il);

    public abstract iIl1il ILil(iIl1il iil1il);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract boolean mo12954ILl(LlLLL llLLL);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iIl1il mo12955IL() {
        return this;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public abstract UnconditionalFlowInfo mo12956L11();

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public abstract void mo12957L111(IIiI iIiI);

    public abstract void LL1IL(IIiI iIiI);

    public abstract void LLL(IIiI iIiI);

    public abstract boolean Lil(IIiI iIiI);

    public abstract boolean LlLI1(IIiI iIiI);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public abstract iIl1il mo12959Ll1();

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public abstract void mo12960L1l(IIiI iIiI);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract iIl1il mo12961L11I();

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public abstract void mo12962LlLLL(IIiI iIiI);

    public abstract UnconditionalFlowInfo i1();

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public abstract iIl1il mo12963iI1iI();

    public abstract boolean iIi1(LlLLL llLLL);

    public abstract UnconditionalFlowInfo iIilII1();

    public abstract boolean iIlLiL(IIiI iIiI);

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public abstract UnconditionalFlowInfo mo12965ili11();

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public abstract void mo12966l1IIi1(IIiI iIiI);

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public abstract iIl1il mo12967lIiI();

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public abstract void mo12968lIII(LlLLL llLLL);

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public abstract boolean mo12969lIlii(IIiI iIiI);

    public void llI(IIiI iIiI, int i) {
        if (i == 1) {
            mo12978(iIiI);
            return;
        }
        if (i == 2) {
            mo12979LLlI1(iIiI);
            return;
        }
        if (i == 4) {
            mo12957L111(iIiI);
            return;
        }
        LLL(iIiI);
        if ((i & 8) != 0) {
            mo12974iILLl(iIiI);
        }
        if ((i & 16) != 0) {
            mo12960L1l(iIiI);
        }
        if ((i & 32) != 0) {
            mo12966l1IIi1(iIiI);
        }
        if ((i & 56) == 0) {
            mo12978(iIiI);
        }
    }

    public abstract boolean llliI(IIiI iIiI);

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public abstract boolean mo12970llL1ii(IIiI iIiI);

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public abstract void mo12972lliiI1(IIiI iIiI);

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public abstract UnconditionalFlowInfo mo12973li11();

    public abstract String toString();

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public abstract void mo12974iILLl(IIiI iIiI);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract boolean mo12975il(IIiI iIiI);

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public abstract boolean mo12976lL(IIiI iIiI);

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public abstract boolean mo12977l(IIiI iIiI);

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public abstract void mo12978(IIiI iIiI);

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public abstract void mo12979LLlI1(IIiI iIiI);

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public abstract void mo129801(IIiI iIiI);

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public abstract UnconditionalFlowInfo mo12981(UnconditionalFlowInfo unconditionalFlowInfo);

    static {
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        f31127ILil = unconditionalFlowInfo;
        unconditionalFlowInfo.f31128IL1Iii = 3;
    }

    public static UnconditionalFlowInfo ILL(int i) {
        UnconditionalFlowInfo unconditionalFlowInfo = new UnconditionalFlowInfo();
        unconditionalFlowInfo.f18343Ll1 = i;
        return unconditionalFlowInfo;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static int m12947ILLIi(long j) {
        if ((72057594037927936L & j) != 0) {
            return 4;
        }
        return (j & 36028797018963968L) != 0 ? 24 : 1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static int m12948IIi(int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (i == 2) {
            z = z2;
            z2 = true;
        } else if (i == 4) {
            z = true;
        } else if (i == 16) {
            z2 = true;
            z = z2;
            z2 = true;
        } else if (i != 32) {
            z = false;
        } else {
            z2 = true;
            z = true;
        }
        if (i2 == 2) {
            z2 = true;
        } else if (i2 == 4) {
            z = true;
        } else if (i2 == 16) {
            z = true;
            z2 = true;
        } else if (i2 == 32) {
            z2 = true;
            z = true;
        }
        return z2 ? z ? 16 : 2 : z ? 4 : 1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static iIl1il m12949IiL(iIl1il iil1il, iIl1il iil1il2) {
        return iil1il == iil1il2 ? iil1il : new C3657lL(iil1il, iil1il2);
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int m12953IIiI() {
        return this.f31128IL1Iii & 3;
    }

    public boolean Ilil(IIiI iIiI) {
        if (!mo12970llL1ii(iIiI) && !mo12977l(iIiI)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int m12958LlIl(IIiI iIiI) {
        int i;
        if (mo12969lIlii(iIiI)) {
            return 1;
        }
        if (mo12970llL1ii(iIiI)) {
            return 2;
        }
        if (LlLI1(iIiI)) {
            return 4;
        }
        if (I11L(iIiI)) {
            i = 8;
        } else {
            i = 0;
        }
        if (mo12976lL(iIiI)) {
            i |= 16;
        }
        if (I11li1(iIiI)) {
            i |= 32;
        }
        if (i <= 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo12964iILLL1(IIiI iIiI) {
        if (!LlLI1(iIiI) && !llliI(iIiI)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo12971lLi1LL(IIiI iIiI) {
        if (!I11L(iIiI)) {
            if (!I11li1(iIiI) || !mo12976lL(iIiI)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
