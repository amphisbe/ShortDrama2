package p185lil;

import Il1iLLi.C1187il;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.C1;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lIiI extends C1 {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public ILL f32093LIL;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public iILLL1 f17934i1i;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL f17935iI1II;

    public lIiI(ILL ill, ILL ill2, int i) {
        this.f17935iI1II = ill;
        this.f32093LIL = ill2;
        this.f18149lILiL = (i << 6) | this.f18149lILiL;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = ill2.f32218ILiL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean L1li1() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I1LilL(Il1iLLi.C1187il r12) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.lIiI.I1LilL(Il1iLLi.丨il):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.C1
    /* JADX INFO: renamed from: IiL丨丨 */
    public StringBuffer mo14129IiL(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferMo14032LLil = this.f17935iI1II.mo14032LLil(i, stringBuffer);
        stringBufferMo14032LLil.append(' ');
        stringBufferMo14032LLil.append(Ili());
        stringBufferMo14032LLil.append(' ');
        return this.f32093LIL.mo14032LLil(0, stringBuffer);
    }

    /* JADX INFO: renamed from: Ii丨丨Li, reason: contains not printable characters */
    public void m14164IiLi(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i2, i1i, z);
                    return;
                } else {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    return;
                }
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i2, i1i, z);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    return;
                } else {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    return;
                }
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.ILIIiI();
            if (i1i2 == null) {
                if (i1i != null) {
                    iiL.m138751(i1i);
                }
            } else if (i1i == null) {
                iiL.lILi1lLl(i1i2);
            }
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        try {
            if (this.f32223LlIILI.f18423lilIL == 11) {
                return this.f32093LIL.mo14023I(c1187il, i11ll, this.f17935iI1II.mo14023I(c1187il, i11ll, iil1il).i1()).i1();
            }
            UnconditionalFlowInfo unconditionalFlowInfoI1 = this.f17935iI1II.mo14023I(c1187il, i11ll, iil1il).i1();
            this.f17935iI1II.LII(c1187il, i11ll, unconditionalFlowInfoI1);
            if (((this.f18149lILiL & 4032) >> 6) != 2) {
                i11ll.m13007IiL();
            }
            UnconditionalFlowInfo unconditionalFlowInfoI12 = this.f32093LIL.mo14023I(c1187il, i11ll, unconditionalFlowInfoI1).i1();
            this.f32093LIL.LII(c1187il, i11ll, unconditionalFlowInfoI12);
            if (((this.f18149lILiL & 4032) >> 6) != 2) {
                i11ll.m13007IiL();
            }
            return unconditionalFlowInfoI12;
        } finally {
            i11ll.m13011LlLLL();
        }
    }

    public void LIIIiI(C1187il c1187il, int i, int i2) {
        iILLL1 iilll1;
        iILLL1 iilll12 = this.f17935iI1II.f32221I1LI11;
        iILLL1 iilll13 = iILLL1.f32995IL1Iii;
        if (iilll12 == iilll13 || (iilll1 = this.f32093LIL.f32221I1LI11) == iilll13) {
            this.f32221I1LI11 = iilll13;
            Li1iLi(i, (this.f18149lILiL & 4032) >> 6, i2);
        } else {
            try {
                this.f32221I1LI11 = iILLL1.m15593lLi1LL(iilll12, i, (this.f18149lILiL & 4032) >> 6, iilll1, i2);
            } catch (ArithmeticException unused) {
                this.f32221I1LI11 = iILLL1.f32995IL1Iii;
            }
        }
    }

    public void LLIIllII(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    return;
                }
                this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                if (z && i1i2 != null) {
                    iiL.i1iL1(i1i2);
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    return;
                }
                I1I i1i3 = new I1I(iiL);
                this.f17935iI1II.lLIL1(c1187il, iiL, i1i3, i1i2, false);
                i1i3.mo13696L11I();
                this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                if (z && i1i2 != null) {
                    iiL.i1iL1(i1i2);
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.m13717IlILil();
            if (i1i2 == null) {
                if (i1i != null) {
                    iiL.m138751(i1i);
                }
            } else if (i1i == null) {
                iiL.lILi1lLl(i1i2);
            }
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    public void LLlIiil(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (!iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    return;
                }
                this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, false);
                I1I i1i3 = new I1I(iiL);
                this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i3, false);
                i1i3.mo13696L11I();
                if (z && i1i != null) {
                    iiL.i1iL1(i1i);
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (!iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i2, z);
                    this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                    return;
                }
                I1I i1i4 = new I1I(iiL);
                this.f17935iI1II.lLIL1(c1187il, iiL, i1i, i1i4, false);
                i1i4.mo13696L11I();
                this.f32093LIL.lLIL1(c1187il, iiL, i1i, i1i2, false);
                if (z && i1i != null) {
                    iiL.i1iL1(i1i);
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.m138761l1();
            if (i1i2 == null) {
                if (i1i != null) {
                    iiL.m138751(i1i);
                }
            } else if (i1i == null) {
                iiL.lILi1lLl(i1i2);
            }
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    public void Li1iLi(int i, int i2, int i3) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3 || i != 5 || i3 != 5) {
                        return;
                    }
                } else if (i != 5 || i3 != 5) {
                    return;
                }
            }
            iILLL1 iilll1LIlIl = this.f17935iI1II.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl == iilll1) {
                iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
                if (iilll1LIlIl2 == iilll1 || !iilll1LIlIl2.IL1Iii()) {
                    return;
                }
                this.f17934i1i = iilll1LIlIl2;
                return;
            }
            if (iilll1LIlIl.IL1Iii()) {
                this.f17934i1i = iilll1LIlIl;
                return;
            }
            iILLL1 iilll1LIlIl3 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl3 != iilll1) {
                this.f17934i1i = iilll1LIlIl3;
                return;
            }
            return;
        }
        iILLL1 iilll1LIlIl4 = this.f17935iI1II.lIlIl();
        iILLL1 iilll12 = iILLL1.f32995IL1Iii;
        if (iilll1LIlIl4 == iilll12) {
            iILLL1 iilll1LIlIl5 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl5 == iilll12 || iilll1LIlIl5.IL1Iii()) {
                return;
            }
            this.f17934i1i = iilll1LIlIl5;
            return;
        }
        if (!iilll1LIlIl4.IL1Iii()) {
            this.f17934i1i = iilll1LIlIl4;
            return;
        }
        iILLL1 iilll1LIlIl6 = this.f32093LIL.lIlIl();
        if (iilll1LIlIl6 != iilll12) {
            this.f17934i1i = iilll1LIlIl6;
        }
    }

    /* JADX INFO: renamed from: Lii1i丨i, reason: contains not printable characters */
    public void m14165Lii1ii(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        int i = (ill.f32222LIIiL & 255) >> 4;
        if (i == 10) {
            iILLL1 iilll1 = ill.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12 && iilll1.mo15562lIII() == 0) {
                this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.LLI(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13735LI1l(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll13 = this.f32093LIL.f32221I1LI11;
            if (iilll13 != iilll12 && iilll13.mo15562lIII() == 0) {
                this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13783il1L(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13805lIiILl1(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            if (i1i2 == null) {
                if (i1i != null) {
                    switch (i) {
                        case 7:
                            iiL.m13766iIlI();
                            iiL.m13783il1L(i1i);
                            break;
                        case 8:
                            iiL.m13739LIll();
                            iiL.m13783il1L(i1i);
                            break;
                        case 9:
                            iiL.m13790i1I1I1l();
                            iiL.m13783il1L(i1i);
                            break;
                        case 10:
                            iiL.I1LilL(i1i);
                            break;
                    }
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
            if (i1i == null) {
                switch (i) {
                    case 7:
                        iiL.m13766iIlI();
                        iiL.m13805lIiILl1(i1i2);
                        break;
                    case 8:
                        iiL.m13739LIll();
                        iiL.m13805lIiILl1(i1i2);
                        break;
                    case 9:
                        iiL.m13790i1I1I1l();
                        iiL.m13805lIiILl1(i1i2);
                        break;
                    case 10:
                        iiL.m13715IiLi(i1i2);
                        break;
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void mo14166iI1L1Ll(C1187il c1187il, IiL iiL, int i) {
        int i2 = this.f18149lILiL;
        if (((i2 & 4032) >> 6) != 14 || (i2 & 15) != 11) {
            super.mo14166iI1L1Ll(c1187il, iiL, i);
            return;
        }
        iILLL1 iilll1 = this.f32221I1LI11;
        if (iilll1 != iILLL1.f32995IL1Iii) {
            iiL.m13869llI11I(iilll1, this.f32222LIIiL);
            iiL.i1iI(this.f32222LIIiL & 15);
            return;
        }
        int i3 = iiL.f31764I11L;
        ILL ill = this.f17935iI1II;
        ill.mo14166iI1L1Ll(c1187il, iiL, ill.f32222LIIiL & 15);
        iiL.m13849LlI1(i3, this.f17935iI1II.f32219ilIlIiI);
        int i4 = iiL.f31764I11L;
        ILL ill2 = this.f32093LIL;
        ill2.mo14166iI1L1Ll(c1187il, iiL, ill2.f32222LIIiL & 15);
        iiL.m13849LlI1(i4, this.f32093LIL.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public void mo14167iLiLI(C1187il c1187il, IiL iiL, int i) {
        int i2 = this.f18149lILiL;
        if (((i2 & 4032) >> 6) != 14 || (i2 & 15) != 11) {
            super.mo14167iLiLI(c1187il, iiL, i);
            return;
        }
        if (this.f32221I1LI11 != iILLL1.f32995IL1Iii) {
            iiL.m13821lll();
            iiL.I1();
            iiL.i1IlIiLI(this.f32221I1LI11.mo15565LLlI1());
            iiL.iiLIL();
            return;
        }
        int i3 = iiL.f31764I11L;
        ILL ill = this.f17935iI1II;
        ill.mo14167iLiLI(c1187il, iiL, ill.f32222LIIiL & 15);
        iiL.m13849LlI1(i3, this.f17935iI1II.f32219ilIlIiI);
        int i4 = iiL.f31764I11L;
        ILL ill2 = this.f32093LIL;
        ill2.mo14166iI1L1Ll(c1187il, iiL, ill2.f32222LIIiL & 15);
        iiL.m13849LlI1(i4, this.f32093LIL.f32219ilIlIiI);
    }

    public void il(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        int i = (ill.f32222LIIiL & 255) >> 4;
        if (i == 10) {
            iILLL1 iilll1 = ill.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12 && iilll1.mo15562lIII() == 0) {
                this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13805lIiILl1(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13783il1L(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll13 = this.f32093LIL.f32221I1LI11;
            if (iilll13 != iilll12 && iilll13.mo15562lIII() == 0) {
                this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13735LI1l(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.LLI(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            if (i1i2 == null) {
                if (i1i != null) {
                    switch (i) {
                        case 7:
                            iiL.m13766iIlI();
                            iiL.m13735LI1l(i1i);
                            break;
                        case 8:
                            iiL.m13739LIll();
                            iiL.m13735LI1l(i1i);
                            break;
                        case 9:
                            iiL.m13790i1I1I1l();
                            iiL.m13735LI1l(i1i);
                            break;
                        case 10:
                            iiL.Li1iLi(i1i);
                            break;
                    }
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
            if (i1i == null) {
                switch (i) {
                    case 7:
                        iiL.m13766iIlI();
                        iiL.LLI(i1i2);
                        break;
                    case 8:
                        iiL.m13739LIll();
                        iiL.LLI(i1i2);
                        break;
                    case 9:
                        iiL.m13790i1I1I1l();
                        iiL.LLI(i1i2);
                        break;
                    case 10:
                        iiL.LLlIiil(i1i2);
                        break;
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
            }
        }
    }

    public void l1ILIl(C1187il c1187il, IiL iiL, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.Ili();
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.Ili();
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.m13717IlILil();
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    public void lILIlI(C1187il c1187il, IiL iiL, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (!iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.m13714IiL();
                }
                this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    iiL.ILIIiI();
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (!iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.m13714IiL();
                    iiL.ILIIiI();
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.ILIIiI();
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public iILLL1 lIlIl() {
        iILLL1 iilll1 = this.f17934i1i;
        return iilll1 == null ? this.f32221I1LI11 : iilll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public void lLIL1(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        iILLL1 iilll1 = this.f32221I1LI11;
        if (iilll1 != iILLL1.f32995IL1Iii && iilll1.mo15564() == 5) {
            super.lLIL1(c1187il, iiL, i1i, i1i2, z);
        }
        switch ((this.f18149lILiL & 4032) >> 6) {
            case 2:
                LLIIllII(c1187il, iiL, i1i, i1i2, z);
                break;
            case 3:
                LLlIiil(c1187il, iiL, i1i, i1i2, z);
                break;
            case 4:
                il(c1187il, iiL, i1i, i1i2, z);
                break;
            case 5:
                m14165Lii1ii(c1187il, iiL, i1i, i1i2, z);
                break;
            case 6:
                m14168I(c1187il, iiL, i1i, i1i2, z);
                break;
            case 7:
                lLi(c1187il, iiL, i1i, i1i2, z);
                break;
            case 8:
                m14164IiLi(c1187il, iiL, i1i, i1i2, z);
                break;
            default:
                super.lLIL1(c1187il, iiL, i1i, i1i2, z);
                break;
        }
    }

    public void lLi(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        int i = (ill.f32222LIIiL & 255) >> 4;
        if (i == 10) {
            iILLL1 iilll1 = ill.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12 && iilll1.mo15562lIII() == 0) {
                this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13783il1L(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13805lIiILl1(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll13 = this.f32093LIL.f32221I1LI11;
            if (iilll13 != iilll12 && iilll13.mo15562lIII() == 0) {
                this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.LLI(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13735LI1l(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            if (i1i2 == null) {
                if (i1i != null) {
                    switch (i) {
                        case 7:
                            iiL.m13766iIlI();
                            iiL.LLI(i1i);
                            break;
                        case 8:
                            iiL.m13788ill();
                            iiL.LLI(i1i);
                            break;
                        case 9:
                            iiL.m13767iI1LI();
                            iiL.LLI(i1i);
                            break;
                        case 10:
                            iiL.LLlIiil(i1i);
                            break;
                    }
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
            if (i1i == null) {
                switch (i) {
                    case 7:
                        iiL.m13766iIlI();
                        iiL.m13735LI1l(i1i2);
                        break;
                    case 8:
                        iiL.m13788ill();
                        iiL.m13735LI1l(i1i2);
                        break;
                    case 9:
                        iiL.m13767iI1LI();
                        iiL.m13735LI1l(i1i2);
                        break;
                    case 10:
                        iiL.Li1iLi(i1i2);
                        break;
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(Il1iLLi.C1187il r15, p178lLIL.IiL r16, boolean r17) {
        /*
            Method dump skipped, instruction units count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.lIiI.mo14025ILI(Il1iLLi.丨il, l丨LIL.I丨iL, boolean):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        int i;
        int i2;
        ILL ill = this.f17935iI1II;
        boolean z = ill instanceof lIlii;
        if (z) {
            ill.f18149lILiL |= 32;
        }
        Lil lilMo14022IlL1ll1 = ill.mo14022IlL1ll1(c1187il);
        ILL ill2 = this.f32093LIL;
        boolean z2 = ill2 instanceof lIlii;
        if (z2) {
            ill2.f18149lILiL |= 32;
        }
        Lil lilMo14022IlL1ll12 = ill2.mo14022IlL1ll1(c1187il);
        if (lilMo14022IlL1ll1 == null || lilMo14022IlL1ll12 == null) {
            this.f32221I1LI11 = iILLL1.f32995IL1Iii;
            return null;
        }
        int i3 = lilMo14022IlL1ll1.f18423lilIL;
        int i4 = lilMo14022IlL1ll12.f18423lilIL;
        if (c1187il.m872IiL().f19110L11I >= 3211264) {
            if (!lilMo14022IlL1ll1.ill1LI1l() && i4 != 11 && i4 != 12) {
                i3 = c1187il.llliI().m14940lIiI(lilMo14022IlL1ll1).f18423lilIL;
            }
            if (!lilMo14022IlL1ll12.ill1LI1l() && i3 != 11 && i3 != 12) {
                i4 = c1187il.llliI().m14940lIiI(lilMo14022IlL1ll12).f18423lilIL;
            }
        }
        if (i3 > 15 || i4 > 15) {
            i = 1;
            if (i3 != 11) {
                if (i4 != 11) {
                    this.f32221I1LI11 = iILLL1.f32995IL1Iii;
                    c1187il.mo559IlL1ll1().m15869I1ILII1(this, lilMo14022IlL1ll1, lilMo14022IlL1ll12);
                    return null;
                }
                i3 = 1;
                i = i4;
            }
        } else {
            i = i4;
        }
        if (((this.f18149lILiL & 4032) >> 6) == 14) {
            if (i3 == 11) {
                this.f17935iI1II.mo14083IillIi(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll1);
                if (lilMo14022IlL1ll12.I1IILIIL() && Lil.m14849iI1iI(((IL1Iii) lilMo14022IlL1ll12).m14732IlLLl(), Lil.f32455Il1)) {
                    c1187il.mo559IlL1ll1().i1LLiI(this.f32093LIL);
                }
            }
            if (i == 11) {
                this.f32093LIL.mo14083IillIi(c1187il, lilMo14022IlL1ll12, lilMo14022IlL1ll12);
                if (lilMo14022IlL1ll1.I1IILIIL() && Lil.m14849iI1iI(((IL1Iii) lilMo14022IlL1ll1).m14732IlLLl(), Lil.f32455Il1)) {
                    c1187il.mo559IlL1ll1().i1LLiI(this.f17935iI1II);
                }
            }
        }
        int i5 = (this.f18149lILiL & 4032) >> 6;
        int i6 = C1.f18325I1l[i5][(i3 << 4) + i];
        this.f17935iI1II.mo14083IillIi(c1187il, Lil.l11(c1187il, (i6 >>> 16) & 15), lilMo14022IlL1ll1);
        this.f32093LIL.mo14083IillIi(c1187il, Lil.l11(c1187il, 15 & (i6 >>> 8)), lilMo14022IlL1ll12);
        int i7 = i6 & 15;
        this.f18149lILiL |= i7;
        switch (i7) {
            case 2:
                this.f32223LlIILI = Lil.f32455Il1;
                break;
            case 3:
                this.f32223LlIILI = Lil.f18422i1iIiI;
                break;
            case 4:
            case 6:
            default:
                this.f32221I1LI11 = iILLL1.f32995IL1Iii;
                c1187il.mo559IlL1ll1().m15869I1ILII1(this, lilMo14022IlL1ll1, lilMo14022IlL1ll12);
                return null;
            case 5:
                this.f32223LlIILI = Lil.f18420IlL;
                break;
            case 7:
                this.f32223LlIILI = Lil.f32459iLl;
                break;
            case 8:
                this.f32223LlIILI = Lil.f32460iii;
                break;
            case 9:
                this.f32223LlIILI = Lil.f18421ilILI;
                break;
            case 10:
                this.f32223LlIILI = Lil.f32457Ll;
                break;
            case 11:
                this.f32223LlIILI = c1187il.l1Lll();
                break;
        }
        if (z || z2) {
            i2 = i3;
            lIlii.m14176LilI(c1187il, i5, i6, this.f17935iI1II, i2, z, this.f32093LIL, i, z2);
        } else {
            i2 = i3;
        }
        LIIIiI(c1187il, i2, i);
        return this.f32223LlIILI;
    }

    /* JADX INFO: renamed from: 丨丨I丨, reason: contains not printable characters */
    public void m14168I(C1187il c1187il, IiL iiL, I1I i1i, I1I i1i2, boolean z) {
        ILL ill = this.f17935iI1II;
        int i = (ill.f32222LIIiL & 255) >> 4;
        if (i == 10) {
            iILLL1 iilll1 = ill.f32221I1LI11;
            iILLL1 iilll12 = iILLL1.f32995IL1Iii;
            if (iilll1 != iilll12 && iilll1.mo15562lIII() == 0) {
                this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13735LI1l(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.LLI(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll13 = this.f32093LIL.f32221I1LI11;
            if (iilll13 != iilll12 && iilll13.mo15562lIII() == 0) {
                this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                if (z) {
                    if (i1i2 == null) {
                        if (i1i != null) {
                            iiL.m13805lIiILl1(i1i);
                        }
                    } else if (i1i == null) {
                        iiL.m13783il1L(i1i2);
                    }
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            if (i1i2 == null) {
                if (i1i != null) {
                    switch (i) {
                        case 7:
                            iiL.m13766iIlI();
                            iiL.m13805lIiILl1(i1i);
                            break;
                        case 8:
                            iiL.m13788ill();
                            iiL.m13805lIiILl1(i1i);
                            break;
                        case 9:
                            iiL.m13767iI1LI();
                            iiL.m13805lIiILl1(i1i);
                            break;
                        case 10:
                            iiL.m13715IiLi(i1i);
                            break;
                    }
                    iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                    return;
                }
                return;
            }
            if (i1i == null) {
                switch (i) {
                    case 7:
                        iiL.m13766iIlI();
                        iiL.m13783il1L(i1i2);
                        break;
                    case 8:
                        iiL.m13788ill();
                        iiL.m13783il1L(i1i2);
                        break;
                    case 9:
                        iiL.m13767iI1LI();
                        iiL.m13783il1L(i1i2);
                        break;
                    case 10:
                        iiL.I1LilL(i1i2);
                        break;
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
            }
        }
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public void m14169LllL(C1187il c1187il, IiL iiL, boolean z) {
        ILL ill = this.f17935iI1II;
        if ((ill.f32222LIIiL & 15) == 5) {
            iILLL1 iilll1LIlIl = ill.lIlIl();
            iILLL1 iilll1 = iILLL1.f32995IL1Iii;
            if (iilll1LIlIl != iilll1) {
                if (!iilll1LIlIl.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, z);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.m13714IiL();
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
            iILLL1 iilll1LIlIl2 = this.f32093LIL.lIlIl();
            if (iilll1LIlIl2 != iilll1) {
                if (!iilll1LIlIl2.IL1Iii()) {
                    this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
                    this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                    return;
                }
                this.f17935iI1II.mo14025ILI(c1187il, iiL, false);
                this.f32093LIL.mo14025ILI(c1187il, iiL, false);
                if (z) {
                    iiL.m13714IiL();
                }
                iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
                return;
            }
        }
        this.f17935iI1II.mo14025ILI(c1187il, iiL, z);
        this.f32093LIL.mo14025ILI(c1187il, iiL, z);
        if (z) {
            iiL.m138761l1();
        }
        iiL.m13849LlI1(iiL.f31764I11L, this.f32218ILiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1394iIL(this, c1187il)) {
            this.f17935iI1II.iI(iL1Iii, c1187il);
            this.f32093LIL.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1464il(this, c1187il);
    }

    public lIiI(lIiI liii) {
        this.f17935iI1II = liii.f17935iI1II;
        this.f32093LIL = liii.f32093LIL;
        this.f18149lILiL = liii.f18149lILiL;
        this.f32219ilIlIiI = liii.f32219ilIlIiI;
        this.f32218ILiL = liii.f32218ILiL;
    }
}
