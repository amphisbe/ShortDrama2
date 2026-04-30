package Il1iLLi;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;

/* JADX INFO: renamed from: Il1iLLi.丨IL1i丨LI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1iLI extends LiL1 {

    /* JADX INFO: renamed from: I丨lL, reason: contains not printable characters */
    public Set f471IlL;

    /* JADX INFO: renamed from: iii, reason: collision with root package name */
    public Set f21670iii;

    public IL1iLI(LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        super(liL1.f425ILlLl, liL1.f426II, ill.f18379Il1Ll1, ill);
        this.f21670iii = new HashSet();
        this.f471IlL = new HashSet();
        m830ili11(liL1);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static int m827I(LiL1 liL1) {
        if (liL1 == null) {
            return 0;
        }
        if (liL1 == C3742il.f32588I1iIi) {
            return 1;
        }
        return !liL1.Lil() ? 2 : 3;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: LlIl丨 */
    public LiL1 mo679LlIl(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, boolean z) {
        C1 c1 = null;
        int i = 0;
        for (C1 c12 : this.f471IlL) {
            if (c12.m673IIiI(false)) {
                if (z && c12.f21610iLl == ill) {
                    return c12;
                }
                if (ill.llI(c12)) {
                    i++;
                    c1 = c12;
                }
            }
        }
        return i > 1 ? this : c1;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public AbstractC3741ILl m829LlLiLL(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill, char[] cArr) {
        if (this.f21670iii.contains(ill)) {
            return mo680L1l(ill).m693(cArr);
        }
        return null;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: L丨1l */
    public C1 mo680L1l(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        for (C1 c1 : this.f471IlL) {
            if (c1.f21610iLl == ill) {
                return c1;
            }
        }
        return null;
    }

    @Override // Il1iLLi.LiL1
    public boolean i1(LiL1 liL1) {
        if (p046LIIi.ILil.m1975l(this.f425ILlLl, liL1.f425ILlLl)) {
            return liL1 instanceof IL1iLI ? this.f21670iii.containsAll(((IL1iLI) liL1).f21670iii) : this.f21670iii.contains(liL1.f21610iLl);
        }
        return false;
    }

    public LiL1 iI(LiL1 liL1, char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill2 = liL1.f21610iLl;
        char[] cArrLil = p046LIIi.ILil.Lil(liL1.f425ILlLl, FilenameUtils.EXTENSION_SEPARATOR);
        Iterator it = this.f471IlL.iterator();
        while (it.hasNext()) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill3 = ((LiL1) it.next()).f21610iLl;
            if (ill3 != ill && !liL1.mo682iI1iI(ill3)) {
                liL1 = m828LIl(ill3.mo704IIiI(cArrLil), liL1, ill2);
            }
        }
        return liL1;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: iI1i丨I */
    public boolean mo682iI1iI(org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        return this.f21670iii.contains(ill);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m830ili11(LiL1 liL1) {
        if (!(liL1 instanceof IL1iLI)) {
            if (liL1 instanceof C1) {
                this.f21670iii.add(liL1.f21610iLl);
                if (this.f471IlL.add((C1) liL1)) {
                    liL1.m681LlLLL(this);
                    return;
                }
                return;
            }
            return;
        }
        IL1iLI iL1iLI = (IL1iLI) liL1;
        this.f21670iii.addAll(iL1iLI.f21670iii);
        for (C1 c1 : iL1iLI.f471IlL) {
            if (this.f471IlL.add(c1)) {
                c1.m681LlLLL(this);
            }
        }
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: il丨l丨 */
    public AbstractC3741ILl mo683ill(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        AbstractC3741ILl abstractC3741ILl = null;
        boolean zLlI = false;
        for (LiL1 liL1 : this.f471IlL) {
            AbstractC3741ILl abstractC3741ILlMo683ill = liL1.mo683ill(cArr, ill);
            if (abstractC3741ILlMo683ill != null) {
                if (abstractC3741ILl == null || !zLlI) {
                    zLlI = ill.llI(liL1);
                    abstractC3741ILl = abstractC3741ILlMo683ill;
                } else if (ill.llI(liL1)) {
                    return new IillIi(abstractC3741ILlMo683ill.f32435l1, abstractC3741ILl, 3);
                }
            }
        }
        return (abstractC3741ILl == null || zLlI) ? abstractC3741ILl : new IillIi(abstractC3741ILl.f32435l1, abstractC3741ILl, 30);
    }

    @Override // Il1iLLi.LiL1
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[] llI() {
        Set set = this.f21670iii;
        return (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[]) set.toArray(new org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL[set.size()]);
    }

    @Override // Il1iLLi.LiL1
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(" (from ");
        String str = "";
        for (org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill : this.f21670iii) {
            sb.append(str);
            sb.append(ill.iIi1());
            str = ", ";
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: 丨l丨 */
    public LiL1 mo689l(LiL1 liL1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        C1 c1Mo680L1l;
        char[] cArr = liL1.f425ILlLl[r0.length - 1];
        LiL1 liL1II = iI(liL1, cArr, ill);
        this.f21611lili.ILil(cArr, m828LIl(liL1II, this.f21611lili.IL1Iii(cArr), this.f21610iLl));
        C1 c1Mo680L1l2 = mo680L1l(liL1II.f21610iLl);
        if (c1Mo680L1l2 != null && (c1Mo680L1l = liL1II.mo680L1l(liL1II.f21610iLl)) != null) {
            c1Mo680L1l2.mo689l(c1Mo680L1l, ill);
        }
        return liL1II;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: 丨丨 */
    public LiL1 mo690(char[] cArr, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        LiL1 liL1;
        char[][] cArrI1I = p046LIIi.ILil.I1I(this.f425ILlLl, cArr);
        HashSet hashSet = new HashSet();
        Iterator it = this.f21670iii.iterator();
        while (it.hasNext()) {
            LiL1 liL1M14743LIl = ((org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL) it.next()).m14743LIl(cArrI1I);
            if (liL1M14743LIl != null && liL1M14743LIl != C3742il.f32588I1iIi && (liL1M14743LIl.f424lilIL & 128) == 0) {
                hashSet.add(liL1M14743LIl);
            }
        }
        int size = hashSet.size();
        if (size == 1) {
            liL1 = (LiL1) hashSet.iterator().next();
        } else if (size > 1) {
            Iterator it2 = hashSet.iterator();
            IL1iLI iL1iLI = new IL1iLI((LiL1) it2.next(), this.f21610iLl);
            while (it2.hasNext()) {
                iL1iLI.m830ili11((LiL1) it2.next());
            }
            liL1 = iL1iLI;
        } else {
            liL1 = null;
        }
        if (liL1 == null) {
            I11L(cArr);
            return liL1;
        }
        mo689l(liL1, ill);
        return liL1;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static LiL1 m828LIl(LiL1 liL1, LiL1 liL12, org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL ill) {
        int iM827I = m827I(liL12);
        int iM827I2 = m827I(liL1);
        if (iM827I < iM827I2) {
            return liL1;
        }
        if (iM827I > iM827I2) {
            return liL12;
        }
        if (liL12 == null) {
            return null;
        }
        if (liL12.i1(liL1)) {
            return liL12;
        }
        if (liL1.i1(liL12)) {
            return liL1;
        }
        IL1iLI iL1iLI = new IL1iLI(liL12, ill);
        iL1iLI.m830ili11(liL1);
        return iL1iLI;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: I丨Ii */
    public LiL1 mo675IIi(char[] cArr) {
        LiL1 liL1Mo675IIi = super.mo675IIi(cArr);
        if (liL1Mo675IIi != null) {
            return liL1Mo675IIi;
        }
        Iterator it = this.f471IlL.iterator();
        LiL1 liL1M828LIl = null;
        while (it.hasNext()) {
            LiL1 liL1Mo675IIi2 = ((LiL1) it.next()).mo675IIi(cArr);
            if (liL1Mo675IIi2 == null) {
                return null;
            }
            liL1M828LIl = m828LIl(liL1Mo675IIi2, liL1M828LIl, this.f21610iLl);
        }
        if (liL1M828LIl != null) {
            this.f21611lili.ILil(cArr, liL1M828LIl);
        }
        return liL1M828LIl;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: LI丨丨l丨l */
    public LiL1 mo678LIll(char[] cArr) {
        LiL1 liL1Mo675IIi = super.mo675IIi(cArr);
        if (liL1Mo675IIi != null) {
            return liL1Mo675IIi;
        }
        Iterator it = this.f471IlL.iterator();
        LiL1 liL1M828LIl = null;
        while (it.hasNext()) {
            LiL1 liL1Mo675IIi2 = ((LiL1) it.next()).mo675IIi(cArr);
            if (liL1Mo675IIi2 != null) {
                liL1M828LIl = m828LIl(liL1Mo675IIi2, liL1M828LIl, this.f21610iLl);
            }
        }
        return liL1M828LIl;
    }

    @Override // Il1iLLi.LiL1
    /* JADX INFO: renamed from: l丨liiI1 */
    public boolean mo686lliiI1(char[] cArr) {
        if (super.mo686lliiI1(cArr)) {
            return true;
        }
        Iterator it = this.f471IlL.iterator();
        while (it.hasNext()) {
            if (((LiL1) it.next()).mo686lliiI1(cArr)) {
                return true;
            }
        }
        return false;
    }
}
