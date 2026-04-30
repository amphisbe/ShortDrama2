package p233L1;

import iI11.I11li1;
import iI11.ILL;
import iI11.LlLI1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eclipse.text.edits.MalformedTreeException;
import p165lil.LlLLL;

/* JADX INFO: renamed from: 丨L丨1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public lLi1LL f33443I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f33444IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f33445ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33446Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f19714IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final lLi1LL[] f19713lLi1LL = new lLi1LL[0];

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f19712iILLL1 = new IL1Iii(null);

    /* JADX INFO: renamed from: 丨L丨1.l丨Li1LL$IL1Iii */
    public static class IL1Iii implements Comparator {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(IL1Iii iL1Iii) {
            this();
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(lLi1LL lli1ll, lLi1LL lli1ll2) {
            int iIIlLiL = lli1ll.iIlLiL();
            int iIIi1 = lli1ll.iIi1();
            int iIIlLiL2 = lli1ll2.iIlLiL();
            int iIIi12 = lli1ll2.iIi1();
            if (iIIlLiL == iIIlLiL2 && iIIi1 == 0 && iIIi12 == 0) {
                return 0;
            }
            if (iIIi1 + iIIlLiL <= iIIlLiL2) {
                return -1;
            }
            if (iIIlLiL2 + iIIi12 <= iIIlLiL) {
                return 1;
            }
            throw new MalformedTreeException(null, lli1ll, IiL.IL1Iii("TextEdit.overlapping"));
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static LlLI1 m15831llL1ii(lLi1LL[] lli1llArr) {
        LlLLL.Ilil(lli1llArr != null && lli1llArr.length > 0);
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int i = 0;
        for (lLi1LL lli1ll : lli1llArr) {
            if (lli1ll.m15847LLlI1()) {
                i++;
            } else {
                iMin = Math.min(iMin, lli1ll.iIlLiL());
                iMax = Math.max(iMax, lli1ll.m15840lIlii());
            }
        }
        if (lli1llArr.length == i) {
            return null;
        }
        return new I11li1(iMin, iMax - iMin);
    }

    public final void I1I(lLi1LL[] lli1llArr) {
        for (lLi1LL lli1ll : lli1llArr) {
            I11L(lli1ll);
        }
    }

    public void IL1Iii(lLi1LL lli1ll) {
    }

    /* JADX INFO: renamed from: I丨iL */
    public boolean mo15814IiL() {
        return false;
    }

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public boolean mo15816L111() {
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15835L11I() {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ILL m15837iILLL1(ILL ill, int i) {
        try {
            return new L11I(ill, this, i).m15827IiL();
        } finally {
            this.f33443I1I = null;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨 */
    public abstract int mo15819l1IIi1(ILL ill);

    /* JADX INFO: renamed from: lIi丨I */
    public abstract boolean mo15820lIiI();

    public void llI(L11I l11i, ILL ill) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILL m15841lLi1LL(ILL ill) {
        return m15837iILLL1(ill, 3);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15843il() {
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m15846() {
        this.f33444IL1Iii = -1;
        this.f33445ILil = -1;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m15849(L11I l11i, ILL ill) {
    }

    public final lLi1LL I11li1() {
        return this.f33443I1I;
    }

    public final int ILL(lLi1LL lli1ll) {
        int size = this.f19714IL.size();
        if (size == 0) {
            return 0;
        }
        int i = size - 1;
        if (((lLi1LL) this.f19714IL.get(i)).m15840lIlii() <= lli1ll.iIlLiL()) {
            return size;
        }
        try {
            int iBinarySearch = Collections.binarySearch(this.f19714IL, lli1ll, f19712iILLL1);
            if (iBinarySearch < 0) {
                return (-iBinarySearch) - 1;
            }
            while (iBinarySearch < i) {
                int i2 = iBinarySearch + 1;
                if (f19712iILLL1.compare((lLi1LL) this.f19714IL.get(iBinarySearch), (lLi1LL) this.f19714IL.get(i2)) != 0) {
                    break;
                }
                iBinarySearch = i2;
            }
            return iBinarySearch + 1;
        } catch (MalformedTreeException e) {
            e.setParent(this);
            throw e;
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public int m15832IIi(L11I l11i, ILL ill, List list) {
        List list2 = this.f19714IL;
        int iMax = 0;
        if (list2 != null) {
            for (int size = list2.size() - 1; size >= 0; size--) {
                iMax = Math.max(iMax, ((lLi1LL) this.f19714IL.get(size)).m15832IIi(l11i, ill, list));
            }
        }
        if (l11i.m15826IL(this)) {
            llI(l11i, ill);
        }
        return iMax;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public int m15833LIll(L11I l11i, ILL ill) {
        List list = this.f19714IL;
        int iM15833LIll = 0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                iM15833LIll += ((lLi1LL) this.f19714IL.get(size)).m15833LIll(l11i, ill);
                m15835L11I();
            }
        }
        if (!l11i.m15826IL(this)) {
            return iM15833LIll;
        }
        if (iM15833LIll != 0) {
            mo15813IL(iM15833LIll);
        }
        int iMo15819l1IIi1 = mo15819l1IIi1(ill);
        if (iMo15819l1IIi1 != 0) {
            mo15813IL(iMo15819l1IIi1);
        }
        return iM15833LIll + iMo15819l1IIi1;
    }

    public void LL1IL(StringBuilder sb, int i) {
        while (i > 0) {
            sb.append("  ");
            i--;
        }
        sb.append("{");
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            sb.append(name.substring(iLastIndexOf + 1));
        } else {
            sb.append(name);
        }
        sb.append("} ");
        if (m15847LLlI1()) {
            sb.append("[deleted]");
            return;
        }
        sb.append("[");
        sb.append(iIlLiL());
        sb.append(",");
        sb.append(iIi1());
        sb.append("]");
    }

    public final lLi1LL[] LlLI1() {
        List list = this.f19714IL;
        return list == null ? f19713lLi1LL : (lLi1LL[]) list.toArray(new lLi1LL[list.size()]);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m15834L1l(int i, boolean z) {
        if (z) {
            m15846();
        } else {
            Ilil(i);
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m15836LlLLL(int i) {
        LlLLL.Ilil(i >= 0);
        this.f33444IL1Iii = i;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public int iIi1() {
        return this.f33445ILil;
    }

    public int iIlLiL() {
        return this.f33444IL1Iii;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m15839lIII(lLi1LL lli1ll) {
        if (lli1ll != null) {
            LlLLL.Ilil(this.f33443I1I == null);
        }
        this.f33443I1I = lli1ll;
    }

    public List llliI() {
        return this.f19714IL;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        m15842iILLl(sb, 0);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m15844lL() {
        List list = this.f19714IL;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void m15845l(List list) {
        this.f19714IL = list;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m15847LLlI1() {
        return this.f33444IL1Iii == -1 && this.f33445ILil == -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m158481(int i) {
        LlLLL.Ilil(i >= 0);
        this.f33445ILil = i;
    }

    public lLi1LL(int i, int i2) {
        boolean z;
        if (i >= 0 && i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        LlLLL.Ilil(z);
        this.f33444IL1Iii = i;
        this.f33445ILil = i2;
        this.f33446Ilil = 0;
    }

    public void I11L(lLi1LL lli1ll) {
        lli1ll.IL1Iii(this);
        if (!lli1ll.m15847LLlI1()) {
            if (mo15818Ll1(lli1ll)) {
                if (this.f19714IL == null) {
                    this.f19714IL = new ArrayList(2);
                }
                this.f19714IL.add(ILL(lli1ll), lli1ll);
                lli1ll.m15839lIII(this);
                return;
            }
            throw new MalformedTreeException(this, lli1ll, IiL.IL1Iii("TextEdit.range_outside"));
        }
        throw new MalformedTreeException(this, lli1ll, IiL.IL1Iii("TextEdit.deleted_edit"));
    }

    public final void ILil(lLi1LL lli1ll) {
        I11L(lli1ll);
    }

    /* JADX INFO: renamed from: IL丨丨l */
    public void mo15821ILl(L11I l11i) {
        l11i.IL1Iii();
    }

    public void Ilil(int i) {
        boolean z;
        if (m15847LLlI1()) {
            return;
        }
        int i2 = this.f33444IL1Iii + i;
        this.f33444IL1Iii = i2;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        LlLLL.Ilil(z);
    }

    /* JADX INFO: renamed from: I丨L */
    public void mo15813IL(int i) {
        boolean z;
        if (m15847LLlI1()) {
            return;
        }
        int i2 = this.f33445ILil + i;
        this.f33445ILil = i2;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        LlLLL.Ilil(z);
    }

    public ILL Lil(L11I l11i) {
        return l11i.m15830lLi1LL();
    }

    /* JADX INFO: renamed from: Ll丨1 */
    public boolean mo15818Ll1(lLi1LL lli1ll) {
        if (iIi1() == 0 && !mo15814IiL()) {
            return false;
        }
        if (!lli1ll.mo15816L111()) {
            return true;
        }
        int iIIlLiL = iIlLiL();
        int iIIlLiL2 = lli1ll.iIlLiL();
        if (iIIlLiL > iIIlLiL2 || iIIlLiL2 + lli1ll.iIi1() > iIIlLiL + iIi1()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int m15838ill(L11I l11i, ILL ill, int i, boolean z) {
        boolean z2;
        m15834L1l(i, z);
        if (this.f19714IL != null) {
            if (!z && !mo15820lIiI()) {
                z2 = false;
            } else {
                z2 = true;
            }
            Iterator it = this.f19714IL.iterator();
            while (it.hasNext()) {
                i = ((lLi1LL) it.next()).m15838ill(l11i, ill, i, z2);
                m15843il();
            }
        }
        return i + this.f33446Ilil;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final int m15840lIlii() {
        return iIlLiL() + iIi1();
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m15842iILLl(StringBuilder sb, int i) {
        LL1IL(sb, i);
        List<lLi1LL> list = this.f19714IL;
        if (list != null) {
            for (lLi1LL lli1ll : list) {
                sb.append('\n');
                lli1ll.m15842iILLl(sb, i + 1);
            }
        }
    }
}
