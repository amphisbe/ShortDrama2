package Il1iLLi;

import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.Annotation;
import p185lil.IL11L;
import p18811.iILLL1;

/* JADX INFO: renamed from: Il1iLLi.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IIiI extends AbstractC1185IiIi {

    /* JADX INFO: renamed from: Il1, reason: collision with root package name */
    public int f21556Il1;

    /* JADX INFO: renamed from: Il1丨Ll丨1, reason: contains not printable characters */
    public Set f363Il1Ll1;

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public int f364IlL;

    /* JADX INFO: renamed from: iIiII, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.Ll1 f21557iIiII;

    /* JADX INFO: renamed from: iLl, reason: collision with root package name */
    public C1187il f21558iLl;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public int[] f21559iii;

    /* JADX INFO: renamed from: ilI丨L丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 f365ilILI;

    /* JADX INFO: renamed from: lili, reason: collision with root package name */
    public int f21560lili;

    public IIiI(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, boolean z) {
        super(cArr, lil, i, z ? iILLL1.f32995IL1Iii : null);
        this.f364IlL = 0;
        if (z) {
            this.f475i1iIiI |= 1024;
        }
        this.f475i1iIiI |= 2048;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public void mo526IIi() {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: ll丨L1ii */
    public final int mo507llL1ii() {
        return 2;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void mo532iILLl() {
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public boolean mo533() {
        return false;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m535() {
        this.f364IlL = 0;
        this.f21559iii = null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: I丨iL */
    public char[] mo482IiL(boolean z) {
        int i;
        I1L11L i1l11l;
        StringBuffer stringBuffer = new StringBuffer();
        C1187il c1187il = this.f21558iLl;
        if (c1187il != null) {
            p18811.Lil lil = (c1187il instanceof ILLIi ? (ILLIi) c1187il : c1187il.iIlLiL()).f370lL;
            if (lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) {
                I1L11L i1l11l2 = ((org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil) lil).f32231l11IL;
                if (i1l11l2 != null) {
                    stringBuffer.append(i1l11l2.mo482IiL(false));
                }
            } else if (lil instanceof IL11L) {
                LL ll2 = ((IL11L) lil).f17837I1IlL;
                if (ll2 != null) {
                    stringBuffer.append(ll2.mo482IiL(false));
                }
            } else if ((lil instanceof org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) && (i1l11l = ((org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL) lil).f32265LIL) != null) {
                stringBuffer.append(i1l11l.mo482IiL(false));
            }
            m534LLlI1(c1187il, stringBuffer);
            IIiI[] iIiIArr = c1187il.f495lLi1LL;
            i = 0;
            for (int i2 = 0; i2 < c1187il.f491iILLL1; i2++) {
                IIiI iIiI = iIiIArr[i2];
                if (p046LIIi.ILil.I11li1(this.f474II, iIiI.f474II)) {
                    if (this == iIiI) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            i = 0;
        }
        stringBuffer.append('#');
        stringBuffer.append(this.f474II);
        boolean z2 = mo531lIiI() && this.f21558iLl != null;
        if (i > 0 || z2) {
            stringBuffer.append('#');
            stringBuffer.append(i);
            if (z2) {
                IIiI[] iIiIArr2 = this.f21558iLl.f495lLi1LL;
                int i3 = 0;
                while (true) {
                    if (i3 >= iIiIArr2.length) {
                        i3 = -1;
                        break;
                    }
                    if (iIiIArr2[i3] == this) {
                        break;
                    }
                    i3++;
                }
                if (i3 > -1) {
                    stringBuffer.append('#');
                    stringBuffer.append(i3);
                }
            }
        }
        int length = stringBuffer.length();
        char[] cArr = new char[length];
        stringBuffer.getChars(0, length, cArr, 0);
        return cArr;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m527LIll(int i) {
        int[] iArr = this.f21559iii;
        int i2 = this.f364IlL;
        if (iArr[((i2 - 1) << 1) + 1] == -1) {
            iArr[((i2 - 1) << 1) + 1] = i;
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m528L1l(AbstractC1188ili abstractC1188ili) {
        if (this.f363Il1Ll1 == null) {
            this.f363Il1Ll1 = new HashSet();
        }
        this.f363Il1Ll1.add(abstractC1188ili.m924llI11I());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    public void iIlLiL(ILil[] iLilArr, AbstractC1188ili abstractC1188ili, boolean z) {
        LL llM922lL;
        if (abstractC1188ili == null || (llM922lL = abstractC1188ili.m922lL()) == null) {
            return;
        }
        llM922lL.II1(this, iLilArr, z);
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m529ill(int i) {
        int[] iArr = this.f21559iii;
        if (iArr == null) {
            return;
        }
        int i2 = this.f364IlL;
        if (i2 > 0) {
            int i3 = iArr[((i2 - 1) << 1) + 1];
            if (i3 == -1) {
                return;
            }
            if (i3 == i) {
                iArr[((i2 - 1) << 1) + 1] = -1;
                return;
            }
        }
        int i4 = i2 << 1;
        if (i4 == iArr.length) {
            int[] iArr2 = new int[i2 << 2];
            this.f21559iii = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, i4);
        }
        int[] iArr3 = this.f21559iii;
        iArr3[i4] = i;
        iArr3[i4 + 1] = -1;
        this.f364IlL++;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public boolean m530l1IIi1(AbstractC1188ili abstractC1188ili) {
        Set set = this.f363Il1Ll1;
        if (set != null) {
            return set.contains(abstractC1188ili.m924llI11I());
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo531lIiI() {
        return (this.f475i1iIiI & 1024) != 0;
    }

    public boolean llI() {
        return this.f365ilILI == null && (this.f475i1iIiI & 1024) == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I
    /* JADX INFO: renamed from: 丨il */
    public ILil[] mo518il() {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1;
        Annotation[] annotationArr;
        C1187il c1187il = this.f21558iLl;
        if (c1187il != null) {
            LL llM922lL = c1187il.m922lL();
            if (llM922lL == null) {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
            }
            long j = this.f475i1iIiI;
            if ((8589934592L & j) == 0 && (1024 & j) != 0 && (i11li1 = this.f365ilILI) != null && (annotationArr = i11li1.f31994LIL) != null) {
                org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.i1(this.f21558iLl, annotationArr, this, true);
            }
            return llM922lL.Ii11i(this);
        }
        if ((8589934592L & this.f475i1iIiI) != 0) {
            org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li12 = this.f365ilILI;
            if (i11li12 == null) {
                return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
            }
            Annotation[] annotationArr2 = i11li12.f31994LIL;
            if (annotationArr2 != null) {
                int length = annotationArr2.length;
                ILil[] iLilArr = new ILil[length];
                for (int i = 0; i < length; i++) {
                    ILil iLilI1i1LL1 = annotationArr2[i].I1i1LL1();
                    if (iLilI1i1LL1 == null) {
                        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
                    }
                    iLilArr[i] = iLilI1i1LL1;
                }
                return iLilArr;
            }
        }
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f18364Ill;
    }

    @Override // Il1iLLi.AbstractC1185IiIi
    public String toString() {
        String strValueOf;
        String string = super.toString();
        int i = this.f21556Il1;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    string = String.valueOf(string) + "[pos: fake_used]";
                }
            } else {
                string = String.valueOf(string) + "[pos: " + String.valueOf(this.f21560lili) + "]";
            }
        } else {
            string = String.valueOf(string) + "[pos: unused]";
        }
        String str = String.valueOf(string) + "[id:" + String.valueOf(this.f21672Ll) + "]";
        if (this.f364IlL > 0) {
            String string2 = String.valueOf(str) + "[pc: ";
            for (int i2 = 0; i2 < this.f364IlL; i2++) {
                if (i2 > 0) {
                    string2 = String.valueOf(string2) + ", ";
                }
                StringBuilder sb = new StringBuilder(String.valueOf(string2));
                int i3 = i2 << 1;
                sb.append(String.valueOf(this.f21559iii[i3]));
                sb.append("-");
                int i4 = this.f21559iii[i3 + 1];
                if (i4 == -1) {
                    strValueOf = "?";
                } else {
                    strValueOf = String.valueOf(i4);
                }
                sb.append(strValueOf);
                string2 = sb.toString();
            }
            return String.valueOf(string2) + "]";
        }
        return str;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m534LLlI1(C1187il c1187il, StringBuffer stringBuffer) {
        int iM846Lii1ii = c1187il.m846Lii1ii();
        if (iM846Lii1ii != -1) {
            m534LLlI1((C1187il) c1187il.f21688ILil, stringBuffer);
            stringBuffer.append('#');
            stringBuffer.append(iM846Lii1ii);
        }
    }

    public IIiI(org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, boolean z) {
        this(i11li1.f17851i1i, lil, i, z);
        this.f365ilILI = i11li1;
    }

    public IIiI(org.greenrobot.eclipse.jdt.internal.compiler.ast.I11li1 i11li1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil, int i, ILLIi iLLIi) {
        this(i11li1, lil, i, true);
        this.f21558iLl = iLLIi;
    }
}
