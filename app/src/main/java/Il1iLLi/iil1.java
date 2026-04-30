package Il1iLLi;

import java.util.Set;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI;

/* JADX INFO: renamed from: Il1iLLi.iil1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iil1 extends lIiI {
    public iil1(AbstractC3741ILl abstractC3741ILl, AbstractC3741ILl abstractC3741ILl2, C3742il c3742il) {
        super(abstractC3741ILl, null, abstractC3741ILl2, c3742il);
        long j = this.f18424ILlLl & (-129);
        this.f18424ILlLl = j;
        if ((abstractC3741ILl.f18424ILlLl & 128) != 0) {
            if (abstractC3741ILl instanceof i1) {
                this.f18424ILlLl = j | 128;
            } else if ((abstractC3741ILl instanceof lIiI) && (((lIiI) abstractC3741ILl).ilii() instanceof i1)) {
                this.f18424ILlLl |= 128;
            }
        }
        if (abstractC3741ILl2 != null && (abstractC3741ILl2.f18424ILlLl & 128) != 0) {
            if (abstractC3741ILl2 instanceof i1) {
                this.f18424ILlLl |= 128;
            } else if ((abstractC3741ILl2 instanceof lIiI) && (((lIiI) abstractC3741ILl2).ilii() instanceof i1)) {
                this.f18424ILlLl |= 128;
            }
        }
        if (abstractC3741ILl2 == null || !m14772LI1l() || (abstractC3741ILl2.f18398iLLILi & 1073741824) == 0) {
            this.f18398iLLILi &= -1073741825;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Il丨iLL1i */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo571IliLL1i(LIll lIll, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: LIIIiI */
    public AbstractC3741ILl mo725LlIl(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: Lil丨I丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo573LilI(AbstractC1188ili abstractC1188ili) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean Ll1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr, int i) {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public boolean iIlL1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: i丨li丨, reason: contains not printable characters */
    public lIiI mo773LLlI1(AbstractC1188ili abstractC1188ili, int i, int i2) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l1IIi1丨 */
    public void mo584l1IIi1(Set set) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨lI */
    public AbstractC3741ILl IliI(AbstractC1188ili abstractC1188ili, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr) {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public boolean mo769I11IIi(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, boolean z) {
        if (z) {
            lil = this.f18585Lilil.m14942lIlii(lil.mo569I1L11L(), false);
        }
        return super.mo769I11IIi(lil, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        StringBuffer stringBuffer = new StringBuffer(10);
        if (li() && (mo764lliiI1().iIlL1() || mo764lliiI1().m14851IL11L())) {
            if (m14772LI1l()) {
                stringBuffer.append(mo764lliiI1().mo482IiL(false), 0, r0.length - 1);
                stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            } else {
                stringBuffer.append(mo764lliiI1().Li(), 0, r0.length - 1);
                stringBuffer.append(Typography.dollar);
            }
            stringBuffer.append(mo550LIIlL());
            if (ilii().mo636iiLL() != org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i) {
                stringBuffer.append(Typography.less);
                stringBuffer.append(Typography.greater);
            }
            stringBuffer.append(';');
        } else {
            stringBuffer.append(ilii().mo482IiL(false));
            stringBuffer.insert(stringBuffer.length() - 1, "<>");
        }
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI
    public iI1LI Ll11(I1L11L i1l11l) {
        return (i1l11l.f21546Il1 == org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18365i1i || i1l11l.m516i11LL()) ? super.Ll11(i1l11l) : this.f18585Lilil.m14938l1IIi1(i1l11l, this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public I1L11L mo770iiIIi11(AbstractC1188ili abstractC1188ili, boolean z) {
        int i = !z ? 1 : 0;
        I1L11L[] i1l11lArr = this.f18400l;
        if (i1l11lArr != null) {
            I1L11L i1l11l = i1l11lArr[i];
            if (i1l11l != null) {
                return i1l11l;
            }
        } else {
            this.f18400l = new I1L11L[2];
        }
        AbstractC3741ILl abstractC3741ILlIlii = ilii();
        I1L11L i1l11lMo770iiIIi11 = abstractC3741ILlIlii.mo770iiIIi11(abstractC1188ili, z);
        if (i1l11lMo770iiIIi11 == null || !i1l11lMo770iiIIi11.Lil()) {
            this.f18400l[i] = i1l11lMo770iiIIi11;
            return i1l11lMo770iiIIi11;
        }
        I1L11L[] i1l11lArrMo632LlLiLL = ((AbstractC3741ILl) ((AbstractC3741ILl) abstractC1188ili.llliI().m14942lIlii(abstractC3741ILlIlii, true)).iIilII1(i1l11lMo770iiIIi11.f21552lili)).mo632LlLiLL(i1l11lMo770iiIIi11.f360ILlLl);
        int length = i1l11lArrMo632LlLiLL.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                I1L11L i1l11l2 = i1l11lArrMo632LlLiLL[i2];
                if (i1l11l2.m510li11() && !i1l11l2.ILI1Ll(abstractC1188ili)) {
                    this.f18400l[i] = i1l11l2;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        return this.f18400l[i];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: ili丨11 */
    public char[] mo578ili11() {
        if (this.f18584LLi1 == null) {
            if ((this.f18398iLLILi & 1073741824) == 0) {
                this.f18584LLi1 = ilii().Li();
            } else {
                StringBuffer stringBuffer = new StringBuffer(10);
                if (li() && m14772LI1l()) {
                    AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
                    stringBuffer.append(abstractC3741ILlMo764lliiI1.mo578ili11(), 0, r4.length - 1);
                    if ((1073741824 & abstractC3741ILlMo764lliiI1.f18398iLLILi) != 0) {
                        stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    } else {
                        stringBuffer.append(Typography.dollar);
                    }
                    stringBuffer.append(mo550LIIlL());
                } else {
                    stringBuffer.append(ilii().Li(), 0, r1.length - 1);
                }
                stringBuffer.append(';');
                int length = stringBuffer.length();
                char[] cArr = new char[length];
                this.f18584LLi1 = cArr;
                stringBuffer.getChars(0, length, cArr, 0);
            }
        }
        return this.f18584LLi1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public int mo507llL1ii() {
        return 1028;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: l丨liiI1 */
    public AbstractC3741ILl mo764lliiI1() {
        return this.f18583LL1L11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo598(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        return new iil1(llliI(), (AbstractC3741ILl) lil, this.f18585Lilil);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public String mo6001() {
        StringBuffer stringBuffer = new StringBuffer(super.mo6001());
        stringBuffer.append("#RAW");
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] Ii(boolean z) {
        boolean z2;
        if (li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
            if (z && m14772LI1l()) {
                z2 = true;
            } else {
                z2 = false;
            }
            return p046LIIi.ILil.m1965lIiI(abstractC3741ILlMo764lliiI1.Ii(z2), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        }
        return p046LIIi.ILil.Lil(llliI().f32435l1, FilenameUtils.EXTENSION_SEPARATOR);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil IlILI() {
        if (!I1()) {
            return this;
        }
        return this.f18585Lilil.m14909IIiI((AbstractC3741ILl) this.f18585Lilil.ILI1Ll(ilii()), mo764lliiI1(), this.f18585Lilil.m14908I1L11L(this.f18425II));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI
    public void LIii() {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.LlLI1[] llLI1ArrMo636iiLL = ilii().mo636iiLL();
        int length = llLI1ArrMo636iiLL.length;
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[] lilArr = new org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil[length];
        for (int i = 0; i < length; i++) {
            lilArr[i] = this.f18585Lilil.m14942lIlii(llLI1ArrMo636iiLL[i].mo569I1L11L(), false);
        }
        this.f18586LlI1 = lilArr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: iI丨1LI */
    public boolean mo635iI1LI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil) && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(mo569I1L11L(), lil)) {
            if (lil == null) {
                return false;
            }
            int iMo507llL1ii = lil.mo507llL1ii();
            if (iMo507llL1ii != 260) {
                if (iMo507llL1ii != 516) {
                    if (iMo507llL1ii != 1028 && iMo507llL1ii != 2052) {
                        if (iMo507llL1ii != 8196) {
                            return false;
                        }
                    }
                }
                return ((IliLL1i) lil).m583ili(this);
            }
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(mo569I1L11L(), lil.mo569I1L11L());
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl
    public char[] iiLIL(boolean z) {
        boolean z2;
        if (li()) {
            AbstractC3741ILl abstractC3741ILlMo764lliiI1 = mo764lliiI1();
            if (z && m14772LI1l()) {
                z2 = true;
            } else {
                z2 = false;
            }
            return p046LIIi.ILil.m1965lIiI(abstractC3741ILlMo764lliiI1.iiLIL(z2), this.f32434iIL, FilenameUtils.EXTENSION_SEPARATOR);
        }
        return llliI().f32434iIL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨iiL丨 */
    public boolean mo579iliiL(boolean z) {
        AbstractC3741ILl abstractC3741ILlLlliI = llliI();
        if (abstractC3741ILlLlliI != null && abstractC3741ILlLlliI.mo579iliiL(z)) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: il丨l丨 */
    public String mo580ill() {
        if (m14866i11i()) {
            return mo6001();
        }
        StringBuffer stringBuffer = new StringBuffer(10);
        stringBuffer.append(llliI().mo550LIIlL());
        stringBuffer.append("#RAW");
        return stringBuffer.toString();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil
    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public boolean mo772i(org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (!org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(this, lil) && !org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.m14849iI1iI(mo569I1L11L(), lil)) {
            if (lil == null) {
                return true;
            }
            int iMo507llL1ii = lil.mo507llL1ii();
            if (iMo507llL1ii != 260 && iMo507llL1ii != 1028 && iMo507llL1ii != 2052) {
                return true;
            }
            return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.lIlIl(mo569I1L11L(), lil.mo569I1L11L());
        }
        return false;
    }
}
